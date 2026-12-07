package io.vistaakka.guardrail;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.vistaakka.api.HipaaJwtAuth;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;

/**
 * Unit regression suite for PHI SSN guardrail patterns (dashed, bare, space, dot,
 * Unicode en-dash/em-dash) and HS256 + Asymmetric RS256/JWKS OIDC hardening.
 */
class SecurityGuardrailAndJwtUnitTest {

  private static final List<String> ALL_SSN_VARIANTS = List.of(
      "123-45-6789",         // standard dashed
      "123456789",           // bare 9-digit
      "123 45 6789",         // space-separated
      "123.45.6789",         // dot-separated
      "123\u201345\u20136789", // Unicode en-dash
      "123\u201445\u20146789"  // Unicode em-dash
  );

  @Test
  void phiInputAndResponseGuardrailsDetectAllSsnFormats() {
    for (String ssn : ALL_SSN_VARIANTS) {
      String prompt = "Patient SSN is " + ssn + " at va-east Station 500 ^GMR(120.8,3001).";
      assertThat(PhiModelInputGuardrail.RAW_SSN.matcher(prompt).find())
          .as("PhiModelInputGuardrail must block SSN format: %s", ssn)
          .isTrue();
      assertThat(ClinicalGroundingResponseGuardrail.RAW_SSN.matcher(prompt).find())
          .as("ClinicalGroundingResponseGuardrail must block SSN format: %s", ssn)
          .isTrue();
    }

    // Masked SSN and 10-digit ICN prefix must NOT false-positive
    assertThat(PhiModelInputGuardrail.RAW_SSN.matcher("Masked SSN ***-**-0101 and ICN 1000000101V420101").find())
        .isFalse();
  }

  @Test
  void hipaaJwtAuthRejectsInvalidAlgAndMalformedExpWith401() {
    long future = Instant.now().getEpochSecond() + 3600;
    String defaultSecret = System.getenv().getOrDefault("VISTA_JWT_SECRET", "vista-akka-enclave-hs256-hipaa-rbac-key-2026");

    String algNone = signHs256("{\"alg\":\"none\",\"typ\":\"JWT\"}",
        "{\"sub\":\"x\",\"role\":\"CLINICIAN\",\"exp\":" + future + "}", defaultSecret);
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + algNone))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));

    String algEs256 = signHs256("{\"alg\":\"ES256\",\"typ\":\"JWT\"}",
        "{\"sub\":\"x\",\"role\":\"CLINICIAN\",\"exp\":" + future + "}", defaultSecret);
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + algEs256))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));

    String nonNumericExp = signHs256("{\"alg\":\"HS256\",\"typ\":\"JWT\"}",
        "{\"sub\":\"x\",\"role\":\"CLINICIAN\",\"exp\":\"not-a-number\"}", defaultSecret);
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + nonNumericExp))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));

    String missingExp = signHs256("{\"alg\":\"HS256\",\"typ\":\"JWT\"}",
        "{\"sub\":\"x\",\"role\":\"CLINICIAN\"}", defaultSecret);
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + missingExp))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));
  }

  @Test
  void asymmetricRs256VerifiesValidRejectsTamperedAndBlocksKeyConfusion() {
    // 1. JWKS advertises valid RFC 7517 RSA key
    Map<String, Object> jwks = HipaaJwtAuth.jwksDocument();
    @SuppressWarnings("unchecked")
    List<Map<String, Object>> keys = (List<Map<String, Object>>) jwks.get("keys");
    assertThat(keys).hasSize(1);
    assertThat(keys.get(0)).containsEntry("kty", "RSA").containsEntry("alg", "RS256").containsEntry("use", "sig");
    assertThat(keys.get(0).get("n")).asString().isNotBlank();
    assertThat(keys.get(0).get("e")).asString().isNotBlank();

    // 2. Valid RS256 token passes verification
    String rsJwt = HipaaJwtAuth.issueRs256Token("dr.piv@va.gov", HipaaJwtAuth.ROLE_CLINICIAN, "500", 3600);
    var claims = HipaaJwtAuth.verifyBearer("Bearer " + rsJwt);
    assertThat(claims.sub()).isEqualTo("dr.piv@va.gov");
    assertThat(claims.role()).isEqualTo(HipaaJwtAuth.ROLE_CLINICIAN);

    // 3. Tampered RS256 payload/signature fails with 401
    String[] parts = rsJwt.split("\\.");
    String tamperedPayload = Base64.getUrlEncoder().withoutPadding().encodeToString(
        ("{\"sub\":\"dr.piv@va.gov\",\"role\":\"ADMIN\",\"exp\":" + (Instant.now().getEpochSecond() + 3600) + "}")
            .getBytes(StandardCharsets.UTF_8));
    String tamperedRs = parts[0] + "." + tamperedPayload + "." + parts[2];
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + tamperedRs))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));

    // 4. RS256 -> HS256 key-confusion attack (signing HS256 JWT with the RSA public key PEM) MUST fail 401
    String rsaPubPem = HipaaJwtAuth.publicKeyPem();
    assertThat(rsaPubPem).contains("BEGIN PUBLIC KEY");
    long future = Instant.now().getEpochSecond() + 3600;
    String confusedJwt = signHs256("{\"alg\":\"HS256\",\"typ\":\"JWT\"}",
        "{\"sub\":\"attacker@evil\",\"role\":\"ADMIN\",\"exp\":" + future + "}", rsaPubPem);
    assertThatThrownBy(() -> HipaaJwtAuth.verifyBearer("Bearer " + confusedJwt))
        .isInstanceOf(akka.javasdk.impl.http.HttpExceptionImpl.class)
        .satisfies(ex -> assertThat(((akka.javasdk.impl.http.HttpExceptionImpl) ex).statusCode().intValue()).isEqualTo(401));
  }

  private static String signHs256(String headerJson, String payloadJson, String secret) {
    try {
      var enc = Base64.getUrlEncoder().withoutPadding();
      String h = enc.encodeToString(headerJson.getBytes(StandardCharsets.UTF_8));
      String p = enc.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      String sig = enc.encodeToString(mac.doFinal((h + "." + p).getBytes(StandardCharsets.UTF_8)));
      return h + "." + p + "." + sig;
    } catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }
}

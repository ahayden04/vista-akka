package io.vistaakka.api;

import akka.http.javadsl.model.StatusCodes;
import akka.javasdk.http.HttpException;
import akka.javasdk.http.RequestContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Signed HS256 & Asymmetric RS256 (OIDC/JWKS) JWT HIPAA Role-Based Access Control (RBAC) verifier.
 * Enforces strict per-algorithm verification pinning so RS256->HS256 key-confusion attacks are
 * deterministically rejected with HTTP 401.
 */
public final class HipaaJwtAuth {

  public static final String ROLE_CLINICIAN = "CLINICIAN";
  public static final String ROLE_MPI_STEWARD = "MPI_STEWARD";
  public static final String ROLE_STRANGLER_OPERATOR = "STRANGLER_OPERATOR";
  public static final String ROLE_ADMIN = "ADMIN";

  private static final ObjectMapper OM = new ObjectMapper();
  private static final Base64.Encoder B64URL = Base64.getUrlEncoder().withoutPadding();
  private static final Base64.Decoder B64DEC = Base64.getUrlDecoder();

  // HS256 symmetric secret (configurable via VISTA_JWT_SECRET; never shares key material with RSA PEM)
  private static final String SECRET = System.getenv().getOrDefault(
      "VISTA_JWT_SECRET", "vista-akka-enclave-hs256-hipaa-rbac-key-2026");

  // Asymmetric RS256 keypair (loaded from VISTA_JWT_RS256_PUBLIC_PEM / VISTA_JWT_RS256_PRIVATE_PEM or auto-generated RSA-2048 at boot)
  private static final RSAPublicKey RS256_PUBLIC_KEY;
  private static final RSAPrivateKey RS256_PRIVATE_KEY;
  private static final String RS256_KID;

  static {
    RSAPublicKey pub = null;
    RSAPrivateKey priv = null;
    try {
      String pubPem = envOrProp("VISTA_JWT_RS256_PUBLIC_PEM");
      String privPem = envOrProp("VISTA_JWT_RS256_PRIVATE_PEM");
      KeyFactory kf = KeyFactory.getInstance("RSA");
      if (pubPem != null && !pubPem.isBlank()) {
        pub = (RSAPublicKey) kf.generatePublic(new X509EncodedKeySpec(decodePem(pubPem)));
      }
      if (privPem != null && !privPem.isBlank()) {
        priv = (RSAPrivateKey) kf.generatePrivate(new PKCS8EncodedKeySpec(decodePem(privPem)));
      }
      if (pub == null && priv == null) {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kp = kpg.generateKeyPair();
        pub = (RSAPublicKey) kp.getPublic();
        priv = (RSAPrivateKey) kp.getPrivate();
      }
    } catch (Exception ex) {
      throw new ExceptionInInitializerError("Failed to initialize RS256 OIDC keypair: " + ex.getMessage());
    }
    RS256_PUBLIC_KEY = pub;
    RS256_PRIVATE_KEY = priv;
    RS256_KID = computeKid(pub);
  }

  public record PrincipalClaims(String sub, String role, String station, long exp) {}

  private HipaaJwtAuth() {}

  private static String envOrProp(String key) {
    String v = System.getProperty(key);
    if (v == null || v.isBlank()) {
      v = System.getenv(key);
    }
    return v == null ? null : v.replace("\\n", "\n");
  }

  private static byte[] decodePem(String pem) {
    String clean = pem
        .replaceAll("-----BEGIN [A-Z0-9 ]+-----", "")
        .replaceAll("-----END [A-Z0-9 ]+-----", "")
        .replaceAll("\\s+", "");
    return Base64.getDecoder().decode(clean);
  }

  private static String computeKid(RSAPublicKey pub) {
    if (pub == null) return "vista-rsa-none";
    try {
      byte[] digest = MessageDigest.getInstance("SHA-256").digest(pub.getEncoded());
      var sb = new StringBuilder("vista-rsa-");
      for (int i = 0; i < 8; i++) {
        sb.append(String.format("%02x", digest[i]));
      }
      return sb.toString();
    } catch (Exception ex) {
      return "vista-rsa-default";
    }
  }

  private static String unsignedBase64Url(BigInteger value) {
    byte[] raw = value.toByteArray();
    if (raw.length > 1 && raw[0] == 0) {
      raw = Arrays.copyOfRange(raw, 1, raw.length);
    }
    return B64URL.encodeToString(raw);
  }

  /** Returns standard RFC 7517 JWKS document advertising the active RS256 public key. */
  public static Map<String, Object> jwksDocument() {
    if (RS256_PUBLIC_KEY == null) {
      return Map.of("keys", List.of());
    }
    var jwk = new LinkedHashMap<String, Object>();
    jwk.put("kty", "RSA");
    jwk.put("use", "sig");
    jwk.put("alg", "RS256");
    jwk.put("kid", RS256_KID);
    jwk.put("n", unsignedBase64Url(RS256_PUBLIC_KEY.getModulus()));
    jwk.put("e", unsignedBase64Url(RS256_PUBLIC_KEY.getPublicExponent()));
    return Map.of("keys", List.of(jwk));
  }

  /** Returns PEM-encoded SPKI RSA public key (used by verifiers and key-confusion regression tests). */
  public static String publicKeyPem() {
    if (RS256_PUBLIC_KEY == null) return "";
    String b64 = Base64.getMimeEncoder(64, "\n".getBytes(StandardCharsets.UTF_8))
        .encodeToString(RS256_PUBLIC_KEY.getEncoded());
    return "-----BEGIN PUBLIC KEY-----\n" + b64 + "\n-----END PUBLIC KEY-----\n";
  }

  public static String issueToken(String sub, String role, String station, long ttlSeconds) {
    try {
      String header = B64URL.encodeToString("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(StandardCharsets.UTF_8));
      long exp = Instant.now().getEpochSecond() + ttlSeconds;
      String payloadJson = OM.writeValueAsString(Map.of(
          "sub", sub,
          "role", role,
          "station", station == null ? "500" : station,
          "iss", "vista-akka-iam",
          "exp", exp));
      String payload = B64URL.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
      String sig = signHs256(header + "." + payload);
      return header + "." + payload + "." + sig;
    } catch (Exception ex) {
      throw new RuntimeException("HS256 JWT issue failed", ex);
    }
  }

  public static String issueRs256Token(String sub, String role, String station, long ttlSeconds) {
    if (RS256_PRIVATE_KEY == null) {
      throw HttpException.error(StatusCodes.FORBIDDEN,
          "HIPAA RBAC: RS256 signing private key is not configured on this verifier node");
    }
    try {
      String hdrJson = OM.writeValueAsString(Map.of(
          "alg", "RS256",
          "typ", "JWT",
          "kid", RS256_KID));
      String header = B64URL.encodeToString(hdrJson.getBytes(StandardCharsets.UTF_8));
      long exp = Instant.now().getEpochSecond() + ttlSeconds;
      String payloadJson = OM.writeValueAsString(Map.of(
          "sub", sub,
          "role", role,
          "station", station == null ? "500" : station,
          "iss", "vista-akka-oidc",
          "exp", exp));
      String payload = B64URL.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
      String signingInput = header + "." + payload;
      Signature sig = Signature.getInstance("SHA256withRSA");
      sig.initSign(RS256_PRIVATE_KEY);
      sig.update(signingInput.getBytes(StandardCharsets.UTF_8));
      String sigB64 = B64URL.encodeToString(sig.sign());
      return signingInput + "." + sigB64;
    } catch (Exception ex) {
      throw new RuntimeException("RS256 JWT issue failed", ex);
    }
  }

  public static boolean isDemoAuthEnabled() {
    String val = System.getProperty(
        "VISTA_DEMO_AUTH_ENABLED",
        System.getenv().getOrDefault("VISTA_DEMO_AUTH_ENABLED", "true"));
    return !"false".equalsIgnoreCase(val.trim());
  }

  public static PrincipalClaims verifyBearer(String authHeader) {
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED,
          "HIPAA RBAC: missing or malformed Authorization: Bearer <jwt> header");
    }
    String token = authHeader.substring(7).trim();
    String[] parts = token.split("\\.");
    if (parts.length != 3) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: invalid JWT structure");
    }
    Map<String, Object> header;
    try {
      byte[] hdrBytes = B64DEC.decode(parts[0]);
      @SuppressWarnings("unchecked")
      Map<String, Object> parsedHdr = OM.readValue(hdrBytes, Map.class);
      header = parsedHdr;
    } catch (Exception ex) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: malformed JWT header");
    }
    Object algObj = header.get("alg");
    String signingInput = parts[0] + "." + parts[1];
    // Strict per-algorithm pinning: HS256 verifies ONLY against symmetric SECRET; RS256 ONLY against RS256_PUBLIC_KEY.
    if ("HS256".equals(algObj)) {
      String expectedSig = signHs256(signingInput);
      if (!MessageDigest.isEqual(
          expectedSig.getBytes(StandardCharsets.UTF_8),
          parts[2].getBytes(StandardCharsets.UTF_8))) {
        throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: invalid HS256 JWT signature");
      }
    } else if ("RS256".equals(algObj)) {
      if (RS256_PUBLIC_KEY == null) {
        throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: RS256 public key not configured");
      }
      boolean valid;
      try {
        byte[] sigBytes = B64DEC.decode(parts[2]);
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(RS256_PUBLIC_KEY);
        verifier.update(signingInput.getBytes(StandardCharsets.UTF_8));
        valid = verifier.verify(sigBytes);
      } catch (Exception ex) {
        valid = false;
      }
      if (!valid) {
        throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: invalid RS256 JWT signature");
      }
    } else {
      throw HttpException.error(StatusCodes.UNAUTHORIZED,
          "HIPAA RBAC: unsupported JWT alg (only RS256 and HS256 allowed)");
    }

    Map<String, Object> claims;
    try {
      byte[] jsonBytes = B64DEC.decode(parts[1]);
      @SuppressWarnings("unchecked")
      Map<String, Object> parsed = OM.readValue(jsonBytes, Map.class);
      claims = parsed;
    } catch (Exception ex) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: malformed JWT payload");
    }
    Object expObj = claims.get("exp");
    if (!(expObj instanceof Number expNum)) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: missing or non-numeric JWT exp claim");
    }
    long exp = expNum.longValue();
    if (exp <= 0 || exp < Instant.now().getEpochSecond()) {
      throw HttpException.error(StatusCodes.UNAUTHORIZED, "HIPAA RBAC: JWT token expired");
    }
    return new PrincipalClaims(
        String.valueOf(claims.getOrDefault("sub", "")),
        String.valueOf(claims.getOrDefault("role", "")),
        String.valueOf(claims.getOrDefault("station", "")),
        exp);
  }

  public static PrincipalClaims requireAnyRole(RequestContext ctx, String... allowedRoles) {
    String auth = ctx.requestHeader("Authorization").map(h -> h.value()).orElse(null);
    PrincipalClaims claims = verifyBearer(auth);
    Set<String> allowed = Set.of(allowedRoles);
    if (!allowed.contains(claims.role()) && !ROLE_ADMIN.equals(claims.role())) {
      throw HttpException.error(StatusCodes.FORBIDDEN,
          "HIPAA RBAC FORBIDDEN: role '" + claims.role() + "' cannot invoke endpoint (requires one of " + allowed + ")");
    }
    return claims;
  }

  private static String signHs256(String data) {
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      return B64URL.encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
    } catch (Exception ex) {
      throw new RuntimeException("HMAC failed", ex);
    }
  }
}

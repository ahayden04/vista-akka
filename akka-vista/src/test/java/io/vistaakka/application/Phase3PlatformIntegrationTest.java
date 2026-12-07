package io.vistaakka.application;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.TestKitSupport;
import io.vistaakka.api.ClinicalStranglerEndpoint;
import io.vistaakka.api.HipaaJwtAuth;
import io.vistaakka.api.MpiAndSafetyEndpoint;
import io.vistaakka.domain.ClinicalModels;
import io.vistaakka.wave2.Wave2Domain;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Test;

/**
 * Verifies Phase 3 Closed-Loop Agentic EDA (SafetyAlertEntity + SafetyAlertsView),
 * Signed HS256 JWT HIPAA RBAC (401/403 negative & 200 positive paths), and HL7 FHIR R4 endpoints.
 */
class Phase3PlatformIntegrationTest extends TestKitSupport {

  @Test
  void enforcesSignedJwtHipaaRbacWith401And403() {
    var allergy = new ClinicalModels.AllergyRecord(
        "va-east", "500", "9801", "101", "LATEX", "NON-DRUG", "MODERATE", "RASH", "3261204");

    // 1. Missing Authorization header -> 401 Unauthorized
    var unauth = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .withRequestBody(allergy)
        .invoke();
    assertThat(unauth.status().intValue()).isEqualTo(401);

    // 2. Tampered JWT signature -> 401 Unauthorized
    var badSig = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .addHeader("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiQ0xJTklDSUFOIn0.tampered")
        .withRequestBody(allergy)
        .invoke();
    assertThat(badSig.status().intValue()).isEqualTo(401);

    // 3. Valid MPI_STEWARD JWT calling clinical write -> 403 Forbidden
    String stewardJwt = HipaaJwtAuth.issueToken("steward.kim@va.gov", HipaaJwtAuth.ROLE_MPI_STEWARD, "500", 3600);
    var wrongRole = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .addHeader("Authorization", "Bearer " + stewardJwt)
        .withRequestBody(allergy)
        .invoke();
    assertThat(wrongRole.status().intValue()).isEqualTo(403);

    // 4. Valid CLINICIAN JWT calling MPI approve -> 403 Forbidden
    String clinicianJwt = HipaaJwtAuth.issueToken("dr.chen@va.gov", HipaaJwtAuth.ROLE_CLINICIAN, "500", 3600);
    var wrongMpi = httpClient.POST("/api/mpi/workflows/wf-test-rbac/approve")
        .addHeader("Authorization", "Bearer " + clinicianJwt)
        .withRequestBody(new MpiReconciliationWorkflow.DecisionRequest("dr.chen", "attempt"))
        .invoke();
    assertThat(wrongMpi.status().intValue()).isEqualTo(403);

    // 5. Valid CLINICIAN JWT calling clinical write -> 200 OK
    var allowed = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .addHeader("Authorization", "Bearer " + clinicianJwt)
        .withRequestBody(allergy)
        .invoke();
    assertThat(allowed.status().intValue()).isEqualTo(200);

    // 6. Phase 12: JWT alg=none and non-numeric exp return 401 (never 500)
    String algNoneJwt = signRawJwt("{\"alg\":\"none\",\"typ\":\"JWT\"}",
        "{\"sub\":\"evil\",\"role\":\"CLINICIAN\",\"exp\":" + (Instant.now().getEpochSecond() + 3600) + "}");
    var algNoneResp = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .addHeader("Authorization", "Bearer " + algNoneJwt)
        .withRequestBody(allergy)
        .invoke();
    assertThat(algNoneResp.status().intValue()).isEqualTo(401);

    String badExpJwt = signRawJwt("{\"alg\":\"HS256\",\"typ\":\"JWT\"}",
        "{\"sub\":\"evil\",\"role\":\"CLINICIAN\",\"exp\":\"never\"}");
    var badExpResp = httpClient.POST("/api/clinical/1000000101V420101/allergies")
        .addHeader("Authorization", "Bearer " + badExpJwt)
        .withRequestBody(allergy)
        .invoke();
    assertThat(badExpResp.status().intValue()).isEqualTo(401);

    // 7. Phase 12: Demo /api/auth/token refuses ADMIN role and honors VISTA_DEMO_AUTH_ENABLED=false
    var adminAttempt = httpClient.POST("/api/auth/token")
        .withRequestBody(new MpiAndSafetyEndpoint.TokenIssueRequest("evil@va.gov", "ADMIN", "500"))
        .invoke();
    assertThat(adminAttempt.status().intValue()).isEqualTo(403);

    System.setProperty("VISTA_DEMO_AUTH_ENABLED", "false");
    try {
      var disabledAttempt = httpClient.POST("/api/auth/token")
          .withRequestBody(new MpiAndSafetyEndpoint.TokenIssueRequest("dr@va.gov", "CLINICIAN", "500"))
          .invoke();
      assertThat(disabledAttempt.status().intValue()).isEqualTo(403);
    } finally {
      System.clearProperty("VISTA_DEMO_AUTH_ENABLED");
    }

    // 8. Phase 12: Wave 2 mutating endpoints enforce CLINICIAN JWT (401 unauth, 403 MPI_STEWARD, 200 CLINICIAN)
    var appt = new Wave2Domain.Appointment("sd-rbac-1", "1000000101V420101", "va-east", "PRIMARY CARE", "3261205.0900", "BOOKED");
    assertThat(httpClient.POST("/api/wave2/sd/appointments").withRequestBody(appt).invoke().status().intValue()).isEqualTo(401);
    assertThat(httpClient.POST("/api/wave2/sd/appointments")
        .addHeader("Authorization", "Bearer " + stewardJwt)
        .withRequestBody(appt).invoke().status().intValue()).isEqualTo(403);
    assertThat(httpClient.POST("/api/wave2/sd/appointments")
        .addHeader("Authorization", "Bearer " + clinicianJwt)
        .withRequestBody(appt).invoke().status().intValue()).isEqualTo(200);

    // 9. Phase 12: Other mutating endpoints reject unauthenticated calls with 401
    assertThat(httpClient.POST("/api/mpi/scan-duplicates").withRequestBody(Map.of()).invoke().status().intValue()).isEqualTo(401);
    assertThat(httpClient.POST("/api/timers/schedule-safety-sweep").withRequestBody(Map.of()).invoke().status().intValue()).isEqualTo(401);
    assertThat(httpClient.POST("/api/packages/register-batch")
        .withRequestBody(new MpiAndSafetyEndpoint.BatchRegisterRequest(List.of())).invoke().status().intValue()).isEqualTo(401);

    // 10. Phase 13: OIDC JWKS endpoint + RS256 token issuance + immutable HIPAA audit ledger RBAC (401/403/200)
    @SuppressWarnings("unchecked")
    Map<String, Object> jwks = httpClient.GET("/api/auth/jwks").responseBodyAs(Map.class).invoke().body();
    assertThat(jwks.get("keys")).asList().hasSize(1);

    var rsTokResp = httpClient.POST("/api/auth/token")
        .withRequestBody(new MpiAndSafetyEndpoint.TokenIssueRequest("dr.piv@va.gov", HipaaJwtAuth.ROLE_CLINICIAN, "500", "RS256"))
        .responseBodyAs(MpiAndSafetyEndpoint.TokenIssueResponse.class)
        .invoke();
    assertThat(rsTokResp.status().intValue()).isEqualTo(200);
    assertThat(rsTokResp.body().alg()).isEqualTo("RS256");

    var apptRs = new Wave2Domain.Appointment("sd-rs256-1", "1000000101V420101", "va-east", "CARDIOLOGY", "3261205.1000", "BOOKED");
    assertThat(httpClient.POST("/api/wave2/sd/appointments")
        .addHeader("Authorization", "Bearer " + rsTokResp.body().token())
        .withRequestBody(apptRs).invoke().status().intValue()).isEqualTo(200);

    // GET /api/audit/events: 401 unauthenticated, 403 CLINICIAN, 200 STRANGLER_OPERATOR with persisted clinical & wave2 entries
    assertThat(httpClient.GET("/api/audit/events").invoke().status().intValue()).isEqualTo(401);
    assertThat(httpClient.GET("/api/audit/events")
        .addHeader("Authorization", "Bearer " + clinicianJwt).invoke().status().intValue()).isEqualTo(403);

    String operatorJwt = HipaaJwtAuth.issueRs256Token("sre.patel@va.gov", HipaaJwtAuth.ROLE_STRANGLER_OPERATOR, "500", 3600);
    Awaitility.await().atMost(10, TimeUnit.SECONDS).untilAsserted(() -> {
      var auditResp = httpClient.GET("/api/audit/events")
          .addHeader("Authorization", "Bearer " + operatorJwt)
          .responseBodyAs(HipaaAuditView.AuditEventList.class)
          .invoke();
      assertThat(auditResp.status().intValue()).isEqualTo(200);
      assertThat(auditResp.body().events())
          .anySatisfy(e -> assertThat(e.action()).isEqualTo("CLINICAL_WRITE_ALLERGY"))
          .anySatisfy(e -> {
            assertThat(e.action()).isEqualTo("WAVE2_SD_BOOK_APPOINTMENT");
            assertThat(e.actorSub()).isEqualTo("dr.piv@va.gov");
          });
    });
  }

  private static String signRawJwt(String headerJson, String payloadJson) {
    try {
      var enc = Base64.getUrlEncoder().withoutPadding();
      String h = enc.encodeToString(headerJson.getBytes(StandardCharsets.UTF_8));
      String p = enc.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
      String secret = System.getenv().getOrDefault("VISTA_JWT_SECRET", "vista-akka-enclave-hs256-hipaa-rbac-key-2026");
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      String sig = enc.encodeToString(mac.doFinal((h + "." + p).getBytes(StandardCharsets.UTF_8)));
      return h + "." + p + "." + sig;
    } catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }

  @Test
  void closedLoopConsumerPersistsSafetyAlertAndFhirR4ProjectsChart() {
    String clinicianJwt = HipaaJwtAuth.issueToken("dr.chen@va.gov", HipaaJwtAuth.ROLE_CLINICIAN, "500", 3600);
    String icn = "1000000999V990999";

    // Ingest patient with severe Penicillin allergy at va-west
    var snap = new ClinicalStranglerEndpoint.SiteSnapshotIn(
        "va-west", "501", "VA PALO ALTO HEALTH CARE SYSTEM",
        List.of(new ClinicalStranglerEndpoint.VistaPatientOut(
            "299", "TESTVET,JANE D", "F", "2750520", "666990999", icn, "PALO ALTO", "CA")),
        List.of(new ClinicalStranglerEndpoint.VistaAllergyOut(
            "3999", "299", "PENICILLIN", "DRUG", "SEVERE", "ANAPHYLAXIS", "3200101")),
        List.of(new ClinicalStranglerEndpoint.VistaVitalOut(
            "4999", "299", "BLOOD PRESSURE", "120/78", "mmHg", "3261204")),
        List.of(new ClinicalStranglerEndpoint.VistaMedOut(
            "6999", "299", "RX999", "LISINOPRIL 10MG", "314076", "1 TAB PO DAILY", "ACTIVE")),
        List.of(),
        List.of(),
        List.of(new ClinicalStranglerEndpoint.VistaLabOut(
            "299", "6738795", "HEMOGLOBIN A1C", "4548-4", "6.8", "%", "", "4.0-5.6")));

    String operatorJwt = HipaaJwtAuth.issueToken("sre.patel@va.gov", HipaaJwtAuth.ROLE_STRANGLER_OPERATOR, "500", 3600);
    var ing = httpClient.POST("/api/ingest/site")
        .addHeader("Authorization", "Bearer " + operatorJwt)
        .withRequestBody(snap)
        .invoke();
    assertThat(ing.status().intValue()).isEqualTo(200);

    // Place unsafe Amoxicillin order at va-east (triggers SafetyAlertConsumer -> SafetyAlertEntity -> SafetyAlertsView!)
    var unsafeOrder = new ClinicalModels.OrderRecord(
        "va-east", "500", "9902", "199", "AMOXICILLIN 500MG CAP", "PSO", "ACTIVE", "3261204");
    var ordResp = httpClient.POST("/api/clinical/" + icn + "/orders")
        .addHeader("Authorization", "Bearer " + clinicianJwt)
        .withRequestBody(unsafeOrder)
        .invoke();
    assertThat(ordResp.status().intValue()).isEqualTo(200);

    // Verify closed-loop reactive SafetyAlertsView receives durable alert!
    Awaitility.await().atMost(10, TimeUnit.SECONDS).untilAsserted(() -> {
      var inbox = httpClient.GET("/api/safety/alerts")
          .responseBodyAs(SafetyAlertsView.AlertList.class)
          .invoke();
      assertThat(inbox.status().intValue()).isEqualTo(200);
      assertThat(inbox.body().alerts())
          .anySatisfy(a -> {
            assertThat(a.canonicalPatientId()).isEqualTo(icn);
            assertThat(a.severity()).contains("CRITICAL");
            assertThat(a.citation()).contains("va-west");
            assertThat(a.triageBrief()).isNotBlank();
          });
    });

    // Verify HL7 FHIR R4 endpoints project valid R4 resources directly from PatientChartEntity
    @SuppressWarnings("unchecked")
    Map<String, Object> fhirPt = httpClient.GET("/fhir/r4/Patient/" + icn)
        .responseBodyAs(Map.class).invoke().body();
    assertThat(fhirPt.get("resourceType")).isEqualTo("Patient");
    assertThat(fhirPt.get("gender")).isEqualTo("female");
    assertThat(fhirPt.get("birthDate")).isEqualTo("1975-05-20");

    @SuppressWarnings("unchecked")
    Map<String, Object> fhirAlg = httpClient.GET("/fhir/r4/AllergyIntolerance?patient=" + icn)
        .responseBodyAs(Map.class).invoke().body();
    assertThat(fhirAlg.get("resourceType")).isEqualTo("Bundle");
    assertThat(fhirAlg.get("total")).isEqualTo(1);

    @SuppressWarnings("unchecked")
    Map<String, Object> fhirObs = httpClient.GET("/fhir/r4/Observation?patient=" + icn)
        .responseBodyAs(Map.class).invoke().body();
    assertThat(fhirObs.get("resourceType")).isEqualTo("Bundle");
    assertThat(fhirObs.get("total")).isEqualTo(2); // 1 vital + 1 lab

    @SuppressWarnings("unchecked")
    Map<String, Object> fhirMed = httpClient.GET("/fhir/r4/MedicationRequest?patient=" + icn)
        .responseBodyAs(Map.class).invoke().body();
    assertThat(fhirMed.get("resourceType")).isEqualTo("Bundle");
    assertThat(fhirMed.get("total")).isEqualTo(1);
  }
}

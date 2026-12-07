package io.vistaakka.api;

import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.Get;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.annotations.http.Post;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.http.AbstractHttpEndpoint;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vistaakka.application.HipaaAuditLogEntity;
import io.vistaakka.application.PatientChartEntity;
import io.vistaakka.application.PatientIndexView;
import io.vistaakka.domain.ClinicalModels.AllergyRecord;
import io.vistaakka.domain.ClinicalModels.LabRecord;
import io.vistaakka.domain.ClinicalModels.MedicationRecord;
import io.vistaakka.domain.ClinicalModels.NoteRecord;
import io.vistaakka.domain.ClinicalModels.OrderRecord;
import io.vistaakka.domain.ClinicalModels.SiteIdentity;
import io.vistaakka.domain.ClinicalModels.VitalRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Strangler-Fig Clinical API matching exact canonical VistA schemas for all 7 Gold-Standard
 * Clinical Spine packages (DG, GMRA, GMRV, PSO, LR, OR, TIU), enabling 0-diff SHADOW parity
 * verification against live va-east, va-west, and va-south containers on vista-node.
 */
@HttpEndpoint("/api")
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
public class ClinicalStranglerEndpoint extends AbstractHttpEndpoint {

  private final ComponentClient componentClient;

  public ClinicalStranglerEndpoint(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  // Exact canonical response records matching VistA ground truth (for 0-diff SHADOW parity)
  public record VistaPatientOut(
      String dfn, String name, String sex, @JsonProperty("dob_fm") String dobFm,
      String ssn, String icn, String city, String state) {}

  public record VistaAllergyOut(
      String ien, String dfn, String reactant, String type,
      String severity, String symptom, @JsonProperty("observed_fm") String observedFm) {}

  public record VistaVitalOut(
      String ien, String dfn, String type, String rate,
      String units, @JsonProperty("taken_fm") String takenFm) {}

  public record VistaMedOut(
      String ien, String dfn, @JsonProperty("rx_number") String rxNumber,
      String drug, String rxnorm, String sig, String status) {}

  public record VistaLabOut(
      String dfn, String idt, String test, String loinc,
      String value, String units, String flag, @JsonProperty("ref_range") String refRange) {}

  public record VistaOrderOut(
      String ien, String dfn, String text, @JsonProperty("package") String pkg,
      String status, @JsonProperty("start_fm") String startFm) {}

  public record VistaNoteOut(
      String ien, String dfn, String title, @JsonProperty("date_fm") String dateFm, String body) {}

  public record SiteSnapshotIn(
      String site,
      String station,
      String facility,
      List<VistaPatientOut> patients,
      List<VistaAllergyOut> allergies,
      List<VistaVitalOut> vitals,
      List<VistaMedOut> medications,
      List<VistaOrderOut> orders,
      List<VistaNoteOut> notes,
      List<VistaLabOut> labs) {}

  public record IngestResult(String site, String station, int patientsIngested, int recordsIngested) {}

  @Get("/health")
  public Map<String, Object> health() {
    return Map.of("status", "ok", "service", "akka-vista", "sdk", "3.7.3");
  }

  @Post("/ingest/site")
  public IngestResult ingestSite(SiteSnapshotIn snap) {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    int totalRecords = 0;
    for (var pat : snap.patients()) {
      String canonicalId = (pat.icn() != null && !pat.icn().isBlank())
          ? pat.icn()
          : (snap.site() + "-dfn-" + pat.dfn());

      var identity = new SiteIdentity(
          snap.site(), snap.station(), snap.facility(),
          pat.dfn(), pat.name(), pat.sex(), pat.dobFm(), pat.ssn(), pat.icn(), pat.city(), pat.state());

      List<AllergyRecord> algs = snap.allergies() == null ? List.of() : snap.allergies().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new AllergyRecord(snap.site(), snap.station(), x.ien(), x.dfn(), x.reactant(), x.type(), x.severity(), x.symptom(), x.observedFm()))
          .toList();

      List<VitalRecord> vits = snap.vitals() == null ? List.of() : snap.vitals().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new VitalRecord(snap.site(), snap.station(), x.ien(), x.dfn(), x.type(), x.rate(), x.units(), x.takenFm()))
          .toList();

      List<MedicationRecord> meds = snap.medications() == null ? List.of() : snap.medications().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new MedicationRecord(snap.site(), snap.station(), x.ien(), x.dfn(), x.rxNumber(), x.drug(), x.rxnorm(), x.sig(), x.status()))
          .toList();

      List<LabRecord> labs = snap.labs() == null ? List.of() : snap.labs().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new LabRecord(snap.site(), snap.station(), x.dfn(), x.idt(), x.test(), x.loinc(), x.value(), x.units(), x.flag(), x.refRange()))
          .toList();

      List<OrderRecord> ords = snap.orders() == null ? List.of() : snap.orders().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new OrderRecord(snap.site(), snap.station(), x.ien(), x.dfn(), x.text(), x.pkg(), x.status(), x.startFm()))
          .toList();

      List<NoteRecord> notes = snap.notes() == null ? List.of() : snap.notes().stream()
          .filter(x -> pat.dfn().equals(x.dfn()))
          .map(x -> new NoteRecord(snap.site(), snap.station(), x.ien(), x.dfn(), x.title(), x.dateFm(), x.body()))
          .toList();

      componentClient.forEventSourcedEntity(canonicalId)
          .method(PatientChartEntity::ingestSiteBatch)
          .invoke(new PatientChartEntity.BatchIngestCommand(identity, algs, vits, meds, labs, ords, notes));

      totalRecords += 1 + algs.size() + vits.size() + meds.size() + labs.size() + ords.size() + notes.size();
    }
    return new IngestResult(snap.site(), snap.station(), snap.patients().size(), totalRecords);
  }

  private String queryDfn() {
    return requestContext().queryParams().getString("dfn").orElse("");
  }

  private static boolean isSyntheticProofId(String canonicalId) {
    return canonicalId != null && (canonicalId.startsWith("BTRFS-") || canonicalId.startsWith("CHAOS-"));
  }

  @Get("/dg/{site}/patients")
  public List<VistaPatientOut> getSitePatients(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaPatientOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var id : row.fullChart().siteIdentities()) {
        if (site.equals(id.site()) && (dfn.isEmpty() || dfn.equals(id.dfn()))) {
          out.add(new VistaPatientOut(id.dfn(), id.name(), id.sex(), id.dobFm(), id.ssn(), id.icn(), id.city(), id.state()));
        }
      }
    }
    return out;
  }

  @Get("/gmra/{site}/allergies")
  public List<VistaAllergyOut> getSiteAllergies(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaAllergyOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var a : row.fullChart().allergies()) {
        if (site.equals(a.site()) && (dfn.isEmpty() || dfn.equals(a.dfn()))) {
          out.add(new VistaAllergyOut(a.ien(), a.dfn(), a.reactant(), a.type(), a.severity(), a.symptom(), a.observedFm()));
        }
      }
    }
    return out;
  }

  @Get("/gmrv/{site}/vitals")
  public List<VistaVitalOut> getSiteVitals(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaVitalOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var v : row.fullChart().vitals()) {
        if (site.equals(v.site()) && (dfn.isEmpty() || dfn.equals(v.dfn()))) {
          out.add(new VistaVitalOut(v.ien(), v.dfn(), v.type(), v.rate(), v.units(), v.takenFm()));
        }
      }
    }
    return out;
  }

  @Get("/pso/{site}/medications")
  public List<VistaMedOut> getSiteMedications(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaMedOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var m : row.fullChart().medications()) {
        if (site.equals(m.site()) && (dfn.isEmpty() || dfn.equals(m.dfn()))) {
          out.add(new VistaMedOut(m.ien(), m.dfn(), m.rxNumber(), m.drug(), m.rxnorm(), m.sig(), m.status()));
        }
      }
    }
    return out;
  }

  @Get("/lr/{site}/labs")
  public List<VistaLabOut> getSiteLabs(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaLabOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var l : row.fullChart().labs()) {
        if (site.equals(l.site()) && (dfn.isEmpty() || dfn.equals(l.dfn()))) {
          out.add(new VistaLabOut(l.dfn(), l.idt(), l.test(), l.loinc(), l.value(), l.units(), l.flag(), l.refRange()));
        }
      }
    }
    return out;
  }

  @Get("/or/{site}/orders")
  public List<VistaOrderOut> getSiteOrders(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaOrderOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var o : row.fullChart().orders()) {
        if (site.equals(o.site()) && (dfn.isEmpty() || dfn.equals(o.dfn()))) {
          out.add(new VistaOrderOut(o.ien(), o.dfn(), o.text(), o.pkg(), o.status(), o.startFm()));
        }
      }
    }
    return out;
  }

  @Get("/tiu/{site}/notes")
  public List<VistaNoteOut> getSiteNotes(String site) {
    String dfn = queryDfn();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    List<VistaNoteOut> out = new ArrayList<>();
    for (var row : all.patients()) {
      if (isSyntheticProofId(row.canonicalId())) continue;
      for (var n : row.fullChart().notes()) {
        if (site.equals(n.site()) && (dfn.isEmpty() || dfn.equals(n.dfn()))) {
          out.add(new VistaNoteOut(n.ien(), n.dfn(), n.title(), n.dateFm(), n.body()));
        }
      }
    }
    return out;
  }

  // --- Full Native Standalone Akka Clinical Writes (100% Zero-MUMPS Operation, HIPAA CLINICIAN RBAC) ---

  private void recordClinicalAudit(
      HipaaJwtAuth.PrincipalClaims claims, String action, String canonicalId, String summary) {
    // Skip synthetic chaos-bench entities so load benchmarks do not pollute clinical audit streams
    if (isSyntheticProofId(canonicalId)) return;
    String tp = requestContext().requestHeader("traceparent").map(h -> h.value()).orElse("");
    componentClient.forEventSourcedEntity("audit-" + UUID.randomUUID())
        .method(HipaaAuditLogEntity::record)
        .invoke(new HipaaAuditLogEntity.RecordAuditCommand(
            claims.sub(), claims.role(), claims.station(), action, canonicalId, "ALLOW", tp, summary));
  }

  @Post("/clinical/{canonicalId}/allergies")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeAllergy(String canonicalId, AllergyRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::recordAllergy).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_ALLERGY", canonicalId,
        "site=" + rec.site() + " ien=" + rec.ien() + " reactant=" + rec.reactant());
    return res;
  }

  @Post("/clinical/{canonicalId}/vitals")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeVital(String canonicalId, VitalRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::recordVital).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_VITAL", canonicalId,
        "site=" + rec.site() + " ien=" + rec.ien() + " type=" + rec.type());
    return res;
  }

  @Post("/clinical/{canonicalId}/medications")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeMedication(String canonicalId, MedicationRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::recordMedication).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_MEDICATION", canonicalId,
        "site=" + rec.site() + " ien=" + rec.ien() + " drug=" + rec.drug());
    return res;
  }

  @Post("/clinical/{canonicalId}/labs")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeLab(String canonicalId, LabRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::recordLab).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_LAB", canonicalId,
        "site=" + rec.site() + " test=" + rec.test());
    return res;
  }

  @Post("/clinical/{canonicalId}/orders")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeOrder(String canonicalId, OrderRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::placeOrder).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_ORDER", canonicalId,
        "site=" + rec.site() + " ien=" + rec.ien() + " pkg=" + rec.pkg());
    return res;
  }

  @Post("/clinical/{canonicalId}/notes")
  public io.vistaakka.domain.ClinicalModels.UnifiedChart writeNote(String canonicalId, NoteRecord rec) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = componentClient.forEventSourcedEntity(canonicalId).method(PatientChartEntity::recordNote).invoke(rec);
    recordClinicalAudit(claims, "CLINICAL_WRITE_NOTE", canonicalId,
        "site=" + rec.site() + " ien=" + rec.ien() + " title=" + rec.title());
    return res;
  }
}

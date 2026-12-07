package io.vistaakka.api;

import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.Get;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.annotations.http.Post;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.http.AbstractHttpEndpoint;
import io.vistaakka.application.HipaaAuditLogEntity;
import io.vistaakka.wave2.BillingEntity;
import io.vistaakka.wave2.ConsultsEntity;
import io.vistaakka.wave2.EncounterEntity;
import io.vistaakka.wave2.ImagingEntity;
import io.vistaakka.wave2.ProstheticsEntity;
import io.vistaakka.wave2.RadiologyEntity;
import io.vistaakka.wave2.SchedulingEntity;
import io.vistaakka.wave2.SurgeryEntity;
import io.vistaakka.wave2.Wave2Domain.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** HTTP Endpoint exposing all 8 Wave 2 Akka Event Sourced Entities (SD, RA, GMRC, MAG, IB, RMPR, SRO, PX/AUPN). */
@HttpEndpoint("/api/wave2")
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
public class Wave2ClinicalEndpoint extends AbstractHttpEndpoint {

  private final ComponentClient client;

  public Wave2ClinicalEndpoint(ComponentClient client) {
    this.client = client;
  }

  private void recordWave2Audit(
      HipaaJwtAuth.PrincipalClaims claims, String action, String resourceId, String summary) {
    String tp = requestContext().requestHeader("traceparent").map(h -> h.value()).orElse("");
    client.forEventSourcedEntity("audit-" + UUID.randomUUID())
        .method(HipaaAuditLogEntity::record)
        .invoke(new HipaaAuditLogEntity.RecordAuditCommand(
            claims.sub(), claims.role(), claims.station(), action, resourceId, "ALLOW", tp, summary));
  }

  @Get("/catalog")
  public Map<String, Object> catalog() {
    return Map.of(
        "count", 8,
        "modules", List.of(
            Map.of("prefix", "SD", "entity", "vista-sd-scheduling", "fileman", "^SC / ^DPT(\"S\")"),
            Map.of("prefix", "RA", "entity", "vista-ra-radiology", "fileman", "^RADPT (#70)"),
            Map.of("prefix", "GMRC", "entity", "vista-gmrc-consults", "fileman", "^GMR(123)"),
            Map.of("prefix", "MAG", "entity", "vista-mag-imaging", "fileman", "^MAG(2005)"),
            Map.of("prefix", "IB", "entity", "vista-ib-billing", "fileman", "^DGCR(399)"),
            Map.of("prefix", "RMPR", "entity", "vista-rmpr-prosthetics", "fileman", "^RMPR(660)"),
            Map.of("prefix", "SRO", "entity", "vista-sro-surgery", "fileman", "^SRF (#130)"),
            Map.of("prefix", "PX/AUPN", "entity", "vista-px-encounter", "fileman", "^AUPNVSIT (#9000010, VA+IHS RPMS)")
        ));
  }

  @Post("/sd/appointments")
  public Appointment bookAppt(Appointment a) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(a.appointmentId()).method(SchedulingEntity::book).invoke(a);
    recordWave2Audit(claims, "WAVE2_SD_BOOK_APPOINTMENT", a.appointmentId(), "patient=" + a.canonicalPatientId());
    return res;
  }

  @Get("/sd/appointments/{id}")
  public Appointment getAppt(String id) {
    return client.forEventSourcedEntity(id).method(SchedulingEntity::get).invoke();
  }

  @Post("/ra/exams")
  public RadiologyExam registerExam(RadiologyExam e) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(e.examId()).method(RadiologyEntity::register).invoke(e);
    recordWave2Audit(claims, "WAVE2_RA_REGISTER_EXAM", e.examId(), "patient=" + e.canonicalPatientId());
    return res;
  }

  @Get("/ra/exams/{id}")
  public RadiologyExam getExam(String id) {
    return client.forEventSourcedEntity(id).method(RadiologyEntity::get).invoke();
  }

  @Post("/gmrc/consults")
  public Consult requestConsult(Consult c) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(c.consultId()).method(ConsultsEntity::request).invoke(c);
    recordWave2Audit(claims, "WAVE2_GMRC_REQUEST_CONSULT", c.consultId(), "patient=" + c.canonicalPatientId());
    return res;
  }

  @Get("/gmrc/consults/{id}")
  public Consult getConsult(String id) {
    return client.forEventSourcedEntity(id).method(ConsultsEntity::get).invoke();
  }

  @Post("/mag/studies")
  public ImagingStudy captureStudy(ImagingStudy s) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(s.studyId()).method(ImagingEntity::capture).invoke(s);
    recordWave2Audit(claims, "WAVE2_MAG_CAPTURE_STUDY", s.studyId(), "patient=" + s.canonicalPatientId());
    return res;
  }

  @Post("/ib/claims")
  public BillingClaim createClaim(BillingClaim c) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(c.claimId()).method(BillingEntity::create).invoke(c);
    recordWave2Audit(claims, "WAVE2_IB_CREATE_CLAIM", c.claimId(), "patient=" + c.canonicalPatientId());
    return res;
  }

  @Post("/rmpr/orders")
  public ProstheticsOrder createProsthetics(ProstheticsOrder o) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(o.orderId()).method(ProstheticsEntity::create).invoke(o);
    recordWave2Audit(claims, "WAVE2_RMPR_CREATE_ORDER", o.orderId(), "patient=" + o.canonicalPatientId());
    return res;
  }

  @Post("/sro/cases")
  public SurgeryCase scheduleSurgery(SurgeryCase sc) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(sc.caseId()).method(SurgeryEntity::schedule).invoke(sc);
    recordWave2Audit(claims, "WAVE2_SRO_SCHEDULE_CASE", sc.caseId(), "patient=" + sc.canonicalPatientId());
    return res;
  }

  @Post("/px/encounters")
  public Encounter recordEncounter(Encounter e) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    var res = client.forEventSourcedEntity(e.visitId()).method(EncounterEntity::record).invoke(e);
    recordWave2Audit(claims, "WAVE2_PX_RECORD_ENCOUNTER", e.visitId(), "patient=" + e.canonicalPatientId());
    return res;
  }

  @Get("/px/encounters/{id}")
  public Encounter getEncounter(String id) {
    return client.forEventSourcedEntity(id).method(EncounterEntity::get).invoke();
  }
}

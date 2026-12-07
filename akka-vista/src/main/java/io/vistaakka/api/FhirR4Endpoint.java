package io.vistaakka.api;

import akka.http.javadsl.model.StatusCodes;
import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.Get;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.http.AbstractHttpEndpoint;
import akka.javasdk.http.HttpException;
import io.vistaakka.application.PatientChartEntity;
import io.vistaakka.domain.ClinicalModels;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Live HL7 FHIR R4 interoperability endpoint projected directly from event-sourced PatientChartEntity.
 * Exposes Patient, AllergyIntolerance, Observation (vitals + LOINC labs), and MedicationRequest (RxNorm).
 */
@HttpEndpoint("/fhir/r4")
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
public class FhirR4Endpoint extends AbstractHttpEndpoint {

  private final ComponentClient componentClient;

  public FhirR4Endpoint(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  @Get("/Patient/{id}")
  public Map<String, Object> getPatient(String id) {
    var chart = componentClient.forEventSourcedEntity(id)
        .method(PatientChartEntity::getChart).invoke();
    if (chart.siteIdentities().isEmpty() && chart.primaryName().isBlank()) {
      throw HttpException.error(StatusCodes.NOT_FOUND, "FHIR R4 Patient not found: " + id);
    }
    var primary = chart.siteIdentities().isEmpty() ? null : chart.siteIdentities().get(0);
    String[] nameParts = chart.primaryName().split(",", 2);
    String family = nameParts.length > 0 ? nameParts[0].trim() : chart.primaryName();
    List<String> given = nameParts.length > 1
        ? List.of(nameParts[1].trim().split("\\s+"))
        : List.of();

    List<Map<String, Object>> identifiers = new ArrayList<>();
    if (chart.icn() != null && !chart.icn().isBlank()) {
      identifiers.add(Map.of(
          "use", "official",
          "system", "http://va.gov/identifiers/icn",
          "value", chart.icn()));
    }
    for (var s : chart.siteIdentities()) {
      identifiers.add(Map.of(
          "use", "secondary",
          "system", "urn:va:station:" + s.station() + ":dfn",
          "value", s.dfn()));
    }

    Map<String, Object> out = new LinkedHashMap<>();
    out.put("resourceType", "Patient");
    out.put("id", chart.canonicalId());
    out.put("meta", Map.of(
        "versionId", String.valueOf(chart.eventSequence()),
        "profile", List.of("http://hl7.org/fhir/us/core/StructureDefinition/us-core-patient")));
    out.put("active", !chart.merged());
    out.put("identifier", identifiers);
    out.put("name", List.of(Map.of("use", "official", "family", family, "given", given, "text", chart.primaryName())));
    out.put("gender", mapGender(chart.sex()));
    out.put("birthDate", fmToIsoDate(chart.dobFm()));
    if (primary != null) {
      out.put("address", List.of(Map.of("city", primary.city(), "state", primary.state(), "country", "US")));
      out.put("managingOrganization", Map.of("display", primary.facility() + " (Station " + primary.station() + ")"));
    }
    return out;
  }

  @Get("/AllergyIntolerance")
  public Map<String, Object> searchAllergies() {
    String patientId = requestContext().queryParams().getString("patient").orElse("");
    if (patientId.isBlank()) {
      throw HttpException.error(StatusCodes.BAD_REQUEST, "Query parameter 'patient' is required");
    }
    var chart = componentClient.forEventSourcedEntity(patientId)
        .method(PatientChartEntity::getChart).invoke();
    List<Map<String, Object>> entries = new ArrayList<>();
    for (var a : chart.allergies()) {
      Map<String, Object> res = new LinkedHashMap<>();
      res.put("resourceType", "AllergyIntolerance");
      res.put("id", a.site() + "-" + a.ien());
      res.put("clinicalStatus", Map.of("coding", List.of(Map.of(
          "system", "http://terminology.hl7.org/CodeSystem/allergyintolerance-clinical",
          "code", "active"))));
      res.put("criticality", "SEVERE".equalsIgnoreCase(a.severity()) ? "high" : "low");
      res.put("code", Map.of("text", a.reactant()));
      res.put("patient", Map.of("reference", "Patient/" + chart.canonicalId(), "display", chart.primaryName()));
      res.put("recordedDate", fmToIsoDate(a.observedFm()));
      res.put("reaction", List.of(Map.of(
          "manifestation", List.of(Map.of("text", a.symptom())),
          "severity", mapSeverity(a.severity()))));
      res.put("note", List.of(Map.of(
          "text", "Provenance: " + a.site() + " Station " + a.station() + " ^GMR(120.8," + a.ien() + ")")));
      entries.add(Map.of("fullUrl", "urn:vista:allergy:" + a.site() + ":" + a.ien(), "resource", res));
    }
    return bundle(entries);
  }

  @Get("/Observation")
  public Map<String, Object> searchObservations() {
    String patientId = requestContext().queryParams().getString("patient").orElse("");
    if (patientId.isBlank()) {
      throw HttpException.error(StatusCodes.BAD_REQUEST, "Query parameter 'patient' is required");
    }
    var chart = componentClient.forEventSourcedEntity(patientId)
        .method(PatientChartEntity::getChart).invoke();
    List<Map<String, Object>> entries = new ArrayList<>();
    for (var v : chart.vitals()) {
      Map<String, Object> res = new LinkedHashMap<>();
      res.put("resourceType", "Observation");
      res.put("id", "vital-" + v.site() + "-" + v.ien());
      res.put("status", "final");
      res.put("category", List.of(Map.of("coding", List.of(Map.of(
          "system", "http://terminology.hl7.org/CodeSystem/observation-category",
          "code", "vital-signs", "display", "Vital Signs")))));
      res.put("code", Map.of("text", v.type()));
      res.put("subject", Map.of("reference", "Patient/" + chart.canonicalId()));
      res.put("effectiveDateTime", fmToIsoDate(v.takenFm()));
      res.put("valueString", v.rate() + (v.units() == null || v.units().isBlank() ? "" : " " + v.units()));
      entries.add(Map.of("fullUrl", "urn:vista:vital:" + v.site() + ":" + v.ien(), "resource", res));
    }
    for (var l : chart.labs()) {
      Map<String, Object> res = new LinkedHashMap<>();
      res.put("resourceType", "Observation");
      res.put("id", "lab-" + l.site() + "-" + l.idt());
      res.put("status", "final");
      res.put("category", List.of(Map.of("coding", List.of(Map.of(
          "system", "http://terminology.hl7.org/CodeSystem/observation-category",
          "code", "laboratory", "display", "Laboratory")))));
      res.put("code", Map.of(
          "coding", List.of(Map.of("system", "http://loinc.org", "code", l.loinc(), "display", l.test())),
          "text", l.test()));
      res.put("subject", Map.of("reference", "Patient/" + chart.canonicalId()));
      res.put("valueString", l.value() + " " + l.units());
      if (l.flag() != null && !l.flag().isBlank()) {
        res.put("interpretation", List.of(Map.of("text", l.flag())));
      }
      entries.add(Map.of("fullUrl", "urn:vista:lab:" + l.site() + ":" + l.idt(), "resource", res));
    }
    return bundle(entries);
  }

  @Get("/MedicationRequest")
  public Map<String, Object> searchMedications() {
    String patientId = requestContext().queryParams().getString("patient").orElse("");
    if (patientId.isBlank()) {
      throw HttpException.error(StatusCodes.BAD_REQUEST, "Query parameter 'patient' is required");
    }
    var chart = componentClient.forEventSourcedEntity(patientId)
        .method(PatientChartEntity::getChart).invoke();
    List<Map<String, Object>> entries = new ArrayList<>();
    for (var m : chart.medications()) {
      Map<String, Object> res = new LinkedHashMap<>();
      res.put("resourceType", "MedicationRequest");
      res.put("id", m.site() + "-" + m.ien());
      res.put("status", "ACTIVE".equalsIgnoreCase(m.status()) ? "active" : "completed");
      res.put("intent", "order");
      res.put("medicationCodeableConcept", Map.of(
          "coding", List.of(Map.of(
              "system", "http://www.nlm.nih.gov/research/umls/rxnorm",
              "code", m.rxnorm() == null ? "" : m.rxnorm(),
              "display", m.drug())),
          "text", m.drug()));
      res.put("subject", Map.of("reference", "Patient/" + chart.canonicalId()));
      res.put("dosageInstruction", List.of(Map.of("text", m.sig())));
      res.put("note", List.of(Map.of(
          "text", "Provenance: " + m.site() + " Station " + m.station() + " ^PSRX(" + m.ien() + ") Rx#" + m.rxNumber())));
      entries.add(Map.of("fullUrl", "urn:vista:rx:" + m.site() + ":" + m.ien(), "resource", res));
    }
    return bundle(entries);
  }

  private static Map<String, Object> bundle(List<Map<String, Object>> entries) {
    Map<String, Object> b = new LinkedHashMap<>();
    b.put("resourceType", "Bundle");
    b.put("type", "searchset");
    b.put("total", entries.size());
    b.put("entry", entries);
    return b;
  }

  private static String mapGender(String sex) {
    if ("M".equalsIgnoreCase(sex)) return "male";
    if ("F".equalsIgnoreCase(sex)) return "female";
    return "unknown";
  }

  private static String mapSeverity(String sev) {
    if (sev == null) return "mild";
    return switch (sev.toUpperCase()) {
      case "SEVERE" -> "severe";
      case "MODERATE" -> "moderate";
      default -> "mild";
    };
  }

  private static String fmToIsoDate(String fm) {
    if (fm == null || fm.length() < 7) return "1970-01-01";
    String dp = fm.contains(".") ? fm.substring(0, fm.indexOf('.')) : fm;
    if (dp.length() < 7) return "1970-01-01";
    try {
      int year = Integer.parseInt(dp.substring(0, 3)) + 1700;
      String mm = dp.substring(3, 5);
      String dd = dp.substring(5, 7);
      return String.format("%04d-%s-%s", year, mm, dd);
    } catch (NumberFormatException ex) {
      return "1970-01-01";
    }
  }
}

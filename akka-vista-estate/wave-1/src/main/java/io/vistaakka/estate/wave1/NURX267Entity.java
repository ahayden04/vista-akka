package io.vistaakka.estate.wave1;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.TypeName;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Akka SDK 3.7.3 Event Sourced Entity for VistA Package:
 *   Prefix: NURX | Name: Nursing Patches | ^DIC(9.4) IEN: 267 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 54 total ^DD fields) | Primary File: #210 (^NURSF(210,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-nurx-267")
public class NURX267Entity extends EventSourcedEntity<NURX267Entity.State, NURX267Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("210:^NURSF(210,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "210";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 54;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("210", buildSchema_210());
    return Map.copyOf(map);
  }

  private static void addFields_210_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EMPLOYEE NAME", "employeeName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY SERVICE POSITION", "primaryServicePosition", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCATION PRIMARY PRODUCT LINE", "locationPrimaryProductLine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "SVC POS PRIMARY PRODUCT LINE", "svcPosPrimaryProductLine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIMARY FACILITY", "primaryFacility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TOTAL ASSIGNMENT FTEE", "totalAssignmentFtee", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INTERMITTENT", "R:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("6", "LOCATION", "location", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "ASSIGN TOUR OF DUTY", "assignTourOfDuty", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "GRADE/STEP CODE", "gradeStepCode", "POINTER", "7", "1", "211.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.7", "UNIFORM ALLOWANCE", "uniformAllowance", "SET_OF_CODES", "13", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SEX", "sex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOME ADDRESS", "homeAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HOME CITY", "homeCity", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "HOME STATE", "homeState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "HOME ZIP CODE", "homeZipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "MAILING ADDRESS", "mailingAddress", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.35", "MAILING ADDRESS 2", "mailingAddress2", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "MAILING ADDRESS 3", "mailingAddress3", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "MAILING CITY", "mailingCity", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "MAILING STATE", "mailingState", "POINTER", "15", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.9", "MAILING ZIP CODE", "mailingZipCode", "STRING", "15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TELEPHONE NUMBER", "telephoneNumber", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NAME OF EMERGENCY CONTACT", "nameOfEmergencyContact", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STATE ISSUING LICENSE", "stateIssuingLicense", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "VETERAN PREFERENCE", "veteranPreference", "SET_OF_CODES", "0", "8", "", List.of("0:NO SERVICE", "1:NONE", "2:5 PT.", "3:10 PT. DISAB.", "4:10 PT. COMP.", "5:10 PT. OTHER", "6:10 PT./30% COMP"), false));
    list.add(new FileManDD.FieldSpec("17", "STATION ENTRY ON DUTY DATE", "stationEntryOnDutyDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "VA EMPLOYMENT STARTING DATE", "vaEmploymentStartingDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SERVICE COMPUTATION DATE", "serviceComputationDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "END OF PROBATIONARY PERIOD", "endOfProbationaryPeriod", "DATE_FM", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.61", "DATE OF PROMOTION", "dateOfPromotion", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.86", "NPSB", "npsb", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.3", "PROFESSIONAL EDUCATION", "professionalEducation", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.5", "HIGHEST NURSING DEGREE", "highestNursingDegree", "POINTER", "17", "1", "212.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.51", "HIGHEST NURSING CODE", "highestNursingCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.7", "HIGHEST ACADEMIC DEGREE", "highestAcademicDegree", "POINTER", "17", "2", "212.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.71", "HIGHEST ACADEMIC CODE", "highestAcademicCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "PROFESSIONAL EXPERIENCE", "professionalExperience", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.1", "FACULTY", "faculty", "SET_OF_CODES", "15", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("23.2", "FACULTY APPOINTMENT", "facultyAppointment", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "INSTITUTION", "institution", "STRING", "15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "NATIONAL CERTIFICATION", "nationalCertification", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MILITARY EXPERIENCE", "militaryExperience", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "MILITARY STATUS", "militaryStatus", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "*CONTINUING EDUCATION PROGRAM", "continuingEducationProgram", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "*MANDATORY INSERVICE PROGRAM", "mandatoryInserviceProgram", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.1", "MI REVIEW GROUP", "miReviewGroup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PRIVILEGES", "privileges", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SERVICE CATEGORY", "serviceCategory", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "SALARY", "salary", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("620001", "LOCL FIELD", "loclField", "STRING", "620001", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_210() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_210_0(list);
    return new FileManDD.FileSchema("210", "NURS STAFF", "^NURSF(210,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(210) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String employeeName,
      String status,
      String vaEmploymentStartingDate,
      String stationEntryOnDutyDate,
      String veteranPreference,
      String gradeStepCode,
      String uniformAllowance,
      String mailingAddress,
      String mailingAddress2,
      String mailingAddress3,
      String mailingCity,
      String mailingState,
      String mailingZipCode,
      String endOfProbationaryPeriod,
      String highestNursingDegree,
      String highestAcademicDegree,
      String faculty,
      String institution,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "210",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("7", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("13", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("13", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("17", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("17", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("15", ""), "10"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (employeeName != null && !employeeName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, employeeName);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, status);
      if (vaEmploymentStartingDate != null && !vaEmploymentStartingDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, vaEmploymentStartingDate);
      if (stationEntryOnDutyDate != null && !stationEntryOnDutyDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, stationEntryOnDutyDate);
      if (veteranPreference != null && !veteranPreference.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, veteranPreference);
      if (gradeStepCode != null && !gradeStepCode.isEmpty()) byNode.computeIfAbsent("7", k -> new LinkedHashMap<>()).put(1, gradeStepCode);
      if (uniformAllowance != null && !uniformAllowance.isEmpty()) byNode.computeIfAbsent("13", k -> new LinkedHashMap<>()).put(3, uniformAllowance);
      if (mailingAddress != null && !mailingAddress.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(1, mailingAddress);
      if (mailingAddress2 != null && !mailingAddress2.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(2, mailingAddress2);
      if (mailingAddress3 != null && !mailingAddress3.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(3, mailingAddress3);
      if (mailingCity != null && !mailingCity.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(4, mailingCity);
      if (mailingState != null && !mailingState.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(5, mailingState);
      if (mailingZipCode != null && !mailingZipCode.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(6, mailingZipCode);
      if (endOfProbationaryPeriod != null && !endOfProbationaryPeriod.isEmpty()) byNode.computeIfAbsent("13", k -> new LinkedHashMap<>()).put(2, endOfProbationaryPeriod);
      if (highestNursingDegree != null && !highestNursingDegree.isEmpty()) byNode.computeIfAbsent("17", k -> new LinkedHashMap<>()).put(1, highestNursingDegree);
      if (highestAcademicDegree != null && !highestAcademicDegree.isEmpty()) byNode.computeIfAbsent("17", k -> new LinkedHashMap<>()).put(2, highestAcademicDegree);
      if (faculty != null && !faculty.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(9, faculty);
      if (institution != null && !institution.isEmpty()) byNode.computeIfAbsent("15", k -> new LinkedHashMap<>()).put(10, institution);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }

  public record RecordEntry(String fileNum, String ien, String site, Map<String, String> fields) {}

  public record RawFileManNodeCommand(String fileNum, String ien, String site, Map<String, String> rawNodes) {}

  public record RpcCommand(String rpcName, String site, String outcome) {}

  public record State(
      String entityId,
      String packagePrefix,
      int packageIen,
      long eventSeq,
      Map<String, PrimaryRecord> primaryRecords,
      Map<String, RecordEntry> records,
      List<String> executedRpcs) {

    public static State empty(String id) {
      return new State(id, "NURX", 267, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nurx-267-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nurx-267-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nurx-267-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NURX267Entity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public State emptyState() {
    return State.empty(entityId);
  }

  public Effect<State> upsertPrimary(PrimaryRecord rec) {
    if (rec == null || rec.ien() == null || rec.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    return effects().persist(new Event.PrimaryRecordUpserted(rec)).thenReply(s -> s);
  }

  public Effect<State> ingestRawFileManNodes(RawFileManNodeCommand cmd) {
    if (cmd == null || cmd.ien() == null || cmd.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    String fnum = (cmd.fileNum() == null || cmd.fileNum().isBlank()) ? PRIMARY_FILE_NUM : cmd.fileNum();
    if (PRIMARY_FILE_NUM.equals(fnum)) {
      PrimaryRecord parsed = PrimaryRecord.fromFileManNodes(cmd.ien(), cmd.site(), cmd.rawNodes());
      return effects().persist(new Event.PrimaryRecordUpserted(parsed)).thenReply(s -> s);
    }
    FileManDD.FileSchema schema = FILE_SCHEMAS.get(fnum);
    Map<String, String> fields = (schema != null) ? schema.parseRawNodes(cmd.rawNodes()) : cmd.rawNodes();
    return effects().persist(new Event.RecordUpserted(new RecordEntry(fnum, cmd.ien(), cmd.site(), fields))).thenReply(s -> s);
  }

  public Effect<State> upsertRecord(RecordEntry entry) {
    if (entry == null || entry.ien() == null || entry.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    FileManDD.FileSchema schema = FILE_SCHEMAS.get(entry.fileNum());
    if (schema != null) {
      List<String> errs = schema.validate(entry.fields());
      if (!errs.isEmpty()) {
        return effects().error("FileMan ^DD validation failed: " + String.join("; ", errs));
      }
    }
    return effects().persist(new Event.RecordUpserted(entry)).thenReply(s -> s);
  }

  public Effect<State> recordRpcCall(RpcCommand cmd) {
    if (cmd == null || cmd.rpcName() == null || cmd.rpcName().isBlank()) {
      return effects().error("RPC name is required");
    }
    return effects().persist(new Event.RpcExecuted(cmd.rpcName(), cmd.site(), cmd.outcome())).thenReply(s -> s);
  }

  public ReadOnlyEffect<State> getState() {
    return effects().reply(currentState());
  }

  @Override
  public State applyEvent(Event event) {
    var cur = currentState();
    return switch (event) {
      case Event.PrimaryRecordUpserted e -> {
        var next = new LinkedHashMap<>(cur.primaryRecords());
        next.put(e.record().site() + ":" + e.record().ien(), e.record());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            Map.copyOf(next), cur.records(), cur.executedRpcs());
      }
      case Event.RecordUpserted e -> {
        var next = new LinkedHashMap<>(cur.records());
        next.put(e.entry().site() + ":" + e.entry().fileNum() + ":" + e.entry().ien(), e.entry());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            cur.primaryRecords(), Map.copyOf(next), cur.executedRpcs());
      }
      case Event.RpcExecuted e -> {
        var list = new ArrayList<>(cur.executedRpcs());
        list.add(e.site() + ":" + e.rpcName() + "=" + e.outcome());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            cur.primaryRecords(), cur.records(), List.copyOf(list));
      }
    };
  }
}

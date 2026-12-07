package io.vistaakka.estate.wave2;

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
 *   Prefix: DGYA | Name: CPT/AMB PROCEDURE UPDATE | ^DIC(9.4) IEN: 209 | Wave: 2
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 92 total ^DD fields) | Primary File: #81 (^ICPT()
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-dgya-209")
public class DGYA209Entity extends EventSourcedEntity<DGYA209Entity.State, DGYA209Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("409.3:^SDWL(409.3,", "81:^ICPT(", "81.1:", "81.2:^DIC(81.2,", "81.3:");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "81";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 92;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("409.3", buildSchema_409_3());
    map.put("81", buildSchema_81());
    map.put("81.1", buildSchema_81_1());
    map.put("81.2", buildSchema_81_2());
    map.put("81.3", buildSchema_81_3());
    return Map.copyOf(map);
  }

  private static void addFields_409_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORIGINATING DATE", "originatingDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INSTITUTION", "institution", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TRANMISSION STATUS TO ACC", "tranmissionStatusToAcc", "SET_OF_CODES", "0", "4", "", List.of("0:NOT TRANSMITTED", "1:TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("3.1", "DATE OF TRANSMISSION", "dateOfTransmission", "MULTIPLE", "ACCDATE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WAIT LIST TYPE", "waitListType", "SET_OF_CODES", "0", "5", "", List.of("1:PCMM TEAM ASSIGNMENT", "2:PCMM POSITION ASSIGNMENT", "3:SERVICE/SPECIALITY", "4:SPECIFIC CLINIC"), true));
    list.add(new FileManDD.FieldSpec("5", "WL SPECIFIC TEAM", "wlSpecificTeam", "POINTER", "0", "6", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WL SPECIFIC POSITION", "wlSpecificPosition", "POINTER", "0", "7", "404.57", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WL SERVICE/SPECIALTY", "wlServiceSpecialty", "POINTER", "0", "8", "409.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WL SPECIFIC CLINIC", "wlSpecificClinic", "POINTER", "0", "9", "409.32", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.5", "WL SPECIFIC HOSPITAL LOCATION", "wlSpecificHospitalLocation", "POINTER", "0", "24", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "WL APPOINTMENT TYPE", "wlAppointmentType", "POINTER", "0", "26", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORIGINATING USER", "originatingUser", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRIORITY", "priority", "SET_OF_CODES", "0", "11", "", List.of("A:ASAP", "F:FUTURE"), true));
    list.add(new FileManDD.FieldSpec("10.5", "ENROLLMENT PRIORITY", "enrollmentPriority", "SET_OF_CODES", "0", "25", "", List.of("1:GROUP 1", "2:GROUP 2", "3:GROUP 3", "4:GROUP 4", "5:GROUP 5", "6:GROUP 6", "7:GROUP 7", "8:GROUP 8"), false));
    list.add(new FileManDD.FieldSpec("11", "REQUEST BY", "requestBy", "SET_OF_CODES", "0", "12", "", List.of("1:PROVIDER", "2:PATIENT"), true));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER", "provider", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SCHEDULED DATE OF APPT", "scheduledDateOfAppt", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "DATE APPT. MADE", "dateApptMade", "DATE_FM", "SDAPT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "APPT CLINIC", "apptClinic", "POINTER", "SDAPT", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "APPT INSTITUTION", "apptInstitution", "POINTER", "SDAPT", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "APPT STOP CODE", "apptStopCode", "POINTER", "SDAPT", "4", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "APPT CREDIT STOP CODE", "apptCreditStopCode", "POINTER", "SDAPT", "5", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.6", "APPT STATION NUMBER", "apptStationNumber", "STRING", "SDAPT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "APPT CLERK", "apptClerk", "POINTER", "SDAPT", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.8", "APPT STATUS", "apptStatus", "SET_OF_CODES", "SDAPT", "8", "", List.of("R:Scheduled/Kept", "I:Inpatient", "NS:No-Show", "NSR:No_Show, Rescheduled", "CP:Canceled by Patient", "CPR:Canceled by Patient, Rescheduled", "CC:Canceled by Clinic", "CCR:Canceled by Clinic, Rescheduled", "NT:No Action Taken"), false));
    list.add(new FileManDD.FieldSpec("14", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", "SC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SERVICE CONNECTED PRIORITY", "serviceConnectedPriority", "SET_OF_CODES", "SC", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DO NOT REMOVE DATE", "doNotRemoveDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "USER ENTERING NO REMOVE", "userEnteringNoRemove", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DO NOT REMOVE REASON", "doNotRemoveReason", "SET_OF_CODES", "DNR", "1", "", List.of("A:Appointment Criteria Not Met", "P:Patient wants another appointment", "PR:Provider wants another appointment", "O:Other"), false));
    list.add(new FileManDD.FieldSpec("18.1", "DO NOT REMOVE COMMENT", "doNotRemoveComment", "STRING", "DNR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE DISPOSITIONED", "dateDispositioned", "DATE_FM", "DIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DISPOSITIONED BY", "dispositionedBy", "POINTER", "DIS", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DISPOSITION", "disposition", "SET_OF_CODES", "DIS", "3", "", List.of("D:DEATH", "NC:REMOVED/NON-VA CARE", "SA:REMOVED/SCHEDULED-ASSIGNED", "CC:REMOVED/VA CONTRACT CARE", "NN:REMOVED/NO LONGER NECESSARY", "ER:ENTERED IN ERROR", "TR:TRANSFERRED", "CL:CHANGED CLINIC", "EA:REMOVED/EXTERNAL APP"), false));
    list.add(new FileManDD.FieldSpec("22", "DESIRED DATE OF APPOINTMENT", "desiredDateOfAppointment", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "CURRENT STATUS", "currentStatus", "SET_OF_CODES", "0", "17", "", List.of("O:OPEN", "C:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("24", "AUDIT POINTER", "auditPointer", "MULTIPLE", "AU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COMMENTS", "comments", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PACKAGE ORIGINATING", "packageOriginating", "SET_OF_CODES", "0", "19", "", List.of("SD:SCHEDULING", "PCMM:PCMM"), false));
    list.add(new FileManDD.FieldSpec("27", "EWL ENROLLEE STATUS", "ewlEnrolleeStatus", "SET_OF_CODES", "0", "20", "", List.of("N:NEW", "E:ESTABLISHED", "P:PRIOR", "U:UNDETERMINED"), false));
    list.add(new FileManDD.FieldSpec("27.1", "EWL ENROLLEE DATE USED", "ewlEnrolleeDateUsed", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.2", "EWL ENROLLEE DATABASE FILE", "ewlEnrolleeDatabaseFile", "SET_OF_CODES", "1", "4", "", List.of("0:NONE", "1:TREATING FACILITY", "2:PATIENT ENROLLMENT", "3:OUTPATIENT ENCOUNTER", "4:KLF DOWNLOAD"), false));
    list.add(new FileManDD.FieldSpec("28", "EDITING USER", "editingUser", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "REOPEN REASON", "reopenReason", "SET_OF_CODES", "1", "1", "", List.of("CC:INACTIVATED CLINIC", "CA:CANCELED APPOINTMENT", "DE:DATE OF DEATH ERROR", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("30", "REOPEN COMMENT", "reopenComment", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "REJECTION FLAG", "rejectionFlag", "SET_OF_CODES", "FLAGS", "2", "", List.of("1:REJECTED"), false));
    list.add(new FileManDD.FieldSpec("33", "SCHEDULING REMINDER FLAG", "schedulingReminderFlag", "SET_OF_CODES", "FLAGS", "3", "", List.of("Y:TICKLER FLAG"), false));
    list.add(new FileManDD.FieldSpec("34", "INTRA TRANSFER FLAG", "intraTransferFlag", "SET_OF_CODES", "FLAGS", "4", "", List.of("1:INTRA TRANSFER FLAG"), false));
    list.add(new FileManDD.FieldSpec("36", "120 DAYS FIELD", "f36_120DaysField", "SET_OF_CODES", "FLAGS", "6", "", List.of("1:NO APPOINTMENT", "2:WITH APPOINTMENT"), false));
    list.add(new FileManDD.FieldSpec("37", "CHANGED CLINIC PARENT POINTER", "changedClinicParentPointer", "POINTER", "0", "22", "409.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "MULTI TEAM FLAG", "multiTeamFlag", "SET_OF_CODES", "FLAGS", "5", "", List.of("1:MULTI TEAM LOCATION", "0:SINGL TEAM LOCATION"), false));
    list.add(new FileManDD.FieldSpec("39", "120 DAY APPT CREATED", "f39_120DayApptCreated", "SET_OF_CODES", "FLAGS", "1", "", List.of("1:APPT CREATED"), false));
    list.add(new FileManDD.FieldSpec("44", "PATIENT CONTACT", "patientContact", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "VS AUDIT", "vsAudit", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(56);
    addFields_409_3_0(list);
    return new FileManDD.FileSchema("409.3", "SD WAIT LIST", "^SDWL(409.3,", List.copyOf(list));
  }

  private static void addFields_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT CATEGORY", "cptCategory", "POINTER", "0", "3", "81.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE CODE"), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE", "source", "SET_OF_CODES", "0", "6", "", List.of("C:CPT", "H:HCPCS", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE DATE", "activeDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "AGE(LOW)", "ageLow", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "AGE(HIGH)", "ageHigh", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "SEX", "sex", "SET_OF_CODES", "10", "3", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SHORT NAME (VERSIONED)", "shortNameVersioned", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DESCRIPTION (VERSIONED)", "descriptionVersioned", "MULTIPLE", "62", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_81_0(list);
    return new FileManDD.FileSchema("81", "CPT", "^ICPT(", List.copyOf(list));
  }

  private static void addFields_81_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY NAME", "categoryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF CATEGORY", "typeOfCategory", "SET_OF_CODES", "0", "2", "", List.of("m:MAJOR CATEGORY", "s:SUB-CATEGORY"), false));
    list.add(new FileManDD.FieldSpec("3", "MAJOR CATEGORY", "majorCategory", "POINTER", "0", "3", "81.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BEGIN CPT RANGE", "beginCptRange", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "END CPT RANGE", "endCptRange", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE", "source", "SET_OF_CODES", "0", "6", "", List.of("C:CPT", "H:HCPCS"), false));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_81_1_0(list);
    return new FileManDD.FileSchema("81.1", "CPT CATEGORY", "", List.copyOf(list));
  }

  private static void addFields_81_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISTRIBUTION DATE", "distributionDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SIGNON COPYRIGHT MESSAGE", "signonCopyrightMessage", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_81_2_0(list);
    return new FileManDD.FileSchema("81.2", "CPT COPYRIGHT", "^DIC(81.2,", List.copyOf(list));
  }

  private static void addFields_81_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODIFIER", "modifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SOURCE", "source", "SET_OF_CODES", "0", "4", "", List.of("C:CPT", "H:HCPCS", "V:VA NATIONAL"), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "5", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE DATE", "activeDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RANGE", "range", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "NAME (VERSIONED)", "nameVersioned", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DESCRIPTION (VERSIONED)", "descriptionVersioned", "MULTIPLE", "62", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_81_3_0(list);
    return new FileManDD.FileSchema("81.3", "CPT MODIFIER", "", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(81) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String cptCode,
      String shortName,
      String cptCategory,
      String inactiveFlag,
      String source,
      String inactiveDate,
      String activeDate,
      Double ageLow,
      Double ageHigh,
      String sex,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "81",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (cptCode != null && !cptCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, cptCode);
      if (shortName != null && !shortName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, shortName);
      if (cptCategory != null && !cptCategory.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, cptCategory);
      if (inactiveFlag != null && !inactiveFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactiveFlag);
      if (source != null && !source.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, source);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, inactiveDate);
      if (activeDate != null && !activeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, activeDate);
      if (ageLow != null) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(1, String.valueOf(ageLow));
      if (ageHigh != null) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(2, String.valueOf(ageHigh));
      if (sex != null && !sex.isEmpty()) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(3, sex);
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
      return new State(id, "DGYA", 209, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgya-209-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgya-209-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgya-209-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYA209Entity(EventSourcedEntityContext context) {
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

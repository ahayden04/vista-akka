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
 *   Prefix: RG | Name: CLINICAL INFO RESOURCE NETWORK | ^DIC(9.4) IEN: 525 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 98 total ^DD fields) | Primary File: #991.1 (^RGHL7(991.1,)
 *   Mapped RPCs: 5 | MUMPS Routines: 123
 */
@Component(id = "vista-rg-525")
public class RG525Entity extends EventSourcedEntity<RG525Entity.State, RG525Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("990.8:^RGSITE(\"COR\",", "991.1:^RGHL7(991.1,", "991.11:^RGHL7(991.11,", "991.8:^RGSITE(991.8,", "995:^RGEQASN(", "995.1:^RGEQEXC(", "995.2:^RGSTAT(995.2,");
  public static final List<String> MAPPED_RPCS = List.of("RG REMOTE HL7 TASK", "RG REM ACTIVITY", "RG PRIMARY VIEW REJECT", "RG VIEW VISTA EXCEPTIONS", "RG PRIMARY VIEW FROM MPI");
  public static final String PRIMARY_FILE_NUM = "991.1";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 98;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("990.8", buildSchema_990_8());
    map.put("991.1", buildSchema_991_1());
    map.put("991.11", buildSchema_991_11());
    map.put("991.8", buildSchema_991_8());
    map.put("995", buildSchema_995());
    map.put("995.1", buildSchema_995_1());
    map.put("995.2", buildSchema_995_2());
    return Map.copyOf(map);
  }

  private static void addFields_990_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "PACKAGE MANAGER MAIL GROUP", "packageManagerMailGroup", "POINTER", "0", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RECENT RESULTS INDEX RETENTION", "recentResultsIndexRetention", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACCESS LOG RETENTION", "accessLogRetention", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSMITTED RESULT RETENTION", "transmittedResultRetention", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXCEPTION LOG RETENTION", "exceptionLogRetention", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SUPPRESS EXCEPTION ALERTS?", "suppressExceptionAlerts", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "MINIMAL EXCEPTION LOGGING?", "minimalExceptionLogging", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "STANDARD TIMEZONE", "standardTimezone", "POINTER", "TZ", "1", "4.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DST TIMEZONE", "dstTimezone", "POINTER", "TZ", "2", "4.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_990_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_990_8_0(list);
    return new FileManDD.FileSchema("990.8", "CIRN REPOSITORY SITE PARAMETER", "^RGSITE(\"COR\",", List.copyOf(list));
  }

  private static void addFields_991_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "START", "start", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "STOP", "stop", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "COMPLETION STATUS", "completionStatus", "SET_OF_CODES", "0", "4", "", List.of("0:SUCCESS", "1:FAILURE"), false));
    list.add(new FileManDD.FieldSpec("2", "EXCEPTION", "exception", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MESSAGE", "message", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PARAMETER", "parameter", "STRING", "2", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EVENT CLASS", "eventClass", "POINTER", "0", "6", "995", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_991_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_991_1_0(list);
    return new FileManDD.FileSchema("991.1", "CIRN HL7 EXCEPTION LOG", "^RGHL7(991.1,", List.copyOf(list));
  }

  private static void addFields_991_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEVERITY", "severity", "SET_OF_CODES", "0", "2", "", List.of("0:INFORMATIONAL", "1:MINOR", "2:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("2", "ACTION", "action", "SET_OF_CODES", "0", "3", "", List.of("0:NONE", "1:MAIL", "2:ALERT", "3:MPI EXCEPTION HANDLER"), false));
    list.add(new FileManDD.FieldSpec("3", "COUNT", "count", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MAIL GROUP", "mailGroup", "POINTER", "0", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TEXT", "text", "STRING", "10", "E1,100", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SECURITY KEY", "securityKey", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DESCRIPTION", "description", "WORD_PROCESSING", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_991_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_991_11_0(list);
    return new FileManDD.FileSchema("991.11", "CIRN HL7 EXCEPTION TYPE", "^RGHL7(991.11,", List.copyOf(list));
  }

  private static void addFields_991_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PARAMETER NUMBER", "parameterNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CMOR REQUEST CHANGE", "cmorRequestChange", "SET_OF_CODES", "0", "2", "", List.of("0:MANUAL", "1:AUTOMATIC"), true));
    list.add(new FileManDD.FieldSpec(".03", "NEW REQUEST MAILGROUP", "newRequestMailgroup", "POINTER", "0", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LOCAL/MISSING DATE LAST RAN", "localMissingDateLastRan", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTO ACCEPT DEMOGRAPHICS", "autoAcceptDemographics", "SET_OF_CODES", "1", "1", "", List.of("1:AUTO ACCEPT", "0:NOT AUTO ACCEPT"), false));
    list.add(new FileManDD.FieldSpec("12", "MPI/PD SEEDING COMP DATE/TIME", "mpiPdSeedingCompDateTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MPI/PD DATA COMPARE COMP DATE", "mpiPdDataCompareCompDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MPI/PD DATE LAST TREATED", "mpiPdDateLastTreated", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STOP MPI/PD MESSAGING", "stopMpiPdMessaging", "SET_OF_CODES", "1", "6", "", List.of("1:SEND MESSAGES", "0:STOP MESSAGES", "2:SUSPEND MESSAGES"), true));
    list.add(new FileManDD.FieldSpec("17", "PRIMARY CARE CLINIC STOPS", "primaryCareClinicStops", "MULTIPLE", "PC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CMOR LAST PATIENT PROCESSED", "cmorLastPatientProcessed", "POINTER", "CMOR", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CMOR INIT STARTED DATE/TIME", "cmorInitStartedDateTime", "DATE_FM", "CMOR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CMOR INIT STOPPED DATE/TIME", "cmorInitStoppedDateTime", "DATE_FM", "CMOR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CMOR INIT MANUAL STOP", "cmorInitManualStop", "SET_OF_CODES", "CMOR", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "CMOR DAILY START TIME", "cmorDailyStartTime", "STRING", "CMOR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CMOR DAILY STOP TIME", "cmorDailyStopTime", "STRING", "CMOR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CMOR INIT STATUS", "cmorInitStatus", "SET_OF_CODES", "CMOR", "7", "", List.of("R:RUNNING", "SN:SUCCESSFULLY COMPLETED", "SM:STOPPED MANUALLY", "INT:INTERRUPTED ABNORMALLY"), false));
    list.add(new FileManDD.FieldSpec("25", "CMOR RUN TYPE", "cmorRunType", "SET_OF_CODES", "CMOR", "8", "", List.of("I:INITIAL RUN", "R:RESET ALL", "RS:RESTART FROM LAST CALCULATED"), false));
    list.add(new FileManDD.FieldSpec("26", "CMOR LAST TASK#", "cmorLastTask", "NUMBER", "CMOR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CMOR COMP LAST PATIENT", "cmorCompLastPatient", "POINTER", "COMP", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CMOR COMP STARTED DATE/TIME", "cmorCompStartedDateTime", "DATE_FM", "COMP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CMOR COMP STOPPED DATE/TIME", "cmorCompStoppedDateTime", "DATE_FM", "COMP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "CMOR COMP STATUS", "cmorCompStatus", "SET_OF_CODES", "COMP", "4", "", List.of("R:RUNNING", "MS:MANUALLY STOPPED", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("34", "CMOR COMP LAST TASK #", "cmorCompLastTask", "NUMBER", "COMP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "CMOR COMP FLAG", "cmorCompFlag", "SET_OF_CODES", "COMP", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "EXC PURGE START DATE/TIME", "excPurgeStartDateTime", "DATE_FM", "EXCPRG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "EXC PURGE STOP DATE/TIME", "excPurgeStopDateTime", "DATE_FM", "EXCPRG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EXC PURGE STATUS", "excPurgeStatus", "SET_OF_CODES", "EXCPRG", "3", "", List.of("R:RUNNING", "C:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("50", "ADMIN POINT OF CONTACT", "adminPointOfContact", "POINTER", "POC", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "IRM POINT OF CONTACT", "irmPointOfContact", "POINTER", "POC", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "HL7 POINT OF CONTACT", "hl7PointOfContact", "POINTER", "POC", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ALT ADMIN POINT OF CONTACT", "altAdminPointOfContact", "POINTER", "POC", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ALT IRM POINT OF CONTACT", "altIrmPointOfContact", "POINTER", "POC", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ALT HL7 POINT OF CONTACT", "altHl7PointOfContact", "POINTER", "POC", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "REL INIT STATUS", "relInitStatus", "SET_OF_CODES", "PRE", "1", "", List.of("R:RUNNING", "SN:STOPPED NORMALLY", "SM:STOPPED MANUALLY"), false));
    list.add(new FileManDD.FieldSpec("101", "REL INIT START", "relInitStart", "DATE_FM", "PRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REL INIT STOP", "relInitStop", "DATE_FM", "PRE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "REL INIT LAST", "relInitLast", "POINTER", "PRE", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "REL INIT USER", "relInitUser", "POINTER", "PRE", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "MAR INIT STATUS", "marInitStatus", "SET_OF_CODES", "PRE", "6", "", List.of("R:RUNNING", "SN:STOPPED NORMALLY", "SM:STOPPED MANUALLY"), false));
    list.add(new FileManDD.FieldSpec("106", "MAR INIT START", "marInitStart", "DATE_FM", "PRE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "MAR INIT STOP", "marInitStop", "DATE_FM", "PRE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "MAR INIT LAST", "marInitLast", "POINTER", "PRE", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "MAR INIT USER", "marInitUser", "POINTER", "PRE", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "ELIG INIT STATUS", "eligInitStatus", "SET_OF_CODES", "PRE1", "1", "", List.of("R:RUNNING", "SN:STOPPED NORMALLY", "SM:STOPPED MANUALLY"), false));
    list.add(new FileManDD.FieldSpec("111", "ELIG INIT START", "eligInitStart", "DATE_FM", "PRE1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "ELIG INIT STOP", "eligInitStop", "DATE_FM", "PRE1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "ELIG INIT LAST", "eligInitLast", "POINTER", "PRE1", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ELIG INIT USER", "eligInitUser", "POINTER", "PRE1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PSEUDO INIT STATUS", "pseudoInitStatus", "SET_OF_CODES", "PRE1", "6", "", List.of("R:RUNNING", "SN:STOPPED NORMALLY", "SM:STOPPED MANUALLY"), false));
    list.add(new FileManDD.FieldSpec("116", "PSEUDO INIT START", "pseudoInitStart", "DATE_FM", "PRE1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "PSEUDO INIT STOP", "pseudoInitStop", "DATE_FM", "PRE1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "PSEUDO INIT LAST", "pseudoInitLast", "POINTER", "PRE1", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "PSEUDO INIT USER", "pseudoInitUser", "POINTER", "PRE1", "10", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_991_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_991_8_0(list);
    return new FileManDD.FileSchema("991.8", "CIRN SITE PARAMETER", "^RGSITE(991.8,", List.copyOf(list));
  }

  private static void addFields_995_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT TYPE", "eventType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HL7 EVENT PROTOCOL", "hl7EventProtocol", "POINTER", "0", "2", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY", "priority", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HANG TIME (SECONDS)", "hangTimeSeconds", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DISABLE", "disable", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "TAG", "tag", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ROUTINE", "routine", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DESCRIPTION", "description", "WORD_PROCESSING", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_995() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_995_0(list);
    return new FileManDD.FileSchema("995", "CIRN EVENT ASSOCIATION", "^RGEQASN(", List.copyOf(list));
  }

  private static void addFields_995_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME", "dateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "POINTER", "0", "3", "995", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PARAMETERS", "parameters", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR", "error", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_995_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_995_1_0(list);
    return new FileManDD.FileSchema("995.1", "CIRN EVENT EXCEPTION", "^RGEQEXC(", List.copyOf(list));
  }

  private static void addFields_995_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "POINTER", "0", "2", "995", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE", "date", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "PROCESSED", "processed", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ERRORS", "errors", "NUMBER", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_995_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_995_2_0(list);
    return new FileManDD.FileSchema("995.2", "CIRN EVENT STATISTICS", "^RGSTAT(995.2,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(991.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double number,
      String start,
      String stop,
      String completionStatus,
      Double message,
      String eventClass,
      String parameter,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "991.1",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "E1,250"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (number != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(number));
      if (start != null && !start.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, start);
      if (stop != null && !stop.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, stop);
      if (completionStatus != null && !completionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, completionStatus);
      if (message != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(message));
      if (eventClass != null && !eventClass.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, eventClass);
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
      return new State(id, "RG", 525, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rg-525-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rg-525-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rg-525-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RG525Entity(EventSourcedEntityContext context) {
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

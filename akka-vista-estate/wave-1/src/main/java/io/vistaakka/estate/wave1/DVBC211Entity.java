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
 *   Prefix: DVBC | Name: COMP AND PEN EXAM | ^DIC(9.4) IEN: 211 | Wave: 1
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 80 total ^DD fields) | Primary File: #396.6 (^DVB(396.6,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-dvbc-211")
public class DVBC211Entity extends EventSourcedEntity<DVBC211Entity.State, DVBC211Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("396.1:^DVB(396.1,", "396.3:^DVB(396.3,", "396.5:^DVB(396.5,", "396.6:^DVB(396.6,", "396.7:^DVB(396.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "396.6";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 80;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("396.1", buildSchema_396_1());
    map.put("396.3", buildSchema_396_3());
    map.put("396.5", buildSchema_396_5());
    map.put("396.6", buildSchema_396_6());
    map.put("396.7", buildSchema_396_7());
    return Map.copyOf(map);
  }

  private static void addFields_396_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "*DAYS TO KEEP 2507 HISTORY", "daysToKeep2507History", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ALL ADMISSIONS REPORT DATE", "allAdmissionsReportDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISCHARGE REPORT DATE", "dischargeReportDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INCOMPETENT REPORT DATE", "incompetentReportDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "READMISSION REPORT DATE", "readmissionReportDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SERVICE-CONNECTED REPORT DATE", "serviceConnectedReportDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PENSION/A&A REPORT DATE", "pensionAAReportDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*NUMBER OF DAYS TO KEEP HISTOR", "numberOfDaysToKeepHistor", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REGIONAL OFFICES ALLOWED", "regionalOfficesAllowed", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REMOTE SITE (7131)", "remoteSite7131", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REMOTE SITE (2507)", "remoteSite2507", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "2507 INTEGRITY REPORT STATUS", "f14_2507IntegrityReportStatus", "SET_OF_CODES", "0", "15", "", List.of("1:OPEN", "2:COMPLETED", "3:ALL", "4:OFF"), true));
    list.add(new FileManDD.FieldSpec("15", "C&P ROUTING LOCATION", "cPRoutingLocation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "RUN NEW REQUESTS ON SATURDAY?", "runNewRequestsOnSaturday", "SET_OF_CODES", "0", "14", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("17", "APPT LINKING ENHANCED DIALOGUE", "apptLinkingEnhancedDialogue", "SET_OF_CODES", "0", "18", "", List.of("0:OFF", "1:ON"), true));
    list.add(new FileManDD.FieldSpec("18", "C&P REPORT PARAMETER", "cPReportParameter", "SET_OF_CODES", "0", "19", "", List.of("0:OFF", "1:ON"), true));
    list.add(new FileManDD.FieldSpec("50", "LAST EXAM NUMBER", "lastExamNumber", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "POST INIT SCRATCH", "postInitScratch", "STRING", "POST", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_396_1_0(list);
    return new FileManDD.FileSchema("396.1", "AMIE SITE PARAMETER", "^DVB(396.1,", List.copyOf(list));
  }

  private static void addFields_396_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUEST DATE", "requestDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REGIONAL OFFICE NUMBER", "regionalOfficeNumber", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "REQUESTER", "requester", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE REPORTED TO MAS", "dateReportedToMas", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE SCHEDULING COMPLETED", "dateSchedulingCompleted", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE COMPLETED", "dateCompleted", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE STATUS LAST CHANGED", "dateStatusLastChanged", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRIORITY OF EXAM", "priorityOfExam", "SET_OF_CODES", "0", "10", "", List.of("T:TERMINAL", "P:POW", "OS:ORIGINAL SC", "ON:ORIGINAL NSC", "I:INCREASE", "R:REVIEW", "OTR:OTHER", "E:INSUFFICIENT EXAM", "AO:AGENT ORANGE", "BDD:BEN DELIV AT DISCHG", "QS:QUICK START", "IDES:IDES"), true));
    list.add(new FileManDD.FieldSpec("9.1", "CLAIM TYPE", "claimType", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OTHER DISABILITIES [Line 1]", "otherDisabilitiesLine1", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "OTHER DISABILITIES [Line 2]", "otherDisabilitiesLine2", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "OTHER DISABILITIES [Line 3]", "otherDisabilitiesLine3", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSCRIPTION DATE", "transcriptionDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE APPROVED", "dateApproved", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE RELEASED", "dateReleased", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RELEASED BY", "releasedBy", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE PRINTED BY THE RO", "datePrintedByTheRo", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRINTED BY", "printedBy", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "REQUEST STATUS", "requestStatus", "POINTER", "0", "18", "396.33", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "ELAPSED TIME", "elapsedTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CANCELLED BY", "cancelledBy", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CLAIM FOLDER REQUIRED?", "claimFolderRequired", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("21.1", "ELECTRONIC CLAIM FOLDER AVAIL", "electronicClaimFolderAvail", "SET_OF_CODES", "5", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("22", "OTHER DOCUMENTS REQUIRED?", "otherDocumentsRequired", "SET_OF_CODES", "1", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("23", "REMARKS", "remarks", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.3", "LAST EXAM ADD DATE", "lastExamAddDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.4", "LAST PERSON TO ADD EXAM", "lastPersonToAddExam", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "REMARKS MODIFICATION DATE", "remarksModificationDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.6", "REMARKS MODIFIED BY", "remarksModifiedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ROUTING LOCATION", "routingLocation", "POINTER", "1", "4", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "APPROVED BY", "approvedBy", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "APPROVAL DATE/TIME", "approvalDateTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "*EXAM", "exam", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.5", "RETURNED TO OWNER SITE BY", "returnedToOwnerSiteBy", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OWNER DOMAIN", "ownerDomain", "POINTER", "0", "22", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LAST RATING EXAM DATE", "lastRatingExamDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ORIGINAL REQUEST POINTER", "originalRequestPointer", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "TRANSFERRED TO ANOTHER SITE?", "transferredToAnotherSite", "SET_OF_CODES", "4", "1", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "DATE TRANSFERRED TO OTHER SITE", "dateTransferredToOtherSite", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DATE TRANSFRD IN FRM REM SITE", "dateTransfrdInFrmRemSite", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE ALL TRANSFERS RETURNED", "dateAllTransfersReturned", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "REROUTE DATE/TIME", "rerouteDateTime", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ORIGINAL 2507 REQUEST", "original2507Request", "POINTER", "5", "1", "396.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGINAL 2507 PROCESSING TIME", "original2507ProcessingTime", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "REQUEST UUID", "requestUuid", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SPECIAL CONSIDERATIONS", "specialConsiderations", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "INSUFFICIENT REQUEST", "insufficientRequest", "SET_OF_CODES", "10", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_396_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_396_3_0(list);
    return new FileManDD.FileSchema("396.3", "2507 REQUEST", "^DVB(396.3,", List.copyOf(list));
  }

  private static void addFields_396_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1", "*SEQUENCE", "sequence", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_396_5_0(list);
    return new FileManDD.FileSchema("396.5", "2507 CANCELLATION REASON", "^DVB(396.5,", List.copyOf(list));
  }

  private static void addFields_396_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "AMIE WORKSHEET #", "amieWorksheet", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "BODY SYSTEM", "bodySystem", "POINTER", "0", "3", "396.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "REPORTING PROGRAM NAME", "reportingProgramName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*RELATED DISABILITIES", "relatedDisabilities", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_6_0(list);
    return new FileManDD.FileSchema("396.6", "AMIE EXAM", "^DVB(396.6,", List.copyOf(list));
  }

  private static void addFields_396_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "*RELATED DISABILITIES", "relatedDisabilities", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_396_7_0(list);
    return new FileManDD.FileSchema("396.7", "2507 BODY SYSTEM", "^DVB(396.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(396.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String printName,
      String bodySystem,
      String reportingProgramName,
      String status,
      String amieWorksheet,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "396.6",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (printName != null && !printName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, printName);
      if (bodySystem != null && !bodySystem.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, bodySystem);
      if (reportingProgramName != null && !reportingProgramName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, reportingProgramName);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, status);
      if (amieWorksheet != null && !amieWorksheet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, amieWorksheet);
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
      return new State(id, "DVBC", 211, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvbc-211-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvbc-211-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvbc-211-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVBC211Entity(EventSourcedEntityContext context) {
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

package io.vistaakka.estate.wave3;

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
 *   Prefix: IVMY | Name: IVM PATCHES | ^DIC(9.4) IEN: 334 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 29 total ^DD fields) | Primary File: #301.5 (^IVM(301.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-ivmy-334")
public class IVMY334Entity extends EventSourcedEntity<IVMY334Entity.State, IVMY334Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("301.5:^IVM(301.5,", "301.9:^IVM(301.9,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "301.5";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 29;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("301.5", buildSchema_301_5());
    map.put("301.9", buildSchema_301_9());
    return Map.copyOf(map);
  }

  private static void addFields_301_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INCOME YEAR", "incomeYear", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "3", "", List.of("1:TRANSMITTED", "0:NOT TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec(".04", "STOP FLAG", "stopFlag", "SET_OF_CODES", "0", "4", "", List.of("1:STOP", "0:DON'T STOP"), false));
    list.add(new FileManDD.FieldSpec(".05", "QUERY TRANSMISSION DATE/TIME", "queryTransmissionDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FUTURE MEANS TEST", "futureMeansTest", "POINTER", "0", "6", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FUTURE RX COPAY TEST", "futureRxCopayTest", "POINTER", "0", "7", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MEANS TEST DELETION TEST DATE", "meansTestDeletionTestDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "RX TEST DELETION TEST DATE", "rxTestDeletionTestDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HARDSHIP DELETION TEST DATE", "hardshipDeletionTestDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LTC COPAY EXMPT TEST DELETE DT", "ltcCopayExmptTestDeleteDt", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "CLOSURE REASON", "closureReason", "POINTER", "1", "1", "301.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "CLOSURE SOURCE", "closureSource", "SET_OF_CODES", "1", "2", "", List.of("1:IVM CENTER", "2:DHCP (SYSTEM)"), false));
    list.add(new FileManDD.FieldSpec("1.03", "CLOSURE DATE/TIME", "closureDateTime", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "IVM EVENT", "ivmEvent", "SET_OF_CODES", "E", "1", "", List.of("0:NEVER OCCURRED", "1:IVM EVENT REQUIRES TRANSMISSION", "2:IVM EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("30.02", "DCD EVENT", "dcdEvent", "SET_OF_CODES", "E", "2", "", List.of("0:NEVER OCCURRED", "1:DCD EVENT REQUIRES TRANSMISSION", "2:DCD EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("30.03", "ENROLLMENT EVENT", "enrollmentEvent", "SET_OF_CODES", "E", "3", "", List.of("0:NEVER OCCURRED", "1:ENROLLMENT EVENT REQUIRES TRANSMISSION", "2:ENROLLMENT EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("50", "INCOMING SEGMENT", "incomingSegment", "MULTIPLE", "IN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_301_5_0(list);
    return new FileManDD.FileSchema("301.5", "IVM PATIENT", "^IVM(301.5,", List.copyOf(list));
  }

  private static void addFields_301_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NUMBER", "stationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IVM MESSAGES MAIL GROUP", "ivmMessagesMailGroup", "POINTER", "0", "2", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SUPPRESS SSN UPLOAD MESSAGE", "suppressSsnUploadMessage", "SET_OF_CODES", "0", "3", "", List.of("1:SUPPRESS MESSAGE", "0:DON'T SUPPRESS MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".05", "SUPPRESS DEMOGRAPHIC MESSAGE", "suppressDemographicMessage", "SET_OF_CODES", "0", "5", "", List.of("1:SUPPRESS MESSAGE", "0:DON'T SUPPRESS MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".06", "VERSION 2.0 INSTALL DATE", "version20InstallDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TRANSMIT ENROLLMENT EVENTS?", "transmitEnrollmentEvents", "SET_OF_CODES", "0", "8", "", List.of("0:DO NOT TRANSMIT", "1:TRANSMIT"), false));
    list.add(new FileManDD.FieldSpec(".09", "ENROLLMENT ALERT MAIL GROUP", "enrollmentAlertMailGroup", "POINTER", "0", "9", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ENROLLMENT ALERT REMOTE MAIL GROUP", "enrollmentAlertRemoteMailGroup", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "QUERY INCOME YEAR", "queryIncomeYear", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ENROLLMENT QUERY ACTIVE?", "enrollmentQueryActive", "SET_OF_CODES", "15", "1", "", List.of("0:NOT ACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("20", "DCD MESSAGING ACTIVE?", "dcdMessagingActive", "SET_OF_CODES", "20", "1", "", List.of("0:NOT ACTIVE", "1:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_301_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_301_9_0(list);
    return new FileManDD.FileSchema("301.9", "IVM SITE PARAMETER", "^IVM(301.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(301.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      String incomeYear,
      String transmissionStatus,
      String stopFlag,
      String queryTransmissionDateTime,
      String futureMeansTest,
      String futureRxCopayTest,
      String meansTestDeletionTestDate,
      String rxTestDeletionTestDate,
      String hardshipDeletionTestDate,
      String ltcCopayExmptTestDeleteDt,
      String closureReason,
      String closureSource,
      String closureDateTime,
      String ivmEvent,
      String dcdEvent,
      String enrollmentEvent,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "301.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
      if (incomeYear != null && !incomeYear.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, incomeYear);
      if (transmissionStatus != null && !transmissionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, transmissionStatus);
      if (stopFlag != null && !stopFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, stopFlag);
      if (queryTransmissionDateTime != null && !queryTransmissionDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, queryTransmissionDateTime);
      if (futureMeansTest != null && !futureMeansTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, futureMeansTest);
      if (futureRxCopayTest != null && !futureRxCopayTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, futureRxCopayTest);
      if (meansTestDeletionTestDate != null && !meansTestDeletionTestDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, meansTestDeletionTestDate);
      if (rxTestDeletionTestDate != null && !rxTestDeletionTestDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, rxTestDeletionTestDate);
      if (hardshipDeletionTestDate != null && !hardshipDeletionTestDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, hardshipDeletionTestDate);
      if (ltcCopayExmptTestDeleteDt != null && !ltcCopayExmptTestDeleteDt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, ltcCopayExmptTestDeleteDt);
      if (closureReason != null && !closureReason.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, closureReason);
      if (closureSource != null && !closureSource.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, closureSource);
      if (closureDateTime != null && !closureDateTime.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, closureDateTime);
      if (ivmEvent != null && !ivmEvent.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(1, ivmEvent);
      if (dcdEvent != null && !dcdEvent.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(2, dcdEvent);
      if (enrollmentEvent != null && !enrollmentEvent.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(3, enrollmentEvent);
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
      return new State(id, "IVMY", 334, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ivmy-334-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ivmy-334-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ivmy-334-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IVMY334Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: VDEF | Name: VDEF | ^DIC(9.4) IEN: 560 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 33 total ^DD fields) | Primary File: #577 (^VDEFHL7(577,)
 *   Mapped RPCs: 0 | MUMPS Routines: 12
 */
@Component(id = "vista-vdef-560")
public class VDEF560Entity extends EventSourcedEntity<VDEF560Entity.State, VDEF560Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("577:^VDEFHL7(577,", "577.4:^VDEFHL7(577.4,", "579.1:^VDEFHL7(579.1,", "579.2:^VDEFHL7(579.2,", "579.3:^VDEFHL7(579.3,", "579.5:^VDEFHL7(579.5,", "579.6:^VDEFHL7(579.6,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "577";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 33;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("577", buildSchema_577());
    map.put("577.4", buildSchema_577_4());
    map.put("579.1", buildSchema_579_1());
    map.put("579.2", buildSchema_579_2());
    map.put("579.3", buildSchema_579_3());
    map.put("579.5", buildSchema_579_5());
    map.put("579.6", buildSchema_579_6());
    return Map.copyOf(map);
  }

  private static void addFields_577_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT ID", "eventId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT TYPE", "eventType", "POINTER", "0", "2", "779.001", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT SUBTYPE", "eventSubtype", "POINTER", "0", "3", "577.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "MESSAGE TYPE", "messageType", "POINTER", "0", "6", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VISTA HL7 PROTOCOL", "vistaHl7Protocol", "POINTER", "0", "7", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CUSTODIAL PACKAGE", "custodialPackage", "POINTER", "0", "9", "579.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "API EVENT ACTIVE FLAG", "apiEventActiveFlag", "SET_OF_CODES", "0", "11", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".3", "EXTRACTION PROGRAM", "extractionProgram", "STRING", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EVENT DESCRIPTION", "eventDescription", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_577() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_577_0(list);
    return new FileManDD.FileSchema("577", "VDEF EVENT DESCRIPTION", "^VDEFHL7(577,", List.copyOf(list));
  }

  private static void addFields_577_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBTYPE", "subtype", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT DESCRIPTION", "eventDescription", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_577_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_577_4_0(list);
    return new FileManDD.FileSchema("577.4", "VDEF EVENT SUBTYPES", "^VDEFHL7(577.4,", List.copyOf(list));
  }

  private static void addFields_579_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUESTOR NAME", "requestorName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUESTOR DEFAULT FLAG", "requestorDefaultFlag", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".03", "REQUESTOR DESTINATION", "requestorDestination", "POINTER", "0", "3", "579.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "REQUEST QUEUE", "requestQueue", "POINTER", "0", "4", "579.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "REQUESTOR ACTIVATION FLAG", "requestorActivationFlag", "SET_OF_CODES", "0", "5", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
  }

  private static FileManDD.FileSchema buildSchema_579_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_579_1_0(list);
    return new FileManDD.FileSchema("579.1", "VDEF REQUESTOR", "^VDEFHL7(579.1,", List.copyOf(list));
  }

  private static void addFields_579_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESTINATION NAME", "destinationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESTINATION TYPE", "destinationType", "SET_OF_CODES", "0", "2", "", List.of("V:VISTA HL7"), true));
  }

  private static FileManDD.FileSchema buildSchema_579_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_579_2_0(list);
    return new FileManDD.FileSchema("579.2", "VDEF DESTINATION", "^VDEFHL7(579.2,", List.copyOf(list));
  }

  private static void addFields_579_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST QUEUE NAME", "requestQueueName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUEST QUEUE WAKEUP PERIOD", "requestQueueWakeupPeriod", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LAST ENTRY CHECKED OUT", "lastEntryCheckedOut", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ARCHIVAL PARAMETER", "archivalParameter", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "CHECK-OUT TIME LIMIT", "checkOutTimeLimit", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "REQUEST QUEUE ENTRIES", "requestQueueEntries", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FUTURE TASKMAN TASK NUMBER", "futureTaskmanTaskNumber", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUSPENDED FLAG", "suspendedFlag", "SET_OF_CODES", "0", "9", "", List.of("S:SUSPENDED", "R:RUNNING"), true));
    list.add(new FileManDD.FieldSpec(".1", "REQUEST PROCESS SCHEDULE", "requestProcessSchedule", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CURRENT TASKMAN TASK NUMBER", "currentTaskmanTaskNumber", "NUMBER", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_579_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_579_3_0(list);
    return new FileManDD.FileSchema("579.3", "VDEF REQUEST QUEUE", "^VDEFHL7(579.3,", List.copyOf(list));
  }

  private static void addFields_579_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VDEF SYSTEM", "vdefSystem", "POINTER", "0", "1", "8989.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VDEF MONITOR DELAY", "vdefMonitorDelay", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TASKMAN TASK NUMBER", "taskmanTaskNumber", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_579_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_579_5_0(list);
    return new FileManDD.FileSchema("579.5", "VDEF PARAMETERS", "^VDEFHL7(579.5,", List.copyOf(list));
  }

  private static void addFields_579_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CUSTODIAL PACKAGE", "custodialPackage", "POINTER", "0", "1", "9.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVATION STATUS", "activationStatus", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
  }

  private static FileManDD.FileSchema buildSchema_579_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_579_6_0(list);
    return new FileManDD.FileSchema("579.6", "VDEF CUSTODIAL PACKAGE", "^VDEFHL7(579.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(577) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String eventId,
      String eventType,
      String eventSubtype,
      String messageType,
      String vistaHl7Protocol,
      String custodialPackage,
      String apiEventActiveFlag,
      String extractionProgram,
      String eventDescription,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "577",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (eventId != null && !eventId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, eventId);
      if (eventType != null && !eventType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, eventType);
      if (eventSubtype != null && !eventSubtype.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, eventSubtype);
      if (messageType != null && !messageType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, messageType);
      if (vistaHl7Protocol != null && !vistaHl7Protocol.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, vistaHl7Protocol);
      if (custodialPackage != null && !custodialPackage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, custodialPackage);
      if (apiEventActiveFlag != null && !apiEventActiveFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, apiEventActiveFlag);
      if (extractionProgram != null && !extractionProgram.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, extractionProgram);
      if (eventDescription != null && !eventDescription.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, eventDescription);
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
      return new State(id, "VDEF", 560, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("vdef-560-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("vdef-560-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("vdef-560-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VDEF560Entity(EventSourcedEntityContext context) {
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

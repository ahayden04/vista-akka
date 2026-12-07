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
 *   Prefix: PSX | Name: CMOP | ^DIC(9.4) IEN: 528 | Wave: 2
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 38 total ^DD fields) | Primary File: #550 (^PSX(550,)
 *   Mapped RPCs: 0 | MUMPS Routines: 143
 */
@Component(id = "vista-psx-528")
public class PSX528Entity extends EventSourcedEntity<PSX528Entity.State, PSX528Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("550:^PSX(550,", "550.1:^PSX(550.1,", "550.2:^PSX(550.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "550";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 38;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("550", buildSchema_550());
    map.put("550.1", buildSchema_550_1());
    map.put("550.2", buildSchema_550_2());
    return Map.copyOf(map);
  }

  private static void addFields_550_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM", "system", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "XMIT STATUS", "xmitStatus", "SET_OF_CODES", "0", "3", "", List.of("H:NO CURRENT TRANSMISSION", "T:TRANSMITTING DATA", "R:DATA RECOVERY"), false));
    list.add(new FileManDD.FieldSpec("3", "CMOP DOMAIN", "cmopDomain", "POINTER", "0", "4", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ACTIVATE/INACTIVATE DT/TM", "activateInactivateDtTm", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST BATCH TRANSMITTED", "lastBatchTransmitted", "POINTER", "3", "1", "550.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AUTO TRANSMIT", "autoTransmit", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PURGE DT/TM", "purgeDtTm", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TASK NUMBER", "taskNumber", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AUTO TRANSMIT CS", "autoTransmitCs", "MULTIPLE", "T1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NON-CS DAYS TO TRANSMIT", "nonCsDaysToTransmit", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CS DAYS TO TRANSMIT", "csDaysToTransmit", "NUMBER", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_550() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_550_0(list);
    return new FileManDD.FileSchema("550", "CMOP SYSTEM", "^PSX(550,", List.copyOf(list));
  }

  private static void addFields_550_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE STATUS", "messageStatus", "SET_OF_CODES", "1", "1", "", List.of("1:QUEUED TO SEND", "2:TRANSMITTED", "3:IN TRANSITION", "4:ACKNOWLEDGED", "5:UPDATED"), false));
    list.add(new FileManDD.FieldSpec("2", "QUEUED DATE/TIME", "queuedDateTime", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSMISSION NUMBER", "transmissionNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSMITTED DATE/TIME", "transmittedDateTime", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RECEIVED DATE/TIME", "receivedDateTime", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "TRANSMISSION TEXT", "transmissionText", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "RX NUMBER", "rxNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_550_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_550_1_0(list);
    return new FileManDD.FileSchema("550.1", "CMOP RX QUEUE", "^PSX(550.1,", List.copyOf(list));
  }

  private static void addFields_550_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMISSION", "transmission", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("1:CREATED", "2:TRANSMITTED", "3:ACKNOWLEDGED", "4:CLOSED", "5:RETRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "POINTER", "0", "3", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CMOP SYSTEM", "cmopSystem", "POINTER", "0", "4", "550", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SENDER", "sender", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "RECEIVED DATE/TIME", "receivedDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RETRANSMISSION #", "retransmission", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORIGINAL TRANSMISSION", "originalTransmission", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CLOSED DATE/TIME", "closedDateTime", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "START SEQUENCE", "startSequence", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "END SEQUENCE", "endSequence", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TOTAL ORDERS", "totalOrders", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TOTAL RXS", "totalRxs", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRESCRIPTIONS", "prescriptions", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "COMMENTS", "comments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TYPE", "type", "SET_OF_CODES", "TYPE", "1", "", List.of("N:NON-Controlled Subs", "C:Controlled Subs"), false));
  }

  private static FileManDD.FileSchema buildSchema_550_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_550_2_0(list);
    return new FileManDD.FileSchema("550.2", "CMOP TRANSMISSION", "^PSX(550.2,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(550) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String system,
      String status,
      String xmitStatus,
      String cmopDomain,
      String lastBatchTransmitted,
      Double taskNumber,
      Double nonCsDaysToTransmit,
      Double csDaysToTransmit,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "550",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (system != null && !system.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, system);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, status);
      if (xmitStatus != null && !xmitStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, xmitStatus);
      if (cmopDomain != null && !cmopDomain.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, cmopDomain);
      if (lastBatchTransmitted != null && !lastBatchTransmitted.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(1, lastBatchTransmitted);
      if (taskNumber != null) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(2, String.valueOf(taskNumber));
      if (nonCsDaysToTransmit != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, String.valueOf(nonCsDaysToTransmit));
      if (csDaysToTransmit != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, String.valueOf(csDaysToTransmit));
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
      return new State(id, "PSX", 528, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psx-528-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psx-528-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psx-528-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSX528Entity(EventSourcedEntityContext context) {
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

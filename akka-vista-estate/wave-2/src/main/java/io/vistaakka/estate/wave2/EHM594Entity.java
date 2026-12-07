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
 *   Prefix: EHM | Name: ELECTRONIC HEALTH MODERNIZATION | ^DIC(9.4) IEN: 594 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 12 total ^DD fields) | Primary File: #1609.1 (^EHMHL7(1609.1,)
 *   Mapped RPCs: 1 | MUMPS Routines: 23
 */
@Component(id = "vista-ehm-594")
public class EHM594Entity extends EventSourcedEntity<EHM594Entity.State, EHM594Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("1609:^EHMHL7(1609,", "1609.1:^EHMHL7(1609.1,");
  public static final List<String> MAPPED_RPCS = List.of("EHMP DELETE ITEM");
  public static final String PRIMARY_FILE_NUM = "1609.1";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 12;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("1609", buildSchema_1609());
    map.put("1609.1", buildSchema_1609_1());
    return Map.copyOf(map);
  }

  private static void addFields_1609_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME POSTED", "dateTimePosted", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("IFC:Inter-Facility Consult", "PRF:Patient Record Flag"), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE ID", "messageId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VISTA CONSULT NUMBER", "vistaConsultNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CERNER ORDER NUMBER", "cernerOrderNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT'S NAME", "patientSName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ICN", "icn", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SENDER", "sender", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RECEIVER", "receiver", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HL7 MESSAGE", "hl7Message", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1609() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_1609_0(list);
    return new FileManDD.FileSchema("1609", "EHRM HL7 Message", "^EHMHL7(1609,", List.copyOf(list));
  }

  private static void addFields_1609_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "SET_OF_CODES", "0", "1", "", List.of("IFC:Inter-Facility Consult", "PRF:Patient Record Flag"), true));
    list.add(new FileManDD.FieldSpec("1", "RETENTION", "retention", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1609_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1609_1_0(list);
    return new FileManDD.FileSchema("1609.1", "EHRM HL7 Message Retention", "^EHMHL7(1609.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(1609.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String type,
      Double retention,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "1609.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, type);
      if (retention != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(retention));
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
      return new State(id, "EHM", 594, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ehm-594-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ehm-594-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ehm-594-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EHM594Entity(EventSourcedEntityContext context) {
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

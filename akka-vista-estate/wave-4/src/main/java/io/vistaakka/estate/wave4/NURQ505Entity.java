package io.vistaakka.estate.wave4;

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
 *   Prefix: NURQ | Name: NURSING QA | ^DIC(9.4) IEN: 505 | Wave: 4
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 18 total ^DD fields) | Primary File: #217.3 (^NURQ(217.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 12
 */
@Component(id = "vista-nurq-505")
public class NURQ505Entity extends EventSourcedEntity<NURQ505Entity.State, NURQ505Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("217:^NURQ(217,", "217.1:^NURQ(217.1,", "217.2:^NURQ(217.2,", "217.3:^NURQ(217.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "217.3";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 18;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("217", buildSchema_217());
    map.put("217.1", buildSchema_217_1());
    map.put("217.2", buildSchema_217_2());
    map.put("217.3", buildSchema_217_3());
    return Map.copyOf(map);
  }

  private static void addFields_217_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURVEY", "survey", "POINTER", "0", "1", "748", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISCIPLINES", "disciplines", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOCATION", "location", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATA SOURCE", "dataSource", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "METHODOLOGY", "methodology", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "SAMPLE SIZE", "sampleSize", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "FREQUENCY", "frequency", "POINTER", "7", "2", "217.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "MONITORING PERIOD", "monitoringPeriod", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RECEIVER OF RESULTS", "receiverOfResults", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REFERENCES", "references", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "OTHER", "other", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_217() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_217_0(list);
    return new FileManDD.FileSchema("217", "NURQ QI SUMMARY", "^NURQ(217,", List.copyOf(list));
  }

  private static void addFields_217_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME OF STANDARD", "nameOfStandard", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF STANDARD", "typeOfStandard", "SET_OF_CODES", "1", "1", "", List.of("c:CARE", "p:PRACTICE"), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "1", "2", "49", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_217_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_217_1_0(list);
    return new FileManDD.FileSchema("217.1", "NURQ STANDARDS OF CARE/PRACTICE", "^NURQ(217.1,", List.copyOf(list));
  }

  private static void addFields_217_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RATIONALE", "rationale", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_217_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_217_2_0(list);
    return new FileManDD.FileSchema("217.2", "NURQ RATIONALE", "^NURQ(217.2,", List.copyOf(list));
  }

  private static void addFields_217_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FREQUENCY", "frequency", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_217_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_217_3_0(list);
    return new FileManDD.FileSchema("217.3", "NURQ FREQUENCY", "^NURQ(217.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(217.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String frequency,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "217.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (frequency != null && !frequency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, frequency);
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
      return new State(id, "NURQ", 505, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nurq-505-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nurq-505-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nurq-505-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NURQ505Entity(EventSourcedEntityContext context) {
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

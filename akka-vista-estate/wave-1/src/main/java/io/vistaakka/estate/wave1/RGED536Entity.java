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
 *   Prefix: RGED | Name: EXTENSIBLE EDITOR | ^DIC(9.4) IEN: 536 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 19 total ^DD fields) | Primary File: #996.2 (^RGED3()
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-rged-536")
public class RGED536Entity extends EventSourcedEntity<RGED536Entity.State, RGED536Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("996:^RGED1(", "996.2:^RGED3(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "996.2";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 19;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("996", buildSchema_996());
    map.put("996.2", buildSchema_996_2());
    return Map.copyOf(map);
  }

  private static void addFields_996_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONFIGURATION", "configuration", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".25", "BRIEF DESCRIPTION", "briefDescription", "STRING", ".25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "VERSION", "version", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "CREATION DATE", "creationDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "KEY MAP TABLE", "keyMapTable", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATE TABLE", "stateTable", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "KEY MACRO", "keyMacro", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HELP FRAME (GENERAL)", "helpFrameGeneral", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "HELP FRAME (CONTEXT-SENSITIVE)", "helpFrameContextSensitive", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INFORMATION TEXT", "informationText", "STRING", "5", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RULER", "ruler", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "POST-INITIALIZATION", "postInitialization", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MAXIMUM LINE LENGTH", "maximumLineLength", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "DISABLE TIMED READS?", "disableTimedReads", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.7", "AUTOSAVE ON TIMEOUT?", "autosaveOnTimeout", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "IMPORT FILTERS", "importFilters", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ALIASES", "aliases", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PARENT CONFIGURATION", "parentConfiguration", "POINTER", "0", "9", "996", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_996() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_996_0(list);
    return new FileManDD.FileSchema("996", "EXTENSIBLE EDITOR", "^RGED1(", List.copyOf(list));
  }

  private static void addFields_996_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORD", "word", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_996_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_996_2_0(list);
    return new FileManDD.FileSchema("996.2", "EXTENSIBLE EDITOR SPELLCHECKER", "^RGED3(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(996.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String word,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "996.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (word != null && !word.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, word);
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
      return new State(id, "RGED", 536, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rged-536-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rged-536-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rged-536-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RGED536Entity(EventSourcedEntityContext context) {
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

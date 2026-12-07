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
 *   Prefix: XVVM | Name: VPE SHELL | ^DIC(9.4) IEN: 518 | Wave: 1
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 51 total ^DD fields) | Primary File: #19200.114 (^XVV(19200.114,)
 *   Mapped RPCs: 0 | MUMPS Routines: 36
 */
@Component(id = "vista-xvvm-518")
public class XVVM518Entity extends EventSourcedEntity<XVVM518Entity.State, XVVM518Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("19200.11:^XVV(19200.11,", "19200.111:^XVV(19200.111,", "19200.112:^XVV(19200.112,", "19200.113:^XVV(19200.113,", "19200.114:^XVV(19200.114,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "19200.114";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 51;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("19200.11", buildSchema_19200_11());
    map.put("19200.111", buildSchema_19200_111());
    map.put("19200.112", buildSchema_19200_112());
    map.put("19200.113", buildSchema_19200_113());
    map.put("19200.114", buildSchema_19200_114());
    return Map.copyOf(map);
  }

  private static void addFields_19200_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "IDENTIFIER", "identifier", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE SIGNED OUT", "dateSignedOut", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SIGNED OUT BY", "signedOutBy", "POINTER", "0", "13", "19200.111", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19200_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_19200_11_0(list);
    return new FileManDD.FileSchema("19200.11", "VPE RTN LBRY", "^XVV(19200.11,", List.copyOf(list));
  }

  private static void addFields_19200_111_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INITIALS", "initials", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VPE ID", "vpeId", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ROUTINE VERSIONING PROMPT", "routineVersioningPrompt", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_19200_111() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_19200_111_0(list);
    return new FileManDD.FileSchema("19200.111", "VPE PERSON", "^XVV(19200.111,", List.copyOf(list));
  }

  private static void addFields_19200_112_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROUTINE", "routine", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VERSION", "version", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE", "date", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TEXT", "text", "WORD_PROCESSING", "WP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19200_112() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_19200_112_0(list);
    return new FileManDD.FileSchema("19200.112", "VPE RTN VERSIONING", "^XVV(19200.112,", List.copyOf(list));
  }

  private static void addFields_19200_113_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("n:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "IDENTIFIER", "identifier", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("p:PARAMETER", "v:VARIABLE"), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ROUTINE", "routine", "STRING", "RTN", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PARAM 1", "param1", "POINTER", "P", "1", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PARAM 2", "param2", "POINTER", "P", "2", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PARAM 3", "param3", "POINTER", "P", "3", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PARAM 4", "param4", "POINTER", "P", "4", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PARAM 5", "param5", "POINTER", "P", "5", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PARAM 6", "param6", "POINTER", "P", "6", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PARAM 7", "param7", "POINTER", "P", "7", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PARAM 8", "param8", "POINTER", "P", "8", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PARAM 9", "param9", "POINTER", "P", "9", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PARAM 10", "param10", "POINTER", "P", "10", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PARAM 11", "param11", "POINTER", "P", "11", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PARAM 12", "param12", "POINTER", "P", "12", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PARAM 13", "param13", "POINTER", "P", "13", "19200.114", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "VALUE 1", "value1", "STRING", "V1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "VALUE 2", "value2", "STRING", "V2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "VALUE 3", "value3", "STRING", "V3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "VALUE 4", "value4", "STRING", "V4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "VALUE 5", "value5", "STRING", "V5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "VALUE 6", "value6", "STRING", "V6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "VALUE 7", "value7", "STRING", "V7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "VALUE 8", "value8", "STRING", "V8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "VALUE 9", "value9", "STRING", "V9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "VALUE 10", "value10", "STRING", "V10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "VALUE 11", "value11", "STRING", "V11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "VALUE 12", "value12", "STRING", "V12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "VALUE 13", "value13", "STRING", "V13", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19200_113() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_19200_113_0(list);
    return new FileManDD.FileSchema("19200.113", "VPE PROGRAMMER CALL", "^XVV(19200.113,", List.copyOf(list));
  }

  private static void addFields_19200_114_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("n:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "IDENTIFIER", "identifier", "STRING", "I", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DEFAULT", "defaultVal", "STRING", "D", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "HELP TEXT", "helpText", "WORD_PROCESSING", "WP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "EXTENDED HELP TEXT", "extendedHelpText", "WORD_PROCESSING", "WP1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19200_114() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_19200_114_0(list);
    return new FileManDD.FileSchema("19200.114", "VPE PROGRAMMER PARAMETER", "^XVV(19200.114,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(19200.114) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String active,
      String identifier,
      String defaultVal,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "19200.114",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "E1,245"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, active);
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
      return new State(id, "XVVM", 518, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("xvvm-518-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("xvvm-518-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("xvvm-518-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public XVVM518Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: XHD | Name: HEALTHEVET DESKTOP | ^DIC(9.4) IEN: 544 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 9 total ^DD fields) | Primary File: #8935.91 (^XHD(8935.91,)
 *   Mapped RPCs: 16 | MUMPS Routines: 13
 */
@Component(id = "vista-xhd-544")
public class XHD544Entity extends EventSourcedEntity<XHD544Entity.State, XHD544Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("8935.91:^XHD(8935.91,");
  public static final List<String> MAPPED_RPCS = List.of("XHD DELETE PARAMETER CATEGORY", "XHD GET ALL PARAMETER DEFS", "XHD GET CONFIGURATION", "XHD GET MUTABLE CONFIGURATION", "XHD GET PARAMETER DEF LIST", "XHD GET PARAMETER DEFINITION", "XHD GET PARAMETER DEFINITIONS", "XHD INSERT PARAMETER CATEGORY", "XHD PUT PARAMETER", "XHD REMOVE PARAMETER CATEGORY", "XHD UPDATE PARAMETER CATEGORY", "XHD GET SITE INFO", "XHD GET USER DEMOGRAPHICS", "XHDX PERSEL", "XHDX VERSRV", "XHD TEST INPUT LIST");
  public static final String PRIMARY_FILE_NUM = "8935.91";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 9;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8935.91", buildSchema_8935_91());
    return Map.copyOf(map);
  }

  private static void addFields_8935_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FULL NAME", "fullName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLUGIN ID", "pluginId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NAME", "name", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PARENT ID", "parentId", "POINTER", "0", "4", "8935.91", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PACKAGE ROOT", "packageRoot", "SET_OF_CODES", "0", "5", "", List.of("0:false", "1:true"), false));
    list.add(new FileManDD.FieldSpec(".06", "OK TO TRANSPORT", "okToTransport", "SET_OF_CODES", "0", "6", "", List.of("0:false", "1:true"), false));
    list.add(new FileManDD.FieldSpec("1", "PREFERENCE PAGE ID", "preferencePageId", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARAMETERS", "parameters", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBCATEGORIES", "subcategories", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8935_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_8935_91_0(list);
    return new FileManDD.FileSchema("8935.91", "XHD PARAMETER CATEGORY", "^XHD(8935.91,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(8935.91) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String fullName,
      String pluginId,
      String name,
      String parentId,
      String packageRoot,
      String okToTransport,
      String preferencePageId,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8935.91",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fullName != null && !fullName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, fullName);
      if (pluginId != null && !pluginId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, pluginId);
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, name);
      if (parentId != null && !parentId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, parentId);
      if (packageRoot != null && !packageRoot.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, packageRoot);
      if (okToTransport != null && !okToTransport.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, okToTransport);
      if (preferencePageId != null && !preferencePageId.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, preferencePageId);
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
      return new State(id, "XHD", 544, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("xhd-544-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("xhd-544-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("xhd-544-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public XHD544Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: VALM | Name: LIST MANAGER | ^DIC(9.4) IEN: 313 | Wave: 2
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 23 total ^DD fields) | Primary File: #409.61 (^SD(409.61,)
 *   Mapped RPCs: 0 | MUMPS Routines: 48
 */
@Component(id = "vista-valm-313")
public class VALM313Entity extends EventSourcedEntity<VALM313Entity.State, VALM313Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("409.61:^SD(409.61,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "409.61";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 23;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("409.61", buildSchema_409_61());
    return Map.copyOf(map);
  }

  private static void addFields_409_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF LIST", "typeOfList", "SET_OF_CODES", "0", "2", "", List.of("1:PROTOCOL", "2:DISPLAY", "3:SELECT (NOT AVAILABLE)"), false));
    list.add(new FileManDD.FieldSpec(".03", "LEFT MARGIN", "leftMargin", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TOP MARGIN", "topMargin", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BOTTOM MARGIN", "bottomMargin", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "OK TO TRANSPORT?", "okToTransport", "SET_OF_CODES", "0", "7", "", List.of("0:NOT OK", "1:OK"), false));
    list.add(new FileManDD.FieldSpec(".08", "USE CURSOR CONTROL", "useCursorControl", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "ENTITY NAME", "entityName", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROTOCOL MENU", "protocolMenu", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SCREEN TITLE", "screenTitle", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ALLOWABLE NUMBER OF ACTIONS", "allowableNumberOfActions", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE RANGE LIMIT", "dateRangeLimit", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "AUTOMATIC DEFAULTS", "automaticDefaults", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "PRINT LIST PROTOCOL", "printListProtocol", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "HIDDEN ACTION MENU", "hiddenActionMenu", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "HEADER CODE", "headerCode", "STRING", "HDR", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EXPAND CODE", "expandCode", "STRING", "EXP", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "HELP CODE", "helpCode", "STRING", "HLP", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "EXIT CODE", "exitCode", "STRING", "FNL", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "ENTRY CODE", "entryCode", "STRING", "INIT", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "ARRAY NAME", "arrayName", "STRING", "ARRAY", "E1,50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CAPTION LINE COLUMNS", "captionLineColumns", "MULTIPLE", "COL", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_409_61_0(list);
    return new FileManDD.FileSchema("409.61", "LIST TEMPLATE", "^SD(409.61,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(409.61) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String typeOfList,
      Double leftMargin,
      Double rightMargin,
      Double topMargin,
      Double bottomMargin,
      String okToTransport,
      String useCursorControl,
      String entityName,
      String protocolMenu,
      String screenTitle,
      Double allowableNumberOfActions,
      Double dateRangeLimit,
      String automaticDefaults,
      String printListProtocol,
      String hiddenActionMenu,
      String headerCode,
      String expandCode,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "409.61",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HDR", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("EXP", ""), "E1,245"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (typeOfList != null && !typeOfList.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, typeOfList);
      if (leftMargin != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(leftMargin));
      if (rightMargin != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(rightMargin));
      if (topMargin != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(topMargin));
      if (bottomMargin != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(bottomMargin));
      if (okToTransport != null && !okToTransport.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, okToTransport);
      if (useCursorControl != null && !useCursorControl.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, useCursorControl);
      if (entityName != null && !entityName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, entityName);
      if (protocolMenu != null && !protocolMenu.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, protocolMenu);
      if (screenTitle != null && !screenTitle.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, screenTitle);
      if (allowableNumberOfActions != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(allowableNumberOfActions));
      if (dateRangeLimit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(dateRangeLimit));
      if (automaticDefaults != null && !automaticDefaults.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, automaticDefaults);
      if (printListProtocol != null && !printListProtocol.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, printListProtocol);
      if (hiddenActionMenu != null && !hiddenActionMenu.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, hiddenActionMenu);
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
      return new State(id, "VALM", 313, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("valm-313-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("valm-313-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("valm-313-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VALM313Entity(EventSourcedEntityContext context) {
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

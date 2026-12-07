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
 *   Prefix: IBYG | Name: IB PATCH 37 | ^DIC(9.4) IEN: 451 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 21 total ^DD fields) | Primary File: #357.3 (^IBE(357.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-ibyg-451")
public class IBYG451Entity extends EventSourcedEntity<IBYG451Entity.State, IBYG451Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("357.3:^IBE(357.3,", "357.4:^IBE(357.4,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "357.3";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 21;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("357.3", buildSchema_357_3());
    map.put("357.4", buildSchema_357_4());
    return Map.copyOf(map);
  }

  private static void addFields_357_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SELECTION ID", "selectionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLACE HOLDER ONLY", "placeHolderOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SELECTION GROUP", "selectionGroup", "POINTER", "0", "4", "357.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ORDER WITHIN GROUP", "printOrderWithinGroup", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PLACE HOLDER TEXT", "placeHolderText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USE AS SUBHEADER?", "useAsSubheader", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "STOP USING SUBHEADER?", "stopUsingSubheader", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "QUANTITY", "quantity", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCOLUMN VALUE", "subcolumnValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NARRATIVE TO SEND TO PCE", "narrativeToSendToPce", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLINICAL LEXICON ENTRY", "clinicalLexiconEntry", "POINTER", "2", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SECOND CODE", "secondCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "THIRD CODE", "thirdCode", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT MODIFIER", "cptModifier", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ICD CODE EDIT DATE/TIME", "icdCodeEditDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ICD CHANGES MADE BY", "icdChangesMadeBy", "POINTER", "4", "2", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_357_3_0(list);
    return new FileManDD.FileSchema("357.3", "SELECTION", "^IBE(357.3,", List.copyOf(list));
  }

  private static void addFields_357_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVISIBLE", "invisible", "SET_OF_CODES", "0", "4", "", List.of("I:INVISIBLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_357_4_0(list);
    return new FileManDD.FileSchema("357.4", "SELECTION GROUP", "^IBE(357.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(357.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String selectionId,
      String placeHolderOnly,
      String selectionList,
      String selectionGroup,
      Double printOrderWithinGroup,
      String placeHolderText,
      String useAsSubheader,
      String stopUsingSubheader,
      Double quantity,
      String narrativeToSendToPce,
      String clinicalLexiconEntry,
      String secondCode,
      String thirdCode,
      String icdCodeEditDateTime,
      String icdChangesMadeBy,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "357.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (selectionId != null && !selectionId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, selectionId);
      if (placeHolderOnly != null && !placeHolderOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, placeHolderOnly);
      if (selectionList != null && !selectionList.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, selectionList);
      if (selectionGroup != null && !selectionGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, selectionGroup);
      if (printOrderWithinGroup != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(printOrderWithinGroup));
      if (placeHolderText != null && !placeHolderText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, placeHolderText);
      if (useAsSubheader != null && !useAsSubheader.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, useAsSubheader);
      if (stopUsingSubheader != null && !stopUsingSubheader.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, stopUsingSubheader);
      if (quantity != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(quantity));
      if (narrativeToSendToPce != null && !narrativeToSendToPce.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, narrativeToSendToPce);
      if (clinicalLexiconEntry != null && !clinicalLexiconEntry.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, clinicalLexiconEntry);
      if (secondCode != null && !secondCode.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, secondCode);
      if (thirdCode != null && !thirdCode.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, thirdCode);
      if (icdCodeEditDateTime != null && !icdCodeEditDateTime.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(1, icdCodeEditDateTime);
      if (icdChangesMadeBy != null && !icdChangesMadeBy.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(2, icdChangesMadeBy);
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
      return new State(id, "IBYG", 451, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibyg-451-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibyg-451-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibyg-451-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBYG451Entity(EventSourcedEntityContext context) {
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

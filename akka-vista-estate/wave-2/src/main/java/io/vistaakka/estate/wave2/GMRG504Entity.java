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
 *   Prefix: GMRG | Name: GEN. MED. REC. - GENERATOR | ^DIC(9.4) IEN: 504 | Wave: 2
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 37 total ^DD fields) | Primary File: #124.2 (^GMRD(124.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 44
 */
@Component(id = "vista-gmrg-504")
public class GMRG504Entity extends EventSourcedEntity<GMRG504Entity.State, GMRG504Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("124.1:^GMRD(124.1,", "124.2:^GMRD(124.2,", "124.25:^GMRD(124.25,", "124.3:^GMR(124.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "124.2";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 37;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("124.1", buildSchema_124_1());
    map.put("124.2", buildSchema_124_2());
    map.put("124.25", buildSchema_124_25());
    map.put("124.3", buildSchema_124_3());
    return Map.copyOf(map);
  }

  private static void addFields_124_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PACKAGE PARAMETERS", "packageParameters", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GMR TEXT FILE PURGE TASK", "gmrTextFilePurgeTask", "NUMBER", "PURGE", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_124_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_124_1_0(list);
    return new FileManDD.FileSchema("124.1", "GMRG PARAMETERS", "^GMRD(124.1,", List.copyOf(list));
  }

  private static void addFields_124_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF TERM", "typeOfTerm", "SET_OF_CODES", "0", "2", "", List.of("2:FRAME", "3:TERM"), true));
    list.add(new FileManDD.FieldSpec(".03", "PACKAGE", "packageVal", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CLASSIFICATION", "classification", "POINTER", "0", "4", "124.25", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NODE IDENTIFICATION", "nodeIdentification", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "TERM DEFINITION", "termDefinition", "WORD_PROCESSING", "TD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CHILDREN", "children", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MIN", "min", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MAX", "max", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "SUPRESS MIN/MAX MESSAGE", "supressMinMaxMessage", "SET_OF_CODES", "0", "12", "", List.of("0:NO SUPRESSION", "1:SUPRESS MIN MESSAGE", "2:SUPRESS MAX MESSAGE", "3:SUPRESS BOTH MESSAGES"), false));
    list.add(new FileManDD.FieldSpec("4", "LEAD TEXT", "leadText", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRAIL TEXT", "trailText", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FORMAT OF OUTPUT", "formatOfOutput", "SET_OF_CODES", "0", "8", "", List.of("S:SENTENCE", "T:TABULAR", "B:BRIEF TABULAR"), false));
    list.add(new FileManDD.FieldSpec("6.5", "ASK ADDITIONAL TEXT", "askAdditionalText", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "ACTION ON ENTERING SELECTION", "actionOnEnteringSelection", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTION ON FILING", "actionOnFiling", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACTION ON LEAVING SELECTION", "actionOnLeavingSelection", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ACTION ON PRINTING SELECTION", "actionOnPrintingSelection", "STRING", "10", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_124_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_124_2_0(list);
    return new FileManDD.FileSchema("124.2", "AGGREGATE TERM", "^GMRD(124.2,", List.copyOf(list));
  }

  private static void addFields_124_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PACKAGE", "packageVal", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BEGIN TEXT", "beginText", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "ACTION ON ENTERING DEFAULT", "actionOnEnteringDefault", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTION ON FILING DEFAULT", "actionOnFilingDefault", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACTION ON LEAVING DEFAULT", "actionOnLeavingDefault", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ACTION ON PRINTING DEFAULT", "actionOnPrintingDefault", "STRING", "10", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_124_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_124_25_0(list);
    return new FileManDD.FileSchema("124.25", "TERM CLASSIFICATION", "^GMRD(124.25,", List.copyOf(list));
  }

  private static void addFields_124_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT BLOCK", "textBlock", "POINTER", "0", "1", "124.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE CREATED", "dateCreated", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SELECTION", "selection", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AUTHOR", "author", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ENTERED IN ERROR", "enteredInError", "SET_OF_CODES", "5", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.1", "DATE ENTERED IN ERROR", "dateEnteredInError", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "USER ENTERING IN ERROR", "userEnteringInError", "POINTER", "5", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_124_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_124_3_0(list);
    return new FileManDD.FileSchema("124.3", "GMR TEXT", "^GMR(124.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(124.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String typeOfTerm,
      String packageVal,
      String classification,
      Double nodeIdentification,
      Double min,
      Double max,
      String formatOfOutput,
      String askAdditionalText,
      String supressMinMaxMessage,
      String leadText,
      String trailText,
      String actionOnEnteringSelection,
      String actionOnFiling,
      String actionOnLeavingSelection,
      String actionOnPrintingSelection,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "124.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("7", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("8", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("9", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "E1,245"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (typeOfTerm != null && !typeOfTerm.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, typeOfTerm);
      if (packageVal != null && !packageVal.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, packageVal);
      if (classification != null && !classification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, classification);
      if (nodeIdentification != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(nodeIdentification));
      if (min != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(min));
      if (max != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(max));
      if (formatOfOutput != null && !formatOfOutput.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, formatOfOutput);
      if (askAdditionalText != null && !askAdditionalText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, askAdditionalText);
      if (supressMinMaxMessage != null && !supressMinMaxMessage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, supressMinMaxMessage);
      if (leadText != null && !leadText.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(1, leadText);
      if (trailText != null && !trailText.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, trailText);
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
      return new State(id, "GMRG", 504, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmrg-504-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmrg-504-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmrg-504-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMRG504Entity(EventSourcedEntityContext context) {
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

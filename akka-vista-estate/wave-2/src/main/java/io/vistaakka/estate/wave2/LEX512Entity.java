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
 *   Prefix: LEX | Name: LEXICON UTILITY | ^DIC(9.4) IEN: 512 | Wave: 2
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 67 total ^DD fields) | Primary File: #757.001 (^LEX(757.001,)
 *   Mapped RPCs: 0 | MUMPS Routines: 535
 */
@Component(id = "vista-lex-512")
public class LEX512Entity extends EventSourcedEntity<LEX512Entity.State, LEX512Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("757.001:^LEX(757.001,", "757.011:^LEX(757.011,", "757.018:^LEX(757.018,", "757.033:^LEX(757.033,", "757.07:^LEX(757.07,", "757.071:^LEX(757.071,", "757.13:^LEX(757.13,", "757.14:^LEX(757.14,", "757.31:^LEX(757.31,", "757.32:^LEX(757.32,", "757.33:^LEX(757.33,", "757.4:^LEX(757.4,", "757.41:^LEX(757.41,", "757.5:^LEX(757.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "757.001";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 67;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("757.001", buildSchema_757_001());
    map.put("757.011", buildSchema_757_011());
    map.put("757.018", buildSchema_757_018());
    map.put("757.033", buildSchema_757_033());
    map.put("757.07", buildSchema_757_07());
    map.put("757.071", buildSchema_757_071());
    map.put("757.13", buildSchema_757_13());
    map.put("757.14", buildSchema_757_14());
    map.put("757.31", buildSchema_757_31());
    map.put("757.32", buildSchema_757_32());
    map.put("757.33", buildSchema_757_33());
    map.put("757.4", buildSchema_757_4());
    map.put("757.41", buildSchema_757_41());
    map.put("757.5", buildSchema_757_5());
    return Map.copyOf(map);
  }

  private static void addFields_757_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAJOR CONCEPT", "majorConcept", "POINTER", "0", "1", "757", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORIGINATING VALUE", "originatingValue", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FREQUENCY", "frequency", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_757_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_757_001_0(list);
    return new FileManDD.FileSchema("757.001", "CONCEPT USAGE", "^LEX(757.001,", List.copyOf(list));
  }

  private static void addFields_757_011_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WORD INDEX", "wordIndex", "SET_OF_CODES", "0", "2", "", List.of("1:INDEX", "0:DO NOT INDEX"), true));
    list.add(new FileManDD.FieldSpec("2", "STANDARD INDEXES", "standardIndexes", "SET_OF_CODES", "0", "3", "", List.of("1:INDEX", "0:DO NOT INDEX"), false));
  }

  private static FileManDD.FileSchema buildSchema_757_011() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_757_011_0(list);
    return new FileManDD.FileSchema("757.011", "EXPRESSION TYPE", "^LEX(757.011,", List.copyOf(list));
  }

  private static void addFields_757_018_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NUMBER", "number", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBSET MEMBERSHIP", "subsetMembership", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_018() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_018_0(list);
    return new FileManDD.FileSchema("757.018", "SNOMED CT HIERARCHY", "^LEX(757.018,", List.copyOf(list));
  }

  private static void addFields_757_033_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER", "identifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FRAGMENT", "fragment", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SOURCE", "source", "POINTER", "0", "4", "757.03", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DETAILS", "details", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NAME/TITLE", "nameTitle", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXPLANATION", "explanation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INCLUDES", "includes", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_033() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_757_033_0(list);
    return new FileManDD.FileSchema("757.033", "CHARACTER POSITIONS", "^LEX(757.033,", List.copyOf(list));
  }

  private static void addFields_757_07_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TOKEN", "token", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORDER", "order", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_07() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_07_0(list);
    return new FileManDD.FileSchema("757.07", "TOKENS", "^LEX(757.07,", List.copyOf(list));
  }

  private static void addFields_757_071_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORD", "word", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INCLUDES", "includes", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EXCLUDES", "excludes", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_071() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_757_071_0(list);
    return new FileManDD.FileSchema("757.071", "SUPPLEMENTAL WORDS", "^LEX(757.071,", List.copyOf(list));
  }

  private static void addFields_757_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY NAME", "categoryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CATEGORY IDENTIFIER", "categoryIdentifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT CATEGORY", "parentCategory", "POINTER", "1", "1", "757.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT CATEGORY IDENTIFIER", "parentCategoryIdentifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ANCESTOR CATEGORY", "ancestorCategory", "POINTER", "2", "1", "757.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ANCESTOR CATEGORY IDENTIFIER", "ancestorCategoryIdentifier", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FAMILY DESCENDANTS", "familyDescendants", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FAMILY ANCESTORS", "familyAncestors", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE", "source", "POINTER", "4", "1", "757.14", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SYSTEM OR GROUP", "systemOrGroup", "STRING", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_757_13_0(list);
    return new FileManDD.FileSchema("757.13", "SOURCE CATEGORY", "^LEX(757.13,", List.copyOf(list));
  }

  private static void addFields_757_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE", "file", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DOCUMENT", "document", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_757_14_0(list);
    return new FileManDD.FileSchema("757.14", "SOURCE", "^LEX(757.14,", List.copyOf(list));
  }

  private static void addFields_757_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TITLE", "title", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY TYPE", "displayType", "SET_OF_CODES", "0", "2", "", List.of("C:CLASSIFICATION CODES", "S:SEMANTICS", "F:FULL DISPLAY"), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY", "display", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_31_0(list);
    return new FileManDD.FileSchema("757.31", "DISPLAYS", "^LEX(757.31,", List.copyOf(list));
  }

  private static void addFields_757_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAPPING MNEMONIC", "mappingMnemonic", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAPPING NAME", "mappingName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAPPING PURPOSE", "mappingPurpose", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SOURCE CODING SYSTEM", "sourceCodingSystem", "POINTER", "2", "1", "757.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TARGET CODING SYSTEM", "targetCodingSystem", "POINTER", "2", "2", "757.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MAPPING VUID", "mappingVuid", "NUMBER", "2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_757_32_0(list);
    return new FileManDD.FileSchema("757.32", "MAPPING DEFINITIONS", "^LEX(757.32,", List.copyOf(list));
  }

  private static void addFields_757_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAPPING ID", "mappingId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAPPING DEFINITION", "mappingDefinition", "POINTER", "0", "4", "757.32", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SOURCE CODE", "sourceCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TARGET CODE", "targetCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS HISTORY", "statusHistory", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAPPING ORDER", "mappingOrder", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "MATCH", "match", "SET_OF_CODES", "0", "5", "", List.of("1:FULL", "0:PARTIAL"), false));
  }

  private static FileManDD.FileSchema buildSchema_757_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_757_33_0(list);
    return new FileManDD.FileSchema("757.33", "MAPPINGS", "^LEX(757.33,", List.copyOf(list));
  }

  private static void addFields_757_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXPRESSION", "expression", "POINTER", "0", "1", "757.01", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORTCUTS", "shortcuts", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_4_0(list);
    return new FileManDD.FileSchema("757.4", "SHORTCUTS", "^LEX(757.4,", List.copyOf(list));
  }

  private static void addFields_757_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONTEXT", "context", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALLOW SITE EDIT", "allowSiteEdit", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "CONTEXT DESCRIPTION", "contextDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCREEN", "screen", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_41_0(list);
    return new FileManDD.FileSchema("757.41", "SHORTCUT CONTEXT", "^LEX(757.41,", List.copyOf(list));
  }

  private static void addFields_757_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION OF THE UNIT", "descriptionOfTheUnit", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UCUM CODE", "ucumCode", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ROW NUMBER", "rowNumber", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMENT", "comment", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_5_0(list);
    return new FileManDD.FileSchema("757.5", "UCUM CODES", "^LEX(757.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(757.001) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String majorConcept,
      Double originatingValue,
      Double frequency,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "757.001",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (majorConcept != null && !majorConcept.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, majorConcept);
      if (originatingValue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(originatingValue));
      if (frequency != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(frequency));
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
      return new State(id, "LEX", 512, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("lex-512-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("lex-512-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("lex-512-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public LEX512Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: MCL | Name: MEDICINE-LAB DATA | ^DIC(9.4) IEN: 288 | Wave: 1
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 41 total ^DD fields) | Primary File: #61 (^LAB(61,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-mcl-288")
public class MCL288Entity extends EventSourcedEntity<MCL288Entity.State, MCL288Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("61:^LAB(61,", "61.1:^LAB(61.1,", "61.3:^LAB(61.3,", "61.5:^LAB(61.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "61";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 41;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("61", buildSchema_61());
    map.put("61.1", buildSchema_61_1());
    map.put("61.3", buildSchema_61_3());
    map.put("61.5", buildSchema_61_5());
    return Map.copyOf(map);
  }

  private static void addFields_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ICDO CODE", "icdoCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HL7 CODE", "hl7Code", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LEDI HL7", "lediHl7", "POINTER", "0", "9", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0961", "TIME ASPECT", "timeAspect", "POINTER", "0", "10", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SEX SPECIFIC", "sexSpecific", "SET_OF_CODES", "0", "3", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGH", "weigh", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.1", "COLLECTION SAMPLE", "collectionSample", "POINTER", "0", "6", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.05", "*NEGATIVE BACTERIOLOGY COMMENT", "negativeBacteriologyComment", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9103", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_61_0(list);
    return new FileManDD.FileSchema("61", "TOPOGRAPHY FIELD", "^LAB(61,", List.copyOf(list));
  }

  private static void addFields_61_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ON SHORT LIST", "onShortList", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_1_0(list);
    return new FileManDD.FileSchema("61.1", "MORPHOLOGY FIELD", "^LAB(61.1,", List.copyOf(list));
  }

  private static void addFields_61_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CORRESPONDING ANTIGEN/ANTIBODY", "correspondingAntigenAntibody", "POINTER", "0", "4", "61.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPATIBILITY FACTOR", "compatibilityFactor", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "SECTION", "section", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IDENTIFIER", "identifier", "SET_OF_CODES", "0", "5", "", List.of("AN:BLOOD GROUP ANTIGEN", "AB:BLOOD GROUP ANTIBODY", "HL:HLA ANTIGEN"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMMENT", "comment", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "WKLD CODE", "wkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_61_3_0(list);
    return new FileManDD.FileSchema("61.3", "FUNCTION FIELD", "^LAB(61.3,", List.copyOf(list));
  }

  private static void addFields_61_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.3", "ASK RESULT", "askResult", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_5_0(list);
    return new FileManDD.FileSchema("61.5", "PROCEDURE FIELD", "^LAB(61.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(61) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String snomedCode,
      String sexSpecific,
      String weigh,
      String abbreviation,
      String collectionSample,
      String icdoCode,
      String hl7Code,
      String lediHl7,
      String timeAspect,
      String snomedCtId,
      String sctCodeStatus,
      String sctTopConcept,
      String negativeBacteriologyComment,
      String inactiveDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "61",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("64.91", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (snomedCode != null && !snomedCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, snomedCode);
      if (sexSpecific != null && !sexSpecific.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, sexSpecific);
      if (weigh != null && !weigh.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, weigh);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, abbreviation);
      if (collectionSample != null && !collectionSample.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, collectionSample);
      if (icdoCode != null && !icdoCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, icdoCode);
      if (hl7Code != null && !hl7Code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, hl7Code);
      if (lediHl7 != null && !lediHl7.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, lediHl7);
      if (timeAspect != null && !timeAspect.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, timeAspect);
      if (snomedCtId != null && !snomedCtId.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(1, snomedCtId);
      if (sctCodeStatus != null && !sctCodeStatus.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(2, sctCodeStatus);
      if (sctTopConcept != null && !sctTopConcept.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(3, sctTopConcept);
      if (negativeBacteriologyComment != null && !negativeBacteriologyComment.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, negativeBacteriologyComment);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("64.91", k -> new LinkedHashMap<>()).put(3, inactiveDate);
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
      return new State(id, "MCL", 288, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mcl-288-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mcl-288-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mcl-288-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MCL288Entity(EventSourcedEntityContext context) {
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

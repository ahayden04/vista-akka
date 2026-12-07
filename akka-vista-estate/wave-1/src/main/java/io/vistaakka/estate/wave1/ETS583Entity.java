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
 *   Prefix: ETS | Name: ENTERPRISE TERMINOLOGY SERVICE | ^DIC(9.4) IEN: 583 | Wave: 1
 *   Owned FileMan Files: 10 (10 with live ^DD schemas, 76 total ^DD fields) | Primary File: #129.22 (^ETSRXN(129.22,)
 *   Mapped RPCs: 0 | MUMPS Routines: 10
 */
@Component(id = "vista-ets-583")
public class ETS583Entity extends EventSourcedEntity<ETS583Entity.State, ETS583Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("129.1:^ETSLNC(129.1,", "129.11:^ETSLNC(129.11,", "129.12:^ETSLNC(129.12,", "129.13:^ETSLNC(129.13,", "129.14:^ETSLNC(129.14,", "129.2:^ETSRXN(129.2,", "129.21:^ETSRXN(129.21,", "129.22:^ETSRXN(129.22,", "129.23:^ETSRXN(129.23,", "129.24:^ETSRXN(129.24,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "129.22";
  public static final int DD_FILES_TYPED = 10;
  public static final int DD_FIELDS_TYPED = 76;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("129.1", buildSchema_129_1());
    map.put("129.11", buildSchema_129_11());
    map.put("129.12", buildSchema_129_12());
    map.put("129.13", buildSchema_129_13());
    map.put("129.14", buildSchema_129_14());
    map.put("129.2", buildSchema_129_2());
    map.put("129.21", buildSchema_129_21());
    map.put("129.22", buildSchema_129_22());
    map.put("129.23", buildSchema_129_23());
    map.put("129.24", buildSchema_129_24());
    return Map.copyOf(map);
  }

  private static void addFields_129_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMPONENT", "component", "POINTER", "0", "2", "129.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "CHALLENGE", "challenge", "POINTER", "0", "3", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "ADJUSTMENT", "adjustment", "POINTER", "0", "4", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "NON-PATIENT SPECIMEN", "nonPatientSpecimen", "POINTER", "0", "5", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROPERTY", "property", "POINTER", "0", "6", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIME ASPECT", "timeAspect", "POINTER", "0", "7", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TIME MODIFIER", "timeModifier", "POINTER", "0", "17", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM", "system", "POINTER", "0", "8", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SCALE TYPE", "scaleType", "POINTER", "0", "9", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "METHOD TYPE", "methodType", "POINTER", "0", "10", "129.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLASS", "classVal", "POINTER", "0", "11", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE", "source", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "UNITS", "units", "POINTER", "0", "14", "129.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHECK DIGIT", "checkDigit", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATUS", "status", "SET_OF_CODES", "4", "1", "", List.of("1:DEL", "2:TRIAL", "3:DISCOURAGED"), false));
    list.add(new FileManDD.FieldSpec("22", "DATE LAST CHANGED", "dateLastChanged", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CHANGE TYPE", "changeType", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CHANGE REASON", "changeReason", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "VERSION NUMBER", "versionNumber", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SNOMED CODE", "snomedCode", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CLASSTYPE", "classtype", "SET_OF_CODES", "3", "1", "", List.of("1:LABORATORY", "2:CLINICAL", "3:CLAIMS", "4:SURVEYS"), false));
    list.add(new FileManDD.FieldSpec("80", "FULLY SPECIFIED NAME", "fullySpecifiedName", "STRING", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SHORTNAME", "shortname", "STRING", "81", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "VA COMMON DISPLAY NAME", "vaCommonDisplayName", "STRING", "82", "E1,100", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "LONG COMMON NAME", "longCommonName", "STRING", "83", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "EXTERNAL COPYRIGHT NOTICE", "externalCopyrightNotice", "WORD_PROCESSING", "84", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "EXAMPLE UCUM UNITS", "exampleUcumUnits", "STRING", "85", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "REPEAT OBSERVATION", "repeatObservation", "STRING", "86", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "ACTIVATION STATUS", "activationStatus", "MULTIPLE", "SS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "COMMENTS", "comments", "WORD_PROCESSING", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_129_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_129_1_0(list);
    return new FileManDD.FileSchema("129.1", "LOINC", "^ETSLNC(129.1,", List.copyOf(list));
  }

  private static void addFields_129_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPONENT", "component", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTIVE NAME", "descriptiveName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY NAME", "displayName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RELATED NAME", "relatedName", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_129_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_129_11_0(list);
    return new FileManDD.FileSchema("129.11", "LOINC COMPONENT", "^ETSLNC(129.11,", List.copyOf(list));
  }

  private static void addFields_129_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOINC ABBR", "loincAbbr", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE", "type", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUBTYPE", "subtype", "STRING", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_129_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_129_12_0(list);
    return new FileManDD.FileSchema("129.12", "LOINC AXIS CODES", "^ETSLNC(129.12,", List.copyOf(list));
  }

  private static void addFields_129_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_129_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_129_13_0(list);
    return new FileManDD.FileSchema("129.13", "LOINC METHOD CODES", "^ETSLNC(129.13,", List.copyOf(list));
  }

  private static void addFields_129_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM", "term", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_129_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_129_14_0(list);
    return new FileManDD.FileSchema("129.14", "LOINC EXCLUDED WORDS", "^ETSLNC(129.14,", List.copyOf(list));
  }

  private static void addFields_129_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RXCUI", "rxcui", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE (SAB)", "sourceSab", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TERM_TYPE (TTY)", "termTypeTty", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SUPPRESSION_FLAG (SUPPRESS)", "suppressionFlagSuppress", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CONTENT_VIEW_FLAG (CVF)", "contentViewFlagCvf", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RXAUI", "rxaui", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT (STR)", "textStr", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "ACTIVATION DATE", "activationDate", "DATE_FM", "VA", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_129_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_129_2_0(list);
    return new FileManDD.FileSchema("129.2", "RXNORM CONCEPT NAMES AND SOURCES", "^ETSRXN(129.2,", List.copyOf(list));
  }

  private static void addFields_129_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RXCUI", "rxcui", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE (SAB)", "sourceSab", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUPPRESSION FLAG (SUPPRESS)", "suppressionFlagSuppress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CONTENT_VIEW_FLAG (CVF)", "contentViewFlagCvf", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CODE", "code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ATTRIBUTE_NAME (ATN)", "attributeNameAtn", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ATTRIBUTE VALUE (ATV)", "attributeValueAtv", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "UNIQUE RECORD ID", "uniqueRecordId", "STRING", "VA", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_129_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_129_21_0(list);
    return new FileManDD.FileSchema("129.21", "RXNORM SIMPLE CONCEPT AND ATOM ATTRIBUTES", "^ETSRXN(129.21,", List.copyOf(list));
  }

  private static void addFields_129_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RXCUI1", "rxcui1", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATIONSHIP (REL)", "relationshipRel", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RXCUI2", "rxcui2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECONDARY RELATIONSHIP (RELA)", "secondaryRelationshipRela", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SOURCE (SAB)", "sourceSab", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SUPPRESSION_FLAG (SUPPRESS)", "suppressionFlagSuppress", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CONTENT_VIEW_FLAG (CVF)", "contentViewFlagCvf", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "UNIQUE RECORD ID", "uniqueRecordId", "STRING", "VA", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_129_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_129_22_0(list);
    return new FileManDD.FileSchema("129.22", "RXNORM RELATED CONCEPTS", "^ETSRXN(129.22,", List.copyOf(list));
  }

  private static void addFields_129_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RXCUI", "rxcui", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEMANTIC_TYPE (STY)", "semanticTypeSty", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CONTENT_VIEW_FLAG (CVF)", "contentViewFlagCvf", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "OBSOLETE", "obsolete", "SET_OF_CODES", "VA", "1", "", List.of("0:NOT OBSOLETE", "1:OBSOLETE"), false));
  }

  private static FileManDD.FileSchema buildSchema_129_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_129_23_0(list);
    return new FileManDD.FileSchema("129.23", "RXNORM SEMANTIC TYPES", "^ETSRXN(129.23,", List.copyOf(list));
  }

  private static void addFields_129_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE ABBREVIATION (RSAB)", "sourceAbbreviationRsab", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE_VERSION (SVER)", "sourceVersionSver", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SOURCE NAME (SON)", "sourceNameSon", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_129_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_129_24_0(list);
    return new FileManDD.FileSchema("129.24", "RXNORM SOURCE INFORMATION", "^ETSRXN(129.24,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(129.22) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String rxcui1,
      String relationshipRel,
      String rxcui2,
      String secondaryRelationshipRela,
      String sourceSab,
      String suppressionFlagSuppress,
      String contentViewFlagCvf,
      String uniqueRecordId,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "129.22",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VA", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (rxcui1 != null && !rxcui1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, rxcui1);
      if (relationshipRel != null && !relationshipRel.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, relationshipRel);
      if (rxcui2 != null && !rxcui2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, rxcui2);
      if (secondaryRelationshipRela != null && !secondaryRelationshipRela.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, secondaryRelationshipRela);
      if (sourceSab != null && !sourceSab.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, sourceSab);
      if (suppressionFlagSuppress != null && !suppressionFlagSuppress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, suppressionFlagSuppress);
      if (contentViewFlagCvf != null && !contentViewFlagCvf.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, contentViewFlagCvf);
      if (uniqueRecordId != null && !uniqueRecordId.isEmpty()) byNode.computeIfAbsent("VA", k -> new LinkedHashMap<>()).put(1, uniqueRecordId);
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
      return new State(id, "ETS", 583, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ets-583-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ets-583-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ets-583-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ETS583Entity(EventSourcedEntityContext context) {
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

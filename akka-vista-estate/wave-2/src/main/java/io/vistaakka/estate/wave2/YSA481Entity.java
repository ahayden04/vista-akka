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
 *   Prefix: YSA | Name: YS*5.01*10 (MENTAL HEALTH) | ^DIC(9.4) IEN: 481 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 40 total ^DD fields) | Primary File: #601 (^YTT(601,)
 *   Mapped RPCs: 3 | MUMPS Routines: 29
 */
@Component(id = "vista-ysa-481")
public class YSA481Entity extends EventSourcedEntity<YSA481Entity.State, YSA481Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("601:^YTT(601,", "601.3:^YTT(601.3,");
  public static final List<String> MAPPED_RPCS = List.of("YSRP ASI NARRATIVE", "YSRP ASI ITEM", "YTAPI ASI FACTORS");
  public static final String PRIMARY_FILE_NUM = "601";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 40;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("601", buildSchema_601());
    map.put("601.3", buildSchema_601_3());
    return Map.copyOf(map);
  }

  private static void addFields_601_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT", "instrument", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM NUMBER", "itemNumber", "MULTIPLE", "Q", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEST ENTRY MODE", "testEntryMode", "SET_OF_CODES", "0", "2", "", List.of("I:INTERACTIVE ONLY"), false));
    list.add(new FileManDD.FieldSpec("3", "TEST CLERICAL ENTRY NUMBER", "testClericalEntryNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEST CLERICAL ENTRY STRING", "testClericalEntryString", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TEST UNIT PRICE", "testUnitPrice", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ADMINISTRATION CODE", "administrationCode", "STRING", "A", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REPORT CODE", "reportCode", "STRING", "R", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLERK TEST TRANSFORMATION CODE", "clerkTestTransformationCode", "STRING", "T", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TEST COPYRIGHT HOLDER", "testCopyrightHolder", "POINTER", "0", "6", "601.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TEST COPYRIGHT DATE", "testCopyrightDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TEST TYPE", "testType", "SET_OF_CODES", "0", "8", "", List.of("V:VOCATIONAL"), false));
    list.add(new FileManDD.FieldSpec("13", "PRINT TITLE", "printTitle", "STRING", "P", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TEST MAX SCALE LENGTH", "testMaxScaleLength", "NUMBER", "P", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TEST SCALE TYPE", "testScaleType", "STRING", "P", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TEST SCALE NUMBER", "testScaleNumber", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "GENERAL REPORT TEXT NO.", "generalReportTextNo", "MULTIPLE", "G", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MALE REPORT TEXT NUMBER", "maleReportTextNumber", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FEMALE REPORT TEXT NUMBER", "femaleReportTextNumber", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "INSTRUMENT TYPE", "instrumentType", "SET_OF_CODES", "0", "9", "", List.of("I:INTERVIEW", "T:TEST", "B:BATTERY", "U:UTILITY"), false));
    list.add(new FileManDD.FieldSpec("21", "EXEMPT TEST", "exemptTest", "SET_OF_CODES", "0", "10", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "NUMBER OF ITEMS", "numberOfItems", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "NUMBER OF TEST SCALES", "numberOfTestScales", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "TEST AUTHORS", "testAuthors", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TEST PUBLISHER", "testPublisher", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TEST FORM", "testForm", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "TEST NORMS DESCRIPTION", "testNormsDescription", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TEST USES", "testUses", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TEST REPORT DESCRIPTION", "testReportDescription", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INTERVIEW SOURCE", "interviewSource", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "INTERVIEW DESCRIPTION", "interviewDescription", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "OPERATIONAL", "operational", "SET_OF_CODES", "0", "13", "", List.of("N:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "SPECIAL ADMIN CODE", "specialAdminCode", "STRING", "C", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FORM NAME", "formName", "STRING", "P", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "LICENSE STATUS", "licenseStatus", "SET_OF_CODES", "0", "14", "", List.of("N:NONE"), false));
    list.add(new FileManDD.FieldSpec("36", "FORM NUMBER", "formNumber", "STRING", "P", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "EXEMPT BY", "exemptBy", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "DAY LIMIT FOR RESTART", "dayLimitForRestart", "NUMBER", "0", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(38);
    addFields_601_0(list);
    return new FileManDD.FileSchema("601", "MH INSTRUMENT", "^YTT(601,", List.copyOf(list));
  }

  private static void addFields_601_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_3_0(list);
    return new FileManDD.FileSchema("601.3", "COPYRIGHT HOLDER", "^YTT(601.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(601) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String instrument,
      String testEntryMode,
      Double testClericalEntryNumber,
      String testClericalEntryString,
      Double testUnitPrice,
      String testCopyrightHolder,
      String testCopyrightDate,
      String testType,
      String instrumentType,
      String exemptTest,
      Double numberOfItems,
      Double numberOfTestScales,
      String operational,
      String licenseStatus,
      String exemptBy,
      Double dayLimitForRestart,
      String administrationCode,
      String reportCode,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "601",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16")),
          FileManDD.extractPiece(rawNodes.getOrDefault("A", ""), "E1,240"),
          FileManDD.extractPiece(rawNodes.getOrDefault("R", ""), "E1,240"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (instrument != null && !instrument.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, instrument);
      if (testEntryMode != null && !testEntryMode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, testEntryMode);
      if (testClericalEntryNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(testClericalEntryNumber));
      if (testClericalEntryString != null && !testClericalEntryString.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, testClericalEntryString);
      if (testUnitPrice != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(testUnitPrice));
      if (testCopyrightHolder != null && !testCopyrightHolder.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, testCopyrightHolder);
      if (testCopyrightDate != null && !testCopyrightDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, testCopyrightDate);
      if (testType != null && !testType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, testType);
      if (instrumentType != null && !instrumentType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, instrumentType);
      if (exemptTest != null && !exemptTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, exemptTest);
      if (numberOfItems != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(numberOfItems));
      if (numberOfTestScales != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(numberOfTestScales));
      if (operational != null && !operational.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, operational);
      if (licenseStatus != null && !licenseStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, licenseStatus);
      if (exemptBy != null && !exemptBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, exemptBy);
      if (dayLimitForRestart != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, String.valueOf(dayLimitForRestart));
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
      return new State(id, "YSA", 481, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ysa-481-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ysa-481-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ysa-481-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public YSA481Entity(EventSourcedEntityContext context) {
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

package io.vistaakka.estate.wave4;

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
 *   Prefix: QAM | Name: CLINICAL MONITORING SYSTEM | ^DIC(9.4) IEN: 320 | Wave: 4
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 74 total ^DD fields) | Primary File: #743.2 (^QA(743.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 79
 */
@Component(id = "vista-qam-320")
public class QAM320Entity extends EventSourcedEntity<QAM320Entity.State, QAM320Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("743:^QA(743,", "743.1:^QA(743.1,", "743.2:^QA(743.2,", "743.3:^QA(743.3,", "743.4:^QA(743.4,", "743.5:^QA(743.5,", "743.6:^QA(743.6,", "743.91:^QA(743.91,", "743.92:^QA(743.92,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "743.2";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 74;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("743", buildSchema_743());
    map.put("743.1", buildSchema_743_1());
    map.put("743.2", buildSchema_743_2());
    map.put("743.3", buildSchema_743_3());
    map.put("743.4", buildSchema_743_4());
    map.put("743.5", buildSchema_743_5());
    map.put("743.6", buildSchema_743_6());
    map.put("743.91", buildSchema_743_91());
    map.put("743.92", buildSchema_743_92());
    return Map.copyOf(map);
  }

  private static void addFields_743_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TITLE", "title", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SERVICE", "service", "POINTER", "0", "3", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STANDARD OF CARE", "standardOfCare", "WORD_PROCESSING", "STDC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CLINICAL INDICATOR", "clinicalIndicator", "WORD_PROCESSING", "CLIN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RATIONALE", "rationale", "MULTIPLE", "RAT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "AUTO ENROLL MONITOR", "autoEnrollMonitor", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("7", "MONITOR STATUS", "monitorStatus", "SET_OF_CODES", "0", "5", "", List.of("1:FINISHED", "0:UNDER CONSTRUCTION"), false));
    list.add(new FileManDD.FieldSpec("20", "CONDITION", "condition", "MULTIPLE", "COND", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FALL OUT RELATIONSHIP", "fallOutRelationship", "STRING", "REL", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SAMPLE RELATIONSHIP", "sampleRelationship", "STRING", "SMP", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OTHER DATA TO CAPTURE", "otherDataToCapture", "MULTIPLE", "DAT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "TIME FRAME", "timeFrame", "POINTER", "1", "1", "743.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MINIMUM SAMPLE", "minimumSample", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "THRESHOLD", "threshold", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "HI/LO PERCENT", "hiLoPercent", "SET_OF_CODES", "1", "4", "", List.of("H:HIGH", "L:LOW"), false));
    list.add(new FileManDD.FieldSpec("54", "ON/OFF SWITCH", "onOffSwitch", "SET_OF_CODES", "1", "5", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec("55", "START DATE", "startDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "END DATE", "endDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "PRINT DAILY FALL OUT LIST", "printDailyFallOutList", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("58", "PRINT DAILY WORKSHEETS", "printDailyWorksheets", "SET_OF_CODES", "1", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "BULLETIN WHEN THRESHOLD MET", "bulletinWhenThresholdMet", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "BULLETIN AT END OF TIME FRAME", "bulletinAtEndOfTimeFrame", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "BULLETIN WHEN MIN SAMPLE MET", "bulletinWhenMinSampleMet", "SET_OF_CODES", "1", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("62", "BULLETIN MAIL GROUP", "bulletinMailGroup", "POINTER", "1", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ALLOW 'DUPLICATE' FALL OUTS", "allowDuplicateFallOuts", "SET_OF_CODES", "1", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "CONDITION FOR DATE OF EVENT", "conditionForDateOfEvent", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SPECIAL FUNCTIONS ROUTINE", "specialFunctionsRoutine", "STRING", "SFR", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "WORKSHEET ROUTINE", "worksheetRoutine", "STRING", "WSR", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_743_0(list);
    return new FileManDD.FileSchema("743", "QA MONITOR", "^QA(743,", List.copyOf(list));
  }

  private static void addFields_743_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "MONITOR", "monitor", "POINTER", "0", "2", "743", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EVENT DATE", "eventDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE RECORD CREATED", "dateRecordCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATA", "data", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "AUDIT", "audit", "POINTER", "AUDIT", "1", "740.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_743_1_0(list);
    return new FileManDD.FileSchema("743.1", "FALL OUT", "^QA(743.1,", List.copyOf(list));
  }

  private static void addFields_743_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONITOR", "monitor", "POINTER", "0", "1", "743", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "END DATE", "endDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FALL OUTS", "fallOuts", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SAMPLE SIZE", "sampleSize", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "THRESHOLD MET", "thresholdMet", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "DATE THRESHOLD MET", "dateThresholdMet", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "THRESHOLD BULLETIN SENT", "thresholdBulletinSent", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FRAME BULLETIN SENT", "timeFrameBulletinSent", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "MIN SAMPLE BULLETIN SENT", "minSampleBulletinSent", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "DATE SAMPLE SIZE LAST EDITED", "dateSampleSizeLastEdited", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_743_2_0(list);
    return new FileManDD.FileSchema("743.2", "MONITOR HISTORY", "^QA(743.2,", List.copyOf(list));
  }

  private static void addFields_743_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTO ENROLL CONDITION", "autoEnrollCondition", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "CONDITION CODE", "conditionCode", "STRING", "COND", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARAMETER CODE", "parameterCode", "STRING", "PARM", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATA ELEMENT", "dataElement", "MULTIPLE", "ELEM", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_743_3_0(list);
    return new FileManDD.FileSchema("743.3", "CONDITION", "^QA(743.3,", List.copyOf(list));
  }

  private static void addFields_743_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PARENT FILE", "parentFile", "POINTER", "0", "3", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DICTIONARY NUMBER", "dictionaryNumber", "MULTIPLE", "DD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DIR(0)", "dir0", "STRING", "DIR0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DIR(?)", "dir", "STRING", "DIRQ", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DIR(?,#)", "dir2", "WORD_PROCESSING", "DIR1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DIR OUTPUT TRANSFORM", "dirOutputTransform", "STRING", "DIROUT", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DIR(??)", "dir3", "STRING", "DIRQQ", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DIR(A)", "dirA", "STRING", "DIR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DIR(B)", "dirB", "STRING", "DIR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DIR(T)", "dirT", "NUMBER", "DIR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "DIR(A,#)", "dirA2", "WORD_PROCESSING", "DIR2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CODE TO CREATE DATA POINTERS", "codeToCreateDataPointers", "STRING", "POINT", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_743_4_0(list);
    return new FileManDD.FileSchema("743.4", "DATA ELEMENT", "^QA(743.4,", List.copyOf(list));
  }

  private static void addFields_743_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT FILE", "parentFile", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GROUP MEMBER", "groupMember", "MULTIPLE", "GRP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_743_5_0(list);
    return new FileManDD.FileSchema("743.5", "GROUP", "^QA(743.5,", List.copyOf(list));
  }

  private static void addFields_743_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RUN DATE", "runDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MONITOR", "monitor", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_743_6_0(list);
    return new FileManDD.FileSchema("743.6", "AUTO ENROLL RUN DATE", "^QA(743.6,", List.copyOf(list));
  }

  private static void addFields_743_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUIRES EXPLANATION", "requiresExplanation", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_743_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_743_91_0(list);
    return new FileManDD.FileSchema("743.91", "RATIONALE", "^QA(743.91,", List.copyOf(list));
  }

  private static void addFields_743_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "START/END DATE CODE", "startEndDateCode", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_743_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_743_92_0(list);
    return new FileManDD.FileSchema("743.92", "TIME FRAME", "^QA(743.92,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(743.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String monitor,
      String startDate,
      String endDate,
      Double fallOuts,
      Double sampleSize,
      String thresholdMet,
      String dateThresholdMet,
      String thresholdBulletinSent,
      String timeFrameBulletinSent,
      String minSampleBulletinSent,
      String dateSampleSizeLastEdited,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "743.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (monitor != null && !monitor.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, monitor);
      if (startDate != null && !startDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, startDate);
      if (endDate != null && !endDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, endDate);
      if (fallOuts != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(fallOuts));
      if (sampleSize != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(sampleSize));
      if (thresholdMet != null && !thresholdMet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, thresholdMet);
      if (dateThresholdMet != null && !dateThresholdMet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dateThresholdMet);
      if (thresholdBulletinSent != null && !thresholdBulletinSent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, thresholdBulletinSent);
      if (timeFrameBulletinSent != null && !timeFrameBulletinSent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, timeFrameBulletinSent);
      if (minSampleBulletinSent != null && !minSampleBulletinSent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, minSampleBulletinSent);
      if (dateSampleSizeLastEdited != null && !dateSampleSizeLastEdited.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dateSampleSizeLastEdited);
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
      return new State(id, "QAM", 320, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("qam-320-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("qam-320-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("qam-320-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public QAM320Entity(EventSourcedEntityContext context) {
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

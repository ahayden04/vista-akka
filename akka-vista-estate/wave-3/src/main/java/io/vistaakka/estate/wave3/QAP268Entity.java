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
 *   Prefix: QAP | Name: SURVEY GENERATOR | ^DIC(9.4) IEN: 268 | Wave: 3
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 24 total ^DD fields) | Primary File: #748.2 (^QA(748.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 39
 */
@Component(id = "vista-qap-268")
public class QAP268Entity extends EventSourcedEntity<QAP268Entity.State, QAP268Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("748:^QA(748,", "748.2:^QA(748.2,", "748.25:^QA(748.25,", "748.3:^QA(748.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "748.2";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 24;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("748", buildSchema_748());
    map.put("748.2", buildSchema_748_2());
    map.put("748.25", buildSchema_748_25());
    map.put("748.3", buildSchema_748_3());
    return Map.copyOf(map);
  }

  private static void addFields_748_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "TITLE", "title", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATION OF SURVEY DEVELOPER", "stationOfSurveyDeveloper", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LAST DATE FOR USAGE", "lastDateForUsage", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PASSWORD", "password", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("r:READY FOR USE", "d:UNDER MAINTENANCE/DEVELOPMENT", "e:ACTIVE LIFE EXPIRED"), true));
    list.add(new FileManDD.FieldSpec(".055", "DEVELOPER", "developer", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "INSTRUCTIONS FOR USE", "instructionsForUse", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ARE ALL DEMOGRAPHICS REQUIRED?", "areAllDemographicsRequired", "SET_OF_CODES", "0", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AUTHORIZED EDITORS", "authorizedEditors", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEMOGRAPHIC DATA ITEM", "demographicDataItem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MULTI-ENTRY PASSWORD", "multiEntryPassword", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATISTICS VIEW STATUS", "statisticsViewStatus", "SET_OF_CODES", "0", "10", "", List.of("c:CREATOR/EDITORS ONLY", "n:NO RESTRICTIONS"), true));
  }

  private static FileManDD.FileSchema buildSchema_748() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_748_0(list);
    return new FileManDD.FileSchema("748", "SURVEY", "^QA(748,", List.copyOf(list));
  }

  private static void addFields_748_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NAME", "fileName", "POINTER", "0", "1", "1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_748_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_748_2_0(list);
    return new FileManDD.FileSchema("748.2", "DEMOGRAPHIC REFERENCE", "^QA(748.2,", List.copyOf(list));
  }

  private static void addFields_748_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURVEY", "survey", "POINTER", "0", "1", "748", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "QUESTION", "question", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_748_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_748_25_0(list);
    return new FileManDD.FileSchema("748.25", "SURVEY QUESTIONS", "^QA(748.25,", List.copyOf(list));
  }

  private static void addFields_748_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURVEY", "survey", "POINTER", "0", "1", "748", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTION NUMBER", "questionNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARTICIPANT", "participant", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SURVEY COMPLETION STATUS", "surveyCompletionStatus", "SET_OF_CODES", "0", "3", "", List.of("c:COMPLETED", "s:SUSPENDED", "i:IN PROGRESS"), false));
    list.add(new FileManDD.FieldSpec("4", "LAST QUESTION ANSWERED", "lastQuestionAnswered", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAST QUESTION NUMBER", "lastQuestionNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEMOGRAPHIC QUESTION", "demographicQuestion", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_748_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_748_3_0(list);
    return new FileManDD.FileSchema("748.3", "SURVEY RESPONSE DATA", "^QA(748.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(748.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String fileName,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "748.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fileName != null && !fileName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, fileName);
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
      return new State(id, "QAP", 268, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("qap-268-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("qap-268-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("qap-268-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public QAP268Entity(EventSourcedEntityContext context) {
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

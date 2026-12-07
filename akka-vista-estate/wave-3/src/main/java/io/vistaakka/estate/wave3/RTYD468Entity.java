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
 *   Prefix: RTYD | Name: RT PATCH 23 | ^DIC(9.4) IEN: 468 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 18 total ^DD fields) | Primary File: #194.2 (^RTV(194.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-rtyd-468")
public class RTYD468Entity extends EventSourcedEntity<RTYD468Entity.State, RTYD468Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("194.2:^RTV(194.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "194.2";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 18;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("194.2", buildSchema_194_2());
    return Map.copyOf(map);
  }

  private static void addFields_194_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PULL LIST", "pullList", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE RECORDS NEEDED", "dateRecordsNeeded", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER ENTERING REQUEST", "userEnteringRequest", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RECORD TYPE RESTRICTION", "recordTypeRestriction", "POINTER", "0", "4", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BORROWER", "borrower", "POINTER", "0", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PULL LIST STATUS", "pullListStatus", "SET_OF_CODES", "0", "6", "", List.of("c:CHARGED", "x:CANCELLED", "r:REQUESTED"), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME CURRENT STATUS", "dateTimeCurrentStatus", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "USER RESPONSIBLE FOR STATUS", "userResponsibleForStatus", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CANCEL REASON", "cancelReason", "POINTER", "0", "9", "195.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TYPE OF LIST", "typeOfList", "SET_OF_CODES", "0", "10", "", List.of("1:SCHEDULING", "2:ADHOC", "3:RECORD RETIREMENT"), false));
    list.add(new FileManDD.FieldSpec("11", "VOLUMES REQUESTED", "volumesRequested", "SET_OF_CODES", "0", "11", "", List.of("A:ALL VOLUMES", "L:LATEST VOLUME"), false));
    list.add(new FileManDD.FieldSpec("12", "INSTITUTION OF BORROWER", "institutionOfBorrower", "POINTER", "0", "12", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DATE/TIME PULL LIST PRINTED", "dateTimePullListPrinted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE/TIME LAST UPDATED", "dateTimeLastUpdated", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "APPLICATION", "application", "POINTER", "0", "15", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "HOLDING AREA", "holdingArea", "POINTER", "0", "16", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_194_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_194_2_0(list);
    return new FileManDD.FileSchema("194.2", "PULL LIST", "^RTV(194.2,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(194.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String pullList,
      String dateRecordsNeeded,
      String userEnteringRequest,
      String recordTypeRestriction,
      String borrower,
      String pullListStatus,
      String dateTimeCurrentStatus,
      String userResponsibleForStatus,
      String cancelReason,
      String typeOfList,
      String volumesRequested,
      String institutionOfBorrower,
      String dateTimePullListPrinted,
      String dateTimeLastUpdated,
      String application,
      String holdingArea,
      Double number,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "194.2",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (pullList != null && !pullList.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, pullList);
      if (dateRecordsNeeded != null && !dateRecordsNeeded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, dateRecordsNeeded);
      if (userEnteringRequest != null && !userEnteringRequest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, userEnteringRequest);
      if (recordTypeRestriction != null && !recordTypeRestriction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, recordTypeRestriction);
      if (borrower != null && !borrower.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, borrower);
      if (pullListStatus != null && !pullListStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, pullListStatus);
      if (dateTimeCurrentStatus != null && !dateTimeCurrentStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dateTimeCurrentStatus);
      if (userResponsibleForStatus != null && !userResponsibleForStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, userResponsibleForStatus);
      if (cancelReason != null && !cancelReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, cancelReason);
      if (typeOfList != null && !typeOfList.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, typeOfList);
      if (volumesRequested != null && !volumesRequested.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, volumesRequested);
      if (institutionOfBorrower != null && !institutionOfBorrower.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, institutionOfBorrower);
      if (dateTimePullListPrinted != null && !dateTimePullListPrinted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, dateTimePullListPrinted);
      if (dateTimeLastUpdated != null && !dateTimeLastUpdated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, dateTimeLastUpdated);
      if (application != null && !application.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, application);
      if (holdingArea != null && !holdingArea.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, holdingArea);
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
      return new State(id, "RTYD", 468, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rtyd-468-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rtyd-468-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rtyd-468-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RTYD468Entity(EventSourcedEntityContext context) {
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

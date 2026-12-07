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
 *   Prefix: RTYA | Name: HELP/.01/RT PARAMETERS | ^DIC(9.4) IEN: 362 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 17 total ^DD fields) | Primary File: #195.4 (^DIC(195.4,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-rtya-362")
public class RTYA362Entity extends EventSourcedEntity<RTYA362Entity.State, RTYA362Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("195.4:^DIC(195.4,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "195.4";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 17;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("195.4", buildSchema_195_4());
    return Map.copyOf(map);
  }

  private static void addFields_195_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUEUE THRESHOLD", "queueThreshold", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NULL QUEUING DEVICE", "nullQueuingDevice", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPERATING CONDITIONS", "operatingConditions", "SET_OF_CODES", "0", "4", "", List.of("n:NORMAL", "e:EMERGENCY(NORMAL COMPUTER DOWN)"), true));
    list.add(new FileManDD.FieldSpec("5", "BATCH RECORD,XRAY REQUESTS", "batchRecordXrayRequests", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "BATCH REQUESTS CUTOFF (days)", "batchRequestsCutoffDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OK TO PURGE REQUESTS?", "okToPurgeRequests", "SET_OF_CODES", "0", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "OK TO PURGE PULL LISTS?", "okToPurgePullLists", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "OK TO PURGE MOVEMENT LOGS?", "okToPurgeMovementLogs", "SET_OF_CODES", "0", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "LABEL PRINTER COOLER", "labelPrinterCooler", "NUMBER", "COOL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INSTITUTION/STATION NUMBER", "institutionStationNumber", "STRING", "SITE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MAS INTERFACE STATUS", "masInterfaceStatus", "SET_OF_CODES", "UP", "1", "", List.of("0:DOWN", "1:UP"), false));
    list.add(new FileManDD.FieldSpec("101", "MAS TRACKING APPLICATION", "masTrackingApplication", "POINTER", "MAS", "1", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "RECORD TYPE FOR MEDICAL FOLDER", "recordTypeForMedicalFolder", "POINTER", "MAS", "2", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "RADIOLOGY INTERFACE STATUS", "radiologyInterfaceStatus", "SET_OF_CODES", "UP", "2", "", List.of("0:DOWN", "1:UP"), false));
    list.add(new FileManDD.FieldSpec("201", "RADIOLOGY TRACKING APPLICATION", "radiologyTrackingApplication", "POINTER", "RAD", "1", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "RECORD TYPE FOR MASTER JACKET", "recordTypeForMasterJacket", "POINTER", "RAD", "2", "195.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_195_4_0(list);
    return new FileManDD.FileSchema("195.4", "RECORD TRACKING SYSTEM PARAMETERS", "^DIC(195.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(195.4) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double queueThreshold,
      String nullQueuingDevice,
      String operatingConditions,
      String batchRecordXrayRequests,
      Double batchRequestsCutoffDays,
      String okToPurgeRequests,
      String okToPurgePullLists,
      String okToPurgeMovementLogs,
      Double labelPrinterCooler,
      String institutionStationNumber,
      String masInterfaceStatus,
      String masTrackingApplication,
      String recordTypeForMedicalFolder,
      String radiologyInterfaceStatus,
      String radiologyTrackingApplication,
      String recordTypeForMasterJacket,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "195.4",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("COOL", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("SITE", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("UP", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("MAS", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("MAS", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("UP", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RAD", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RAD", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (queueThreshold != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(queueThreshold));
      if (nullQueuingDevice != null && !nullQueuingDevice.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, nullQueuingDevice);
      if (operatingConditions != null && !operatingConditions.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, operatingConditions);
      if (batchRecordXrayRequests != null && !batchRecordXrayRequests.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, batchRecordXrayRequests);
      if (batchRequestsCutoffDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(batchRequestsCutoffDays));
      if (okToPurgeRequests != null && !okToPurgeRequests.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, okToPurgeRequests);
      if (okToPurgePullLists != null && !okToPurgePullLists.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, okToPurgePullLists);
      if (okToPurgeMovementLogs != null && !okToPurgeMovementLogs.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, okToPurgeMovementLogs);
      if (labelPrinterCooler != null) byNode.computeIfAbsent("COOL", k -> new LinkedHashMap<>()).put(1, String.valueOf(labelPrinterCooler));
      if (institutionStationNumber != null && !institutionStationNumber.isEmpty()) byNode.computeIfAbsent("SITE", k -> new LinkedHashMap<>()).put(1, institutionStationNumber);
      if (masInterfaceStatus != null && !masInterfaceStatus.isEmpty()) byNode.computeIfAbsent("UP", k -> new LinkedHashMap<>()).put(1, masInterfaceStatus);
      if (masTrackingApplication != null && !masTrackingApplication.isEmpty()) byNode.computeIfAbsent("MAS", k -> new LinkedHashMap<>()).put(1, masTrackingApplication);
      if (recordTypeForMedicalFolder != null && !recordTypeForMedicalFolder.isEmpty()) byNode.computeIfAbsent("MAS", k -> new LinkedHashMap<>()).put(2, recordTypeForMedicalFolder);
      if (radiologyInterfaceStatus != null && !radiologyInterfaceStatus.isEmpty()) byNode.computeIfAbsent("UP", k -> new LinkedHashMap<>()).put(2, radiologyInterfaceStatus);
      if (radiologyTrackingApplication != null && !radiologyTrackingApplication.isEmpty()) byNode.computeIfAbsent("RAD", k -> new LinkedHashMap<>()).put(1, radiologyTrackingApplication);
      if (recordTypeForMasterJacket != null && !recordTypeForMasterJacket.isEmpty()) byNode.computeIfAbsent("RAD", k -> new LinkedHashMap<>()).put(2, recordTypeForMasterJacket);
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
      return new State(id, "RTYA", 362, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rtya-362-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rtya-362-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rtya-362-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RTYA362Entity(EventSourcedEntityContext context) {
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

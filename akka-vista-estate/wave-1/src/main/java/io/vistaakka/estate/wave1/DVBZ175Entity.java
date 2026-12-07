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
 *   Prefix: DVBZ | Name: DVBZ | ^DIC(9.4) IEN: 175 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 23 total ^DD fields) | Primary File: #395 (^DVB(395,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-dvbz-175")
public class DVBZ175Entity extends EventSourcedEntity<DVBZ175Entity.State, DVBZ175Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("395:^DVB(395,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "395";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 23;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("395", buildSchema_395());
    return Map.copyOf(map);
  }

  private static void addFields_395_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "USE HINQ SCREENS?", "useHinqScreens", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "USE HIGH INTENSITY?", "useHighIntensity", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "AUTO-REQUEUE OF IDCU ERRORS", "autoRequeueOfIdcuErrors", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("8", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HINQ MAIL MESSAGES", "hinqMailMessages", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "NEW IDCU INTERFACE", "newIdcuInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("12", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "IDCU ADDRESS", "idcuAddress", "SET_OF_CODES", "HQVD", "1", "", List.of("DMS.BDNE:Philadelphia", "DMS.BDNC:Hines", "DMS.BDNW:Austin", "DMS.BDNM:Midwest", "DMS.BDNS:Philadelphia"), false));
    list.add(new FileManDD.FieldSpec("17", "IDCU USERNAME-PASSWORD", "idcuUsernamePassword", "STRING", "HQVD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "*HINQ device name", "hinqDeviceName", "STRING", "HQVD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "*BATCH DEVICE NAME", "batchDeviceName", "STRING", "HQVD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INSTITUTION/STATION NUMBER", "institutionStationNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "RDPC IP ADDRESS", "rdpcIpAddress", "STRING", "HQIP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "AAC PORT DESIGNATOR", "aacPortDesignator", "NUMBER", "HQIP", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_395_0(list);
    return new FileManDD.FileSchema("395", "DVB PARAMETERS", "^DVB(395,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(395) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double one,
      String institutionStationNumber,
      String useHighIntensity,
      String hinqMailMessages,
      String useHinqScreens,
      String networkDay,
      String lastNetWorkday,
      Double gmtOffset,
      String networkEnabled,
      String batchProcessingEnabled,
      String autoRequeueOfIdcuErrors,
      Double autoRequeueLimit,
      Double requeueCounter,
      String newIdcuInterface,
      Double rdpcTimeDifference,
      String askMedicalCenterDivision,
      String idcuAddress,
      String idcuUsernamePassword,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "395",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "12")),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQVD", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQVD", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (one != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(one));
      if (institutionStationNumber != null && !institutionStationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, institutionStationNumber);
      if (useHighIntensity != null && !useHighIntensity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, useHighIntensity);
      if (hinqMailMessages != null && !hinqMailMessages.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, hinqMailMessages);
      if (useHinqScreens != null && !useHinqScreens.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, useHinqScreens);
      if (networkDay != null && !networkDay.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(1, networkDay);
      if (lastNetWorkday != null && !lastNetWorkday.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(2, lastNetWorkday);
      if (gmtOffset != null) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(3, String.valueOf(gmtOffset));
      if (networkEnabled != null && !networkEnabled.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(4, networkEnabled);
      if (batchProcessingEnabled != null && !batchProcessingEnabled.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(5, batchProcessingEnabled);
      if (autoRequeueOfIdcuErrors != null && !autoRequeueOfIdcuErrors.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(7, autoRequeueOfIdcuErrors);
      if (autoRequeueLimit != null) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(8, String.valueOf(autoRequeueLimit));
      if (requeueCounter != null) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(9, String.valueOf(requeueCounter));
      if (newIdcuInterface != null && !newIdcuInterface.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(11, newIdcuInterface);
      if (rdpcTimeDifference != null) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(12, String.valueOf(rdpcTimeDifference));
      if (askMedicalCenterDivision != null && !askMedicalCenterDivision.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(13, askMedicalCenterDivision);
      if (idcuAddress != null && !idcuAddress.isEmpty()) byNode.computeIfAbsent("HQVD", k -> new LinkedHashMap<>()).put(1, idcuAddress);
      if (idcuUsernamePassword != null && !idcuUsernamePassword.isEmpty()) byNode.computeIfAbsent("HQVD", k -> new LinkedHashMap<>()).put(2, idcuUsernamePassword);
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
      return new State(id, "DVBZ", 175, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvbz-175-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvbz-175-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvbz-175-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVBZ175Entity(EventSourcedEntityContext context) {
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

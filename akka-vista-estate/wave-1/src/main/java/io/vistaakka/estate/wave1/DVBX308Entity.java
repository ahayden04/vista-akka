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
 *   Prefix: DVBX | Name: HINQ ALERT patch | ^DIC(9.4) IEN: 308 | Wave: 1
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 41 total ^DD fields) | Primary File: #395.5 (^DVB(395.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-dvbx-308")
public class DVBX308Entity extends EventSourcedEntity<DVBX308Entity.State, DVBX308Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("395:^DVB(395,", "395.5:^DVB(395.5,", "395.7:^DVB(395.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "395.5";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 41;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("395", buildSchema_395());
    map.put("395.5", buildSchema_395_5());
    map.put("395.7", buildSchema_395_7());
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

  private static void addFields_395_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT", "recipient", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIME OF STATUS CHANGE", "timeOfStatusChange", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ABBREVIATED", "P:PENDING", "E:ERROR", "N:NEW MAIL", "V:IDCU ERROR"), false));
    list.add(new FileManDD.FieldSpec("5", "UPDATED?", "updated", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO", "I:IGNORED"), false));
    list.add(new FileManDD.FieldSpec("6", "ALERT SET", "alertSet", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "Message-ID", "messageId", "POINTER", "0", "7", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MESSAGE IN TIME", "messageInTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "9", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REQUESTOR", "requestor", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATA STRING OUT", "dataStringOut", "STRING", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATA STRING IN", "dataStringIn", "MULTIPLE", "RS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_395_5_0(list);
    return new FileManDD.FileSchema("395.5", "HINQ SUSPENSE", "^DVB(395.5,", List.copyOf(list));
  }

  private static void addFields_395_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER NAME", "userName", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME", "dateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ALERT ACTION", "alertAction", "SET_OF_CODES", "0", "4", "", List.of("c:CORRECTED ALERT", "a:ACKNOWLEDGED ALERT"), false));
    list.add(new FileManDD.FieldSpec("5", "USER THAT PROCESSED ALERT", "userThatProcessedAlert", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME ALERT WAS PROCESSED", "dateTimeAlertWasProcessed", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_395_7_0(list);
    return new FileManDD.FileSchema("395.7", "HINQ AUDIT", "^DVB(395.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(395.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String recipient,
      String timeOfStatusChange,
      String status,
      String updated,
      String alertSet,
      String messageId,
      String messageInTime,
      String medicalCenterDivision,
      String dataStringOut,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "395.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("HQ", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (recipient != null && !recipient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, recipient);
      if (timeOfStatusChange != null && !timeOfStatusChange.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, timeOfStatusChange);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, status);
      if (updated != null && !updated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, updated);
      if (alertSet != null && !alertSet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, alertSet);
      if (messageId != null && !messageId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, messageId);
      if (messageInTime != null && !messageInTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, messageInTime);
      if (medicalCenterDivision != null && !medicalCenterDivision.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, medicalCenterDivision);
      if (dataStringOut != null && !dataStringOut.isEmpty()) byNode.computeIfAbsent("HQ", k -> new LinkedHashMap<>()).put(1, dataStringOut);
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
      return new State(id, "DVBX", 308, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvbx-308-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvbx-308-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvbx-308-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVBX308Entity(EventSourcedEntityContext context) {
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

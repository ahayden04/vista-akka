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
 *   Prefix: HMP | Name: HEALTH MANAGEMENT PLATFORM | ^DIC(9.4) IEN: 578 | Wave: 2
 *   Owned FileMan Files: 10 (10 with live ^DD schemas, 60 total ^DD fields) | Primary File: #800000.21 (^HMPD(800000.21,)
 *   Mapped RPCs: 43 | MUMPS Routines: 128
 */
@Component(id = "vista-hmp-578")
public class HMP578Entity extends EventSourcedEntity<HMP578Entity.State, HMP578Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("800000:^HMP(800000,", "800000.1:^HMP(800000.1,", "800000.11:^HMP(800000.11,", "800000.2:^HMPD(800000.2,", "800000.21:^HMPD(800000.21,", "800000.22:^HMPD(800000.22,", "800001:^HMPPANEL(", "800001.2:^HMPROSTR(800001.2,", "800001.5:^HMP(800001.5,\"PTAPPT\",", "800003:^HMPLOG(800003,");
  public static final List<String> MAPPED_RPCS = List.of("HMP PATIENT ACTIVITY", "HMP APPOINTMENTS", "HMP DATA VERSION", "HMP DELETE OBJECT", "HMP GET CHECKSUM", "HMP GET OBJECT", "HMP GET OPERATIONAL DATA", "HMP GET PATIENT DATA", "HMP GET PATIENT DATA JSON", "HMP GET REFERENCE DATA", "HMP INPATIENTS", "HMP PUT DEMOGRAPHICS", "HMP PUT OBJECT", "HMP PUT PATIENT DATA", "HMP SUBSCRIBE", "HMP WRITEBACK PT DEM");
  public static final String PRIMARY_FILE_NUM = "800000.21";
  public static final int DD_FILES_TYPED = 10;
  public static final int DD_FIELDS_TYPED = 60;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("800000", buildSchema_800000());
    map.put("800000.1", buildSchema_800000_1());
    map.put("800000.11", buildSchema_800000_11());
    map.put("800000.2", buildSchema_800000_2());
    map.put("800000.21", buildSchema_800000_21());
    map.put("800000.22", buildSchema_800000_22());
    map.put("800001", buildSchema_800001());
    map.put("800001.2", buildSchema_800001_2());
    map.put("800001.5", buildSchema_800001_5());
    map.put("800003", buildSchema_800003());
    return Map.copyOf(map);
  }

  private static void addFields_800000_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVER", "server", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LASTUPDATE", "lastupdate", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OPERATION DATA", "operationData", "SET_OF_CODES", "0", "3", "", List.of("0:UNSUBCRIBED", "1:SUBSCRIBED", "2:INITIALIZED"), false));
    list.add(new FileManDD.FieldSpec(".04", "REPEAT POLLS", "repeatPolls", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISK USAGE STATUS", "diskUsageStatus", "SET_OF_CODES", "0", "5", "", List.of("0:WITHIN LIMIT", "1:EXCEEDED LIMIT"), false));
    list.add(new FileManDD.FieldSpec(".06", "DISK USAGE STATUS TIME", "diskUsageStatusTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEFAULT?", "defaultVal", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "URL", "url", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROSTER", "roster", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "CONCURRENT UPDATE CALLS", "concurrentUpdateCalls", "NUMBER", "91", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_800000_0(list);
    return new FileManDD.FileSchema("800000", "HMP SUBSCRIPTION", "^HMP(800000,", List.copyOf(list));
  }

  private static void addFields_800000_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UID", "uid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "COLLECTION", "collection", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATA", "data", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_800000_1_0(list);
    return new FileManDD.FileSchema("800000.1", "HMP PATIENT OBJECT", "^HMP(800000.1,", List.copyOf(list));
  }

  private static void addFields_800000_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UID", "uid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "COLLECTION", "collection", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATA", "data", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_800000_11_0(list);
    return new FileManDD.FileSchema("800000.11", "HMP OBJECT", "^HMP(800000.11,", List.copyOf(list));
  }

  private static void addFields_800000_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("0:STATIC", "1:DYNAMIC"), false));
    list.add(new FileManDD.FieldSpec(".03", "DD NUMBER", "ddNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DOMAIN", "domain", "POINTER", "0", "4", "800000.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ATTRIBUTE", "attribute", "POINTER", "0", "5", "800000.22", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "REFRESH THRESHOLD", "refreshThreshold", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NEXT REFRESH DATE", "nextRefreshDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "GENERATION CODE", "generationCode", "STRING", ".11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "COLUMNS", "columns", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "DATA", "data", "WORD_PROCESSING", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_800000_2_0(list);
    return new FileManDD.FileSchema("800000.2", "HMP LIST", "^HMPD(800000.2,", List.copyOf(list));
  }

  private static void addFields_800000_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DISPLAY NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_800000_21_0(list);
    return new FileManDD.FileSchema("800000.21", "HMP LIST DOMAIN", "^HMPD(800000.21,", List.copyOf(list));
  }

  private static void addFields_800000_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DISPLAY NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800000_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_800000_22_0(list);
    return new FileManDD.FileSchema("800000.22", "HMP LIST ATTRIBUTE", "^HMPD(800000.22,", List.copyOf(list));
  }

  private static void addFields_800001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "810.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT LIST NAME", "patientListName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER DIALOGS", "orderDialogs", "MULTIPLE", "ORDER DIALOGS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_800001_0(list);
    return new FileManDD.FileSchema("800001", "HMP PANEL", "^HMPPANEL(", List.copyOf(list));
  }

  private static void addFields_800001_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DISABLE", "disable", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "OWNER", "owner", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("PU:PUBLIC", "PR:PRIVATE"), true));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT LIST NAME", "patientListName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SOURCES", "sources", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIAL HANDLING", "specialHandling", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT", "patient", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "DATE_FM", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800001_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_800001_2_0(list);
    return new FileManDD.FileSchema("800001.2", "HMP ROSTER", "^HMPROSTR(800001.2,", List.copyOf(list));
  }

  private static void addFields_800001_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "APPOINTMENT DATE", "appointmentDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPOINTMENT STATUS", "appointmentStatus", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE RECORD CREATED", "dateRecordCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE RECORD RETREIVED", "dateRecordRetreived", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HMP PROCESS FLAG", "hmpProcessFlag", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "JSON MESSAGE", "jsonMessage", "STRING", "JSON", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800001_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_800001_5_0(list);
    return new FileManDD.FileSchema("800001.5", "HMP ACTIVITY", "^HMP(800001.5,\"PTAPPT\",", List.copyOf(list));
  }

  private static void addFields_800003_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOG NUMBER", "logNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF EVENT", "typeOfEvent", "SET_OF_CODES", "0", "3", "", List.of("C:corruption", "I:informational", "M:missing entry", "O:other"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTIVE TEXT", "descriptiveText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800003() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_800003_0(list);
    return new FileManDD.FileSchema("800003", "HMP EVENT", "^HMPLOG(800003,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(800000.21) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbreviation,
      String displayName,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "800000.21",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (displayName != null && !displayName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, displayName);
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
      return new State(id, "HMP", 578, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("hmp-578-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("hmp-578-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("hmp-578-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public HMP578Entity(EventSourcedEntityContext context) {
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

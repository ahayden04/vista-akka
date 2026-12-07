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
 *   Prefix: MMRS | Name: MDRO INITIATIVE REPORTS | ^DIC(9.4) IEN: 569 | Wave: 3
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 24 total ^DD fields) | Primary File: #104 (^MMRS(104,)
 *   Mapped RPCs: 0 | MUMPS Routines: 16
 */
@Component(id = "vista-mmrs-569")
public class MMRS569Entity extends EventSourcedEntity<MMRS569Entity.State, MMRS569Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("104:^MMRS(104,", "104.1:^MMRS(104.1,", "104.2:^MMRS(104.2,", "104.3:^MMRS(104.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "104";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 24;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("104", buildSchema_104());
    map.put("104.1", buildSchema_104_1());
    map.put("104.2", buildSchema_104_2());
    map.put("104.3", buildSchema_104_3());
    return Map.copyOf(map);
  }

  private static void addFields_104_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECEIVING UNIT SCREEN", "receivingUnitScreen", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "DISCHARGING UNIT SCREEN", "dischargingUnitScreen", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SCREEN POS ON TRANSFER IN", "screenPosOnTransferIn", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "SCREEN POS ON DISCHARGE", "screenPosOnDischarge", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "ISOLATION ORDERS", "isolationOrders", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216061", "SPECIMEN", "specimen", "MULTIPLE", "61", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_104() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_104_0(list);
    return new FileManDD.FileSchema("104", "MDRO SITE PARAMETERS", "^MMRS(104,", List.copyOf(list));
  }

  private static void addFields_104_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MDRO", "mdro", "POINTER", "0", "1", "104.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "POINTER", "0", "2", "104", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INCLUDED SITES", "includedSites", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXCLUDED SITES", "excludedSites", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAB TEST", "labTest", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INCLUDED BACT RPT REMARKS", "includedBactRptRemarks", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EXCLUDED BACT RPT REMARKS", "excludedBactRptRemarks", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ETIOLOGY", "etiology", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_104_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_104_1_0(list);
    return new FileManDD.FileSchema("104.1", "MDRO TOOLS LAB SEARCH/EXTRACT", "^MMRS(104.1,", List.copyOf(list));
  }

  private static void addFields_104_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_104_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_104_2_0(list);
    return new FileManDD.FileSchema("104.2", "MDRO TYPES", "^MMRS(104.2,", List.copyOf(list));
  }

  private static void addFields_104_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "POINTER", "0", "2", "104", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WARD LOCATIONS", "wardLocations", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("AC:ACUTE CARE", "CLC:CLC", "OBS:OBS", "OT:OTHER"), true));
    list.add(new FileManDD.FieldSpec("4", "IPEC UNIT ID", "ipecUnitId", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_104_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_104_3_0(list);
    return new FileManDD.FileSchema("104.3", "MDRO WARD MAPPINGS", "^MMRS(104.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(104) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String division,
      String receivingUnitScreen,
      String dischargingUnitScreen,
      String screenPosOnTransferIn,
      String screenPosOnDischarge,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "104",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (division != null && !division.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, division);
      if (receivingUnitScreen != null && !receivingUnitScreen.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, receivingUnitScreen);
      if (dischargingUnitScreen != null && !dischargingUnitScreen.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, dischargingUnitScreen);
      if (screenPosOnTransferIn != null && !screenPosOnTransferIn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, screenPosOnTransferIn);
      if (screenPosOnDischarge != null && !screenPosOnDischarge.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, screenPosOnDischarge);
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
      return new State(id, "MMRS", 569, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mmrs-569-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mmrs-569-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mmrs-569-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MMRS569Entity(EventSourcedEntityContext context) {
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

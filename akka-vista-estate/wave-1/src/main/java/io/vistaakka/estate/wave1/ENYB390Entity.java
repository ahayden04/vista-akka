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
 *   Prefix: ENYB | Name: ENYB | ^DIC(9.4) IEN: 390 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 23 total ^DD fields) | Primary File: #6916 (^ENGS(6916,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-enyb-390")
public class ENYB390Entity extends EventSourcedEntity<ENYB390Entity.State, ENYB390Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6916:^ENGS(6916,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6916";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 23;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6916", buildSchema_6916());
    return Map.copyOf(map);
  }

  private static void addFields_6916_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VAMC", "vamc", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HOSPCODE", "hospcode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "PCYCLE", "pcycle", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "CCYCLE", "ccycle", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "GCYCLE", "gcycle", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VAMC ADDRESS", "vamcAddress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FYEARRPT", "fyearrpt", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "I.A.1. NAME", "iA1Name", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "II.A. WORK AREA (SQFT)", "iiAWorkAreaSqft", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "II.B. STORAGE AREA (SQFT)", "iiBStorageAreaSqft", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "II.C. BME OFFICE (SQFT)", "iiCBmeOfficeSqft", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "III.A. TOTAL ACQUISITION COST", "iiiATotalAcquisitionCost", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "IV.A. COST OF PARTS", "ivACostOfParts", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*IV.B. COST OF X-RAY PART N/T", "ivBCostOfXRayPartNT", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "IV.B. COST OF X-RAY (TUBES)", "ivBCostOfXRayTubes", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "V.A. COST OF REPAIRS (NON)", "vACostOfRepairsNon", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "*V.B. COST OF X-RAY CALLS", "vBCostOfXRayCalls", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "VI.A. CONTRACT SERVICE", "viAContractService", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "VII. ADDITIONAL SUPPORT AREAS", "viiAdditionalSupportAreas", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VIII.A.TOTAL PERSONAL PROPERTY", "viiiATotalPersonalProperty", "NUMBER", "6", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "VIII.B. LAB TOTAL EQUIP. COST", "viiiBLabTotalEquipCost", "NUMBER", "6", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "VIII.C. RAD TOTAL EQUIP. COST", "viiiCRadTotalEquipCost", "NUMBER", "6", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "VIII.D. OTHER TOTAL EQUIP. CST", "viiiDOtherTotalEquipCst", "NUMBER", "6", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_6916() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_6916_0(list);
    return new FileManDD.FileSchema("6916", "BERS SURVEY", "^ENGS(6916,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6916) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String vamc,
      Double hospcode,
      String vamcAddress,
      Double fyearrpt,
      String pcycle,
      String ccycle,
      String gcycle,
      Double iiAWorkAreaSqft,
      Double iiBStorageAreaSqft,
      Double iiCBmeOfficeSqft,
      Double iiiATotalAcquisitionCost,
      Double ivACostOfParts,
      Double ivBCostOfXRayPartNT,
      Double ivBCostOfXRayTubes,
      Double vACostOfRepairsNon,
      Double vBCostOfXRayCalls,
      Double viiiATotalPersonalProperty,
      Double viiiBLabTotalEquipCost,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6916",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "2")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (vamc != null && !vamc.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, vamc);
      if (hospcode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(hospcode));
      if (vamcAddress != null && !vamcAddress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, vamcAddress);
      if (fyearrpt != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(fyearrpt));
      if (pcycle != null && !pcycle.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, pcycle);
      if (ccycle != null && !ccycle.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(2, ccycle);
      if (gcycle != null && !gcycle.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(3, gcycle);
      if (iiAWorkAreaSqft != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, String.valueOf(iiAWorkAreaSqft));
      if (iiBStorageAreaSqft != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, String.valueOf(iiBStorageAreaSqft));
      if (iiCBmeOfficeSqft != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, String.valueOf(iiCBmeOfficeSqft));
      if (iiiATotalAcquisitionCost != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, String.valueOf(iiiATotalAcquisitionCost));
      if (ivACostOfParts != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(5, String.valueOf(ivACostOfParts));
      if (ivBCostOfXRayPartNT != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(6, String.valueOf(ivBCostOfXRayPartNT));
      if (ivBCostOfXRayTubes != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(7, String.valueOf(ivBCostOfXRayTubes));
      if (vACostOfRepairsNon != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(8, String.valueOf(vACostOfRepairsNon));
      if (vBCostOfXRayCalls != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(9, String.valueOf(vBCostOfXRayCalls));
      if (viiiATotalPersonalProperty != null) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(1, String.valueOf(viiiATotalPersonalProperty));
      if (viiiBLabTotalEquipCost != null) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(2, String.valueOf(viiiBLabTotalEquipCost));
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
      return new State(id, "ENYB", 390, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enyb-390-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enyb-390-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enyb-390-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENYB390Entity(EventSourcedEntityContext context) {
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

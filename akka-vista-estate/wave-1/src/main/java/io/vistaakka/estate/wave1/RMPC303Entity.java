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
 *   Prefix: RMPC | Name: ROES PATCH RMPF*1.1*6 | ^DIC(9.4) IEN: 303 | Wave: 1
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 18 total ^DD fields) | Primary File: #791811 (^RMPF(791811,)
 *   Mapped RPCs: 0 | MUMPS Routines: 24
 */
@Component(id = "vista-rmpc-303")
public class RMPC303Entity extends EventSourcedEntity<RMPC303Entity.State, RMPC303Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("791811:^RMPF(791811,", "791811.2:^RMPF(791811.2,", "791811.3:^RMPF(791811.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "791811";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 18;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("791811", buildSchema_791811());
    map.put("791811.2", buildSchema_791811_2());
    map.put("791811.3", buildSchema_791811_3());
    return Map.copyOf(map);
  }

  private static void addFields_791811_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM NAME", "itemName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAKE", "make", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRODUCT GROUP", "productGroup", "POINTER", "0", "3", "791811.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COST", "cost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NSN", "nsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CURRENT MARKUP", "currentMarkup", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REQUIRES SECOND BATTERY TYPE", "requiresSecondBatteryType", "SET_OF_CODES", "0", "7", "", List.of("0:TWO BATTERY TYPES NOT ALLOWED", "1:TWO BATTERY TYPES ALLOWED"), false));
    list.add(new FileManDD.FieldSpec(".08", "UNIT OF ISSUE", "unitOfIssue", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "AMIS CODE FOR PROSTHETICS", "amisCodeForProsthetics", "SET_OF_CODES", "0", "9", "", List.of("01 A:AIDS FOR THE BLIND UNDER $5000", "01 B:AIDS FOR THE BLIND OVER $5000", "08:FLEX-ORTHO", "20:PROSTHETIC SOCKS & HOSE", "14 C:SCROTAL SUPPORT", "13 K:EQUIPMENT, ALL OTHER"), false));
    list.add(new FileManDD.FieldSpec("101", "COMPONENT", "component", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "BATTERY TYPE", "batteryType", "MULTIPLE", "102", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "INACTIVE", "inactive", "SET_OF_CODES", "I", "1", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_791811_0(list);
    return new FileManDD.FileSchema("791811", "REMOTE INVENTORY PRODUCT", "^RMPF(791811,", List.copyOf(list));
  }

  private static void addFields_791811_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPONENT NAME", "componentName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ORDER CODE", "orderCode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AVAILABLE W/BUNDLED PRICING", "availableWBundledPricing", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "AVAIL WITH EXTRA COMP ORDER", "availWithExtraCompOrder", "SET_OF_CODES", "0", "5", "", List.of("1:NO", "0:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_791811_2_0(list);
    return new FileManDD.FileSchema("791811.2", "HEARING AID COMPONENTS", "^RMPF(791811.2,", List.copyOf(list));
  }

  private static void addFields_791811_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATTERY NAME", "batteryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_791811_3_0(list);
    return new FileManDD.FileSchema("791811.3", "BATTERY", "^RMPF(791811.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(791811) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String itemName,
      String make,
      String productGroup,
      Double cost,
      String nsn,
      Double currentMarkup,
      String requiresSecondBatteryType,
      Double unitOfIssue,
      String amisCodeForProsthetics,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "791811",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (itemName != null && !itemName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, itemName);
      if (make != null && !make.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, make);
      if (productGroup != null && !productGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, productGroup);
      if (cost != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(cost));
      if (nsn != null && !nsn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, nsn);
      if (currentMarkup != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(currentMarkup));
      if (requiresSecondBatteryType != null && !requiresSecondBatteryType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, requiresSecondBatteryType);
      if (unitOfIssue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(unitOfIssue));
      if (amisCodeForProsthetics != null && !amisCodeForProsthetics.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, amisCodeForProsthetics);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("I", k -> new LinkedHashMap<>()).put(1, inactive);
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
      return new State(id, "RMPC", 303, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rmpc-303-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rmpc-303-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rmpc-303-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RMPC303Entity(EventSourcedEntityContext context) {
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

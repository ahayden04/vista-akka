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
 *   Prefix: DGYP | Name: MAS V5.0 PRE-PACKET | ^DIC(9.4) IEN: 195 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 13 total ^DD fields) | Primary File: #405.2 (^DG(405.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 34
 */
@Component(id = "vista-dgyp-195")
public class DGYP195Entity extends EventSourcedEntity<DGYP195Entity.State, DGYP195Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("405.2:^DG(405.2,", "405.3:^DG(405.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "405.2";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 13;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("405.2", buildSchema_405_2());
    map.put("405.3", buildSchema_405_3());
    return Map.copyOf(map);
  }

  private static void addFields_405_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION TYPE", "transactionType", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ASK SPECIALTY AT MOVEMENT?", "askSpecialtyAtMovement", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "ASK FACILITY ON MOVEMENT?", "askFacilityOnMovement", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".07", "MODULE GENERATED/SELECTABLE?", "moduleGeneratedSelectable", "SET_OF_CODES", "0", "7", "", List.of("0:MODULE GENERATED", "1:SELECTABLE"), true));
    list.add(new FileManDD.FieldSpec(".08", "PTF DISCHARGE CODE", "ptfDischargeCode", "SET_OF_CODES", "0", "8", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), true));
    list.add(new FileManDD.FieldSpec("10", "CAN ONLY FOLLOW MOVEMENT(S)", "canOnlyFollowMovementS", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESCRIPTION", "description", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50.01", "ABSENCE MOVEMENT?", "absenceMovement", "SET_OF_CODES", "E", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.02", "CAN MOVEMENT FOLLOW ADMISSION?", "canMovementFollowAdmission", "SET_OF_CODES", "E", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.03", "ASIH MOVEMENT?", "asihMovement", "SET_OF_CODES", "E", "3", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_405_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_405_2_0(list);
    return new FileManDD.FileSchema("405.2", "MAS MOVEMENT TYPE", "^DG(405.2,", List.copyOf(list));
  }

  private static void addFields_405_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_405_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_405_3_0(list);
    return new FileManDD.FileSchema("405.3", "MAS MOVEMENT TRANSACTION TYPE", "^DG(405.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(405.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String transactionType,
      String askSpecialtyAtMovement,
      String askFacilityOnMovement,
      String moduleGeneratedSelectable,
      String ptfDischargeCode,
      Double entryNumber,
      String description,
      String absenceMovement,
      String canMovementFollowAdmission,
      String asihMovement,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "405.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("E", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (transactionType != null && !transactionType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, transactionType);
      if (askSpecialtyAtMovement != null && !askSpecialtyAtMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, askSpecialtyAtMovement);
      if (askFacilityOnMovement != null && !askFacilityOnMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, askFacilityOnMovement);
      if (moduleGeneratedSelectable != null && !moduleGeneratedSelectable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, moduleGeneratedSelectable);
      if (ptfDischargeCode != null && !ptfDischargeCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, ptfDischargeCode);
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("D", k -> new LinkedHashMap<>()).put(1, description);
      if (absenceMovement != null && !absenceMovement.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(1, absenceMovement);
      if (canMovementFollowAdmission != null && !canMovementFollowAdmission.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(2, canMovementFollowAdmission);
      if (asihMovement != null && !asihMovement.isEmpty()) byNode.computeIfAbsent("E", k -> new LinkedHashMap<>()).put(3, asihMovement);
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
      return new State(id, "DGYP", 195, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyp-195-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyp-195-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyp-195-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYP195Entity(EventSourcedEntityContext context) {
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

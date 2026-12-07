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
 *   Prefix: ENXJ | Name: ENXJ | ^DIC(9.4) IEN: 479 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 17 total ^DD fields) | Primary File: #6917 (^ENCSN(6917,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-enxj-479")
public class ENXJ479Entity extends EventSourcedEntity<ENXJ479Entity.State, ENXJ479Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6917:^ENCSN(6917,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6917";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 17;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6917", buildSchema_6917());
    return Map.copyOf(map);
  }

  private static void addFields_6917_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LIFE EXPECTANCY", "lifeExpectancy", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPECIAL HANDLING CODE", "specialHandlingCode", "SET_OF_CODES", "0", "4", "", List.of("0:Auto Data Process Equip", "1:Closed Circuit TV (CCTV)", "2:Audio Visual Equip", "3:Print & Repro Equip"), false));
    list.add(new FileManDD.FieldSpec("4", "NOMENCLATURE", "nomenclature", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SKU", "sku", "POINTER", "0", "5", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FSC CODE", "fscCode", "POINTER", "0", "6", "441.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ACCOUNT", "account", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUBACCOUNT", "subaccount", "POINTER", "0", "8", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ITEM NAME CODE", "itemNameCode", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE ACTIVATED", "dateActivated", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ACTIVATED BY", "activatedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE DEACTIVATED", "dateDeactivated", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DEACTIVATED BY", "deactivatedBy", "POINTER", "2", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "EDITED BY", "editedBy", "POINTER", "2", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "VENDOR", "vendor", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6917() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_6917_0(list);
    return new FileManDD.FileSchema("6917", "CATEGORY STOCK NUMBER", "^ENCSN(6917,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6917) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double lifeExpectancy,
      String briefDescription,
      String specialHandlingCode,
      String sku,
      String fscCode,
      String account,
      String subaccount,
      String itemNameCode,
      String dateActivated,
      String activatedBy,
      String dateDeactivated,
      String deactivatedBy,
      String dateLastEdited,
      String editedBy,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6917",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "6"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (lifeExpectancy != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(lifeExpectancy));
      if (briefDescription != null && !briefDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, briefDescription);
      if (specialHandlingCode != null && !specialHandlingCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, specialHandlingCode);
      if (sku != null && !sku.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, sku);
      if (fscCode != null && !fscCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, fscCode);
      if (account != null && !account.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, account);
      if (subaccount != null && !subaccount.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, subaccount);
      if (itemNameCode != null && !itemNameCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, itemNameCode);
      if (dateActivated != null && !dateActivated.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, dateActivated);
      if (activatedBy != null && !activatedBy.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, activatedBy);
      if (dateDeactivated != null && !dateDeactivated.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, dateDeactivated);
      if (deactivatedBy != null && !deactivatedBy.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, deactivatedBy);
      if (dateLastEdited != null && !dateLastEdited.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(5, dateLastEdited);
      if (editedBy != null && !editedBy.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(6, editedBy);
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
      return new State(id, "ENXJ", 479, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enxj-479-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enxj-479-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enxj-479-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENXJ479Entity(EventSourcedEntityContext context) {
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

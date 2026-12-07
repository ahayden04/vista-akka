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
 *   Prefix: CRHD | Name: SHIFT CHANGE HANDOFF TOOL | ^DIC(9.4) IEN: 562 | Wave: 3
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 11 total ^DD fields) | Primary File: #183.3 (^CRHD(183.3,)
 *   Mapped RPCs: 58 | MUMPS Routines: 19
 */
@Component(id = "vista-crhd-562")
public class CRHD562Entity extends EventSourcedEntity<CRHD562Entity.State, CRHD562Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("183:^CRHD(183,", "183.2:^CRHD(183.2,", "183.3:^CRHD(183.3,", "183.4:^CRHD(183.4,");
  public static final List<String> MAPPED_RPCS = List.of("CRHD SAVE TEMP FLD", "CRHD PAT DEMO", "CRHD PAT ALLERGIES", "CRHD PAT ACTMEDS", "CRHD PAT CODESTS", "CRHD GET TEMP FLD", "CRHD GET PAT LIST", "CRHD ALL USER PARAMETERS", "CRHD GET ONE PARAMETER", "CRHD GET CONSULT", "CRHD GET IMAGING", "CRHD GET LABS", "CRHD SAVE PARAMETERS", "CRHD LIST SERVICES", "CRHD LIST DIVISIONS", "CRHD SAVE DNR TITLES");
  public static final String PRIMARY_FILE_NUM = "183.3";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 11;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("183", buildSchema_183());
    map.put("183.2", buildSchema_183_2());
    map.put("183.3", buildSchema_183_3());
    map.put("183.4", buildSchema_183_4());
    return Map.copyOf(map);
  }

  private static void addFields_183_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ENTITY", "entity", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_183() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_183_0(list);
    return new FileManDD.FileSchema("183", "CRHD HANDOFF PARAMETERS", "^CRHD(183,", List.copyOf(list));
  }

  private static void addFields_183_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIELD NAME", "fieldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_183_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_183_2_0(list);
    return new FileManDD.FileSchema("183.2", "CRHD TEMPORARY DATA", "^CRHD(183.2,", List.copyOf(list));
  }

  private static void addFields_183_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM", "team", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENTS", "patients", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROVIDERS", "providers", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_183_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_183_3_0(list);
    return new FileManDD.FileSchema("183.3", "CRHD HOT TEAM PATIENT LIST", "^CRHD(183.3,", List.copyOf(list));
  }

  private static void addFields_183_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM", "team", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROVIDERS", "providers", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FILENAME", "filename", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_183_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_183_4_0(list);
    return new FileManDD.FileSchema("183.4", "CRHD TEAM CONTACT LIST", "^CRHD(183.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(183.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String team,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "183.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (team != null && !team.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, team);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, inactive);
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
      return new State(id, "CRHD", 562, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("crhd-562-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("crhd-562-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("crhd-562-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public CRHD562Entity(EventSourcedEntityContext context) {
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

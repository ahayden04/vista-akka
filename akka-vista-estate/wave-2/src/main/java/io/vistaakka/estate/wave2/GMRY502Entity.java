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
 *   Prefix: GMRY | Name: GEN. MED. REC. - I/O | ^DIC(9.4) IEN: 502 | Wave: 2
 *   Owned FileMan Files: 11 (11 with live ^DD schemas, 28 total ^DD fields) | Primary File: #126 (^GMR(126,)
 *   Mapped RPCs: 0 | MUMPS Routines: 49
 */
@Component(id = "vista-gmry-502")
public class GMRY502Entity extends EventSourcedEntity<GMRY502Entity.State, GMRY502Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("126:^GMR(126,", "126.56:^GMRD(126.56,", "126.58:^GMRD(126.58,", "126.6:^GMRD(126.6,", "126.7:^GMRD(126.7,", "126.72:^GMRD(126.72,", "126.74:^GMRD(126.74,", "126.76:^GMRD(126.76,", "126.8:^GMRD(126.8,", "126.9:^GMRD(126.9,", "126.95:^GMRD(126.95,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "126";
  public static final int DD_FILES_TYPED = 11;
  public static final int DD_FIELDS_TYPED = 28;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("126", buildSchema_126());
    map.put("126.56", buildSchema_126_56());
    map.put("126.58", buildSchema_126_58());
    map.put("126.6", buildSchema_126_6());
    map.put("126.7", buildSchema_126_7());
    map.put("126.72", buildSchema_126_72());
    map.put("126.74", buildSchema_126_74());
    map.put("126.76", buildSchema_126_76());
    map.put("126.8", buildSchema_126_8());
    map.put("126.9", buildSchema_126_9());
    map.put("126.95", buildSchema_126_95());
    return Map.copyOf(map);
  }

  private static void addFields_126_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INTAKE", "intake", "MULTIPLE", "IN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OUTPUT", "output", "MULTIPLE", "OUT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IV", "iv", "MULTIPLE", "IV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IV MAINTENANCE", "ivMaintenance", "MULTIPLE", "IVM", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_126() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_126_0(list);
    return new FileManDD.FileSchema("126", "GMRY PATIENT I/O FILE", "^GMR(126,", List.copyOf(list));
  }

  private static void addFields_126_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORDER", "order", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_126_56_0(list);
    return new FileManDD.FileSchema("126.56", "GMRY INPUT TYPE", "^GMRD(126.56,", List.copyOf(list));
  }

  private static void addFields_126_58_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OUTPUT TYPE", "outputType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORDER", "order", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_58() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_126_58_0(list);
    return new FileManDD.FileSchema("126.58", "GMRY OUTPUT TYPE", "^GMRD(126.58,", List.copyOf(list));
  }

  private static void addFields_126_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OUTPUT SUBTYPE", "outputSubtype", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OUTPUT TYPE", "outputType", "POINTER", "0", "2", "126.58", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_126_6_0(list);
    return new FileManDD.FileSchema("126.6", "GMRY OUTPUT SUBTYPE", "^GMRD(126.6,", List.copyOf(list));
  }

  private static void addFields_126_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IV SITE", "ivSite", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_126_7_0(list);
    return new FileManDD.FileSchema("126.7", "GMRY IV SITE", "^GMRD(126.7,", List.copyOf(list));
  }

  private static void addFields_126_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_126_72_0(list);
    return new FileManDD.FileSchema("126.72", "GMRY IV SITE DESCRIPTION", "^GMRD(126.72,", List.copyOf(list));
  }

  private static void addFields_126_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IV CATHETER TYPE/SIZE", "ivCatheterTypeSize", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PORT", "port", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_126_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_126_74_0(list);
    return new FileManDD.FileSchema("126.74", "GMRY IV CATHETER", "^GMRD(126.74,", List.copyOf(list));
  }

  private static void addFields_126_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_126_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_126_76_0(list);
    return new FileManDD.FileSchema("126.76", "GMRY IV DC'ED REASON", "^GMRD(126.76,", List.copyOf(list));
  }

  private static void addFields_126_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VOLUME", "volume", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INPUT TYPE", "inputType", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_126_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_126_8_0(list);
    return new FileManDD.FileSchema("126.8", "GMRY INTAKE ITEMS", "^GMRD(126.8,", List.copyOf(list));
  }

  private static void addFields_126_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE ", "type", "SET_OF_CODES", "0", "2", "", List.of("H:HYPERAL", "P:PIGGYBACK", "A:ADMIXTURE", "B:BLOOD/BLOOD PRODUCTS", "I:INTRALIPIDS"), true));
    list.add(new FileManDD.FieldSpec("2", "VOLUME", "volume", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_126_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_126_9_0(list);
    return new FileManDD.FileSchema("126.9", "GMRY NUR IV SOLUTION", "^GMRD(126.9,", List.copyOf(list));
  }

  private static void addFields_126_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NIGHT", "night", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DAY", "day", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EVENING", "evening", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ML'S OF FLUSH", "mlSOfFlush", "NUMBER", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "GMRY ON/OFF LINE", "gmryOnOffLine", "SET_OF_CODES", "OFF", "1", "", List.of("1:OFF-LINE", "0:ON-LINE"), false));
  }

  private static FileManDD.FileSchema buildSchema_126_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_126_95_0(list);
    return new FileManDD.FileSchema("126.95", "GMRY NUR SHIFT/OTHER", "^GMRD(126.95,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(126) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "126",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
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
      return new State(id, "GMRY", 502, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmry-502-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmry-502-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmry-502-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMRY502Entity(EventSourcedEntityContext context) {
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

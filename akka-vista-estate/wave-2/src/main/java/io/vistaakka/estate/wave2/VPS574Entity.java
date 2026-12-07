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
 *   Prefix: VPS | Name: VPS KIOSK | ^DIC(9.4) IEN: 574 | Wave: 2
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 29 total ^DD fields) | Primary File: #853.3 (^VPS(853.3,)
 *   Mapped RPCs: 29 | MUMPS Routines: 48
 */
@Component(id = "vista-vps-574")
public class VPS574Entity extends EventSourcedEntity<VPS574Entity.State, VPS574Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("853:^VPS(853,", "853.1:^VPS(853.1,", "853.3:^VPS(853.3,", "853.5:^VPS(853.5,", "853.7:^VPS(853.7,", "853.8:^VPS(853.8,", "853.85:^VPS(853.85,", "853.875:^VPS(853.875,", "853.9:^VPS(853.9,");
  public static final List<String> MAPPED_RPCS = List.of("VPS GET CLINIC", "VPS GET PATIENT DEMOGRAPHIC", "VPS PATIENT CHECK-IN", "VPS PATIENT PRE-REGISTRATION", "VPS EDIT PATIENT DEMOGRAPHIC", "VPS GET SITES", "VPS GET DFN", "VPS FULLSSN", "VPS LAST5", "VPS LIST ALL", "VPS GET2 PATIENT DEMOGRAPHIC", "VPS GET CLINICAL REMINDERS", "VPS PATIENT WRISTBAND PRINT", "VPS PRINT PATIENT LABEL", "VPS ENHANCED GET PATIENT DEMO", "VPS GET PRINTERS");
  public static final String PRIMARY_FILE_NUM = "853.3";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 29;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("853", buildSchema_853());
    map.put("853.1", buildSchema_853_1());
    map.put("853.3", buildSchema_853_3());
    map.put("853.5", buildSchema_853_5());
    map.put("853.7", buildSchema_853_7());
    map.put("853.8", buildSchema_853_8());
    map.put("853.85", buildSchema_853_85());
    map.put("853.875", buildSchema_853_875());
    map.put("853.9", buildSchema_853_9());
    return Map.copyOf(map);
  }

  private static void addFields_853_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PARAMETER TYPE", "parameterType", "SET_OF_CODES", "0", "1", "", List.of("K:KIOSK GROUP", "C:CLINIC"), true));
    list.add(new FileManDD.FieldSpec(".02", "CLINIC", "clinic", "POINTER", "0", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "KIOSK GROUP", "kioskGroup", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PARAM INSTANCE", "paramInstance", "MULTIPLE", "PARAM", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_0(list);
    return new FileManDD.FileSchema("853", "VPS CONFIG HISTORY", "^VPS(853,", List.copyOf(list));
  }

  private static void addFields_853_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("2", "LAST TRANSMIT ERROR DT/TM", "lastTransmitErrorDtTm", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST TRANSMISSION ERROR TEXT", "lastTransmissionErrorText", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_1_0(list);
    return new FileManDD.FileSchema("853.1", "VPS HL7 SITE PARAMETERS", "^VPS(853.1,", List.copyOf(list));
  }

  private static void addFields_853_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".01", "INDICATOR NAME", "indicatorName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "1", "1", "", List.of("C:CONFIRMED", "X:CHANGED", "D:DISCREPANCY"), false));
  }

  private static FileManDD.FileSchema buildSchema_853_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_3_0(list);
    return new FileManDD.FileSchema("853.3", "VPS ALLERGY DISCREPANCY INDICATORS", "^VPS(853.3,", List.copyOf(list));
  }

  private static void addFields_853_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "MRAR INSTANCE", "mrarInstance", "MULTIPLE", "MRAR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_853_5_0(list);
    return new FileManDD.FileSchema("853.5", "VPS MRAR PDO", "^VPS(853.5,", List.copyOf(list));
  }

  private static void addFields_853_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "INDICATOR NAME", "indicatorName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "1", "1", "", List.of("C:CONFIRMED", "D:DISCREPANCY", "X:CHANGED"), false));
  }

  private static FileManDD.FileSchema buildSchema_853_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_7_0(list);
    return new FileManDD.FileSchema("853.7", "VPS MED DISCREPANCY INDICATORS", "^VPS(853.7,", List.copyOf(list));
  }

  private static void addFields_853_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTIONNAIRE IDENTIFIER", "questionnaireIdentifier", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_853_8_0(list);
    return new FileManDD.FileSchema("853.8", "VPS CLINICAL SURVEY", "^VPS(853.8,", List.copyOf(list));
  }

  private static void addFields_853_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEMPLATE ID", "templateId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SURVEY NAME", "surveyName", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VERSION", "version", "NUMBER", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "QUESTIONNAIRE INTERNAL NAME", "questionnaireInternalName", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_85_0(list);
    return new FileManDD.FileSchema("853.85", "VPS QUESTIONNAIRE IDENTIFIERS", "^VPS(853.85,", List.copyOf(list));
  }

  private static void addFields_853_875_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_853_875() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_853_875_0(list);
    return new FileManDD.FileSchema("853.875", "VPS QUESTIONNAIRE NAME", "^VPS(853.875,", List.copyOf(list));
  }

  private static void addFields_853_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUE ID", "queueId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPOINTMENT FROM DATE", "appointmentFromDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "APPOINTMENT THROUGH DATE", "appointmentThroughDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "APPOINTMENTS", "appointments", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_853_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_853_9_0(list);
    return new FileManDD.FileSchema("853.9", "VPS APPOINTMENTS QUEUE", "^VPS(853.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(853.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String indicatorName,
      String description,
      Double number,
      String type,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "853.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (indicatorName != null && !indicatorName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, indicatorName);
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, description);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, type);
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
      return new State(id, "VPS", 574, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("vps-574-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("vps-574-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("vps-574-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VPS574Entity(EventSourcedEntityContext context) {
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

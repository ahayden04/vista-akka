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
 *   Prefix: NURX | Name: NURSING FIXES | ^DIC(9.4) IEN: 146 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 12 total ^DD fields) | Primary File: #120.5 (^GMR(120.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 7
 */
@Component(id = "vista-nurx-146")
public class NURX146Entity extends EventSourcedEntity<NURX146Entity.State, NURX146Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("120.5:^GMR(120.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "120.5";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 12;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("120.5", buildSchema_120_5());
    return Map.copyOf(map);
  }

  private static void addFields_120_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME VITALS TAKEN", "dateTimeVitalsTaken", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VITAL TYPE", "vitalType", "POINTER", "0", "3", "120.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME VITALS ENTERED", "dateTimeVitalsEntered", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "5", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ENTERED BY", "enteredBy", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "RATE", "rate", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SUPPLEMENTAL O2", "supplementalO2", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ENTERED IN ERROR", "enteredInError", "SET_OF_CODES", "2", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR ENTERED BY", "errorEnteredBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REASON ENTERED IN ERROR", "reasonEnteredInError", "MULTIPLE", "2.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUALIFIER", "qualifier", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_120_5_0(list);
    return new FileManDD.FileSchema("120.5", "GMRV VITAL MEASUREMENT", "^GMR(120.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(120.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTimeVitalsTaken,
      String patient,
      String vitalType,
      String dateTimeVitalsEntered,
      String hospitalLocation,
      String enteredBy,
      String rate,
      String supplementalO2,
      String enteredInError,
      String errorEnteredBy,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "120.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateTimeVitalsTaken != null && !dateTimeVitalsTaken.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTimeVitalsTaken);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (vitalType != null && !vitalType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, vitalType);
      if (dateTimeVitalsEntered != null && !dateTimeVitalsEntered.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dateTimeVitalsEntered);
      if (hospitalLocation != null && !hospitalLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, hospitalLocation);
      if (enteredBy != null && !enteredBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, enteredBy);
      if (rate != null && !rate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, rate);
      if (supplementalO2 != null && !supplementalO2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, supplementalO2);
      if (enteredInError != null && !enteredInError.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, enteredInError);
      if (errorEnteredBy != null && !errorEnteredBy.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, errorEnteredBy);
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
      return new State(id, "NURX", 146, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nurx-146-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nurx-146-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nurx-146-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NURX146Entity(EventSourcedEntityContext context) {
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

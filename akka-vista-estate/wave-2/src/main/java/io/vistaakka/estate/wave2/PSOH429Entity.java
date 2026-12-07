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
 *   Prefix: PSOH | Name: PSOH | ^DIC(9.4) IEN: 429 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 30 total ^DD fields) | Primary File: #52.11 (^PS(52.11,)
 *   Mapped RPCs: 0 | MUMPS Routines: 46
 */
@Component(id = "vista-psoh-429")
public class PSOH429Entity extends EventSourcedEntity<PSOH429Entity.State, PSOH429Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("52.11:^PS(52.11,", "52.5:^PS(52.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "52.11";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 30;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("52.11", buildSchema_52_11());
    map.put("52.5", buildSchema_52_5());
    return Map.copyOf(map);
  }

  private static void addFields_52_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TICKET #", "ticket", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY GROUP", "displayGroup", "POINTER", "0", "3", "59.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "4", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "LOGIN DATE", "loginDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TIME IN", "timeIn", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME READY (HHMM)", "timeReadyHhmm", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PICKED UP", "pickedUp", "SET_OF_CODES", "0", "8", "", List.of("0:NOT PICKED UP", "1:PICKED UP"), false));
    list.add(new FileManDD.FieldSpec("8", "NAME", "name", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSAN", "ssan", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HIERARCY", "hierarcy", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIRX", "multirx", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PRESCRIPTION(S)", "prescriptionS", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUSPENSE DIVISION", "suspenseDivision", "SET_OF_CODES", "0", "9", "", List.of("0:Non-Suspense entry", "1:Suspense entry"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_52_11_0(list);
    return new FileManDD.FileSchema("52.11", "PATIENT NOTIFICATION (Rx READY)", "^PS(52.11,", List.copyOf(list));
  }

  private static void addFields_52_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUSPENSE DATE", "suspenseDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("M:MAIL", "W:WINDOW", "I:INPATIENT"), true));
    list.add(new FileManDD.FieldSpec(".05", "PARTIAL", "partial", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DIVISION", "division", "POINTER", "0", "6", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DRUG", "drug", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINTED", "printed", "SET_OF_CODES", "P", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "CMOP INDICATOR", "cmopIndicator", "SET_OF_CODES", "0", "7", "", List.of("Q:QUEUED FOR TRANSMISSION", "X:TRANSMISSION COMPLETED", "L:LOADING FOR TRANSMISSION", "P:PRINTED LOCALLY"), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT DATE", "printDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRINTED BY", "printedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SEQUENCE", "sequence", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REPRINT", "reprint", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "FILL", "fill", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUSPENSE HOLD DATE", "suspenseHoldDate", "DATE_FM", "0", "14", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_52_5_0(list);
    return new FileManDD.FileSchema("52.5", "RX SUSPENSE", "^PS(52.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(52.11) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      Double ticket,
      String displayGroup,
      String division,
      String loginDate,
      Double timeIn,
      Double timeReadyHhmm,
      String pickedUp,
      String suspenseDivision,
      String name,
      Double ssan,
      Double hierarcy,
      String multirx,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "52.11",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
      if (ticket != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(ticket));
      if (displayGroup != null && !displayGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, displayGroup);
      if (division != null && !division.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, division);
      if (loginDate != null && !loginDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, loginDate);
      if (timeIn != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(timeIn));
      if (timeReadyHhmm != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(timeReadyHhmm));
      if (pickedUp != null && !pickedUp.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, pickedUp);
      if (suspenseDivision != null && !suspenseDivision.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, suspenseDivision);
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, name);
      if (ssan != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, String.valueOf(ssan));
      if (hierarcy != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, String.valueOf(hierarcy));
      if (multirx != null && !multirx.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, multirx);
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
      return new State(id, "PSOH", 429, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psoh-429-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psoh-429-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psoh-429-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOH429Entity(EventSourcedEntityContext context) {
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

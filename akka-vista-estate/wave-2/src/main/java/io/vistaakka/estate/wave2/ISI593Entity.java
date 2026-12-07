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
 *   Prefix: ISI | Name: ISI IMAGING | ^DIC(9.4) IEN: 593 | Wave: 2
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 25 total ^DD fields) | Primary File: #9001 (^ISI(9001,)
 *   Mapped RPCs: 24 | MUMPS Routines: 61
 */
@Component(id = "vista-isi-593")
public class ISI593Entity extends EventSourcedEntity<ISI593Entity.State, ISI593Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("23450:^ISI(23450,", "23451:^ISI(23451,", "23453:^ISI(23453,", "9001:^ISI(9001,");
  public static final List<String> MAPPED_RPCS = List.of("ISI IMPORT PAT", "ISI IMPORT APPT", "ISI IMPORT PROB", "ISI IMPORT VITALS", "ISI IMPORT ALLERGY", "ISI IMPORT LAB", "ISI IMPORT NOTE", "ISI IMPORT MED", "ISI IMPORT TABLEFETCH", "ISI IMPORT CONSULT", "ISI IMPORT RAD ORDER", "ISI IMPORT ICDFIND", "ISI GET RAD STANDARD REPORTS", "ISI GET RAD STANDARD TEXT", "ISIJ ASSIGN ENABLE", "ISIJ RAD RPT DETAIL");
  public static final String PRIMARY_FILE_NUM = "9001";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 25;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("23450", buildSchema_23450());
    map.put("23451", buildSchema_23451());
    map.put("23453", buildSchema_23453());
    map.put("9001", buildSchema_9001());
    return Map.copyOf(map);
  }

  private static void addFields_23450_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SESSION", "session", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "N-FULLSCANS", "nFullscans", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "N-RESCANS", "nRescans", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SCANS", "scans", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE", "date", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_23450() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_23450_0(list);
    return new FileManDD.FileSchema("23450", "ISIJ DYNAMIC QUERY STATS", "^ISI(23450,", List.copyOf(list));
  }

  private static void addFields_23451_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER NAME", "userName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RADIOLOGY EXAM", "radiologyExam", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_23451() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_23451_0(list);
    return new FileManDD.FileSchema("23451", "ISIJ FAVORITES", "^ISI(23451,", List.copyOf(list));
  }

  private static void addFields_23453_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXAMID", "examid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NOTES", "notes", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_23453() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_23453_0(list);
    return new FileManDD.FileSchema("23453", "ISIJ EXAM NOTES", "^ISI(23453,", List.copyOf(list));
  }

  private static void addFields_9001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "POINTER", "0", "2", "391", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NAME MASK", "nameMask", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SSN MASK", "ssnMask", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SEX", "sex", "SET_OF_CODES", "0", "6", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("6", "EARLIEST DATE OF BIRTH", "earliestDateOfBirth", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LATEST DATE OF BIRTH", "latestDateOfBirth", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MARITAL STATUS", "maritalStatus", "POINTER", "0", "9", "11", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ZIP+4 MASK", "zip4Mask", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PHONE NUMBER [RESIDENCE] MASK", "phoneNumberResidenceMask", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CITY", "city", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STATE", "state", "POINTER", "0", "13", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VETERAN", "veteran", "SET_OF_CODES", "0", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "DFN_NAME", "dfnName", "SET_OF_CODES", "0", "4", "", List.of("Y:Y", "N:N"), false));
    list.add(new FileManDD.FieldSpec("15", "EMPLOYMENT STATUS", "employmentStatus", "SET_OF_CODES", "0", "15", "", List.of("1:EMPLOYED FULL TIME", "2:EMPLOYED PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLOYED", "5:RETIRED", "6:ACTIVE MILITARY DUTY", "9:UNKNOWN"), false));
  }

  private static FileManDD.FileSchema buildSchema_9001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_9001_0(list);
    return new FileManDD.FileSchema("9001", "ISI PT IMPORT TEMPLATE", "^ISI(9001,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(9001) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String type,
      String nameMask,
      String dfnName,
      Double ssnMask,
      String sex,
      String earliestDateOfBirth,
      String latestDateOfBirth,
      String maritalStatus,
      Double zip4Mask,
      Double phoneNumberResidenceMask,
      String city,
      String state,
      String veteran,
      String employmentStatus,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "9001",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, type);
      if (nameMask != null && !nameMask.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, nameMask);
      if (dfnName != null && !dfnName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dfnName);
      if (ssnMask != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(ssnMask));
      if (sex != null && !sex.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, sex);
      if (earliestDateOfBirth != null && !earliestDateOfBirth.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, earliestDateOfBirth);
      if (latestDateOfBirth != null && !latestDateOfBirth.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, latestDateOfBirth);
      if (maritalStatus != null && !maritalStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, maritalStatus);
      if (zip4Mask != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(zip4Mask));
      if (phoneNumberResidenceMask != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(phoneNumberResidenceMask));
      if (city != null && !city.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, city);
      if (state != null && !state.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, state);
      if (veteran != null && !veteran.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, veteran);
      if (employmentStatus != null && !employmentStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, employmentStatus);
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
      return new State(id, "ISI", 593, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("isi-593-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("isi-593-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("isi-593-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ISI593Entity(EventSourcedEntityContext context) {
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

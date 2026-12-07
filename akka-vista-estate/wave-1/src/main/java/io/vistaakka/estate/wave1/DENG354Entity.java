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
 *   Prefix: DENG | Name: DENG | ^DIC(9.4) IEN: 354 | Wave: 1
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 76 total ^DD fields) | Primary File: #224 (^DENT(224,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-deng-354")
public class DENG354Entity extends EventSourcedEntity<DENG354Entity.State, DENG354Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("222:^DENT(222,", "223:^DENT(223,", "224:^DENT(224,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "224";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 76;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("222", buildSchema_222());
    map.put("223", buildSchema_223());
    map.put("224", buildSchema_224());
    return Map.copyOf(map);
  }

  private static void addFields_222_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "28", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLI. I-VI RC'D", "appliIViRcD", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPLI. II RC'D", "appliIiRcD", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLI. I-VI ELIG", "appliIViElig", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPLI. PEND. ELIG", "appliPendElig", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA EXAMS AUTH", "vaExamsAuth", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FEE EXAMS AUTH", "feeExamsAuth", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FEE EXAM PEND COMP", "feeExamPendComp", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FEE EXAM COMP", "feeExamComp", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FEE TREAT PEND AUTH", "feeTreatPendAuth", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FEE TREAT AUTH", "feeTreatAuth", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FEE TREAT PEND COMP", "feeTreatPendComp", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FEE TREAT COMP", "feeTreatComp", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FEE CASES COMP - I", "feeCasesCompI", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FEE CASES COMP - II", "feeCasesCompIi", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FEE CASES COMP - IIA", "feeCasesCompIia", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FEE CASES COMP - IIB", "feeCasesCompIib", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FEE CASES COMP - IIC", "feeCasesCompIic", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "FEE CASES COMP - III", "feeCasesCompIii", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FEE CASES COMP - IV", "feeCasesCompIv", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FEE CASES COMP - V", "feeCasesCompV", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FEE CASES COMP - VI", "feeCasesCompVi", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FEE CUM AVG COST IIC", "feeCumAvgCostIic", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FEE CUM AVG DURATION IIC", "feeCumAvgDurationIic", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "FEE CUM AVG COST IV", "feeCumAvgCostIv", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FEE CUM AVG DURATION IV", "feeCumAvgDurationIv", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "FEE CUM AVG I-VI", "feeCumAvgIVi", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "29", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_222() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_222_0(list);
    return new FileManDD.FileSchema("222", "DENTAL FEE BASIS (AMIS)", "^DENT(222,", List.copyOf(list));
  }

  private static void addFields_223_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "29", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TREAT CASES AUTH I", "treatCasesAuthI", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CASES PEND INIT OF TREAT I", "casesPendInitOfTreatI", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CASES PEND COMP I", "casesPendCompI", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TREAT CASES AUTH II", "treatCasesAuthIi", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CASES PEND INIT OF TREAT II", "casesPendInitOfTreatIi", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CASES PEND COMP II", "casesPendCompIi", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TREAT CASES AUTH IIA", "treatCasesAuthIia", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CASES PEND INIT OF TREAT IIA", "casesPendInitOfTreatIia", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CASES PEND COMP IIA", "casesPendCompIia", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TREAT CASES AUTH IIB", "treatCasesAuthIib", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CASES PEND INIT OF TREAT IIB", "casesPendInitOfTreatIib", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CASES PEND COMP IIB", "casesPendCompIib", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TREAT CASES AUTH IIC", "treatCasesAuthIic", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CASES PEND INIT OF TREAT IIC", "casesPendInitOfTreatIic", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CASES PEND COMP IIC", "casesPendCompIic", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TREAT CASES AUTH III", "treatCasesAuthIii", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CASES PEND INIT OF TREAT III", "casesPendInitOfTreatIii", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CASES PEND COMP III", "casesPendCompIii", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TREAT CASES AUTH IV", "treatCasesAuthIv", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CASES PEND INIT OF TREAT IV", "casesPendInitOfTreatIv", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CASES PEND COMP IV", "casesPendCompIv", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TREAT CASES AUTH V", "treatCasesAuthV", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CASES PEND INIT OF TREAT V", "casesPendInitOfTreatV", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CASES PEND COMP V", "casesPendCompV", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TREAT CASES AUTH VI", "treatCasesAuthVi", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "CASES PEND INIT OF TREAT VI", "casesPendInitOfTreatVi", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CASES PEND COMP VI", "casesPendCompVi", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "30", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_223() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_223_0(list);
    return new FileManDD.FileSchema("223", "DENTAL CLASS I-VI (AMIS)", "^DENT(223,", List.copyOf(list));
  }

  private static void addFields_224_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STAFF DENTIST (DAYS)", "staffDentistDays", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RESIDENT (DAYS)", "residentDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HYGIENIST (DAYS)", "hygienistDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EFDAS (DAYS)", "efdasDays", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DENTAL ASSIST. (DAYS)", "dentalAssistDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DENTAL TECH. (DAYS)", "dentalTechDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLERICAL (DAYS)", "clericalDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CONSULT ATTEND (VISITS)", "consultAttendVisits", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "11", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_224() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_224_0(list);
    return new FileManDD.FileSchema("224", "DENTAL PERSONNEL (AMIS)", "^DENT(224,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(224) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String date,
      Double staffDentistDays,
      Double residentDays,
      Double hygienistDays,
      Double efdasDays,
      Double dentalAssistDays,
      Double dentalTechDays,
      Double clericalDays,
      Double consultAttendVisits,
      String stationDivision,
      String changeDelete,
      String releasedBy,
      String dateReleased,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "224",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, date);
      if (staffDentistDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(staffDentistDays));
      if (residentDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(residentDays));
      if (hygienistDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(hygienistDays));
      if (efdasDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(efdasDays));
      if (dentalAssistDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(dentalAssistDays));
      if (dentalTechDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(dentalTechDays));
      if (clericalDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(clericalDays));
      if (consultAttendVisits != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(consultAttendVisits));
      if (stationDivision != null && !stationDivision.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, stationDivision);
      if (changeDelete != null && !changeDelete.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, changeDelete);
      if (releasedBy != null && !releasedBy.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(1, releasedBy);
      if (dateReleased != null && !dateReleased.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(2, dateReleased);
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
      return new State(id, "DENG", 354, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("deng-354-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("deng-354-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("deng-354-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DENG354Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: RAAD | Name: RADIOLOGY PATCH INIT4 | ^DIC(9.4) IEN: 346 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 17 total ^DD fields) | Primary File: #70 (^RADPT()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-raad-346")
public class RAAD346Entity extends EventSourcedEntity<RAAD346Entity.State, RAAD346Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("70:^RADPT(", "74.3:^RABTCH(74.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "70";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 17;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("70", buildSchema_70());
    map.put("74.3", buildSchema_74_3());
    return Map.copyOf(map);
  }

  private static void addFields_70_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".033", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "USUAL CATEGORY", "usualCategory", "SET_OF_CODES", "0", "4", "", List.of("O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "R:RESEARCH", "E:EMPLOYEE"), true));
    list.add(new FileManDD.FieldSpec(".06", "USER WHO ENTERED PATIENT", "userWhoEnteredPatient", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".361", "ELIGIBILITY CODE", "eligibilityCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REGISTERED EXAMS", "registeredExams", "MULTIPLE", "DT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OUTSIDE FILMS REGISTRY", "outsideFilmsRegistry", "MULTIPLE", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "IS PATIENT A VETERAN?", "isPatientAVeteran", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "IS PATIENT DIABETIC?", "isPatientDiabetic", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_70() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_70_0(list);
    return new FileManDD.FileSchema("70", "RAD/NUC MED PATIENT", "^RADPT(", List.copyOf(list));
  }

  private static void addFields_74_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CATEGORY OF REPORTS", "categoryOfReports", "SET_OF_CODES", "0", "2", "", List.of("I:INPATIENT", "O:OUTPATIENT", "N:NON WARD OR CLINIC", "A:ALL REPORTS"), false));
    list.add(new FileManDD.FieldSpec("75", "TOP OF PAGE MESSAGE", "topOfPageMessage", "STRING", "M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ACTIVITY LOG", "activityLog", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_74_3_0(list);
    return new FileManDD.FileSchema("74.3", "REPORT DISTRIBUTION QUEUE", "^RABTCH(74.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(70) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String usualCategory,
      String userWhoEnteredPatient,
      String narrative,
      String isPatientDiabetic,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "70",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (usualCategory != null && !usualCategory.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, usualCategory);
      if (userWhoEnteredPatient != null && !userWhoEnteredPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, userWhoEnteredPatient);
      if (narrative != null && !narrative.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, narrative);
      if (isPatientDiabetic != null && !isPatientDiabetic.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, isPatientDiabetic);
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
      return new State(id, "RAAD", 346, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("raad-346-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("raad-346-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("raad-346-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RAAD346Entity(EventSourcedEntityContext context) {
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

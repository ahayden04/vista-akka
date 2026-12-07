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
 *   Prefix: WII | Name: WOUNDED INJURED ILL WARRIORS | ^DIC(9.4) IEN: 564 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 21 total ^DD fields) | Primary File: #987.5 (^WII(987.5,)
 *   Mapped RPCs: 1 | MUMPS Routines: 10
 */
@Component(id = "vista-wii-564")
public class WII564Entity extends EventSourcedEntity<WII564Entity.State, WII564Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("987.5:^WII(987.5,", "987.6:^WII(987.6,");
  public static final List<String> MAPPED_RPCS = List.of("WII ADT");
  public static final String PRIMARY_FILE_NUM = "987.5";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 21;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("987.5", buildSchema_987_5());
    map.put("987.6", buildSchema_987_6());
    return Map.copyOf(map);
  }

  private static void addFields_987_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MOVEMENT TIME", "movementTime", "POINTER", "0", "1", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SSN", "ssn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MOVEMENT DATE", "movementDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FACILITY", "facility", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADMISSION DATE", "admissionDate", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DISCHARGE DATE", "dischargeDate", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ICN", "icn", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("1:Pending facility approval", "2:Transmission Approved", "3:Transmission Not Approved", "4:Transmitted Complete"), false));
    list.add(new FileManDD.FieldSpec("9", "DATE COLLECTED", "dateCollected", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS CHANGED BY", "statusChangedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE STATUS CHANGED", "dateStatusChanged", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PATIENTS ZIP CODE", "patientsZipCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "GENDER", "gender", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "QUALIFYING ELIGIBILITY", "qualifyingEligibility", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE SENT TO REPOSITORY", "dateSentToRepository", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PATIENTS INTERNAL ENTRY NUMBER", "patientsInternalEntryNumber", "POINTER", "1", "6", "2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_987_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_987_5_0(list);
    return new FileManDD.FileSchema("987.5", "WII ADMISSIONS DISCHARGES", "^WII(987.5,", List.copyOf(list));
  }

  private static void addFields_987_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY REVIEWER MAIL GROUP", "facilityReviewerMailGroup", "POINTER", "0", "1", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPOSITORY ADDRESS", "repositoryAddress", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_987_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_987_6_0(list);
    return new FileManDD.FileSchema("987.6", "WII PARAMETERS", "^WII(987.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(987.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String movementTime,
      String patient,
      String ssn,
      String movementDate,
      String facility,
      String admissionDate,
      String dischargeDate,
      String icn,
      String status,
      String dateCollected,
      String statusChangedBy,
      String dateStatusChanged,
      String dateTransmitted,
      String patientsZipCode,
      String dateOfBirth,
      String gender,
      String qualifyingEligibility,
      String dateSentToRepository,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "987.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (movementTime != null && !movementTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, movementTime);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (ssn != null && !ssn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, ssn);
      if (movementDate != null && !movementDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, movementDate);
      if (facility != null && !facility.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, facility);
      if (admissionDate != null && !admissionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, admissionDate);
      if (dischargeDate != null && !dischargeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dischargeDate);
      if (icn != null && !icn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, icn);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, status);
      if (dateCollected != null && !dateCollected.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, dateCollected);
      if (statusChangedBy != null && !statusChangedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, statusChangedBy);
      if (dateStatusChanged != null && !dateStatusChanged.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, dateStatusChanged);
      if (dateTransmitted != null && !dateTransmitted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, dateTransmitted);
      if (patientsZipCode != null && !patientsZipCode.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, patientsZipCode);
      if (dateOfBirth != null && !dateOfBirth.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, dateOfBirth);
      if (gender != null && !gender.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, gender);
      if (qualifyingEligibility != null && !qualifyingEligibility.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, qualifyingEligibility);
      if (dateSentToRepository != null && !dateSentToRepository.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, dateSentToRepository);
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
      return new State(id, "WII", 564, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("wii-564-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("wii-564-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("wii-564-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public WII564Entity(EventSourcedEntityContext context) {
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

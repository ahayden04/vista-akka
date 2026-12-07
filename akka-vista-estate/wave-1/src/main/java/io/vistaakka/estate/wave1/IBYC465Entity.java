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
 *   Prefix: IBYC | Name: IBYC - PATCH IB*2*34 | ^DIC(9.4) IEN: 465 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 26 total ^DD fields) | Primary File: #354.1 (^IBA(354.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-ibyc-465")
public class IBYC465Entity extends EventSourcedEntity<IBYC465Entity.State, IBYC465Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("354.1:^IBA(354.1,", "354.6:^IBE(354.6,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "354.1";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 26;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("354.1", buildSchema_354_1());
    map.put("354.6", buildSchema_354_6());
    return Map.copyOf(map);
  }

  private static void addFields_354_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "354", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:COPAY INCOME EXEMPTION"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:EXEMPT", "0:NON-EXEMPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "EXEMPTION REASON", "exemptionReason", "POINTER", "0", "5", "354.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "HOW ADDED", "howAdded", "SET_OF_CODES", "0", "6", "", List.of("1:SYSTEM", "2:MANUAL"), false));
    list.add(new FileManDD.FieldSpec(".07", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME ADDED", "dateTimeAdded", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ALERT", "alert", "POINTER", "0", "9", "354.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "0", "10", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".11", "ELECTRONIC SIGNATURE", "electronicSignature", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SECOND ELECTRONIC SIGNATURE", "secondElectronicSignature", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "RETRO CANCEL BILLS START DATE", "retroCancelBillsStartDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RETRO CANCEL BILLS END DATE", "retroCancelBillsEndDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIOR YEAR THRESHOLDS", "priorYearThresholds", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REMINDER LETTER DATE", "reminderLetterDate", "DATE_FM", "0", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_354_1_0(list);
    return new FileManDD.FileSchema("354.1", "BILLING EXEMPTIONS", "^IBA(354.1,", List.copyOf(list));
  }

  private static void addFields_354_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LONG NAME", "longName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:INITIAL EXEMPTION", "2:INCOME TEST REMINDER"), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ADDRESS LINE", "startingAddressLine", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LETTER DEVICE", "letterDevice", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "JOB SCHEDULE", "jobSchedule", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REPRINT DATE", "reprintDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EXCLUDE DOM PATIENTS", "excludeDomPatients", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "MAIN BODY", "mainBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HEADER", "header", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_354_6_0(list);
    return new FileManDD.FileSchema("354.6", "IB FORM LETTER", "^IBE(354.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(354.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String effectiveDate,
      String patient,
      String type,
      String status,
      String exemptionReason,
      String howAdded,
      String userAddingEntry,
      String dateTimeAdded,
      String alert,
      String active,
      String electronicSignature,
      String secondElectronicSignature,
      String retroCancelBillsStartDate,
      String retroCancelBillsEndDate,
      String priorYearThresholds,
      String reminderLetterDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "354.1",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (effectiveDate != null && !effectiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, effectiveDate);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, type);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, status);
      if (exemptionReason != null && !exemptionReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, exemptionReason);
      if (howAdded != null && !howAdded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, howAdded);
      if (userAddingEntry != null && !userAddingEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, userAddingEntry);
      if (dateTimeAdded != null && !dateTimeAdded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, dateTimeAdded);
      if (alert != null && !alert.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, alert);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, active);
      if (electronicSignature != null && !electronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, electronicSignature);
      if (secondElectronicSignature != null && !secondElectronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, secondElectronicSignature);
      if (retroCancelBillsStartDate != null && !retroCancelBillsStartDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, retroCancelBillsStartDate);
      if (retroCancelBillsEndDate != null && !retroCancelBillsEndDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, retroCancelBillsEndDate);
      if (priorYearThresholds != null && !priorYearThresholds.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, priorYearThresholds);
      if (reminderLetterDate != null && !reminderLetterDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, reminderLetterDate);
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
      return new State(id, "IBYC", 465, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibyc-465-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibyc-465-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibyc-465-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBYC465Entity(EventSourcedEntityContext context) {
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

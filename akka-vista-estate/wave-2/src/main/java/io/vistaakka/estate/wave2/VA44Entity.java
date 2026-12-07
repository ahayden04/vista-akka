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
 *   Prefix: VA | Name: VETERANS ADMINISTRATION | ^DIC(9.4) IEN: 44 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 53 total ^DD fields) | Primary File: #391.71 (^VAT(391.71,)
 *   Mapped RPCs: 13 | MUMPS Routines: 187
 */
@Component(id = "vista-va-44")
public class VA44Entity extends EventSourcedEntity<VA44Entity.State, VA44Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("15.2:^VA(15.2,", "15.3:^VA(15.3,", "20:^VA(20,", "201:^VA(201,", "39.4:^VAT(39.4,", "391.71:^VAT(391.71,", "391.72:^VAT(391.72,");
  public static final List<String> MAPPED_RPCS = List.of("VAFCTFU CONVERT DFN TO ICN", "VAFCTFU CONVERT ICN TO DFN", "VAFCTFU LOCAL ICN", "VAFCTFU GET TREATING LIST", "VAFC REMOTE PDAT", "VAFC REMOTE AUDIT", "VAFC VOA ADD PATIENT", "VAFC LOCAL GETCORRESPONDINGIDS", "VAFC NEW NC TREATING FACILITY", "VAFC AA UPDATE", "VAFC DOD ACCEPT SET/DISPLAY", "VAFC MVI MGRTD FACILITIES UPDT", "VAFC GETRELATIONSHIPS");
  public static final String PRIMARY_FILE_NUM = "391.71";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 53;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("15.2", buildSchema_15_2());
    map.put("15.3", buildSchema_15_3());
    map.put("20", buildSchema_20());
    map.put("201", buildSchema_201());
    map.put("39.4", buildSchema_39_4());
    map.put("391.71", buildSchema_391_71());
    map.put("391.72", buildSchema_391_72());
    return Map.copyOf(map);
  }

  private static void addFields_15_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MERGE FILE NUMBER", "mergeFileNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("S:SCHEDULED", "A:ACTIVE NOW", "C:COMPLETED", "U:UNKNOWN-LOST", "R:RESCHEDULED"), false));
    list.add(new FileManDD.FieldSpec(".05", "RESTART DATE/TIME", "restartDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPLETION DATE/TIME", "completionDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF RESTARTS", "numberOfRestarts", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TASK NUMBER", "taskNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HALT FLAG", "haltFlag", "SET_OF_CODES", "0", "9", "", List.of("1:HALT"), false));
    list.add(new FileManDD.FieldSpec("2", "MERGE ENTRY", "mergeEntry", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PACKAGE BEING MERGED", "packageBeingMerged", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_15_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_15_2_0(list);
    return new FileManDD.FileSchema("15.2", "XDR MERGE PROCESS", "^VA(15.2,", List.copyOf(list));
  }

  private static void addFields_15_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NUMBER", "fileNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MERGED ENTRY", "mergedEntry", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_15_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_15_3_0(list);
    return new FileManDD.FileSchema("15.3", "XDR REPOINTED ENTRY", "^VA(15.3,", List.copyOf(list));
  }

  private static void addFields_20_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE", "file", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FIELD", "field", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IENS", "iens", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FAMILY (LAST) NAME", "familyLastName", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "GIVEN (FIRST) NAME", "givenFirstName", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MIDDLE NAME", "middleName", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PREFIX", "prefix", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SUFFIX", "suffix", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEGREE", "degree", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SOURCE NAME FORMAT FLAGS", "sourceNameFormatFlags", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NOTES ABOUT NAME", "notesAboutName", "STRING", "11", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_20() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_20_0(list);
    return new FileManDD.FileSchema("20", "NAME COMPONENTS", "^VA(20,", List.copyOf(list));
  }

  private static void addFields_201_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.991", "STATUS", "status", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_201() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_201_0(list);
    return new FileManDD.FileSchema("201", "USER CLASS", "^VA(201,", List.copyOf(list));
  }

  private static void addFields_39_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMITTED BY", "transmittedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DHCP OPTION", "dhcpOption", "POINTER", "0", "5", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SENDING APPLICATION", "sendingApplication", "POINTER", "0", "6", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("0:TRANSMITTED", "1:REJECT ACK"), false));
    list.add(new FileManDD.FieldSpec(".08", "REJECT REASON", "rejectReason", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_39_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_39_4_0(list);
    return new FileManDD.FileSchema("39.4", "ADT/HL7 TRANSMISSION", "^VAT(39.4,", List.copyOf(list));
  }

  private static void addFields_391_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF EVENT", "dateTimeOfEvent", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PIVOT NUMBER", "pivotNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF EVENT", "typeOfEvent", "SET_OF_CODES", "0", "4", "", List.of("1:INPATIENT EVENTS", "2:OUTPATIENT EVENTS", "3:REGISTRATION EVENTS", "4:UPDATES TO DATA", "5:TREATING FACILITY UPDATES", "6:COTS UPDATE EVENTS"), true));
    list.add(new FileManDD.FieldSpec(".05", "EVENT POINTER", "eventPointer", "POINTER", "0", "5", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TRANSMITTED", "transmitted", "SET_OF_CODES", "0", "6", "", List.of("1:NEED TO TRANSMIT"), false));
    list.add(new FileManDD.FieldSpec(".07", "DELETED", "deleted", "SET_OF_CODES", "0", "7", "", List.of("1:DELETED"), false));
    list.add(new FileManDD.FieldSpec(".08", "REQUIRES TRANSMISSION", "requiresTransmission", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "USER", "user", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "EVENT REASON CODE", "eventReasonCode", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "RESULTING MESSAGE", "resultingMessage", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "FIELD(S) EDITED", "fieldSEdited", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_391_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_391_71_0(list);
    return new FileManDD.FileSchema("391.71", "ADT/HL7 PIVOT", "^VAT(391.71,", List.copyOf(list));
  }

  private static void addFields_391_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT REASON CODE", "eventReasonCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 APPLICATION PARAMETER", "hl7ApplicationParameter", "POINTER", "0", "2", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "HL7 EVENT TYPE", "hl7EventType", "POINTER", "0", "3", "779.001", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_391_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_391_72_0(list);
    return new FileManDD.FileSchema("391.72", "ADT/HL7 EVENT REASON", "^VAT(391.72,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(391.71) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTimeOfEvent,
      Double pivotNumber,
      String patient,
      String typeOfEvent,
      String eventPointer,
      String transmitted,
      String deleted,
      String requiresTransmission,
      String user,
      String eventReasonCode,
      String resultingMessage,
      String fieldSEdited,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "391.71",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateTimeOfEvent != null && !dateTimeOfEvent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTimeOfEvent);
      if (pivotNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(pivotNumber));
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patient);
      if (typeOfEvent != null && !typeOfEvent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, typeOfEvent);
      if (eventPointer != null && !eventPointer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, eventPointer);
      if (transmitted != null && !transmitted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, transmitted);
      if (deleted != null && !deleted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, deleted);
      if (requiresTransmission != null && !requiresTransmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, requiresTransmission);
      if (user != null && !user.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, user);
      if (eventReasonCode != null && !eventReasonCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, eventReasonCode);
      if (resultingMessage != null && !resultingMessage.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, resultingMessage);
      if (fieldSEdited != null && !fieldSEdited.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, fieldSEdited);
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
      return new State(id, "VA", 44, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("va-44-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("va-44-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("va-44-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VA44Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: PPP | Name: PHARMACY PRESCRIPTION PRACTICE | ^DIC(9.4) IEN: 427 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 26 total ^DD fields) | Primary File: #394.61 (^VAT(394.61,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-ppp-427")
public class PPP427Entity extends EventSourcedEntity<PPP427Entity.State, PPP427Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("394.61:^VAT(394.61,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "394.61";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 26;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("394.61", buildSchema_394_61());
    return Map.copyOf(map);
  }

  private static void addFields_394_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Transaction Number", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Current Status", "currentStatus", "POINTER", "0", "2", "394.85", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Patient Ptr", "patientPtr", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "Sensitive Patient", "sensitivePatient", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "Release Status", "releaseStatus", "POINTER", "0", "5", "394.85", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "Remote Transaction Number", "remoteTransactionNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "Remote Version Number", "remoteVersionNumber", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Patient's Name", "patientSName", "STRING", "QRY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Patient's SSN", "patientSSsn", "STRING", "QRY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "Patient's DOB", "patientSDob", "DATE_FM", "QRY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "Patient ID", "patientId", "STRING", "QRY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Date/Time of Request", "dateTimeOfRequest", "DATE_FM", "RQST1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "Requestor", "requestor", "STRING", "RQST1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Requesting Site", "requestingSite", "STRING", "RQST2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "Requesting Address", "requestingAddress", "STRING", "RQST2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "Encrypted", "encrypted", "SET_OF_CODES", "NCRPT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("41", "Encryption Method", "encryptionMethod", "POINTER", "NCRPT", "2", "394.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "Date/Time of Reply", "dateTimeOfReply", "DATE_FM", "ATHR1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "Authorizer", "authorizer", "STRING", "ATHR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "Authorizing Site", "authorizingSite", "STRING", "ATHR2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "Authorizing Address", "authorizingAddress", "STRING", "ATHR2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "Data in Notification", "dataInNotification", "SET_OF_CODES", "NTFY1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "Notify", "notify", "MULTIPLE", "NTFY2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "Data Segment", "dataSegment", "MULTIPLE", "SEG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "Purge", "purge", "SET_OF_CODES", "PRG", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "Comment", "comment", "WORD_PROCESSING", "CMNT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_394_61_0(list);
    return new FileManDD.FileSchema("394.61", "VAQ - TRANSACTION", "^VAT(394.61,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(394.61) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double transactionNumber,
      String currentStatus,
      String patientPtr,
      String sensitivePatient,
      String releaseStatus,
      Double remoteTransactionNumber,
      Double remoteVersionNumber,
      String patientSName,
      String patientSSsn,
      String patientSDob,
      String patientId,
      String dateTimeOfRequest,
      String requestor,
      String requestingSite,
      String requestingAddress,
      String encrypted,
      String encryptionMethod,
      String dateTimeOfReply,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "394.61",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("QRY", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QRY", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QRY", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QRY", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RQST1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RQST1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RQST2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("RQST2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("NCRPT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("NCRPT", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("ATHR1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (transactionNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(transactionNumber));
      if (currentStatus != null && !currentStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, currentStatus);
      if (patientPtr != null && !patientPtr.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patientPtr);
      if (sensitivePatient != null && !sensitivePatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, sensitivePatient);
      if (releaseStatus != null && !releaseStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, releaseStatus);
      if (remoteTransactionNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(remoteTransactionNumber));
      if (remoteVersionNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(remoteVersionNumber));
      if (patientSName != null && !patientSName.isEmpty()) byNode.computeIfAbsent("QRY", k -> new LinkedHashMap<>()).put(1, patientSName);
      if (patientSSsn != null && !patientSSsn.isEmpty()) byNode.computeIfAbsent("QRY", k -> new LinkedHashMap<>()).put(2, patientSSsn);
      if (patientSDob != null && !patientSDob.isEmpty()) byNode.computeIfAbsent("QRY", k -> new LinkedHashMap<>()).put(3, patientSDob);
      if (patientId != null && !patientId.isEmpty()) byNode.computeIfAbsent("QRY", k -> new LinkedHashMap<>()).put(4, patientId);
      if (dateTimeOfRequest != null && !dateTimeOfRequest.isEmpty()) byNode.computeIfAbsent("RQST1", k -> new LinkedHashMap<>()).put(1, dateTimeOfRequest);
      if (requestor != null && !requestor.isEmpty()) byNode.computeIfAbsent("RQST1", k -> new LinkedHashMap<>()).put(2, requestor);
      if (requestingSite != null && !requestingSite.isEmpty()) byNode.computeIfAbsent("RQST2", k -> new LinkedHashMap<>()).put(1, requestingSite);
      if (requestingAddress != null && !requestingAddress.isEmpty()) byNode.computeIfAbsent("RQST2", k -> new LinkedHashMap<>()).put(2, requestingAddress);
      if (encrypted != null && !encrypted.isEmpty()) byNode.computeIfAbsent("NCRPT", k -> new LinkedHashMap<>()).put(1, encrypted);
      if (encryptionMethod != null && !encryptionMethod.isEmpty()) byNode.computeIfAbsent("NCRPT", k -> new LinkedHashMap<>()).put(2, encryptionMethod);
      if (dateTimeOfReply != null && !dateTimeOfReply.isEmpty()) byNode.computeIfAbsent("ATHR1", k -> new LinkedHashMap<>()).put(1, dateTimeOfReply);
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
      return new State(id, "PPP", 427, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ppp-427-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ppp-427-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ppp-427-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PPP427Entity(EventSourcedEntityContext context) {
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

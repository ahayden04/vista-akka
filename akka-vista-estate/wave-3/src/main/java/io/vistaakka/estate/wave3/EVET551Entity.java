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
 *   Prefix: EVET | Name: HEALTH EVET | ^DIC(9.4) IEN: 551 | Wave: 3
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 39 total ^DD fields) | Primary File: #2275 (^EVET(2275,)
 *   Mapped RPCs: 0 | MUMPS Routines: 37
 */
@Component(id = "vista-evet-551")
public class EVET551Entity extends EventSourcedEntity<EVET551Entity.State, EVET551Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2275:^EVET(2275,", "2276:^EVET(2276,", "2276.1:^EVET(2276.1,", "2276.3:^EVET(2276.3,", "2276.999:^EVET(2276.999,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "2275";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 39;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2275", buildSchema_2275());
    map.put("2276", buildSchema_2276());
    map.put("2276.1", buildSchema_2276_1());
    map.put("2276.3", buildSchema_2276_3());
    map.put("2276.999", buildSchema_2276_999());
    return Map.copyOf(map);
  }

  private static void addFields_2275_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VETERAN", "veteran", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENROLLMENT DATE", "enrollmentDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "EVAULT USERNAME", "evaultUsername", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "EVAULT PASSWORD", "evaultPassword", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EMAIL ADDRESS", "emailAddress", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ENTERED BY", "enteredBy", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "OTHER SITE REG", "otherSiteReg", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "BLOCK DOWNLOAD", "blockDownload", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "BLOCK DATE", "blockDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BLOCKED BY", "blockedBy", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REASON", "reason", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVATE RESPONSE", "activateResponse", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2275() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_2275_0(list);
    return new FileManDD.FileSchema("2275", "HEALTH EVET REGISTER", "^EVET(2275,", List.copyOf(list));
  }

  private static void addFields_2276_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION LOG NUMBER", "transactionLogNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USERNAME", "username", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ICN", "icn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSACTION DATE/TIME", "transactionDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("A:ACTIVATION", "AR:ACTIVATION RESPONSE", "EP:EXTRACT POLL", "ER:EXTRACT REQUEST", "E:EXTRACT", "UR:UPDATE RESPONSE"), false));
    list.add(new FileManDD.FieldSpec(".06", "MESSAGE TEXT", "messageText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REQUEST ID", "requestId", "NUMBER", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2276() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2276_0(list);
    return new FileManDD.FileSchema("2276", "HEALTH EVET AUDIT LOG", "^EVET(2276,", List.copyOf(list));
  }

  private static void addFields_2276_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQ_NO", "seqNo", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DOWNLOAD DATE", "downloadDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BYTES", "bytes", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMIT TIME", "transmitTime", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "JOB ID", "jobId", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REQUEST NO", "requestNo", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EXTRACT TIME", "extractTime", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DOWNLOAD LIST", "downloadList", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2276_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2276_1_0(list);
    return new FileManDD.FileSchema("2276.1", "HEALTH EVET DOWNLOAD SUMMARY", "^EVET(2276.1,", List.copyOf(list));
  }

  private static void addFields_2276_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQ_NO", "seqNo", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "JOB ID", "jobId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "START TIME", "startTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "END TIME", "endTime", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2276_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2276_3_0(list);
    return new FileManDD.FileSchema("2276.3", "HEALTH EVET DOWNLOAD EVENTS", "^EVET(2276.3,", List.copyOf(list));
  }

  private static void addFields_2276_999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD ID", "recordId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SERVER IP ADDRESS", "serverIpAddress", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SERVER PORT", "serverPort", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TEST SITE?", "testSite", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".05", "TEST SITE ID", "testSiteId", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LAST REG DOWNLOAD DATE", "lastRegDownloadDate", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2276_999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2276_999_0(list);
    return new FileManDD.FileSchema("2276.999", "EVET LOCAL CONFIG", "^EVET(2276.999,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(2275) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String veteran,
      String enrollmentDate,
      String active,
      String evaultUsername,
      String evaultPassword,
      String emailAddress,
      String enteredBy,
      String otherSiteReg,
      String blockDownload,
      String blockDate,
      String blockedBy,
      String reason,
      String activateResponse,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "2275",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (veteran != null && !veteran.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, veteran);
      if (enrollmentDate != null && !enrollmentDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, enrollmentDate);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, active);
      if (evaultUsername != null && !evaultUsername.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, evaultUsername);
      if (evaultPassword != null && !evaultPassword.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, evaultPassword);
      if (emailAddress != null && !emailAddress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, emailAddress);
      if (enteredBy != null && !enteredBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, enteredBy);
      if (otherSiteReg != null && !otherSiteReg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, otherSiteReg);
      if (blockDownload != null && !blockDownload.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, blockDownload);
      if (blockDate != null && !blockDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, blockDate);
      if (blockedBy != null && !blockedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, blockedBy);
      if (reason != null && !reason.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, reason);
      if (activateResponse != null && !activateResponse.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, activateResponse);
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
      return new State(id, "EVET", 551, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("evet-551-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("evet-551-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("evet-551-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EVET551Entity(EventSourcedEntityContext context) {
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

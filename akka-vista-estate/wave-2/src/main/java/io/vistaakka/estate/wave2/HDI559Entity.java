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
 *   Prefix: HDI | Name: HEALTH DATA & INFORMATICS | ^DIC(9.4) IEN: 559 | Wave: 2
 *   Owned FileMan Files: 10 (10 with live ^DD schemas, 60 total ^DD fields) | Primary File: #7118.25 (^HDISF(7118.25,)
 *   Mapped RPCs: 0 | MUMPS Routines: 71
 */
@Component(id = "vista-hdi-559")
public class HDI559Entity extends EventSourcedEntity<HDI559Entity.State, HDI559Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("7115.1:^HDIS(7115.1,", "7115.3:^HDIS(7115.3,", "7115.5:^HDIS(7115.5,", "7115.6:^HDIS(7115.6,", "7118.11:^HDISV(7118.11,", "7118.21:^HDISF(7118.21,", "7118.22:^HDISF(7118.22,", "7118.25:^HDISF(7118.25,", "7118.27:^HDISF(7118.27,", "7118.29:^HDISF(7118.29,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "7118.25";
  public static final int DD_FILES_TYPED = 10;
  public static final int DD_FIELDS_TYPED = 60;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("7115.1", buildSchema_7115_1());
    map.put("7115.3", buildSchema_7115_3());
    map.put("7115.5", buildSchema_7115_5());
    map.put("7115.6", buildSchema_7115_6());
    map.put("7118.11", buildSchema_7118_11());
    map.put("7118.21", buildSchema_7118_21());
    map.put("7118.22", buildSchema_7118_22());
    map.put("7118.25", buildSchema_7118_25());
    map.put("7118.27", buildSchema_7118_27());
    map.put("7118.29", buildSchema_7118_29());
    return Map.copyOf(map);
  }

  private static void addFields_7115_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN", "domain", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "FILE/FIELD", "fileField", "MULTIPLE", "FILE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7115_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_7115_1_0(list);
    return new FileManDD.FileSchema("7115.1", "HDIS DOMAIN", "^HDIS(7115.1,", List.copyOf(list));
  }

  private static void addFields_7115_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "XML VERSION", "xmlVersion", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENCODING", "encoding", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PRIMARY ELEMENT", "primaryElement", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ELEMENT NUMBER", "elementNumber", "MULTIPLE", "SEQ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INDENTATION", "indentation", "NUMBER", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7115_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_7115_3_0(list);
    return new FileManDD.FileSchema("7115.3", "HDIS XML TEMPLATE", "^HDIS(7115.3,", List.copyOf(list));
  }

  private static void addFields_7115_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS CODE", "statusCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS TYPE", "statusType", "SET_OF_CODES", "0", "3", "", List.of("1:CLIENT", "2:SERVER"), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS DESCRIPTION", "statusDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7115_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_7115_5_0(list);
    return new FileManDD.FileSchema("7115.5", "HDIS STATUS", "^HDIS(7115.5,", List.copyOf(list));
  }

  private static void addFields_7115_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE/FIELD NAME", "fileFieldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE NUMBER", "fileNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "FIELD NUMBER", "fieldNumber", "STRING", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7115_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_7115_6_0(list);
    return new FileManDD.FileSchema("7115.6", "HDIS FILE/FIELD", "^HDIS(7115.6,", List.copyOf(list));
  }

  private static void addFields_7118_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM/CONCEPT", "termConcept", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "NATIONAL STANDARD FLAG", "nationalStandardFlag", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("10", "FILE/FIELD", "fileField", "MULTIPLE", "FILE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7118_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_7118_11_0(list);
    return new FileManDD.FileSchema("7118.11", "HDIS TERM/CONCEPT VUID ASSOCIATION", "^HDISV(7118.11,", List.copyOf(list));
  }

  private static void addFields_7118_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY", "facility", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOMAIN/IP ADDRESS", "domainIpAddress", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("0:TEST", "1:PRODUCTION"), true));
  }

  private static FileManDD.FileSchema buildSchema_7118_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_7118_21_0(list);
    return new FileManDD.FileSchema("7118.21", "HDIS SYSTEM", "^HDISF(7118.21,", List.copyOf(list));
  }

  private static void addFields_7118_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM", "system", "POINTER", "0", "1", "7118.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE/FIELD", "fileField", "POINTER", "0", "2", "7115.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INTERNAL REFERENCE", "internalReference", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TERM/CONCEPT", "termConcept", "POINTER", "0", "4", "7118.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME ASSOCIATED", "dateTimeAssociated", "DATE_FM", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7118_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_7118_22_0(list);
    return new FileManDD.FileSchema("7118.22", "HDIS FACILITY TERM/CONCEPT ASSOCIATION", "^HDISF(7118.22,", List.copyOf(list));
  }

  private static void addFields_7118_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM", "system", "POINTER", "0", "1", "7118.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE/FIELD", "fileField", "POINTER", "0", "2", "7115.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "POINTER", "0", "3", "7115.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS DATE/TIME", "statusDateTime", "DATE_FM", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7118_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_7118_25_0(list);
    return new FileManDD.FileSchema("7118.25", "HDIS VUID IMPLEMENTATION STATUS", "^HDISF(7118.25,", List.copyOf(list));
  }

  private static void addFields_7118_27_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NAME", "fileName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOMAIN NAME", "domainName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRE-LOAD CHECKSUM", "preLoadChecksum", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POST-LOAD CHECKSUM", "postLoadChecksum", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOAD STATUS", "loadStatus", "SET_OF_CODES", "0", "5", "", List.of("0:NOT LOADED", "1:LOADED", "-1:PRE-LOAD CHECKSUM ERROR", "-2:POST-LOAD CHECKSUM ERROR", "-3:ERROR DURING LOAD"), false));
    list.add(new FileManDD.FieldSpec("5", "DOWNLOADED", "downloaded", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "LOAD DATE/TIME", "loadDateTime", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7118_27() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_7118_27_0(list);
    return new FileManDD.FileSchema("7118.27", "HDIS TEXT FILE DEPLOYMENT TRACKING", "^HDISF(7118.27,", List.copyOf(list));
  }

  private static void addFields_7118_29_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM", "system", "POINTER", "0", "1", "7118.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SYSTEM TYPE", "systemType", "SET_OF_CODES", "0", "2", "", List.of("1:CLIENT", "2:SERVER"), false));
    list.add(new FileManDD.FieldSpec("11", "DISABLE VUID ACTIVITY", "disableVuidActivity", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "VUID SERVER LOCATION", "vuidServerLocation", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VUID SERVER CONNECTION TYPE", "vuidServerConnectionType", "SET_OF_CODES", "1", "3", "", List.of("1:MAILMAN"), false));
    list.add(new FileManDD.FieldSpec("21", "VUID SERVER OPTION", "vuidServerOption", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DISABLE STATUS UPDATES", "disableStatusUpdates", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "STATUS SERVER LOCATION", "statusServerLocation", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "STATUS SERVER CONNECTION TYPE", "statusServerConnectionType", "SET_OF_CODES", "3", "3", "", List.of("1:MAILMAN"), false));
    list.add(new FileManDD.FieldSpec("41", "STATUS SERVER OPTION", "statusServerOption", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LAST NON-STANDARD VUID", "lastNonStandardVuid", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "ENDING NON-STANDARD VUID", "endingNonStandardVuid", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TFD MODE", "tfdMode", "SET_OF_CODES", "6", "1", "", List.of("L:Local", "R:Remote", "F:File of Files"), false));
    list.add(new FileManDD.FieldSpec("62", "TFD LOCAL DIRECTORY", "tfdLocalDirectory", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "TFD FILE NAME PREFIX", "tfdFileNamePrefix", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "TFD FTP HOST NAME", "tfdFtpHostName", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "TFD HOST DIRECTORY", "tfdHostDirectory", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "TFD TEMP DIRECTORY", "tfdTempDirectory", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "TFD FoF FILE NAME", "tfdFofFileName", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "TFD CHECKSUMS", "tfdChecksums", "SET_OF_CODES", "6", "8", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_7118_29() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_7118_29_0(list);
    return new FileManDD.FileSchema("7118.29", "HDIS PARAMETER", "^HDISF(7118.29,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(7118.25) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String system,
      String fileField,
      String status,
      String statusDateTime,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "7118.25",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (system != null && !system.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, system);
      if (fileField != null && !fileField.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, fileField);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, status);
      if (statusDateTime != null && !statusDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, statusDateTime);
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
      return new State(id, "HDI", 559, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("hdi-559-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("hdi-559-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("hdi-559-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public HDI559Entity(EventSourcedEntityContext context) {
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

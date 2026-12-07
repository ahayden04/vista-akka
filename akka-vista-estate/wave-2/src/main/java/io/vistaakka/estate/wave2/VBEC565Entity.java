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
 *   Prefix: VBEC | Name: VBECS | ^DIC(9.4) IEN: 565 | Wave: 2
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 72 total ^DD fields) | Primary File: #6002.04 (^VBEC(6002.04,)
 *   Mapped RPCs: 14 | MUMPS Routines: 63
 */
@Component(id = "vista-vbec-565")
public class VBEC565Entity extends EventSourcedEntity<VBEC565Entity.State, VBEC565Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6000:^VBEC(6000,", "6001:^VBEC(6001,", "6002.01:^VBEC(6002.01,", "6002.03:^VBEC(6002.03,", "6002.04:^VBEC(6002.04,", "6003:^VBEC(6003,", "6005:^VBEC(6005,", "6007:^VBEC(6007,", "6009:^VBEC(6009,");
  public static final List<String> MAPPED_RPCS = List.of("VBECS PATIENT LOOKUP", "VBECS HOSPITAL LOCATION LOOKUP", "VBECS PROVIDER LOOKUP", "VBECS LABORATORY TEST LOOKUP", "VBECS DIVISION LOOKUP", "VBECS BLOOD BANK USER LOOKUP", "VBECS WORKLOAD CODES LOOKUP", "VBECS HCPCS CODES LOOKUP", "VBECS MED PROFILE LOOKUP", "VBECS LAB ACCESSION UID LOOKUP", "VBECS LAB TEST RESULTS LOOKUP", "VBECS ACCESSION AREA LOOKUP", "VBECS LAB ORDER LOOKUP BY UID", "VBECS DSS EXTRACT");
  public static final String PRIMARY_FILE_NUM = "6002.04";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 72;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6000", buildSchema_6000());
    map.put("6001", buildSchema_6001());
    map.put("6002.01", buildSchema_6002_01());
    map.put("6002.03", buildSchema_6002_03());
    map.put("6002.04", buildSchema_6002_04());
    map.put("6003", buildSchema_6003());
    map.put("6005", buildSchema_6005());
    map.put("6007", buildSchema_6007());
    map.put("6009", buildSchema_6009());
    return Map.copyOf(map);
  }

  private static void addFields_6000_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FACILITY NAME", "facilityName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TOTAL LAB DATA RECORDS", "totalLabDataRecords", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NUM LAB DATA RECORDS CONVERTED", "numLabDataRecordsConverted", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TOTAL BLOOD INVENTORY RECORDS", "totalBloodInventoryRecords", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NUM BLOOD INVENTORY RECS CNVT", "numBloodInventoryRecsCnvt", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT DIRECTORY", "defaultDirectory", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "VBECS MAIL GROUP", "vbecsMailGroup", "POINTER", "0", "7", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WORKLOAD RUN DATE", "workloadRunDate", "STRING", "WKLD", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6000() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_6000_0(list);
    return new FileManDD.FileSchema("6000", "VBECS SITE PARAMETERS", "^VBEC(6000,", List.copyOf(list));
  }

  private static void addFields_6001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCESS START TIMESTAMP", "processStartTimestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROCESS", "process", "SET_OF_CODES", "0", "2", "", List.of("1:CONVERT DATA", "0:VALIDATE DATA"), false));
    list.add(new FileManDD.FieldSpec(".03", "PROCESS COMPLETION TIMESTAMP", "processCompletionTimestamp", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DATA INTEGRITY ISSUES", "dataIntegrityIssues", "MULTIPLE", "ERR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DATA CONVERSION STATISTICS", "dataConversionStatistics", "MULTIPLE", "TOT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_6001_0(list);
    return new FileManDD.FileSchema("6001", "VBECS DATA INTEGRITY/CONVERSION STATISTICS", "^VBEC(6001,", List.copyOf(list));
  }

  private static void addFields_6002_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "2", "", List.of("P:PATIENT", "U:UNITS", "D:DONOR", "M:MISCELLANEOUS"), true));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME", "dateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROCESSED DATE", "processedDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("P:Pending Processing", "I:In Process", "S:Successfully Processed", "E:Error"), true));
    list.add(new FileManDD.FieldSpec("6", "WORKLOAD CODE", "workloadCode", "POINTER", "WKLD", "1", "64", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "WORKLOAD METHOD", "workloadMethod", "POINTER", "WKLD", "2", "64.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MULTIPLY FACTOR", "multiplyFactor", "NUMBER", "WKLD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DFN", "dfn", "POINTER", "WKLD", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USER ID", "userId", "POINTER", "WKLD", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ACCESSION NUMBER", "accessionNumber", "STRING", "WKLD", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TEST PERFORMED", "testPerformed", "POINTER", "WKLD", "7", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRODUCT CODE", "productCode", "STRING", "WKLD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ACCESSION AREA", "accessionArea", "POINTER", "WKLD", "9", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ERROR TEXT", "errorText", "STRING", "ERR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "UPDATE ERROR TEXT", "updateErrorText", "STRING", "UET", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "PCE ENCOUNTER", "pceEncounter", "STRING", "PCE", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6002_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_6002_01_0(list);
    return new FileManDD.FileSchema("6002.01", "VBECS WORKLOAD CAPTURE", "^VBEC(6002.01,", List.copyOf(list));
  }

  private static void addFields_6002_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DFN", "dfn", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDERING LOCATION", "orderingLocation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSFUSION LOCATION", "transfusionLocation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PHYSICIAN", "physician", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDERING PROVIDER", "orderingProvider", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRODUCT NAME", "productName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMPONENT ABBREVIATION", "componentAbbreviation", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NUMBER OF UNITS", "numberOfUnits", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE/TIME OF TRANSFUSION", "dateTimeOfTransfusion", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE/TIME OF RECORD", "dateTimeOfRecord", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VOLUME", "volume", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REACTION TYPE", "reactionType", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "UNIT MODIFICATION", "unitModification", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TRANSFUSION REACTION", "transfusionReaction", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_6002_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_6002_03_0(list);
    return new FileManDD.FileSchema("6002.03", "VBECS DSS EXTRACT", "^VBEC(6002.03,", List.copyOf(list));
  }

  private static void addFields_6002_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CHECKSUM", "checksum", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6002_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_6002_04_0(list);
    return new FileManDD.FileSchema("6002.04", "VBEC INTEGRITY", "^VBEC(6002.04,", List.copyOf(list));
  }

  private static void addFields_6003_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OPTION", "option", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6003() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_6003_0(list);
    return new FileManDD.FileSchema("6003", "VISTA BLOOD BANK RESTRICTED OPTIONS LIST", "^VBEC(6003,", List.copyOf(list));
  }

  private static void addFields_6005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE-IEN", "fileIen", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME ATTRIBUTE", "nameAttribute", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IDENTIFIER ATTRIBUTE", "identifierAttribute", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ANTIGEN/ANTIBODY IDENTFIER", "antigenAntibodyIdentfier", "SET_OF_CODES", "0", "4", "", List.of("AB:Antibody", "AN:Antigen"), false));
    list.add(new FileManDD.FieldSpec(".05", "STANDARD VBECS DATA", "standardVbecsData", "POINTER", "0", "5", "6007", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CHECKSUM", "checksum", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TIMESTAMP", "timestamp", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_6005_0(list);
    return new FileManDD.FileSchema("6005", "VBECS MATCHING TABLE", "^VBEC(6005,", List.copyOf(list));
  }

  private static void addFields_6007_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ATTRIBUTE NAME", "attributeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ATTRIBUTE KEY ", "attributeKey", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "GUID", "guid", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ANTIGEN/ANTIBODY IDENTIFER", "antigenAntibodyIdentifer", "SET_OF_CODES", "0", "4", "", List.of("AB:Antibody", "AN:Antigen"), false));
    list.add(new FileManDD.FieldSpec(".11", "VA FILEMAN FILE", "vaFilemanFile", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ADDRESS", "address", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CITY", "city", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "STATE", "state", "POINTER", "1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ZIP CODE", "zipCode", "STRING", "1", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6007() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_6007_0(list);
    return new FileManDD.FileSchema("6007", "STANDARD VBECS DATA", "^VBEC(6007,", List.copyOf(list));
  }

  private static void addFields_6009_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NUMBER", "fileNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRE-CONV. RESTRICTED ACCESS", "preConvRestrictedAccess", "SET_OF_CODES", "0", "2", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec(".03", "PST-CONV. RESTRICTED ACCESS", "pstConvRestrictedAccess", "SET_OF_CODES", "0", "3", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("100", "DATA DICTIONARY", "dataDictionary", "MULTIPLE", "DD", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6009() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_6009_0(list);
    return new FileManDD.FileSchema("6009", "VBECS FILE & FIELD LEVEL SECURITY", "^VBEC(6009,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6002.04) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String checksum,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6002.04",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (checksum != null && !checksum.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, checksum);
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
      return new State(id, "VBEC", 565, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("vbec-565-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("vbec-565-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("vbec-565-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VBEC565Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: VEJD | Name: VENDOR - DOCUMENT STORAGE SYS | ^DIC(9.4) IEN: 555 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 57 total ^DD fields) | Primary File: #19617 (^VEJD(19617,)
 *   Mapped RPCs: 147 | MUMPS Routines: 128
 */
@Component(id = "vista-vejd-555")
public class VEJD555Entity extends EventSourcedEntity<VEJD555Entity.State, VEJD555Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("19610.45:^VEJD(19610.45,", "19617:^VEJD(19617,", "19619:^VEJD(19619,", "19619.1:^VEJD(19619.1,", "19619.2:^VEJD(19619.2,", "19619.9:^VEJD(19619.9,", "19619.99:^VEJDTMP(");
  public static final List<String> MAPPED_RPCS = List.of("VEJD TPA GET KIDS STATUS", "VEJDWPB GET SCHED APPTS", "VEJDWPB GET VISITS/APPOINTMENT", "VEJDWPB GET SC CONDITIONS", "VEJDWPB ADD PROBLEM", "VEJDWPB UPDATE PROBLEM", "VEJDWPB GET VISITS ONLY", "VEJD DDR FINDER", "VEJD DDR GETS ENTRY DATA", "VEJD DDR LISTER", "VEJD DDR WP FILER", "VEJD DDR DELETE ENTRY", "VEJD DDR UPDATE FILE", "VEJD DDR FILER", "VEJD DDR UPDATE SUBFILE", "VEJDWPB USER/PAID DATA");
  public static final String PRIMARY_FILE_NUM = "19617";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 57;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("19610.45", buildSchema_19610_45());
    map.put("19617", buildSchema_19617());
    map.put("19619", buildSchema_19619());
    map.put("19619.1", buildSchema_19619_1());
    map.put("19619.2", buildSchema_19619_2());
    map.put("19619.9", buildSchema_19619_9());
    map.put("19619.99", buildSchema_19619_99());
    return Map.copyOf(map);
  }

  private static void addFields_19610_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FACILITY", "facility", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VISIT IDENTIFIER", "visitIdentifier", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EVENT", "event", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PACKAGE", "packageVal", "SET_OF_CODES", "0", "6", "", List.of("ACM:Audit Compliance Module", "CCM:Compliant Coding Module", "TRM:Tele-Care Record Manager", "DRM:Dental Record Manager", "CNT:Clinical Notes Template", "VRM:Voice Record Manager", "MHT:Mental Health Treatment", "DM:DocManager"), false));
    list.add(new FileManDD.FieldSpec(".07", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("D:ICD", "C:CPT", "A:AUDIT"), false));
    list.add(new FileManDD.FieldSpec(".08", "AUDIT FLAG", "auditFlag", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "RECORD STATUS", "recordStatus", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CODER", "coder", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DIVISION", "division", "STRING", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19610_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_19610_45_0(list);
    return new FileManDD.FileSchema("19610.45", "VEJD DATA WAREHOUSE LOG", "^VEJD(19610.45,", List.copyOf(list));
  }

  private static void addFields_19617_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "FAM-HIST PERSON", "famHistPerson", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "FAM-HIST DATE", "famHistDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "MED-HIST PERSON", "medHistPerson", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "MED-HIST DATE", "medHistDate", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "SOC-HIST PERSON", "socHistPerson", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "SOC-HIST DATE", "socHistDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "SURG-HIST PERSON", "surgHistPerson", "POINTER", "1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "SURG-HIST DATE", "surgHistDate", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FAMILY HISTORY", "familyHistory", "WORD_PROCESSING", "FAM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MEDICAL HISTORY", "medicalHistory", "WORD_PROCESSING", "MED", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SOCIAL HISTORY", "socialHistory", "WORD_PROCESSING", "SOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "SURGICAL HISTORY", "surgicalHistory", "WORD_PROCESSING", "SUR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19617() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_19617_0(list);
    return new FileManDD.FileSchema("19617", "VEJD PATIENT", "^VEJD(19617,", List.copyOf(list));
  }

  private static void addFields_19619_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUTHOR", "author", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TITLE", "title", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCATION", "location", "POINTER", "2", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORGINAL E&M CODE", "orginalEMCode", "POINTER", "2", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CHANGED E&M CODE", "changedEMCode", "POINTER", "2", "3", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIU NOTE", "tiuNote", "POINTER", "2", "4", "8925", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19619() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_19619_0(list);
    return new FileManDD.FileSchema("19619", "VEJD E&M CODE OVER-RIDE AUDIT", "^VEJD(19619,", List.copyOf(list));
  }

  private static void addFields_19619_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VISTA USER NAME", "vistaUserName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DNS USER NAME", "dnsUserName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NT USER NAME", "ntUserName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NT EMAIL", "ntEmail", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DEFAULT LOCATION", "defaultLocation", "POINTER", "2", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT PROVIDER TYPE", "defaultProviderType", "SET_OF_CODES", "2", "2", "", List.of("P:PRIMARY", "S:SECONDARY", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("6", "VOICE SERVER REVIEWER", "voiceServerReviewer", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VOICE SERVER LINE TOTAL", "voiceServerLineTotal", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PCEMD CPT/DX LINKAGE EDIT", "pcemdCptDxLinkageEdit", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "PCEMD SEQUENCING EDIT", "pcemdSequencingEdit", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "PCEMD REPORT VIEWER", "pcemdReportViewer", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "APPLICATION INFO", "applicationInfo", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CCM MRU PATIENTS", "ccmMruPatients", "STRING", "4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19619_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_19619_1_0(list);
    return new FileManDD.FileSchema("19619.1", "VEJD SYSTEM USERS", "^VEJD(19619.1,", List.copyOf(list));
  }

  private static void addFields_19619_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LEVEL 1 CODE", "level1Code", "POINTER", "0", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LEVEL 2 CODE", "level2Code", "POINTER", "0", "3", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LEVEL 3 CODE", "level3Code", "POINTER", "0", "4", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LEVEL 4 CODE", "level4Code", "POINTER", "0", "5", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LEVEL 5 CODE", "level5Code", "POINTER", "0", "6", "81", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19619_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_19619_2_0(list);
    return new FileManDD.FileSchema("19619.2", "VEJD E&M CODES", "^VEJD(19619.2,", List.copyOf(list));
  }

  private static void addFields_19619_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION NAME", "applicationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USAGE COUNT", "usageCount", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST USER", "lastUser", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LAST DATE PURGED", "lastDatePurged", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19619_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_19619_9_0(list);
    return new FileManDD.FileSchema("19619.9", "VEJD APPLICATION USAGE", "^VEJD(19619.9,", List.copyOf(list));
  }

  private static void addFields_19619_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTERNAL NUMBER", "internalNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19619_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19619_99_0(list);
    return new FileManDD.FileSchema("19619.99", "VEJD TEMP RPC ARRAYS", "^VEJDTMP(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(19617) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String famHistPerson,
      String famHistDate,
      String medHistPerson,
      String medHistDate,
      String socHistPerson,
      String socHistDate,
      String surgHistPerson,
      String surgHistDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "19617",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (famHistPerson != null && !famHistPerson.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, famHistPerson);
      if (famHistDate != null && !famHistDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, famHistDate);
      if (medHistPerson != null && !medHistPerson.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, medHistPerson);
      if (medHistDate != null && !medHistDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, medHistDate);
      if (socHistPerson != null && !socHistPerson.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, socHistPerson);
      if (socHistDate != null && !socHistDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, socHistDate);
      if (surgHistPerson != null && !surgHistPerson.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, surgHistPerson);
      if (surgHistDate != null && !surgHistDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, surgHistDate);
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
      return new State(id, "VEJD", 555, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("vejd-555-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("vejd-555-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("vejd-555-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VEJD555Entity(EventSourcedEntityContext context) {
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

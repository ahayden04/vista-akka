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
 *   Prefix: GMTS | Name: HEALTH SUMMARY | ^DIC(9.4) IEN: 160 | Wave: 2
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 36 total ^DD fields) | Primary File: #142 (^GMT(142,)
 *   Mapped RPCs: 0 | MUMPS Routines: 294
 */
@Component(id = "vista-gmts-160")
public class GMTS160Entity extends EventSourcedEntity<GMTS160Entity.State, GMTS160Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("142:^GMT(142,", "142.1:^GMT(142.1,", "142.99:^GMT(142.99,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "142";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 36;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("142", buildSchema_142());
    map.put("142.1", buildSchema_142_1());
    map.put("142.99", buildSchema_142_99());
    return Map.copyOf(map);
  }

  private static void addFields_142_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TITLE", "title", "STRING", "T", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LOCK", "lock", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OWNER", "owner", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESTRICT DELETION", "restrictDeletion", "SET_OF_CODES", "0", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "SUPPRESS COMP WITHOUT DATA", "suppressCompWithoutData", "SET_OF_CODES", "0", "5", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".09", "NATIONALLY EXPORTED TYPE", "nationallyExportedType", "SET_OF_CODES", "VA", "1", "", List.of("1:Nationally Exported, Site Editable", "2:Nationally Exported, Uneditable"), false));
    list.add(new FileManDD.FieldSpec("1", "STRUCTURE", "structure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LOCATION(S) USING THE SUMMARY", "locationSUsingTheSummary", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SUPPRESS SENSITIVE PRINT DATA", "suppressSensitivePrintData", "SET_OF_CODES", "2", "1", "", List.of("0:9 DIGIT SSN", "1:4 DIGIT SSN", "2:NO SSN"), false));
  }

  private static FileManDD.FileSchema buildSchema_142() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_142_0(list);
    return new FileManDD.FileSchema("142", "HEALTH SUMMARY TYPE", "^GMT(142,", List.copyOf(list));
  }

  private static void addFields_142_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT ROUTINE", "printRoutine", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "EXTERNAL/EXTRACT ROUTINE", "externalExtractRoutine", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TIME LIMITS APPLICABLE", "timeLimitsApplicable", "SET_OF_CODES", "0", "3", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DESCRIPTION", "description", "WORD_PROCESSING", "3.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAXIMUM OCCURRENCES APPLICABLE", "maximumOccurrencesApplicable", "SET_OF_CODES", "0", "5", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("5", "DISABLE FLAG", "disableFlag", "SET_OF_CODES", "0", "6", "", List.of("T:temporary", "P:permanent"), false));
    list.add(new FileManDD.FieldSpec("6", "LOCK", "lock", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SELECTION FILE", "selectionFile", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OUT OF ORDER MESSAGE", "outOfOrderMessage", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT HEADER NAME", "defaultHeaderName", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HOSPITAL LOCATION APPLICABLE", "hospitalLocationApplicable", "SET_OF_CODES", "0", "10", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("11", "ICD TEXT APPLICABLE", "icdTextApplicable", "SET_OF_CODES", "0", "11", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER NARRATIVE APPLICABLE", "providerNarrativeApplicable", "SET_OF_CODES", "0", "12", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("13", "PREFIX", "prefix", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CPT MODIFIER APPLICABLE", "cptModifierApplicable", "SET_OF_CODES", "0", "14", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_142_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_142_1_0(list);
    return new FileManDD.FileSchema("142.1", "HEALTH SUMMARY COMPONENT", "^GMT(142.1,", List.copyOf(list));
  }

  private static void addFields_142_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROMPT FOR ACTION PROFILE", "promptForActionProfile", "SET_OF_CODES", "0", "2", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".03", "INCLUDE COMMENTS FOR LABS", "includeCommentsForLabs", "SET_OF_CODES", "0", "3", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".04", "SPOOL DEVICE", "spoolDevice", "POINTER", "0", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INCLUDE BAR CODES ON ACT PROF", "includeBarCodesOnActProf", "SET_OF_CODES", "0", "5", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".06", "ERROR MESSAGE RECIPIENT", "errorMessageRecipient", "POINTER", "0", "6", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SHORT HS BY LOC COVERS", "shortHsByLocCovers", "SET_OF_CODES", "0", "7", "", List.of("N:No", "Y:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_142_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_142_99_0(list);
    return new FileManDD.FileSchema("142.99", "HEALTH SUMMARY PARAMETERS", "^GMT(142.99,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(142) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String lock,
      String owner,
      String restrictDeletion,
      String suppressCompWithoutData,
      String title,
      String nationallyExportedType,
      String timestamp,
      String suppressSensitivePrintData,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "142",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("T", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VA", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("99", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (lock != null && !lock.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, lock);
      if (owner != null && !owner.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, owner);
      if (restrictDeletion != null && !restrictDeletion.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, restrictDeletion);
      if (suppressCompWithoutData != null && !suppressCompWithoutData.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, suppressCompWithoutData);
      if (title != null && !title.isEmpty()) byNode.computeIfAbsent("T", k -> new LinkedHashMap<>()).put(1, title);
      if (nationallyExportedType != null && !nationallyExportedType.isEmpty()) byNode.computeIfAbsent("VA", k -> new LinkedHashMap<>()).put(1, nationallyExportedType);
      if (timestamp != null && !timestamp.isEmpty()) byNode.computeIfAbsent("99", k -> new LinkedHashMap<>()).put(1, timestamp);
      if (suppressSensitivePrintData != null && !suppressSensitivePrintData.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, suppressSensitivePrintData);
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
      return new State(id, "GMTS", 160, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmts-160-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmts-160-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmts-160-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMTS160Entity(EventSourcedEntityContext context) {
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

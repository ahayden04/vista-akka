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
 *   Prefix: DIPK | Name: DIPK (PACKAGE FILE INIT) | ^DIC(9.4) IEN: 185 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 31 total ^DD fields) | Primary File: #9.4 (^DIC(9.4,)
 *   Mapped RPCs: 0 | MUMPS Routines: 18
 */
@Component(id = "vista-dipk-185")
public class DIPK185Entity extends EventSourcedEntity<DIPK185Entity.State, DIPK185Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("9.4:^DIC(9.4,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "9.4";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 31;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("9.4", buildSchema_9_4());
    return Map.copyOf(map);
  }

  private static void addFields_9_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREFIX", "prefix", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FILE", "file", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRINT TEMPLATE", "printTemplate", "MULTIPLE", "DIPT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INPUT TEMPLATE", "inputTemplate", "MULTIPLE", "DIE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SORT TEMPLATE", "sortTemplate", "MULTIPLE", "DIBT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "SCREEN TEMPLATE (FORM)", "screenTemplateForm", "MULTIPLE", "DIST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "*MENU", "menu", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEVELOPER (PERSON/SITE)", "developerPersonSite", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.6", "*LOWEST FILE NUMBER", "lowestFileNumber", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*HIGHEST FILE NUMBER", "highestFileNumber", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "DEVELOPMENT ISC", "developmentIsc", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.3", "CLASS", "classVal", "SET_OF_CODES", "7", "3", "", List.of("I:National", "II:Inactive", "III:Local"), false));
    list.add(new FileManDD.FieldSpec("13", "CURRENT VERSION", "currentVersion", "STRING", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADDITIONAL PREFIXES", "additionalPrefixes", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AFFECTS RECORD MERGE", "affectsRecordMerge", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "VERSION", "version", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "ENVIRONMENT CHECK ROUTINE", "environmentCheckRoutine", "STRING", "PRE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913.5", "ENVIRONMENT CHECK DONE DATE", "environmentCheckDoneDate", "DATE_FM", "PRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "POST-INITIALIZATION ROUTINE", "postInitializationRoutine", "STRING", "INIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914.5", "POST-INIT COMPLETION DATE", "postInitCompletionDate", "DATE_FM", "INIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "PRE-INIT AFTER USER COMMIT", "preInitAfterUserCommit", "STRING", "INI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916.5", "PRE-INIT COMPLETION DATE", "preInitCompletionDate", "DATE_FM", "INI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "EXCLUDED NAME SPACE", "excludedNameSpace", "MULTIPLE", "EX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1938", "MAIL GROUP", "mailGroup", "POINTER", "MG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1944", "*BULLETINS", "bulletins", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1945", "*SECURITY KEYS", "securityKeys", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1946", "*OPTIONS", "options", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15007", "SYNONYM", "synonym", "MULTIPLE", "15007", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_9_4_0(list);
    return new FileManDD.FileSchema("9.4", "PACKAGE", "^DIC(9.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(9.4) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String prefix,
      String shortDescription,
      String developerPersonSite,
      Double lowestFileNumber,
      Double highestFileNumber,
      String developmentIsc,
      String classVal,
      String currentVersion,
      String environmentCheckRoutine,
      String environmentCheckDoneDate,
      String postInitializationRoutine,
      String postInitCompletionDate,
      String preInitAfterUserCommit,
      String preInitCompletionDate,
      String mailGroup,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "9.4",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("DEV", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("11", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("11", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("7", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VERSION", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PRE", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PRE", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("INIT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("INIT", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("INI", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("INI", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("MG", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (prefix != null && !prefix.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, prefix);
      if (shortDescription != null && !shortDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, shortDescription);
      if (developerPersonSite != null && !developerPersonSite.isEmpty()) byNode.computeIfAbsent("DEV", k -> new LinkedHashMap<>()).put(1, developerPersonSite);
      if (lowestFileNumber != null) byNode.computeIfAbsent("11", k -> new LinkedHashMap<>()).put(1, String.valueOf(lowestFileNumber));
      if (highestFileNumber != null) byNode.computeIfAbsent("11", k -> new LinkedHashMap<>()).put(2, String.valueOf(highestFileNumber));
      if (developmentIsc != null && !developmentIsc.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, developmentIsc);
      if (classVal != null && !classVal.isEmpty()) byNode.computeIfAbsent("7", k -> new LinkedHashMap<>()).put(3, classVal);
      if (currentVersion != null && !currentVersion.isEmpty()) byNode.computeIfAbsent("VERSION", k -> new LinkedHashMap<>()).put(1, currentVersion);
      if (environmentCheckRoutine != null && !environmentCheckRoutine.isEmpty()) byNode.computeIfAbsent("PRE", k -> new LinkedHashMap<>()).put(1, environmentCheckRoutine);
      if (environmentCheckDoneDate != null && !environmentCheckDoneDate.isEmpty()) byNode.computeIfAbsent("PRE", k -> new LinkedHashMap<>()).put(2, environmentCheckDoneDate);
      if (postInitializationRoutine != null && !postInitializationRoutine.isEmpty()) byNode.computeIfAbsent("INIT", k -> new LinkedHashMap<>()).put(1, postInitializationRoutine);
      if (postInitCompletionDate != null && !postInitCompletionDate.isEmpty()) byNode.computeIfAbsent("INIT", k -> new LinkedHashMap<>()).put(2, postInitCompletionDate);
      if (preInitAfterUserCommit != null && !preInitAfterUserCommit.isEmpty()) byNode.computeIfAbsent("INI", k -> new LinkedHashMap<>()).put(1, preInitAfterUserCommit);
      if (preInitCompletionDate != null && !preInitCompletionDate.isEmpty()) byNode.computeIfAbsent("INI", k -> new LinkedHashMap<>()).put(2, preInitCompletionDate);
      if (mailGroup != null && !mailGroup.isEmpty()) byNode.computeIfAbsent("MG", k -> new LinkedHashMap<>()).put(1, mailGroup);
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
      return new State(id, "DIPK", 185, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dipk-185-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dipk-185-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dipk-185-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DIPK185Entity(EventSourcedEntityContext context) {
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

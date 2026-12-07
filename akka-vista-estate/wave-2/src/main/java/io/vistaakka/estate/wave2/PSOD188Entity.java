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
 *   Prefix: PSOD | Name: DUE ENHANCEMENT PATCH | ^DIC(9.4) IEN: 188 | Wave: 2
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 29 total ^DD fields) | Primary File: #50.0732 (^PS(50.0732,)
 *   Mapped RPCs: 0 | MUMPS Routines: 70
 */
@Component(id = "vista-psod-188")
public class PSOD188Entity extends EventSourcedEntity<PSOD188Entity.State, PSOD188Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("50.073:^PS(50.073,", "50.0731:^PS(50.0731,", "50.0732:^PS(50.0732,", "50.0733:^PS(50.0733,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "50.0732";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 29;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50.073", buildSchema_50_073());
    map.put("50.0731", buildSchema_50_0731());
    map.put("50.0732", buildSchema_50_0732());
    map.put("50.0733", buildSchema_50_0733());
    return Map.copyOf(map);
  }

  private static void addFields_50_073_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE FOR PROFILES", "activeForProfiles", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE STUDY", "activeStudy", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "LOCKED", "locked", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "NARRATIVE", "narrative", "WORD_PROCESSING", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DIVISION/SITE", "divisionSite", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG", "drug", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "QUESTION", "question", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_073() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_50_073_0(list);
    return new FileManDD.FileSchema("50.073", "DUE QUESTIONNAIRE", "^PS(50.073,", List.copyOf(list));
  }

  private static void addFields_50_0731_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTIONNAIRE", "questionnaire", "POINTER", "0", "2", "50.073", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG", "drug", "POINTER", "0", "3", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RX #", "rx", "POINTER", "0", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CREATED BY", "createdBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PATIENT", "patient", "POINTER", "0", "8", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SECTION", "section", "POINTER", "0", "9", "50.0733", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SITE/DIVISION", "siteDivision", "POINTER", "0", "11", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "QUESTION", "question", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0731() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_50_0731_0(list);
    return new FileManDD.FileSchema("50.0731", "DUE ANSWER SHEET", "^PS(50.0731,", List.copyOf(list));
  }

  private static void addFields_50_0732_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF ANSWER REQUIRED", "typeOfAnswerRequired", "SET_OF_CODES", "0", "2", "", List.of("1:YES/NO/UNKNOWN", "2:FREE TEXT", "3:NUMERIC"), false));
    list.add(new FileManDD.FieldSpec("2", "LOWER LIMIT FOR NUMERICS", "lowerLimitForNumerics", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UPPER LIMIT FOR NUMERICS", "upperLimitForNumerics", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FRACTIONAL DIGITS", "fractionalDigits", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FREE TEXT LENGTH", "freeTextLength", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCKED", "locked", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0732() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_50_0732_0(list);
    return new FileManDD.FileSchema("50.0732", "DUE QUESTION", "^PS(50.0732,", List.copyOf(list));
  }

  private static void addFields_50_0733_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PROVIDER", "provider", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0733() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_0733_0(list);
    return new FileManDD.FileSchema("50.0733", "DUE SECTION", "^PS(50.0733,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(50.0732) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String text,
      String typeOfAnswerRequired,
      Double lowerLimitForNumerics,
      Double upperLimitForNumerics,
      Double fractionalDigits,
      Double freeTextLength,
      String locked,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "50.0732",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (text != null && !text.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, text);
      if (typeOfAnswerRequired != null && !typeOfAnswerRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, typeOfAnswerRequired);
      if (lowerLimitForNumerics != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(lowerLimitForNumerics));
      if (upperLimitForNumerics != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(upperLimitForNumerics));
      if (fractionalDigits != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(fractionalDigits));
      if (freeTextLength != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(freeTextLength));
      if (locked != null && !locked.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, locked);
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
      return new State(id, "PSOD", 188, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psod-188-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psod-188-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psod-188-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOD188Entity(EventSourcedEntityContext context) {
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

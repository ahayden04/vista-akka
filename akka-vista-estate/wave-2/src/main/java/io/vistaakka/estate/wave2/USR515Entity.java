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
 *   Prefix: USR | Name: AUTHORIZATION/SUBSCRIPTION | ^DIC(9.4) IEN: 515 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 43 total ^DD fields) | Primary File: #8930.3 (^USR(8930.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 36
 */
@Component(id = "vista-usr-515")
public class USR515Entity extends EventSourcedEntity<USR515Entity.State, USR515Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("8930:^USR(8930,", "8930.1:^USR(8930.1,", "8930.2:^USR(8930.2,", "8930.3:^USR(8930.3,", "8930.4:^USR(8930.4,", "8930.6:^USR(8930.6,", "8930.8:^USR(8930.8,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "8930.3";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 43;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8930", buildSchema_8930());
    map.put("8930.1", buildSchema_8930_1());
    map.put("8930.2", buildSchema_8930_2());
    map.put("8930.3", buildSchema_8930_3());
    map.put("8930.4", buildSchema_8930_4());
    map.put("8930.6", buildSchema_8930_6());
    map.put("8930.8", buildSchema_8930_8());
    return Map.copyOf(map);
  }

  private static void addFields_8930_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("1:Active", "0:Inactive"), true));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY NAME", "displayName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PERSON CLASS", "personClass", "POINTER", "0", "5", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCLASS", "subclass", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OK TO DISTRIBUTE", "okToDistribute", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_8930() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_8930_0(list);
    return new FileManDD.FileSchema("8930", "USR CLASS", "^USR(8930,", List.copyOf(list));
  }

  private static void addFields_8930_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT DEFINITION", "documentDefinition", "POINTER", "0", "1", "8925.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "POINTER", "0", "2", "8930.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ACTION", "action", "POINTER", "0", "3", "8930.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "USER CLASS", "userClass", "POINTER", "0", "4", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AND FLAG", "andFlag", "SET_OF_CODES", "0", "5", "", List.of("&:AND", "!:OR"), false));
    list.add(new FileManDD.FieldSpec(".06", "USER ROLE", "userRole", "POINTER", "0", "6", "8930.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PREREQUISITE ACTION", "prerequisiteAction", "STRING", "PRE", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONSEQUENCE", "consequence", "STRING", "POST", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_8930_1_0(list);
    return new FileManDD.FileSchema("8930.1", "USR AUTHORIZATION/SUBSCRIPTION", "^USR(8930.1,", List.copyOf(list));
  }

  private static void addFields_8930_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER ROLE", "userRole", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8930_2_0(list);
    return new FileManDD.FileSchema("8930.2", "USR ROLE", "^USR(8930.2,", List.copyOf(list));
  }

  private static void addFields_8930_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEMBER", "member", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER CLASS", "userClass", "POINTER", "0", "2", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8930_3_0(list);
    return new FileManDD.FileSchema("8930.3", "USR CLASS MEMBERSHIP", "^USR(8930.3,", List.copyOf(list));
  }

  private static void addFields_8930_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEARCH CATEGORY", "searchCategory", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SELECTION FILE", "selectionFile", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CROSS-REFERENCE", "crossReference", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8930_4_0(list);
    return new FileManDD.FileSchema("8930.4", "USR SEARCH CATEGORIES", "^USR(8930.4,", List.copyOf(list));
  }

  private static void addFields_8930_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SYMBOL", "symbol", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SEQUENCE", "sequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "APPLIES TO", "appliesTo", "SET_OF_CODES", "0", "4", "", List.of("DOCMT:document", "DEFN:document definition"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8930_6_0(list);
    return new FileManDD.FileSchema("8930.6", "USR RECORD STATUS", "^USR(8930.6,", List.copyOf(list));
  }

  private static void addFields_8930_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT TYPE", "eventType", "SET_OF_CODES", "0", "2", "", List.of("A:authorization", "S:subscription"), false));
    list.add(new FileManDD.FieldSpec(".03", "APPLIES TO", "appliesTo", "SET_OF_CODES", "0", "3", "", List.of("DOC:document", "DEF:definition"), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED PROTOCOL", "associatedProtocol", "POINTER", "0", "4", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER VERB", "userVerb", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DOCUMENT VERB", "documentVerb", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USER VERB MODIFIER", "userVerbModifier", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "IDENTIFYING PHRASE", "identifyingPhrase", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "IMPLIED EVENT", "impliedEvent", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8930_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_8930_8_0(list);
    return new FileManDD.FileSchema("8930.8", "USR ACTION", "^USR(8930.8,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(8930.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String member,
      String userClass,
      String effectiveDate,
      String expirationDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8930.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (member != null && !member.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, member);
      if (userClass != null && !userClass.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, userClass);
      if (effectiveDate != null && !effectiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, effectiveDate);
      if (expirationDate != null && !expirationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, expirationDate);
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
      return new State(id, "USR", 515, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("usr-515-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("usr-515-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("usr-515-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public USR515Entity(EventSourcedEntityContext context) {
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

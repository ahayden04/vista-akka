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
 *   Prefix: GMAA | Name: Allergy Tracking System | ^DIC(9.4) IEN: 422 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 34 total ^DD fields) | Primary File: #120.82 (^GMRD(120.82,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-gmaa-422")
public class GMAA422Entity extends EventSourcedEntity<GMAA422Entity.State, GMAA422Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("120.8:^GMR(120.8,", "120.82:^GMRD(120.82,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "120.82";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 34;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("120.8", buildSchema_120_8());
    map.put("120.82", buildSchema_120_82());
    return Map.copyOf(map);
  }

  private static void addFields_120_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REACTANT", "reactant", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GMR ALLERGY", "gmrAllergy", "POINTER", "0", "3", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG INGREDIENTS", "drugIngredients", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DRUG CLASSES", "drugClasses", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "ALLERGY TYPE", "allergyType", "STRING", "0", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ORIGINATION DATE/TIME", "originationDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ORIGINATOR", "originator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "OBSERVED/HISTORICAL", "observedHistorical", "SET_OF_CODES", "0", "6", "", List.of("o:OBSERVED", "h:HISTORICAL"), true));
    list.add(new FileManDD.FieldSpec("7", "*REPORTABLE", "reportable", "SET_OF_CODES", "0", "21", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "HISTORICAL SEVERITY", "historicalSeverity", "SET_OF_CODES", "0", "8", "", List.of("1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("9", "HISTORICAL DATE/TIME OF EVENT", "historicalDateTimeOfEvent", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REACTIONS", "reactions", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CHART MARKED", "chartMarked", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ID BAND MARKED", "idBandMarked", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ORIGINATOR SIGN OFF", "originatorSignOff", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "MECHANISM", "mechanism", "SET_OF_CODES", "0", "14", "", List.of("A:ALLERGY", "P:PHARMACOLOGIC", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec("19", "VERIFIED", "verified", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "VERIFICATION DATE/TIME", "verificationDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VERIFIER", "verifier", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ENTERED IN ERROR", "enteredInError", "SET_OF_CODES", "ER", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("23", "DATE/TIME ENTERED IN ERROR", "dateTimeEnteredInError", "DATE_FM", "ER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "USER ENTERING IN ERROR", "userEnteringInError", "POINTER", "ER", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COMMENTS", "comments", "MULTIPLE", "26", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_120_8_0(list);
    return new FileManDD.FileSchema("120.8", "PATIENT ALLERGIES", "^GMR(120.8,", List.copyOf(list));
  }

  private static void addFields_120_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ALLERGY TYPE", "allergyType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NATIONAL ALLERGY", "nationalAllergy", "SET_OF_CODES", "0", "3", "", List.of("1:NATIONAL ALLERGY"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DRUG INGREDIENTS", "drugIngredients", "MULTIPLE", "ING", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA DRUG CLASSES", "vaDrugClasses", "MULTIPLE", "CLASS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CODING SYSTEM", "codingSystem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_120_82_0(list);
    return new FileManDD.FileSchema("120.82", "GMR ALLERGIES", "^GMRD(120.82,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(120.82) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String allergyType,
      String nationalAllergy,
      String masterEntryForVuid,
      String vuid,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "120.82",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (allergyType != null && !allergyType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, allergyType);
      if (nationalAllergy != null && !nationalAllergy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, nationalAllergy);
      if (masterEntryForVuid != null && !masterEntryForVuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(2, masterEntryForVuid);
      if (vuid != null && !vuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(1, vuid);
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
      return new State(id, "GMAA", 422, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmaa-422-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmaa-422-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmaa-422-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMAA422Entity(EventSourcedEntityContext context) {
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

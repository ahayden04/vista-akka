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
 *   Prefix: DENB | Name: DENB | ^DIC(9.4) IEN: 381 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 55 total ^DD fields) | Primary File: #221 (^DENT(221,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-denb-381")
public class DENB381Entity extends EventSourcedEntity<DENB381Entity.State, DENB381Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("221:^DENT(221,", "226:^DENT(226,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "221";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 55;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("221", buildSchema_221());
    map.put("226", buildSchema_226());
    return Map.copyOf(map);
  }

  private static void addFields_221_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "40", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".4", "PROVIDER NUMBER", "providerNumber", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "DENTAL PROVIDER", "dentalProvider", "POINTER", "0", "3", "220.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SSN", "ssn", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DENTAL PATIENT", "dentalPatient", "STRING", "0", "39", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT (POINTER)", "patientPointer", "POINTER", "0", "4", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "PATIENT CATEGORY", "patientCategory", "POINTER", "0", "19", "220.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "BED SECTION", "bedSection", "POINTER", "0", "6", "220.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SCREENING/COMPLETE EXAM", "screeningCompleteExam", "SET_OF_CODES", "0", "7", "", List.of("S:SCREENING", "C:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("6.2", "INTERDISCIPLINARY CONSULT", "interdisciplinaryConsult", "SET_OF_CODES", "0", "42", "", List.of("1:INTERDISC. CONSULT"), false));
    list.add(new FileManDD.FieldSpec("6.4", "EVALUATION", "evaluation", "SET_OF_CODES", "0", "43", "", List.of("1:EVALUATION"), false));
    list.add(new FileManDD.FieldSpec("6.6", "PRE AUTH/2ND OPINION EXAM", "preAuth2ndOpinionExam", "SET_OF_CODES", "0", "44", "", List.of("2:PRE-AUTH/2ND OPINION"), false));
    list.add(new FileManDD.FieldSpec("6.7", "SPOT CHECK EXAM", "spotCheckExam", "SET_OF_CODES", "0", "27", "", List.of("1:STAFF", "3:FEE"), false));
    list.add(new FileManDD.FieldSpec("6.8", "SPOT CHECK DISCREPANCY #", "spotCheckDiscrepancy", "NUMBER", "0", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ADMIN PROCEDURE", "adminProcedure", "SET_OF_CODES", "0", "8", "", List.of("1:ADMIN PROCEDURE"), false));
    list.add(new FileManDD.FieldSpec("7.1", "COMPLETIONS/TERMINATIONS", "completionsTerminations", "SET_OF_CODES", "0", "41", "", List.of("2:COMPLETION", "3:TERMINATION"), false));
    list.add(new FileManDD.FieldSpec("8", "X-RAYS EXTRAORAL #", "xRaysExtraoral", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "X-RAYS INTRAORAL #", "xRaysIntraoral", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROPHY NATURAL DENTITION", "prophyNaturalDentition", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "PROPHY DENTURE", "prophyDenture", "SET_OF_CODES", "0", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "NEOPLASM CONFIRMED MALIGNANT #", "neoplasmConfirmedMalignant", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NEOPLASM REMOVED #", "neoplasmRemoved", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BIOPSY/SMEAR #", "biopsySmear", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FRACTURE #", "fracture", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "OTHER SIGNIF. SURG. (CTV) ", "otherSignifSurgCtv", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SURFACES RESTORED #", "surfacesRestored", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ROOT CANAL THERAPY #", "rootCanalTherapy", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PERIODONTAL QUADS (SURGICAL) #", "periodontalQuadsSurgical", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PERIO QUADS (ROOT PLANE) #", "perioQuadsRootPlane", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PATIENT ED. (CTV)", "patientEdCtv", "SET_OF_CODES", "0", "26", "", List.of("0:NONE", "3:INDIVIDUAL", "4:GROUP"), false));
    list.add(new FileManDD.FieldSpec("27", "INDIVIDUAL CROWNS #", "individualCrowns", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "POST & CORES #", "postCores", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "FIXED PARTIALS (ABUT) #", "fixedPartialsAbut", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FIXED PARTIALS (PONT ONLY) # ", "fixedPartialsPontOnly", "NUMBER", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "REMOVABLE PARTIALS #", "removablePartials", "NUMBER", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "COMPLETE DENTURES #", "completeDentures", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PROSTHETIC REPAIR #", "prostheticRepair", "NUMBER", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SPLINTS & SPEC. PROCS. (CTV) ", "splintsSpecProcsCtv", "NUMBER", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "EXTRACTIONS #", "extractions", "NUMBER", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "SURGICAL EXTRACTIONS #", "surgicalExtractions", "NUMBER", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "OTHER SIGNIFICANT TREAT (CTV)", "otherSignificantTreatCtv", "NUMBER", "0", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "OPERATING ROOM", "operatingRoom", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("39", "FACTOR (NOT USED)", "factorNotUsed", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "5", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_221() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_221_0(list);
    return new FileManDD.FileSchema("221", "DENTAL TREATMENT (AMIS)", "^DENT(221,", List.copyOf(list));
  }

  private static void addFields_226_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DENTAL PROVIDER", "dentalProvider", "POINTER", "0", "6", "220.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".4", "PROVIDER NUMBER", "providerNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "NON CLINICAL TIME CATEGORY", "nonClinicalTimeCategory", "SET_OF_CODES", "0", "4", "", List.of("A:ADMIN", "R:RESEARCH", "F:FEE BASIS", "E:EDUC & TRAIN"), true));
    list.add(new FileManDD.FieldSpec(".9", "TIME SPENT", "timeSpent", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_226() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_226_0(list);
    return new FileManDD.FileSchema("226", "DENTAL NON CLINICAL TIME", "^DENT(226,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(221) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String date,
      String ssn,
      String dentalProvider,
      String patientPointer,
      String changeDelete,
      String bedSection,
      String screeningCompleteExam,
      String adminProcedure,
      Double xRaysExtraoral,
      String providerNumber,
      Double xRaysIntraoral,
      String prophyNaturalDentition,
      String prophyDenture,
      String operatingRoom,
      Double neoplasmConfirmedMalignant,
      Double neoplasmRemoved,
      Double biopsySmear,
      Double fracture,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "221",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, date);
      if (ssn != null && !ssn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, ssn);
      if (dentalProvider != null && !dentalProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, dentalProvider);
      if (patientPointer != null && !patientPointer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, patientPointer);
      if (changeDelete != null && !changeDelete.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, changeDelete);
      if (bedSection != null && !bedSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, bedSection);
      if (screeningCompleteExam != null && !screeningCompleteExam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, screeningCompleteExam);
      if (adminProcedure != null && !adminProcedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, adminProcedure);
      if (xRaysExtraoral != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(xRaysExtraoral));
      if (providerNumber != null && !providerNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, providerNumber);
      if (xRaysIntraoral != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(xRaysIntraoral));
      if (prophyNaturalDentition != null && !prophyNaturalDentition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, prophyNaturalDentition);
      if (prophyDenture != null && !prophyDenture.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, prophyDenture);
      if (operatingRoom != null && !operatingRoom.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, operatingRoom);
      if (neoplasmConfirmedMalignant != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(neoplasmConfirmedMalignant));
      if (neoplasmRemoved != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, String.valueOf(neoplasmRemoved));
      if (biopsySmear != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(biopsySmear));
      if (fracture != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(fracture));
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
      return new State(id, "DENB", 381, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("denb-381-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("denb-381-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("denb-381-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DENB381Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: MCXX | Name: MCXX | ^DIC(9.4) IEN: 443 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 65 total ^DD fields) | Primary File: #700 (^MCAR(700,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-mcxx-443")
public class MCXX443Entity extends EventSourcedEntity<MCXX443Entity.State, MCXX443Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("700:^MCAR(700,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "700";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 65;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("700", buildSchema_700());
    return Map.copyOf(map);
  }

  private static void addFields_700_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HEIGHT (CM)", "heightCm", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HEIGHT (INCHES.TENTHS)", "heightInchesTenths", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGHT (POUNDS.TENTHS)", "weightPoundsTenths", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WEIGHT (KG)", "weightKg", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BAROMETRIC PRESSURE", "barometricPressure", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "ROOM TEMPERATURE (CENTIGRADE)", "roomTemperatureCentigrade", "NUMBER", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SMOKER", "smoker", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("8", "CURRENT BRONCHODILATOR", "currentBronchodilator", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "WARD/CLINIC", "wardClinic", "POINTER", "0", "10", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REFERRING PHYSICIAN", "referringPhysician", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CONSULT DX", "consultDx", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VOLUME STUDY", "volumeStudy", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "FLOWS STUDY", "flowsStudy", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DLCO-SB", "dlcoSb", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BLOOD GAS", "bloodGas", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INTERPRETATION BY", "interpretationBy", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "COMP. GEN. VOLUME INTERP.", "compGenVolumeInterp", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "VOLUME INTERPRETATION", "volumeInterpretation", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "COMP. GEN. FLOWS INTERP.", "compGenFlowsInterp", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "FLOWS INTERPRETATION", "flowsInterpretation", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "COMP. FLOW VOL. LOOP INTERP.", "compFlowVolLoopInterp", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "FLOW VOLUME LOOP INTERP.", "flowVolumeLoopInterp", "WORD_PROCESSING", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COMP. GEN. DIFFUSION INTERP.", "compGenDiffusionInterp", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.5", "DIFFUSION INTERPRETATION", "diffusionInterpretation", "WORD_PROCESSING", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "COMP. GEN. ABG INTERP.", "compGenAbgInterp", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PREDICTED VALUE FORMULAS USED", "predictedValueFormulasUsed", "POINTER", "PV", "1", "700.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "IMPRESSION", "impression", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COMMENTS AND RECOMMENDATIONS", "commentsAndRecommendations", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "REVIEWED BY", "reviewedBy", "POINTER", "17", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SPECIAL STUDY", "specialStudy", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "COMP. GENERATED INTERPRETATION", "compGeneratedInterpretation", "MULTIPLE", "24", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.5", "FREE TEXT INTERPRETATION", "freeTextInterpretation", "WORD_PROCESSING", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "TECHNICIAN", "technician", "POINTER", "0", "13", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("35", "FLOW STUDY MACHINE", "flowStudyMachine", "SET_OF_CODES", "17", "2", "", List.of("F:FLOW TURBINE", "P:PNEUMOTACH", "A:ANEMOMETER", "DS:DRY WATER SEAL", "WS:WATER SEAL", "W:WEDGE"), false));
    list.add(new FileManDD.FieldSpec("37", "DIFFUSING CAPACITY METHOD", "diffusingCapacityMethod", "SET_OF_CODES", "17", "4", "", List.of("1:SINGLE BREATH", "2:STEADY STATE"), false));
    list.add(new FileManDD.FieldSpec("38", "USE RACE CORRECTIONS", "useRaceCorrections", "SET_OF_CODES", "17", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38.5", "RACE CORRECTIONS FOR RACE TYPE", "raceCorrectionsForRaceType", "SET_OF_CODES", "17", "7", "", List.of("B:BLACK", "A:ASIAN"), false));
    list.add(new FileManDD.FieldSpec("39", "PATIENT EFFORT", "patientEffort", "SET_OF_CODES", "17", "6", "", List.of("E:EXCELLENT", "G:GOOD", "P:POOR"), false));
    list.add(new FileManDD.FieldSpec("40", "RELEASE REPORT", "releaseReport", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "OTHER REASON FOR STOPPING", "otherReasonForStopping", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE STATUS", "releaseStatus", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_700() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(65);
    addFields_700_0(list);
    return new FileManDD.FileSchema("700", "PULMONARY FUNCTION TESTS", "^MCAR(700,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(700) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String medicalPatient,
      Double heightCm,
      Double heightInchesTenths,
      Double weightPoundsTenths,
      Double weightKg,
      Double barometricPressure,
      String smoker,
      String currentBronchodilator,
      String wardClinic,
      String referringPhysician,
      Double roomTemperatureCentigrade,
      String technician,
      String summary,
      Double dlcoSb,
      String predictedValueFormulasUsed,
      String reviewedBy,
      String flowStudyMachine,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "700",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".2", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("PV", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("17", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("17", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (medicalPatient != null && !medicalPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, medicalPatient);
      if (heightCm != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(heightCm));
      if (heightInchesTenths != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(heightInchesTenths));
      if (weightPoundsTenths != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(weightPoundsTenths));
      if (weightKg != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(weightKg));
      if (barometricPressure != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(barometricPressure));
      if (smoker != null && !smoker.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, smoker);
      if (currentBronchodilator != null && !currentBronchodilator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, currentBronchodilator);
      if (wardClinic != null && !wardClinic.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, wardClinic);
      if (referringPhysician != null && !referringPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, referringPhysician);
      if (roomTemperatureCentigrade != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(roomTemperatureCentigrade));
      if (technician != null && !technician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, technician);
      if (summary != null && !summary.isEmpty()) byNode.computeIfAbsent(".2", k -> new LinkedHashMap<>()).put(1, summary);
      if (dlcoSb != null) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, String.valueOf(dlcoSb));
      if (predictedValueFormulasUsed != null && !predictedValueFormulasUsed.isEmpty()) byNode.computeIfAbsent("PV", k -> new LinkedHashMap<>()).put(1, predictedValueFormulasUsed);
      if (reviewedBy != null && !reviewedBy.isEmpty()) byNode.computeIfAbsent("17", k -> new LinkedHashMap<>()).put(1, reviewedBy);
      if (flowStudyMachine != null && !flowStudyMachine.isEmpty()) byNode.computeIfAbsent("17", k -> new LinkedHashMap<>()).put(2, flowStudyMachine);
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
      return new State(id, "MCXX", 443, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mcxx-443-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mcxx-443-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mcxx-443-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MCXX443Entity(EventSourcedEntityContext context) {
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

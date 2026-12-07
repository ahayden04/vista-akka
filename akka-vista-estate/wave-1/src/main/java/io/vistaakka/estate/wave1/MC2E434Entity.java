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
 *   Prefix: MC2E | Name: ECG MUSE/DHCP INTERFACE | ^DIC(9.4) IEN: 434 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 53 total ^DD fields) | Primary File: #691.5 (^MCAR(691.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-mc2e-434")
public class MC2E434Entity extends EventSourcedEntity<MC2E434Entity.State, MC2E434Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("691.5:^MCAR(691.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "691.5";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 53;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("691.5", buildSchema_691_5());
    return Map.copyOf(map);
  }

  private static void addFields_691_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), false));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "HEART MED", "heartMed", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "WEIGHT (LBS)", "weightLbs", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HEIGHT (INCHES)", "heightInches", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF EKG", "typeOfEkg", "SET_OF_CODES", "0", "3", "", List.of("S:STAT RETRIEVAL", "R:ROUTINE", "O:ORIGINAL"), false));
    list.add(new FileManDD.FieldSpec("3", "VENT. RATE", "ventRate", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PR INTERVAL", "prInterval", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QRS DURATION", "qrsDuration", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QT", "qt", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTC", "qtc", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "P AXIS", "pAxis", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "R AXIS", "rAxis", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "T AXIS", "tAxis", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CONFIRMATION STATUS", "confirmationStatus", "SET_OF_CODES", "0", "12", "", List.of("C:CONFIRMED", "U:UNCONFIRMED"), false));
    list.add(new FileManDD.FieldSpec("12", "INTERPRETED BY", "interpretedBy", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMPARISON STATEMENT", "comparisonStatement", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INTERPRETATION CODE (RHYTHM)", "interpretationCodeRhythm", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "INTERPRETATION CODE (CONFIG)", "interpretationCodeConfig", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "INTERPRETATION CODE (PACING)", "interpretationCodePacing", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DIASTOLIC BP", "diastolicBp", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SYSTOLIC BP", "systolicBp", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COMMENT", "comment", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "WARD/CLINIC", "wardClinic", "POINTER", "8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AUTO-INSTRUMENT DIAGNOSIS", "autoInstrumentDiagnosis", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "AUTOMATED INSTRUMENT DATA ?", "automatedInstrumentData", "DATE_FM", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("899", "MARKED FOR DELETION", "markedForDeletion", "SET_OF_CODES", "MFD", "1", "", List.of("1:MARKED FOR DELETION"), false));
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
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_691_5_0(list);
    return new FileManDD.FileSchema("691.5", "ELECTROCARDIOGRAM (EKG)", "^MCAR(691.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(691.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String medicalPatient,
      String typeOfEkg,
      Double ventRate,
      Double prInterval,
      Double qrsDuration,
      Double qt,
      Double qtc,
      Double pAxis,
      Double rAxis,
      Double tAxis,
      String confirmationStatus,
      String interpretedBy,
      String id,
      String summary,
      Double weightLbs,
      Double heightInches,
      String comparisonStatement,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "691.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".2", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (medicalPatient != null && !medicalPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, medicalPatient);
      if (typeOfEkg != null && !typeOfEkg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, typeOfEkg);
      if (ventRate != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(ventRate));
      if (prInterval != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(prInterval));
      if (qrsDuration != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(qrsDuration));
      if (qt != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(qt));
      if (qtc != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(qtc));
      if (pAxis != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(pAxis));
      if (rAxis != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(rAxis));
      if (tAxis != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(tAxis));
      if (confirmationStatus != null && !confirmationStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, confirmationStatus);
      if (interpretedBy != null && !interpretedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, interpretedBy);
      if (id != null && !id.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(1, id);
      if (summary != null && !summary.isEmpty()) byNode.computeIfAbsent(".2", k -> new LinkedHashMap<>()).put(1, summary);
      if (weightLbs != null) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(3, String.valueOf(weightLbs));
      if (heightInches != null) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(4, String.valueOf(heightInches));
      if (comparisonStatement != null && !comparisonStatement.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, comparisonStatement);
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
      return new State(id, "MC2E", 434, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mc2e-434-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mc2e-434-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mc2e-434-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MC2E434Entity(EventSourcedEntityContext context) {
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

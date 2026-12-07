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
 *   Prefix: MCE | Name: MCEI | ^DIC(9.4) IEN: 315 | Wave: 2
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 81 total ^DD fields) | Primary File: #694 (^MCAR(694,)
 *   Mapped RPCs: 0 | MUMPS Routines: 16
 */
@Component(id = "vista-mce-315")
public class MCE315Entity extends EventSourcedEntity<MCE315Entity.State, MCE315Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("694:^MCAR(694,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "694";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 81;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("694", buildSchema_694());
    return Map.copyOf(map);
  }

  private static void addFields_694_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:Normal", "A:Abnormal", "T:Technically unsatisfactory", "ND:Non-Diagnostic"), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "3", "697.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "ANATOMIC SITE", "anatomicSite", "POINTER", "0", "5", "697", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "WARD/CLINIC", "wardClinic", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "BIOPSY COMMENTS", "biopsyComments", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORIGINAL CONSULT DATE", "originalConsultDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "PROVISIONAL DX REMARKS", "provisionalDxRemarks", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NO. CELLS COUNTED", "noCellsCounted", "NUMBER", "4", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "CELLULARITY", "cellularity", "SET_OF_CODES", "1", "3", "", List.of("N:NORMAL", "I:INCREASED", "D:DECREASED"), false));
    list.add(new FileManDD.FieldSpec("8.1", "CELLULARITY MODIFIER", "cellularityModifier", "SET_OF_CODES", "1", "7", "", List.of("SL:SLIGHTLY", "MO:MODERATELY", "SE:SEVERELY", "MA:MARKEDLY"), false));
    list.add(new FileManDD.FieldSpec("9", "M:E RATIO", "mERatio", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "IRON STORES", "ironStores", "SET_OF_CODES", "1", "6", "", List.of("0:0", "1:1+", "2:2+", "3:3+", "4:4+"), false));
    list.add(new FileManDD.FieldSpec("10", "MEGAKARYOCYTES", "megakaryocytes", "SET_OF_CODES", "1", "5", "", List.of("N:NORMAL", "I:INCREASED", "R:REDUCED"), false));
    list.add(new FileManDD.FieldSpec("10.1", "MEGAKARYOCYTES MODIFIER", "megakaryocytesModifier", "SET_OF_CODES", "1", "8", "", List.of("SL:SLIGHTLY", "MO:MODERATELY", "SE:SEVERLY", "MA:MARKEDLY"), false));
    list.add(new FileManDD.FieldSpec("12", "DIFF(Y/N)", "diffYN", "SET_OF_CODES", "6", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("13", "NEUTROPHILS", "neutrophils", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "BANDS", "bands", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "METAMYELOCYTES", "metamyelocytes", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MYELOCYTES", "myelocytes", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROMYELOCYTES", "promyelocytes", "NUMBER", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MYELOBLASTS", "myeloblasts", "NUMBER", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EOSINOPHILS", "eosinophils", "NUMBER", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BASOPHILS", "basophils", "NUMBER", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LYMPHOCYTES", "lymphocytes", "NUMBER", "4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ORTHOCHROMATIC NORMOBLASTS", "orthochromaticNormoblasts", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "POLYCHROMATIC NORMOBLASTS", "polychromaticNormoblasts", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BASOPHILIC NORMOBLASTS", "basophilicNormoblasts", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PRONORMOBLASTS", "pronormoblasts", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LYMPHOBLASTS", "lymphoblasts", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLASMA CELLS", "plasmaCells", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MONOCYTES", "monocytes", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "HISTIOCYTES", "histiocytes", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OTHER CELL TYPE COUNT", "otherCellTypeCount", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OTHER CELL TYPE", "otherCellType", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE PERFORMED", "datePerformed", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "FINAL DIAGNOSIS", "finalDiagnosis", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DECALCIFICATION OF SPECIMEN", "decalcificationOfSpecimen", "SET_OF_CODES", "9", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "SPECIMEN SUBMITTED FOR PLASTIC", "specimenSubmittedForPlastic", "SET_OF_CODES", "9", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "PROVISIONAL DX", "provisionalDx", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "RELEASE REPORT", "releaseReport", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "MICROSCOPIC DESCRIPTION", "microscopicDescription", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FINAL DIAGNOSIS REMARKS", "finalDiagnosisRemarks", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FIXATIVE", "fixative", "SET_OF_CODES", "6", "2", "", List.of("F:Formalin", "B:B-5", "Z:Zenker's", "C:Carnoy's"), false));
    list.add(new FileManDD.FieldSpec("44", "NUMBER OF PIECES", "numberOfPieces", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PIECE 1", "piece1", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PIECE 2", "piece2", "NUMBER", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PIECE 3", "piece3", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PIECE 4", "piece4", "NUMBER", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PIECE 5", "piece5", "NUMBER", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PERFORMED BY", "performedBy", "POINTER", "1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "APPROVED BY", "approvedBy", "POINTER", "1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "APPROVAL DATE", "approvalDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MICRO DESCRIPTION REMARKS", "microDescriptionRemarks", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "COMPLICATIONS", "complications", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PERIPHERAL BLOOD SMEAR", "peripheralBloodSmear", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "INDICATION", "indication", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "OTHER INDICATION", "otherIndication", "WORD_PROCESSING", "13", "0", "", List.of(), false));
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
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASE ON-LINE VERIFIED", "ROV:RELEASE OFF-LINE VERIFIED", "RNV:RELEASE NOT VERIFIED", "S:SUPERSEDED", "SRV:SUPERSEDING RELEASE ON-LINE VERIFIED", "SROV:SUPERSEDING RELEASE OFF-LINE VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
  }

  private static void addFields_694_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_694() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(81);
    addFields_694_0(list);
    addFields_694_1(list);
    return new FileManDD.FileSchema("694", "HEMATOLOGY", "^MCAR(694,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(694) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String medicalPatient,
      String procedure,
      String wardClinic,
      String anatomicSite,
      String biopsyComments,
      String originalConsultDate,
      String datePerformed,
      String releaseReport,
      String summary,
      String provisionalDxRemarks,
      Double noCellsCounted,
      String cellularity,
      String cellularityModifier,
      String mERatio,
      String ironStores,
      String megakaryocytes,
      String megakaryocytesModifier,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "694",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "13")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (medicalPatient != null && !medicalPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, medicalPatient);
      if (procedure != null && !procedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, procedure);
      if (wardClinic != null && !wardClinic.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, wardClinic);
      if (anatomicSite != null && !anatomicSite.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, anatomicSite);
      if (biopsyComments != null && !biopsyComments.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, biopsyComments);
      if (originalConsultDate != null && !originalConsultDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, originalConsultDate);
      if (datePerformed != null && !datePerformed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, datePerformed);
      if (releaseReport != null && !releaseReport.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, releaseReport);
      if (summary != null && !summary.isEmpty()) byNode.computeIfAbsent(".2", k -> new LinkedHashMap<>()).put(1, summary);
      if (provisionalDxRemarks != null && !provisionalDxRemarks.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, provisionalDxRemarks);
      if (noCellsCounted != null) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(13, String.valueOf(noCellsCounted));
      if (cellularity != null && !cellularity.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, cellularity);
      if (cellularityModifier != null && !cellularityModifier.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, cellularityModifier);
      if (mERatio != null && !mERatio.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, mERatio);
      if (ironStores != null && !ironStores.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, ironStores);
      if (megakaryocytes != null && !megakaryocytes.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, megakaryocytes);
      if (megakaryocytesModifier != null && !megakaryocytesModifier.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, megakaryocytesModifier);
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
      return new State(id, "MCE", 315, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mce-315-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mce-315-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mce-315-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MCE315Entity(EventSourcedEntityContext context) {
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

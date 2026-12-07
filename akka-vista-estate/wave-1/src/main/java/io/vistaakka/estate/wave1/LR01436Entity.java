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
 *   Prefix: LR01 | Name: IMAGE MULTIPLES IN LAB DATA | ^DIC(9.4) IEN: 436 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 97 total ^DD fields) | Primary File: #63 (^LR()
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-lr01-436")
public class LR01436Entity extends EventSourcedEntity<LR01436Entity.State, LR01436Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("63:^LR(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "63";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 97;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("63", buildSchema_63());
    return Map.copyOf(map);
  }

  private static void addFields_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LRDFN", "lrdfn", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT FILE", "parentFile", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "NAME", "name", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DO NOT TRANSFUSE", "doNotTransfuse", "SET_OF_CODES", "0", "4", "", List.of("1:DO NOT TRANSFUSE", "0:OK TO TRANSFUSE"), false));
    list.add(new FileManDD.FieldSpec(".05", "ABO GROUP", "aboGroup", "SET_OF_CODES", "0", "5", "", List.of("A:A", "B:B", "AB:AB", "O:O"), true));
    list.add(new FileManDD.FieldSpec(".06", "RH TYPE", "rhType", "SET_OF_CODES", "0", "6", "", List.of("POS:POS", "NEG:NEG"), true));
    list.add(new FileManDD.FieldSpec(".07", "RBC ANTIGENS PRESENT(other)", "rbcAntigensPresentOther", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".075", "ANTIBODIES IDENTIFIED", "antibodiesIdentified", "MULTIPLE", "1.7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".076", "BLOOD BANK COMMENTS", "bloodBankComments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RBC ANTIGENS ABSENT(other)", "rbcAntigensAbsentOther", "MULTIPLE", "1.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".084", "BLOOD COMPONENT REQUEST", "bloodComponentRequest", "MULTIPLE", "1.8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".085", "TRANSFUSION RECORD", "transfusionRecord", "MULTIPLE", "1.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".086", "TRANSFUSION REACTION DATE", "transfusionReactionDate", "MULTIPLE", "1.9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HOSPITAL ID", "hospitalId", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".091", "PAT. INFO.", "patInfo", "STRING", ".091", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".092", "LOCATION TYPE", "locationType", "SET_OF_CODES", ".092", "1", "", List.of("C:CLINIC", "M:MODULE", "W:WARD", "Z:OTHER LOCATION", "N:NON-CLINIC STOP", "F:FILE AREA", "I:IMAGING", "OR:OPERATING ROOM"), false));
    list.add(new FileManDD.FieldSpec(".1", "REPORT ROUTING (LOCATION)", "reportRoutingLocation", "STRING", ".1", "E1,19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".101", "REPORT ROUTING (PROVIDER)", "reportRoutingProvider", "POINTER", ".2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CUMULATIVE REPORT PAGES", "cumulativeReportPages", "MULTIPLE", "PG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PRODUCING LABORATORY", "producingLaboratory", "MULTIPLE", "PL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "EXTERNAL PACKAGE REFERENCE", "externalPackageReference", "MULTIPLE", "EPR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CODE SYSTEM REFERENCE", "codeSystemReference", "MULTIPLE", "CSR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "HLA ANTIGENS PRESENT", "hlaAntigensPresent", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "HLA ANTIGENS ABSENT", "hlaAntigensAbsent", "MULTIPLE", "2.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BLOOD BANK", "bloodBank", "MULTIPLE", "BB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EM", "em", "MULTIPLE", "EM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CHEM, HEM, TOX, RIA, SER, etc.", "chemHemToxRiaSerEtc", "MULTIPLE", "CH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MICROBIOLOGY", "microbiology", "MULTIPLE", "MI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SURGICAL PATHOLOGY", "surgicalPathology", "MULTIPLE", "SP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CYTOPATHOLOGY", "cytopathology", "MULTIPLE", "CY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTOPSY DATE/TIME", "autopsyDateTime", "DATE_FM", "AU", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "DATE/TIME OF DEATH", "dateTimeOfDeath", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "PHYSICIAN", "physician", "POINTER", "AU", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "AGE AT DEATH", "ageAtDeath", "STRING", "AU", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE AUTOPSY REPORT COMPLETED", "dateAutopsyReportCompleted", "DATE_FM", "AU", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "AUTOPSY TYPIST", "autopsyTypist", "STRING", "AU", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "DATE FINAL AUTOPSY DIAGNOSES", "dateFinalAutopsyDiagnoses", "DATE_FM", "AU", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "RESIDENT PATHOLOGIST", "residentPathologist", "POINTER", "AU", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.6", "SENIOR PATHOLOGIST", "seniorPathologist", "POINTER", "AU", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "AUTOPSY TYPE", "autopsyType", "SET_OF_CODES", "AU", "11", "", List.of("F:FULL AUTOPSY", "H:HEAD ONLY", "T:TRUNK ONLY", "A:ABDOMEN ONLY", "C:CHEST ONLY", "O:OTHER LIMITATION"), false));
    list.add(new FileManDD.FieldSpec("13.8", "AUTOPSY ASSISTANT", "autopsyAssistant", "POINTER", "AU", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AUTOPSY  ACC #", "autopsyAcc", "STRING", "AU", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14.1", "LOCATION", "location", "STRING", "AU", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "SERVICE", "service", "SET_OF_CODES", "AU", "8", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILLARY", "B:BLIND REHAB"), false));
    list.add(new FileManDD.FieldSpec("14.6", "TREATING SPECIALITY AT DEATH", "treatingSpecialityAtDeath", "POINTER", "AU", "14", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.7", "AUTOPSY RELEASE DATE/TIME", "autopsyReleaseDateTime", "DATE_FM", "AU", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.8", "AUTOPSY RELEASED BY", "autopsyReleasedBy", "POINTER", "AU", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.9", "PROVISIONAL ANAT DX DATE", "provisionalAnatDxDate", "DATE_FM", "AU", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.91", "RELEASING SITE", "releasingSite", "POINTER", "AU", "18", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BODY HEIGHT (in)", "bodyHeightIn", "NUMBER", "AW", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "BODY WT (lb)", "bodyWtLb", "NUMBER", "AW", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LUNG,RT (gm)", "lungRtGm", "NUMBER", "AW", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "LUNG,LT (gm)", "lungLtGm", "NUMBER", "AW", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LIVER (gm)", "liverGm", "NUMBER", "AW", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SPLEEN (gm)", "spleenGm", "NUMBER", "AW", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "KIDNEY,RT (gm)", "kidneyRtGm", "NUMBER", "AW", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "KIDNEY,LT (gm)", "kidneyLtGm", "NUMBER", "AW", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "HEART (gm)", "heartGm", "NUMBER", "AW", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "BRAIN (gm)", "brainGm", "NUMBER", "AW", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "PITUITARY GLAND (gm)", "pituitaryGlandGm", "NUMBER", "AW", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "THYROID GLAND (gm)", "thyroidGlandGm", "NUMBER", "AW", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.3", "PARATHYROID, LEFT  UPPER (gm)", "parathyroidLeftUpperGm", "NUMBER", "AW", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "PARATHYROID, LEFT  LOWER (gm)", "parathyroidLeftLowerGm", "NUMBER", "AW", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.5", "PARATHYROID, RIGHT UPPER (gm)", "parathyroidRightUpperGm", "NUMBER", "AW", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.6", "PARATHYROID, RIGHT LOWER (gm)", "parathyroidRightLowerGm", "NUMBER", "AW", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.7", "ADRENAL, LEFT (gm)", "adrenalLeftGm", "NUMBER", "AW", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.8", "ADRENAL, RIGHT (gm)", "adrenalRightGm", "NUMBER", "AW", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.9", "PANCREAS (gm)", "pancreasGm", "NUMBER", "AWI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.91", "TESTIS, LEFT (gm)", "testisLeftGm", "NUMBER", "AWI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.92", "TESTIS, RIGHT (gm)", "testisRightGm", "NUMBER", "AWI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.93", "OVARY, LEFT (gm)", "ovaryLeftGm", "NUMBER", "AWI", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.94", "OVARY, RIGHT (gm)", "ovaryRightGm", "NUMBER", "AWI", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TRICUSPID VALVE (cm)", "tricuspidValveCm", "NUMBER", "AV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PULMONIC VALVE (cm)", "pulmonicValveCm", "NUMBER", "AV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MITRAL VALVE (cm)", "mitralValveCm", "NUMBER", "AV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "AORTIC VALVE (cm)", "aorticValveCm", "NUMBER", "AV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RIGHT VENTRICLE (cm)", "rightVentricleCm", "NUMBER", "AV", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LEFT VENTRICLE (cm)", "leftVentricleCm", "NUMBER", "AV", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "PLEURAL CAVITY, LEFT (ml)", "pleuralCavityLeftMl", "NUMBER", "AV", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.2", "PLEURAL CAVITY, RIGHT (ml)", "pleuralCavityRightMl", "NUMBER", "AV", "8", "", List.of(), false));
  }

  private static void addFields_63_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("31.3", "PERICARDIAL CAVITY (ml)", "pericardialCavityMl", "NUMBER", "AV", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.4", "PERITONEAL CAVITY (ml)", "peritonealCavityMl", "NUMBER", "AV", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "AUTOPSY ORGAN/TISSUE", "autopsyOrganTissue", "MULTIPLE", "AY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "AUTOPSY COMMENTS", "autopsyComments", "MULTIPLE", "AZC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "CLINICAL DIAGNOSES", "clinicalDiagnoses", "WORD_PROCESSING", "81", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.3", "PATHOLOGICAL DIAGNOSES", "pathologicalDiagnoses", "WORD_PROCESSING", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.4", "AUTOPSY SUPPLEMENTARY REPORT", "autopsySupplementaryReport", "MULTIPLE", "84", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "AUTOPSY SPECIMEN", "autopsySpecimen", "MULTIPLE", "33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "AUTOPSY ICD CODE", "autopsyIcdCode", "MULTIPLE", "80", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83.1", "MAJOR DIAGNOSTIC DISAGREEMENT", "majorDiagnosticDisagreement", "SET_OF_CODES", "83", "1", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("83.2", "CLINICAL DIAGNOSIS CLARIFIED", "clinicalDiagnosisClarified", "SET_OF_CODES", "83", "2", "", List.of("1:YES", "0:NO", "2:CONFIRMED"), false));
    list.add(new FileManDD.FieldSpec("99", "AUTOPSY QA CODE", "autopsyQaCode", "MULTIPLE", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ARCHIVE REFERENCE", "archiveReference", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "TIU REFERENCE DATE/TIME - AU", "tiuReferenceDateTimeAu", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DATE REPORT MODIFIED - AU", "dateReportModifiedAu", "DATE_FM", "102", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "PERSON MODIFYING TEXT", "personModifyingText", "POINTER", "102", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.2", "DIAGNOSIS MODIFIED", "diagnosisModified", "SET_OF_CODES", "102", "3", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(97);
    addFields_63_0(list);
    addFields_63_1(list);
    return new FileManDD.FileSchema("63", "LAB DATA", "^LR(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(63) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double lrdfn,
      String parentFile,
      Double name,
      String doNotTransfuse,
      String aboGroup,
      String rhType,
      String patInfo,
      String locationType,
      String reportRoutingLocation,
      String reportRoutingProvider,
      String autopsyDateTime,
      String physician,
      String ageAtDeath,
      String dateAutopsyReportCompleted,
      String autopsyTypist,
      String dateFinalAutopsyDiagnoses,
      String residentPathologist,
      String seniorPathologist,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "63",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".091", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".092", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "E1,19"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("AU", ""), "10"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (lrdfn != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(lrdfn));
      if (parentFile != null && !parentFile.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, parentFile);
      if (name != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(name));
      if (doNotTransfuse != null && !doNotTransfuse.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, doNotTransfuse);
      if (aboGroup != null && !aboGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, aboGroup);
      if (rhType != null && !rhType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, rhType);
      if (patInfo != null && !patInfo.isEmpty()) byNode.computeIfAbsent(".091", k -> new LinkedHashMap<>()).put(1, patInfo);
      if (locationType != null && !locationType.isEmpty()) byNode.computeIfAbsent(".092", k -> new LinkedHashMap<>()).put(1, locationType);
      if (reportRoutingProvider != null && !reportRoutingProvider.isEmpty()) byNode.computeIfAbsent(".2", k -> new LinkedHashMap<>()).put(1, reportRoutingProvider);
      if (autopsyDateTime != null && !autopsyDateTime.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(1, autopsyDateTime);
      if (physician != null && !physician.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(12, physician);
      if (ageAtDeath != null && !ageAtDeath.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(9, ageAtDeath);
      if (dateAutopsyReportCompleted != null && !dateAutopsyReportCompleted.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(3, dateAutopsyReportCompleted);
      if (autopsyTypist != null && !autopsyTypist.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(13, autopsyTypist);
      if (dateFinalAutopsyDiagnoses != null && !dateFinalAutopsyDiagnoses.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(4, dateFinalAutopsyDiagnoses);
      if (residentPathologist != null && !residentPathologist.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(7, residentPathologist);
      if (seniorPathologist != null && !seniorPathologist.isEmpty()) byNode.computeIfAbsent("AU", k -> new LinkedHashMap<>()).put(10, seniorPathologist);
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
      return new State(id, "LR01", 436, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("lr01-436-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("lr01-436-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("lr01-436-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public LR01436Entity(EventSourcedEntityContext context) {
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

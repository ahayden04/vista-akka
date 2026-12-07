package io.vistaakka.estate.wave5;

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
 *   Prefix: QAO | Name: OCCURRENCE SCREEN | ^DIC(9.4) IEN: 178 | Wave: 5
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 85 total ^DD fields) | Primary File: #741.99 (^QA(741.99,)
 *   Mapped RPCs: 0 | MUMPS Routines: 90
 */
@Component(id = "vista-qao-178")
public class QAO178Entity extends EventSourcedEntity<QAO178Entity.State, QAO178Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("741:^QA(741,", "741.1:^QA(741.1,", "741.2:^QA(741.2,", "741.3:^QA(741.3,", "741.4:^QA(741.4,", "741.5:^QA(741.5,", "741.6:^QA(741.6,", "741.7:^QA(741.7,", "741.8:^QA(741.8,", "741.9:^QA(741.9,", "741.93:^QA(741.93,", "741.95:^QA(741.95,", "741.97:^QA(741.97,", "741.99:^QA(741.99,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "741.99";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 85;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("741", buildSchema_741());
    map.put("741.1", buildSchema_741_1());
    map.put("741.2", buildSchema_741_2());
    map.put("741.3", buildSchema_741_3());
    map.put("741.4", buildSchema_741_4());
    map.put("741.5", buildSchema_741_5());
    map.put("741.6", buildSchema_741_6());
    map.put("741.7", buildSchema_741_7());
    map.put("741.8", buildSchema_741_8());
    map.put("741.9", buildSchema_741_9());
    map.put("741.93", buildSchema_741_93());
    map.put("741.95", buildSchema_741_95());
    map.put("741.97", buildSchema_741_97());
    map.put("741.99", buildSchema_741_99());
    return Map.copyOf(map);
  }

  private static void addFields_741_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QA PATIENT", "qaPatient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ASSOCIATED ADMISSION", "associatedAdmission", "POINTER", "0", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "OCCURRENCE IDENTIFIER", "occurrenceIdentifier", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SCREEN", "screen", "POINTER", "SCRN", "1", "741.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "WARD/CLINIC", "wardClinic", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERVICE", "service", "POINTER", "0", "6", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TREATING SPECIALTY/BEDSECTION", "treatingSpecialtyBedsection", "POINTER", "0", "7", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MEDICAL TEAM", "medicalTeam", "POINTER", "0", "8", "741.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RESIDENT/PROVIDER", "residentProvider", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REVIEWER", "reviewer", "MULTIPLE", "REVR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("0:OPEN", "1:CLOSED", "2:DELETED"), false));
    list.add(new FileManDD.FieldSpec("12", "PEER DUE DATE", "peerDueDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MANAGEMENT DUE DATE", "managementDueDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FINAL DISPOSITION DATE", "finalDispositionDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TOTAL ELAPSED DAYS", "totalElapsedDays", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FINAL DISPOSITION REACHED BY", "finalDispositionReachedBy", "POINTER", "0", "16", "741.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COMMITTEE", "committee", "MULTIPLE", "CMTE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "*DATE VALIDATED/CONFIRMED", "dateValidatedConfirmed", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SEVERITY OF OUTCOME", "severityOfOutcome", "POINTER", "0", "18", "741.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "*QUALITY OF CARE SCALE", "qualityOfCareScale", "POINTER", "0", "19", "741.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*VALIDATED/CONFIRMED", "validatedConfirmed", "SET_OF_CODES", "0", "20", "", List.of("1:EQUIPMENT PROBLEMS", "2:SYSTEM PROBLEMS", "3:EQUIPMENT & SYSTEM PROBLEMS"), false));
    list.add(new FileManDD.FieldSpec("22", "*VALIDATION COMMENT", "validationComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PEER ATTRIBUTION (INDIVIDUAL)", "peerAttributionIndividual", "MULTIPLE", "ATRI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PEER ATTRIBUTION (MED TEAM)", "peerAttributionMedTeam", "MULTIPLE", "ATRT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PEER ATTRIBUTION (HOSP LOC)", "peerAttributionHospLoc", "MULTIPLE", "ATRL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "AUDIT", "audit", "POINTER", "AUDIT", "1", "740.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "RECORD CREATION DATE", "recordCreationDate", "DATE_FM", "0", "21", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_741_0(list);
    return new FileManDD.FileSchema("741", "QA OCCURRENCE SCREEN", "^QA(741,", List.copyOf(list));
  }

  private static void addFields_741_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXPANDED SCREEN", "expandedScreen", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SCREEN STATUS", "screenStatus", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE", "N:NATIONAL", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("200", "ASSOCIATED MONITOR", "associatedMonitor", "POINTER", "0", "5", "743", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_741_1_0(list);
    return new FileManDD.FileSchema("741.1", "QA OCCURRENCE SCREEN CRITERIA", "^QA(741.1,", List.copyOf(list));
  }

  private static void addFields_741_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LEVEL", "level", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REVIEW LEVEL NUMBER", "reviewLevelNumber", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_741_2_0(list);
    return new FileManDD.FileSchema("741.2", "QA OCCURRENCE REVIEW LEVEL", "^QA(741.2,", List.copyOf(list));
  }

  private static void addFields_741_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "*NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_741_3_0(list);
    return new FileManDD.FileSchema("741.3", "*QA OCCURRENCE CLINICAL REVIEWER", "^QA(741.3,", List.copyOf(list));
  }

  private static void addFields_741_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON (SCREEN CODE)", "reasonScreenCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON - EXPANDED", "reasonExpanded", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCREEN", "screen", "POINTER", "1", "2", "741.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REASON - SHORT", "reasonShort", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_741_4_0(list);
    return new FileManDD.FileSchema("741.4", "QA OCCURRENCE CLINICAL REFERRAL", "^QA(741.4,", List.copyOf(list));
  }

  private static void addFields_741_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "POINTER", "0", "2", "741.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EXCEPTION STATUS", "exceptionStatus", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_741_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_741_5_0(list);
    return new FileManDD.FileSchema("741.5", "QA OCCURRENCE EXCEPTION", "^QA(741.5,", List.copyOf(list));
  }

  private static void addFields_741_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FINDINGS", "findings", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_741_6_0(list);
    return new FileManDD.FileSchema("741.6", "QA OCCURRENCE FINDINGS", "^QA(741.6,", List.copyOf(list));
  }

  private static void addFields_741_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTION", "action", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_741_7_0(list);
    return new FileManDD.FileSchema("741.7", "QA OCCURRENCE ACTION", "^QA(741.7,", List.copyOf(list));
  }

  private static void addFields_741_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEVERITY LEVEL", "severityLevel", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEVERITY", "severity", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_741_8_0(list);
    return new FileManDD.FileSchema("741.8", "QA OCCURRENCE SEVERITY OF OUTCOME", "^QA(741.8,", List.copyOf(list));
  }

  private static void addFields_741_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "1", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "2", "", List.of("A:ACUTE CARE", "S:SPECIAL CARE", "I:INTERMEDIATE CARE", "N:NHCU", "P:PSYCHIATRY"), true));
  }

  private static FileManDD.FileSchema buildSchema_741_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_741_9_0(list);
    return new FileManDD.FileSchema("741.9", "QA OCCURRENCE TREATING SPECIALTY", "^QA(741.9,", List.copyOf(list));
  }

  private static void addFields_741_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESIGNATION", "designation", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_741_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_741_93_0(list);
    return new FileManDD.FileSchema("741.93", "QA OCCURRENCE MEDICAL TEAM", "^QA(741.93,", List.copyOf(list));
  }

  private static void addFields_741_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "*BEGINNING DATE", "beginningDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "*ENDING DATE", "endingDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*ADMISSIONS TO ACUTE CARE", "admissionsToAcuteCare", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*AMBULATORY CARE VISITS", "ambulatoryCareVisits", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*AMBULATORY SURGERY PROCEDURES", "ambulatorySurgeryProcedures", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "*DISCHARGES FROM ACUTE TO NHCU", "dischargesFromAcuteToNhcu", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "*PATs TREATED IN NHCU", "patsTreatedInNhcu", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "*TRFs FROM ACUTE TO INTERM MED", "trfsFromAcuteToIntermMed", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "*PATs TREATED IN INTERM MED", "patsTreatedInIntermMed", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "*TRFs FROM SPECIAL CARE UNITS", "trfsFromSpecialCareUnits", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*PATs TREATED IN SURG SERVICE", "patsTreatedInSurgService", "NUMBER", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_741_95_0(list);
    return new FileManDD.FileSchema("741.95", "*QA OCCURRENCE NUMBER CASES SCREENED", "^QA(741.95,", List.copyOf(list));
  }

  private static void addFields_741_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMMITTEE", "committee", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_741_97_0(list);
    return new FileManDD.FileSchema("741.97", "QA OCCURRENCE COMMITTEE", "^QA(741.97,", List.copyOf(list));
  }

  private static void addFields_741_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTO ENROLL RUN DATE", "autoEnrollRunDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*TOTAL 101", "total101", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "TOTAL 101.1", "total1011", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOTAL 102", "total102", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*TOTAL 103", "total103", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "*TOTAL 104.1", "total1041", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "*TOTAL 104.2", "total1042", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "*TOTAL 105.1", "total1051", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "*TOTAL 105.2", "total1052", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "TOTAL 106.1", "total1061", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "*TOTAL 106.2", "total1062", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL 107", "total107", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TOTAL 108", "total108", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TOTAL 109", "total109", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TOTAL PATIENTS AUTO ENROLLED", "totalPatientsAutoEnrolled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TOTAL 199", "total199", "NUMBER", "0", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_741_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_741_99_0(list);
    return new FileManDD.FileSchema("741.99", "QA OCCURRENCE AUTO RUN DATES", "^QA(741.99,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(741.99) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String autoEnrollRunDate,
      Double total101,
      Double total102,
      Double total103,
      Double total1041,
      Double total1042,
      Double total1051,
      Double total1052,
      Double total1061,
      Double total1062,
      Double total107,
      Double total108,
      Double total109,
      Double total1011,
      Double total199,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "741.99",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (autoEnrollRunDate != null && !autoEnrollRunDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, autoEnrollRunDate);
      if (total101 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(total101));
      if (total102 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(total102));
      if (total103 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(total103));
      if (total1041 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(total1041));
      if (total1042 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(total1042));
      if (total1051 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(total1051));
      if (total1052 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(total1052));
      if (total1061 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(total1061));
      if (total1062 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(total1062));
      if (total107 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(total107));
      if (total108 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(total108));
      if (total109 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(total109));
      if (total1011 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, String.valueOf(total1011));
      if (total199 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(total199));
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
      return new State(id, "QAO", 178, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("qao-178-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("qao-178-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("qao-178-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public QAO178Entity(EventSourcedEntityContext context) {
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

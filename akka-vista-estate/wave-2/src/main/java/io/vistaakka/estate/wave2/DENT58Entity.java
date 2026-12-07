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
 *   Prefix: DENT | Name: DENTAL | ^DIC(9.4) IEN: 58 | Wave: 2
 *   Owned FileMan Files: 26 (26 with live ^DD schemas, 431 total ^DD fields) | Primary File: #228 (^DENT(228,)
 *   Mapped RPCs: 81 | MUMPS Routines: 145
 */
@Component(id = "vista-dent-58")
public class DENT58Entity extends EventSourcedEntity<DENT58Entity.State, DENT58Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("220:^DENT(220,", "220.2:^DIC(220.2,", "220.3:^DIC(220.3,", "220.4:^DIC(220.4,", "220.5:^DENT(220.5,", "220.51:^DENT(220.51,", "220.52:^DENT(220.52,", "220.6:^DENT(220.6,", "221:^DENT(221,", "222:^DENT(222,", "223:^DENT(223,", "224:^DENT(224,", "225:^DENT(225,", "226:^DENT(226,", "227:^DENT(227,", "228:^DENT(228,");
  public static final List<String> MAPPED_RPCS = List.of("DENTV ADA CODES QUICK", "DENTV ADD QL ENTRY", "DENTV DD FIELD UPDATE", "DENTV DD GET DATA", "DENTV DD GET/ADD RECORD", "DENTV DD SECURITY KEY", "DENTV DELETE HISTORY ENTRY", "DENTV DELETE QL ENTRY", "DENTV DENT HISTORY ENC", "DENTV DENTAL CLASSIFICATIONS", "DENTV EXCEL EXTRACT", "DENTV FILE ADMIN TIME", "DENTV FILE DATA", "DENTV GET CATEG/CODES", "DENTV GET CATEGORIES", "DENTV GET CODE LIST");
  public static final String PRIMARY_FILE_NUM = "228";
  public static final int DD_FILES_TYPED = 26;
  public static final int DD_FIELDS_TYPED = 431;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("220", buildSchema_220());
    map.put("220.2", buildSchema_220_2());
    map.put("220.3", buildSchema_220_3());
    map.put("220.4", buildSchema_220_4());
    map.put("220.5", buildSchema_220_5());
    map.put("220.51", buildSchema_220_51());
    map.put("220.52", buildSchema_220_52());
    map.put("220.6", buildSchema_220_6());
    map.put("221", buildSchema_221());
    map.put("222", buildSchema_222());
    map.put("223", buildSchema_223());
    map.put("224", buildSchema_224());
    map.put("225", buildSchema_225());
    map.put("226", buildSchema_226());
    map.put("227", buildSchema_227());
    map.put("228", buildSchema_228());
    map.put("228.1", buildSchema_228_1());
    map.put("228.2", buildSchema_228_2());
    map.put("228.25", buildSchema_228_25());
    map.put("228.3", buildSchema_228_3());
    map.put("228.4", buildSchema_228_4());
    map.put("228.42", buildSchema_228_42());
    map.put("228.5", buildSchema_228_5());
    map.put("228.6", buildSchema_228_6());
    map.put("228.7", buildSchema_228_7());
    map.put("228.8", buildSchema_228_8());
    return Map.copyOf(map);
  }

  private static void addFields_220_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "0", "9", "220.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SECONDARY PROVIDER", "secondaryProvider", "POINTER", "0", "10", "220.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PRIMARY FEE PROVIDER", "primaryFeeProvider", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SECONDARY FEE PROVIDER", "secondaryFeeProvider", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "APPLICATION FOR CARE STATUS", "applicationForCareStatus", "SET_OF_CODES", "0", "2", "", List.of("N:NEW PATIENT", "R:READMISSION/REAPPLICATION"), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "0", "3", "", List.of("1:EMERGENCY", "2:COMPELLING MEDICAL NEED", "3:EXTENDED CARE", "4:NURSING HOME CARE", "5:DOMICILIARY", "6:SPECIAL PROVISION", "7:PRIORITY 2", "8:PRIORITY 3"), false));
    list.add(new FileManDD.FieldSpec("3", "FLUORIDE CODE 1", "fluorideCode1", "POINTER", "0", "4", "228.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FLUORIDE CODE 2", "fluorideCode2", "POINTER", "0", "5", "228.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FLUORIDE MONITOR RUN DATE", "fluorideMonitorRunDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FLUORIDE RX DATE", "fluorideRxDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FLUORIDE MONITOR FLAG", "fluorideMonitorFlag", "SET_OF_CODES", "0", "8", "", List.of("0:MONITOR IS PROCESSING", "1:MONITOR IS MET (NO FLAG)", "2:ALERT PROVIDER (FLAG)"), false));
    list.add(new FileManDD.FieldSpec("8", "ORAL MALIGNANCY DATE", "oralMalignancyDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PERIAPICAL RADIOGRAPH DATE", "periapicalRadiographDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "BITE WING RADIOGRAPH DATE", "biteWingRadiographDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PANOGRAPHIC RADIOGRAPH DATE", "panographicRadiographDate", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OTHER RADIOGRAPH DATE", "otherRadiographDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EDENTULOUS NO DENTURES", "edentulousNoDentures", "SET_OF_CODES", "2", "1", "", List.of("U:UPPER", "L:LOWER", "B:BOTH"), false));
    list.add(new FileManDD.FieldSpec("14", "EDENTULOUS WITH DENTURES", "edentulousWithDentures", "SET_OF_CODES", "2", "2", "", List.of("U:UPPER", "L:LOWER", "B:BOTH"), false));
    list.add(new FileManDD.FieldSpec("47", "OTHER FINDINGS/REMARKS", "otherFindingsRemarks", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "TREATMENT PLAN PREPARED DATE", "treatmentPlanPreparedDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "TREATMENT PLAN", "treatmentPlan", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "MEDICAL REVIEW DATE", "medicalReviewDate", "DATE_FM", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "TREATMENT PLAN #", "treatmentPlan2", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DENTAL ALERTS", "dentalAlerts", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.01", "LAST CLASSIFICATION", "lastClassification", "POINTER", "10", "1", "220.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.02", "LAST CLASSIFICATION DATE", "lastClassificationDate", "DATE_FM", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "TP CHART NUM", "tpChartNum", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_220() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_220_0(list);
    return new FileManDD.FileSchema("220", "DENTAL PATIENT", "^DENT(220,", List.copyOf(list));
  }

  private static void addFields_220_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CLASSIFICATION", "classification", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_220_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_220_2_0(list);
    return new FileManDD.FileSchema("220.2", "DENTAL CLASSIFICATION", "^DIC(220.2,", List.copyOf(list));
  }

  private static void addFields_220_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CTV", "ctv", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "$VALUE", "value", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_220_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_220_3_0(list);
    return new FileManDD.FileSchema("220.3", "DENTAL TYPE OF SERVICE", "^DIC(220.3,", List.copyOf(list));
  }

  private static void addFields_220_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "BED SECTION", "bedSection", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_220_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_220_4_0(list);
    return new FileManDD.FileSchema("220.4", "DENTAL BED SECTION", "^DIC(220.4,", List.copyOf(list));
  }

  private static void addFields_220_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "NEW DENTAL PROVIDER NUMBER", "newDentalProviderNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DENTAL PROVIDER NUMBER", "dentalProviderNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_220_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_220_5_0(list);
    return new FileManDD.FileSchema("220.5", "DENTAL PROVIDER", "^DENT(220.5,", List.copyOf(list));
  }

  private static void addFields_220_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".04", "CLINICIAN", "clinician", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_220_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_220_51_0(list);
    return new FileManDD.FileSchema("220.51", "DENTAL PROVIDER TYPE", "^DENT(220.51,", List.copyOf(list));
  }

  private static void addFields_220_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_220_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_220_52_0(list);
    return new FileManDD.FileSchema("220.52", "DENTAL PROVIDER SPECIALTY", "^DENT(220.52,", List.copyOf(list));
  }

  private static void addFields_220_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "RD", "rd", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FILE LEVEL", "fileLevel", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HIGHEST NUMBER USED", "highestNumberUsed", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_220_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_220_6_0(list);
    return new FileManDD.FileSchema("220.6", "DENTAL SCREEN (USER)", "^DENT(220.6,", List.copyOf(list));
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

  private static void addFields_222_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "28", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLI. I-VI RC'D", "appliIViRcD", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPLI. II RC'D", "appliIiRcD", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLI. I-VI ELIG", "appliIViElig", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPLI. PEND. ELIG", "appliPendElig", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA EXAMS AUTH", "vaExamsAuth", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FEE EXAMS AUTH", "feeExamsAuth", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FEE EXAM PEND COMP", "feeExamPendComp", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FEE EXAM COMP", "feeExamComp", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FEE TREAT PEND AUTH", "feeTreatPendAuth", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FEE TREAT AUTH", "feeTreatAuth", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FEE TREAT PEND COMP", "feeTreatPendComp", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FEE TREAT COMP", "feeTreatComp", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FEE CASES COMP - I", "feeCasesCompI", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FEE CASES COMP - II", "feeCasesCompIi", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FEE CASES COMP - IIA", "feeCasesCompIia", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FEE CASES COMP - IIB", "feeCasesCompIib", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FEE CASES COMP - IIC", "feeCasesCompIic", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "FEE CASES COMP - III", "feeCasesCompIii", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FEE CASES COMP - IV", "feeCasesCompIv", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FEE CASES COMP - V", "feeCasesCompV", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FEE CASES COMP - VI", "feeCasesCompVi", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FEE CUM AVG COST IIC", "feeCumAvgCostIic", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FEE CUM AVG DURATION IIC", "feeCumAvgDurationIic", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "FEE CUM AVG COST IV", "feeCumAvgCostIv", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FEE CUM AVG DURATION IV", "feeCumAvgDurationIv", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "FEE CUM AVG I-VI", "feeCumAvgIVi", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "29", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_222() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_222_0(list);
    return new FileManDD.FileSchema("222", "DENTAL FEE BASIS (AMIS)", "^DENT(222,", List.copyOf(list));
  }

  private static void addFields_223_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "29", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TREAT CASES AUTH I", "treatCasesAuthI", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CASES PEND INIT OF TREAT I", "casesPendInitOfTreatI", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CASES PEND COMP I", "casesPendCompI", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TREAT CASES AUTH II", "treatCasesAuthIi", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CASES PEND INIT OF TREAT II", "casesPendInitOfTreatIi", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CASES PEND COMP II", "casesPendCompIi", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TREAT CASES AUTH IIA", "treatCasesAuthIia", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CASES PEND INIT OF TREAT IIA", "casesPendInitOfTreatIia", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CASES PEND COMP IIA", "casesPendCompIia", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TREAT CASES AUTH IIB", "treatCasesAuthIib", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CASES PEND INIT OF TREAT IIB", "casesPendInitOfTreatIib", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CASES PEND COMP IIB", "casesPendCompIib", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TREAT CASES AUTH IIC", "treatCasesAuthIic", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CASES PEND INIT OF TREAT IIC", "casesPendInitOfTreatIic", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CASES PEND COMP IIC", "casesPendCompIic", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TREAT CASES AUTH III", "treatCasesAuthIii", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CASES PEND INIT OF TREAT III", "casesPendInitOfTreatIii", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CASES PEND COMP III", "casesPendCompIii", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TREAT CASES AUTH IV", "treatCasesAuthIv", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CASES PEND INIT OF TREAT IV", "casesPendInitOfTreatIv", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CASES PEND COMP IV", "casesPendCompIv", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TREAT CASES AUTH V", "treatCasesAuthV", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CASES PEND INIT OF TREAT V", "casesPendInitOfTreatV", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CASES PEND COMP V", "casesPendCompV", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TREAT CASES AUTH VI", "treatCasesAuthVi", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "CASES PEND INIT OF TREAT VI", "casesPendInitOfTreatVi", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CASES PEND COMP VI", "casesPendCompVi", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "30", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_223() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_223_0(list);
    return new FileManDD.FileSchema("223", "DENTAL CLASS I-VI (AMIS)", "^DENT(223,", List.copyOf(list));
  }

  private static void addFields_224_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "STATION.DIVISION", "stationDivision", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STAFF DENTIST (DAYS)", "staffDentistDays", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RESIDENT (DAYS)", "residentDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HYGIENIST (DAYS)", "hygienistDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EFDAS (DAYS)", "efdasDays", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DENTAL ASSIST. (DAYS)", "dentalAssistDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DENTAL TECH. (DAYS)", "dentalTechDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLERICAL (DAYS)", "clericalDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CONSULT ATTEND (VISITS)", "consultAttendVisits", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CHANGE/DELETE", "changeDelete", "SET_OF_CODES", "0", "11", "", List.of("C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("60", "RELEASED BY", "releasedBy", "POINTER", ".1", "1", "3", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DATE RELEASED", "dateReleased", "DATE_FM", ".1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_224() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_224_0(list);
    return new FileManDD.FileSchema("224", "DENTAL PERSONNEL (AMIS)", "^DENT(224,", List.copyOf(list));
  }

  private static void addFields_225_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION.DIVISION", "stationDivision", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "CARD READER DEVICE", "cardReaderDevice", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TRANSMIT DATA VIA VADATS?", "transmitDataViaVadats", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_225() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_225_0(list);
    return new FileManDD.FileSchema("225", "DENTAL SITE PARAMETERS", "^DENT(225,", List.copyOf(list));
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

  private static void addFields_227_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMMENT NUMBER", "commentNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROVIDER", "provider", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:System", "2:User"), true));
    list.add(new FileManDD.FieldSpec(".04", "SORT ORDER", "sortOrder", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CATEGORY", "category", "SET_OF_CODES", "0", "5", "", List.of("1:Radiographic Findings", "2:Summary Assessment", "3:Treatment Plan", "4:Patient Education", "5:Disposition"), true));
    list.add(new FileManDD.FieldSpec("1", "CANNED COMMENT", "cannedComment", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_227() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_227_0(list);
    return new FileManDD.FileSchema("227", "DENTAL CANNED COMMENTS", "^DENT(227,", List.copyOf(list));
  }

  private static void addFields_228_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ADA CODE", "adaCode", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CTV", "ctv", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FIELD FROM FILE 221", "fieldFromFile221", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATA FOR FILE 221", "dataForFile221", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SUBCATEGORY-1", "subcategory1", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBCATEGORY-2", "subcategory2", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "QUAD RELATED", "quadRelated", "SET_OF_CODES", "0", "8", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "NUM SURFACES", "numSurfaces", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TOOTH RELATED", "toothRelated", "SET_OF_CODES", "0", "10", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "DEFAULT #CANALS", "defaultCanals", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DAS", "das", "SET_OF_CODES", "0", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "PRIMARY", "primary", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "e:EITHER"), false));
    list.add(new FileManDD.FieldSpec(".14", "ARCH", "arch", "SET_OF_CODES", "0", "14", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "TYPE", "type", "SET_OF_CODES", "0", "15", "", List.of("C:VACO", "L:local"), false));
    list.add(new FileManDD.FieldSpec(".16", "VA-DSS GROUP", "vaDssGroup", "POINTER", "0", "16", "228.42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "FLAGS", "flags", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "RVU", "rvu", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TOTAL MAPPED ICD9 DIAGNOSES", "totalMappedIcd9Diagnoses", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "TOTAL MAPPED ICD10 DIAGNOSES", "totalMappedIcd10Diagnoses", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "TP CONDITION", "tpCondition", "POINTER", "1", "11", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "TP AREA", "tpArea", "POINTER", "1", "12", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "TP MATERIAL", "tpMaterial", "POINTER", "1", "13", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "VA COST TO PERFORM", "vaCostToPerform", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "EQUIVALENT PRIVATE COST", "equivalentPrivateCost", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "TEETH#", "teeth", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMIN GUIDELINE", "adminGuideline", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CODING GUIDELINE", "codingGuideline", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT ICD9 DIAGNOSES", "defaultIcd9Diagnoses", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEFAULT ICD10 DIAGNOSES", "defaultIcd10Diagnoses", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_228_0(list);
    return new FileManDD.FileSchema("228", "DENTAL CPT CODE MAPPING", "^DENT(228,", List.copyOf(list));
  }

  private static void addFields_228_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD#", "recordVal", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE CREATED", "dateCreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CREATOR", "creator", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VISIT", "visit", "POINTER", "0", "5", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DAS", "das", "POINTER", "0", "6", "221", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER", "provider", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DISTRIBUTED PROVIDER", "distributedProvider", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GROUP", "group", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "PATIENT TYPE", "patientType", "SET_OF_CODES", "0", "10", "", List.of("I:inpatient", "O:outpatient"), false));
    list.add(new FileManDD.FieldSpec(".11", "LOCATION", "location", "POINTER", "0", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "12", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DAS PATIENT CATEGORY", "dasPatientCategory", "POINTER", "0", "13", "220.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DAS BED SECTION", "dasBedSection", "POINTER", "0", "14", "220.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DAS DIVISION", "dasDivision", "POINTER", "0", "15", "225", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DAS DISPOSITION", "dasDisposition", "SET_OF_CODES", "0", "16", "", List.of("1:In progress", "2:Completed", "3:Terminated", "4:Maintenance"), false));
    list.add(new FileManDD.FieldSpec(".17", "SPECIALTY", "specialty", "POINTER", "0", "17", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DIVISION", "division", "POINTER", "0", "18", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "FILED TO PCE", "filedToPce", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE DELETED", "dateDeleted", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "DELETE PERSON", "deletePerson", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DELETE REASON", "deleteReason", "STRING", "1", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_228_1_0(list);
    return new FileManDD.FileSchema("228.1", "DENTAL HISTORY", "^DENT(228.1,", List.copyOf(list));
  }

  private static void addFields_228_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER", "provider", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ADA CODE", "adaCode", "POINTER", "0", "4", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ADA CODE DESCRIPTION", "adaCodeDescription", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TP RECORD", "tpRecord", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "ASPECT", "aspect", "POINTER", "0", "7", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CHART TYPE", "chartType", "POINTER", "0", "8", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CONDITION", "condition", "POINTER", "0", "9", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "MATERIAL", "material", "POINTER", "0", "10", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "REGION", "region", "POINTER", "0", "11", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "STATUS", "status", "POINTER", "0", "12", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE", "date", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TIME COUNTER", "timeCounter", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "TOOTH NUMBER", "toothNumber", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "SURFACES/ROOTS", "surfacesRoots", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PHASE", "phase", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ISJUVENILE", "isjuvenile", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "CHART NUMBER", "chartNumber", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "VISIBLE", "visible", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "NEXT APPT", "nextAppt", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".22", "GROUP", "group", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "DELETED", "deleted", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "COST", "cost", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "CATEGORY", "category", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "SEQUENCE INDEX", "sequenceIndex", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "PLAQUE INDEX", "plaqueIndex", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "READ ONLY", "readOnly", "SET_OF_CODES", "0", "28", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec(".29", "TYPE", "type", "SET_OF_CODES", "0", "29", "", List.of("1:Transaction", "2:PerioExam", "3:PSR", "4:Head&Neck", "5:Exam"), true));
    list.add(new FileManDD.FieldSpec("1.01", "DATE CREATED", "dateCreated", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "CREATOR", "creator", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE DELETED", "dateDeleted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DELETE PERSON", "deletePerson", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "VISIT DATE", "visitDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ICD-1", "icd1", "POINTER", "1", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "ICD-2", "icd2", "POINTER", "1", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "ICD-3", "icd3", "POINTER", "1", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ICD-4", "icd4", "POINTER", "1", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ICD-5", "icd5", "POINTER", "1", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "CTV", "ctv", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "RVU", "rvu", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "DAS FIELD", "dasField", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "DENTAL ENCOUNTER", "dentalEncounter", "POINTER", "1", "15", "228.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "PRODUCT LINE", "productLine", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "CANAL#", "canal", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.18", "HL7 STATUS", "hl7Status", "SET_OF_CODES", "1", "18", "", List.of("P:pending", "T:transmitted", "C:cancelled", "E:error"), false));
    list.add(new FileManDD.FieldSpec("1.19", "FILED TO PCE", "filedToPce", "SET_OF_CODES", "1", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.201", "DAS DATA", "dasData", "STRING", "1.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.202", "TREATMENT FLAGS", "treatmentFlags", "STRING", "1.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "QUADRANT", "quadrant", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "CLEAN SLATE DATE", "cleanSlateDate", "DATE_FM", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PE EXAM NUMBER", "peExamNumber", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PERIO INFORMATION", "perioInformation", "WORD_PROCESSING", "2.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "PERIO NULLS DATA", "perioNullsData", "WORD_PROCESSING", "2.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "PSR SCORE STRING", "psrScoreString", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "X COORD", "xCoord", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "Y COORD", "yCoord", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "MARKER COLOR", "markerColor", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "MARKER SHAPE", "markerShape", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "MARKER SIZE", "markerSize", "POINTER", "4", "5", "228.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "MASTER", "master", "SET_OF_CODES", "4", "7", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("4.08", "LINK ID", "linkId", "POINTER", "4", "8", "228.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "RESULT", "result", "SET_OF_CODES", "4", "9", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("4.1", "HEADNECK DESCRIPTION", "headneckDescription", "WORD_PROCESSING", "4.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "HISTORY ONLY", "historyOnly", "SET_OF_CODES", "4", "10", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.01", "EDENTULOUS NON PROPHY", "edentulousNonProphy", "SET_OF_CODES", "OHA", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.02", "PLAQUE INDEX", "plaqueIndex2", "SET_OF_CODES", "OHA", "2", "", List.of("0:None", "1:Slight", "2:Moderate", "3:Heavy", "4:Not Recorded"), false));
    list.add(new FileManDD.FieldSpec("5.03", "CARIES RISK", "cariesRisk", "SET_OF_CODES", "OHA", "3", "", List.of("0:Edentulous", "1:Low", "2:Moderate", "3:High", "4:Not Recorded"), false));
    list.add(new FileManDD.FieldSpec("5.04", "ORAL HYGIENE", "oralHygiene", "SET_OF_CODES", "OHA", "4", "", List.of("0:Excellent", "1:Good", "2:Fair", "3:Poor", "4:Not Recorded"), false));
    list.add(new FileManDD.FieldSpec("5.05", "XEROSTOMIA", "xerostomia", "SET_OF_CODES", "OHA", "5", "", List.of("0:None", "1:Slight", "2:Moderate", "3:Significant", "4:Not Recorded"), false));
    list.add(new FileManDD.FieldSpec("5.1", "MANDIBULAR", "mandibular", "SET_OF_CODES", "OCC", "1", "", List.of("0:-", "1:Normal", "2:Prognathic", "3:Retrognathic"), false));
    list.add(new FileManDD.FieldSpec("5.11", "OPEN BITE", "openBite", "SET_OF_CODES", "OCC", "2", "", List.of("0:-", "1:Anterior", "2:Bilateral posterior", "3:Unilateral left posterior", "4:Unilateral right posterior"), false));
    list.add(new FileManDD.FieldSpec("5.12", "CROSS BITE", "crossBite", "SET_OF_CODES", "OCC", "3", "", List.of("0:-", "1:Anterior", "2:Bilateral posterior", "3:Unilateral left posterior", "4:Unilateral right posterior", "5:Anterior with bilateral posterior", "6:Anterior with unilateral left posterior", "7:Anterior with unilateral right posterior"), false));
    list.add(new FileManDD.FieldSpec("5.13", "LEFT MOLAR RELATIONSHIP", "leftMolarRelationship", "SET_OF_CODES", "OCC", "4", "", List.of("0:-", "1:Class I", "2:Class II", "3:Class III"), false));
    list.add(new FileManDD.FieldSpec("5.14", "RIGHT MOLAR RELATIONSHIP", "rightMolarRelationship", "SET_OF_CODES", "OCC", "5", "", List.of("0:-", "1:Class I", "2:Class II", "3:Class III"), false));
    list.add(new FileManDD.FieldSpec("5.15", "LEFT CUSPID RELATIONSHIP", "leftCuspidRelationship", "SET_OF_CODES", "OCC", "6", "", List.of("0:-", "1:Class I", "2:Class II", "3:Class III"), false));
    list.add(new FileManDD.FieldSpec("5.16", "RIGHT CUSPID RELATIONSHIP", "rightCuspidRelationship", "SET_OF_CODES", "OCC", "7", "", List.of("0:-", "1:Class I", "2:Class II", "3:Class III"), false));
    list.add(new FileManDD.FieldSpec("5.17", "OVERBITE", "overbite", "NUMBER", "OCC", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.18", "OVERJET", "overjet", "NUMBER", "OCC", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "PAR HABITS", "parHabits", "SET_OF_CODES", "PAR", "1", "", List.of("1:Yes", "0:No"), false));
  }

  private static void addFields_228_2_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("5.31", "BRUXING", "bruxing", "SET_OF_CODES", "PAR", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.32", "CLENCHING", "clenching", "SET_OF_CODES", "PAR", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.33", "PAR HISTORY", "parHistory", "SET_OF_CODES", "PAR", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.4", "PAR EVIDENCED", "parEvidenced", "SET_OF_CODES", "PARC", "1", "", List.of("1:Yes", "0:None"), false));
    list.add(new FileManDD.FieldSpec("5.41", "ATTRITION", "attrition", "SET_OF_CODES", "PARC", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.42", "ABRASION", "abrasion", "SET_OF_CODES", "PARC", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.43", "EROSION", "erosion", "SET_OF_CODES", "PARC", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.44", "HYPERTROPHY", "hypertrophy", "SET_OF_CODES", "PARC", "5", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.45", "FACETED", "faceted", "SET_OF_CODES", "PARC", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.46", "ABFRACTION", "abfraction", "SET_OF_CODES", "PARC", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.5", "TMJ", "tmj", "SET_OF_CODES", "TMJ", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.51", "TRAUMA", "trauma", "SET_OF_CODES", "TMJ", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.52", "SPONTANEOUS PAIN", "spontaneousPain", "SET_OF_CODES", "TMJ", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.53", "POPPING", "popping", "SET_OF_CODES", "TMJ", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.54", "CLICKING", "clicking", "SET_OF_CODES", "TMJ", "5", "", List.of("1:Yes", "0:None"), false));
    list.add(new FileManDD.FieldSpec("5.55", "PAIN OPENING", "painOpening", "SET_OF_CODES", "TMJ", "6", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.56", "PAIN CHEWING", "painChewing", "SET_OF_CODES", "TMJ", "7", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.57", "LIMITED OPENING", "limitedOpening", "SET_OF_CODES", "TMJ", "8", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("5.7", "MAX INCISAL OPENING", "maxIncisalOpening", "NUMBER", "TMJC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.71", "LEFT LATERAL", "leftLateral", "NUMBER", "TMJC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.72", "RIGHT LATERAL", "rightLateral", "NUMBER", "TMJC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.73", "CLINICAL FINDINGS POPPING", "clinicalFindingsPopping", "SET_OF_CODES", "TMJC", "4", "", List.of("0:-", "1:None", "2:Left", "3:Right", "4:Both"), false));
    list.add(new FileManDD.FieldSpec("5.74", "CLINICAL FINDINGS CLICKING", "clinicalFindingsClicking", "SET_OF_CODES", "TMJC", "5", "", List.of("0:-", "1:None", "2:Left", "3:Right", "4:Both"), false));
    list.add(new FileManDD.FieldSpec("5.75", "CLINICAL FINDINGS PAIN", "clinicalFindingsPain", "SET_OF_CODES", "TMJC", "6", "", List.of("0:-", "1:None", "2:Left", "3:Right", "4:Both"), false));
    list.add(new FileManDD.FieldSpec("5.76", "DEVIATION", "deviation", "SET_OF_CODES", "TMJC", "7", "", List.of("0:-", "1:None", "2:Left", "3:Right"), false));
    list.add(new FileManDD.FieldSpec("6", "PAR OTHER NOTES", "parOtherNotes", "WORD_PROCESSING", "PARWP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PAR CF NOTES", "parCfNotes", "WORD_PROCESSING", "PARCWP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TMJ OTHER NOTES", "tmjOtherNotes", "WORD_PROCESSING", "TMJWP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TMJ CF NOTES", "tmjCfNotes", "WORD_PROCESSING", "TMJCWP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "SOCIAL HISTORY", "socialHistory", "SET_OF_CODES", "SOCH", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("10.02", "SH CIGARETTES", "shCigarettes", "SET_OF_CODES", "SOCH", "2", "", List.of("1:Past", "2:Present", "3:Both Past & Present"), false));
    list.add(new FileManDD.FieldSpec("10.03", "CIGARETTE QUANTITY", "cigaretteQuantity", "NUMBER", "SOCH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "CIGARETTE FREQUENCY", "cigaretteFrequency", "SET_OF_CODES", "SOCH", "4", "", List.of("0:pack year history", "1:packs per day for", "2:packs per week for"), false));
    list.add(new FileManDD.FieldSpec("10.05", "CIGARETTE YEARS", "cigaretteYears", "NUMBER", "SOCH", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "SH PIPE/CIGAR", "shPipeCigar", "SET_OF_CODES", "SOCH", "6", "", List.of("1:Past", "2:Present", "3:Both Past & Present"), false));
    list.add(new FileManDD.FieldSpec("10.07", "PIPE QUANTITY", "pipeQuantity", "NUMBER", "SOCH", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "PIPE FREQUENCY", "pipeFrequency", "SET_OF_CODES", "SOCH", "8", "", List.of("0:times per day for", "1:times per week for", "2:times per month for", "3:times per year for"), false));
    list.add(new FileManDD.FieldSpec("10.09", "PIPE YEARS", "pipeYears", "NUMBER", "SOCH", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "SH SMOKELESS", "shSmokeless", "SET_OF_CODES", "SOCH", "10", "", List.of("1:Past", "2:Present", "3:Both Past & Present"), false));
    list.add(new FileManDD.FieldSpec("10.11", "SMOKELESS QUANTITY", "smokelessQuantity", "NUMBER", "SOCH", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.12", "SMOKELESS FREQUENCY", "smokelessFrequency", "SET_OF_CODES", "SOCH", "12", "", List.of("0:times per day for", "1:times per week for", "2:times per month for", "3:times per year for"), false));
    list.add(new FileManDD.FieldSpec("10.13", "SMOKELESS YEARS", "smokelessYears", "NUMBER", "SOCH", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.14", "SH ALCOHOL", "shAlcohol", "SET_OF_CODES", "SOCH", "14", "", List.of("1:Past", "2:Present", "3:Both Past & Present"), false));
    list.add(new FileManDD.FieldSpec("10.15", "ALCOHOL QUANTITY", "alcoholQuantity", "NUMBER", "SOCH", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.16", "ALCOHOL FREQUENCY", "alcoholFrequency", "SET_OF_CODES", "SOCH", "16", "", List.of("0:drinks per day for", "1:drinks per week for", "2:drinks per month for", "3:drinks per year for"), false));
    list.add(new FileManDD.FieldSpec("10.17", "ALCOHOL YEARS", "alcoholYears", "NUMBER", "SOCH", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "SH DRUG ABUSE", "shDrugAbuse", "SET_OF_CODES", "SHDA", "1", "", List.of("1:Past", "2:Present", "3:Both Past & Present"), false));
    list.add(new FileManDD.FieldSpec("10.31", "SH DRUG ABUSE DESCRIPTION", "shDrugAbuseDescription", "STRING", "SHDA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "SH NOTES", "shNotes", "WORD_PROCESSING", "SHWP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(129);
    addFields_228_2_0(list);
    addFields_228_2_1(list);
    return new FileManDD.FileSchema("228.2", "TREATMENT PLAN TRANSACTION/EXAM", "^DENT(228.2,", List.copyOf(list));
  }

  private static void addFields_228_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HL7 MESSAGE ID", "hl7MessageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CREATE DATE", "createDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMIT EVENT", "transmitEvent", "SET_OF_CODES", "0", "3", "", List.of("1:ADD", "2:DELETE", "3:UPDATE", "4:RETRANSMIT"), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMIT DATE", "transmitDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACKNOWLEDGEMENT", "acknowledgement", "SET_OF_CODES", "0", "5", "", List.of("A:accepted", "R:rejected", "E:error"), false));
    list.add(new FileManDD.FieldSpec(".06", "TRANSACTION ID", "transactionId", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "DENTAL TRANSACTION", "dentalTransaction", "POINTER", "0", "7", "228.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DENTAL FEE BASIS", "dentalFeeBasis", "POINTER", "0", "8", "228.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "APPLICATION ACK", "applicationAck", "SET_OF_CODES", "0", "9", "", List.of("1:AAC", "2:HDR"), false));
    list.add(new FileManDD.FieldSpec(".1", "PARENT HL7 MSG ID", "parentHl7MsgId", "POINTER", "0", "10", "228.25", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_228_25_0(list);
    return new FileManDD.FileSchema("228.25", "DES/HL7 TRANSMISSION", "^DENT(228.25,", List.copyOf(list));
  }

  private static void addFields_228_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:AREA", "2:ASPECT", "3:CHART_TYPE", "4:CONDITION", "5:MATERIAL", "6:SOFT_TISSUE_SIZE", "7:TRAN_STATUS"), false));
    list.add(new FileManDD.FieldSpec(".03", "VALUE", "value", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_228_3_0(list);
    return new FileManDD.FileSchema("228.3", "TREATMENT PLAN CONSTANT DATA", "^DENT(228.3,", List.copyOf(list));
  }

  private static void addFields_228_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TOOTH NUM", "toothNum", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRIMARY TOOTH CODE", "primaryToothCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ANTERIOR", "anterior", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "QUADRANT", "quadrant", "SET_OF_CODES", "0", "4", "", List.of("1:UR", "2:UL", "3:LL", "4:LR"), false));
    list.add(new FileManDD.FieldSpec(".05", "ROOTS", "roots", "SET_OF_CODES", "0", "5", "", List.of("1:ONE", "2:TWO", "3:THREE", "4:FOUR"), false));
  }

  private static FileManDD.FileSchema buildSchema_228_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_228_4_0(list);
    return new FileManDD.FileSchema("228.4", "TOOTH", "^DENT(228.4,", List.copyOf(list));
  }

  private static void addFields_228_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DAS FIELD", "dasField", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_228_42_0(list);
    return new FileManDD.FileSchema("228.42", "DENTAL GROUPING FOR VA-DSS", "^DENT(228.42,", List.copyOf(list));
  }

  private static void addFields_228_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION UID", "transactionUid", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CREATE DATE", "createDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CREATE PERSON", "createPerson", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FACILITY NUMBER", "facilityNumber", "POINTER", "0", "5", "225", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT CATEGORY", "patientCategory", "POINTER", "0", "6", "220.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE AUTHORIZED FOR TREATMENT", "dateAuthorizedForTreatment", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TOTAL COST", "totalCost", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE DELETED", "dateDeleted", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DELETE PERSON", "deletePerson", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DELETE REASON", "deleteReason", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HL7 STATUS", "hl7Status", "SET_OF_CODES", "0", "12", "", List.of("P:pending", "T:transmitted", "C:canceled", "E:error"), false));
  }

  private static FileManDD.FileSchema buildSchema_228_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_228_5_0(list);
    return new FileManDD.FileSchema("228.5", "DENTAL FEE BASIS EXTRACT", "^DENT(228.5,", List.copyOf(list));
  }

  private static void addFields_228_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DENTAL PATIENT", "dentalPatient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOOTH", "tooth", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NOTE TYPE", "noteType", "SET_OF_CODES", "0", "4", "", List.of("0:UNKNOWN", "1:PATIENT", "2:TOOTH", "3:NON-TOOTH", "4:SEQUENCING", "5:COVER PAGE"), false));
    list.add(new FileManDD.FieldSpec("1", "NOTE", "note", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_228_6_0(list);
    return new FileManDD.FileSchema("228.6", "DENTAL TP NOTES", "^DENT(228.6,", List.copyOf(list));
  }

  private static void addFields_228_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD#", "recordVal", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROVIDER", "provider", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RESERVE DATE", "reserveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION DATA", "transactionData", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_228_7_0(list);
    return new FileManDD.FileSchema("228.7", "DENTAL TP RESERVE", "^DENT(228.7,", List.copyOf(list));
  }

  private static void addFields_228_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTERED CODE", "enteredCode", "POINTER", "0", "1", "228", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CHECK CODE", "checkCode", "POINTER", "0", "2", "228", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NUMBER OF DAYS", "numberOfDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SAME PROVIDER", "sameProvider", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "SAME AREA", "sameArea", "SET_OF_CODES", "0", "5", "", List.of("T:Tooth", "Q:Quad", "A:Arch"), false));
    list.add(new FileManDD.FieldSpec(".06", "MSG TYPE", "msgType", "SET_OF_CODES", "0", "6", "", List.of("E:Error", "W:Warn"), false));
    list.add(new FileManDD.FieldSpec(".07", "CODING REVIEW", "codingReview", "SET_OF_CODES", "0", "7", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE", "message", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_228_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_228_8_0(list);
    return new FileManDD.FileSchema("228.8", "DENTAL CODING CHECKS", "^DENT(228.8,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(228) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String adaCode,
      String inactiveDate,
      String ctv,
      String fieldFromFile221,
      String dataForFile221,
      String subcategory1,
      String subcategory2,
      String quadRelated,
      String numSurfaces,
      String toothRelated,
      Double defaultCanals,
      String das,
      String primary,
      String arch,
      String type,
      String vaDssGroup,
      String flags,
      Double rvu,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "228",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (adaCode != null && !adaCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, adaCode);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, inactiveDate);
      if (ctv != null && !ctv.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, ctv);
      if (fieldFromFile221 != null && !fieldFromFile221.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, fieldFromFile221);
      if (dataForFile221 != null && !dataForFile221.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, dataForFile221);
      if (subcategory1 != null && !subcategory1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, subcategory1);
      if (subcategory2 != null && !subcategory2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, subcategory2);
      if (quadRelated != null && !quadRelated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, quadRelated);
      if (numSurfaces != null && !numSurfaces.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, numSurfaces);
      if (toothRelated != null && !toothRelated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, toothRelated);
      if (defaultCanals != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(defaultCanals));
      if (das != null && !das.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, das);
      if (primary != null && !primary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, primary);
      if (arch != null && !arch.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, arch);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, type);
      if (vaDssGroup != null && !vaDssGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, vaDssGroup);
      if (flags != null && !flags.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, flags);
      if (rvu != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(rvu));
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
      return new State(id, "DENT", 58, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dent-58-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dent-58-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dent-58-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DENT58Entity(EventSourcedEntityContext context) {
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

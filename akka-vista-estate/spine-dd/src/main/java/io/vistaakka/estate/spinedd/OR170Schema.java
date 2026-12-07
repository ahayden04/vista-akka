package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: OR | Name: ORDER ENTRY/RESULTS REPORTING | ^DIC(9.4) IEN: 170 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 76 (76 with live ^DD schemas, 1028 total ^DD fields)
 */
public final class OR170Schema {
  private OR170Schema() {}

  public static final String PRIMARY_FILE_NUM = "102.4";
  public static final int DD_FILES_TYPED = 76;
  public static final int DD_FIELDS_TYPED = 1028;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("100", buildSchema_100());
    map.put("100.01", buildSchema_100_01());
    map.put("100.02", buildSchema_100_02());
    map.put("100.03", buildSchema_100_03());
    map.put("100.04", buildSchema_100_04());
    map.put("100.05", buildSchema_100_05());
    map.put("100.1", buildSchema_100_1());
    map.put("100.2", buildSchema_100_2());
    map.put("100.21", buildSchema_100_21());
    map.put("100.22", buildSchema_100_22());
    map.put("100.23", buildSchema_100_23());
    map.put("100.24", buildSchema_100_24());
    map.put("100.3", buildSchema_100_3());
    map.put("100.4", buildSchema_100_4());
    map.put("100.5", buildSchema_100_5());
    map.put("100.6", buildSchema_100_6());
    map.put("100.7", buildSchema_100_7());
    map.put("100.8", buildSchema_100_8());
    map.put("100.9", buildSchema_100_9());
    map.put("100.95", buildSchema_100_95());
    map.put("100.953", buildSchema_100_953());
    map.put("100.97", buildSchema_100_97());
    map.put("100.98", buildSchema_100_98());
    map.put("100.99", buildSchema_100_99());
    map.put("101", buildSchema_101());
    map.put("101.11", buildSchema_101_11());
    map.put("101.13", buildSchema_101_13());
    map.put("101.15", buildSchema_101_15());
    map.put("101.22", buildSchema_101_22());
    map.put("101.24", buildSchema_101_24());
    map.put("101.3", buildSchema_101_3());
    map.put("101.41", buildSchema_101_41());
    map.put("101.42", buildSchema_101_42());
    map.put("101.43", buildSchema_101_43());
    map.put("101.44", buildSchema_101_44());
    map.put("101.45", buildSchema_101_45());
    map.put("101.51", buildSchema_101_51());
    map.put("101.52", buildSchema_101_52());
    map.put("101.62", buildSchema_101_62());
    map.put("101.71", buildSchema_101_71());
    map.put("101.73", buildSchema_101_73());
    map.put("101.74", buildSchema_101_74());
    map.put("101.75", buildSchema_101_75());
    map.put("101.76", buildSchema_101_76());
    map.put("101.77", buildSchema_101_77());
    map.put("102.21", buildSchema_102_21());
    map.put("102.22", buildSchema_102_22());
    map.put("102.23", buildSchema_102_23());
    map.put("102.24", buildSchema_102_24());
    map.put("102.3", buildSchema_102_3());
    map.put("102.4", buildSchema_102_4());
    map.put("102.91", buildSchema_102_91());
    map.put("103", buildSchema_103());
    map.put("200", buildSchema_200());
    map.put("860.1", buildSchema_860_1());
    map.put("860.2", buildSchema_860_2());
    map.put("860.3", buildSchema_860_3());
    map.put("860.4", buildSchema_860_4());
    map.put("860.5", buildSchema_860_5());
    map.put("860.6", buildSchema_860_6());
    map.put("860.7", buildSchema_860_7());
    map.put("860.8", buildSchema_860_8());
    map.put("860.9", buildSchema_860_9());
    map.put("861", buildSchema_861());
    map.put("863", buildSchema_863());
    map.put("863.1", buildSchema_863_1());
    map.put("863.2", buildSchema_863_2());
    map.put("863.3", buildSchema_863_3());
    map.put("863.4", buildSchema_863_4());
    map.put("863.5", buildSchema_863_5());
    map.put("863.6", buildSchema_863_6());
    map.put("863.7", buildSchema_863_7());
    map.put("863.8", buildSchema_863_8());
    map.put("863.9", buildSchema_863_9());
    map.put("864", buildSchema_864());
    map.put("864.1", buildSchema_864_1());
    return Map.copyOf(map);
  }

  private static void addFields_100_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER #", "order", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OBJECT OF ORDER", "objectOfOrder", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ORDERABLE ITEMS", "orderableItems", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "UAP Reviewed?", "uapReviewed", "SET_OF_CODES", ".61", "1", "", List.of("0:NO", "1:YES", "C:cont", "D:dc", "G:chg", "N:new", "R:renew"), false));
    list.add(new FileManDD.FieldSpec(".62", "UAP Last Reviewed", "uapLastReviewed", "DATE_FM", ".61", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".63", "UAP Last Reviewed By", "uapLastReviewedBy", "POINTER", ".61", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "ORDER ACTIONS", "orderActions", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "ORDER CHECKS", "orderChecks", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CURRENT AGENT/PROVIDER", "currentAgentProvider", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIALOG", "dialog", "POINTER", "0", "5", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "WHO ENTERED", "whoEntered", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WHEN ENTERED", "whenEntered", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "RESPONSES", "responses", "MULTIPLE", "4.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "POINTER", "3", "3", "100.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ORDER DIAGNOSES", "orderDiagnoses", "MULTIPLE", "5.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PATIENT LOCATION", "patientLocation", "POINTER", "0", "10", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ITEM ORDERED", "itemOrdered", "POINTER", "3", "4", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VEILED", "veiled", "SET_OF_CODES", "3", "8", "", List.of("1:VEILED", "0:UNVEILED"), false));
    list.add(new FileManDD.FieldSpec("8.1", "TYPE", "type", "SET_OF_CODES", "3", "11", "", List.of("0:STANDARD", "1:EDIT", "2:RENEW", "4:HOLD", "6:DISCONTINUE", "B:BCMA", "C:COPY", "X:TRANSFER", "P:PACKAGE"), false));
    list.add(new FileManDD.FieldSpec("9", "REPLACED ORDER", "replacedOrder", "POINTER", "3", "5", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "REPLACEMENT ORDER", "replacementOrder", "POINTER", "3", "6", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PATIENT CLASS", "patientClass", "SET_OF_CODES", "0", "12", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("11", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "13", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PACKAGE", "packageVal", "POINTER", "0", "14", "9.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "COST", "cost", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SIGNATURE REQUIRED", "signatureRequired", "SET_OF_CODES", "0", "16", "", List.of("0:NONE", "1:ORELSE", "2:ORES"), false));
    list.add(new FileManDD.FieldSpec("15", "EVENT", "event", "POINTER", "0", "17", "100.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PATIENT APPOINTMENT", "patientAppointment", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CHILDREN", "children", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "START DATE", "startDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "STOP DATE", "stopDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TO", "to", "POINTER", "0", "11", "100.98", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "CURRENT ACTION", "currentAction", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE OF LAST ACTIVITY", "dateOfLastActivity", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "GRACE DAYS BEFORE PURGE", "graceDaysBeforePurge", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PACKAGE REFERENCE", "packageReference", "STRING", "4", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALERT ON RESULTS", "alertOnResults", "POINTER", "3", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PARENT", "parent", "POINTER", "3", "9", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "LAPSED DATE/TIME", "lapsedDateTime", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SERVICE CONNECTED CONDITION", "serviceConnectedCondition", "SET_OF_CODES", "5", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "MST", "mst", "SET_OF_CODES", "5", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "5", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "5", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("55", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "5", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("56", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "5", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "5", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("58", "SHIPBOARD HAZARD", "shipboardHazard", "SET_OF_CODES", "5", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "NATURE OF DC", "natureOfDc", "POINTER", "6", "1", "100.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DC'ed BY", "dcEdBy", "POINTER", "6", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "DC DATE/TIME", "dcDateTime", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DC REASON", "dcReason", "POINTER", "6", "4", "100.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DC REASON TEXT", "dcReasonText", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "COMPLETED", "completed", "DATE_FM", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "COMPLETED BY", "completedBy", "POINTER", "6", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DC EVENT", "dcEvent", "POINTER", "6", "8", "100.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "DC ORIGINAL ORDER", "dcOriginalOrder", "SET_OF_CODES", "6", "9", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("70", "ORDER TRANSFERS", "orderTransfers", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "RESULTS DATE/TIME", "resultsDateTime", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "ABNORMAL RESULTS", "abnormalResults", "SET_OF_CODES", "7", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("73", "FINDINGS", "findings", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "BA SERVICE CONNECTED CONDITION", "baServiceConnectedCondition", "SET_OF_CODES", "5.2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("91", "BA MILITARY SEXUAL TRAUMA", "baMilitarySexualTrauma", "SET_OF_CODES", "5.2", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("92", "BA AGENT ORANGE EXPOSURE", "baAgentOrangeExposure", "SET_OF_CODES", "5.2", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("93", "BA IONIZING RADIATION EXPOSURE", "baIonizingRadiationExposure", "SET_OF_CODES", "5.2", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("94", "BA SOUTHWEST ASIA CONDITIONS", "baSouthwestAsiaConditions", "SET_OF_CODES", "5.2", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("95", "BA HEAD AND/OR NECK CANCER", "baHeadAndOrNeckCancer", "SET_OF_CODES", "5.2", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("96", "BA COMBAT VETERAN", "baCombatVeteran", "SET_OF_CODES", "5.2", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("97", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "5.5", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "BA SHIPBOARD HAZARD", "baShipboardHazard", "SET_OF_CODES", "5.2", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("110", "TEMPORARY DEA# STORAGE", "temporaryDeaStorage", "STRING", "11.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "SPECIAL AUTHORITIES", "specialAuthorities", "MULTIPLE", "112", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(71);
    addFields_100_0(list);
    return new FileManDD.FileSchema("100", "ORDER", "^OR(100,", List.copyOf(list));
  }

  private static void addFields_100_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ABBREVIATION", "abbreviation", "STRING", ".1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_100_01_0(list);
    return new FileManDD.FileSchema("100.01", "ORDER STATUS", "^ORD(100.01,", List.copyOf(list));
  }

  private static void addFields_100_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "NON-INTERACTIVE", "nonInteractive", "SET_OF_CODES", "0", "3", "", List.of("0:INTERACTIVE", "1:NON-INTERACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "FRONT/BACKDOOR", "frontBackdoor", "SET_OF_CODES", "0", "5", "", List.of("F:frontdoor", "B:backdoor", "X:both"), false));
    list.add(new FileManDD.FieldSpec(".06", "DC ONLY", "dcOnly", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "CREATE ACTION", "createAction", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "PRINT CHART COPY", "printChartCopy", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "PRINT DAILY SUMMARY", "printDailySummary", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "DEFAULT SIGNATURE STATUS", "defaultSignatureStatus", "SET_OF_CODES", "1", "4", "", List.of("0:ON CHART w/written orders", "1:ELECTRONIC", "2:NOT SIGNED", "3:NOT REQUIRED", "4:ON CHART w/printed orders", "5:NOT REQUIRED due to cancel", "6:SERVICE CORRECTION to signed order"), false));
    list.add(new FileManDD.FieldSpec(".15", "PRINT WORK COPY", "printWorkCopy", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "INCLUDE IN ACTIVE ORDERS", "includeInActiveOrders", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_100_02_0(list);
    return new FileManDD.FileSchema("100.02", "NATURE OF ORDER", "^ORD(100.02,", List.copyOf(list));
  }

  private static void addFields_100_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "PACKAGE", "packageVal", "POINTER", "0", "5", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CODE", "code", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NATURE OF ACTIVITY", "natureOfActivity", "POINTER", "0", "7", "100.02", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "MESSAGE STATUS", "messageStatus", "POINTER", "0", "8", "100.01", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_100_03_0(list);
    return new FileManDD.FileSchema("100.03", "ORDER REASON", "^ORD(100.03,", List.copyOf(list));
  }

  private static void addFields_100_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("A:ALLERGY", "O:ORDER CHECK", "B:BOTH", "R:REMOTE COMMENT"), true));
    list.add(new FileManDD.FieldSpec(".04", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_100_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_100_04_0(list);
    return new FileManDD.FileSchema("100.04", "ORDER CHECK OVERRIDE REASONS", "^ORD(100.04,", List.copyOf(list));
  }

  private static void addFields_100_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER", "order", "POINTER", "0", "1", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "POINTER", "0", "2", "100.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OCCURRENCE", "occurrence", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OCCURRENCE DATE/TIME", "occurrenceDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER CHECK", "orderCheck", "POINTER", "1", "1", "100.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CLINICAL DANGER LEVEL", "clinicalDangerLevel", "SET_OF_CODES", "1", "2", "", List.of("1:HIGH", "2:MODERATE", "3:LOW"), false));
    list.add(new FileManDD.FieldSpec("7", "OVERRIDE REASON", "overrideReason", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ORDER CHECK MESSAGE", "orderCheckMessage", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PHARMACIST OVERRIDE COMMENTS", "pharmacistOverrideComments", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PHARMACIST", "pharmacist", "POINTER", "11", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "PHARMACIST COMMENTS DATE/TIME", "pharmacistCommentsDateTime", "DATE_FM", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "MONOGRAPH", "monograph", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MONOGRAPH TERM", "monographTerm", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DRUG ALLERGIES", "drugAllergies", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DISPENSE DRUGS", "dispenseDrugs", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "GROUP ONE PHARMACY ORDERS", "groupOnePharmacyOrders", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "GROUP TWO PHARMACY ORDERS", "groupTwoPharmacyOrders", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "INTERVENTION", "intervention", "POINTER", "8", "1", "9009032.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CLOZAPINE DISPENSING FREQUENCY", "clozapineDispensingFrequency", "SET_OF_CODES", "8", "2", "", List.of("W:WEEKLY", "B:BI-WEEKLY", "M:MONTHLY"), false));
    list.add(new FileManDD.FieldSpec("83", "DRUG INTERACTION SEVERITY", "drugInteractionSeverity", "SET_OF_CODES", "8", "3", "", List.of("C:CRITICAL", "S:SIGNIFICANT"), false));
    list.add(new FileManDD.FieldSpec("84", "DATABASE", "database", "SET_OF_CODES", "8", "4", "", List.of("C:COTS", "V:VISTA"), false));
    list.add(new FileManDD.FieldSpec("85", "CROC OI", "crocOi", "POINTER", "12", "1", "101.43", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "CROC RULE", "crocRule", "POINTER", "12", "2", "801.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "CLOZAPINE LAB RESULTS", "clozapineLabResults", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLINICAL EFFECTS", "clinicalEffects", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_100_05_0(list);
    return new FileManDD.FileSchema("100.05", "ORDER CHECK INSTANCES", "^ORD(100.05,", List.copyOf(list));
  }

  private static void addFields_100_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COUNT", "count", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PACKAGE", "packageVal", "POINTER", "0", "3", "9.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_100_1_0(list);
    return new FileManDD.FileSchema("100.1", "ORDER STATISTICS", "^OR(100.1,", List.copyOf(list));
  }

  private static void addFields_100_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY", "activity", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EVENT", "event", "POINTER", "0", "2", "100.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMISSION", "admission", "POINTER", "0", "3", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDER", "order", "POINTER", "0", "4", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CREATED ON", "createdOn", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CREATED BY", "createdBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PATIENT MOVEMENT", "patientMovement", "POINTER", "1", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AUTO-DC RULE", "autoDcRule", "POINTER", "1", "3", "100.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SURGERY", "surgery", "POINTER", "1", "4", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PARENT", "parent", "POINTER", "1", "5", "100.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RELEASED ORDERS", "releasedOrders", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DISCONTINUED ORDERS", "discontinuedOrders", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_100_2_0(list);
    return new FileManDD.FileSchema("100.2", "OE/RR PATIENT EVENT", "^ORE(100.2,", List.copyOf(list));
  }

  private static void addFields_100_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "UPPER CASE", "upperCase", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("P:PERSONAL PATIENT", "TA:TEAM PATIENT AUTOLINKED", "TM:TEAM PATIENT MANUAL", "MRAL:MANUAL REMOVAL/AUTOLINK ADDITION"), true));
    list.add(new FileManDD.FieldSpec("1.5", "DEVICE", "device", "POINTER", "0", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.65", "CREATION D/T", "creationDT", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "SUBSCRIBE", "subscribe", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AUTOLINK", "autolink", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MEMBER", "member", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VISIBILITY", "visibility", "SET_OF_CODES", "11", "1", "", List.of("0:OWNER", "1:ALLUSERS"), true));
    list.add(new FileManDD.FieldSpec("12.1", "LAST UPDATED D/T", "lastUpdatedDT", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "CURATOR", "curator", "POINTER", "12", "2", "VARIABLE", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_100_21_0(list);
    return new FileManDD.FileSchema("100.21", "OE/RR LIST", "^OR(100.21,", List.copyOf(list));
  }

  private static void addFields_100_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT CAPTION", "defaultCaption", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EXAMPLE ENTRY", "exampleEntry", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "VARIABLE", "variable", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORMATTING FUNCTION", "formattingFunction", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("0:COMPILE", "1:EXECUTE"), false));
    list.add(new FileManDD.FieldSpec(".07", "PACKAGE RESTRICTION", "packageRestriction", "POINTER", "0", "7", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CODE FOR SETTING VARIABLE", "codeForSettingVariable", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WORD PROCESSING", "wordProcessing", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_100_22_0(list);
    return new FileManDD.FileSchema("100.22", "OE/RR PRINT FIELDS", "^ORD(100.22,", List.copyOf(list));
  }

  private static void addFields_100_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "ROWS", "rows", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "COLUMNS", "columns", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ORDER TEXT LENGTH", "orderTextLength", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SINGLE", "single", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "FIELDS", "fields", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPILED CODE", "compiledCode", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SCREEN", "screen", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SILENT CODE", "silentCode", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_100_23_0(list);
    return new FileManDD.FileSchema("100.23", "OE/RR PRINT FORMATS", "^ORD(100.23,", List.copyOf(list));
  }

  private static void addFields_100_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMBINATION ITEM", "combinationItem", "MULTIPLE", ".01", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_100_24_0(list);
    return new FileManDD.FileSchema("100.24", "OE/RR PT SEL COMBO", "^OR(100.24,", List.copyOf(list));
  }

  private static void addFields_100_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OCCURRENCE", "occurrence", "SET_OF_CODES", "0", "5", "", List.of("C:CANCELLED", "AC:ACCEPTED_CANCELLED", "RT:RTCLICK_CANCELLED", "CH:CHANGED"), false));
    list.add(new FileManDD.FieldSpec(".06", "PACKAGE", "packageVal", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ORDER NUMBER", "orderNumber", "POINTER", "0", "7", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "START DATE", "startDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDERABLE ITEMS", "orderableItems", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDER CHECKS", "orderChecks", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDER DATA", "orderData", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_100_3_0(list);
    return new FileManDD.FileSchema("100.3", "CANCELLED ORDERS AND ORDER CHECKS", "^OR(100.3,", List.copyOf(list));
  }

  private static void addFields_100_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ION", "ion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DUZ", "duz", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR TYPE", "errorType", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TASK", "task", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ERROR TEXT", "errorText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_100_4_0(list);
    return new FileManDD.FileSchema("100.4", "OE/RR ERRORS", "^ORYX(\"ORERR\",", List.copyOf(list));
  }

  private static void addFields_100_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "SHORT NAME", "shortName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATED", "inactivated", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "ACTIVATION HISTORY", "activationHistory", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF EVENT", "typeOfEvent", "SET_OF_CODES", "0", "2", "", List.of("A:ADMISSION", "T:TRANSFER", "D:DISCHARGE", "O:O.R.", "M:MANUAL RELEASE"), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "EVENT ORDER DIALOG", "eventOrderDialog", "POINTER", "0", "4", "101.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER SET/MENU", "orderSetMenu", "POINTER", "0", "5", "101.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAPSE IN #DAYS", "lapseInDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MAS MOVEMENT TYPE", "masMovementType", "POINTER", "0", "7", "405.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DISPLAY TEXT", "displayText", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "ORDERING PARAMETERS LOCATION", "orderingParametersLocation", "POINTER", "0", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INCLUDED TREATING SPECIALTIES", "includedTreatingSpecialties", "MULTIPLE", "TS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INCLUDED LOCATIONS", "includedLocations", "MULTIPLE", "LOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "EDIT HISTORY", "editHistory", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COPY ACTIVE ORDERS", "copyActiveOrders", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "PARENT", "parent", "POINTER", "0", "12", "100.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_100_5_0(list);
    return new FileManDD.FileSchema("100.5", "OE/RR RELEASE EVENTS", "^ORD(100.5,", List.copyOf(list));
  }

  private static void addFields_100_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATED", "inactivated", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "ACTIVATION HISTORY", "activationHistory", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF EVENT", "typeOfEvent", "SET_OF_CODES", "0", "2", "", List.of("A:ADMISSION", "T:TRANSFER", "D:DISCHARGE", "S:SPECIALTY TRANSFER", "O:O.R."), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DC REASON", "dcReason", "POINTER", "0", "4", "100.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY TEXT", "displayText", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "EXCEPT FROM OBSERVATION", "exceptFromObservation", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:IF READMITTING", "2:YES"), false));
    list.add(new FileManDD.FieldSpec("30", "MAS MOVEMENT TYPES", "masMovementTypes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "EXCLUDED TREATING SPECIALTIES", "excludedTreatingSpecialties", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "INCLUDED LOCATIONS", "includedLocations", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "INCLUDED DIVISIONS", "includedDivisions", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "INCLUDED PACKAGES", "includedPackages", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "EXCLUDED ORDERABLE ITEMS", "excludedOrderableItems", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "EDIT HISTORY", "editHistory", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EXCLUDED DISPLAY GROUP", "excludedDisplayGroup", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_100_6_0(list);
    return new FileManDD.FileSchema("100.6", "OE/RR AUTO-DC RULES", "^ORD(100.6,", List.copyOf(list));
  }

  private static void addFields_100_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENABLE EPCS?", "enableEpcs", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("1", "ENABLED USERS", "enabledUsers", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_100_7_0(list);
    return new FileManDD.FileSchema("100.7", "OE/RR EPCS PARAMETERS", "^ORD(100.7,", List.copyOf(list));
  }

  private static void addFields_100_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_100_8_0(list);
    return new FileManDD.FileSchema("100.8", "ORDER CHECKS", "^ORD(100.8,", List.copyOf(list));
  }

  private static void addFields_100_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE ID", "packageId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE TEXT", "messageText", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "MESSAGE TYPE", "messageType", "SET_OF_CODES", "0", "4", "", List.of("PKG:PACKAGE PROVIDES A VARIABLE MESSAGE", "NOT:NOTIFICATION FILE PROVIDES MESSAGE"), true));
    list.add(new FileManDD.FieldSpec(".05", "ACTION FLAG", "actionFlag", "SET_OF_CODES", "0", "5", "", List.of("I:INFORMATION ONLY", "R:RUN ROUTINE"), true));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY POINT", "entryPoint", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ROUTINE NAME", "routineName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NON-MENU TYPE OPTION ACTION", "nonMenuTypeOptionAction", "POINTER", "1", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "RELATED PACKAGE", "relatedPackage", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROCESSING FLAGS", "processingFlags", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "STRING", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "FOLLOW-UP TYPE", "followUpType", "SET_OF_CODES", "3", "2", "", List.of("0:REPORT", "1:COSIGN_PN", "2:EXPIRING_ORDER", "3:FLAGGED_ORDER", "4:ORDER", "5:UNLINKED", "6:NEW_CONSULT", "7:NEW_ORDER", "8:COSIGN_ORDER", "9:ES_ORDER", "10:UNSIGN_PN", "11:UNVERIFIED_MED"), false));
    list.add(new FileManDD.FieldSpec("6.1", "PROCESS AS SMART NOTIFICATION", "processAsSmartNotification", "SET_OF_CODES", "6", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.2", "NOTE TITLE", "noteTitle", "POINTER", "6", "2", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "ALLOW ADDENDUM", "allowAddendum", "SET_OF_CODES", "6", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.4", "TIU OBJECT", "tiuObject", "POINTER", "6", "4", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEPENDENT ALERTS", "dependentAlerts", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_100_9_0(list);
    return new FileManDD.FileSchema("100.9", "OE/RR NOTIFICATIONS", "^ORD(100.9,", List.copyOf(list));
  }

  private static void addFields_100_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "LAST4", "last4", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QUICK ORDER", "quickOrder", "POINTER", "0", "4", "101.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("P:PRIMARY DRUG", "A:ALTERNATIVE DRUG"), false));
    list.add(new FileManDD.FieldSpec("6", "LOCATION", "location", "POINTER", "0", "7", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ORDER", "order", "POINTER", "0", "8", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DRUG", "drug", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PATIENT DFN", "patientDfn", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_100_95_0(list);
    return new FileManDD.FileSchema("100.95", "QUICK ORDER AUDIT", "^OR(100.95,", List.copyOf(list));
  }

  private static void addFields_100_953_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GROUP NAME", "groupName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_953() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_100_953_0(list);
    return new FileManDD.FileSchema("100.953", "QUICK ORDER DIVISION GROUPS", "^OR(100.953,", List.copyOf(list));
  }

  private static void addFields_100_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CREATED", "created", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WHEN", "when", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WHO", "who", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "XQAID", "xqaid", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TITLE", "title", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BODY", "body", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FIRED", "fired", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PLACER ORDER #", "placerOrder", "POINTER", "4", "1", "100", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_100_97_0(list);
    return new FileManDD.FileSchema("100.97", "SCHEDULED ALERTS", "^OR(100.97,", List.copyOf(list));
  }

  private static void addFields_100_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEMBER", "member", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MIXED NAME", "mixedName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SHORT NAME", "shortName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DEFAULT DIALOG", "defaultDialog", "POINTER", "0", "4", "101.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SECURITY KEY", "securityKey", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_100_98_0(list);
    return new FileManDD.FileSchema("100.98", "DISPLAY GROUP", "^ORD(100.98,", List.copyOf(list));
  }

  private static void addFields_100_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CURRENT ORDER #", "currentOrder", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYSTEM PARAMETERS", "systemParameters", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TREATING SPECIALTY", "treatingSpecialty", "SET_OF_CODES", "0", "3", "", List.of("0:NOT ASK", "1:ASK"), false));
    list.add(new FileManDD.FieldSpec("3.01", "OR3 CONVERSION COMPLETE?", "or3ConversionComplete", "SET_OF_CODES", "CONV", "1", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("3.02", "OR3 INPATIENT CONVERSION START", "or3InpatientConversionStart", "DATE_FM", "CONV", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.03", "OR3 INPATIENT CONVERSION STOP", "or3InpatientConversionStop", "DATE_FM", "CONV", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.04", "OR3 INPATIENT LOCATION UP TO", "or3InpatientLocationUpTo", "STRING", "CONV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "OR3 INPATIENT DFN UP TO", "or3InpatientDfnUpTo", "POINTER", "CONV", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "OR3 BACKGROUND JOB START", "or3BackgroundJobStart", "DATE_FM", "CONV", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.07", "OR3 BACKGROUND JOB STOP", "or3BackgroundJobStop", "DATE_FM", "CONV", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.08", "OR3 BACKGROUND JOB STAGE", "or3BackgroundJobStage", "NUMBER", "CONV", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "OR3 BACKGROUND JOB UP TO", "or3BackgroundJobUpTo", "STRING", "CONV", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "OR3 BACKGROUND JOB TASK", "or3BackgroundJobTask", "NUMBER", "CONV", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "OR3 BACKGROUND JOB STOP?", "or3BackgroundJobStop2", "SET_OF_CODES", "CONV", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3.12", "OR3 PATIENTS CONVERTED", "or3PatientsConverted", "NUMBER", "CONV", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADD MENU DEFAULT", "addMenuDefault", "POINTER", "0", "9", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PACKAGE PARAMETERS", "packageParameters", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SHOW STATUS DESCRIPTION", "showStatusDescription", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "SHOW PATIENT NAME", "showPatientName", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE ORDERS CONTEXT HOURS", "activeOrdersContextHours", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REVIEW ON PATIENT MVMT", "reviewOnPatientMvmt", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "SINGLE USER/SUSPEND FILER", "singleUserSuspendFiler", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "INITIALS ON SUMMARY", "initialsOnSummary", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "DEFAULT PROVIDER", "defaultProvider", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "LAST PURGE DATE", "lastPurgeDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LAST ORDER PURGED", "lastOrderPurged", "POINTER", "0", "6", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ERROR DAYS", "errorDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DEBUG", "debug", "SET_OF_CODES", "0", "8", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("17", "INSTALLATION FLAG", "installationFlag", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CONFIRM PROVIDER", "confirmProvider", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES (Default NO)", "2:YES (Exclude ORES)", "3:YES (Default YES)"), false));
    list.add(new FileManDD.FieldSpec("19", "SHOW LAB #", "showLab", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "PACKAGE SITE PARAMETERS", "packageSiteParameters", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ELECTRONIC SIGNATURE", "electronicSignature", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "ELECTRONIC RECORD", "electronicRecord", "SET_OF_CODES", "2", "2", "", List.of("0:NO", "1:YES", "2:YES (ALLOW S.O.C.)", "3:YES (ALLOW S.O.C & WRITTEN)", "4:YES (Exempt Service Entered)"), false));
    list.add(new FileManDD.FieldSpec("23", "UNSIGNED ORDERS SCREEN", "unsignedOrdersScreen", "SET_OF_CODES", "2", "3", "", List.of("0:All", "1:Select"), false));
    list.add(new FileManDD.FieldSpec("24", "NEW ORDERS DEFAULT - PROVIDER", "newOrdersDefaultProvider", "SET_OF_CODES", "2", "4", "", List.of("0:ACCEPT ORDERS", "1:SIGN & RELEASE"), false));
    list.add(new FileManDD.FieldSpec("25", "HOSPITAL SITE", "hospitalSite", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "CHART COPY FORMAT", "chartCopyFormat", "POINTER", "2", "6", "100.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CHART COPY HEADER", "chartCopyHeader", "POINTER", "2", "7", "100.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CHART COPY FOOTER", "chartCopyFooter", "POINTER", "2", "8", "100.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "EXPAND CONTINUOUS ORDERS", "expandContinuousOrders", "SET_OF_CODES", "2", "5", "", List.of("1:EXPAND ON CHART", "0:DON'T EXPAND ON CHART"), false));
    list.add(new FileManDD.FieldSpec("30", "STOP DATES FOR GENERIC ORDERS", "stopDatesForGenericOrders", "SET_OF_CODES", "2", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "DEFAULT GENERIC STOP DATE", "defaultGenericStopDate", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NOTIFICATION TO PHYSICIAN", "notificationToPhysician", "SET_OF_CODES", "2", "11", "", List.of("0:ALL", "1:INPAT ATTENDING"), false));
    list.add(new FileManDD.FieldSpec("33", "LAST LAB CLEAN-UP #", "lastLabCleanUp", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ALLOW DC REASON", "allowDcReason", "SET_OF_CODES", "2", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("35", "ALLOW DC REASON BACKDOOR", "allowDcReasonBackdoor", "SET_OF_CODES", "2", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("36", "DC OF GENERIC ORDERS", "dcOfGenericOrders", "SET_OF_CODES", "2", "15", "", List.of("0:WARD TRANSFER", "1:SPECIALTY TRANSFER"), false));
    list.add(new FileManDD.FieldSpec("37", "LAPSE DAYS", "lapseDays", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "RESTRICT REQUESTOR", "restrictRequestor", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES (ORELSE)", "2:YES (ORELSE & OREMAS)"), false));
    list.add(new FileManDD.FieldSpec("39", "AUTO UNFLAG", "autoUnflag", "SET_OF_CODES", "2", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("101", "CONVERTED PROTOCOLS", "convertedProtocols", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.41", "UNSUCCESSFUL DIALOGS", "unsuccessfulDialogs", "MULTIPLE", "101.41", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "LAST USER PREFERENCE CONVERTED", "lastUserPreferenceConverted", "NUMBER", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "CONVERSION COMPLETED", "conversionCompleted", "SET_OF_CODES", "200", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("300", "OR3 PATIENTS TO CONVERT", "or3PatientsToConvert", "MULTIPLE", "PTCONV", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_100_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_100_99_0(list);
    return new FileManDD.FileSchema("100.99", "ORDER PARAMETERS", "^ORD(100.99,", List.copyOf(list));
  }

  private static void addFields_101_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM TEXT", "itemText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRINT NAME", "printName", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISABLE", "disable", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCK", "lock", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.9", "PROHIBITED TIMES", "prohibitedTimes", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("A:action", "M:menu", "O:protocol", "Q:protocol menu", "L:limited protocol", "X:extended action", "D:dialog", "T:term", "E:event driver", "S:subscriber"), true));
    list.add(new FileManDD.FieldSpec("5", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "FILE LINK", "fileLink", "POINTER", "5", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COST", "cost", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEM", "item", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PACKAGE", "packageVal", "POINTER", "0", "12", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "EXIT ACTION", "exitAction", "STRING", "15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REQUIRED VARIABLES", "requiredVariables", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "SCREEN", "screen", "STRING", "24", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HEADER", "header", "STRING", "26", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MENU HELP", "menuHelp", "STRING", "27", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MENU PROMPT", "menuPrompt", "STRING", "28", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "MENU DEFAULT", "menuDefault", "STRING", "29", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DIC {DIC}", "dicDic", "STRING", "30", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "COLUMN WIDTH", "columnWidth", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "MNEMONIC WIDTH", "mnemonicWidth", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PATH SWITCH", "pathSwitch", "SET_OF_CODES", "4", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "IDENTIFIER", "identifier", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "*ORDER PRINT ACTION", "orderPrintAction", "STRING", "100", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "*ORDER CANCEL ACTION", "orderCancelAction", "STRING", "100.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "*ORDER PURGE ACTION", "orderPurgeAction", "STRING", "100.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.3", "ACCESS", "access", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "REQUIRES SIGNATURE", "requiresSignature", "SET_OF_CODES", "101.01", "1", "", List.of("0:PHYSICIAN SIGNATURE", "1:NO SIGNATURE REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("101.041", "DOMAIN (DATA TYPE)", "domainDataType", "SET_OF_CODES", "101.04", "1", "", List.of("D:date/time", "F:free text", "L:list or range", "N:numeric", "S:set of codes", "Y:yes/no", "P:pointer", "M:menu", "W:word processing"), false));
    list.add(new FileManDD.FieldSpec("101.042", "DEFAULT PROMPT", "defaultPrompt", "STRING", "101.04", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.043", "DEFAULT ANSWER", "defaultAnswer", "STRING", "101.04", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.0431", "DEFAULT WORD PROCESSING ANSWER", "defaultWordProcessingAnswer", "WORD_PROCESSING", "101.0431", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.044", "DEFAULT HELP", "defaultHelp", "STRING", "101.04", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.045", "DOMAIN PARAMETER", "domainParameter", "STRING", "101.04", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.05", "METHOD", "method", "MULTIPLE", "101.05", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.07", "SET MEMBERSHIP", "setMembership", "MULTIPLE", "101.07", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.1", "SENDING APPLICATION", "sendingApplication", "POINTER", "770", "1", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.11", "RESPONSE MESSAGE TYPE", "responseMessageType", "POINTER", "770", "11", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.14", "BATCH/FILE MESSAGE COMMIT ACK", "batchFileMessageCommitAck", "SET_OF_CODES", "770", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("770.2", "RECEIVING APPLICATION", "receivingApplication", "POINTER", "770", "2", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.3", "TRANSACTION MESSAGE TYPE", "transactionMessageType", "POINTER", "770", "3", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.4", "EVENT TYPE", "eventType", "POINTER", "770", "4", "779.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.5", "MESSAGE STRUCTURE", "messageStructure", "POINTER", "770", "5", "779.005", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.6", "PROCESSING ID", "processingId", "SET_OF_CODES", "770", "6", "", List.of("D:debug"), false));
    list.add(new FileManDD.FieldSpec("770.7", "LOGICAL LINK", "logicalLink", "POINTER", "770", "7", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.8", "ACCEPT ACK CODE", "acceptAckCode", "POINTER", "770", "8", "779.003", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.9", "APPLICATION ACK TYPE", "applicationAckType", "POINTER", "770", "9", "779.003", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.95", "VERSION ID", "versionId", "POINTER", "770", "10", "771.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("771", "PROCESSING ROUTINE", "processingRoutine", "STRING", "771", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("772", "RESPONSE PROCESSING ROUTINE", "responseProcessingRoutine", "STRING", "772", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("773.1", "SENDING FACILITY REQUIRED?", "sendingFacilityRequired", "SET_OF_CODES", "773", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.2", "RECEIVING FACILITY REQUIRED?", "receivingFacilityRequired", "SET_OF_CODES", "773", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.3", "SECURITY REQUIRED?", "securityRequired", "SET_OF_CODES", "773", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.4", "DATE/TIME OF MESSAGE REQUIRED?", "dateTimeOfMessageRequired", "SET_OF_CODES", "773", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.5", "ACK MODE SET IN SUBSCRIBER", "ackModeSetInSubscriber", "SET_OF_CODES", "773", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("774", "ROUTING LOGIC", "routingLogic", "STRING", "774", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("775", "SUBSCRIBERS", "subscribers", "MULTIPLE", "775", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(62);
    addFields_101_0(list);
    return new FileManDD.FileSchema("101", "PROTOCOL", "^ORD(101,", List.copyOf(list));
  }

  private static void addFields_101_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_101_11_0(list);
    return new FileManDD.FileSchema("101.11", "XQOR WORD PROCESSING", "^XUTL(\"XQORW\",", List.copyOf(list));
  }

  private static void addFields_101_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TAB NAME", "tabName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TAB DESCRIPTION", "tabDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_101_13_0(list);
    return new FileManDD.FileSchema("101.13", "OR CPRS TABS", "^ORD(101.13,", List.copyOf(list));
  }

  private static void addFields_101_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OBJECT GUID", "objectGuid", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".04", "PARAM1", "param1", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_101_15_0(list);
    return new FileManDD.FileSchema("101.15", "OE/RR COM OBJECTS", "^ORD(101.15,", List.copyOf(list));
  }

  private static void addFields_101_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OTP DISPENSE RECORD", "otpDispenseRecord", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_101_22_0(list);
    return new FileManDD.FileSchema("101.22", "OTP MEDICATION DISPENSE", "^ORD(101.22,", List.copyOf(list));
  }

  private static void addFields_101_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REMOTE", "remote", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "2:REMOTE ONLY"), false));
    list.add(new FileManDD.FieldSpec(".04", "QUALIFIER", "qualifier", "SET_OF_CODES", "0", "4", "", List.of("1:HSType", "2:DateTime", "3:Imaging", "4:NutrAssess", "19:MedicineProcedure", "39:ListView", "5:HSComponent", "6:HSWPComponent", "28:Surgery"), false));
    list.add(new FileManDD.FieldSpec(".05", "ROUTINE", "routine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY POINT", "entryPoint", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CATEGORY", "category", "SET_OF_CODES", "0", "7", "", List.of("0:FIXED", "1:FIXED W/DATE", "2:FIXED W/HEADER", "3:FIXED W/DATE&HEADER", "4:SPECIALIZED", "5:GRAPHIC", "6:LISTVIEW"), false));
    list.add(new FileManDD.FieldSpec(".08", "TAB", "tab", "SET_OF_CODES", "0", "8", "", List.of("R:REPORTS TAB", "L:LABS TAB", "C:COVER SHEET", "CD:COVER SHEET DETAILS"), false));
    list.add(new FileManDD.FieldSpec(".09", "MIXEDCASE", "mixedcase", "SET_OF_CODES", "0", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "INVERT", "invert", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "TEXT COLOR", "textColor", "SET_OF_CODES", "0", "11", "", List.of("Black:BLACK", "Maroon:MAROON", "Green:GREEN", "Olive:OLIVE", "Purple:PURPLE", "Teal:TEAL", "Red:RED", "Lime:LIME", "Yellow:YELLOW", "Blue:BLUE", "Fuchsia:FUCHSIA", "Aqua:AQUA"), false));
    list.add(new FileManDD.FieldSpec(".12", "TYPE", "type", "SET_OF_CODES", "0", "12", "", List.of("R:REPORT", "H:HTML", "L:LISTMAN ONLY", "S:SELECTION LIST", "V:LISTVIEW", "M:MENU", "G:GRAPH"), false));
    list.add(new FileManDD.FieldSpec(".13", "RPC", "rpc", "POINTER", "0", "13", "8994", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE FORMAT", "dateFormat", "SET_OF_CODES", "0", "14", "", List.of("D:DATE ONLY", "T:DATE WITH TIME"), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE PIECE", "datePiece", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "TAB POSITIONS", "tabPositions", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PIECES", "pieces", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DETAIL REPORT", "detailReport", "POINTER", "0", "18", "101.24", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "REPORT TAG", "reportTag", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".191", "REPORT ROUTINE", "reportRoutine", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".192", "REPORT COMPONENT", "reportComponent", "POINTER", "0", "21", "142.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "PARAM 1", "param1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "PARAM 2", "param2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "HEADING", "heading", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "DESCRIPTIVE TEXT", "descriptiveText", "STRING", "2", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".25", "NODE", "node", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "PRINT TAG", "printTag", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "PRINT ROUTINE", "printRoutine", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "EXTRACT TAG", "extractTag", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "EXTRACT ROUTINE", "extractRoutine", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".41", "SORT ORDER", "sortOrder", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".42", "MAXIMUM DAYS BACK", "maximumDaysBack", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".43", "FHIE REPORT", "fhieReport", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".44", "DIRECT", "direct", "SET_OF_CODES", "4", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".45", "HDR REPORT", "hdrReport", "SET_OF_CODES", "4", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".46", "HDR ROUTINE", "hdrRoutine", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".47", "HDR ENTRY POINT", "hdrEntryPoint", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".48", "FHIE DATA", "fhieData", "SET_OF_CODES", "4", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".49", "FHIE/REMOTE DATA ONLY", "fhieRemoteDataOnly", "SET_OF_CODES", "4", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".491", "DISABLE", "disable", "SET_OF_CODES", "4", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "COLUMN HEADERS", "columnHeaders", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEM", "item", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_101_24_0(list);
    return new FileManDD.FileSchema("101.24", "OE/RR REPORT", "^ORD(101.24,", List.copyOf(list));
  }

  private static void addFields_101_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXECUTE CODE", "executeCode", "STRING", ".1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("C:COMMENT", "X:XECUTE", "R:RECOVERABLE ERROR"), true));
    list.add(new FileManDD.FieldSpec("5", "OPERATING SYSTEM", "operatingSystem", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_101_3_0(list);
    return new FileManDD.FileSchema("101.3", "ORDER EXECUTE CODES", "^ORD(101.3,", List.copyOf(list));
  }

  private static void addFields_101_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLE", "disable", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("P:prompt", "D:dialog", "Q:quick order", "O:order set", "M:menu", "A:action"), true));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY GROUP", "displayGroup", "POINTER", "0", "5", "100.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SIGNATURE REQUIRED", "signatureRequired", "SET_OF_CODES", "0", "6", "", List.of("0:NONE", "1:ORELSE", "2:ORES"), false));
    list.add(new FileManDD.FieldSpec("7", "PACKAGE", "packageVal", "POINTER", "0", "7", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VERIFY ORDER", "verifyOrder", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "ASK FOR ANOTHER ORDER", "askForAnotherOrder", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES", "2:YES-DON'T ASK"), false));
    list.add(new FileManDD.FieldSpec("10", "ITEMS", "items", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATA TYPE", "dataType", "SET_OF_CODES", "1", "1", "", List.of("D:date/time", "R:free text date/time", "F:free text", "N:numeric", "S:set of codes", "Y:yes/no", "P:pointer", "W:word processing"), false));
    list.add(new FileManDD.FieldSpec("12", "DOMAIN", "domain", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ID", "id", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VALIDATION", "validation", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ADDITIONAL TEXT", "additionalText", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "RESPONSES", "responses", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ENTRY ACTION", "entryAction", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "QUICK SETUP", "quickSetup", "STRING", "3.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "EXIT ACTION", "exitAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CONTROLS", "controls", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "COLUMN WIDTH", "columnWidth", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "MNEMONIC WIDTH", "mnemonicWidth", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PATH SWITCH", "pathSwitch", "SET_OF_CODES", "5", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "LISTBOX TEXT", "listboxText", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "WINDOW FORM ID", "windowFormId", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CREATE PARENT ORDER", "createParentOrder", "SET_OF_CODES", "5", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "DISPLAY SUBHEADER", "displaySubheader", "SET_OF_CODES", "5", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("58", "AUTO-ACCEPT QUICK ORDER", "autoAcceptQuickOrder", "SET_OF_CODES", "5", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_101_41_0(list);
    return new FileManDD.FileSchema("101.41", "ORDER DIALOG", "^ORD(101.41,", List.copyOf(list));
  }

  private static void addFields_101_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USAGE", "usage", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_101_42_0(list);
    return new FileManDD.FileSchema("101.42", "ORDER URGENCY", "^ORD(101.42,", List.copyOf(list));
  }

  private static void addFields_101_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "INACTIVATED", "inactivated", "DATE_FM", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".91", "NOTIFY ON ORDER", "notifyOnOrder", "SET_OF_CODES", ".9", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".92", "NOTIFY WHEN RESULTED", "notifyWhenResulted", "SET_OF_CODES", ".9", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYMS", "synonyms", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PACKAGE NAME", "packageName", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ID", "id", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CODING SYSTEM", "codingSystem", "SET_OF_CODES", "0", "4", "", List.of("NDF:NATIONAL DRUG FILE", "CPT4:CPT4", "NLT:NATIONAL LAB TEST FILE"), false));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY GROUP", "displayGroup", "POINTER", "0", "5", "100.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COST", "cost", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AUTHORIZATION", "authorization", "SET_OF_CODES", "0", "7", "", List.of("0:NO SIGNATURE REQUIRED", "1:PHYSICIAN", "2:SPECIALIST", "3:SERVICE CHIEF", "4:COSIGNATURE"), false));
    list.add(new FileManDD.FieldSpec("8", "ORDER MESSAGE", "orderMessage", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SET MEMBERSHIP", "setMembership", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COMPONENTS", "components", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "INPATIENT MED", "inpatientMed", "SET_OF_CODES", "PS", "1", "", List.of("0:NO", "1:YES", "2:YES-IV"), false));
    list.add(new FileManDD.FieldSpec("50.2", "OUTPATIENT MED", "outpatientMed", "SET_OF_CODES", "PS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.3", "IV BASE", "ivBase", "SET_OF_CODES", "PS", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.4", "IV ADDITIVE", "ivAdditive", "SET_OF_CODES", "PS", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.5", "SUPPLY", "supply", "SET_OF_CODES", "PS", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.6", "NON-FORMULARY", "nonFormulary", "SET_OF_CODES", "PS", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.7", "NON-VA MEDS", "nonVaMeds", "SET_OF_CODES", "PS", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("60.1", "SPECIMEN", "specimen", "STRING", "LR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.2", "CAN LAB COLLECT", "canLabCollect", "SET_OF_CODES", "LR", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("60.3", "SEQUENCE", "sequence", "NUMBER", "LR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.4", "MAX ORDER FREQUENCY", "maxOrderFrequency", "NUMBER", "LR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.5", "DAILY ORDER MAX", "dailyOrderMax", "NUMBER", "LR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.6", "LAB SECTION", "labSection", "SET_OF_CODES", "LR", "6", "", List.of("CH:CHEMISTRY", "MI:MICROBIOLOGY", "BB:BLOOD BANK", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "AU:AUTOPSY", "CY:CYTOLOGY"), false));
    list.add(new FileManDD.FieldSpec("60.7", "TYPE", "type", "SET_OF_CODES", "LR", "7", "", List.of("I:input", "O:output", "B:both", "N:neither"), false));
    list.add(new FileManDD.FieldSpec("71.1", "CONTRAST MEDIA", "contrastMedia", "STRING", "RA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.2", "PROCEDURE TYPE", "procedureType", "SET_OF_CODES", "RA", "2", "", List.of("B:BROAD", "D:DETAILED", "S:SERIES", "P:PARENT"), false));
    list.add(new FileManDD.FieldSpec("71.3", "IMAGING TYPE", "imagingType", "SET_OF_CODES", "RA", "3", "", List.of("RAD:RADIOLOGY", "CT:CT SCAN", "MRI:MAGNETIC RESONANCE IMAGING", "ANI:ANGIO/NEURO/INTERVENTIONAL", "CARD:CARDIOLOGY STUDIES", "NM:NUCLEAR MEDICINE", "US:ULTRASOUND", "VAS:VASCULAR LAB", "MAM:MAMMOGRAPHY"), false));
    list.add(new FileManDD.FieldSpec("71.4", "COMMON PROCEDURE", "commonProcedure", "SET_OF_CODES", "RA", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("111.1", "DIET TYPE", "dietType", "SET_OF_CODES", "FH", "1", "", List.of("D:DIET", "T:TUBEFEEDING PRODUCT"), false));
    list.add(new FileManDD.FieldSpec("111.2", "PRECEDENCE", "precedence", "NUMBER", "FH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111.3", "ASK EXPIRATION DATE?", "askExpirationDate", "SET_OF_CODES", "FH", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("123.1", "SERVICE USAGE", "serviceUsage", "SET_OF_CODES", "CS", "1", "", List.of("1:GROUPER ONLY", "2:TRACKING ONLY"), false));
    list.add(new FileManDD.FieldSpec("6001", "BLOOD COMPONENT", "bloodComponent", "SET_OF_CODES", "VB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6002", "DIAGNOSTIC TEST", "diagnosticTest", "SET_OF_CODES", "VB", "2", "", List.of("0:NO", "1:YES", "2:TAS"), false));
  }

  private static FileManDD.FileSchema buildSchema_101_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_101_43_0(list);
    return new FileManDD.FileSchema("101.43", "ORDERABLE ITEMS", "^ORD(101.43,", List.copyOf(list));
  }

  private static void addFields_101_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "LAST UPDATE", "lastUpdate", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUICK ORDER", "quickOrder", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SET MEMBER", "setMember", "MULTIPLE", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_101_44_0(list);
    return new FileManDD.FileSchema("101.44", "ORDER QUICK VIEW", "^ORD(101.44,", List.copyOf(list));
  }

  private static void addFields_101_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALLOW OTHER SPECIMENS", "allowOtherSpecimens", "SET_OF_CODES", "0", "2", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec(".03", "RESTRICT MULTIPLE SPECIMEN", "restrictMultipleSpecimen", "SET_OF_CODES", "0", "3", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec(".04", "ORDERABLE ITEM", "orderableItem", "POINTER", "0", "4", "101.43", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NATIONAL STANDARD", "nationalStandard", "SET_OF_CODES", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE", "inactive", "SET_OF_CODES", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDER PROMPTS", "orderPrompts", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGES", "pages", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPECIMEN", "specimen", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROMPT CHANGE MESSAGE", "promptChangeMessage", "STRING", "4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_101_45_0(list);
    return new FileManDD.FileSchema("101.45", "AP DIALOG CONFIG", "^ORD(101.45,", List.copyOf(list));
  }

  private static void addFields_101_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER", "order", "POINTER", "0", "1", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUDIT LOGS", "auditLogs", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_101_51_0(list);
    return new FileManDD.FileSchema("101.51", "ORDER EPCS AUDIT", "^ORD(101.51,", List.copyOf(list));
  }

  private static void addFields_101_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPRS ORDER NUMBER", "cprsOrderNumber", "POINTER", "0", "1", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "0", "2", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIG SIG HASH", "digSigHash", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ISSUANCE DATE", "issuanceDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG NAME", "drugName", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QTY PRESCRIBED", "qtyPrescribed", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DIRECTIONS FOR USE (SIG)", "directionsForUseSig", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEA #", "dea", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DETOX #", "detox", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER NAME", "providerName", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PROVIDER ADDRESS #1", "providerAddress1", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PROVIDER ADDRESS #2", "providerAddress2", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROVIDER ADDRESS #3", "providerAddress3", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PROVIDER CITY", "providerCity", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER STATE", "providerState", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "PROVIDER ZIP+4", "providerZip4", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PATIENT NAME", "patientName", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PATIENT", "patient", "POINTER", "5", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ICN", "icn", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PATIENT ADDRESS #1", "patientAddress1", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PATIENT ADDRESS #2", "patientAddress2", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PATIENT ADDRESS #3", "patientAddress3", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PATIENT CITY", "patientCity", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PATIENT STATE", "patientState", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PATIENT ZIP+4", "patientZip4", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "# OF REFILLS", "ofRefills", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DISPENSE DRUG", "dispenseDrug", "POINTER", "1", "3", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DEA SCHEDULE", "deaSchedule", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PROVIDER", "provider", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "SOURCE", "source", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "STACK", "stack", "STRING", "8", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_101_52_0(list);
    return new FileManDD.FileSchema("101.52", "ORDER DEA ARCHIVE INFO", "^ORPA(101.52,", List.copyOf(list));
  }

  private static void addFields_101_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUERIES", "queries", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_101_62_0(list);
    return new FileManDD.FileSchema("101.62", "PDMP QUERY LOG", "^ORD(101.62,", List.copyOf(list));
  }

  private static void addFields_101_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLASS TYPE", "classType", "SET_OF_CODES", "0", "1", "", List.of("NATIONAL:NATIONAL DATA", "LOCAL:LOCAL DATA"), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "UPDATE DATE/TIME", "updateDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "UPDATE SOURCE", "updateSource", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RESPONSIBLE PACKAGE", "responsiblePackage", "MULTIPLE", "PKG", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_101_71_0(list);
    return new FileManDD.FileSchema("101.71", "PANELS UI", "^ORI(101.71,", List.copyOf(list));
  }

  private static void addFields_101_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("A:ACTION", "D:DATA", "P:PROMPT", "I:IMAGE", "C:COLOR", "L:LOCATION"), true));
    list.add(new FileManDD.FieldSpec("2", "COMPONENT NAME", "componentName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DESCRIPTION", "description", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ERROR MESSAGE", "errorMessage", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DATA PROPERTIES", "dataProperties", "MULTIPLE", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "IMAGE/ICON", "imageIcon", "WORD_PROCESSING", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PAGE ID", "pageId", "NUMBER", "CPRS", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_101_73_0(list);
    return new FileManDD.FileSchema("101.73", "INFORMATION/EDITOR COMPONENTS", "^ORI(101.73,", List.copyOf(list));
  }

  private static void addFields_101_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NUM OF COL", "numOfCol", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NUM OF ROWS", "numOfRows", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HIDE BUTTONS", "hideButtons", "SET_OF_CODES", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SAVE BUTTON TEXT", "saveButtonText", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CANCEL BUTTON TEXT", "cancelButtonText", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REFRESH ALL PANELS", "refreshAllPanels", "SET_OF_CODES", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DESCRIPTION", "description", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "LAYOUT", "layout", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PLUGIN", "plugin", "POINTER", "40", "1", "101.75", List.of(), true));
    list.add(new FileManDD.FieldSpec("42", "DOCUMENT DEFINITION", "documentDefinition", "POINTER", "40", "3", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CAN CHANGE NOTE", "canChangeNote", "SET_OF_CODES", "40", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SCHEMA", "schema", "POINTER", "50", "1", "101.76", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "UISCHEMA", "uischema", "POINTER", "50", "2", "101.76", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_101_74_0(list);
    return new FileManDD.FileSchema("101.74", "EDITOR", "^ORE(101.74,", List.copyOf(list));
  }

  private static void addFields_101_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ROUTINE", "routine", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENTRY POINT", "entryPoint", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("L:LONGLIST"), false));
    list.add(new FileManDD.FieldSpec("4", "MANDATORY PARAMETER", "mandatoryParameter", "SET_OF_CODES", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SHORT DESCRIPTION", "shortDescription", "STRING", "10", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DESCRIPTION", "description", "WORD_PROCESSING", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_101_75_0(list);
    return new FileManDD.FileSchema("101.75", "OR M CODE PLUGIN", "^OR(101.75,", List.copyOf(list));
  }

  private static void addFields_101_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CONTENT TYPE", "contentType", "POINTER", "0", "2", "101.77", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RESERVED FOR SYSTEM", "reservedForSystem", "SET_OF_CODES", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CONTENT", "content", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LINKED CONTENT", "linkedContent", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_101_76_0(list);
    return new FileManDD.FileSchema("101.76", "WEB CONTENT", "^ORW(101.76,", List.copyOf(list));
  }

  private static void addFields_101_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_101_77_0(list);
    return new FileManDD.FileSchema("101.77", "WEB CONTENT TYPE", "^ORW(101.77,", List.copyOf(list));
  }

  private static void addFields_102_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLE", "disable", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("C:constraint", "R:report", "S:search item", "B:baseline"), true));
    list.add(new FileManDD.FieldSpec("5", "OWNER", "owner", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PARENT", "parent", "POINTER", "0", "6", "102.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TAG", "tag", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUERY TEXT", "queryText", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FORMAT", "format", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_102_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_102_21_0(list);
    return new FileManDD.FileSchema("102.21", "CPRS QUERY DEFINITION", "^ORD(102.21,", List.copyOf(list));
  }

  private static void addFields_102_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EDITOR", "editor", "POINTER", "0", "2", "102.23", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_102_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_102_22_0(list);
    return new FileManDD.FileSchema("102.22", "CPRS QUERY CONSTRAINT", "^ORD(102.22,", List.copyOf(list));
  }

  private static void addFields_102_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_102_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_102_23_0(list);
    return new FileManDD.FileSchema("102.23", "CPRS QUERY EDIT CONTROL", "^ORD(102.23,", List.copyOf(list));
  }

  private static void addFields_102_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEADER TEXT", "headerText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SORT TYPE", "sortType", "SET_OF_CODES", "0", "4", "", List.of("D:date/time", "F:free text", "N:numeric"), false));
    list.add(new FileManDD.FieldSpec("10", "SAMPLE DATA", "sampleData", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_102_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_102_24_0(list);
    return new FileManDD.FileSchema("102.24", "CPRS QUERY DISPLAY FIELDS", "^ORD(102.24,", List.copyOf(list));
  }

  private static void addFields_102_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CREATED", "created", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUBJECT", "subject", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PRIORITY", "priority", "SET_OF_CODES", "0", "4", "", List.of("L:LOW", "M:MEDIUM", "H:HIGH"), false));
    list.add(new FileManDD.FieldSpec("5", "DUE DATE", "dueDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COMPLETED", "completed", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMPLETED BY", "completedBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CANCELED", "canceled", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CANCELED BY", "canceledBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LINKED ITEMS", "linkedItems", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_102_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_102_3_0(list);
    return new FileManDD.FileSchema("102.3", "PATIENT TASK", "^ORRT(102.3,", List.copyOf(list));
  }

  private static void addFields_102_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER", "order", "POINTER", "0", "1", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROVIDER", "provider", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACKNOWLEDGED", "acknowledged", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_102_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_102_4_0(list);
    return new FileManDD.FileSchema("102.4", "ORDER ACKNOWLEDGEMENT", "^ORA(102.4,", List.copyOf(list));
  }

  private static void addFields_102_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FULL NAME", "fullName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLUGIN ID", "pluginId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NAME", "name", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PARENT ID", "parentId", "POINTER", "0", "4", "102.91", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PACKAGE ROOT", "packageRoot", "SET_OF_CODES", "0", "5", "", List.of("0:false", "1:true"), false));
    list.add(new FileManDD.FieldSpec(".06", "OK TO TRANSPORT", "okToTransport", "SET_OF_CODES", "0", "6", "", List.of("0:false", "1:true"), false));
    list.add(new FileManDD.FieldSpec("1", "PREFERENCE PAGE ID", "preferencePageId", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARAMETERS", "parameters", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBCATEGORIES", "subcategories", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_102_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_102_91_0(list);
    return new FileManDD.FileSchema("102.91", "ORR PARAMETER CATEGORY", "^ORR(102.91,", List.copyOf(list));
  }

  private static void addFields_103_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "GOAL INR", "goalInr", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INDICATION", "indication", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NEXT LAB", "nextLab", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "START DATE", "startDate", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STOP DATE", "stopDate", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DURATION", "duration", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SPECIAL INSTRUCTIONS", "specialInstructions", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RISK FACTORS", "riskFactors", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SIGNED AGREEMENT", "signedAgreement", "SET_OF_CODES", "0", "8", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("10", "ORIENTATION", "orientation", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FS DATE", "fsDate", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "COMPLEXITY", "complexity", "SET_OF_CODES", "0", "10", "", List.of("0:STANDARD PT", "1:COMPLEX PT", "2:INACTIVE PT"), false));
    list.add(new FileManDD.FieldSpec("25", "MSG-PHONE", "msgPhone", "SET_OF_CODES", "0", "11", "", List.of("0:NOT ASKED", "1:NO MSGS", "2:OK MSG"), false));
    list.add(new FileManDD.FieldSpec("35", "MSG WITH", "msgWith", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "AM MEDS", "amMeds", "SET_OF_CODES", "0", "12", "", List.of("0:PM MEDS", "1:AM MEDS", "2:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("55", "SAVE STATUS", "saveStatus", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "FEE BASIS", "feeBasis", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:PRIMARY", "2:SECONDARY"), false));
    list.add(new FileManDD.FieldSpec("65", "FEE BASIS EXPIRATION", "feeBasisExpiration", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "FEE BASIS EVALUATED BY", "feeBasisEvaluatedBy", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "OUTSIDE LAB", "outsideLab", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "Reminder Date", "reminderDate", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "REMINDER", "reminder", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "LOCK", "lock", "SET_OF_CODES", "0", "19", "", List.of("0:OPEN", "1:LOCKED"), false));
    list.add(new FileManDD.FieldSpec("91", "NEXT DAY CALLBACK", "nextDayCallback", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("95", "RESTRICT LAB DRAWS", "restrictLabDraws", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CLINIC", "clinic", "POINTER", "6", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "CMPLX", "cmplx", "POINTER", "6", "3", "100.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "OUTSIDE HCT", "outsideHct", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ELIGIBLE FOR LMWH BRIDGING", "eligibleForLmwhBridging", "SET_OF_CODES", "6", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "BRIDGING COMMENTS", "bridgingComments", "WORD_PROCESSING", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_103() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_103_0(list);
    return new FileManDD.FileSchema("103", "ORAM FLOWSHEET", "^ORAM(103,", List.copyOf(list));
  }

  private static void addFields_200_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS 1", "streetAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1211", "TEMPORARY ADDRESS 1", "temporaryAddress1", "STRING", ".121", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1212", "TEMPORARY ADDRESS 2", "temporaryAddress2", "STRING", ".121", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1213", "TEMPORARY ADDRESS 3", "temporaryAddress3", "STRING", ".121", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1214", "TEMPORARY CITY", "temporaryCity", "STRING", ".121", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1215", "TEMPORARY STATE", "temporaryState", "POINTER", ".121", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1216", "TEMPORARY ZIP CODE", "temporaryZipCode", "STRING", ".121", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "START DATE OF TEMP ADDRES", "startDateOfTempAddres", "DATE_FM", ".121", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1218", "END DATE OF TEMP ADDRESS", "endDateOfTempAddress", "DATE_FM", ".121", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE (HOME)", "phoneHome", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "OFFICE PHONE", "officePhone", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PHONE #3", "phone3", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE #4", "phone4", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "COMMERCIAL PHONE", "commercialPhone", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "FAX NUMBER", "faxNumber", "STRING", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "VOICE PAGER", "voicePager", "STRING", ".13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".138", "DIGITAL PAGER", "digitalPager", "STRING", ".13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "ROOM", "room", "STRING", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".151", "EMAIL ADDRESS", "emailAddress", "STRING", ".15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INITIAL", "initial", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACCESS CODE", "accessCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "Want to edit ACCESS CODE (Y/N)", "wantToEditAccessCodeYN", "STRING", ".1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DATE ACCESS CODE LAST CHANGED", "dateAccessCodeLastChanged", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FILE MANAGER ACCESS CODE", "fileManagerAccessCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEX", "sex", "SET_OF_CODES", "1", "2", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("5", "DOB", "dob", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISUSER", "disuser", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.2", "VERIFY CODE never expires", "verifyCodeNeverExpires", "SET_OF_CODES", "0", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("8", "TITLE", "title", "POINTER", "0", "9", "3.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSN", "ssn", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "TERMINATION DATE", "terminationDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.21", "DELETE ALL MAIL ACCESS", "deleteAllMailAccess", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.22", "DELETE KEYS AT TERMINATION", "deleteKeysAtTermination", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.3", "TERMINAL TYPE LAST USED", "terminalTypeLastUsed", "POINTER", "1.2", "1", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "Termination Reason", "terminationReason", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "USER CLASS", "userClass", "MULTIPLE", "USC3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ALIAS", "alias", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "NAME COMPONENTS", "nameComponents", "POINTER", "3.1", "1", "20", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.6", "DEGREE", "degree", "STRING", "3.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VERIFY CODE", "verifyCode", "STRING", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "Want to edit VERIFY CODE (Y/N)", "wantToEditVerifyCodeYN", "STRING", ".1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "DATE VERIFY CODE LAST CHANGED", "dateVerifyCodeLastChanged", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "ALLOW ARA ACCESS", "allowAraAccess", "SET_OF_CODES", ".1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11.7", "ARA VALUE", "araValue", "STRING", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "CURRENT DEGREE LEVEL", "currentDegreeLevel", "POINTER", "12", "1", "771.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "PROGRAM OF STUDY", "programOfStudy", "POINTER", "12", "2", "8932.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "LAST TRAINING MONTH & YEAR", "lastTrainingMonthYear", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "VHA TRAINING FACILITY", "vhaTrainingFacility", "POINTER", "12", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "DATE HL7 TRAINEE RECORD BUILT", "dateHl7TraineeRecordBuilt", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.6", "CLINICAL CORE TRAINEE", "clinicalCoreTrainee", "SET_OF_CODES", "12", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.7", "DATE NO LONGER TRAINEE", "dateNoLongerTrainee", "DATE_FM", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.8", "START OF TRAINING", "startOfTraining", "DATE_FM", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NICK NAME", "nickName", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PAC", "pac", "STRING", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.9", "HINQ EMPLOYEE NUMBER", "hinqEmployeeNumber", "STRING", ".1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROHIBITED TIMES FOR SIGN-ON", "prohibitedTimesForSignOn", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DIVISION", "division", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DELEGATE OF", "delegateOf", "POINTER", "19", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "DELEGATION DATE", "delegationDate", "DATE_FM", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DELEGATION LEVEL", "delegationLevel", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "ALERT DATE/TIME", "alertDateTime", "MULTIPLE", "XQA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "DELEGATED OPTIONS", "delegatedOptions", "MULTIPLE", "19.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "ALLOWABLE NEW MENU PREFIX", "allowableNewMenuPrefix", "MULTIPLE", "19.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.8", "MENU TEMPLATE", "menuTemplate", "MULTIPLE", "19.8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "UCI", "uci", "MULTIPLE", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "DATE E-SIG LAST CHANGED", "dateESigLastChanged", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "SIGNATURE BLOCK PRINTED NAME", "signatureBlockPrintedName", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "SIGNATURE BLOCK TITLE", "signatureBlockTitle", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "ELECTRONIC SIGNATURE CODE", "electronicSignatureCode", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MAIL CODE", "mailCode", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SERVICE/SECTION", "serviceSection", "POINTER", "5", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATOR", "creator", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "FILE RANGE", "fileRange", "STRING", "1", "1", "", List.of(), false));
  }

  private static void addFields_200_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("31.2", "TEXT TERMINATOR", "textTerminator", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.3", "PREFERRED EDITOR", "preferredEditor", "POINTER", "1", "5", "1.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ACCESSIBLE FILE", "accessibleFile", "MULTIPLE", "FOF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ALLOWED TO USE SPOOLER", "allowedToUseSpooler", "SET_OF_CODES", "SPL", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.1", "MULTI-DEVICE DESPOOLING", "multiDeviceDespooling", "SET_OF_CODES", "SPL", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.2", "CAN MAKE INTO A MAIL MESSAGE", "canMakeIntoAMailMessage", "SET_OF_CODES", "SPL", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.97", "AUTHORIZE RELEASE OF NPI", "authorizeReleaseOfNpi", "SET_OF_CODES", "NPI", "3", "", List.of("1:Yes"), false));
    list.add(new FileManDD.FieldSpec("41.98", "NPI ENTRY STATUS", "npiEntryStatus", "SET_OF_CODES", "NPI", "2", "", List.of("N:NEEDS ENTRY", "E:EXEMPT", "D:DONE"), false));
    list.add(new FileManDD.FieldSpec("41.99", "NPI", "npi", "STRING", "NPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "NPISTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "KEY DELEGATION LEVEL", "keyDelegationLevel", "NUMBER", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "KEYS", "keys", "MULTIPLE", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DELEGATED KEYS", "delegatedKeys", "MULTIPLE", "52", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.1", "AUTHORIZED TO WRITE MED ORDERS", "authorizedToWriteMedOrders", "SET_OF_CODES", "PS", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.11", "DETOX/MAINTENANCE ID NUMBER", "detoxMaintenanceIdNumber", "STRING", "PS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.2", "DEA#", "dea", "STRING", "PS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.21", "NEW DEA #'S", "newDeaS", "MULTIPLE", "PS4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.3", "VA#", "va", "STRING", "PS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "PS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.5", "PROVIDER CLASS", "providerClass", "POINTER", "PS", "5", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.6", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "PS", "6", "", List.of("1:FULL TIME", "2:PART TIME", "3:C & A", "4:FEE BASIS", "5:HOUSE STAFF"), false));
    list.add(new FileManDD.FieldSpec("53.7", "REQUIRES COSIGNER", "requiresCosigner", "SET_OF_CODES", "PS", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.8", "USUAL COSIGNER", "usualCosigner", "POINTER", "PS", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.9", "REMARKS", "remarks", "STRING", "PS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.91", "NON-VA PRESCRIBER", "nonVaPrescriber", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.92", "TAX ID", "taxId", "STRING", "TPB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.93", "EXCLUSIONARY CHECK PERFORMED", "exclusionaryCheckPerformed", "SET_OF_CODES", "TPB", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.94", "DATE EXCLUSIONARY LIST CHECKED", "dateExclusionaryListChecked", "DATE_FM", "TPB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.95", "ON EXCLUSIONARY LIST", "onExclusionaryList", "SET_OF_CODES", "TPB", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.96", "EXCLUSIONARY CHECKED BY", "exclusionaryCheckedBy", "POINTER", "TPB", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.1", "LICENSING STATE", "licensingState", "MULTIPLE", "PS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.2", "STATE ISSUING DEA NUMBER", "stateIssuingDeaNumber", "MULTIPLE", "PS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.1", "SCHEDULE II NARCOTIC", "scheduleIiNarcotic", "SET_OF_CODES", "PS3", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.2", "SCHEDULE II NON-NARCOTIC", "scheduleIiNonNarcotic", "SET_OF_CODES", "PS3", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.3", "SCHEDULE III NARCOTIC", "scheduleIiiNarcotic", "SET_OF_CODES", "PS3", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.4", "SCHEDULE III NON-NARCOTIC", "scheduleIiiNonNarcotic", "SET_OF_CODES", "PS3", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.5", "SCHEDULE IV", "scheduleIv", "SET_OF_CODES", "PS3", "5", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.6", "SCHEDULE V", "scheduleV", "SET_OF_CODES", "PS3", "6", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("70", "STAFF REVIEW REQUIRED", "staffReviewRequired", "SET_OF_CODES", "RA", "1", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("71", "ALLOW VERIFYING OF OTHERS", "allowVerifyingOfOthers", "SET_OF_CODES", "RA", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "RAD/NUC MED CLASSIFICATION", "radNucMedClassification", "MULTIPLE", "RAC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "RAD/NUC MED INACTIVE DATE", "radNucMedInactiveDate", "DATE_FM", "RA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "RAD/NUC MED LOCATION ACCESS", "radNucMedLocationAccess", "MULTIPLE", "RAL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "RESTRICT PATIENT SELECTION", "restrictPatientSelection", "SET_OF_CODES", "101", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("101.02", "PATIENT SELECTION LIST", "patientSelectionList", "POINTER", "101", "2", "100.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.13", "CPRS TAB", "cprsTab", "MULTIPLE", "ORD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PROBLEM LIST PRIMARY VIEW", "problemListPrimaryView", "STRING", "125", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125.1", "PROBLEM SELECTION LIST", "problemSelectionList", "POINTER", "125", "2", "125", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "MULTIPLE SIGN-ON", "multipleSignOn", "SET_OF_CODES", "200", "4", "", List.of("0:NOT ALLOWED", "1:ALLOWED", "2:Only one IP"), false));
    list.add(new FileManDD.FieldSpec("200.05", "ASK DEVICE TYPE AT SIGN-ON", "askDeviceTypeAtSignOn", "SET_OF_CODES", "200", "5", "", List.of("1:ASK", "0:DON'T ASK"), false));
    list.add(new FileManDD.FieldSpec("200.06", "AUTO MENU", "autoMenu", "SET_OF_CODES", "200", "6", "", List.of("0:NO MENUS GENERATED", "1:YES, MENUS GENERATED"), false));
    list.add(new FileManDD.FieldSpec("200.07", "LANGUAGE", "language", "POINTER", "200", "7", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.08", "RESERVED", "reserved", "STRING", "XUS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.09", "TYPE-AHEAD", "typeAhead", "SET_OF_CODES", "200", "9", "", List.of("Y:ALLOWED", "N:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("200.1", "TIMED READ (# OF SECONDS)", "timedReadOfSeconds", "NUMBER", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.11", "ALWAYS SHOW SECONDARIES", "alwaysShowSecondaries", "SET_OF_CODES", "200", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("200.18", "AUTO SIGN-ON", "autoSignOn", "SET_OF_CODES", "200", "18", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("200.19", "MULTIPLE SIGN-ON LIMIT", "multipleSignOnLimit", "NUMBER", "200", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PRIMARY MENU OPTION", "primaryMenuOption", "POINTER", "201", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.1", "PRIMARY WINDOW", "primaryWindow", "POINTER", "201", "2", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.2", "STARTUP DEFAULT", "startupDefault", "SET_OF_CODES", "201", "3", "", List.of("M:Primary Menu Option", "W:Primary Window"), false));
    list.add(new FileManDD.FieldSpec("202", "LAST SIGN-ON DATE/TIME", "lastSignOnDateTime", "DATE_FM", "1.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.02", "XUS Logon Attempt Count", "xusLogonAttemptCount", "NUMBER", "1.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.03", "XUS Active User", "xusActiveUser", "SET_OF_CODES", "1.1", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("202.04", "Entry Last Edit Date", "entryLastEditDate", "DATE_FM", "1.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.05", "LOCKOUT USER UNTIL", "lockoutUserUntil", "DATE_FM", "1.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.06", "CREATED BY", "createdBy", "POINTER", "1.1", "6", "8994.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.1", "LAST OPTION ACCESSED", "lastOptionAccessed", "POINTER", "202.1", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.2", "LAST OPTION MAIN MENU", "lastOptionMainMenu", "STRING", "202.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "SECONDARY MENU OPTIONS", "secondaryMenuOptions", "MULTIPLE", "203", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203.1", "TIMESTAMP", "timestamp", "STRING", "203.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.1", "SECID", "secid", "STRING", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.2", "SUBJECT ORGANIZATION", "subjectOrganization", "STRING", "205", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.3", "SUBJECT ORGANIZATION ID", "subjectOrganizationId", "STRING", "205", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.4", "UNIQUE USER ID", "uniqueUserId", "STRING", "205", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.5", "ADUPN", "adupn", "STRING", "205", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("351", "PERSONAL DIAGNOSES LIST", "personalDiagnosesList", "MULTIPLE", "351", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SUPPLY EMPLOYEE", "supplyEmployee", "SET_OF_CODES", "400", "1", "", List.of("1:WAREHOUSE", "2:PPM ACCOUNTABLE OFFICER", "3:PURCHASING AGENT", "4:MANAGER"), false));
    list.add(new FileManDD.FieldSpec("442.1", "SECURITY TRAINING LAST", "securityTrainingLast", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("450", "PAID EMPLOYEE", "paidEmployee", "POINTER", "450", "1", "450", List.of(), false));
  }

  private static void addFields_200_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("500", "NETWORK ADDRESS", "networkAddress", "MULTIPLE", "500", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.1", "NETWORK USERNAME", "networkUsername", "STRING", "501", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.2", "SUBJECT ALTERNATIVE NAME", "subjectAlternativeName", "STRING", "501", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508.1", "DISABILITY USER", "disabilityUser", "SET_OF_CODES", "508", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654", "SOCIAL WORKER ?", "socialWorker", "SET_OF_CODES", "654", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("654.1", "IMMEDIATE SUPERVISOR", "immediateSupervisor", "POINTER", "654", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.15", "POSITION/TITLE", "positionTitle", "SET_OF_CODES", "654", "5", "", List.of("1:SW CHIEF", "2:ASST. CHIEF", "3:SUPERVISOR", "4:SW COORDINATOR", "5:SOCIAL WORKER", "6:SW ASSOCIATE", "7:SECRETARY", "8:SW CLERK/STENO", "9:STUDENT", "10:VOLUNTEER", "11:WOC"), false));
    list.add(new FileManDD.FieldSpec("654.2", "SOCIAL WORKER'S NUMBER", "socialWorkerSNumber", "NUMBER", "654", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.3", "SURROGATE", "surrogate", "POINTER", "654", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "DMMS UNITS", "dmmsUnits", "MULTIPLE", "EC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.11", "APPOINTMENT STATUS", "appointmentStatus", "SET_OF_CODES", "QAR12", "1", "", List.of("1:FULL-TIME", "2:PART-TIME", "3:CONSULTING", "4:CONTRACT", "5:RESIDENT", "6:FEE BASIS, ON STATION", "7:SPECIALTY FELLOW", "8:WOC", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("747.113", "RENEW DATE", "renewDate", "DATE_FM", "QAR8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.44", "DEA EXPIRATION DATE", "deaExpirationDate", "DATE_FM", "QAR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "Enumeration Initiated", "enumerationInitiated", "DATE_FM", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Enumeration Completed", "enumerationCompleted", "DATE_FM", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "Requires Transmission", "requiresTransmission", "SET_OF_CODES", "MPI", "3", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("910.1", "BADGE NUMBER", "badgeNumber", "NUMBER", "ESP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("910.2", "RANK", "rank", "STRING", "ESP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8910", "VISITED FROM", "visitedFrom", "MULTIPLE", "8910", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8911", "MUTUALLY EXCLUSIVE KEYS", "mutuallyExclusiveKeys", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.001", "PROVIDER KEY", "providerKey", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.1", "PERSON CLASS", "personClass", "MULTIPLE", "USC1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.2", "PGYear", "pgyear", "NUMBER", "USC2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.21", "PGY assigned", "pgyAssigned", "DATE_FM", "USC2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.3", "FYear", "fyear", "NUMBER", "USC2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.31", "FY assigned", "fyAssigned", "DATE_FM", "USC2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8980.16", "PERSON FILE POINTER", "personFilePointer", "POINTER", "0", "16", "16", List.of(), true));
    list.add(new FileManDD.FieldSpec("8983.11", "DISPLAY HELP AT ENTRY TO LM", "displayHelpAtEntryToLm", "SET_OF_CODES", "LM", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.12", "ASK TERMINAL TYPE AT LM ENTRY", "askTerminalTypeAtLmEntry", "SET_OF_CODES", "LM", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.13", "DEFAULT TERMINAL TYPE FOR LM", "defaultTerminalTypeForLm", "POINTER", "LM", "3", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.14", "DISPLAY LM COMMANDS", "displayLmCommands", "SET_OF_CODES", "LM", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.15", "BRIGHT CHARS AT EXIT FROM LM", "brightCharsAtExitFromLm", "SET_OF_CODES", "LM", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.16", "DATE LAST ACCESSED LM WP", "dateLastAccessedLmWp", "DATE_FM", "LM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.17", "TOTAL MINUTES USING LM WP", "totalMinutesUsingLmWp", "NUMBER", "LM", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.18", "KEYSTROKES FROM LM WP", "keystrokesFromLmWp", "NUMBER", "LM", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.5", "SPELLING EXCEPTION DICTIONARY", "spellingExceptionDictionary", "MULTIPLE", "LM1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.51", "DEFINED FORMATS FOR LM", "definedFormatsForLm", "MULTIPLE", "LM2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.52", "DEFINED PHRASES FOR LM", "definedPhrasesForLm", "MULTIPLE", "LM3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.6", "LM LIMIT WP FIELDS TO EDIT", "lmLimitWpFieldsToEdit", "MULTIPLE", "LM4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9000", "VPID", "vpid", "STRING", "VPID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9001", "DETOX CALCULATED", "detoxCalculated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776000", "ESS People", "essPeople", "STRING", "776000", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776001", "ESS Customer ID", "essCustomerId", "STRING", "776000", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_200() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(203);
    addFields_200_0(list);
    addFields_200_1(list);
    addFields_200_2(list);
    return new FileManDD.FileSchema("200", "NEW PERSON", "^VA(200,", List.copyOf(list));
  }

  private static void addFields_860_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TIMESTAMP", "timestamp", "STRING", "TIME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE ELEMENT", "activeElement", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCHEDULED EVENT", "scheduledEvent", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_1_0(list);
    return new FileManDD.FileSchema("860.1", "ORDER CHECK PATIENT ACTIVE DATA", "^OCXD(860.1,", List.copyOf(list));
  }

  private static void addFields_860_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "INACT", "1", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("1", "TRUTH ELEMENTS", "truthElements", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RELATION ACTIONS", "relationActions", "MULTIPLE", "R", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_2_0(list);
    return new FileManDD.FileSchema("860.2", "ORDER CHECK RULE", "^OCXS(860.2,", List.copyOf(list));
  }

  private static void addFields_860_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ELEMENT CONTEXT", "elementContext", "POINTER", "0", "2", "860.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CONDITIONAL EXPRESSION", "conditionalExpression", "MULTIPLE", "COND", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPILED ROUTINE", "compiledRoutine", "STRING", "RTN", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_3_0(list);
    return new FileManDD.FileSchema("860.3", "ORDER CHECK ELEMENT", "^OCXS(860.3,", List.copyOf(list));
  }

  private static void addFields_860_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DATA SOURCES", "dataSources", "MULTIPLE", "LINK", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "DATATYPE", "datatype", "POINTER", "0", "3", "864.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_4_0(list);
    return new FileManDD.FileSchema("860.4", "ORDER CHECK DATA FIELD", "^OCXS(860.4,", List.copyOf(list));
  }

  private static void addFields_860_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CONTEXT", "context", "POINTER", "0", "2", "860.6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_860_5_0(list);
    return new FileManDD.FileSchema("860.5", "ORDER CHECK DATA SOURCE", "^OCXS(860.5,", List.copyOf(list));
  }

  private static void addFields_860_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACQUISITION MODE", "acquisitionMode", "SET_OF_CODES", "0", "3", "", List.of("0:DATA DRIVEN", "1:PACKAGE LOOKUP", "2:TIMED EVENT"), false));
  }

  private static FileManDD.FileSchema buildSchema_860_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_860_6_0(list);
    return new FileManDD.FileSchema("860.6", "ORDER CHECK DATA CONTEXT", "^OCXS(860.6,", List.copyOf(list));
  }

  private static void addFields_860_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "860.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RULE EVENT", "ruleEvent", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_860_7_0(list);
    return new FileManDD.FileSchema("860.7", "ORDER CHECK PATIENT RULE EVENT", "^OCXD(860.7,", List.copyOf(list));
  }

  private static void addFields_860_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINE LABEL", "lineLabel", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CODE", "code", "WORD_PROCESSING", "CODE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_8_0(list);
    return new FileManDD.FileSchema("860.8", "ORDER CHECK COMPILER FUNCTIONS", "^OCXS(860.8,", List.copyOf(list));
  }

  private static void addFields_860_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LOCAL TERM TEXT", "localTermText", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCAL TERM SCREEN", "localTermScreen", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_860_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_860_9_0(list);
    return new FileManDD.FileSchema("860.9", "ORDER CHECK NATIONAL TERM", "^OCXS(860.9,", List.copyOf(list));
  }

  private static void addFields_861_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIMESTAMP", "timestamp", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "STRING", "USER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATA ARRAY NAME", "dataArrayName", "STRING", "ARRAY", "E1,100", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PROCESS ID", "processId", "STRING", "JOB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VERSION", "version", "STRING", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SOURCE", "source", "STRING", "SOURCE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PATIENT", "patient", "STRING", "PATIENT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RUN STATUS", "runStatus", "STRING", "STATUS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATA", "data", "WORD_PROCESSING", "DATA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LAST PURGE DATE", "lastPurgeDate", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST COMPILER RUN", "lastCompilerRun", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_861() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_861_0(list);
    return new FileManDD.FileSchema("861", "ORDER CHECK RAW DATA LOG", "^OCXD(861,", List.copyOf(list));
  }

  private static void addFields_863_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PARENT CLASS", "parentClass", "POINTER", "0", "3", "863", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MNEMONIC", "mnemonic", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_863_0(list);
    return new FileManDD.FileSchema("863", "OCX MDD CLASS", "^OCXS(863,", List.copyOf(list));
  }

  private static void addFields_863_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MENU TEXT", "menuText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "AKA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PRIMARY SUBJECT", "primarySubject", "MULTIPLE", "SUBJ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_863_1_0(list);
    return new FileManDD.FileSchema("863.1", "OCX MDD APPLICATION", "^OCXS(863.1,", List.copyOf(list));
  }

  private static void addFields_863_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "AKA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_863_2_0(list);
    return new FileManDD.FileSchema("863.2", "OCX MDD SUBJECT", "^OCXS(863.2,", List.copyOf(list));
  }

  private static void addFields_863_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT SUBJECT", "parentSubject", "POINTER", "0", "2", "863.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DESCENDANT SUBJECT", "descendantSubject", "POINTER", "0", "3", "863.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PARENT MENU GROUP", "parentMenuGroup", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ATTRIBUTE", "attribute", "POINTER", "0", "5", "863.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LIST ORDER", "listOrder", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "LONG MENU TEXT", "longMenuText", "STRING", "TEXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SHORT MENU TEXT", "shortMenuText", "STRING", "TEXT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "LONG MENU TEXT", "longMenuText2", "STRING", "MENU", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "BRIEF MENU TEXT", "briefMenuText", "STRING", "MENU", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "MENU ORDER", "menuOrder", "NUMBER", "MENU", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_863_3_0(list);
    return new FileManDD.FileSchema("863.3", "OCX MDD LINK", "^OCXS(863.3,", List.copyOf(list));
  }

  private static void addFields_863_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF NAME", "briefName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT ATTRIBUTE", "parentAttribute", "POINTER", "MOM", "1", "863.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_863_4_0(list);
    return new FileManDD.FileSchema("863.4", "OCX MDD ATTRIBUTE", "^OCXS(863.4,", List.copyOf(list));
  }

  private static void addFields_863_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CREATED BY", "createdBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "VALUES", "values", "MULTIPLE", "VAL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTEXT", "context", "MULTIPLE", "CTXT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BRIEF DESCRIPTION", "briefDescription", "STRING", "DESC", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_863_5_0(list);
    return new FileManDD.FileSchema("863.5", "OCX MDD VALUES", "^OCXS(863.5,", List.copyOf(list));
  }

  private static void addFields_863_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE", "message", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CLASS FILE", "classFile", "POINTER", "0", "3", "863", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF EXECUTABLE", "typeOfExecutable", "SET_OF_CODES", "0", "4", "", List.of("R:ROUTINE", "X:EXECUTABLE CODE STRING", "T:TEMPLATE"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXECUTABLE", "executable", "STRING", "EX", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_863_6_0(list);
    return new FileManDD.FileSchema("863.6", "OCX MDD METHOD", "^OCXS(863.6,", List.copyOf(list));
  }

  private static void addFields_863_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:EXTRINSIC FUNCTION", "2:PARAMETERIZED SUBROUTINE"), false));
    list.add(new FileManDD.FieldSpec("1", "BRIEF DESCRIPTION", "briefDescription", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FUNCTION CALL", "functionCall", "STRING", "EX", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_863_7_0(list);
    return new FileManDD.FileSchema("863.7", "OCX MDD PUBLIC FUNCTION", "^OCXS(863.7,", List.copyOf(list));
  }

  private static void addFields_863_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF NAME", "briefName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATA DEFINITION PARAMETER", "dataDefinitionParameter", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DEFAULT VALUE", "defaultValue", "STRING", "DEF", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PARAMETER ATTRIBUTE", "parameterAttribute", "MULTIPLE", "PAR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_863_8_0(list);
    return new FileManDD.FileSchema("863.8", "OCX MDD PARAMETER", "^OCXS(863.8,", List.copyOf(list));
  }

  private static void addFields_863_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATATYPE", "datatype", "POINTER", "0", "2", "864.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE GENERATOR FUNCTION", "codeGeneratorFunction", "POINTER", "0", "3", "863.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TEXT", "text", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_863_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_863_9_0(list);
    return new FileManDD.FileSchema("863.9", "OCX MDD CONDITION/FUNCTION", "^OCXS(863.9,", List.copyOf(list));
  }

  private static void addFields_864_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DEVELOPMENT SITE", "developmentSite", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OBJECT NAMESPACE", "objectNamespace", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_864() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_864_0(list);
    return new FileManDD.FileSchema("864", "OCX MDD SITE PREFERENCES", "^OCXS(864,", List.copyOf(list));
  }

  private static void addFields_864_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF NAME", "briefName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER", "parameter", "MULTIPLE", "PAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT DATA TYPE", "parentDataType", "POINTER", "MOM", "1", "864.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUE OBJECT IDENTIFIER", "uniqueObjectIdentifier", "STRING", "UID", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_864_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_864_1_0(list);
    return new FileManDD.FileSchema("864.1", "OCX MDD DATATYPE", "^OCXS(864.1,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String order,
      String provider,
      String acknowledged,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "102.4",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (order != null && !order.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, order);
      if (provider != null && !provider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, provider);
      if (acknowledged != null && !acknowledged.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, acknowledged);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

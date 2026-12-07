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
 *   Prefix: LA | Name: AUTOMATED LAB INSTRUMENTS | ^DIC(9.4) IEN: 53 | Wave: 2
 *   Owned FileMan Files: 30 (30 with live ^DD schemas, 462 total ^DD fields) | Primary File: #95.3 (^LAB(95.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 250
 */
@Component(id = "vista-la-53")
public class LA53Entity extends EventSourcedEntity<LA53Entity.State, LA53Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("60:^LAB(60,", "61.38:^LAB(61.38,", "61.39:^LAB(61.39,", "62.06:^LAB(62.06,", "62.4:^LAB(62.4,", "62.47:^LAB(62.47,", "62.487:^LAB(62.487,", "62.8:^LAHM(62.8,", "62.85:^LAHM(62.85,", "62.9:^LAHM(62.9,", "62.91:^LAHM(62.91,", "62.92:^LAHM(62.92,", "62.93:^LAHM(62.93,", "64.036:^LAR(64.036,", "64.061:^LAB(64.061,", "64.062:^LAB(64.062,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "95.3";
  public static final int DD_FILES_TYPED = 30;
  public static final int DD_FIELDS_TYPED = 462;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("60", buildSchema_60());
    map.put("61.38", buildSchema_61_38());
    map.put("61.39", buildSchema_61_39());
    map.put("62.06", buildSchema_62_06());
    map.put("62.4", buildSchema_62_4());
    map.put("62.47", buildSchema_62_47());
    map.put("62.487", buildSchema_62_487());
    map.put("62.8", buildSchema_62_8());
    map.put("62.85", buildSchema_62_85());
    map.put("62.9", buildSchema_62_9());
    map.put("62.91", buildSchema_62_91());
    map.put("62.92", buildSchema_62_92());
    map.put("62.93", buildSchema_62_93());
    map.put("64.036", buildSchema_64_036());
    map.put("64.061", buildSchema_64_061());
    map.put("64.062", buildSchema_64_062());
    map.put("64.81", buildSchema_64_81());
    map.put("64.9178", buildSchema_64_9178());
    map.put("66.4", buildSchema_66_4());
    map.put("67.11", buildSchema_67_11());
    map.put("69.4", buildSchema_69_4());
    map.put("69.5", buildSchema_69_5());
    map.put("69.51", buildSchema_69_51());
    map.put("69.71", buildSchema_69_71());
    map.put("69.9", buildSchema_69_9());
    map.put("69.91", buildSchema_69_91());
    map.put("95.11", buildSchema_95_11());
    map.put("95.3", buildSchema_95_3());
    map.put("95.31", buildSchema_95_31());
    map.put("95.4", buildSchema_95_4());
    return Map.copyOf(map);
  }

  private static void addFields_60_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEST COST", "testCost", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("I:INPUT (CAN BE ORDERED)", "O:OUTPUT (CAN BE DISPLAYED)", "B:BOTH", "N:NEITHER"), true));
    list.add(new FileManDD.FieldSpec("4", "SUBSCRIPT", "subscript", "SET_OF_CODES", "0", "4", "", List.of("CH:CHEM, HEM, TOX, SER, RIA, ETC.", "MI:MICROBIOLOGY", "BB:BLOOD BANK", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "CY:CYTOLOGY", "AU:AUTOPSY", "WK:WORKLOAD"), false));
    list.add(new FileManDD.FieldSpec("5", "LOCATION (DATA NAME)", "locationDataName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACCESSION AREA", "accessionArea", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "UNIQUE ACCESSION #", "uniqueAccession", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "UNIQUE COLLECTION SAMPLE", "uniqueCollectionSample", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "LAB COLLECTION SAMPLE", "labCollectionSample", "POINTER", "0", "9", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REQUIRED TEST", "requiredTest", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "FIELD", "field", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PROCEDURE (SNOMED)", "procedureSnomed", "POINTER", "0", "10", "61.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "*QUICK INDEX", "quickIndex", "SET_OF_CODES", "0", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "EXTRA LABELS", "extraLabels", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "INSTITUTION EXTRA LABELS", "institutionExtraLabels", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HIGHEST URGENCY ALLOWED", "highestUrgencyAllowed", "POINTER", "0", "16", "62.05", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "FORCED URGENCY", "forcedUrgency", "POINTER", "0", "18", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PRINT NAME", "printName", "STRING", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("52", "Reserved", "reserved", "STRING", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PRINT CODE", "printCode", "STRING", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PRETTY PRINT ENTRY", "prettyPrintEntry", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "PRETTY PRINT ROUTINE", "prettyPrintRoutine", "STRING", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PRINT ORDER", "printOrder", "NUMBER", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "NATIONAL VA LAB CODE", "nationalVaLabCode", "POINTER", "64", "1", "64", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.1", "RESULT NLT CODE", "resultNltCode", "POINTER", "64", "2", "64", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.2", "CATALOG ITEM", "catalogItem", "SET_OF_CODES", "64", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "EDIT CODE", "editCode", "POINTER", "0", "14", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "*BATCH DATA CODE", "batchDataCode", "POINTER", "4", "1", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.2", "EXECUTE ON DATA REVIEW", "executeOnDataReview", "POINTER", "4", "2", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SITE/SPECIMEN", "siteSpecimen", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "GENERAL PROCESSING INST.", "generalProcessingInst", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "CREATION DATE", "creationDate", "DATE_FM", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "TEST INACTIVE", "testInactive", "SET_OF_CODES", "14", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("133", "TEST INACTIVE DATE", "testInactiveDate", "DATE_FM", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "IN HOUSE TEST", "inHouseTest", "SET_OF_CODES", "14", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("135", "POC TEST", "pocTest", "SET_OF_CODES", "14", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("136", "CALCULATION TEST", "calculationTest", "SET_OF_CODES", "14", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("137", "SCANNED IMAGE TEST", "scannedImageTest", "SET_OF_CODES", "14", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("138", "BILLABLE", "billable", "SET_OF_CODES", "14", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("139", "WORKLOAD CAPTURE", "workloadCapture", "SET_OF_CODES", "14", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("140", "AUDIT DATE/TIME", "auditDateTime", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "PERFORMING LAB", "performingLab", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "LAB TEST INCLUDED IN PANEL", "labTestIncludedInPanel", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "COLLECTION SAMPLE", "collectionSample", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "GENERAL WARD INSTRUCTIONS", "generalWardInstructions", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320", "REQUIRED COMMENT", "requiredComment", "POINTER", "0", "19", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "DATA NAME", "dataName", "POINTER", ".2", "1", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "INPUT TRANSFORM", "inputTransform", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("411", "DATA TYPE", "dataType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("412", "CULTURE ID PREFIX", "cultureIdPrefix", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "VERIFY WKLD CODE", "verifyWkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500.1", "ACCESSION WKLD CODE", "accessionWkldCode", "MULTIPLE", "9.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "*ASK AMIS/CAP CODES", "askAmisCapCodes", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("503", "COMBINE TEST DURING ORDER", "combineTestDuringOrder", "SET_OF_CODES", "0", "20", "", List.of("1:NO", "0:YES"), false));
    list.add(new FileManDD.FieldSpec("504", "CIS TEST CODE", "cisTestCode", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "SITE NOTES DATE", "siteNotesDate", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "DEFAULT SITE/SPECIMEN CPT", "defaultSiteSpecimenCpt", "POINTER", "1.1", "1", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "HCPCS CODE", "hcpcsCode", "POINTER", "1.1", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "AMA COMPLIANT/BILLABLE PANEL", "amaCompliantBillablePanel", "SET_OF_CODES", "12", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("21661", "CPRS SCREEN", "cprsScreen", "MULTIPLE", "21661", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_60() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(61);
    addFields_60_0(list);
    return new FileManDD.FileSchema("60", "LABORATORY TEST", "^LAB(60,", List.copyOf(list));
  }

  private static void addFields_61_38_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREFIX", "prefix", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("2", "WILD CARDS ON", "wildCardsOn", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_38() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_61_38_0(list);
    return new FileManDD.FileSchema("61.38", "MICRO INSTRUMENT SET-UP", "^LAB(61.38,", List.copyOf(list));
  }

  private static void addFields_61_39_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT", "instrument", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORGANISM CODE", "organismCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ANTIBIOTIC CODE", "antibioticCode", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEST CODE", "testCode", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SNOMED CODE", "snomedCode", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_39() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_61_39_0(list);
    return new FileManDD.FileSchema("61.39", "LABORATORY INSTRUMENT CODE", "^LAB(61.39,", List.copyOf(list));
  }

  private static void addFields_62_06_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "PRINT ORDER", "printOrder", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DRUG NODE", "drugNode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "AFB DRUG NODE", "afbDrugNode", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUSCEPTIBILITY RESULT", "susceptibilityResult", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*PRIMARY DISPLAY", "primaryDisplay", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISPLAY COMMENT", "displayComment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INTERNAL NAME", "internalName", "POINTER", "0", "4", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "AFB INTERNAL NAME", "afbInternalName", "POINTER", "0", "8", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT SCREEN", "defaultScreen", "SET_OF_CODES", "0", "6", "", List.of("A:ALWAYS DISPLAY", "N:NEVER DISPLAY", "R:RESTRICT DISPLAY"), false));
    list.add(new FileManDD.FieldSpec("8", "ALTERNATE SCREEN", "alternateScreen", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "NATIONAL VA LAB CODE", "nationalVaLabCode", "POINTER", "64", "1", "64", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_06() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_62_06_0(list);
    return new FileManDD.FileSchema("62.06", "ANTIMICROBIAL SUSCEPTIBILITY", "^LAB(62.06,", List.copyOf(list));
  }

  private static void addFields_62_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VENDOR CARD ADDRESS", "vendorCardAddress", "STRING", "9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SHORT ACCESSION # LENGTH", "shortAccessionLength", "NUMBER", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "WKLD METHOD", "wkldMethod", "POINTER", "SUF", "1", "64.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "WKLD CODE METHOD NAME", "wkldCodeMethodName", "STRING", "SUF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "WKLD CODE SUFFIX", "wkldCodeSuffix", "STRING", "SUF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ECHO DEVICE", "echoDevice", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROGRAM", "program", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOAD/WORK LIST", "loadWorkList", "POINTER", "0", "4", "68.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ENTRY for LAGEN ROUTINE", "entryForLagenRoutine", "SET_OF_CODES", "0", "6", "", List.of("LOG:Accession cross-reference", "LLIST:Tray-cup or sequence x-ref", "IDENT:Invoice number cross-reference", "SEQN:Run order"), true));
    list.add(new FileManDD.FieldSpec("6", "CROSS LINKED BY", "crossLinkedBy", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "MESSAGE CONFIGURATION", "messageConfiguration", "POINTER", "0", "8", "62.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*ECHO ALL INPUT", "echoAllInput", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "METHOD", "method", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEFAULT ACCESSION AREA", "defaultAccessionArea", "POINTER", "0", "11", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OVERLAY DATA", "overlayData", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "STORE REMARKS", "storeRemarks", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "NEW DATA", "newData", "STRING", "1", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "RESTART", "restart", "STRING", "2", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HANDSHAKE RESPONSE", "handshakeResponse", "STRING", ".5", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ACK TRIGGER VALUE", "ackTriggerValue", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ACK RESPONSE VALUE", "ackResponseValue", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DIRECT DEVICE", "directDevice", "POINTER", ".75", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "LABORATORY TESTS", "laboratoryTests", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOAD CHEM TESTS", "loadChemTests", "SET_OF_CODES", "0", "5", "", List.of("T:TC ARRAY", "U:TMP GLOBAL", "N:NOTHING DONE"), false));
    list.add(new FileManDD.FieldSpec("40", "ALARM TERMINAL", "alarmTerminal", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "MICRO CARD TYPE", "microCardType", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "INTERFACE NOTES", "interfaceNotes", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "DOWNLOAD ENTRY", "downloadEntry", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "DOWNLOAD PROTOCOL ROUTINE", "downloadProtocolRoutine", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "FILE BUILD ENTRY", "fileBuildEntry", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "FILE BUILD ROUTINE", "fileBuildRoutine", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "SEND TRAY/CUP LOCATION", "sendTrayCupLocation", "SET_OF_CODES", "9", "5", "", List.of("N:no", "Y:yes"), false));
    list.add(new FileManDD.FieldSpec("96", "QUEUE BUILD", "queueBuild", "SET_OF_CODES", "9", "6", "", List.of("N:no", "Y:yes"), false));
    list.add(new FileManDD.FieldSpec("97", "MICRO INTERPRETATION CHECK", "microInterpretationCheck", "SET_OF_CODES", "9", "7", "", List.of("F:CHECK ANTIMICROBIAL FILE INTERPRETATION ONLY", "I:CHECK INSTRUMENT INTERPRETATION ONLY", "B:CHECK BOTH FILE AND INSTRUMENT INTERPRETATION OVERWRITE WITH FILE"), false));
    list.add(new FileManDD.FieldSpec("98", "AUTO DOWNLOAD", "autoDownload", "SET_OF_CODES", "9", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("99", "AUTO RELEASE", "autoRelease", "SET_OF_CODES", "9", "11", "", List.of("0:NO", "1:YES", "2:AUTO VERIFY ONLY", "3:USER RELEASE ONLY"), false));
    list.add(new FileManDD.FieldSpec("100", "METH NAME", "methName", "POINTER", "5", "1", "62.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MEAN DATA VALUE 1", "meanDataValue1", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "MEAN DATA VALUE 2", "meanDataValue2", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "MEAN DATA VALUE 3", "meanDataValue3", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "MICRO AUTO APPROVAL METHOD", "microAutoApprovalMethod", "SET_OF_CODES", "0", "15", "", List.of("RE:Results Entry", "VT:Verification by Tech", "VS:Verification by Supervisor"), false));
    list.add(new FileManDD.FieldSpec("106", "DEFAULT AUTO MICRO TEST", "defaultAutoMicroTest", "POINTER", "0", "16", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SITE NOTES DATE", "siteNotesDate", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(45);
    addFields_62_4_0(list);
    return new FileManDD.FileSchema("62.4", "AUTO INSTRUMENT", "^LAB(62.4,", List.copyOf(list));
  }

  private static void addFields_62_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "SEQUENCE", "sequence", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CONCEPT", "concept", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LR SUBSCRIPT", "lrSubscript", "SET_OF_CODES", "0", "2", "", List.of("CH:CHEM, HEM, TOX, RIA, SER, etc.", "MI:MICROBIOLOGY", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "CY:CYTOLOGY", "AU:AUTOPSY", "BB:BLOOD BANK"), true));
    list.add(new FileManDD.FieldSpec(".03", "DATABASE CODE", "databaseCode", "POINTER", "0", "3", "64.061", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ALTERNATE CONCEPT", "alternateConcept", "POINTER", "0", "4", "62.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "IDENTIFIER", "identifier", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_62_47_0(list);
    return new FileManDD.FileSchema("62.47", "LAB CODE MAPPING", "^LAB(62.47,", List.copyOf(list));
  }

  private static void addFields_62_487_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FCS NAME", "fcsName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUPPORTED WARD", "supportedWard", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_487() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_62_487_0(list);
    return new FileManDD.FileSchema("62.487", "FOREIGN INTERFACE", "^LAB(62.487,", List.copyOf(list));
  }

  private static void addFields_62_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVOICE", "invoice", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHIPPING CONFIGURATION", "shippingConfiguration", "POINTER", "0", "2", "62.9", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:CANCELLED", "1:OPEN", "2:BUILDING", "3:CLOSED", "4:SHIPPED", "5:RECEIVED", "6:COMPLETED"), true));
    list.add(new FileManDD.FieldSpec(".04", "SHIP VIA", "shipVia", "POINTER", "0", "4", "62.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TEST CODING SYSTEM", "testCodingSystem", "SET_OF_CODES", "0", "5", "", List.of("0:NLT", "1:NON-VA", "2:LOINC"), false));
    list.add(new FileManDD.FieldSpec(".06", "SPECIMEN CODING SYSTEM", "specimenCodingSystem", "SET_OF_CODES", "0", "6", "", List.of("0:HL7 TABLE 0070", "1:LOCAL-NON HL7"), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIMENS", "specimens", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_62_8_0(list);
    return new FileManDD.FileSchema("62.8", "LAB SHIPPING MANIFEST", "^LAHM(62.8,", List.copyOf(list));
  }

  private static void addFields_62_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER", "identifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RECORD DATE/TIME", "recordDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "EVENT TYPE", "eventType", "SET_OF_CODES", "0", "4", "", List.of("1:SHIPPING MANIFEST", "2:ACCESSION TEST"), true));
    list.add(new FileManDD.FieldSpec(".05", "EVENT CODE", "eventCode", "POINTER", "0", "5", "64.061", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "LAB TEST", "labTest", "POINTER", "0", "8", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ASSOCIATED MANIFEST", "associatedManifest", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_62_85_0(list);
    return new FileManDD.FileSchema("62.85", "LAB SHIPPING EVENT", "^LAHM(62.85,", List.copyOf(list));
  }

  private static void addFields_62_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COLLECTING FACILITY", "collectingFacility", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "HOST FACILITY", "hostFacility", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".031", "HOST FACILITY'S SYSTEM", "hostFacilitySSystem", "POINTER", "0", "11", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("0:INACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "COLLECTING FACILITY'S SPEC ID", "collectingFacilitySSpecId", "SET_OF_CODES", "0", "5", "", List.of("0:COLLECTING FACILITY", "1:HOST FACILITY", "3:SAME SYSTEM"), true));
    list.add(new FileManDD.FieldSpec(".06", "COLLECTING FACILITY'S SYSTEM", "collectingFacilitySSystem", "POINTER", "0", "6", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LAB MESSAGING LINK", "labMessagingLink", "POINTER", "0", "7", "62.48", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SHIPPING METHOD", "shippingMethod", "POINTER", "0", "8", "62.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BARCODE MANIFEST", "barcodeManifest", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES", "2:YES-COMPACT"), false));
    list.add(new FileManDD.FieldSpec(".1", "MANIFEST RECEIPT", "manifestReceipt", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "OTHER SYSTEM IDENTIFIER", "otherSystemIdentifier", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ACCOUNT NUMBER", "accountNumber", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INCLUDE UNCOLLECTED SPECIMENS", "includeUncollectedSpecimens", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "TEST CODING SYSTEM", "testCodingSystem", "SET_OF_CODES", "0", "15", "", List.of("0:NLT", "1:NON-VA", "2:LOINC"), false));
    list.add(new FileManDD.FieldSpec(".15", "SPECIMEN CODING SYSTEM", "specimenCodingSystem", "SET_OF_CODES", "0", "16", "", List.of("0:HL7 TABLE 0070", "1:LOCAL-NON HL7"), false));
    list.add(new FileManDD.FieldSpec("44", "ORDERING LOCATION", "orderingLocation", "MULTIPLE", "44", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "TEST/PROFILE", "testProfile", "MULTIPLE", "60", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_62_9_0(list);
    return new FileManDD.FileSchema("62.9", "LAB SHIPPING CONFIGURATION", "^LAHM(62.9,", List.copyOf(list));
  }

  private static void addFields_62_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:PACKAGING", "2:PRIMARY", "3:ALIQUOT"), false));
  }

  private static FileManDD.FileSchema buildSchema_62_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_62_91_0(list);
    return new FileManDD.FileSchema("62.91", "LAB SHIPPING CONTAINER", "^LAHM(62.91,", List.copyOf(list));
  }

  private static void addFields_62_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_62_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_62_92_0(list);
    return new FileManDD.FileSchema("62.92", "LAB SHIPPING METHOD", "^LAHM(62.92,", List.copyOf(list));
  }

  private static void addFields_62_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_62_93_0(list);
    return new FileManDD.FileSchema("62.93", "LAB SHIPPING CONDITIONS", "^LAHM(62.93,", List.copyOf(list));
  }

  private static void addFields_64_036_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQ #", "seq", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "POINTED TO FILE", "pointedToFile", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DFN", "dfn", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE ORDERED", "dateOrdered", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TIME ORDERED", "timeOrdered", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE RESULTS AVAIL", "dateResultsAvail", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME RESULTS AVAIL", "timeResultsAvail", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SPECIMEN", "specimen", "POINTER", "0", "8", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RESULTS", "results", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EXTRACTION DATA", "extractionData", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIMEN COLLECTION DATE", "specimenCollectionDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SPECIMEN COLLECTION TIME", "specimenCollectionTime", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER", "provider", "POINTER", "0", "11", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_036() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_64_036_0(list);
    return new FileManDD.FileSchema("64.036", "LAB DSS LAR EXTRACT", "^LAR(64.036,", List.copyOf(list));
  }

  private static void addFields_64_061_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "SEQUENCE", "sequence", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOINC ABBR", "loincAbbr", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HL7 ABBR", "hl7Abbr", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAB ABBR", "labAbbr", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ASSOCIATED FILES", "associatedFiles", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HL7 TABLE", "hl7Table", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ATTRIBUTE", "attribute", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("U:UPDATE/STATUS", "S:SPECIMEN", "P:PRIORITY", "E:EVENT", "M:MEASUREMENTS", "G:GENERAL", "C:CHALLENGE", "PR:PROPERTY", "A:ADJUSTMENT", "CL:CLASS"), false));
    list.add(new FileManDD.FieldSpec("8", "DESCRIPTION", "description", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LOINC TABLE", "loincTable", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUBTYPE", "subtype", "POINTER", "0", "10", "64.062", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SCREEN", "screen", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LEX ABBREV", "lexAbbrev", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "SUBSCRIPT", "subscript", "SET_OF_CODES", "63", "1", "", List.of("EM:EM", "CH:CH", "BB:BB", "MI:MI", "SP:SP", "AU:AU", "CY:CY"), false));
    list.add(new FileManDD.FieldSpec("63.1", "FILE/SUBFILE", "fileSubfile", "STRING", "63", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.2", "FIELD NUMBER", "fieldNumber", "STRING", "63", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.3", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "63", "4", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.5", "STORAGE FILE", "storageFile", "NUMBER", "63", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_061() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_64_061_0(list);
    return new FileManDD.FileSchema("64.061", "LAB ELECTRONIC CODES", "^LAB(64.061,", List.copyOf(list));
  }

  private static void addFields_64_062_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "SEQUENCE", "sequence", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBR", "abbr", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_062() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_64_062_0(list);
    return new FileManDD.FileSchema("64.062", "LAB ELECTRONIC SUBTYPES", "^LAB(64.062,", List.copyOf(list));
  }

  private static void addFields_64_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NLT CODE", "nltCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTERNAL CODE", "externalCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RELEASE DATE", "releaseDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REPLACEMENT CODE", "replacementCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("CPT:CPT CODE", "SNO:SNOMED CODE", "ICD:ICD9 CODE", "NOS:NOS"), false));
    list.add(new FileManDD.FieldSpec("7", "NAME CHANGE", "nameChange", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INSTALL ERROR", "installError", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUFFIX CODE", "suffixCode", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SUFFIX CODE CHANGE", "suffixCodeChange", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FILE CHANGE", "fileChange", "NUMBER", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SYNONYM CODE", "synonymCode", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SYNONYM CODE CHANGE", "synonymCodeChange", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SYNONYM NAME", "synonymName", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SYNONYM NAME CHANGE", "synonymNameChange", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TRANSPORT", "transport", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_64_81_0(list);
    return new FileManDD.FileSchema("64.81", "LAB NLT/CPT CODES", "^LAB(64.81,", List.copyOf(list));
  }

  private static void addFields_64_9178_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUDIT FILE NAME", "auditFileName", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUDIT FIELDS", "auditFields", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_9178() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_64_9178_0(list);
    return new FileManDD.FileSchema("64.9178", "LSRP AUDIT CONFIG", "^LABAUD(64.9178,", List.copyOf(list));
  }

  private static void addFields_66_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION POINTER", "institutionPointer", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NTRT SEND METHOD", "ntrtSendMethod", "SET_OF_CODES", "0", "2", "", List.of("M:MAILMAN", "X:XML", "N:NONE DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec(".03", "AUTO REMINDERS PARAMETER", "autoRemindersParameter", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "AUDIT PURGE DAYS", "auditPurgeDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CTT TOOLING ACTIVE", "cttToolingActive", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "LAB IEN", "labIen", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBSCRIPT FOR NTRT", "subscriptForNtrt", "SET_OF_CODES", "0", "7", "", List.of("1:CH", "2:MI", "4:SP", "5:CY", "7:CH AND MI", "8:ALL SUBSCRIPTS"), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST AUTO TEST ID", "lastAutoTestId", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SEND NTRT MESSAGES", "sendNtrtMessages", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "DEFAULT NTRT MAIL GROUP", "defaultNtrtMailGroup", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DEFAULT SITE LAB MAIL GROUP", "defaultSiteLabMailGroup", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SITE LAB SERVER", "siteLabServer", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CTT TOOLING WEB ADDRESS", "cttToolingWebAddress", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CTT TOOLING PORT NUMBER", "cttToolingPortNumber", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CTT TOOLING NTRT PATH", "cttToolingNtrtPath", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CTT TOOLING SCHEMA NAME", "cttToolingSchemaName", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CTT TOOLING SCHEMA PATH", "cttToolingSchemaPath", "STRING", "6", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_66_4_0(list);
    return new FileManDD.FileSchema("66.4", "LAB MLTF MANAGED ITEMS", "^LAB(66.4,", List.copyOf(list));
  }

  private static void addFields_67_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LIM", "lim", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_67_11_0(list);
    return new FileManDD.FileSchema("67.11", "LR LAB LIM FILE", "^LAB(67.11,", List.copyOf(list));
  }

  private static void addFields_69_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROTOCOL", "protocol", "POINTER", "0", "1", "101", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Report Mail Group", "reportMailGroup", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Message Size", "messageSize", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Send Alert", "sendAlert", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "Title", "title", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Receive Alerts", "receiveAlerts", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_69_4_0(list);
    return new FileManDD.FileSchema("69.4", "LAB SEARCH/EXTRACT PROTOCOL", "^LAB(69.4,", List.copyOf(list));
  }

  private static void addFields_69_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "LAB TEST", "labTest", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ETIOLOGY", "etiology", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ANTIMICROBIAL SUSCEPTIBILITY", "antimicrobialSusceptibility", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INCLUDED SITES", "includedSites", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EXCLUDED SITES", "excludedSites", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SNOMED CODES", "snomedCodes", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RUN DATE", "runDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CYCLE", "cycle", "SET_OF_CODES", "0", "5", "", List.of("M:MONTHLY", "D:DAILY"), false));
    list.add(new FileManDD.FieldSpec("10.5", "LAG DAYS", "lagDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FIRST ENCOUNTER", "firstEncounter", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PROTOCOL", "protocol", "POINTER", "0", "7", "69.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FOLLOW PTF", "followPtf", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "PTF", "ptf", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "Description", "description", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SEX", "sex", "SET_OF_CODES", "0", "10", "", List.of("M:MALE", "F:FEMALE", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("17", "BEFORE DATE OF BIRTH", "beforeDateOfBirth", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "AFTER DATE OF BIRTH", "afterDateOfBirth", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PREVIOUS CYCLE", "previousCycle", "NUMBER", "0", "13", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_69_5_0(list);
    return new FileManDD.FileSchema("69.5", "LAB SEARCH/EXTRACT", "^LAB(69.5,", List.copyOf(list));
  }

  private static void addFields_69_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REMINDER", "reminder", "POINTER", "0", "1", "811.9", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_69_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_69_51_0(list);
    return new FileManDD.FileSchema("69.51", "LREPI REMINDER LINK", "^LAB(69.51,", List.copyOf(list));
  }

  private static void addFields_69_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "CPRS SCREEN", "cprsScreen", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "TEST SUBSCRIPT", "testSubscript", "SET_OF_CODES", "0", "4", "", List.of("MI:MI", "BB:BB", "EM:EM", "SP:SP", "CY:CY", "AU:AU", "CH:CH"), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "QUESTIONS", "questions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "URL LINK", "urlLink", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CPRS ID NAME", "cprsIdName", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_69_71_0(list);
    return new FileManDD.FileSchema("69.71", "LR CPRS PARAMETERS", "^LAB(69.71,", List.copyOf(list));
  }

  private static void addFields_69_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".18", "BLOOD DONOR UNIT ID PREFIX", "bloodDonorUnitIdPrefix", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "DEFAULT LAB OOS LOCATION", "defaultLabOosLocation", "POINTER", ".8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "10", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "IMMED LAB COLLECT DIV.", "immedLabCollectDiv", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BLOOD BANK DEFAULTS", "bloodBankDefaults", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "BLOOD BANK DIVISION", "bloodBankDivision", "MULTIPLE", "8.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOSPITAL SITE", "hospitalSite", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*ASK PROVIDER", "askProvider", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "QUE CH,HE,etc VERIFIED TEST(S)", "queChHeEtcVerifiedTestS", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11.1", "ASK FROZEN SECTION", "askFrozenSection", "SET_OF_CODES", "11", "1", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.2", "ASK SURG PATH DIAGNOSIS", "askSurgPathDiagnosis", "SET_OF_CODES", "11", "2", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.3", "ASK CYTOPATH DIAGNOSIS", "askCytopathDiagnosis", "SET_OF_CODES", "11", "3", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.4", "ASK EM DIAGNOSIS", "askEmDiagnosis", "SET_OF_CODES", "11", "4", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.5", "QUE MICRO VERIFIED TESTS(S)", "queMicroVerifiedTestsS", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PRINT LABELS", "printLabels", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "ALLOW LAB TO ADD PATIENTS", "allowLabToAddPatients", "SET_OF_CODES", "0", "6", "", List.of("0:NO"), true));
    list.add(new FileManDD.FieldSpec("14", "CHOICE OF ACCESSION NUMBERS", "choiceOfAccessionNumbers", "SET_OF_CODES", "0", "8", "", List.of("1:ALLOWED", "0:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("15", "GRACE PERIOD FOR ORDERS", "gracePeriodForOrders", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "GRACE PERIOD FOR CUMULATIVE", "gracePeriodForCumulative", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "WKLD STATS ON", "wkldStatsOn", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17.1", "*AMIS/CAP DEFAULT", "amisCapDefault", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "*GRACE PERIOD FOR STATISTICS", "gracePeriodForStatistics", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "GRACE PERIOD FOR INACTIVITY", "gracePeriodForInactivity", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DAYS BACK FOR DELTA CHECKS", "daysBackForDeltaChecks", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.913", "LAST IEN PROCESSED", "lastIenProcessed", "NUMBER", "64.9103", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.914", "LAST DATE PROCESSED", "lastDateProcessed", "DATE_FM", "64.9103", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.915", "PENDING ORDER OBS DATE", "pendingOrderObsDate", "DATE_FM", "64.9104", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.3", "LOINC HISTORICAL MAPPING DATE", "loincHistoricalMappingDate", "DATE_FM", "95", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.31", "LOINC HISTORICAL LAST LRDFN", "loincHistoricalLastLrdfn", "NUMBER", "95", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DEFAULT BLOOD SPECIMEN", "defaultBloodSpecimen", "POINTER", "1", "1", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "DEFAULT URINE SPECIMEN", "defaultUrineSpecimen", "POINTER", "1", "2", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "DEFAULT SERUM SPECIMEN", "defaultSerumSpecimen", "POINTER", "1", "3", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "DEFAULT PLASMA SPECIMEN", "defaultPlasmaSpecimen", "POINTER", "1", "4", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "DEFAULT UNKNOWN SPECIMEN", "defaultUnknownSpecimen", "POINTER", "1", "5", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("150.1", "DEFAULT NATURE OF ORDER", "defaultNatureOfOrder", "POINTER", "OR", "1", "100.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.2", "DEFAULT DC REASON", "defaultDcReason", "POINTER", "OR", "2", "100.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.3", "CANCEL ON ADMIT", "cancelOnAdmit", "SET_OF_CODES", "OR", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("150.4", "CANCEL ON DISCHARGE", "cancelOnDischarge", "SET_OF_CODES", "OR", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("150.5", "CANCEL ON SPECIALTY TRANSFER", "cancelOnSpecialtyTransfer", "SET_OF_CODES", "OR", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "MICRO SURVEY REPORT DEFAULTS", "microSurveyReportDefaults", "MULTIPLE", "MIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "MICRO TREND REPORT DEFAULTS", "microTrendReportDefaults", "MULTIPLE", "MIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "MICRO REPORT FORMAT", "microReportFormat", "SET_OF_CODES", "0", "11", "", List.of("I:INTERPRETATION ONLY", "R:RESULT ONLY", "B:BOTH INTERPRETATION AND RESULT"), false));
    list.add(new FileManDD.FieldSpec("203", "MICRO DEFAULT TEMPLATE", "microDefaultTemplate", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "MICRO OTHER TEMPLATE", "microOtherTemplate", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "DOWNLOAD FULL DATA", "downloadFullData", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("300", "HOLD-OVER SORT URGENCY", "holdOverSortUrgency", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("301", "DEFAULT URGENCY", "defaultUrgency", "POINTER", "3", "2", "62.05", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "LABEL TYPE", "labelType", "SET_OF_CODES", "3", "3", "", List.of("1:2X5 UNEVEN", "2:ORDER # FIRST", "3:MEDLAB", "4:SITE FILE", "5:SITE DEVELOPED (VAF 10-1392)", "6:INTERMEC 1X3", "7:INTERMEC 2X1"), false));
    list.add(new FileManDD.FieldSpec("303", "LOG PRINTER FOR ROUTINE LC", "logPrinterForRoutineLc", "POINTER", "3", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "RESERVED FIELD #1", "reservedField1", "SET_OF_CODES", "3", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("350", "PRINTER DIVISION", "printerDivision", "MULTIPLE", "3.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "LABEL DEVICE", "labelDevice", "MULTIPLE", "3.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "PHLEBOTOMY ORDER CUT-OFF TIME", "phlebotomyOrderCutOffTime", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COLLECT THURSDAY ORDERS IN ", "collectThursdayOrdersIn", "NUMBER", "5", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("501", "COLLECT FRIDAYS ORDERS IN", "collectFridaysOrdersIn", "NUMBER", "5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("502", "COLLECT SATURDAYS ORDERS IN", "collectSaturdaysOrdersIn", "NUMBER", "5", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503", "COLLECT SUNDAYS ORDERS IN", "collectSundaysOrdersIn", "NUMBER", "5", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("504", "COLLECT MONDAYS ORDERS IN", "collectMondaysOrdersIn", "NUMBER", "5", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("505", "COLLECT TUESDAYS ORDERS IN", "collectTuesdaysOrdersIn", "NUMBER", "5", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("506", "COLLECT WEDNESDAYS ORDERS IN", "collectWednesdaysOrdersIn", "NUMBER", "5", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("507", "IGNORE HOLIDAYS", "ignoreHolidays", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("509", "EXCEPTED LOCATIONS", "exceptedLocations", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "BUILDING COLLECTION LIST", "buildingCollectionList", "SET_OF_CODES", "5", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("511", "COLLECTION LIST BUILD $H", "collectionListBuildH", "STRING", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "COLLECTION LIST BUILDER (DUZ)", "collectionListBuilderDuz", "NUMBER", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "COLLECTION LIST TIME", "collectionListTime", "DATE_FM", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("514", "COLLECTION LIST PRINT COUNT", "collectionListPrintCount", "NUMBER", "5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "DATE ROLLOVER LAST RUN", "dateRolloverLastRun", "STRING", "RO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521", "ROLLOVER RUNNING", "rolloverRunning", "SET_OF_CODES", "RO", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("530", "STANDARD LOCATIONS ONLY", "standardLocationsOnly", "SET_OF_CODES", "1", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("600", "ARCHIVE DATA", "archiveData", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "DEFAULT PROVIDER", "defaultProvider", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("602", "COMBINE TEST DURING ORDER", "combineTestDuringOrder", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("603", "LAST LRDFN ARCHIVE SEARCH", "lastLrdfnArchiveSearch", "NUMBER", "LRDFN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("604", "LAST PURGED LRDFN FROM ARCHIVE", "lastPurgedLrdfnFromArchive", "NUMBER", "PURGE LRDFN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("605", "TAPE NUMBER", "tapeNumber", "NUMBER", "TAPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("606", "# OF DAYS FOR ERRORS", "ofDaysForErrors", "NUMBER", "ER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("607", "DEFAULT OPT TREATING SP. ", "defaultOptTreatingSp", "POINTER", "0", "19", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("608", "LRNIGHT", "lrnight", "STRING", "NITE", "1", "", List.of(), false));
  }

  private static void addFields_69_9_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("609", "PHLEB/STOP CODE RUNNING", "phlebStopCodeRunning", "DATE_FM", "NITE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("611", "CLINIC STOP CODE", "clinicStopCode", "POINTER", "NITE", "3", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("612", "COUNTING BB WORKLOAD", "countingBbWorkload", "STRING", "NITE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("613", "URGENCY ALERT", "urgencyAlert", "POINTER", "0", "20", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("614", "*TRAMSMIT CLINIC STOP CODES", "tramsmitClinicStopCodes", "SET_OF_CODES", "NITE", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("615", "PCE/VSIT ON", "pceVsitOn", "SET_OF_CODES", "VSIT", "1", "", List.of("0:OFF", "1:PCE/VSIT ONLY", "2:BOTH PCE/VSIT AND STOP CODES"), false));
    list.add(new FileManDD.FieldSpec("616", "COLLECT WKLD LOG FILE DATA", "collectWkldLogFileData", "SET_OF_CODES", "NITE", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("617", "PCE DEFAULT PROVIDER", "pceDefaultProvider", "POINTER", "12", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("618", "DIVISION PARAMETERS", "divisionParameters", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("619", "AP ESIG ON", "apEsigOn", "SET_OF_CODES", "15", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("620", "PANEL PROCESS DATE", "panelProcessDate", "DATE_FM", "VSIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21661", "CPRS AP DIALOG ON", "cprsApDialogOn", "SET_OF_CODES", "21661", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_69_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(92);
    addFields_69_9_0(list);
    addFields_69_9_1(list);
    return new FileManDD.FileSchema("69.9", "LABORATORY SITE", "^LAB(69.9,", List.copyOf(list));
  }

  private static void addFields_69_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Version #", "version", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Routine", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Distribution Date", "distributionDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DELETED OPTIONS", "deletedOptions", "MULTIPLE", "DO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DELETE PRINT TEMPLATE", "deletePrintTemplate", "MULTIPLE", "PRT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DELETE SORT TEMPLATE", "deleteSortTemplate", "MULTIPLE", "SORT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DELETE EDIT TEMPLATE", "deleteEditTemplate", "MULTIPLE", "EDIT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_69_91_0(list);
    return new FileManDD.FileSchema("69.91", "LR ROUTINE INTEGRITY CHECKER", "^LAB(69.91,", List.copyOf(list));
  }

  private static void addFields_95_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARCHIVE NUMBER", "archiveNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE", "file", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SEARCH TEMPLATE", "searchTemplate", "POINTER", "0", "3", ".401", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PRINT TEMPLATE", "printTemplate", "POINTER", "0", "4", ".4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SELECT DATE", "selectDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ARCHIVER", "archiver", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NUMBER OF ITEMS TO ARCHIVE", "numberOfItemsToArchive", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ARCHIVAL STATUS", "archivalStatus", "SET_OF_CODES", "0", "8", "", List.of("1:SELECTED", "2:ARCHIVED", "3:CLEARED", "90:PURGED"), false));
    list.add(new FileManDD.FieldSpec("7.5", "SELECTOR", "selector", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PURGER", "purger", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ARCHIVE DATE", "archiveDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PURGE DATE", "purgeDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE LAST PRINTED", "dateLastPrinted", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ARCHIVING ACTION IN PROGRESS", "archivingActionInProgress", "SET_OF_CODES", "0", "13", "", List.of("1:SELECTING", "2:ARCHIVING", "3:CLEARING", "90:PURGING", "99:CANCELLING"), false));
    list.add(new FileManDD.FieldSpec("13", "DATE/TIME ACTIVITY BEGAN", "dateTimeActivityBegan", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "USER PERFORMING ACTION", "userPerformingAction", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DESTINATION FILE", "destinationFile", "POINTER", "0", "16", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ARCHIVE DEVICE LABEL", "archiveDeviceLabel", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ARCHIVE TASK NUMBER", "archiveTaskNumber", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "BEGINNING DATE", "beginningDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENDING DATE", "endingDate", "DATE_FM", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_95_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_95_11_0(list);
    return new FileManDD.FileSchema("95.11", "LAB ARCHIVAL ACTIVITY", "^LAB(95.11,", List.copyOf(list));
  }

  private static void addFields_95_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMPONENT", "component", "POINTER", "0", "2", "95.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "CHALLENGE", "challenge", "POINTER", "0", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "ADJUSTMENT", "adjustment", "POINTER", "0", "4", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "NON-PATIENT SPECIMEN", "nonPatientSpecimen", "POINTER", "0", "5", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROPERTY", "property", "POINTER", "0", "6", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIME ASPECT", "timeAspect", "POINTER", "0", "7", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TIME MODIFIER", "timeModifier", "POINTER", "0", "17", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM", "system", "POINTER", "0", "8", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SCALE TYPE", "scaleType", "POINTER", "0", "9", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "METHOD TYPE", "methodType", "POINTER", "0", "10", "64.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLASS", "classVal", "POINTER", "0", "11", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE", "source", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "UNITS", "units", "POINTER", "0", "14", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NORMAL RANGE", "normalRange", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MOLAR MASS", "molarMass", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHECK DIGIT", "checkDigit", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATUS", "status", "SET_OF_CODES", "4", "1", "", List.of("1:DEL", "2:TRIAL", "3:DISCOURAGED"), false));
    list.add(new FileManDD.FieldSpec("21", "MAP TO", "mapTo", "POINTER", "4", "2", "95.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE LAST CHANGED", "dateLastChanged", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CHANGE TYPE", "changeType", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CHANGE REASON", "changeReason", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "EUCLIDES CODE", "euclidesCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ASTM CODE", "astmCode", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "IUPAC CODE", "iupacCode", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SNOMED CODE", "snomedCode", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "VA CODE", "vaCode", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "METPATH CODE", "metpathCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "HCFA CODE", "hcfaCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "CDC CODE", "cdcCode", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "GPI CODE", "gpiCode", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "IUPAC ANALYTE CODE", "iupacAnalyteCode", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CLASSTYPE", "classtype", "SET_OF_CODES", "3", "1", "", List.of("1:LABORATORY", "2:CLINICAL", "3:CLAIMS", "4:SURVEYS"), false));
    list.add(new FileManDD.FieldSpec("50", "RELATED NAMES", "relatedNames", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "UNITS REQUIRED", "unitsRequired", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO", "Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "ANSWERLIST", "answerlist", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SCOPE", "scope", "MULTIPLE", "70", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "FULLY SPECIFIED NAME", "fullySpecifiedName", "STRING", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SHORTNAME", "shortname", "STRING", "81", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "VA COMMON DISPLAY NAME", "vaCommonDisplayName", "STRING", "82", "E1,100", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "LONG COMMON NAME", "longCommonName", "STRING", "83", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "EXTERNAL COPYRIGHT NOTICE", "externalCopyrightNotice", "WORD_PROCESSING", "84", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "EXAMPLE UCUM UNITS", "exampleUcumUnits", "STRING", "85", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "REPEAT OBSERVATION", "repeatObservation", "STRING", "86", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "COMMENTS", "comments", "WORD_PROCESSING", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_95_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_95_3_0(list);
    return new FileManDD.FileSchema("95.3", "LAB LOINC", "^LAB(95.3,", List.copyOf(list));
  }

  private static void addFields_95_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPONENT", "component", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTIVE NAME", "descriptiveName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY NAME", "displayName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RELATED NAME", "relatedName", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_95_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_95_31_0(list);
    return new FileManDD.FileSchema("95.31", "LAB LOINC COMPONENT", "^LAB(95.31,", List.copyOf(list));
  }

  private static void addFields_95_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY IDENTIFIER", "entryIdentifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODE SYSTEM", "codeSystem", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("0:LOADED", ".5:DEFER", ".7:PROCESSING EXECPTION", "1:PROCESSED", "2:DISCARD"), false));
    list.add(new FileManDD.FieldSpec("5", "MAPPING STATUS", "mappingStatus", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS DATE", "statusDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "FIELD REFERENCE", "fieldReference", "MULTIPLE", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_95_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_95_4_0(list);
    return new FileManDD.FileSchema("95.4", "LAB MAPPING TRANSPORT", "^LAHM(95.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(95.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double code,
      String component,
      String challenge,
      String adjustment,
      String nonPatientSpecimen,
      String property,
      String timeAspect,
      String system,
      String scaleType,
      String methodType,
      String classVal,
      String source,
      String normalRange,
      String units,
      Double checkDigit,
      String molarMass,
      String timeModifier,
      String unitsRequired,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "95.3",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (code != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(code));
      if (component != null && !component.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, component);
      if (challenge != null && !challenge.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, challenge);
      if (adjustment != null && !adjustment.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, adjustment);
      if (nonPatientSpecimen != null && !nonPatientSpecimen.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, nonPatientSpecimen);
      if (property != null && !property.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, property);
      if (timeAspect != null && !timeAspect.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, timeAspect);
      if (system != null && !system.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, system);
      if (scaleType != null && !scaleType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, scaleType);
      if (methodType != null && !methodType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, methodType);
      if (classVal != null && !classVal.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, classVal);
      if (source != null && !source.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, source);
      if (normalRange != null && !normalRange.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, normalRange);
      if (units != null && !units.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, units);
      if (checkDigit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(checkDigit));
      if (molarMass != null && !molarMass.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, molarMass);
      if (timeModifier != null && !timeModifier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, timeModifier);
      if (unitsRequired != null && !unitsRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, unitsRequired);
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
      return new State(id, "LA", 53, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("la-53-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("la-53-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("la-53-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public LA53Entity(EventSourcedEntityContext context) {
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

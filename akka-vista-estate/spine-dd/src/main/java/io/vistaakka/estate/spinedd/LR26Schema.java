package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: LR | Name: LAB SERVICE | ^DIC(9.4) IEN: 26 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 61 (61 with live ^DD schemas, 1008 total ^DD fields)
 */
public final class LR26Schema {
  private LR26Schema() {}

  public static final String PRIMARY_FILE_NUM = "64";
  public static final int DD_FILES_TYPED = 61;
  public static final int DD_FIELDS_TYPED = 1008;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("60", buildSchema_60());
    map.put("61", buildSchema_61());
    map.put("61.1", buildSchema_61_1());
    map.put("61.2", buildSchema_61_2());
    map.put("61.3", buildSchema_61_3());
    map.put("61.4", buildSchema_61_4());
    map.put("61.5", buildSchema_61_5());
    map.put("61.6", buildSchema_61_6());
    map.put("62", buildSchema_62());
    map.put("62.05", buildSchema_62_05());
    map.put("62.06", buildSchema_62_06());
    map.put("62.07", buildSchema_62_07());
    map.put("62.1", buildSchema_62_1());
    map.put("62.2", buildSchema_62_2());
    map.put("62.3", buildSchema_62_3());
    map.put("62.4", buildSchema_62_4());
    map.put("62.5", buildSchema_62_5());
    map.put("62.55", buildSchema_62_55());
    map.put("62.6", buildSchema_62_6());
    map.put("63", buildSchema_63());
    map.put("63.9999", buildSchema_63_9999());
    map.put("64", buildSchema_64());
    map.put("64.03", buildSchema_64_03());
    map.put("64.05", buildSchema_64_05());
    map.put("64.1", buildSchema_64_1());
    map.put("64.19999", buildSchema_64_19999());
    map.put("64.2", buildSchema_64_2());
    map.put("64.21", buildSchema_64_21());
    map.put("64.22", buildSchema_64_22());
    map.put("64.3", buildSchema_64_3());
    map.put("64.5", buildSchema_64_5());
    map.put("64.6", buildSchema_64_6());
    map.put("64.7", buildSchema_64_7());
    map.put("65", buildSchema_65());
    map.put("65.4", buildSchema_65_4());
    map.put("65.5", buildSchema_65_5());
    map.put("65.9", buildSchema_65_9());
    map.put("66", buildSchema_66());
    map.put("66.2", buildSchema_66_2());
    map.put("66.3", buildSchema_66_3());
    map.put("66.5", buildSchema_66_5());
    map.put("66.9", buildSchema_66_9());
    map.put("67", buildSchema_67());
    map.put("67.1", buildSchema_67_1());
    map.put("67.2", buildSchema_67_2());
    map.put("67.3", buildSchema_67_3());
    map.put("67.4", buildSchema_67_4());
    map.put("67.9", buildSchema_67_9());
    map.put("67.99999", buildSchema_67_99999());
    map.put("68", buildSchema_68());
    map.put("68.2", buildSchema_68_2());
    map.put("68.4", buildSchema_68_4());
    map.put("69", buildSchema_69());
    map.put("69.1", buildSchema_69_1());
    map.put("69.2", buildSchema_69_2());
    map.put("69.6", buildSchema_69_6());
    map.put("69.86", buildSchema_69_86());
    map.put("69.87", buildSchema_69_87());
    map.put("69.9", buildSchema_69_9());
    map.put("69.91", buildSchema_69_91());
    map.put("95", buildSchema_95());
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

  private static void addFields_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ICDO CODE", "icdoCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HL7 CODE", "hl7Code", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LEDI HL7", "lediHl7", "POINTER", "0", "9", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0961", "TIME ASPECT", "timeAspect", "POINTER", "0", "10", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SEX SPECIFIC", "sexSpecific", "SET_OF_CODES", "0", "3", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGH", "weigh", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.1", "COLLECTION SAMPLE", "collectionSample", "POINTER", "0", "6", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.05", "*NEGATIVE BACTERIOLOGY COMMENT", "negativeBacteriologyComment", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9103", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_61_0(list);
    return new FileManDD.FileSchema("61", "TOPOGRAPHY FIELD", "^LAB(61,", List.copyOf(list));
  }

  private static void addFields_61_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ON SHORT LIST", "onShortList", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_1_0(list);
    return new FileManDD.FileSchema("61.1", "MORPHOLOGY FIELD", "^LAB(61.1,", List.copyOf(list));
  }

  private static void addFields_61_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.6", "CLASS/GROUP-TRIBE/FAMILY", "classGroupTribeFamily", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GRAM STAIN", "gramStain", "SET_OF_CODES", "0", "3", "", List.of("P:GRAM POSITIVE", "N:GRAM NEGATIVE", "I:INDETERMINATE"), false));
    list.add(new FileManDD.FieldSpec("3.5", "*BIOCHEMICAL WORKUP", "biochemicalWorkup", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IDENTIFIER", "identifier", "SET_OF_CODES", "0", "5", "", List.of("B:BACTERIUM", "F:FUNGUS", "P:PARASITE", "M:MYCOBACTERIUM", "V:VIRUS", "C:CHEMICAL", "D:DRUG", "R:RICKETTSIAE", "A:PHYSICAL AGENT"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUSCEPTIBILITY EDIT TEMPLATE", "susceptibilityEditTemplate", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*SENSITIVITY DISPLAY TEMPLATE", "sensitivityDisplayTemplate", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HEALTH DEPT REPORT", "healthDeptReport", "SET_OF_CODES", "0", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "ETIOLOGY WKLD CODE", "etiologyWkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9102", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_61_2_0(list);
    return new FileManDD.FileSchema("61.2", "ETIOLOGY FIELD", "^LAB(61.2,", List.copyOf(list));
  }

  private static void addFields_61_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CORRESPONDING ANTIGEN/ANTIBODY", "correspondingAntigenAntibody", "POINTER", "0", "4", "61.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPATIBILITY FACTOR", "compatibilityFactor", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "SECTION", "section", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IDENTIFIER", "identifier", "SET_OF_CODES", "0", "5", "", List.of("AN:BLOOD GROUP ANTIGEN", "AB:BLOOD GROUP ANTIBODY", "HL:HLA ANTIGEN"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMMENT", "comment", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "WKLD CODE", "wkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_61_3_0(list);
    return new FileManDD.FileSchema("61.3", "FUNCTION FIELD", "^LAB(61.3,", List.copyOf(list));
  }

  private static void addFields_61_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_61_4_0(list);
    return new FileManDD.FileSchema("61.4", "DISEASE FIELD", "^LAB(61.4,", List.copyOf(list));
  }

  private static void addFields_61_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.3", "ASK RESULT", "askResult", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_5_0(list);
    return new FileManDD.FileSchema("61.5", "PROCEDURE FIELD", "^LAB(61.5,", List.copyOf(list));
  }

  private static void addFields_61_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_61_6_0(list);
    return new FileManDD.FileSchema("61.6", "OCCUPATION FIELD", "^LAB(61.6,", List.copyOf(list));
  }

  private static void addFields_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DEFAULT SPECIMEN", "defaultSpecimen", "POINTER", "0", "2", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TUBE TOP COLOR", "tubeTopColor", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VOLUME LARGE", "volumeLarge", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VOLUME SMALL", "volumeSmall", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAB SECTION", "labSection", "POINTER", "0", "6", "62.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CAN LAB COLLECT", "canLabCollect", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9101", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COLLECTION WKLD CODE", "collectionWkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_62_0(list);
    return new FileManDD.FileSchema("62", "COLLECTION SAMPLE", "^LAB(62,", List.copyOf(list));
  }

  private static void addFields_62_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "URGENCY", "urgency", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CAN LAB COLLECT?", "canLabCollect", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "WORKLOAD ONLY", "workloadOnly", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "HL7 CODE", "hl7Code", "SET_OF_CODES", "0", "4", "", List.of("S:Stat (with highest priority)", "A:ASAP (Fill after S orders)", "R:Routine", "P:Preop", "T:Timing critical (do as near as possible to requested time)", "C:Callback", "PRN:As Needed"), false));
    list.add(new FileManDD.FieldSpec("4", "LEDI HL7", "lediHl7", "POINTER", "0", "5", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LABEL PRINT", "labelPrint", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES", "2:YES, REVERSE FIELD"), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_62_05_0(list);
    return new FileManDD.FileSchema("62.05", "URGENCY", "^LAB(62.05,", List.copyOf(list));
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

  private static void addFields_62_07_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXECUTE CODE", "executeCode", "STRING", ".1", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PURGE CONTROL", "purgeControl", "SET_OF_CODES", "0", "2", "", List.of("DAILY:D", "MONTHLY:M", "QUARTERLY:Q", "YEARLY:Y"), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("I:IDENTITY", "V:VERIFICATION", "A:ACCESSION", "L:LOADLIST", "E:EDIT", "C:COMMENT", "X:XECUTE", "D:DATA", "W:WORKLOAD"), true));
    list.add(new FileManDD.FieldSpec("4", "HELP PROMPT", "helpPrompt", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SUBSCRIPT NAME", "subscriptName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "EXECUTE WKLD CODE", "executeWkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "SITE NOTES DATE", "siteNotesDate", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_07() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_62_07_0(list);
    return new FileManDD.FileSchema("62.07", "EXECUTE CODE", "^LAB(62.07,", List.copyOf(list));
  }

  private static void addFields_62_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "XECUTABLE CODE", "xecutableCode", "STRING", "1", "E1,250", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "OVERFLOW 1", "overflow1", "STRING", "2", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SITE NOTES DATE", "siteNotesDate", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "TEST NAME FOR INPUT VALUE 1", "testNameForInputValue1", "POINTER", "5", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.2", "TEST NAME FOR INPUT VALUE 2", "testNameForInputValue2", "POINTER", "5", "2", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.3", "TEST NAME FOR INPUT VALUE 3", "testNameForInputValue3", "POINTER", "5", "3", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.1", "TEST NAME FOR OUTPUT VALUE 1", "testNameForOutputValue1", "POINTER", "5", "4", "60", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_62_1_0(list);
    return new FileManDD.FileSchema("62.1", "DELTA CHECKS", "^LAB(62.1,", List.copyOf(list));
  }

  private static void addFields_62_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUBSCRIPT", "subscript", "SET_OF_CODES", "0", "2", "", List.of("CH:CHEM, HEM, TOX, SER, RIA, ETC.", "MI:MICROBIOLOGY", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "CY:CYTOLOGY", "AU:AUTOPSY", "BB:BLOOD BANK", "AD:ADMINISTRATIVE"), true));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "LAB SUB-SECTION(S)", "labSubSectionS", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MAJOR SECTION", "majorSection", "POINTER", "0", "4", "62.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_62_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_62_2_0(list);
    return new FileManDD.FileSchema("62.2", "LAB SECTION", "^LAB(62.2,", List.copyOf(list));
  }

  private static void addFields_62_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EXCLUDE DATA ENTRY", "excludeDataEntry", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "MIMIC SPECIMEN", "mimicSpecimen", "POINTER", "0", "5", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "IDENTIFIER/LOT #", "identifierLot", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEST", "test", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARALLEL CONTROL", "parallelControl", "POINTER", "0", "3", "62.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACCESSION TEST", "accessionTest", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_62_3_0(list);
    return new FileManDD.FileSchema("62.3", "LAB CONTROL NAME", "^LAB(62.3,", List.copyOf(list));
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

  private static void addFields_62_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPANSION", "expansion", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SCREEN", "screen", "SET_OF_CODES", "0", "4", "", List.of("L:LAB", "E:AP EM", "S:AP SURG", "C:AP CYTO", "M:MICRO", "G:GRAM STAIN", "F:FUNGUS", "T:TB", "P:PARASITE", "V:VIRUS", "Y:SPUTUM SCREEN", "W:SMEAR"), false));
    list.add(new FileManDD.FieldSpec("6", "SORTING GROUP", "sortingGroup", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLURAL", "plural", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIMEN DESCRIPTION", "specimenDescription", "WORD_PROCESSING", "WP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_62_5_0(list);
    return new FileManDD.FileSchema("62.5", "LAB DESCRIPTIONS", "^LAB(62.5,", List.copyOf(list));
  }

  private static void addFields_62_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WILL STAND FOR", "willStandFor", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_62_55_0(list);
    return new FileManDD.FileSchema("62.55", "AGGLUTINATION STRENGTH", "^LAB(62.55,", List.copyOf(list));
  }

  private static void addFields_62_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ACCESSION TEST GROUP", "accessionTestGroup", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAB SECTION", "labSection", "POINTER", "0", "2", "62.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LAB ONLY", "labOnly", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "LAB COLLECT ONLY", "labCollectOnly", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY ORDER", "displayOrder", "SET_OF_CODES", "0", "5", "", List.of("0:CONTINUOUS", "1:INTERNAL NUMBER"), false));
    list.add(new FileManDD.FieldSpec("1", "TEST", "test", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_62_6_0(list);
    return new FileManDD.FileSchema("62.6", "ACCESSION TEST GROUP", "^LAB(62.6,", List.copyOf(list));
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

  private static void addFields_63_9999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LRDFN", "lrdfn", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT FILE", "parentFile", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "NAME", "name", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CHEM, HEM, TOX, RIA, SER, etc.", "chemHemToxRiaSerEtc", "MULTIPLE", "CH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MICROBIOLOGY", "microbiology", "MULTIPLE", "MI", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_63_9999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_63_9999_0(list);
    return new FileManDD.FileSchema("63.9999", "ARCHIVED LR DATA", "^LAR(\"Z\",", List.copyOf(list));
  }

  private static void addFields_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PRINT NAME", "printName", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "WKLD CODE", "wkldCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "WKLD UNIT WEIGHT", "wkldUnitWeight", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BILLABLE PROCEDURE", "billableProcedure", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "Reserve 1", "reserve1", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "UNIT FOR COUNT", "unitForCount", "POINTER", "0", "7", "64.22", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "COST", "cost", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRICE", "price", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SORTING GROUP", "sortingGroup", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Reserve 3", "reserve3", "SET_OF_CODES", "0", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "MANUFACTURER", "manufacturer", "POINTER", "0", "14", "64.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "WKLD CODE LAB SECTION", "wkldCodeLabSection", "POINTER", "0", "15", "64.21", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "DSS Feeder Key", "dssFeederKey", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "ACTIVATE WKLD CODE", "activateWkldCode", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "BATCH ANALYZER", "batchAnalyzer", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "CODE", "code", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SPECIMEN", "specimen", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LOCAL ACC AREA", "localAccArea", "POINTER", "6", "1", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ACC AREA NAME", "accAreaName", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ASSOCIATED NAME", "associatedName", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "WKLD CODE NOTES", "wkldCodeNotes", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT LOINC CODE", "defaultLoincCode", "POINTER", "9", "1", "95.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "TIME ASPECT", "timeAspect", "POINTER", "9", "2", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.3", "UNITS", "units", "POINTER", "9", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "DATA LOCATION", "dataLocation", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.5", "TEST", "test", "POINTER", "9", "5", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ES DISPLAY ORDER", "esDisplayOrder", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "MI/AP DATABASE CODE", "miApDatabaseCode", "POINTER", "63", "1", "64.061", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_64_0(list);
    return new FileManDD.FileSchema("64", "WKLD CODE", "^LAM(", List.copyOf(list));
  }

  private static void addFields_64_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQ NUMBER", "seqNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROVIDER", "provider", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT NAME", "patientName", "POINTER", "0", "3", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE COMPLETE", "dateComplete", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REPORTING SITE", "reportingSite", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LOCATION TYPE", "locationType", "SET_OF_CODES", "0", "6", "", List.of("C:CLINIC", "M:MODULE", "W:WARD", "Z:OTHER LOCATION", "N:NON-CLINIC STOP", "F:FILE AREA", "I:IMAGING", "OR:OPERATING ROOM"), false));
    list.add(new FileManDD.FieldSpec("6", "ACCESSION AREA", "accessionArea", "POINTER", "0", "7", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LAB TEST NAME", "labTestName", "POINTER", "0", "8", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "URGENCY OF TEST", "urgencyOfTest", "POINTER", "0", "9", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "10", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "WKLD CODE", "wkldCode", "POINTER", "0", "11", "64", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LRIDT", "lridt", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE COLLECTED", "dateCollected", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DATE ORDERED", "dateOrdered", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "15", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ACCESSION FILE INDEX", "accessionFileIndex", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SPECIMEN", "specimen", "POINTER", "0", "17", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE OF EXTRACT", "dateOfExtract", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LAB BILLABLE PROCEDURE", "labBillableProcedure", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "DSS FEEDER KEY", "dssFeederKey", "SET_OF_CODES", "2", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "DATA NAME", "dataName", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATA LOCATION", "dataLocation", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PATHOLOGIST", "pathologist", "POINTER", "2", "5", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_64_03_0(list);
    return new FileManDD.FileSchema("64.03", "WKLD LOG FILE", "^LRO(64.03,", List.copyOf(list));
  }

  private static void addFields_64_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WKLD CODE", "wkldCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ASSIGNMENT CODE", "assignmentCode", "SET_OF_CODES", "0", "3", "", List.of("L:Lab Mgmt", "T:Tech Mgmt", "C:Clerical", "A:ADP", "S:Sect Sp.", "E:Ed", "O:Other", "M:Misc", "TO:Total", "N: Nonproductive", "CO:Computer-Oriented", "D:Dept Sp."), true));
    list.add(new FileManDD.FieldSpec("3", "INSTITUTION", "institution", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_64_05_0(list);
    return new FileManDD.FileSchema("64.05", "NON WKLD PROCEDURES", "^LAB(64.05,", List.copyOf(list));
  }

  private static void addFields_64_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE", "date", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "GENERAL COMMENTS", "generalComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WKLD CODE COMMENTS", "wkldCodeComments", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_64_1_0(list);
    return new FileManDD.FileSchema("64.1", "WKLD DATA", "^LRO(64.1,", List.copyOf(list));
  }

  private static void addFields_64_19999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GENERAL COMMENTS", "generalComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WKLD CODE COMMENTS", "wkldCodeComments", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_19999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_64_19999_0(list);
    return new FileManDD.FileSchema("64.19999", "ARCHIVED WKLD DATA", "^LAR(64.19999,", List.copyOf(list));
  }

  private static void addFields_64_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "WKLD SUFFIX CODE", "wkldSuffixCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UNIT WEIGHT", "unitWeight", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BILLABLE PROCEDURE", "billableProcedure", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "Reserved 1", "reserved1", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "UNIT FOR COUNT", "unitForCount", "POINTER", "0", "7", "64.22", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COST", "cost", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRICE", "price", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SORTING GROUP", "sortingGroup", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIAL CODE", "specialCode", "SET_OF_CODES", "0", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "MANUFACTURER", "manufacturer", "POINTER", "0", "14", "64.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "WKLD CODE LAB SECTION", "wkldCodeLabSection", "POINTER", "0", "15", "64.21", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "Reserved 3", "reserved3", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ACTIVATE WKLD CODE", "activateWkldCode", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "BATCH ANALYZER", "batchAnalyzer", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "PRINT NAME", "printName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "VENDOR", "vendor", "STRING", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_64_2_0(list);
    return new FileManDD.FileSchema("64.2", "WKLD SUFFIX CODES", "^LAB(64.2,", List.copyOf(list));
  }

  private static void addFields_64_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREV", "abbrev", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAB DIVISION", "labDivision", "SET_OF_CODES", "0", "4", "", List.of("AP:ANATOMIC PATH", "CP:CLINICAL PATH", "GL:GENERAL LAB SUPPORT"), true));
  }

  private static FileManDD.FileSchema buildSchema_64_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_64_21_0(list);
    return new FileManDD.FileSchema("64.21", "WKLD CODE LAB SECT", "^LAB(64.21,", List.copyOf(list));
  }

  private static void addFields_64_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREV", "abbrev", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Full Name", "fullName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_64_22_0(list);
    return new FileManDD.FileSchema("64.22", "WKLD ITEM FOR COUNT", "^LAB(64.22,", List.copyOf(list));
  }

  private static void addFields_64_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_64_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_64_3_0(list);
    return new FileManDD.FileSchema("64.3", "WKLD INSTRUMENT MANUFACTURER", "^LAB(64.3,", List.copyOf(list));
  }

  private static void addFields_64_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IN/OUT PATIENT", "inOutPatient", "SET_OF_CODES", "0", "6", "", List.of("1:INPATIENT ONLY", "2:OUTPATIENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT NAME", "reportName", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MICRO REPORTS", "microReports", "SET_OF_CODES", "0", "5", "", List.of("F:Print only FINAL micro reports", "P:Print PRELIMINARY & FINAL micro reports"), false));
    list.add(new FileManDD.FieldSpec("3.5", "BLOOD BANK REPORTS", "bloodBankReports", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "FILE ROOM", "fileRoom", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "TOP/BOT", "topBot", "SET_OF_CODES", "0", "2", "", List.of("T:TOP", "B:BOTTOM"), true));
    list.add(new FileManDD.FieldSpec("6", "SEPARATE REPORT LOCATION", "separateReportLocation", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REPORT DATE", "reportDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COMPLETED DATE", "completedDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MED CENTER NAME (MISC HEADER)", "medCenterNameMiscHeader", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MAJOR HEADER", "majorHeader", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MICRO APPROVAL METHOD", "microApprovalMethod", "SET_OF_CODES", "0", "10", "", List.of("RE:Results Entry", "VT:Verification by Tech", "VS:Verification by Supervisor"), false));
    list.add(new FileManDD.FieldSpec("14", "SORT BY PATIENT", "sortByPatient", "SET_OF_CODES", "4", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "DAILY SUMMARY REPORTS", "dailySummaryReports", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FILE ROOM REPORT DATE", "fileRoomReportDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SEPARATE FILE ROOM", "separateFileRoom", "SET_OF_CODES", "6", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_64_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_64_5_0(list);
    return new FileManDD.FileSchema("64.5", "LAB REPORTS", "^LAB(64.5,", List.copyOf(list));
  }

  private static void addFields_64_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IMMEDIATELY TRANSMIT RESULTS", "immediatelyTransmitResults", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "INTERIM REPORTING", "interimReporting", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "DEVICE", "device", "POINTER", "0", "4", "3.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "URGENCY CUTOFF", "urgencyCutoff", "POINTER", "0", "5", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LOCATION ABBREVIATION", "locationAbbreviation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DOMAIN NAME", "domainName", "POINTER", "0", "7", "4.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_64_6_0(list);
    return new FileManDD.FileSchema("64.6", "INTERIM REPORTS", "^LAB(64.6,", List.copyOf(list));
  }

  private static void addFields_64_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LRDFN", "lrdfn", "POINTER", "0", "1", "63", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT DATE", "printDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MAJOR HEADER", "majorHeader", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MISCELLANEOUS", "miscellaneous", "MULTIPLE", "MISC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_64_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_64_7_0(list);
    return new FileManDD.FileSchema("64.7", "CUMULATIVE", "^LAC(\"LRAC\",", List.copyOf(list));
  }

  private static void addFields_65_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNIT ID", "unitId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE", "source", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INVOICE#", "invoice", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COMPONENT", "component", "POINTER", "0", "4", "66", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME RECEIVED", "dateTimeReceived", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EXPIRATION DATE/TIME", "expirationDateTime", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ABO GROUP", "aboGroup", "SET_OF_CODES", "0", "7", "", List.of("A:A", "B:B", "O:O", "AB:AB", "NA:N/A"), true));
    list.add(new FileManDD.FieldSpec(".08", "RH TYPE", "rhType", "SET_OF_CODES", "0", "8", "", List.of("POS:POSITIVE", "NEG:NEGATIVE", "NA:N/A"), true));
    list.add(new FileManDD.FieldSpec(".09", "LOG-IN PERSON", "logInPerson", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "COST", "cost", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "VOLUME (ml)", "volumeMl", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TYPING CHARGE", "typingCharge", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SHIPPING INVOICE#", "shippingInvoice", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RETURN CREDIT", "returnCredit", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DIVISION", "division", "POINTER", "0", "16", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "BAG LOT #", "bagLot", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT XMATCHED/ASSIGNED", "patientXmatchedAssigned", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME UNIT RELOCATION", "dateTimeUnitRelocation", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "DISPOSITION", "disposition", "SET_OF_CODES", "4", "1", "", List.of("R:RETURN TO SUPPLIER", "T:TRANSFUSE", "D:DISCARD", "S:SEND ELSEWHERE", "M:MICROBIOLOGY/RESEARCH", "MO:MODIFY", "SA:SALVAGED"), false));
    list.add(new FileManDD.FieldSpec("4.2", "DISPOSITION DATE", "dispositionDate", "DATE_FM", "4", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.3", "DISPOSITION ENTERING PERSON", "dispositionEnteringPerson", "POINTER", "4", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "POOLED/DIVIDED UNITS", "pooledDividedUnits", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "SHIP TO", "shipTo", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DISPOSITION COMMENT", "dispositionComment", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "PATIENT TRANSFUSED", "patientTransfused", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "PARENT FILE", "parentFile", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.15", "TRANSFUSED PATIENT ABO", "transfusedPatientAbo", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.16", "TRANSFUSED PATIENT RH", "transfusedPatientRh", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "PHYSICIAN", "physician", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.4", "TRANSFUSION RECORD NUMBER", "transfusionRecordNumber", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "TRANSFUSION REACTION", "transfusionReaction", "SET_OF_CODES", "6", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6.6", "PROVIDER NUMBER", "providerNumber", "POINTER", "6", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.7", "TREATING SPECIALTY NUMBER", "treatingSpecialtyNumber", "POINTER", "6", "7", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.8", "TRANSFUSION REACTION TYPE", "transfusionReactionType", "POINTER", "6", "8", "65.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TRANSFUSION COMMENT", "transfusionComment", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RESTRICTED FOR", "restrictedFor", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "POS/INCOMPLETE SCREENING TESTS", "posIncompleteScreeningTests", "SET_OF_CODES", "8", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.3", "DONATION TYPE", "donationType", "SET_OF_CODES", "8", "3", "", List.of("A:AUTOLOGOUS", "D:DIRECTED"), false));
    list.add(new FileManDD.FieldSpec("9", "MODIFIED TO/FROM", "modifiedToFrom", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ABO INTERPRETATION", "aboInterpretation", "SET_OF_CODES", "10", "1", "", List.of("A:A", "B:B", "O:O", "AB:AB", "ND:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("10.2", "TECH ENTERING-ABO INTERP", "techEnteringAboInterp", "POINTER", "10", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "ABO TESTING COMMENT", "aboTestingComment", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "ABO MOVED FROM DONOR FILE", "aboMovedFromDonorFile", "SET_OF_CODES", "10", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "RH  INTERPRETATION", "rhInterpretation", "SET_OF_CODES", "11", "1", "", List.of("NEG:NEGATIVE", "POS:POSITIVE", "ND:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("11.2", "TECH ENTERING-RH INTERP", "techEnteringRhInterp", "POINTER", "11", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.3", "RH TESTING COMMENT", "rhTestingComment", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.4", "RH MOVED FROM DONOR FILE", "rhMovedFromDonorFile", "SET_OF_CODES", "11", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "DATE RE-ENTERED", "dateReEntered", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PEDIATRIC ALIQUOT MADE", "pediatricAliquotMade", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "RBC ANTIGEN PRESENT", "rbcAntigenPresent", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RBC ANTIGEN ABSENT", "rbcAntigenAbsent", "MULTIPLE", "70", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "HLA ANTIGEN PRESENT", "hlaAntigenPresent", "MULTIPLE", "80", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "HLA ANTIGEN ABSENT", "hlaAntigenAbsent", "MULTIPLE", "90", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "CMV ANTIBODY", "cmvAntibody", "SET_OF_CODES", "0", "15", "", List.of("0:NEG", "1:POS"), false));
    list.add(new FileManDD.FieldSpec("121", "DONOR CELLS+ANTI D(slide rgt)", "donorCellsAntiDSlideRgt", "SET_OF_CODES", "12", "1", "", List.of("P:POSITIVE", "N:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("122", "DONOR CELLS+RH CTRL(slide rgt)", "donorCellsRhCtrlSlideRgt", "SET_OF_CODES", "12", "2", "", List.of("P:POSITIVE", "N:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("123", "DONOR CELLS+ANTI D (37)", "donorCellsAntiD37", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DONOR CELLS+RH CTRL (37)", "donorCellsRhCtrl37", "STRING", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "DONOR CELLS+ANTI D (AHG)", "donorCellsAntiDAhg", "STRING", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "DONOR CELLS+RH CTRL (AHG)", "donorCellsRhCtrlAhg", "STRING", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "DONOR CELLS+ANTI D (AHG) CC", "donorCellsAntiDAhgCc", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "DONOR CELLS+RH CTRL CC", "donorCellsRhCtrlCc", "STRING", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "DONOR CELLS+ANTI A(slide)", "donorCellsAntiASlide", "SET_OF_CODES", "14", "1", "", List.of("P:POSITIVE", "N:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("142", "DONOR CELLS+ANTI B(slide)", "donorCellsAntiBSlide", "SET_OF_CODES", "14", "2", "", List.of("P:POSITIVE", "N:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("143", "DONOR CELLS+ANTI A,B(slide)", "donorCellsAntiABSlide", "SET_OF_CODES", "14", "3", "", List.of("P:POSITIVE", "N:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("144", "DONOR PLASMA+A1 CELLS", "donorPlasmaA1Cells", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "DONOR PLASMA+B CELLS", "donorPlasmaBCells", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DIRECT AHG(BS)", "directAhgBs", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "TEST/PROCEDURE", "testProcedure", "MULTIPLE", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "DATA CHANGE DATE", "dataChangeDate", "MULTIPLE", "999", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_65() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(71);
    addFields_65_0(list);
    return new FileManDD.FileSchema("65", "BLOOD INVENTORY", "^LRD(65,", List.copyOf(list));
  }

  private static void addFields_65_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SCREEN", "screen", "SET_OF_CODES", "0", "2", "", List.of("G:GROUP AFFILIATION", "D:DEFERRAL CODE", "C:COLLECTION SITE", "GC:GROUP AFFILIATION & COLLECTION SITE", "R:DONOR REACTION", "T:TRANSFUSION REACTION"), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL NAME", "fullName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "ADDRESS LINE 1", "addressLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "ADDRESS LINE 2", "addressLine2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "ADDRESS LINE 3", "addressLine3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "STATE", "state", "POINTER", "1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "PHONE 1", "phone1", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "PHONE 2", "phone2", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "GROUP LEADER", "groupLeader", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DONOR HISTORY", "donorHistory", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMENT", "comment", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_65_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_65_4_0(list);
    return new FileManDD.FileSchema("65.4", "BLOOD BANK UTILITY", "^LAB(65.4,", List.copyOf(list));
  }

  private static void addFields_65_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "IDENTIFICATION NUMBER", "identificationNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".03", "DOB", "dob", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".031", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "APHERESIS CODE", "apheresisCode", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "2:NO", "1:yes", "2:no"), false));
    list.add(new FileManDD.FieldSpec(".05", "ABO GROUP", "aboGroup", "SET_OF_CODES", "0", "5", "", List.of("A:A", "B:B", "O:O", "AB:AB"), false));
    list.add(new FileManDD.FieldSpec(".06", "RH TYPE", "rhType", "SET_OF_CODES", "0", "6", "", List.of("POS:POSITIVE", "NEG:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec(".07", "CUMULATIVE DONATIONS", "cumulativeDonations", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TOTAL AWARDS", "totalAwards", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".085", "GIVE NEW AWARD", "giveNewAward", "SET_OF_CODES", "3", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "DEMOG ENT/EDIT BY", "demogEntEditBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PERMANENT DEFERRAL", "permanentDeferral", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE REGISTERED/EDITED", "dateRegisteredEdited", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DEFERRAL ENTER/EDIT BY", "deferralEnterEditBy", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SSN", "ssn", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "MILITARY RANK", "militaryRank", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PERMANENT DEFERRAL DATE CHANGE", "permanentDeferralDateChange", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ADDRESS LINE 1", "addressLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "ADDRESS LINE 2", "addressLine2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "ADDRESS LINE 3", "addressLine3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "STATE", "state", "POINTER", "1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "HOME PHONE", "homePhone", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "WORK PHONE", "workPhone", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GROUP AFFILIATION", "groupAffiliation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DONOR SCHEDULING/RECALL", "donorSchedulingRecall", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DONATION OR DEFERRAL DATE", "donationOrDeferralDate", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "RBC ANTIGEN PRESENT", "rbcAntigenPresent", "MULTIPLE", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "RBC ANTIGEN ABSENT", "rbcAntigenAbsent", "MULTIPLE", "1.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "HLA ANTIGEN PRESENT", "hlaAntigenPresent", "MULTIPLE", "1.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.4", "HLA ANTIGEN ABSENT", "hlaAntigenAbsent", "MULTIPLE", "1.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "CMV ANTIBODY", "cmvAntibody", "SET_OF_CODES", "0", "15", "", List.of("0:NEG", "1:POS"), false));
    list.add(new FileManDD.FieldSpec("9", "BLOOD DONOR COMMENTS", "bloodDonorComments", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "PERMANENT DEFERRAL REASON", "permanentDeferralReason", "WORD_PROCESSING", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_65_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(37);
    addFields_65_5_0(list);
    return new FileManDD.FileSchema("65.5", "BLOOD DONOR", "^LRE(", List.copyOf(list));
  }

  private static void addFields_65_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SCREEN", "screen", "SET_OF_CODES", "0", "2", "", List.of("0:PRE-VISIT", "1:POST-VISIT", "2:CONSULT", "3:LETTER"), true));
    list.add(new FileManDD.FieldSpec(".03", "TOP MARGIN OF PAGE", "topMarginOfPage", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BOTTOM MARGIN OF PAGE", "bottomMarginOfPage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LEFT LETTER TEXT MARGIN", "leftLetterTextMargin", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RIGHT LETTER TEXT MARGIN", "rightLetterTextMargin", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DOUBLE SPACE", "doubleSpace", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".08", "RIGHT JUSTIFY TEXT", "rightJustifyText", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".09", "ACCESSION AREA", "accessionArea", "POINTER", "0", "9", "68", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "SENDER LINES LEFT MARGIN", "senderLinesLeftMargin", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "SENDER LINE 1", "senderLine1", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "SENDER LINE 2", "senderLine2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SENDER LINE 3", "senderLine3", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER LINE 4", "senderLine4", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "SENDER LINE 5", "senderLine5", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LETTER TEXT", "letterText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "SENDER NAME LINE 1", "senderNameLine1", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "SENDER NAME LINE 2", "senderNameLine2", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "LINES FROM TEXT TO SENDER NAME", "linesFromTextToSenderName", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PARAGRAPH 1", "paragraph1", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PARAGRAPH 2", "paragraph2", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PARAGRAPH 3", "paragraph3", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PARAGRAPH 4", "paragraph4", "WORD_PROCESSING", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_65_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_65_9_0(list);
    return new FileManDD.FileSchema("65.9", "LAB LETTER", "^LAB(65.9,", List.copyOf(list));
  }

  private static void addFields_66_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CAN BE MODIFIED", "canBeModified", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "IDENTIFIER", "identifier", "SET_OF_CODES", "0", "4", "", List.of("BB:COMPONENT/DERIVATIVE", "AB:ANTISERUM", "T:TEST PROVIDED"), true));
    list.add(new FileManDD.FieldSpec(".05", "PRODUCT CODE", "productCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".055", "DOD CODE", "dodCode", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MODIFICATION CRITERIA", "modificationCriteria", "SET_OF_CODES", "0", "6", "", List.of("D:DIVIDED", "P:POOLED", "W:WASHED", "F:FROZEN", "L:LEUKOCYTE POOR", "R:REJUVENATED", "G:DEGLYCEROLIZED", "I:IRRADIATED", "S:SEPARATED"), false));
    list.add(new FileManDD.FieldSpec(".07", "PATIENT/PRODUCT ABO", "patientProductAbo", "SET_OF_CODES", "0", "7", "", List.of("1:MUST MATCH", "2:MUST BE COMPATIBLE"), false));
    list.add(new FileManDD.FieldSpec(".08", "PATIENT/PRODUCT RH", "patientProductRh", "SET_OF_CODES", "0", "8", "", List.of("1:MUST MATCH", "2:MUST BE COMPATIBLE"), false));
    list.add(new FileManDD.FieldSpec(".09", "PATIENT/PRODUCT REQUIREMENT", "patientProductRequirement", "SET_OF_CODES", "0", "9", "", List.of("1:CROSSMATCH", "2:PLASMA/PATIENT COMPATIBILITY"), false));
    list.add(new FileManDD.FieldSpec(".1", "VOLUME (ml)", "volumeMl", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "DAYS LEFT", "daysLeft", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ANTICOAGULANT/ADDITIVE", "anticoagulantAdditive", "SET_OF_CODES", "0", "12", "", List.of("1:CPD", "2:ACD", "3:CPDA-1", "4:ADSOL"), false));
    list.add(new FileManDD.FieldSpec(".13", "COLLECTION/PREP HOURS", "collectionPrepHours", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "MAXIMUM STORAGE DAYS", "maximumStorageDays", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "MODIFIED BEFORE RELEASE", "modifiedBeforeRelease", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "CAN BE REQUESTED", "canBeRequested", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "PATIENT SPECIMEN AGE ALLOWED", "patientSpecimenAgeAllowed", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "RETYPE AFTER PREPARATION", "retypeAfterPreparation", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "CONTAINS RED BLOOD CELLS", "containsRedBloodCells", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "MAX AGE FOR PEDIATRIC USE", "maxAgeForPediatricUse", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "PEDIATRIC PRODUCT", "pediatricProduct", "POINTER", "0", "22", "66", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "SPECIFIC GRAVITY", "specificGravity", "SET_OF_CODES", "0", "23", "", List.of("1.06:WHOLE BLOOD", "1.08:RED BLOOD CELLS", "1.03:PLASMA"), false));
    list.add(new FileManDD.FieldSpec(".24", "MAXIMUM INFUSION TIME(MIN)", "maximumInfusionTimeMin", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "AUTOLOGOUS/DIRECTED COMPONENT", "autologousDirectedComponent", "SET_OF_CODES", "0", "25", "", List.of("1:AUTOLOGOUS", "2:DIRECTED", "0:NEITHER"), false));
    list.add(new FileManDD.FieldSpec(".26", "ADMINISTRATIVE CATEGORY", "administrativeCategory", "SET_OF_CODES", "0", "26", "", List.of("1:WHOLE BLOOD", "2:RBC", "3:FROZEN RBC", "4:DEGLYC RBC", "5:LEUCODEPLETED RBC", "6:WASHED RBC", "7:FFP", "8:CRYO", "9:RANDOM PLAT", "10:APHERESIS PLAT", "11:GRANULOCYTES"), false));
    list.add(new FileManDD.FieldSpec(".27", "POOLED PRODUCT", "pooledProduct", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".28", "ASK BAG LOT #", "askBagLot", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".29", "IS ISBT128", "isIsbt128", "SET_OF_CODES", "0", "29", "", List.of("0:NO (This is a Codabar product type)", "1:YES (This is an ISBT128 product type)"), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODIFY TO", "modifyTo", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUPPLIER", "supplier", "MULTIPLE", "SU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CRITERIA FOR USE", "criteriaForUse", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TESTS TO CHECK", "testsToCheck", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUISITION INSTRUCTIONS", "requisitionInstructions", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRE-OP TESTS TO CHECK", "preOpTestsToCheck", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EQUIVALENT PRODUCT", "equivalentProduct", "POINTER", "4", "1", "66", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ASSOCIATED DIVISION", "associatedDivision", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "WKLD CODE", "wkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_66_0(list);
    return new FileManDD.FileSchema("66", "BLOOD PRODUCT", "^LAB(66,", List.copyOf(list));
  }

  private static void addFields_66_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MENU NAME", "menuName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MENU ABBREVIATION", "menuAbbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FUNCTIONAL AREA", "functionalArea", "SET_OF_CODES", "0", "4", "", List.of("1:DONOR", "2:INVENTORY", "3:PATIENT", "4:INQUIRIES", "5:REPORTS", "6:SUPERVISOR", "7:INQUIRIES/WARD", "8:DONOR/REPORTS"), true));
    list.add(new FileManDD.FieldSpec(".05", "OPTION DESCRIPTION", "optionDescription", "SET_OF_CODES", "0", "5", "", List.of("1:DATA ENTRY", "2:DATA EDITING", "3:DATA ENTRY/REVIEW", "4:EDIT TEMPLATE/SOFTWARE CONTROL", "5:FILE SETUP/SOFTWARE CONTROL", "6:FORM/LETTER CONTENT", "7:FORM/REPORT GENERATION", "8:PURGING DATA/FILE ENTRIES", "9:DATA INQUIRY ONLY"), true));
    list.add(new FileManDD.FieldSpec(".06", "LIMITED ACCESS", "limitedAccess", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO", "0:no", "1:yes"), true));
    list.add(new FileManDD.FieldSpec(".07", "OPTION IN USE", "optionInUse", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME VALIDATED", "dateTimeValidated", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_66_2_0(list);
    return new FileManDD.FileSchema("66.2", "BLOOD BANK VALIDATION", "^LAB(66.2,", List.copyOf(list));
  }

  private static void addFields_66_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LAB TEST NAME", "labTestName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE TEST NAME", "alternateTestName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LOINC CODE", "loincCode", "STRING", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPONENT", "component", "STRING", "2", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PROPERTY", "property", "STRING", "2", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TIME ASPECT", "timeAspect", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "SPECIMEN", "specimen", "STRING", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SCALE", "scale", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "METHOD", "method", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "66.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_66_3_0(list);
    return new FileManDD.FileSchema("66.3", "MASTER LABORATORY TEST", "^LRMLTF(", List.copyOf(list));
  }

  private static void addFields_66_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT NAME", "shortName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BLOOD COMPONENT REQUEST", "bloodComponentRequest", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_66_5_0(list);
    return new FileManDD.FileSchema("66.5", "OPERATION (MSBOS)", "^LAB(66.5,", List.copyOf(list));
  }

  private static void addFields_66_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRODUCTS", "products", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CRITERIA FOR USE", "criteriaForUse", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_66_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_66_9_0(list);
    return new FileManDD.FileSchema("66.9", "BLOOD COMPONENT REQUEST", "^LAB(66.9,", List.copyOf(list));
  }

  private static void addFields_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".03", "DOB", "dob", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".033", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MARITAL STATUS", "maritalStatus", "POINTER", "0", "5", "11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RACE", "race", "POINTER", "0", "6", "10", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RELIGION", "religion", "POINTER", "0", "8", "13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "IDENTIFIER", "identifier", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "REFERRAL SOURCE", "referralSource", "STRING", ".1", "E1,19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".104", "PROVIDER", "provider", "STRING", ".104", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS", "streetAddress", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE", "phone", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "OFFICE PHONE", "officePhone", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PHONE #3", "phone3", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE #4", "phone4", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".351", "DATE OF DEATH", "dateOfDeath", "DATE_FM", ".35", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT FILE REF", "patientFileRef", "POINTER", "DPT", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "NHE FILE REF", "nheFileRef", "POINTER", "NHE", "1", "537010", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Patient Name", "patientName", "POINTER", "3", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_67_0(list);
    return new FileManDD.FileSchema("67", "REFERRAL PATIENT", "^LRT(67,", List.copyOf(list));
  }

  private static void addFields_67_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "LOCATION", "location", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".104", "PROVIDER", "provider", "POINTER", ".104", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("3", "DOB", "dob", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "IDENTIFIER", "identifier", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_67_1_0(list);
    return new FileManDD.FileSchema("67.1", "RESEARCH", "^LRT(67.1,", List.copyOf(list));
  }

  private static void addFields_67_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "LOCATION", "location", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".104", "PROVIDER", "provider", "POINTER", ".104", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE INSTALLED", "dateInstalled", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "IDENTIFIER", "identifier", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_67_2_0(list);
    return new FileManDD.FileSchema("67.2", "STERILIZER", "^LRT(67.2,", List.copyOf(list));
  }

  private static void addFields_67_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "LOCATION", "location", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".104", "PROVIDER", "provider", "POINTER", ".104", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "IDENTIFIER", "identifier", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_67_3_0(list);
    return new FileManDD.FileSchema("67.3", "ENVIRONMENTAL", "^LRT(67.3,", List.copyOf(list));
  }

  private static void addFields_67_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_67_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_67_4_0(list);
    return new FileManDD.FileSchema("67.4", "NON PATIENT WORKLOAD", "^LRT(67.4,", List.copyOf(list));
  }

  private static void addFields_67_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRIMARY INSTITUTION", "primaryInstitution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PRINT NAME PRIMARY INSTITUTION", "printNamePrimaryInstitution", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_67_9_0(list);
    return new FileManDD.FileSchema("67.9", "LAB MONTHLY WORKLOADS", "^LRO(67.9,", List.copyOf(list));
  }

  private static void addFields_67_99999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRIMARY INSTITUTION", "primaryInstitution", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME INSTITUTION", "printNameInstitution", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_67_99999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_67_99999_0(list);
    return new FileManDD.FileSchema("67.99999", "ARCHIVED LAB MONTHLY WORKLOADS", "^LAR(67.99999,", List.copyOf(list));
  }

  private static void addFields_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AREA", "area", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LR SUBSCRIPT", "lrSubscript", "SET_OF_CODES", "0", "2", "", List.of("CH:CHEM, HEM, TOX, RIA, SER, etc.", "MI:MICROBIOLOGY", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "CY:CYTOLOGY", "AU:AUTOPSY", "BB:BLOOD BANK"), true));
    list.add(new FileManDD.FieldSpec(".03", "CLEAN UP", "cleanUp", "SET_OF_CODES", "0", "3", "", List.of("D:DAILY", "W:WEEKLY", "M:MONTHLY", "Q:QUARTERLY", "Y:YEARLY"), true));
    list.add(new FileManDD.FieldSpec(".04", "COMMON ACCESSION #'S WITH AREA", "commonAccessionSWithArea", "POINTER", "0", "4", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACCESSION TRANSFORM", "accessionTransform", "POINTER", "0", "5", "62.07", List.of(), true));
    list.add(new FileManDD.FieldSpec(".051", "ACC CODE", "accCode", "STRING", ".1", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "VERIFICATION CODE", "verificationCode", "POINTER", "0", "6", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".061", "VER CODE", "verCode", "STRING", ".2", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "*IDENTITY CONTROL", "identityControl", "POINTER", "0", "7", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".071", "*IDENT CODE", "identCode", "STRING", ".3", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRINT ORDER", "printOrder", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".085", "BYPASS ROLLOVER", "bypassRollover", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "ABBREVIATION", "abbreviation", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".091", "ASSOCIATED DIVISION", "associatedDivision", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".092", "TYPE OF ACCESSION NUMBER", "typeOfAccessionNumber", "SET_OF_CODES", ".4", "2", "", List.of("S:SHORT", "L:LONG"), false));
    list.add(new FileManDD.FieldSpec(".095", "*LAB SECTION", "labSection", "POINTER", "0", "13", "62.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".097", "NON LAB ACCESSION AREA", "nonLabAccessionArea", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "RESPONSIBLE OFFICIAL", "responsibleOfficial", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INHIBIT AREA LABEL PRINTING", "inhibitAreaLabelPrinting", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "LAB DIVISION", "labDivision", "SET_OF_CODES", "0", "19", "", List.of("AP:ANATOMIC PATHOLOGY", "CP:CLINICAL PATHOLOGY"), true));
    list.add(new FileManDD.FieldSpec(".4", "NUMERIC IDENTIFIER", "numericIdentifier", "STRING", ".4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "Lock for load/work list build", "lockForLoadWorkListBuild", "SET_OF_CODES", ".7", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".8", "LAB OOS LOCATION", "labOosLocation", "POINTER", ".8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "USER ACCESS AUTHORIZATION", "userAccessAuthorization", "POINTER", "0", "14", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENTATION CONTROLS", "instrumentationControls", "MULTIPLE", ".5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE", "date", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPECIMEN HANDLING CODES", "specimenHandlingCodes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BAR CODE PRINT", "barCodePrint", "SET_OF_CODES", "0", "15", "", List.of("0:NONE", "1:YES", "2:CODE39", "3:CODE39 WITH CHECK DIGIT", "4:CODE128"), false));
    list.add(new FileManDD.FieldSpec("5.1", "BAR CODE PAD", "barCodePad", "NUMBER", ".4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "ALTERNATE LABEL ENTRY", "alternateLabelEntry", "STRING", ".4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "ALTERNATE LABEL ROUTINE", "alternateLabelRoutine", "STRING", ".4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "Reserved", "reserved", "SET_OF_CODES", "0", "18", "", List.of("1:2X5 UNEVEN", "2:ORDER # FIRST", "3:MEDLAB", "4:SITE FILE", "5:SITE DEVELOPED VAF 10-1392"), false));
    list.add(new FileManDD.FieldSpec("9", "WORK AREA", "workArea", "SET_OF_CODES", "0", "17", "", List.of("WORK AREA:WORK AREA"), false));
    list.add(new FileManDD.FieldSpec("10", "WORKLOAD ON", "workloadOn", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "COLLECT STD/QC/REPEATS", "collectStdQcRepeats", "SET_OF_CODES", "0", "20", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "EXTERNAL SERVICE AREA", "externalServiceArea", "SET_OF_CODES", "0", "22", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_68_0(list);
    return new FileManDD.FileSchema("68", "ACCESSION", "^LRO(68,", List.copyOf(list));
  }

  private static void addFields_68_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LOAD TRANSFORM", "loadTransform", "POINTER", "0", "2", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("0:SEQUENCE/BATCH", "1:TRAY,CUP", "2:POINT OF CARE"), true));
    list.add(new FileManDD.FieldSpec(".04", "CUPS PER TRAY", "cupsPerTray", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "FULL TRAY'S ONLY", "fullTraySOnly", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "EXPAND PANELS ON PRINT", "expandPanelsOnPrint", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "INITIAL SETUP", "initialSetup", "POINTER", "0", "7", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "VERIFY BY", "verifyBy", "SET_OF_CODES", "0", "8", "", List.of("A:ACCESSION", "M:MACHINE SEQUENCE", "T:TRAY", "W:WORKLIST"), false));
    list.add(new FileManDD.FieldSpec(".09", "SUPPRESS SEQUENCE #", "suppressSequence", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "INCLUDE UNCOLLECTED ACCESSIONS", "includeUncollectedAccessions", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "SHORT TEST LIST", "shortTestList", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "AUTO MICRO EDIT TEMPLATE", "autoMicroEditTemplate", "POINTER", "0", "13", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "WKLD METHOD", "wkldMethod", "POINTER", "SUF", "1", "64.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "WKLD CODE METHOD NAME", "wkldCodeMethodName", "STRING", "SUF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "WKLD CODE SUFFIX", "wkldCodeSuffix", "STRING", "SUF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MAJOR ACCESSION AREA", "majorAccessionArea", "POINTER", "SUF", "7", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "LAB SUBSECTION", "labSubsection", "POINTER", "SUF", "8", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "WORK AREA", "workArea", "POINTER", "SUF", "9", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RUN or TRAY NUMBER", "runOrTrayNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE OF SETUP", "dateOfSetup", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FIRST TRAY", "firstTray", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STARTING CUP", "startingCup", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LAST TRAY", "lastTray", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LAST CUP", "lastCup", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "BUILDING IN PROGRESS", "buildingInProgress", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("50", "PROFILE", "profile", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "USER ACCESS AUTHORIZATION", "userAccessAuthorization", "POINTER", "0", "12", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "ADDITIONAL LAB TESTS", "additionalLabTests", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_68_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_68_2_0(list);
    return new FileManDD.FileSchema("68.2", "LOAD/WORK LIST", "^LRO(68.2,", List.copyOf(list));
  }

  private static void addFields_68_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LINE #", "line", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_68_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_68_4_0(list);
    return new FileManDD.FileSchema("68.4", "WORKLIST HEADINGS", "^DIC(68.4,", List.copyOf(list));
  }

  private static void addFields_69_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE ORDERED", "dateOrdered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "CURRENT ORDER NUMBER", "currentOrderNumber", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SPECIMEN #", "specimen", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_69_0(list);
    return new FileManDD.FileSchema("69", "LAB ORDER ENTRY", "^LRO(69,", List.copyOf(list));
  }

  private static void addFields_69_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COLLECTION ROUTE", "collectionRoute", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TEST", "test", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_69_1_0(list);
    return new FileManDD.FileSchema("69.1", "COLLECTION LIST", "^LRO(69.1,", List.copyOf(list));
  }

  private static void addFields_69_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "68", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REPORT HEADER 1", "reportHeader1", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "REPORT HEADER 2", "reportHeader2", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PRINT SNOMED/ICD CODES", "printSnomedIcdCodes", "SET_OF_CODES", "0", "5", "", List.of("1:LOWER CASE", "0:UPPER CASE"), false));
    list.add(new FileManDD.FieldSpec(".06", "GROSS DESCRIPTION SPACING", "grossDescriptionSpacing", "SET_OF_CODES", "0", "6", "", List.of("D:DOUBLE", "S:SINGLE"), false));
    list.add(new FileManDD.FieldSpec(".07", "LINES IN A LABEL", "linesInALabel", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACCESSION PREFIX", "accessionPrefix", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PRINT SF-515 LINES", "printSf515Lines", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "ASK TC CODES", "askTcCodes", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".11", "ROUTINE PROCEDURE 1", "routineProcedure1", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ROUTINE PROCEDURE 2", "routineProcedure2", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "REPORT HEADER 3", "reportHeader3", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "REPORT HEADER 4", "reportHeader4", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "NEW PG FOR SUPPLEMENTARY RPT", "newPgForSupplementaryRpt", "SET_OF_CODES", ".2", "1", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec(".3", "SLIDE LABEL", "slideLabel", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INCOMPLETE REPORTS QUEUE", "incompleteReportsQueue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPLETED REPORTS QUEUE", "completedReportsQueue", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INTERIM REPORT NUMBER", "interimReportNumber", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REPORTS ON DEMAND", "reportsOnDemand", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ENTRY NUMBER", "entryNumber", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "GENERIC LIST", "genericList", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER REQUEST LIST", "userRequestList", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILE", "file", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LABELS", "labels", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SNOMED & TC CODING", "snomedTcCoding", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TOPOGRAPHY CATEGORY", "topographyCategory", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MORPHOLOGY ENTRY", "morphologyEntry", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "TEST LIST NUMBER", "testListNumber", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TOPOGRAPHY", "topography", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "DATA CHANGE DATE", "dataChangeDate", "MULTIPLE", "999", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_69_2_0(list);
    return new FileManDD.FileSchema("69.2", "LAB SECTION PRINT", "^LRO(69.2,", List.copyOf(list));
  }

  private static void addFields_69_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("M:MALE", "F:FEMALE", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".03", "DOB", "dob", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RACE", "race", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PAT ID", "patId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDERING SITE", "orderingSite", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COLLECTING SITE", "collectingSite", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDERING SITE UID", "orderingSiteUid", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "ORDERING SITE ACC #", "orderingSiteAcc", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SPECIMEN", "specimen", "POINTER", "0", "7", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "COLLECTION SAMPLE", "collectionSample", "POINTER", "0", "8", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SPECIMEN STATUS", "specimenStatus", "POINTER", "0", "10", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FILE REF", "fileRef", "POINTER", "0", "11", "67", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VISIT NUMBER", "visitNumber", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ORDERED DATE/TIME", "orderedDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COLLECTED DATE/TIME", "collectedDateTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "COLLECTION END DATE/TIME", "collectionEndDateTime", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SHIPPED DATE/TIME", "shippedDateTime", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RECD DATE/TIME", "recdDateTime", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TRANS DATE/TIME", "transDateTime", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATA ACCEPT DATE/TIME", "dataAcceptDateTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "COMPLETE DATE/TIME", "completeDateTime", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "INCOMING MESS #", "incomingMess", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SHIPPING MANIFEST", "shippingManifest", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ORDERED TESTS", "orderedTests", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "AP SPECIMENS", "apSpecimens", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "AP INFO", "apInfo", "MULTIPLE", "63", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "COMMENTS", "comments", "WORD_PROCESSING", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "HL ENCODING CHARACTERS", "hlEncodingCharacters", "STRING", "700", "E1,5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700.02", "HL PID-2", "hlPid2", "STRING", "700.02", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700.04", "HL PID-4", "hlPid4", "STRING", "700.04", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_69_6_0(list);
    return new FileManDD.FileSchema("69.6", "LAB PENDING ORDERS ENTRY", "^LRO(69.6,", List.copyOf(list));
  }

  private static void addFields_69_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LAB TEST (TO EXCLUDE)", "labTestToExclude", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COLLECTION SAMPLE (TO EXCLUDE)", "collectionSampleToExclude", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SITE SPECIMEN (TO EXCLUDE)", "siteSpecimenToExclude", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COLLECTION TYPES (TO EXCLUDE)", "collectionTypesToExclude", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LABEL PRINTERS", "labelPrinters", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ORDER LABEL ROUTINE", "orderLabelRoutine", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "EXCLUDE CLINICS", "excludeClinics", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CHECK FOR FUTURE ORDERS (DAYS)", "checkForFutureOrdersDays", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CHECK FOR PAST ORDERS (DAYS)", "checkForPastOrdersDays", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ORDER LABEL TESTS", "orderLabelTests", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "EXCLUDE URGENCY", "excludeUrgency", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "GREETING", "greeting", "WORD_PROCESSING", "32", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "WELCOME TO", "welcomeTo", "STRING", "40", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "YOUR HOST IS", "yourHostIs", "STRING", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "HOST TITLE", "hostTitle", "STRING", "44", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "SPACER LABEL PRINTER", "spacerLabelPrinter", "MULTIPLE", "45", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DELETE SAME DAY DUPLICATES", "deleteSameDayDuplicates", "SET_OF_CODES", "52", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "BINGO BOARD DEVICE", "bingoBoardDevice", "MULTIPLE", "54", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "HOWDY BOT", "howdyBot", "POINTER", "56", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_69_86_0(list);
    return new FileManDD.FileSchema("69.86", "HOWDY SITE FILE", "^LRHY(69.86,", List.copyOf(list));
  }

  private static void addFields_69_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SPECIMEN UID", "specimenUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INITIAL SCAN TIME", "initialScanTime", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TIME LABELS PRINTED", "timeLabelsPrinted", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COLLECTOR", "collector", "POINTER", "6", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COLLECTION TIME", "collectionTime", "DATE_FM", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LAB ARRIVAL TIME", "labArrivalTime", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RECEIVER", "receiver", "STRING", "12", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_69_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_69_87_0(list);
    return new FileManDD.FileSchema("69.87", "HOWDY SPECIMEN TIMES BY UID", "^LRHY(69.87,", List.copyOf(list));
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

  private static void addFields_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "JOURNAL ABBREVIATION", "journalAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CITY OF PUBLICATION", "cityOfPublication", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NLM CALL NUMBER", "nlmCallNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NLM TITLE CONTROL NUMBER", "nlmTitleControlNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENT", "comment", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_95_0(list);
    return new FileManDD.FileSchema("95", "LAB JOURNAL", "^LAB(95,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String procedure,
      String wkldCode,
      Double wkldUnitWeight,
      String billableProcedure,
      String reserve1,
      String unitForCount,
      Double cost,
      Double price,
      String sortingGroup,
      String reserve3,
      String manufacturer,
      String wkldCodeLabSection,
      String dssFeederKey,
      String activateWkldCode,
      String batchAnalyzer,
      String printName,
      String localAccArea,
      String accAreaName,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "64",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (procedure != null && !procedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, procedure);
      if (wkldCode != null && !wkldCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, wkldCode);
      if (wkldUnitWeight != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(wkldUnitWeight));
      if (billableProcedure != null && !billableProcedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, billableProcedure);
      if (reserve1 != null && !reserve1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, reserve1);
      if (unitForCount != null && !unitForCount.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, unitForCount);
      if (cost != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(cost));
      if (price != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(price));
      if (sortingGroup != null && !sortingGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, sortingGroup);
      if (reserve3 != null && !reserve3.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, reserve3);
      if (manufacturer != null && !manufacturer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, manufacturer);
      if (wkldCodeLabSection != null && !wkldCodeLabSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, wkldCodeLabSection);
      if (dssFeederKey != null && !dssFeederKey.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, dssFeederKey);
      if (activateWkldCode != null && !activateWkldCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, activateWkldCode);
      if (batchAnalyzer != null && !batchAnalyzer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, batchAnalyzer);
      if (printName != null && !printName.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(1, printName);
      if (localAccArea != null && !localAccArea.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(1, localAccArea);
      if (accAreaName != null && !accAreaName.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(2, accAreaName);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

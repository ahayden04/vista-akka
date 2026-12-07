package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: PSJ | Name: INPATIENT MEDICATIONS | ^DIC(9.4) IEN: 197 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 31 (31 with live ^DD schemas, 643 total ^DD fields)
 */
public final class PSJ197Schema {
  private PSJ197Schema() {}

  public static final String PRIMARY_FILE_NUM = "50";
  public static final int DD_FILES_TYPED = 31;
  public static final int DD_FIELDS_TYPED = 643;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50", buildSchema_50());
    map.put("50.2", buildSchema_50_2());
    map.put("50.3", buildSchema_50_3());
    map.put("50.35", buildSchema_50_35());
    map.put("50.4", buildSchema_50_4());
    map.put("50.8", buildSchema_50_8());
    map.put("51", buildSchema_51());
    map.put("51.1", buildSchema_51_1());
    map.put("51.15", buildSchema_51_15());
    map.put("51.2", buildSchema_51_2());
    map.put("52.6", buildSchema_52_6());
    map.put("52.7", buildSchema_52_7());
    map.put("53.1", buildSchema_53_1());
    map.put("53.2", buildSchema_53_2());
    map.put("53.3", buildSchema_53_3());
    map.put("53.4", buildSchema_53_4());
    map.put("53.41", buildSchema_53_41());
    map.put("53.42", buildSchema_53_42());
    map.put("53.43", buildSchema_53_43());
    map.put("53.44", buildSchema_53_44());
    map.put("53.45", buildSchema_53_45());
    map.put("53.5", buildSchema_53_5());
    map.put("53.55", buildSchema_53_55());
    map.put("55", buildSchema_55());
    map.put("57.1", buildSchema_57_1());
    map.put("57.5", buildSchema_57_5());
    map.put("57.6", buildSchema_57_6());
    map.put("57.7", buildSchema_57_7());
    map.put("59.5", buildSchema_59_5());
    map.put("59.6", buildSchema_59_6());
    map.put("59.7", buildSchema_59_7());
    return Map.copyOf(map);
  }

  private static void addFields_50_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "GENERIC NAME", "genericName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AHFS NUMBER", "ahfsNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VA CLASSIFICATION", "vaClassification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "2", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAXIMUM DOSE PER DAY", "maximumDosePerDay", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STANDARD SIG", "standardSig", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FSN", "fsn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WARNING LABEL", "warningLabel", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "NEW WARNING LABEL LIST", "newWarningLabelList", "STRING", "WARN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "GENDER SPECIFIC LBLS ON ALL RX", "genderSpecificLblsOnAllRx", "SET_OF_CODES", "WARN", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REORDER LEVEL", "reorderLevel", "NUMBER", "660", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ORDER UNIT", "orderUnit", "POINTER", "660", "2", "51.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRICE PER ORDER UNIT", "pricePerOrderUnit", "NUMBER", "660", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NORMAL AMOUNT TO ORDER", "normalAmountToOrder", "NUMBER", "660", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "DISPENSE UNIT", "dispenseUnit", "STRING", "660", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DISPENSE UNITS PER ORDER UNIT", "dispenseUnitsPerOrderUnit", "NUMBER", "660", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "660", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SOURCE OF SUPPLY", "sourceOfSupply", "STRING", "660", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "EXPIRATION DATE", "expirationDate", "DATE_FM", "660", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "LAB TEST MONITOR", "labTestMonitor", "POINTER", "CLOZ", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "MONITOR MAX DAYS", "monitorMaxDays", "NUMBER", "CLOZ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "SPECIMEN TYPE", "specimenType", "POINTER", "CLOZ", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "MONITOR ROUTINE", "monitorRoutine", "STRING", "CLOZ1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "LAB MONITOR MARK", "labMonitorMark", "SET_OF_CODES", "CLOZ1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17.7", "CLOZAPINE LAB TEST", "clozapineLabTest", "MULTIPLE", "CLOZ2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INV ORDER UNITS", "invOrderUnits", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NATIONAL DRUG FILE ENTRY", "nationalDrugFileEntry", "POINTER", "ND", "1", "50.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VA PRODUCT NAME", "vaProductName", "STRING", "ND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PSNDF VA PRODUCT NAME ENTRY", "psndfVaProductNameEntry", "POINTER", "ND", "3", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PACKAGE SIZE", "packageSize", "POINTER", "ND", "4", "50.609", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PACKAGE TYPE", "packageType", "POINTER", "ND", "5", "50.608", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "NATIONAL DRUG CLASS", "nationalDrugClass", "POINTER", "ND", "6", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VA DRUG CLASS CODE", "vaDrugClassCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CMOP ID", "cmopId", "STRING", "ND", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OP EXTERNAL DISPENSE", "opExternalDispense", "SET_OF_CODES", "6", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "NATIONAL FORMULARY INDICATOR", "nationalFormularyIndicator", "SET_OF_CODES", "ND", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "NDC", "ndc", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NDC BY OUTPATIENT SITE", "ndcByOutpatientSite", "MULTIPLE", "NDCOP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "DRUG TEXT ENTRY", "drugTextEntry", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTION PROFILE MESSAGE (OP)", "actionProfileMessageOp", "STRING", "PSO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CURRENT INVENTORY", "currentInventory", "NUMBER", "660.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.095", "DT/TM DISP UNIT PRICE CHANGED", "dtTmDispUnitPriceChanged", "MULTIPLE", "950", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LOCAL NON-FORMULARY", "localNonFormulary", "SET_OF_CODES", "0", "9", "", List.of("1:N/F"), false));
    list.add(new FileManDD.FieldSpec("52", "VISN NON-FORMULARY", "visnNonFormulary", "SET_OF_CODES", "0", "11", "", List.of("1:V-N/F"), false));
    list.add(new FileManDD.FieldSpec("62.01", "DAY (nD) or DOSE (nL) LIMIT", "dayNdOrDoseNlLimit", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UNIT DOSE MED ROUTE", "unitDoseMedRoute", "POINTER", "8", "2", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UNIT DOSE SCHEDULE TYPE", "unitDoseScheduleType", "SET_OF_CODES", "8", "3", "", List.of("OC:ON CALL", "O:ONE TIME", "P:PRN", "R:FILL on REQUEST"), false));
    list.add(new FileManDD.FieldSpec("62.04", "UNIT DOSE SCHEDULE", "unitDoseSchedule", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "CORRESPONDING OUTPATIENT DRUG", "correspondingOutpatientDrug", "POINTER", "8", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "APPLICATION PACKAGES' USE", "applicationPackagesUse", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "*PRIMARY DRUG", "primaryDrug", "POINTER", "2", "6", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FORMULARY ALTERNATIVE", "formularyAlternative", "MULTIPLE", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "MAXIMUM DAYS SUPPLY", "maximumDaysSupply", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "NUMBER", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "NCPDP DISPENSE UNIT", "ncpdpDispenseUnit", "SET_OF_CODES", "EPH", "2", "", List.of("EA:EACH", "GM:GRAMS", "ML:MILLILITERS"), true));
    list.add(new FileManDD.FieldSpec("83", "NCPDP QUANTITY MULTIPLIER", "ncpdpQuantityMultiplier", "NUMBER", "EPH", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("84", "EPHARMACY BILLABLE", "epharmacyBillable", "SET_OF_CODES", "EPH", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("85", "EPHARMACY BILLABLE (TRICARE)", "epharmacyBillableTricare", "SET_OF_CODES", "EPH", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY BILLABLE (CHAMPVA)", "epharmacyBillableChampva", "SET_OF_CODES", "EPH", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("87", "SENSITIVE DIAGNOSIS DRUG", "sensitiveDiagnosisDrug", "SET_OF_CODES", "EPH", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MESSAGE", "message", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "RESTRICTION", "restriction", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "ATC CANISTER", "atcCanister", "MULTIPLE", "212", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.1", "*ATC CANISTER", "atcCanister2", "NUMBER", "8.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.2", "ATC MNEMONIC", "atcMnemonic", "STRING", "8.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "CMOP DISPENSE", "cmopDispense", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("214", "ACTIVITY LOG", "activityLog", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "QUANTITY DISPENSE MESSAGE", "quantityDispenseMessage", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "INPATIENT PHARMACY LOCATION", "inpatientPharmacyLocation", "STRING", "PSG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "AR/WS AMIS CATEGORY", "arWsAmisCategory", "SET_OF_CODES", "PSG", "2", "", List.of("0:Field 03 or 04 - Doses by Type", "1:Field 06 or 07 - Units of Issue", "2:Field 17 - Fluids and Admin Sets", "3:Field 22 - Blood Products"), false));
    list.add(new FileManDD.FieldSpec("302", "AR/WS AMIS CONVERSION NUMBER", "arWsAmisConversionNumber", "NUMBER", "PSG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SERVICE CODE", "serviceCode", "NUMBER", "PFS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "IFCAP ITEM NUMBER", "ifcapItemNumber", "MULTIPLE", "441", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "OLD NAMES", "oldNames", "MULTIPLE", "900", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "STRENGTH", "strength", "NUMBER", "DOS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "UNIT", "unit", "POINTER", "DOS", "2", "50.607", List.of(), false));
  }

  private static void addFields_50_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("903", "POSSIBLE DOSAGES", "possibleDosages", "MULTIPLE", "DOS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "LOCAL POSSIBLE DOSAGE", "localPossibleDosage", "MULTIPLE", "DOS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "CORRESPONDING INPATIENT DRUG", "correspondingInpatientDrug", "POINTER", "8", "6", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("906", "OPAI", "opai", "MULTIPLE", "OPAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "RESTRICT FOR ONEVA PHARMACY", "restrictForOnevaPharmacy", "SET_OF_CODES", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608009", "MAN FINAL NODE", "manFinalNode", "MULTIPLE", "608009", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623002", "*LAB TEST MONITOR", "labTestMonitor2", "POINTER", "623002", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("623003", "*MONITOR MAX DAYS", "monitorMaxDays2", "NUMBER", "623002", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623004", "*SPECIMEN TYPE", "specimenType2", "POINTER", "623002", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("623008", "*MONITOR ROUTINE", "monitorRoutine2", "STRING", "623008", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_50_0(list);
    addFields_50_1(list);
    return new FileManDD.FileSchema("50", "DRUG", "^PSDRUG(", List.copyOf(list));
  }

  private static void addFields_50_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IV DRUG", "ivDrug", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_2_0(list);
    return new FileManDD.FileSchema("50.2", "IV CATEGORY", "^PS(50.2,", List.copyOf(list));
  }

  private static void addFields_50_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEA, SPECIAL HANDLING", "deaSpecialHandling", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE", "message", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "APPLICATION", "application", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_50_3_0(list);
    return new FileManDD.FileSchema("50.3", "PRIMARY DRUG", "^PS(50.3,", List.copyOf(list));
  }

  private static void addFields_50_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_35_0(list);
    return new FileManDD.FileSchema("50.35", "DRUG APPLICATION", "^PS(50.35,", List.copyOf(list));
  }

  private static void addFields_50_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONCENTRATION UNITS", "concentrationUnits", "SET_OF_CODES", "0", "2", "", List.of("1:MEQ/ML", "2:MCG/ML", "3:MG/ML", "4:MM/ML", "5:UNITS/ML", "6:IU/ML", "7:MMOL/ML"), true));
  }

  private static FileManDD.FileSchema buildSchema_50_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_4_0(list);
    return new FileManDD.FileSchema("50.4", "DRUG ELECTROLYTES", "^PS(50.4,", List.copyOf(list));
  }

  private static void addFields_50_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IV ROOM", "ivRoom", "POINTER", "0", "1", "59.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "LAST COMPILATION", "lastCompilation", "DATE_FM", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE", "date", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_50_8_0(list);
    return new FileManDD.FileSchema("50.8", "IV STATS", "^PS(50.8,", List.copyOf(list));
  }

  private static void addFields_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPANSION", "expansion", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "OTHER LANGUAGE EXPANSION", "otherLanguageExpansion", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MED ROUTE", "medRoute", "POINTER", "0", "5", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SCHEDULE", "schedule", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTRUCTIONS", "instructions", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADDITIONAL INSTRUCTION", "additionalInstruction", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLURAL", "plural", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ADMIN TIMES", "defaultAdminTimes", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "WARD", "ward", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INTENDED USE", "intendedUse", "SET_OF_CODES", "0", "4", "", List.of("0:OUTPATIENT ONLY", "1:IN & OUTPATIENT", "2:INPATIENT ONLY"), true));
    list.add(new FileManDD.FieldSpec("31", "FREQUENCY (IN MINUTES)", "frequencyInMinutes", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DOSING CHECK FREQUENCY", "dosingCheckFrequency", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "DRUG(S) FOR DOSING CHK FREQ", "drugSForDosingChkFreq", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OLD MED INSTRUCTION NAME(S)", "oldMedInstructionNameS", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_51_0(list);
    return new FileManDD.FileSchema("51", "MEDICATION INSTRUCTION", "^PS(51,", List.copyOf(list));
  }

  private static void addFields_51_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STANDARD ADMINISTRATION TIMES", "standardAdministrationTimes", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FREQUENCY (IN MINUTES)", "frequencyInMinutes", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "MAX DAYS FOR ORDERS", "maxDaysForOrders", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WARD", "ward", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PACKAGE PREFIX", "packagePrefix", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF SCHEDULE", "typeOfSchedule", "SET_OF_CODES", "0", "5", "", List.of("C:CONTINUOUS", "D:DAY OF THE WEEK", "DR:DAY OF THE WEEK-RANGE", "O:ONE-TIME", "R:RANGE", "S:SHIFT", "OC:ON CALL", "P:PRN"), false));
    list.add(new FileManDD.FieldSpec("6", "STANDARD SHIFTS", "standardShifts", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HOSPITAL LOCATION", "hospitalLocation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OUTPATIENT EXPANSION", "outpatientExpansion", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "OTHER LANGUAGE EXPANSION", "otherLanguageExpansion", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EXCLUDE FROM ALL DOSING CHECKS", "excludeFromAllDosingChecks", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EXCLUDE FROM DAILY DOSE CHECK", "excludeFromDailyDoseCheck", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "DOSING CHECK FREQUENCY", "dosingCheckFrequency", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "DRUG(S) FOR DOSING CHK FREQ", "drugSForDosingChkFreq", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "INACTIVE", "inactive", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "OLD SCHEDULE NAME(S)", "oldScheduleNameS", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_51_1_0(list);
    return new FileManDD.FileSchema("51.1", "ADMINISTRATION SCHEDULE", "^PS(51.1,", List.copyOf(list));
  }

  private static void addFields_51_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STANDARD START/STOP TIMES", "standardStartStopTimes", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HOSPITAL LOCATION", "hospitalLocation", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PACKAGE", "packageVal", "STRING", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_51_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_51_15_0(list);
    return new FileManDD.FileSchema("51.15", "ADMINISTRATION SHIFT", "^PS(51.15,", List.copyOf(list));
  }

  private static void addFields_51_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PACKAGE USE", "packageUse", "SET_OF_CODES", "0", "4", "", List.of("0:NATIONAL DRUG FILE ONLY", "1:ALL PACKAGES"), false));
    list.add(new FileManDD.FieldSpec("4", "OUTPATIENT EXPANSION", "outpatientExpansion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "OTHER LANGUAGE EXPANSION", "otherLanguageExpansion", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IV FLAG", "ivFlag", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "STANDARD MED ROUTE CHANGE LOG", "standardMedRouteChangeLog", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROMPT FOR INJ. SITE IN BCMA", "promptForInjSiteInBcma", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DSPLY ON IVP/IVPB TAB IN BCMA?", "dsplyOnIvpIvpbTabInBcma", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "STANDARD MEDICATION ROUTE", "standardMedicationRoute", "POINTER", "1", "1", "51.23", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_51_2_0(list);
    return new FileManDD.FileSchema("51.2", "MEDICATION ROUTES", "^PS(51.2,", List.copyOf(list));
  }

  private static void addFields_52_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT NAME", "printName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GENERIC DRUG", "genericDrug", "POINTER", "0", "2", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DRUG UNIT", "drugUnit", "SET_OF_CODES", "0", "3", "", List.of("1:ML", "2:LITER", "3:MCG", "4:MG", "5:GM", "6:UNITS", "7:IU", "8:MEQ", "9:MM", "10:MU", "11:THOUU", "12:MG-PE"), true));
    list.add(new FileManDD.FieldSpec("3", "NUMBER OF DAYS FOR IV ORDER", "numberOfDaysForIvOrder", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USUAL IV SCHEDULE", "usualIvSchedule", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADMINISTRATION TIMES", "administrationTimes", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUICK CODE", "quickCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AVERAGE DRUG COST PER UNIT", "averageDrugCostPerUnit", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ELECTROLYTES", "electrolytes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG INFORMATION", "drugInformation", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*STATUS", "status", "SET_OF_CODES", "0", "8", "", List.of("1:ACTIVE", "0:NOT ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("12", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CONCENTRATION", "concentration", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MESSAGE", "message", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "0", "11", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*PRIMARY DRUG", "primaryDrug", "POINTER", "0", "12", "50.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "USED IN IV FLUID ORDER ENTRY", "usedInIvFluidOrderEntry", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "ADDITIVE FREQUENCY", "additiveFrequency", "SET_OF_CODES", "0", "14", "", List.of("1:1 BAG/DAY", "A:ALL BAGS"), false));
    list.add(new FileManDD.FieldSpec("19", "STRENGTH", "strength", "NUMBER", "0", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_52_6_0(list);
    return new FileManDD.FileSchema("52.6", "IV ADDITIVES", "^PS(52.6,", List.copyOf(list));
  }

  private static void addFields_52_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT NAME", "printName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME {2}", "printName2", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "GENERIC DRUG", "genericDrug", "POINTER", "0", "2", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VOLUME", "volume", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ELECTROLYTES", "electrolytes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG INFORMATION", "drugInformation", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AVERAGE DRUG COST", "averageDrugCost", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "0", "11", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*PRIMARY DRUG", "primaryDrug", "POINTER", "0", "12", "50.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "USED IN IV FLUID ORDER ENTRY", "usedInIvFluidOrderEntry", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "PREMIX", "premix", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_52_7_0(list);
    return new FileManDD.FileSchema("52.7", "IV SOLUTIONS", "^PS(52.7,", List.copyOf(list));
  }

  private static void addFields_53_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER NUMBER", "orderNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".24", "PRIORITY", "priority", "SET_OF_CODES", ".2", "4", "", List.of("S:STAT", "A:ASAP", "R:ROUTINE", "P:PREOP", "T:TIMING CRITICAL", "D:DONE"), false));
    list.add(new FileManDD.FieldSpec(".25", "NUMBER", "number", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "PATIENT NAME", "patientName", "POINTER", "0", "15", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROVIDER", "provider", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPENSE DRUG", "dispenseDrug", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MED ROUTE", "medRoute", "POINTER", "0", "3", "51.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("U:UNIT DOSE", "I:INPATIENT", "F:FLUID", "H:HYPERAL"), true));
    list.add(new FileManDD.FieldSpec("5", "SELF MED", "selfMed", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "HOSPITAL SUPPLIED SELF MED", "hospitalSuppliedSelfMed", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "SCHEDULE TYPE", "scheduleType", "SET_OF_CODES", "0", "7", "", List.of("O:ONE-TIME", "P:PRN", "C:CONTINUOUS", "R:FILL on REQUEST", "OC:ON CALL"), true));
    list.add(new FileManDD.FieldSpec("8", "SPECIAL INSTRUCTIONS", "specialInstructions", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RENEWAL", "renewal", "SET_OF_CODES", "4", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "START DATE/TIME", "startDateTime", "DATE_FM", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DAY LIMIT", "dayLimit", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DOSE LIMIT", "doseLimit", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*UNITS PER DOSE", "unitsPerDose", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "*PRE-EXCHANGE UNITS", "preExchangeUnits", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "RENEWAL USER", "renewalUser", "POINTER", "4", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "VERIFYING NURSE", "verifyingNurse", "POINTER", "4", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE VERIFIED BY NURSE", "dateVerifiedByNurse", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "VERIFYING PHARMACIST", "verifyingPharmacist", "POINTER", "4", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE VERIFIED BY PHARMACIST", "dateVerifiedByPharmacist", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PHYSICIAN", "physician", "POINTER", "4", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE VERIFIED BY PHYSICIAN", "dateVerifiedByPhysician", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "CLERK", "clerk", "POINTER", "4", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DATE ENTERED BY CLERK", "dateEnteredByClerk", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "SOLUTION", "solution", "POINTER", "0", "17", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "STOP DATE/TIME", "stopDateTime", "DATE_FM", "2", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "SCHEDULE", "schedule", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "ORDER DATE", "orderDate", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27.1", "LOG-IN DATE", "logInDate", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("A:ACTIVE", "D:DISCONTINUED", "I:INCOMPLETE", "N:NON-VERIFIED", "U:UNRELEASED", "P:PENDING", "DE:DISCONTINUED (EDIT)"), true));
    list.add(new FileManDD.FieldSpec("29", "DATE RENEWAL MARKED", "dateRenewalMarked", "DATE_FM", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "MARKED CANCELLED", "markedCancelled", "SET_OF_CODES", "4", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "MARKED CANCELLED USER", "markedCancelledUser", "POINTER", "4", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "INACTIVE DATE/TIME", "inactiveDateTime", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DOSES CALLED FOR", "dosesCalledFor", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DOSES ACTUALLY DISPENSED", "dosesActuallyDispensed", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "RETURNS", "returns", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "TOTAL RETURNS", "totalReturns", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "TOTAL UNITS DISPENSED", "totalUnitsDispensed", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "DATE MARKED CANCELLED", "dateMarkedCancelled", "DATE_FM", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ADMIN TIMES", "adminTimes", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMENTS", "comments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FREQUENCY (in minutes)", "frequencyInMinutes", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TRANSFER", "transfer", "SET_OF_CODES", "4", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("43", "PV FLAG", "pvFlag", "SET_OF_CODES", "4", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "LABEL DATE", "labelDate", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "LABEL REASON", "labelReason", "SET_OF_CODES", "7", "2", "", List.of("D:DISCONTINUED", "E:EDITED", "N:NEW", "DE:DISCONTINUED (EDIT)"), false));
    list.add(new FileManDD.FieldSpec("46", "NEW ORDER NO.", "newOrderNo", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "SIG", "sig", "STRING", "6.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PURGE FLAG", "purgeFlag", "SET_OF_CODES", "0", "20", "", List.of("1:ORDER TO BE PURGED"), false));
    list.add(new FileManDD.FieldSpec("49", "ORDERS FILE ENTRY", "ordersFileEntry", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LAST WARD", "lastWard", "POINTER", "0", "23", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LABEL CREATOR", "labelCreator", "POINTER", "7", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "WARD FOR AUTO-CANCEL LABEL", "wardForAutoCancelLabel", "POINTER", "7", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "IV TYPE", "ivType", "SET_OF_CODES", "8", "1", "", List.of("A:ADMIXTURE", "C:CHEMOTHERAPY", "H:HYPERAL", "P:PIGGYBACK", "S:SYRINGE"), false));
    list.add(new FileManDD.FieldSpec("54", "CHEMOTHERAPY TYPE", "chemotherapyType", "SET_OF_CODES", "8", "2", "", List.of("A:ADMIXTURE", "P:PIGGYBACK", "S:SYRINGE"), true));
    list.add(new FileManDD.FieldSpec("55", "SYRINGE SIZE", "syringeSize", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "INTERMITTENT SYRINGE", "intermittentSyringe", "SET_OF_CODES", "8", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("57", "ADDITIVE", "additive", "MULTIPLE", "AD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "SOLUTION", "solution2", "MULTIPLE", "SOL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "INFUSION RATE", "infusionRate", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "SCHEDULE INTERVAL", "scheduleInterval", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ATZERO", "atzero", "SET_OF_CODES", "8", "7", "", List.of("1:PRINT PB'S ON DEMAND"), false));
    list.add(new FileManDD.FieldSpec("62", "IV ROOM", "ivRoom", "POINTER", "8", "8", "59.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "REMARKS", "remarks", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "OTHER PRINT INFO", "otherPrintInfo", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "PREVIOUS ORDER NUMBER", "previousOrderNumber", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "*PRIMARY DRUG", "primaryDrug", "POINTER", ".1", "1", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*DOSAGE ORDERED", "dosageOrdered", "STRING", ".1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "REASON ORDER CREATED", "reasonOrderCreated", "SET_OF_CODES", "0", "24", "", List.of("N:NEW", "R:RENEWAL", "E:EDIT"), false));
    list.add(new FileManDD.FieldSpec("104", "PREVIOUS ORDER", "previousOrder", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "FOLLOWING ORDER", "followingOrder", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "*NATURE OF ORDER", "natureOfOrder", "SET_OF_CODES", ".1", "3", "", List.of("W:WRITTEN", "P:TELEPHONED", "V:VERBAL", "E:PROVIDER ENTERED"), true));
    list.add(new FileManDD.FieldSpec("107", "REASON FOR FOLLOWING ORDER", "reasonForFollowingOrder", "SET_OF_CODES", "0", "27", "", List.of("E:EDIT", "R:RENEWAL"), false));
    list.add(new FileManDD.FieldSpec("108", "ORDERABLE ITEM", "orderableItem", "POINTER", ".2", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "DOSAGE ORDERED", "dosageOrdered2", "STRING", ".2", "2", "", List.of(), false));
  }

  private static void addFields_53_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("110", "NATURE OF ORDER", "natureOfOrder2", "SET_OF_CODES", ".2", "3", "", List.of("W:WRITTEN", "P:TELEPHONED", "V:VERBAL", "E:ELECTRONICALLY ENTERED", "I:POLICY", "S:SERVICE CORRECTION", "D:DUPLICATE"), false));
    list.add(new FileManDD.FieldSpec("111", "INSTRUCTIONS", "instructions", "STRING", ".3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "ORDER CHECKS", "orderChecks", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "CLINIC", "clinic", "POINTER", "DSS", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "LAST RENEW", "lastRenew", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "REQUESTED START DATE/TIME", "requestedStartDateTime", "DATE_FM", "2.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "DURATION", "duration", "STRING", "2.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "REQUESTED STOP DATE/TIME", "requestedStopDateTime", "DATE_FM", "2.5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "UD/IV PROMPT", "udIvPrompt", "SET_OF_CODES", "0", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "ACTIVITY LOG", "activityLog", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "DOSE", "dose", "NUMBER", ".2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "UNIT", "unit", "STRING", ".2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "SI FLAG", "siFlag", "SET_OF_CODES", "6", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("123", "OPI FLAG", "opiFlag", "SET_OF_CODES", "9", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("124", "FLAGGED", "flagged", "SET_OF_CODES", ".2", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("125", "ORDERS FILE PARENT ORDER", "ordersFileParentOrder", "POINTER", ".2", "8", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "APPOINTMENT DATE/TIME", "appointmentDateTime", "DATE_FM", "DSS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "REQUESTED IV LIMITATION", "requestedIvLimitation", "STRING", "2.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "IV TYPE CATEGORY", "ivTypeCategory", "SET_OF_CODES", "2.5", "5", "", List.of("I:INTERMITTENT", "C:CONTINUOUS"), false));
    list.add(new FileManDD.FieldSpec("129", "MOST RECENT FLAG COMMENT", "mostRecentFlagComment", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "INTERVENTION", "intervention", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "LABELS PER DAY", "labelsPerDay", "NUMBER", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "INDICATION FOR USE", "indicationForUse", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "SPECIAL INSTRUCTIONS (LONG)", "specialInstructionsLong", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "OTHER PRINT INFO (LONG)", "otherPrintInfoLong", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "DURATION OF ADMINISTRATION", "durationOfAdministration", "STRING", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "REMOVE TIMES", "removeTimes", "STRING", "2.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "REMOVE PERIOD (in minutes)", "removePeriodInMinutes", "STRING", "2.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "BCMA PROMPT FOR REMOVAL FLAG", "bcmaPromptForRemovalFlag", "SET_OF_CODES", "2.1", "4", "", List.of("0:No Removal Required", "1:Removal at Next Administration", "2:Removal Period Optional Prior to Next Administration", "3:Removal Period Required Prior to Next Administration"), false));
  }

  private static FileManDD.FileSchema buildSchema_53_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(109);
    addFields_53_1_0(list);
    addFields_53_1_1(list);
    return new FileManDD.FileSchema("53.1", "NON-VERIFIED ORDERS", "^PS(53.1,", List.copyOf(list));
  }

  private static void addFields_53_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*DRUG", "drug", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDERABLE ITEM", "orderableItem", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_53_2_0(list);
    return new FileManDD.FileSchema("53.2", "UNIT DOSE ORDER SET", "^PS(53.2,", List.copyOf(list));
  }

  private static void addFields_53_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OLD CODE", "oldCode", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_3_0(list);
    return new FileManDD.FileSchema("53.3", "ACTIVITY LOG REASON", "^PS(53.3,", List.copyOf(list));
  }

  private static void addFields_53_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_53_4_0(list);
    return new FileManDD.FileSchema("53.4", "PRE-EXCHANGE NEEDS", "^PS(53.4,", List.copyOf(list));
  }

  private static void addFields_53_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE OF LABEL", "typeOfLabel", "SET_OF_CODES", "0", "1", "", List.of("1:AUTO-DISCONTINUED", "2:OTHER ACTION", "3:AUTO-REINSTATED"), true));
    list.add(new FileManDD.FieldSpec("1", "USER OR WARD", "userOrWard", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_41_0(list);
    return new FileManDD.FileSchema("53.41", "MAR LABELS", "^PS(53.41,", List.copyOf(list));
  }

  private static void addFields_53_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FINISH DATE/TIME", "finishDateTime", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_42_0(list);
    return new FileManDD.FileSchema("53.42", "INPATIENT BACKGROUND JOB", "^PS(53.42,", List.copyOf(list));
  }

  private static void addFields_53_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE OF REPORT", "typeOfReport", "SET_OF_CODES", "0", "1", "", List.of("1:PATIENT ORDER PURGE"), true));
    list.add(new FileManDD.FieldSpec("1", "REPORT NUMBER", "reportNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_43_0(list);
    return new FileManDD.FileSchema("53.43", "MISCELLANEOUS REPORT FILE", "^PS(53.43,", List.copyOf(list));
  }

  private static void addFields_53_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_44_0(list);
    return new FileManDD.FileSchema("53.44", "PHYSICIANS' ORDERS", "^PS(53.44,", List.copyOf(list));
  }

  private static void addFields_53_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INPATIENT USER", "inpatientUser", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAY SELECT DISPENSE DRUGS", "maySelectDispenseDrugs", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "ALLOW USER TO RENEW ORDERS", "allowUserToRenewOrders", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "ALLOW USER TO HOLD ORDERS", "allowUserToHoldOrders", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "ALLOW USER TO D/C ORDERS", "allowUserToDCOrders", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "PRINT PROFILE IN ORDER ENTRY", "printProfileInOrderEntry", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "*LABEL PRINTER", "labelPrinter", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TYPE OF USER", "typeOfUser", "SET_OF_CODES", "0", "8", "", List.of("3:PHARMACIST", "2:PHARMACY TECHNICIAN", "1:NURSE", "0:WARD STAFF"), false));
    list.add(new FileManDD.FieldSpec(".09", "ALLOW AUTO-VERIFY FOR USER", "allowAutoVerifyForUser", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "USE WARD LABEL SETTINGS", "useWardLabelSettings", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "INPATIENT PROFILE ORDER SORT", "inpatientProfileOrderSort", "SET_OF_CODES", "0", "11", "", List.of("0:MEDICATION NAME", "1:START DATE OF ORDER"), false));
    list.add(new FileManDD.FieldSpec(".12", "ORDER ENTRY PROCESS", "orderEntryProcess", "SET_OF_CODES", "0", "12", "", List.of("0:REGULAR", "1:ABBREVIATED", "2:WARD"), false));
    list.add(new FileManDD.FieldSpec(".13", "LABEL PRINTER POINTER", "labelPrinterPointer", "POINTER", "0", "13", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISPENSE DRUG", "dispenseDrug", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SPECIAL INSTRUCTIONS", "specialInstructions", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "OTHER PRINT INFO", "otherPrintInfo", "WORD_PROCESSING", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_53_45_0(list);
    return new FileManDD.FileSchema("53.45", "INPATIENT USER PARAMETERS", "^PS(53.45,", List.copyOf(list));
  }

  private static void addFields_53_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PICK LIST #", "pickList", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "WARD GROUP", "wardGroup", "POINTER", "0", "2", "57.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STOP DATE/TIME", "stopDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "FILED AWAY FLAG", "filedAwayFlag", "SET_OF_CODES", "0", "5", "", List.of("0:NOT YET FLAGGED TO BE FILED AWAY", "1:FLAGGED TO BE FILED AWAY", "2:FILED AWAY"), false));
    list.add(new FileManDD.FieldSpec(".06", "ROOM-BED FLAG", "roomBedFlag", "SET_OF_CODES", "0", "6", "", List.of("0:SORT BY ROOM-BED", "1:SORT BY BED-ROOM"), false));
    list.add(new FileManDD.FieldSpec(".07", "WARD SORT FLAG", "wardSortFlag", "SET_OF_CODES", "0", "7", "", List.of("0:SORTED BY ROOM-BED", "1:NOT SORTED BY ROOM-BED"), false));
    list.add(new FileManDD.FieldSpec(".08", "ROOM-BED SORT FLAG", "roomBedSortFlag", "SET_OF_CODES", "0", "8", "", List.of("0:SORT BY ROOM-BED", "1:NOT SORTED BY ROOM-BED"), false));
    list.add(new FileManDD.FieldSpec(".09", "RUN COMPLETION DATE/TIME", "runCompletionDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "UPDATE COMPLETION DATE/TIME", "updateCompletionDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "RUN START DATE/TIME", "runStartDateTime", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE/TIME LAST SENT TO THE ATC", "dateTimeLastSentToTheAtc", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PRINT NON-ACTIVE ORDERS FIRST", "printNonActiveOrdersFirst", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_53_5_0(list);
    return new FileManDD.FileSchema("53.5", "PICK LIST", "^PS(53.5,", List.copyOf(list));
  }

  private static void addFields_53_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PICK LIST", "pickList", "POINTER", "0", "1", "53.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST RECORD SENT", "lastRecordSent", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATA RECORDS", "dataRecords", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_53_55_0(list);
    return new FileManDD.FileSchema("53.55", "UNIT DOSE/ATC MEDS", "^PS(53.55,", List.copyOf(list));
  }

  private static void addFields_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CAP", "cap", "SET_OF_CODES", "0", "2", "", List.of("1:NON-SAFETY", "0:SAFETY"), false));
    list.add(new FileManDD.FieldSpec(".03", "MAIL", "mail", "SET_OF_CODES", "0", "3", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR MAIL", "4:LOCAL - CERTIFIED MAIL"), false));
    list.add(new FileManDD.FieldSpec(".04", "DIALYSIS PATIENT", "dialysisPatient", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL STATUS EXPIRATION DATE", "mailStatusExpirationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FIRST SERVICE DATE", "firstServiceDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACTUAL/HISTORICAL FLAG", "actualHistoricalFlag", "SET_OF_CODES", "0", "8", "", List.of("A:ACTUAL", "H:HISTORICAL"), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "PS", "1", "53", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMUNITY NURSING HOME", "communityNursingHome", "SET_OF_CODES", "40", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.1", "NURSING HOME CONTRACT", "nursingHomeContract", "SET_OF_CODES", "40", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.2", "LAST DATE OF CONTRACT", "lastDateOfContract", "DATE_FM", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "RESPITE PATIENT START DATE", "respitePatientStartDate", "DATE_FM", "40", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.1", "RESPITE PATIENT END DATE", "respitePatientEndDate", "DATE_FM", "40", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ACTIVE SCRIPTS", "activeScripts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PRESCRIPTION PROFILE", "prescriptionProfile", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "RX UPDATE", "rxUpdate", "SET_OF_CODES", "0", "6", "", List.of("0:Nothing updated", "1:Data movement complete", "2:Backfill complete"), false));
    list.add(new FileManDD.FieldSpec("52.2", "NON-VA MEDS", "nonVaMeds", "MULTIPLE", "NVA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CLOZAPINE REGISTRATION NUMBER", "clozapineRegistrationNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "CLOZAPINE STATUS", "clozapineStatus", "SET_OF_CODES", "SAND", "2", "", List.of("P:PRE-TREATMENT", "A:ACTIVE TREATMENT", "H:TREATMENT ON HOLD", "D:DISCONTINUED"), false));
    list.add(new FileManDD.FieldSpec("55", "DATE OF LAST CLOZAPINE RX", "dateOfLastClozapineRx", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "DEMOGRAPHICS SENT", "demographicsSent", "SET_OF_CODES", "SAND", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "RESPONSIBLE PROVIDER", "responsibleProvider", "POINTER", "SAND", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REGISTRATION DATE", "registrationDate", "DATE_FM", "SAND", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "UNIT DOSE", "unitDose", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "UD DEFAULT STOP DATE/TIME", "udDefaultStopDateTime", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UD PROVIDER", "udProvider", "POINTER", "5.1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UD LAST ADMISSION DATE", "udLastAdmissionDate", "DATE_FM", "5.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "UD LAST TRANSFER DATE", "udLastTransferDate", "DATE_FM", "5.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "UD LAST DISCHARGE DATE", "udLastDischargeDate", "DATE_FM", "5.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "UD EXP UP-DATE", "udExpUpDate", "DATE_FM", "5.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "UD HOLD FLAG", "udHoldFlag", "SET_OF_CODES", "5.1", "7", "", List.of("0:ORDERS NOT ON HOLD", "1:ORDERS ON HOLD", "2:ORDERS AUTOMATICALLY PLACED ON HOLD"), false));
    list.add(new FileManDD.FieldSpec("62.08", "UD DISCHARGE FLAG", "udDischargeFlag", "SET_OF_CODES", "5.1", "8", "", List.of("1:PATIENT HAS BEEN DISCHARGED"), false));
    list.add(new FileManDD.FieldSpec("62.1", "COMMENTS", "comments", "WORD_PROCESSING", "5.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.11", "HOLD REASON", "holdReason", "STRING", "5.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.16", "*LAST UD ORDER CONVERTED TO V4", "lastUdOrderConvertedToV4", "STRING", "5.1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.2", "INPATIENT NARRATIVE", "inpatientNarrative", "STRING", "5.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "*UD STOP DATE", "udStopDate", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PATIENT COMMENT", "patientComment", "MULTIPLE", "PC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "*NO. OF IV ORDERS", "noOfIvOrders", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "IV", "iv", "MULTIPLE", "IV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ARCHIVE DATE", "archiveDate", "MULTIPLE", "ARC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*LAST ADMISSION NUMBER", "lastAdmissionNumber", "STRING", "IVD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "*LAST SERVICE", "lastService", "SET_OF_CODES", "IVD", "2", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMIDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILLARY", "B:BLIND REHAB"), false));
    list.add(new FileManDD.FieldSpec("102.2", "*LAST INTERWARD TRANSFER", "lastInterwardTransfer", "NUMBER", "IVD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "*LAST IV ORDER CONVERTED (4.0)", "lastIvOrderConverted40", "NUMBER", "5.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", " CONVERSION COMPLETED?", "conversionCompleted", "SET_OF_CODES", "5.1", "11", "", List.of("1:VERSION 5", "2:POE", "3:IV VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("105", "BCMA ID", "bcmaId", "MULTIPLE", "IVBCMA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "OTHER LANGUAGE PREFERENCE", "otherLanguagePreference", "SET_OF_CODES", "LAN", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("106.1", "PMI LANGUAGE PREFERENCE", "pmiLanguagePreference", "SET_OF_CODES", "LAN", "2", "", List.of("1:ENGLISH", "2:SPANISH"), false));
    list.add(new FileManDD.FieldSpec("108", "SCRIPTALK ENROLLMENT ACTIVITY", "scriptalkEnrollmentActivity", "MULTIPLE", "SCTALK", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CLINICAL ALERT", "clinicalAlert", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_55_0(list);
    return new FileManDD.FileSchema("55", "PHARMACY PATIENT", "^PS(55,", List.copyOf(list));
  }

  private static void addFields_57_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROTOCOL", "protocol", "POINTER", "0", "2", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:IV FLUID", "2:INPATIENT MEDICATION"), true));
    list.add(new FileManDD.FieldSpec("3", "PRIMARY DRUG", "primaryDrug", "POINTER", "1", "1", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MED ROUTE", "medRoute", "POINTER", "1", "2", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SCHEDULE", "schedule", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ADDITIVE", "additive", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOLUTION", "solution", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DOSAGE ORDERED", "dosageOrdered", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INFUSION RATE", "infusionRate", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROVIDER COMMENTS PROMPT", "providerCommentsPrompt", "SET_OF_CODES", "1", "6", "", List.of("1:DON'T PROMPT FOR PROVIDER COMMENTS"), false));
  }

  private static FileManDD.FileSchema buildSchema_57_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_57_1_0(list);
    return new FileManDD.FileSchema("57.1", "PHARMACY QUICK ORDER", "^PS(57.1,", List.copyOf(list));
  }

  private static void addFields_57_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WARD", "ward", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PICK LIST DATA", "pickListData", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("M:MAS", "P:PHARMACY"), true));
    list.add(new FileManDD.FieldSpec("4", "LENGTH OF PICK LIST (in hours)", "lengthOfPickListInHours", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "PICK LIST - ROOM/BED SORT", "pickListRoomBedSort", "SET_OF_CODES", "5", "1", "", List.of("0:ROOM-BED", "1:BED-ROOM"), false));
    list.add(new FileManDD.FieldSpec("5.02", "PICK LIST - OMIT WARD SORT", "pickListOmitWardSort", "SET_OF_CODES", "5", "2", "", List.of("0:NO (SORT BY WARD)", "1:YES (DO NOT SORT BY WARD)"), false));
    list.add(new FileManDD.FieldSpec("5.03", "PICK LIST - OMIT ROOM-BED SORT", "pickListOmitRoomBedSort", "SET_OF_CODES", "5", "3", "", List.of("1:YES (DO NOT SORT BY ROOM-BED)", "0:NO (SORT BY ROOM-BED)"), false));
    list.add(new FileManDD.FieldSpec("5.04", "PICK LIST - FORM FEED/PATIENT", "pickListFormFeedPatient", "SET_OF_CODES", "5", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.05", "PICK LIST - FORM FEED/WARD", "pickListFormFeedWard", "SET_OF_CODES", "5", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.06", "PICK LIST - LINES ON FORM FEED", "pickListLinesOnFormFeed", "SET_OF_CODES", "5", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.07", "PRINT NON-ACTIVE ORDERS FIRST", "printNonActiveOrdersFirst", "SET_OF_CODES", "5", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "*BAXTER ATC DEVICE", "baxterAtcDevice", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "USE OLD ATC INTERFACE", "useOldAtcInterface", "SET_OF_CODES", "3", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "ATC DEVICE POINTER", "atcDevicePointer", "POINTER", "3", "3", "3.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_57_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_57_5_0(list);
    return new FileManDD.FileSchema("57.5", "WARD GROUP", "^PS(57.5,", List.copyOf(list));
  }

  private static void addFields_57_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WARD", "ward", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_57_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_57_6_0(list);
    return new FileManDD.FileSchema("57.6", "UNIT DOSE PICK LIST STATS", "^PS(57.6,", List.copyOf(list));
  }

  private static void addFields_57_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WARD", "ward", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEAM", "team", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_57_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_57_7_0(list);
    return new FileManDD.FileSchema("57.7", "MEDICATION ADMINISTERING TEAM", "^PS(57.7,", List.copyOf(list));
  }

  private static void addFields_59_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIVISION", "division", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".101", "LENGTH OF LABEL", "lengthOfLabel", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".102", "USE SUSPENSE FUNCTIONS", "useSuspenseFunctions", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".103", "DOSE DUE LINE", "doseDueLine", "SET_OF_CODES", "1", "3", "", List.of("0:NO DOSE DUE LINE", "1:IVPB'S ONLY", "2:LVP'S ONLY", "3:BOTH IVPB'S AND LVP'S"), false));
    list.add(new FileManDD.FieldSpec(".104", "LVP'S GOOD FOR HOW MANY DAYS", "lvpSGoodForHowManyDays", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".105", "EXPIRE ALL ORDERS ON SAME DAY", "expireAllOrdersOnSameDay", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".106", "*DC ORDERS ON WARD TRANSFER", "dcOrdersOnWardTransfer", "SET_OF_CODES", "1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".107", "HEADER LABEL", "headerLabel", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".108", "ACTIVITY RULER", "activityRuler", "SET_OF_CODES", "1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".109", "SHOW BED LOCATION ON LABEL", "showBedLocationOnLabel", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "*SHOW UNIT NEEDS", "showUnitNeeds", "SET_OF_CODES", "1", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".111", "HYPERAL GOOD FOR HOW MANY DAYS", "hyperalGoodForHowManyDays", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "PB'S GOOD FOR HOW MANY DAYS", "pbSGoodForHowManyDays", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "START OF COVERAGE", "startOfCoverage", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DELIVERY TIME", "deliveryTime", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PIGGYBACK WARD LIST RUN FLAG", "piggybackWardListRunFlag", "STRING", "P", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADMIXTURES WARD LIST RUN FLAG", "admixturesWardListRunFlag", "STRING", "A", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HYPERAL WARD LIST RUN FLAG", "hyperalWardListRunFlag", "STRING", "H", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "*FILLED/CHECKED BY LABEL LINE", "filledCheckedByLabelLine", "SET_OF_CODES", "1", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "TOTAL VOL. ON HYPERAL LABELS", "totalVolOnHyperalLabels", "SET_OF_CODES", "1", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "WIDTH OF LABEL", "widthOfLabel", "NUMBER", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "STOP TIME FOR ORDER", "stopTimeForOrder", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*DC ORDERS ON SERVICE TRANSFER", "dcOrdersOnServiceTransfer", "SET_OF_CODES", "1", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "LINE FEEDS BETWEEN LABELS", "lineFeedsBetweenLabels", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LABEL DEVICE", "labelDevice", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REPORT DEVICE", "reportDevice", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "END OF LABEL TEXT", "endOfLabelText", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SYRN'S GOOD FOR HOW MANY DAYS", "syrnSGoodForHowManyDays", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CHEMO'S GOOD FOR HOW MANY DAYS", "chemoSGoodForHowManyDays", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DAYS TO RETAIN IV STATS", "daysToRetainIvStats", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DC'D IV ORDERS HOURS FILTER", "dcDIvOrdersHoursFilter", "NUMBER", "6", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_59_5_0(list);
    return new FileManDD.FileSchema("59.5", "IV ROOM", "^PS(59.5,", List.copyOf(list));
  }

  private static void addFields_59_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WARD", "ward", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DAYS UNTIL STOP DATE/TIME", "daysUntilStopDateTime", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SAME STOP DATE ON ALL ORDERS", "sameStopDateOnAllOrders", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "DEFAULT START DATE CALCULATION", "defaultStartDateCalculation", "SET_OF_CODES", "0", "5", "", List.of("0:USE CLOSEST ADMIN TIME AS DEFAULT", "1:USE NEXT ADMIN TIME AS DEFAULT", "2:USE NOW AS DEFAULT"), false));
    list.add(new FileManDD.FieldSpec(".07", "TIME OF DAY THAT ORDERS STOP", "timeOfDayThatOrdersStop", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "START TIME FOR 24 HOUR MAR", "startTimeFor24HourMar", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STOP TIME FOR MAR", "stopTimeForMar", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DAYS NEW LABELS LAST", "daysNewLabelsLast", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LABEL FOR WARD STAFF", "labelForWardStaff", "SET_OF_CODES", "0", "12", "", List.of("0:NO LABELS", "1:FIRST LABEL ON ORDER ENTRY/EDIT", "2:LABEL ON ENTRY/EDIT AND VERIFICATION", "3:FIRST LABEL ON NURSE VERIFICATION"), false));
    list.add(new FileManDD.FieldSpec(".13", "*WARD LABEL PRINTER", "wardLabelPrinter", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "*PHARMACY LABEL PRINTER", "pharmacyLabelPrinter", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "LABEL ON AUTO-DISCONTINUE", "labelOnAutoDiscontinue", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "LABEL FOR PHARMACY", "labelForPharmacy", "SET_OF_CODES", "0", "16", "", List.of("0:NO LABELS", "1:FIRST LABEL ON ORDER ENTRY/EDIT", "2:LABEL ON ENTRY/EDIT AND VERIFICATION", "3:FIRST LABEL ON PHARMACIST VERIFICATION"), false));
    list.add(new FileManDD.FieldSpec(".18", "MAR HEADER LABELS", "marHeaderLabels", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "WARD LABEL PRINTER POINTER", "wardLabelPrinterPointer", "POINTER", "0", "19", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "PHARMACY LABEL PRINTER POINTER", "pharmacyLabelPrinterPointer", "POINTER", "0", "20", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "'SELF MED' IN ORDER ENTRY", "selfMedInOrderEntry", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".27", "*PRE-EXCHANGE ENVELOPES", "preExchangeEnvelopes", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "MAR ORDER SELECTION DEFAULT", "marOrderSelectionDefault", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINT PENDING ORDERS ON MAR", "printPendingOrdersOnMar", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS UNTIL STOP FOR ONE-TIME", "daysUntilStopForOneTime", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRE-EXCHANGE REPORT DEVICE", "preExchangeReportDevice", "POINTER", "0", "29", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STAT NOW MAIL GROUP", "statNowMailGroup", "POINTER", "0", "30", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRIORITIES FOR NOTIFICATION", "prioritiesForNotification", "SET_OF_CODES", "0", "32", "", List.of("S:STAT", "SA:STAT/ASAP", "SAN:STAT/ASAP/NOW", "A:ASAP", "AN:ASAP/NOW", "N:NOW", "SN:STAT/NOW"), false));
    list.add(new FileManDD.FieldSpec("7", "HOURS OF RECENTLY DC/EXPIRED", "hoursOfRecentlyDcExpired", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DEFAULT 0 ON PADE PRE-EXCHANGE", "default0OnPadePreExchange", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_59_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_59_6_0(list);
    return new FileManDD.FileSchema("59.6", "INPATIENT WARD PARAMETERS", "^PS(59.6,", List.copyOf(list));
  }

  private static void addFields_59_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "NDF VERSION", "ndfVersion", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "LAST DRUG CONVERTED", "lastDrugConverted", "POINTER", "10", "4", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "V4 CONVERSION COMPLETED", "v4ConversionCompleted", "SET_OF_CODES", "10", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "RESTART NUMBER", "restartNumber", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CONVERSION REMATCH OPTION DONE", "conversionRematchOptionDone", "SET_OF_CODES", "10", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "PMIS PRINTER", "pmisPrinter", "POINTER", "10", "6", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PMIS LANGUAGE", "pmisLanguage", "SET_OF_CODES", "10", "7", "", List.of("1:English", "2:Spanish"), false));
    list.add(new FileManDD.FieldSpec("15", "PMIS SECTION DELETE", "pmisSectionDelete", "STRING", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "WARNING LABEL SOURCE", "warningLabelSource", "SET_OF_CODES", "10", "9", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("16.1", "CMOP WARNING LABEL SOURCE", "cmopWarningLabelSource", "SET_OF_CODES", "10", "10", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("16.2", "OPAI WARNING LABEL SOURCE", "opaiWarningLabelSource", "SET_OF_CODES", "10", "11", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("17", "PPS-N ACCOUNT TYPE", "ppsNAccountType", "SET_OF_CODES", "10", "12", "", List.of("P:PRODUCTION", "Q:NATIONAL TEST SQA", "S:PRODUCT SUPPORT", "T:TEST ACCOUNT", "N:QA NDFMS"), true));
    list.add(new FileManDD.FieldSpec("20.01", "IV STATS/200 CONVERSION STATUS", "ivStats200ConversionStatus", "SET_OF_CODES", "20", "10", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 50.8", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("20.1", "VERSION NUMBER LAST INITS RUN", "versionNumberLastInitsRun", "NUMBER", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.11", "NEW PERSON CONVERSION DATE", "newPersonConversionDate", "DATE_FM", "20", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.12", "PRIMARY DRUG CONVERSION DATE", "primaryDrugConversionDate", "DATE_FM", "20", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.13", "DATE V4 PRE-PACKET INSTALLED", "dateV4PrePacketInstalled", "DATE_FM", "20", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.14", "LAST N-V ORDER CONVERTED TO V4", "lastNVOrderConvertedToV4", "POINTER", "20", "14", "53.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.15", "DATE NON-VERIFIED CONVERTED", "dateNonVerifiedConverted", "DATE_FM", "20", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.16", "ORDERABLE ITEM CONVERSION DATE", "orderableItemConversionDate", "DATE_FM", "20", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "DATE INITS LAST RUN", "dateInitsLastRun", "DATE_FM", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "USER TO LAST RUN INITS", "userToLastRunInits", "POINTER", "20", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "SITE FOR BACKGROUND JOB", "siteForBackgroundJob", "POINTER", "20", "4", "59.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.401", "UD STATS/200 CONVERSION MARKER", "udStats200ConversionMarker", "DATE_FM", "20.4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.402", "IV STATS/200 CONVERSION STATUS", "ivStats200ConversionStatus2", "SET_OF_CODES", "20.4", "2", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 50.8", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("20.403", "NEW PERSON CONVERSION DATE", "newPersonConversionDate2", "DATE_FM", "20.4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.404", "LAST N-V ORDER CONVERTED TO V4", "lastNVOrderConvertedToV42", "POINTER", "20.4", "4", "53.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.405", "DATE NON-VERIFIED CONVERTED", "dateNonVerifiedConverted2", "DATE_FM", "20.4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.406", "LAST PAT CONVERTED FOR VER 4", "lastPatConvertedForVer4", "NUMBER", "20.4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.407", "LAST PICK LIST TO PD MARKER", "lastPickListToPdMarker", "NUMBER", "20.4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.408", "DATE PICK LISTS CONVERT TO PD", "datePickListsConvertToPd", "DATE_FM", "20.4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.409", "ORDER SET CONVERSION MARKER", "orderSetConversionMarker", "STRING", "20.4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.41", "ORDER SET CONVERSION DATE", "orderSetConversionDate", "DATE_FM", "20.4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.411", "DATE UD STATS FILE CONVERTED", "dateUdStatsFileConverted", "DATE_FM", "20.4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "DATE ATC DATA CONVERTED", "dateAtcDataConverted", "DATE_FM", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.6", "DEFAULT WARD", "defaultWard", "POINTER", "20", "6", "59.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.8", "LAST PATIENT CONVERTED TO V4", "lastPatientConvertedToV4", "POINTER", "20", "8", "55", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.9", "UD STATS/200 CONVERSION STATUS", "udStats200ConversionStatus", "SET_OF_CODES", "20", "9", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 57.6", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("21", "NON-FORMULARY MESSAGE", "nonFormularyMessage", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "WARD ACTIONS", "wardActions", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "D/C ON SERVICE TRANSFER", "dCOnServiceTransfer", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "INPATIENT ORDER NUMBER", "inpatientOrderNumber", "NUMBER", "25", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "DATE 5.0 UD VER CONV FINISHED", "date50UdVerConvFinished", "DATE_FM", "20.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "DATE 5.0 CONVERSION COMPLETED", "date50ConversionCompleted", "DATE_FM", "20.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.3", "DATE 5.0 PICK LIST CONV FINISH", "date50PickListConvFinish", "DATE_FM", "20.5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "DATE 5.0 ORDER SET CONV FINISH", "date50OrderSetConvFinish", "DATE_FM", "20.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRINT 6 BLOCKS FOR THE PRN MAR", "print6BlocksForThePrnMar", "SET_OF_CODES", "26", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.2", "ATC SORT PARAMETER", "atcSortParameter", "SET_OF_CODES", "26", "2", "", List.of("0:ATC MNEMONIC", "1:ADMIN TIME"), false));
    list.add(new FileManDD.FieldSpec("26.3", "PRINT DIET ABBR LABEL ON MAR", "printDietAbbrLabelOnMar", "SET_OF_CODES", "26", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.4", "MAR SORT", "marSort", "SET_OF_CODES", "26", "4", "", List.of("0:Sort by order's Schedule Type and then Medication Names.", "1:Sort by order's Medication Names."), false));
    list.add(new FileManDD.FieldSpec("26.5", "CALC UNITS NEEDED PRN ORDERS", "calcUnitsNeededPrnOrders", "SET_OF_CODES", "26", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.6", "DAYS UNTIL STOP FOR ONE-TIME", "daysUntilStopForOneTime", "NUMBER", "26", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.7", "ROUND ATC PICK LIST UNITS", "roundAtcPickListUnits", "SET_OF_CODES", "26", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26.8", "HOURS OF RECENTLY DC/EXPIRED", "hoursOfRecentlyDcExpired", "NUMBER", "26", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PRIORITIES FOR PENDING NOTIFY", "prioritiesForPendingNotify", "SET_OF_CODES", "27", "1", "", List.of("S:STAT", "SA:STAT/ASAP", "SAN:STAT/ASAP/NOW", "A:ASAP", "AN:ASAP/NOW", "N:NOW", "SN:STAT/NOW"), false));
    list.add(new FileManDD.FieldSpec("27.1", "PRIORITIES FOR ACTIVE NOTIFY", "prioritiesForActiveNotify", "SET_OF_CODES", "27", "2", "", List.of("S:STAT", "SA:STAT/ASAP", "SAN:STAT/ASAP/NOW", "A:ASAP", "AN:ASAP/NOW", "N:NOW", "SN:STAT/NOW"), false));
    list.add(new FileManDD.FieldSpec("30.1", "DATE IV ORDERS CONVERTED", "dateIvOrdersConverted", "DATE_FM", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "LAST PATIENT CONVERTED (IV)", "lastPatientConvertedIv", "POINTER", "30", "2", "55", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DAYS TO RETAIN IV STATISTICS", "daysToRetainIvStatistics", "NUMBER", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "IV IDENTIFIER", "ivIdentifier", "STRING", "31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "EXPIRED IV TIME LIMIT", "expiredIvTimeLimit", "NUMBER", "31", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DEFAULT OUTPATIENT SITE", "defaultOutpatientSite", "POINTER", "40", "1", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.1", "ADMISSION CANCEL OF RXS", "admissionCancelOfRxs", "SET_OF_CODES", "40.1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.11", "INTERDIVISIONAL PROCESSING", "interdivisionalProcessing", "SET_OF_CODES", "40.1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.12", "DIVISION PROMPT ASKED", "divisionPromptAsked", "SET_OF_CODES", "40.1", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.13", "REFILL/RENEW DIVISION", "refillRenewDivision", "POINTER", "40.1", "4", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.14", "DAYS PRINTED RX STAYS IN 52.5", "daysPrintedRxStaysIn525", "NUMBER", "40.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.15", "POLYPHARMACY W/ACTION PROFILE", "polypharmacyWActionProfile", "SET_OF_CODES", "40.1", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.16", "AUTOMATE CPRS REFILL", "automateCprsRefill", "SET_OF_CODES", "40.1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.19", "EXEMPT WARD FROM AUTOCANCEL", "exemptWardFromAutocancel", "MULTIPLE", "40.19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.2", "USE OF ANOTHER LANGUAGE", "useOfAnotherLanguage", "SET_OF_CODES", "40.2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.21", "SECONDS", "seconds", "STRING", "40.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.22", "MINUTES", "minutes", "STRING", "40.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.23", "DAYS", "days", "STRING", "40.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.24", "WEEKS", "weeks", "STRING", "40.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.25", "HOURS", "hours", "STRING", "40.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.26", "MONTHS", "months", "STRING", "40.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.27", "AND", "and", "STRING", "40.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.28", "THEN", "then", "STRING", "40.2", "9", "", List.of(), false));
  }

  private static void addFields_59_7_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("40.29", "EXCEPT", "except", "STRING", "40.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.3", "ONE", "one", "STRING", "40.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.31", "TWO", "two", "STRING", "40.3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.32", "THREE", "three", "STRING", "40.3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.33", "FOUR", "four", "STRING", "40.3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.34", "FIVE", "five", "STRING", "40.3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.35", "SIX", "six", "STRING", "40.3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.36", "SEVEN", "seven", "STRING", "40.3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.37", "EIGHT", "eight", "STRING", "40.3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.38", "NINE", "nine", "STRING", "40.3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.39", "TEN", "ten", "STRING", "40.3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.4", "ONE-HALF", "oneHalf", "STRING", "40.3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.41", "ONE-FOURTH", "oneFourth", "STRING", "40.3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.42", "ONE-THIRD", "oneThird", "STRING", "40.3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.43", "TWO-THIRDS", "twoThirds", "STRING", "40.3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.44", "THREE-FOURTHS", "threeFourths", "STRING", "40.3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.45", "FOR", "forVal", "STRING", "40.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LAST RX PRE V6", "lastRxPreV6", "NUMBER", "49.99", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TOTAL RX'S PURGED TO DATE", "totalRxSPurgedToDate", "NUMBER", "40.01", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.1", "TRANSMISSION START DATE", "transmissionStartDate", "DATE_FM", "46", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.2", "TRANSMISSION END DATE", "transmissionEndDate", "DATE_FM", "46", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.3", "BATCH CONTROL ID", "batchControlId", "STRING", "46", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.4", "NUMBER OF MSH COUNT", "numberOfMshCount", "NUMBER", "46", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.5", "NUMBER OF LINES COUNT", "numberOfLinesCount", "NUMBER", "46", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "SCRIPTALK PRINT DEVICE MAPPING", "scriptalkPrintDeviceMapping", "MULTIPLE", "47", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "RX# UPPER BOUND WARNING LIMIT", "rxUpperBoundWarningLimit", "NUMBER", "48", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.95", "DATE AUTO-EXPIRE COMPLETED", "dateAutoExpireCompleted", "DATE_FM", "49.99", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.96", "DATE V7 INSTALLED", "dateV7Installed", "DATE_FM", "49.99", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.97", "LAST RX CONVERTED", "lastRxConverted", "NUMBER", "49.99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.98", "DATE OP 6 INSTALLED", "dateOp6Installed", "DATE_FM", "49.99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.981", "V7 POST BACKGROUND START", "v7PostBackgroundStart", "DATE_FM", "49.99", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("49.982", "V7 POST BACKGROUND STOP", "v7PostBackgroundStop", "DATE_FM", "49.99", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("49.99", "OUTPATIENT VERSION", "outpatientVersion", "NUMBER", "49.99", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "AR/WS AMIS UPDATE", "arWsAmisUpdate", "DATE_FM", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.01", "AR/WS VERSION", "arWsVersion", "NUMBER", "59.99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.02", "DATE INSTALLED", "dateInstalled", "DATE_FM", "59.99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.1", "BACKORDER CONVERSION", "backorderConversion", "DATE_FM", "59.99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.2", "MULTI-DIVISION CONVERSION", "multiDivisionConversion", "DATE_FM", "59.99", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.3", "WARD (for %) CONVERSION", "wardForConversion", "DATE_FM", "59.99", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.4", "RETURN REASON CONVERSION", "returnReasonConversion", "DATE_FM", "59.99", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.02", "LAST PAT CONVERTED FOR VER 4", "lastPatConvertedForVer42", "NUMBER", "60", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "*BAXTER ATC 212 DEVICE", "baxterAtc212Device", "STRING", "60", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.2", "DAYS NEW LABELS LAST", "daysNewLabelsLast", "NUMBER", "61", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.51", "PICK LIST AUTO-PURGE", "pickListAutoPurge", "NUMBER", "63.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.52", "DATE/TIME AUTO-PURGE EDITED", "dateTimeAutoPurgeEdited", "DATE_FM", "63.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.53", "USER LAST EDITING AUTO-PURGE", "userLastEditingAutoPurge", "POINTER", "63.5", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.54", "DATE PICK LIST LAST FILED AWAY", "datePickListLastFiledAway", "DATE_FM", "63.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "PARAM FILE CONVERSION STATUS", "paramFileConversionStatus", "SET_OF_CODES", "20.4", "12", "", List.of("0:NOT YET STARTED", "1:MOVING DATA TO TMP", "2:MOVING DATA BACK TO 53.45.", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("65", "PICK LIST CONVERSION DATE", "pickListConversionDate", "DATE_FM", "20.4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "V4.5 PICK LIST CONVERT MARKER", "v45PickListConvertMarker", "NUMBER", "20.4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "V4.5 PICK LIST CONVERT STATUS", "v45PickListConvertStatus", "SET_OF_CODES", "20.4", "15", "", List.of("1:MOVING DATA TO XTMP", "2:MOVING DATA FROM XTMP TO PS(53.5"), false));
    list.add(new FileManDD.FieldSpec("70", "LAST DRUG LINKED", "lastDrugLinked", "POINTER", "70", "1", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.1", "LAST DRUG LINKER", "lastDrugLinker", "POINTER", "70", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.2", "LAST DRUG LINK DATE", "lastDrugLinkDate", "DATE_FM", "70", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DATE V2 CS/DA CONVERSION", "dateV2CsDaConversion", "DATE_FM", "70", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "INPATIENT DISPENSING UPDATE?", "inpatientDispensingUpdate", "SET_OF_CODES", "70", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "PSS VERSION", "pssVersion", "NUMBER", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "ORDERABLE ITEM STATUS TRACKER", "orderableItemStatusTracker", "SET_OF_CODES", "80", "2", "", List.of("1:AUTO CREATE STARTED", "2:AUTO CREATE FINISHED", "3:MANUAL CREATE DONE", "0:AUTO CREATE NEVER STARTED", "4:SEND MASTER FILE UPDATE TO OERR"), false));
    list.add(new FileManDD.FieldSpec("82", "DOSING ACTIVITY DATE AND TIME", "dosingActivityDateAndTime", "MULTIPLE", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PSU PBM JOB", "psuPbmJob", "DATE_FM", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.01", "PBM AR/WS AOU MAPPINGS", "pbmArWsAouMappings", "MULTIPLE", "90.01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.02", "PBM CS NAOU MAPPINGS", "pbmCsNaouMappings", "MULTIPLE", "90.02", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.03", "PBM DA PHARM LOC MAPPINGS", "pbmDaPharmLocMappings", "MULTIPLE", "90.03", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "DOSE CONVERSION STATUS TRACKER", "doseConversionStatusTracker", "SET_OF_CODES", "80", "3", "", List.of("0:CONVERSION NEVER RUN", "1:CONVERSION QUEUED", "2:CONVERSION STARTED", "3:CONVERSION COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("92", "DOSE CONVERSION START", "doseConversionStart", "DATE_FM", "80", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "DOSE CONVERSION STOP", "doseConversionStop", "DATE_FM", "80", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "DOSE CONVERSION RUN BY", "doseConversionRunBy", "POINTER", "80", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "DOSING ON/OFF", "dosingOnOff", "SET_OF_CODES", "81", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("96", "COPY INDICATION TO SIG", "copyIndicationToSig", "SET_OF_CODES", "81", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "FDA MED GUIDE SERVER URL", "fdaMedGuideServerUrl", "STRING", "FDA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "101", "1", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec("102", "PHARMACY OPERATING MODE", "pharmacyOperatingMode", "SET_OF_CODES", "0", "2", "", List.of("MBM:MEDS BY MAIL", "VAMC:VA MEDICAL CENTER"), false));
    list.add(new FileManDD.FieldSpec("103", "VA PHARMACOGENOMICS URL", "vaPharmacogenomicsUrl", "STRING", "PGX", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(153);
    addFields_59_7_0(list);
    addFields_59_7_1(list);
    return new FileManDD.FileSchema("59.7", "PHARMACY SYSTEM", "^PS(59.7,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String genericName,
      String vaClassification,
      String deaSpecialHdlg,
      Double maximumDosePerDay,
      String standardSig,
      String fsn,
      String warningLabel,
      String localNonFormulary,
      String message,
      String visnNonFormulary,
      Double number,
      String pharmacyOrderableItem,
      String newWarningLabelList,
      String genderSpecificLblsOnAllRx,
      Double reorderLevel,
      String orderUnit,
      Double pricePerOrderUnit,
      Double normalAmountToOrder,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "50",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("WARN", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("WARN", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "4")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (genericName != null && !genericName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, genericName);
      if (vaClassification != null && !vaClassification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, vaClassification);
      if (deaSpecialHdlg != null && !deaSpecialHdlg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, deaSpecialHdlg);
      if (maximumDosePerDay != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(maximumDosePerDay));
      if (standardSig != null && !standardSig.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, standardSig);
      if (fsn != null && !fsn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, fsn);
      if (warningLabel != null && !warningLabel.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, warningLabel);
      if (localNonFormulary != null && !localNonFormulary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, localNonFormulary);
      if (message != null && !message.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, message);
      if (visnNonFormulary != null && !visnNonFormulary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, visnNonFormulary);
      if (pharmacyOrderableItem != null && !pharmacyOrderableItem.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, pharmacyOrderableItem);
      if (newWarningLabelList != null && !newWarningLabelList.isEmpty()) byNode.computeIfAbsent("WARN", k -> new LinkedHashMap<>()).put(1, newWarningLabelList);
      if (genderSpecificLblsOnAllRx != null && !genderSpecificLblsOnAllRx.isEmpty()) byNode.computeIfAbsent("WARN", k -> new LinkedHashMap<>()).put(2, genderSpecificLblsOnAllRx);
      if (reorderLevel != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(1, String.valueOf(reorderLevel));
      if (orderUnit != null && !orderUnit.isEmpty()) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(2, orderUnit);
      if (pricePerOrderUnit != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(3, String.valueOf(pricePerOrderUnit));
      if (normalAmountToOrder != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(4, String.valueOf(normalAmountToOrder));
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

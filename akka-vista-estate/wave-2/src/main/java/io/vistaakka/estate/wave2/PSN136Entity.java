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
 *   Prefix: PSN | Name: NATIONAL DRUG FILE | ^DIC(9.4) IEN: 136 | Wave: 2
 *   Owned FileMan Files: 16 (16 with live ^DD schemas, 387 total ^DD fields) | Primary File: #50.67 (^PSNDF(50.67,)
 *   Mapped RPCs: 1 | MUMPS Routines: 140
 */
@Component(id = "vista-psn-136")
public class PSN136Entity extends EventSourcedEntity<PSN136Entity.State, PSN136Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("50:^PSDRUG(", "50.416:^PS(50.416,", "50.6:^PSNDF(50.6,", "50.605:^PS(50.605,", "50.606:^PS(50.606,", "50.607:^PS(50.607,", "50.608:^PS(50.608,", "50.609:^PS(50.609,", "50.612:^PSNTRAN(", "50.64:^PSNDF(50.64,", "50.67:^PSNDF(50.67,", "50.68:^PSNDF(50.68,", "51.2:^PS(51.2,", "55.95:^PS(55.95,", "56:^PS(56,", "59.7:^PS(59.7,");
  public static final List<String> MAPPED_RPCS = List.of("PSN FDA MED GUIDE PRINT QUEUE");
  public static final String PRIMARY_FILE_NUM = "50.67";
  public static final int DD_FILES_TYPED = 16;
  public static final int DD_FIELDS_TYPED = 387;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50", buildSchema_50());
    map.put("50.416", buildSchema_50_416());
    map.put("50.6", buildSchema_50_6());
    map.put("50.605", buildSchema_50_605());
    map.put("50.606", buildSchema_50_606());
    map.put("50.607", buildSchema_50_607());
    map.put("50.608", buildSchema_50_608());
    map.put("50.609", buildSchema_50_609());
    map.put("50.612", buildSchema_50_612());
    map.put("50.64", buildSchema_50_64());
    map.put("50.67", buildSchema_50_67());
    map.put("50.68", buildSchema_50_68());
    map.put("51.2", buildSchema_51_2());
    map.put("55.95", buildSchema_55_95());
    map.put("56", buildSchema_56());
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

  private static void addFields_50_416_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DRUG IDENTIFIER", "drugIdentifier", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY INGREDIENT", "primaryIngredient", "POINTER", "0", "2", "50.416", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CODING SYSTEM", "codingSystem", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PGX ELIGIBLE", "pgxEligible", "SET_OF_CODES", "PGX", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("6", "PGX SUPPRESSED", "pgxSuppressed", "SET_OF_CODES", "PGX", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_416() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_50_416_0(list);
    return new FileManDD.FileSchema("50.416", "DRUG INGREDIENTS", "^PS(50.416,", List.copyOf(list));
  }

  private static void addFields_50_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODING SYSTEM", "codingSystem", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_50_6_0(list);
    return new FileManDD.FileSchema("50.6", "VA GENERIC", "^PSNDF(50.6,", List.copyOf(list));
  }

  private static void addFields_50_605_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASSIFICATION", "classification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT CLASS", "parentClass", "POINTER", "0", "3", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("0:MAJOR", "1:MINOR", "2:SUB-CLASS"), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODING SYSTEM", "codingSystem", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_605() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_50_605_0(list);
    return new FileManDD.FileSchema("50.605", "VA DRUG CLASS", "^PS(50.605,", List.copyOf(list));
  }

  private static void addFields_50_606_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MED ROUTE FOR DOSAGE FORM", "medRouteForDosageForm", "MULTIPLE", "MR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VERB", "verb", "STRING", "MISC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "OTHER LANGUAGE VERB", "otherLanguageVerb", "STRING", "MISC1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PREPOSITION", "preposition", "STRING", "MISC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "OTHER LANGUAGE PREPOSITION", "otherLanguagePreposition", "STRING", "MISC1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NOUN", "noun", "MULTIPLE", "NOUN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "UNITS", "units", "MULTIPLE", "UNIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DISPENSE UNITS PER DOSE", "dispenseUnitsPerDose", "MULTIPLE", "DUPD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CONJUNCTION", "conjunction", "STRING", "MISC", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EXCLUDE FROM DOSAGE CHECKS", "excludeFromDosageChecks", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("90", "MASTER DOSAGE FORM", "masterDosageForm", "POINTER", "MASTER", "1", "50.60699", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_606() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_50_606_0(list);
    return new FileManDD.FileSchema("50.606", "DOSAGE FORM", "^PS(50.606,", List.copyOf(list));
  }

  private static void addFields_50_607_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_607() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_607_0(list);
    return new FileManDD.FileSchema("50.607", "DRUG UNITS", "^PS(50.607,", List.copyOf(list));
  }

  private static void addFields_50_608_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_608() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_608_0(list);
    return new FileManDD.FileSchema("50.608", "PACKAGE TYPE", "^PS(50.608,", List.copyOf(list));
  }

  private static void addFields_50_609_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_609() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_609_0(list);
    return new FileManDD.FileSchema("50.609", "PACKAGE SIZE", "^PS(50.609,", List.copyOf(list));
  }

  private static void addFields_50_612_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "PSDRUG DA", "psdrugDa", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PSNDF DA", "psndfDa", "POINTER", "0", "1", "50.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VA PRODUCT NAME DA", "vaProductNameDa", "POINTER", "0", "2", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VA CLASS", "vaClass", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PACKAGE SIZE PTR", "packageSizePtr", "POINTER", "0", "5", "50.609", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PACKAGE TYPE PTR", "packageTypePtr", "POINTER", "0", "7", "50.608", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DUZ #", "duz", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VERIFY FLAG", "verifyFlag", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DUZ OF VERIFIER", "duzOfVerifier", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "END", "end", "NUMBER", "END", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LAST UNMATCHED DRUG CLASSED", "lastUnmatchedDrugClassed", "STRING", "END", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LAST SUPPLY ITEM RE-CLASSED", "lastSupplyItemReClassed", "STRING", "END", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_612() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_50_612_0(list);
    return new FileManDD.FileSchema("50.612", "NATIONAL DRUG TRANSLATION", "^PSNTRAN(", List.copyOf(list));
  }

  private static void addFields_50_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_64_0(list);
    return new FileManDD.FileSchema("50.64", "VA DISPENSE UNIT", "^PSNDF(50.64,", List.copyOf(list));
  }

  private static void addFields_50_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NDC", "ndc", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "UPN", "upn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MANUFACTURER", "manufacturer", "POINTER", "0", "4", "55.95", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRADE NAME", "tradeName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA PRODUCT NAME", "vaProductName", "POINTER", "0", "6", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ROUTE OF ADMINISTRATION", "routeOfAdministration", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PACKAGE SIZE", "packageSize", "POINTER", "0", "8", "50.609", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PACKAGE TYPE", "packageType", "POINTER", "0", "9", "50.608", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OTX/RX INDICATOR", "otxRxIndicator", "SET_OF_CODES", "0", "10", "", List.of("O:Over the counter", "R:Prescription"), false));
    list.add(new FileManDD.FieldSpec("11", "PREVIOUS NDC", "previousNdc", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PREVIOUS UPN", "previousUpn", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_50_67_0(list);
    return new FileManDD.FileSchema("50.67", "NDC/UPN", "^PSNDF(50.67,", List.copyOf(list));
  }

  private static void addFields_50_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "VA GENERIC NAME", "vaGenericName", "POINTER", "0", "2", "50.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DOSAGE FORM", "dosageForm", "POINTER", "0", "3", "50.606", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STRENGTH", "strength", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNITS", "units", "POINTER", "0", "5", "50.607", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NATIONAL FORMULARY NAME", "nationalFormularyName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA PRINT NAME", "vaPrintName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VA PRODUCT IDENTIFIER", "vaProductIdentifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TRANSMIT TO CMOP", "transmitToCmop", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "VA DISPENSE UNIT", "vaDispenseUnit", "POINTER", "1", "4", "50.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "GCNSEQNO", "gcnseqno", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PREVIOUS GCNSEQNO", "previousGcnseqno", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NDC LINK TO GCNSEQNO", "ndcLinkToGcnseqno", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ACTIVE INGREDIENTS", "activeIngredients", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRIMARY VA DRUG CLASS", "primaryVaDrugClass", "POINTER", "3", "1", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SECONDARY VA DRUG CLASS", "secondaryVaDrugClass", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NATIONAL FORMULARY INDICATOR", "nationalFormularyIndicator", "SET_OF_CODES", "5", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "NATIONAL FORMULARY RESTRICTION", "nationalFormularyRestriction", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CS FEDERAL SCHEDULE", "csFederalSchedule", "SET_OF_CODES", "7", "1", "", List.of("0:Unscheduled", "1:Schedule I", "2:Schedule II", "2n:Schedule II Non-Narcotics", "3:Schedule III", "3n:Schedule III Non-Narcotics", "4:Schedule IV", "5:Schedule V"), false));
    list.add(new FileManDD.FieldSpec("20", "SINGLE/MULTI SOURCE PRODUCT", "singleMultiSourceProduct", "SET_OF_CODES", "7", "2", "", List.of("M:Multisource", "S:Single source"), false));
    list.add(new FileManDD.FieldSpec("21", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "EXCLUDE DRG-DRG INTERACTION CK", "excludeDrgDrgInteractionCk", "SET_OF_CODES", "8", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("25", "MAX SINGLE DOSE", "maxSingleDose", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "MIN SINGLE DOSE", "minSingleDose", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MAX DAILY DOSE", "maxDailyDose", "NUMBER", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MIN DAILY DOSE", "minDailyDose", "NUMBER", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "MAX CUMULATIVE DOSE", "maxCumulativeDose", "NUMBER", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DSS NUMBER", "dssNumber", "NUMBER", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OVERRIDE DF DOSE CHK EXCLUSION", "overrideDfDoseChkExclusion", "SET_OF_CODES", "9", "1", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("32", "MAXIMUM DAYS SUPPLY", "maximumDaysSupply", "NUMBER", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CREATE DEFAULT POSSIBLE DOSAGE", "createDefaultPossibleDosage", "SET_OF_CODES", "DOS", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "POSSIBLE DOSAGES TO CREATE", "possibleDosagesToCreate", "SET_OF_CODES", "DOS", "2", "", List.of("N:No Possible Dosages", "O:1x Possible Dosage", "B:1x and 2x Possible Dosages"), false));
    list.add(new FileManDD.FieldSpec("42", "PACKAGE", "packageVal", "SET_OF_CODES", "DOS", "3", "", List.of("I:Inpatient", "O:Outpatient", "IO:Both Inpatient and Outpatient"), false));
    list.add(new FileManDD.FieldSpec("43", "CODING SYSTEM", "codingSystem", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "COPAY TIER", "copayTier", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PGX ELIGIBLE", "pgxEligible", "SET_OF_CODES", "PGX", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("47", "PGX SUPPRESSED", "pgxSuppressed", "SET_OF_CODES", "PGX", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "FDA MED GUIDE", "fdaMedGuide", "STRING", "MG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "HAZARDOUS TO HANDLE", "hazardousToHandle", "SET_OF_CODES", "HAZTOHAN", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("102", "HAZARDOUS TO DISPOSE", "hazardousToDispose", "SET_OF_CODES", "HAZTODIS", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("103", "PRIMARY EPA CODE", "primaryEpaCode", "STRING", "HAZTODIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "WASTE SORT CODE", "wasteSortCode", "STRING", "HAZTODIS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "DOT SHIPPING CODE", "dotShippingCode", "WORD_PROCESSING", "HAZTODIS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "CLINICAL EFFECTS OF DRUG", "clinicalEffectsOfDrug", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "FORMULARY DESIGNATOR", "formularyDesignator", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "FORMULARY DESIGNATOR TEXT", "formularyDesignatorText", "WORD_PROCESSING", "5.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2000", "SERVICE CODE", "serviceCode", "NUMBER", "PFS", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(50);
    addFields_50_68_0(list);
    return new FileManDD.FileSchema("50.68", "VA PRODUCT", "^PSNDF(50.68,", List.copyOf(list));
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

  private static void addFields_55_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NDC IDENTIFIER", "ndcIdentifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_55_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_55_95_0(list);
    return new FileManDD.FileSchema("55.95", "DRUG MANUFACTURER", "^PS(55.95,", List.copyOf(list));
  }

  private static void addFields_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INGREDIENT 1", "ingredient1", "POINTER", "0", "2", "50.416", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INGREDIENT 2", "ingredient2", "POINTER", "0", "3", "50.416", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SEVERITY", "severity", "SET_OF_CODES", "0", "4", "", List.of("1:CRITICAL", "2:SIGNIFICANT"), true));
    list.add(new FileManDD.FieldSpec("4", "NATIONALLY ENTERED", "nationallyEntered", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "TOTAL INDEXES", "totalIndexes", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCALLY EDITED", "locallyEdited", "SET_OF_CODES", "L", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_56_0(list);
    return new FileManDD.FileSchema("56", "DRUG INTERACTION", "^PS(56,", List.copyOf(list));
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(50.67) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double sequenceNumber,
      String ndc,
      String upn,
      String manufacturer,
      String tradeName,
      String vaProductName,
      String inactivationDate,
      String packageSize,
      String packageType,
      String otxRxIndicator,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "50.67",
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
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (sequenceNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(sequenceNumber));
      if (ndc != null && !ndc.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, ndc);
      if (upn != null && !upn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, upn);
      if (manufacturer != null && !manufacturer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, manufacturer);
      if (tradeName != null && !tradeName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, tradeName);
      if (vaProductName != null && !vaProductName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, vaProductName);
      if (inactivationDate != null && !inactivationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, inactivationDate);
      if (packageSize != null && !packageSize.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, packageSize);
      if (packageType != null && !packageType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, packageType);
      if (otxRxIndicator != null && !otxRxIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, otxRxIndicator);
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
      return new State(id, "PSN", 136, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psn-136-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psn-136-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psn-136-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSN136Entity(EventSourcedEntityContext context) {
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

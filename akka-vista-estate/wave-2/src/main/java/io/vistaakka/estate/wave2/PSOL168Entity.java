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
 *   Prefix: PSOL | Name: PSOL | ^DIC(9.4) IEN: 168 | Wave: 2
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 373 total ^DD fields) | Primary File: #50 (^PSDRUG()
 *   Mapped RPCs: 0 | MUMPS Routines: 43
 */
@Component(id = "vista-psol-168")
public class PSOL168Entity extends EventSourcedEntity<PSOL168Entity.State, PSOL168Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("50:^PSDRUG(", "52:^PSRX(", "52.52:^PS(52.52,", "55:^PS(55,", "59:^PS(59,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "50";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 373;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50", buildSchema_50());
    map.put("52", buildSchema_52());
    map.put("52.52", buildSchema_52_52());
    map.put("55", buildSchema_55());
    map.put("59", buildSchema_59());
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

  private static void addFields_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ISSUE DATE", "issueDate", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "0", "3", "53", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLINIC", "clinic", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG", "drug", "POINTER", "0", "6", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "TRADE NAME", "tradeName", "STRING", "TN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "# OF REFILLS", "ofRefills", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SIG", "sig", "STRING", "SIG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.1", "OERR SIG", "oerrSig", "SET_OF_CODES", "SIG", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10.2", "SIG1", "sig1", "MULTIPLE", "SIG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "ORDER CONVERTED", "orderConverted", "SET_OF_CODES", "0", "19", "", List.of("1:ORDER CONVERTED", "2:EXPIRATION TO CPRS"), false));
    list.add(new FileManDD.FieldSpec("10.6", "COPIES", "copies", "NUMBER", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "MAIL/WINDOW/PARK", "mailWindowPark", "SET_OF_CODES", "0", "11", "", List.of("M:MAIL", "W:WINDOW", "P:PARK"), true));
    list.add(new FileManDD.FieldSpec("12", "REMARKS", "remarks", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADMINISTERED IN CLINIC", "administeredInClinic", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "ENTERED BY", "enteredBy", "POINTER", "0", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "UNIT PRICE OF DRUG", "unitPriceOfDrug", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DIVISION", "division", "POINTER", "2", "9", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "LOGIN DATE", "loginDate", "DATE_FM", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "FILL DATE", "fillDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PHARMACIST", "pharmacist", "POINTER", "2", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "LOT #", "lot", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DISPENSED DATE", "dispensedDate", "DATE_FM", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "EXPIRATION DATE", "expirationDate", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.1", "CANCEL DATE", "cancelDate", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "NDC", "ndc", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MANUFACTURER", "manufacturer", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DRUG EXPIRATION DATE", "drugExpirationDate", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "GENERIC PROVIDER", "genericProvider", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "RELEASED DATE/TIME", "releasedDateTime", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LABEL DATE/TIME", "labelDateTime", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "RETURNED TO STOCK", "returnedToStock", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "REPRINT", "reprint", "SET_OF_CODES", "2", "14", "", List.of("1:REPRINTED"), false));
    list.add(new FileManDD.FieldSpec("32.3", "BINGO WAIT TIME", "bingoWaitTime", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.4", "ACTIVE DUTY OVERRIDE", "activeDutyOverride", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "SEVERITY", "severity", "STRING", "DRI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AFFECTED MEDICATION", "affectedMedication", "STRING", "DRI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "DRUG ALLERGY INDICATION", "drugAllergyIndication", "SET_OF_CODES", "3", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("34.11", "DRUG ALLERGY INGREDIENTS", "drugAllergyIngredients", "MULTIPLE", "DAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "METHOD OF PICK-UP", "methodOfPickUp", "STRING", "MP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ARCHIVED", "archived", "SET_OF_CODES", "ARC", "1", "", List.of("1:ARCHIVED"), false));
    list.add(new FileManDD.FieldSpec("37", "MEDICATION ROUTES", "medicationRoutes", "MULTIPLE", "MEDR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "SCHEDULES", "schedules", "MULTIPLE", "SCH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "FINISHING PERSON", "finishingPerson", "POINTER", "OR1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.1", "FILLING PERSON", "fillingPerson", "POINTER", "OR1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.2", "CHECKING PHARMACIST", "checkingPharmacist", "POINTER", "OR1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.3", "FINISH DATE/TIME", "finishDateTime", "DATE_FM", "OR1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "PRC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.1", "PHARMACY INSTRUCTIONS", "pharmacyInstructions", "WORD_PROCESSING", "PI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.2", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "OR1", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.3", "PLACER ORDER #", "placerOrder", "NUMBER", "OR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.4", "PREVIOUS ORDER #", "previousOrder", "POINTER", "OR1", "3", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.5", "FORWARD ORDER #", "forwardOrder", "POINTER", "OR1", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTIVITY LOG", "activityLog", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "WAS THE PATIENT COUNSELED", "wasThePatientCounseled", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "WAS COUNSELING UNDERSTOOD", "wasCounselingUnderstood", "SET_OF_CODES", "PC", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45.1", "TITRATION DOSE RX", "titrationDoseRx", "POINTER", "TIT", "1", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.2", "MAINTENANCE DOSE RX", "maintenanceDoseRx", "POINTER", "TIT", "2", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.3", "TITRATION RX FLAG", "titrationRxFlag", "SET_OF_CODES", "TIT", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("52", "REFILL", "refill", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.25", "REJECT INFO", "rejectInfo", "MULTIPLE", "REJ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PARTIAL DATE", "partialDate", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RETURN TO STOCK LOG", "returnToStockLog", "MULTIPLE", "RTS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "STRING", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "RE-TRANSMIT FLAG", "reTransmitFlag", "SET_OF_CODES", "EPH", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "DATE NDC VALIDATED", "dateNdcValidated", "DATE_FM", "EPH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "NDC VALIDATED BY", "ndcValidatedBy", "POINTER", "EPH", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "BILLING ELIGIBILITY INDICATOR", "billingEligibilityIndicator", "SET_OF_CODES", "EPH", "5", "", List.of("T:TRICARE", "V:VETERAN", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY SUSPENSE HOLD DATE", "epharmacySuspenseHoldDate", "DATE_FM", "EPH", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "REMOTE FILL SITE", "remoteFillSite", "STRING", "OF", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "REMOTE PHARMACIST", "remotePharmacist", "STRING", "OF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "REMOTE PHARMACIST PHONE", "remotePharmacistPhone", "STRING", "OF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "BYPASS 3/4 DAY SUPPLY LOGIC", "bypass34DaySupplyLogic", "SET_OF_CODES", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "REMOTE FILLING PERSON", "remoteFillingPerson", "STRING", "OF", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "REMOTE CHECKING PHARMACIST", "remoteCheckingPharmacist", "STRING", "OF", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "HOLD REASON", "holdReason", "SET_OF_CODES", "H", "1", "", List.of("1:INSUFFICIENT QTY IN STOCK", "2:DRUG-DRUG INTERACTION", "4:PROVIDER TO BE CONTACTED", "6:ADVERSE DRUG REACTION", "7:BAD ADDRESS", "8:PER PATIENT REQUEST", "9:CONSULT/PRIOR APPROVAL NEEDED", "98:OTHER/TECH (NON-CLINICAL)", "99:OTHER/RPH (CLINICAL)"), true));
  }

  private static void addFields_52_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("99.1", "HOLD COMMENTS", "holdComments", "STRING", "H", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.2", "HOLD DATE", "holdDate", "DATE_FM", "H", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "STATUS", "status", "SET_OF_CODES", "STA", "1", "", List.of("0:ACTIVE", "1:NON-VERIFIED", "2:REFILL", "3:HOLD", "4:DRUG INTERACTIONS", "5:SUSPENDED", "10:DONE", "11:EXPIRED", "12:DISCONTINUED", "13:DELETED", "14:DISCONTINUED BY PROVIDER", "15:DISCONTINUED (EDIT)"), true));
    list.add(new FileManDD.FieldSpec("100.1", "DISCONTINUE TYPE", "discontinueType", "SET_OF_CODES", "7", "1", "", List.of("1:HOSPITAL ADMISSION", "2:EDITED BY PROVIDER"), false));
    list.add(new FileManDD.FieldSpec("100.2", "MAIL EXEMPTION", "mailExemption", "SET_OF_CODES", "7", "2", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR", "4:LOCAL - CERTIFIED"), false));
    list.add(new FileManDD.FieldSpec("101", "LAST DISPENSED DATE", "lastDispensedDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "NEXT POSSIBLE FILL", "nextPossibleFill", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "PRIOR FILL DATE", "priorFillDate", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.2", "PENDING NEXT POSSIBLE FILLDATE", "pendingNextPossibleFilldate", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "NEW DRUG", "newDrug", "STRING", "DRG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "VERIFYING PHARMACIST", "verifyingPharmacist", "POINTER", "2", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "COPAY TRANSACTION TYPE", "copayTransactionType", "POINTER", "IB", "1", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "IB NUMBER", "ibNumber", "POINTER", "IB", "2", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.5", "COPAY TYPE AUDIT", "copayTypeAudit", "STRING", "IB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.6", "COPAY EXCEEDING CAP", "copayExceedingCap", "POINTER", "IB", "4", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "COPAY ACTIVITY LOG", "copayActivityLog", "MULTIPLE", "COPAY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "DELETION COMMENTS", "deletionComments", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("109", "COSIGNING PHYSICIAN", "cosigningPhysician", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "TYPE OF RX", "typeOfRx", "NUMBER", "TYPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "POE RX", "poeRx", "SET_OF_CODES", "POE", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("112", "ORIGINAL QTY", "originalQty", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "MEDICATION INSTRUCTIONS", "medicationInstructions", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PATIENT INSTRUCTIONS", "patientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.1", "OTHER PATIENT INSTRUCTIONS", "otherPatientInstructions", "STRING", "INSS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "EXPANDED PATIENT INSTRUCTIONS", "expandedPatientInstructions", "WORD_PROCESSING", "INS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "IBQ", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("117", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "IBQ", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("118", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "IBQ", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "IBQ", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "IBQ", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120.01", "DDSTATUS", "ddstatus", "STRING", "DDSTA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.02", "DATE OF DEATH HISTORY", "dateOfDeathHistory", "STRING", "DDSTA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "IBQ", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "IBQ", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122.01", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "IBQ", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("123", "EXTERNAL PLACER ORDER NUMBER", "externalPlacerOrderNumber", "STRING", "EXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "EXTERNAL APPLICATION", "externalApplication", "STRING", "EXT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "PFS", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "PFSS CHARGE ID", "pfssChargeId", "NUMBER", "PFS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "LAST DISPENSED DATE HOLDER", "lastDispensedDateHolder", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "INDICATION FOR USE", "indicationForUse", "STRING", "IND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "INDICATION FOR USE FLAG", "indicationForUseFlag", "SET_OF_CODES", "IND", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("130", "OTHER INDICATION FOR USE", "otherIndicationForUse", "STRING", "IND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "TPB RX", "tpbRx", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("301", "CLOZAPINE DOSAGE (MG/DAY)", "clozapineDosageMgDay", "NUMBER", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "WBC RESULTS", "wbcResults", "NUMBER", "SAND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "DATE OF WBC TEST", "dateOfWbcTest", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "ANC RESULTS", "ancResults", "NUMBER", "SAND", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "SIGNATURE STATUS", "signatureStatus", "SET_OF_CODES", "PKI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("311", "BACKDOOR SIGNATURE STATUS", "backdoorSignatureStatus", "SET_OF_CODES", "PKI", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("312", "ERX SIGNATURE STATUS", "erxSignatureStatus", "SET_OF_CODES", "PKI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "CMOP EVENT", "cmopEvent", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "LOT/EXP", "lotExp", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("725", "NATIONAL DATA UTILITY CLEANUP", "nationalDataUtilityCleanup", "MULTIPLE", "NDUC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52311", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521011", "HOSPITAL COVERAGE", "hospitalCoverage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521012", "PARK", "park", "SET_OF_CODES", "PARK", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(137);
    addFields_52_0(list);
    addFields_52_1(list);
    return new FileManDD.FileSchema("52", "PRESCRIPTION", "^PSRX(", List.copyOf(list));
  }

  private static void addFields_52_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "0", "2", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER ENTERING", "userEntering", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "APPROVING TEAM MEMBER", "approvingTeamMember", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REASON FOR OVERRIDE", "reasonForOverride", "POINTER", "0", "5", "52.54", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SECOND APPROVING TEAM MEMBER", "secondApprovingTeamMember", "POINTER", "1", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "OVERRIDE TEAM MEMBER", "overrideTeamMember", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OVERRIDE PROVIDER", "overrideProvider", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORDER", "order", "POINTER", "0", "9", "100", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_52_52_0(list);
    return new FileManDD.FileSchema("52.52", "CLOZAPINE PRESCRIPTION OVERRIDES", "^PS(52.52,", List.copyOf(list));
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

  private static void addFields_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILING FRANK STREET ADDRESS", "mailingFrankStreetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA CODE", "areaCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PHONE NUMBER", "phoneNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAILING FRANK ZIP+4 CODE", "mailingFrankZip4Code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SITE NUMBER", "siteNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "MAILING FRANK CITY", "mailingFrankCity", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAILING FRANK STATE", "mailingFrankState", "POINTER", "0", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".081", "MAILING COMMENTS", "mailingComments", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HOLD FUNCTION?", "holdFunction", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".091", "SUSPENSE FUNCTION?", "suspenseFunction", "SET_OF_CODES", "1", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCEL DRUG IN SAME CLASS", "cancelDrugInSameClass", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".111", "REFILL INACTIVE DRUG RXS", "refillInactiveDrugRxs", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".112", "ASK METHOD OF PICKUP", "askMethodOfPickup", "SET_OF_CODES", "1", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".113", "PASS MEDS ON PROFILE", "passMedsOnProfile", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".114", "PROFILE `SORT BY' DEFAULT", "profileSortByDefault", "SET_OF_CODES", "1", "14", "", List.of("0:DATE", "1:CLASS", "2:MEDICATION"), false));
    list.add(new FileManDD.FieldSpec(".115", "COPIES ON NEW", "copiesOnNew", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".116", "DRUG CHECK FOR CLERK", "drugCheckForClerk", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".117", "FEE BASIS SUPPORT", "feeBasisSupport", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".118", "MULTI RX REQUEST FORM", "multiRxRequestForm", "SET_OF_CODES", "1", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".119", "BARCODES ON REQUEST FORMS", "barcodesOnRequestForms", "SET_OF_CODES", "1", "19", "", List.of("0:REFILL REQUEST ONLY", "1:MULTI RX REQUEST ONLY", "2:BOTH"), false));
    list.add(new FileManDD.FieldSpec(".1191", "BARCODES ON ACTION PROFILES", "barcodesOnActionProfiles", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "VERIFICATION", "verification", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".121", "DISPLAY GROUP", "displayGroup", "POINTER", "1", "20", "59.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "SCREEN PROFILES", "screenProfiles", "SET_OF_CODES", "1", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".123", "EDIT PATIENT DATA", "editPatientData", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "EDIT DRUG", "editDrug", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "RENEWING RX'S ALLOWED", "renewingRxSAllowed", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "PASS MEDS CANCEL", "passMedsCancel", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO SUSPEND", "autoSuspend", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "SHALL COMPUTER ASSIGN RX #S", "shallComputerAssignRxS", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "PROFILE WITH NEW PRESCRIPTIONS", "profileWithNewPrescriptions", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SLAVED LABEL PRINTING", "slavedLabelPrinting", "SET_OF_CODES", "1", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".51", "METHADONE PROGRAM", "methadoneProgram", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".52", "METHADONE DRUG", "methadoneDrug", "POINTER", "5", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "*SITE DEA NUMBER", "siteDeaNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*SITE (NATIONAL NAME)", "siteNationalName", "POINTER", "SAND", "2", "736", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS TO PULL SUSP LOCAL NON-CS", "daysToPullSuspLocalNonCs", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "DAYS TO PULL SUSP CMOP CS", "daysToPullSuspCmopCs", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "RECENTLY DC'D/EXPIRED DAYS", "recentlyDcDExpiredDays", "NUMBER", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "DAYS TO PULL SUSP LOCAL CS", "daysToPullSuspLocalCs", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "DAYS TO PULL SUSP CMOP NON-CS", "daysToPullSuspCmopNonCs", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NEW LABEL STOCK", "newLabelStock", "SET_OF_CODES", "1", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.2", "PROC TEL REFILLS ALL DIVISIONS", "procTelRefillsAllDivisions", "SET_OF_CODES", "RF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXTERNAL INTERFACE", "externalInterface", "SET_OF_CODES", "1", "30", "", List.of("0:INTERFACE TURNED OFF", "1:SEND ALL ORDERS AND PRINT LABEL", "2:SEND ALL ORDERS AND DON'T PRINT LABEL", "3:SEND MARKED ORDERS AND DON'T PRINT", "4:SEND MARKED ORDERS AND PRINT LABEL"), false));
    list.add(new FileManDD.FieldSpec("6", "BLANK LABEL BETWEEN PATIENTS", "blankLabelBetweenPatients", "SET_OF_CODES", "1", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "VERIFYING PHARMACIST ON LABELS", "verifyingPharmacistOnLabels", "SET_OF_CODES", "1", "32", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "CPRS ORDERING INSTITUTION", "cprsOrderingInstitution", "MULTIPLE", "INI1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ERX CLINIC", "defaultErxClinic", "POINTER", "10", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "ERX DEFAULT LOOKBACK DAYS", "erxDefaultLookbackDays", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "INI", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "NPI INSTITUTION", "npiInstitution", "POINTER", "INI", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "AUTOMATED DISPENSE", "automatedDispense", "SET_OF_CODES", "DISP", "1", "", List.of("0:Less than V2.4", "2.4:HL7 V.2.4"), false));
    list.add(new FileManDD.FieldSpec("105.1", "FILE RELEASE DATE/TIME", "fileReleaseDateTime", "SET_OF_CODES", "DISP", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("105.2", "ENABLE MASTER FILE UPDATE", "enableMasterFileUpdate", "SET_OF_CODES", "DISP", "3", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "SCRIPTALK DEVICE", "scriptalkDevice", "POINTER", "STALK", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.1", "SCRIPTALK AUTO-PRINT SETTINGS", "scriptalkAutoPrintSettings", "SET_OF_CODES", "STALK", "2", "", List.of("A:AUTO PRINT", "M:MANUAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("107.2", "SCRIPTALK PRINTER TYPE", "scriptalkPrinterType", "SET_OF_CODES", "STALK", "3", "", List.of("2:2K LABEL", "10:10K LABEL"), false));
    list.add(new FileManDD.FieldSpec("107.3", "VOID OTHER LABELS", "voidOtherLabels", "SET_OF_CODES", "STALK", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("109", "LABEL/PROFILE MONITOR MAX", "labelProfileMonitorMax", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "FDA MED GUIDE PRINT SERVER URL", "fdaMedGuidePrintServerUrl", "STRING", "FDAS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "FDA MED GUIDE PRINTER", "fdaMedGuidePrinter", "MULTIPLE", "FDA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "NARCOTICS NUMBERED DIFFERENTLY", "narcoticsNumberedDifferently", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1001", "NARCOTIC LOWER BOUND", "narcoticLowerBound", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002", "NARCOTIC UPPER BOUND", "narcoticUpperBound", "NUMBER", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002.1", "LAST NARCOTIC NUMBER ISSUED", "lastNarcoticNumberIssued", "NUMBER", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "IB SERVICE/SECTION", "ibServiceSection", "POINTER", "IB", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "NARRATIVE FOR COPAY DOCUMENT", "narrativeForCopayDocument", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1005", "NARRATIVE REFILLABLE RX", "narrativeRefillableRx", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1006", "NARRATIVE NON-REFILLABLE RX", "narrativeNonRefillableRx", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1007", "CHARGE LOCATION", "chargeLocation", "POINTER", "PFS", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1008", "NCPDP NUMBER", "ncpdpNumber", "STRING", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "PRESCRIPTION # LOWER BOUND", "prescriptionLowerBound", "NUMBER", "8", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "PRESCRIPTION # UPPER BOUND", "prescriptionUpperBound", "NUMBER", "8", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "LAST PRESCRIPTION # ISSUED", "lastPrescriptionIssued", "NUMBER", "8", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2004", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "LOGICAL LINK", "logicalLink", "POINTER", "8", "4", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "DISPENSE DNS NAME", "dispenseDnsName", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2007", "DISPENSE DNS PORT", "dispenseDnsPort", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "DISPENSING SYSTEM PRINTER", "dispensingSystemPrinter", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static void addFields_59_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2030", "PROCESS AUTO REFILLS FOR INPAT", "processAutoRefillsForInpat", "SET_OF_CODES", "RF", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2035", "PROCESS AUTO REFILLS FOR CNH", "processAutoRefillsForCnh", "SET_OF_CODES", "RF", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3001", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "9", "2", "", List.of("1:ON", "0:OFF"), false));
  }

  private static FileManDD.FileSchema buildSchema_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(83);
    addFields_59_0(list);
    addFields_59_1(list);
    return new FileManDD.FileSchema("59", "OUTPATIENT SITE", "^PS(59,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(50) fields. */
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
      return new State(id, "PSOL", 168, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psol-168-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psol-168-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psol-168-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOL168Entity(EventSourcedEntityContext context) {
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

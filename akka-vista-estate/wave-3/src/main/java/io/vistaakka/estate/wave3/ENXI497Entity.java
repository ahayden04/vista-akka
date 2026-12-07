package io.vistaakka.estate.wave3;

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
 *   Prefix: ENXI | Name: ENXI | ^DIC(9.4) IEN: 497 | Wave: 3
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 369 total ^DD fields) | Primary File: #6910.9 (^ENG(6910.9,)
 *   Mapped RPCs: 0 | MUMPS Routines: 13
 */
@Component(id = "vista-enxi-497")
public class ENXI497Entity extends EventSourcedEntity<ENXI497Entity.State, ENXI497Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6910.9:^ENG(6910.9,", "6914:^ENG(6914,", "6915.1:^ENG(6915.1,", "6915.2:^ENG(6915.2,", "6915.3:^ENG(6915.3,", "6915.4:^ENG(6915.4,", "6915.5:^ENG(6915.5,", "6915.6:^ENG(6915.6,", "6915.9:^ENG(6915.9,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6910.9";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 369;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6910.9", buildSchema_6910_9());
    map.put("6914", buildSchema_6914());
    map.put("6915.1", buildSchema_6915_1());
    map.put("6915.2", buildSchema_6915_2());
    map.put("6915.3", buildSchema_6915_3());
    map.put("6915.4", buildSchema_6915_4());
    map.put("6915.5", buildSchema_6915_5());
    map.put("6915.6", buildSchema_6915_6());
    map.put("6915.9", buildSchema_6915_9());
    return Map.copyOf(map);
  }

  private static void addFields_6910_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY DEFINITIONS", "entryDefinitions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FILE LEVEL", "fileLevel", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HIGHEST NUMBER USED", "highestNumberUsed", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6910_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_6910_9_0(list);
    return new FileManDD.FileSchema("6910.9", "ENG DJ SCREEN", "^ENG(6910.9,", List.copyOf(list));
  }

  private static void addFields_6914_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "ENTERED BY", "enteredBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MANUFACTURER", "manufacturer", "POINTER", "1", "4", "6912", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PARENT SYSTEM", "parentSystem", "POINTER", "0", "3", "6914", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MFGR. EQUIPMENT NAME", "mfgrEquipmentName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MODEL", "model", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "MODEL(C)", "modelC", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERIAL #", "serial", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "SERIAL #(C)", "serialC", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EQUIPMENT CATEGORY", "equipmentCategory", "POINTER", "1", "1", "6911", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE OF ENTRY", "typeOfEntry", "SET_OF_CODES", "0", "4", "", List.of("NX:NON-EXPENDABLE EQPT", "BSE:BUILDING SERVICE EQPT", "EXP:EXPENDABLE EQPT"), false));
    list.add(new FileManDD.FieldSpec("8", "*FEDERAL SUPPLY CLASSIFICATION", "federalSupplyClassification", "POINTER", "2", "11", "441.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LOCKOUT REQUIRED?", "lockoutRequired", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "VENDOR POINTER", "vendorPointer", "POINTER", "2", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PURCHASE ORDER #", "purchaseOrder", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TOTAL ASSET VALUE", "totalAssetValue", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "LEASE COST", "leaseCost", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACQUISITION DATE", "acquisitionDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "ACQUISITION SOURCE", "acquisitionSource", "POINTER", "2", "14", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "WARRANTY EXP. DATE", "warrantyExpDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LIFE EXPECTANCY", "lifeExpectancy", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REPLACEMENT DATE", "replacementDate", "DATE_FM", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NXRN #", "nxrn", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CATEGORY STOCK NUMBER", "categoryStockNumber", "POINTER", "2", "8", "6917", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CMR", "cmr", "POINTER", "2", "9", "6914.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "SERVICE CONTRACT", "serviceContract", "SET_OF_CODES", "7", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("19.6", "SERVICE CONTRACT COST", "serviceContractCost", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "USE STATUS", "useStatus", "SET_OF_CODES", "3", "1", "", List.of("1:IN USE", "2:OUT OF SERVICE", "3:LOANED OUT", "4:TURNED IN", "5:LOST OR STOLEN"), false));
    list.add(new FileManDD.FieldSpec("20.1", "ACQUISITION METHOD", "acquisitionMethod", "SET_OF_CODES", "3", "4", "", List.of("C:CONSTRUCTED", "G:GIFT/BEQUEST/DONATION", "L:LEASED", "M:CAPITAL LEASE", "O:OTHER", "P:PURCHASED", "R:TRANSFERRED", "T:TRADED", "X:EXCESS", "1:ON LOAN TO VAMC"), false));
    list.add(new FileManDD.FieldSpec("20.5", "TURN-IN DATE", "turnInDate", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SERVICE POINTER", "servicePointer", "POINTER", "3", "2", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DISPOSITION DATE", "dispositionDate", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PHYSICAL INVENTORY DATE", "physicalInventoryDate", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LOCATION", "location", "POINTER", "3", "5", "6928", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "PREVIOUS LOCATION", "previousLocation", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "VA PM NUMBER", "vaPmNumber", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LOCAL IDENTIFIER", "localIdentifier", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "JCAHO", "jcaho", "SET_OF_CODES", "3", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "BAR CODE LABEL DATE", "barCodeLabelDate", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.2", "ORIGINAL BAR CODE ID", "originalBarCodeId", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SECOND PREVIOUS LOCATION", "secondPreviousLocation", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.1", "THIRD PREVIOUS LOCATION", "thirdPreviousLocation", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.2", "FOURTH PREVIOUS LOCATION", "fourthPreviousLocation", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.3", "FIFTH PREVIOUS LOCATION", "fifthPreviousLocation", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RESPONSIBLE SHOP", "responsibleShop", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DISPOSITION METHOD", "dispositionMethod", "POINTER", "3", "12", "6914.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "ORIGINAL ASSET VALUE", "originalAssetValue", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DISPOSITION VALUE", "dispositionValue", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "CONTROLLED ITEM?", "controlledItem", "SET_OF_CODES", "8", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "INVESTMENT CATEGORY", "investmentCategory", "SET_OF_CODES", "8", "2", "", List.of("1:CAPITALIZED/ACCOUNTABLE", "A:NOT CAPITALIZED/ACCOUNTABLE", "0:EXPENSED/OPTIONALLY ACCOUNTABLE"), false));
    list.add(new FileManDD.FieldSpec("35", "FUND CONTROL POINT", "fundControlPoint", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "*COST CENTER", "costCenter", "POINTER", "8", "4", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "*SUBACCOUNT", "subaccount", "POINTER", "8", "5", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "STANDARD GENERAL LEDGER", "standardGeneralLedger", "POINTER", "8", "6", "6914.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "*YALD CODE", "yaldCode", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMENTS", "comments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "EQUIPMENT HISTORY", "equipmentHistory", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REPLACING (ENTRY NUMBER)", "replacingEntryNumber", "POINTER", "8", "8", "6914", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "REPLACEMENT UPDATE CODE", "replacementUpdateCode", "SET_OF_CODES", "8", "9", "", List.of("4:NOT TO BE REPLACED", "5:TO BE REPLACED UNDER ACTIVATION PROJECT", "6:ON ORDER"), false));
    list.add(new FileManDD.FieldSpec("53", "CONDITION CODE", "conditionCode", "SET_OF_CODES", "3", "16", "", List.of("1:LIKE NEW", "2:GOOD", "3:POOR"), false));
    list.add(new FileManDD.FieldSpec("60", "STATION NUMBER", "stationNumber", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "BUDGET OBJECT CODE", "budgetObjectCode", "POINTER", "9", "6", "6914.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "FUND", "fund", "POINTER", "9", "7", "6914.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ADMINISTRATION/OFFICE", "administrationOffice", "POINTER", "9", "8", "6914.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "EQUITY ACCOUNT", "equityAccount", "SET_OF_CODES", "9", "9", "", List.of("3299:MEDICAL", "3210:NON-MEDICAL", "3402:DONATED"), false));
    list.add(new FileManDD.FieldSpec("65", "DATE OF FAP CONVERSION", "dateOfFapConversion", "DATE_FM", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "REPORTED TO FAP", "reportedToFap", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SPEX", "spex", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "Y2K CATEGORY", "y2kCategory", "SET_OF_CODES", "11", "1", "", List.of("FC:FULLY COMPLIANT", "CC:CONDITIONALLY COMPLIANT", "NC:NON-COMPLIANT", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("71.5", "SOURCE OF Y2K CATEGORY", "sourceOfY2kCategory", "SET_OF_CODES", "11", "11", "", List.of("VA:VA WEB SITE", "MAN:MANUFACTURER WEB SITE OR LETTER", "LOC:LOCAL ASSESSMENT"), true));
    list.add(new FileManDD.FieldSpec("72", "ESTIMATED Y2K COMPLIANCE DATE", "estimatedY2kComplianceDate", "DATE_FM", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.1", "ACTUAL Y2K COMPLIANCE DATE", "actualY2kComplianceDate", "DATE_FM", "11", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "ESTIMATED Y2K COMPLIANCE COST", "estimatedY2kComplianceCost", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ACTUAL Y2K COMPLIANCE COST", "actualY2kComplianceCost", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "Y2K TECHNICIAN", "y2kTechnician", "POINTER", "11", "5", "6929", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "Y2K ACTION", "y2kAction", "SET_OF_CODES", "11", "6", "", List.of("RET:Retire", "REP:Replace", "USE:Use Without an Update"), false));
    list.add(new FileManDD.FieldSpec("76.1", "Y2K ESTIMATED REPLACEMENT DATE", "y2kEstimatedReplacementDate", "DATE_FM", "11", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "Y2K ASSIGNED SHOP", "y2kAssignedShop", "POINTER", "11", "7", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "Y2K COMPLIANCE WORK ORDER (POINTER)", "y2kComplianceWorkOrderPointer", "POINTER", "11", "8", "6920", List.of(), false));
  }

  private static void addFields_6914_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79", "Y2K COMPLIANCE WORK ORDER (TEXT)", "y2kComplianceWorkOrderText", "STRING", "11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "Y2K NOTES", "y2kNotes", "STRING", "11", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "Y2K FUNCTIONAL CLASSIFICATION", "y2kFunctionalClassification", "SET_OF_CODES", "9", "11", "", List.of("PC:General purpose workstation", "MED:Medical device", "FS:Facility equipment", "TEL:Telecommunications equipment"), false));
    list.add(new FileManDD.FieldSpec("82", "Y2K UTILITY SYSTEM", "y2kUtilitySystem", "POINTER", "9", "12", "6918.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "NON-SPACE FILE LOCATION", "nonSpaceFileLocation", "STRING", "NSP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.1", "NON-SPACE FILE PERSON", "nonSpaceFilePerson", "POINTER", "NSP", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.2", "NON-SPACE FILE DATE/TIME", "nonSpaceFileDateTime", "DATE_FM", "NSP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "IT REMOTE LOCATION", "itRemoteLocation", "STRING", "ITR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "IT COMMENTS", "itComments", "WORD_PROCESSING", "ITC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "REMAIN CAPITALIZED SET BY", "remainCapitalizedSetBy", "POINTER", "RC", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_6914_0(list);
    addFields_6914_1(list);
    return new FileManDD.FileSchema("6914", "EQUIPMENT INV.", "^ENG(6914,", List.copyOf(list));
  }

  private static void addFields_6915_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBMITTING STATION", "submittingStation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FA COUNTER", "faCounter", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FB COUNTER", "fbCounter", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FC COUNTER", "fcCounter", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FD COUNTER", "fdCounter", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "FR COUNTER", "frCounter", "NUMBER", "0", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_6915_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_6915_1_0(list);
    return new FileManDD.FileSchema("6915.1", "FAP DOCUMENT COUNTERS", "^ENG(6915.1,", List.copyOf(list));
  }

  private static void addFields_6915_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EQUIPMENT RECORD", "equipmentRecord", "POINTER", "0", "1", "6914", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER", "sender", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT 1 ID", "segment1Id", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE SYSTEM", "sourceSystem", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DESTINATION SYSTEM", "destinationSystem", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SUBMITTING STATION", "submittingStation", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION CLASS", "transactionClass", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION CODE", "transactionCode", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEC1 CODE", "sec1Code", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "BATCH NUMBER", "batchNumber", "STRING", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "TRANSACTION NUMBER", "transactionNumber", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TIME", "transactionTime", "STRING", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SEQUENCE TOTAL", "sequenceTotal", "STRING", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VERSION", "version", "STRING", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SEGMENT 2 ID", "segment2Id", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "SEGMENT 3 ID", "segment3Id", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "TRANS CODE", "transCode", "STRING", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "TRANS DIVISION", "transDivision", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "TRANS NUMBER", "transNumber", "STRING", "3", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "FIXED ASSET NUMBER", "fixedAssetNumber", "STRING", "3", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "FIXED ASSET TYPE", "fixedAssetType", "STRING", "3", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "FA GROUP", "faGroup", "STRING", "3", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "LOCATION", "location", "STRING", "3", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "BEG BUDGET FY", "begBudgetFy", "STRING", "3", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "FUND", "fund", "STRING", "3", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "XDIVISION", "xdivision", "STRING", "3", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "XORGANIZATION", "xorganization", "STRING", "3", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "XPROGRAM", "xprogram", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "BUDGET OBJECT CODE", "budgetObjectCode", "STRING", "3", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("34", "DESCRIPTION", "description", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ACQUISITION YEAR", "acquisitionYear", "STRING", "3", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("36", "ACQUISITION MONTH", "acquisitionMonth", "STRING", "3", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("37", "ACQUISITION DAY", "acquisitionDay", "STRING", "3", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("38", "ACQUISITION METHOD", "acquisitionMethod", "STRING", "3", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("38.1", "XAREA", "xarea", "STRING", "3", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "FUNDING SOURCE", "fundingSource", "STRING", "3", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("40", "REPLACEMENT YEAR", "replacementYear", "STRING", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "REPLACEMENT MONTH", "replacementMonth", "STRING", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "REPLACEMENT DAY", "replacementDay", "STRING", "3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "USEFUL LIFE", "usefulLife", "STRING", "3", "24", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("44", "SALVAGE VALUE", "salvageValue", "STRING", "3", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DEPRECIATION METHOD", "depreciationMethod", "STRING", "3", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "SUMMARY ASSET VALUE", "summaryAssetValue", "STRING", "3", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "COST ORGANIZATION", "costOrganization", "STRING", "3", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.1", "COST SUB ORG", "costSubOrg", "STRING", "3", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.2", "SUB ORG", "subOrg", "STRING", "3", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "SEGMENT 4 ID", "segment4Id", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SEGMENT 5 ID", "segment5Id", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SEGMENT 6 ID", "segment6Id", "STRING", "6", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51", "SEGMENT 7 ID", "segment7Id", "STRING", "7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("52", "EQUITY ACCOUNT 1", "equityAccount1", "STRING", "7", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("53", "ASSET VALUE 1", "assetValue1", "STRING", "7", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("201", "ADJUSTED ASSET VALUE", "adjustedAssetValue", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "A.V. DATE", "aVDate", "DATE_FM", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "A.V. CREATED BY", "aVCreatedBy", "POINTER", "300", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "A.V. REASON", "aVReason", "POINTER", "300", "3", "6915.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "A.V. COMMENTS", "aVComments", "WORD_PROCESSING", "301", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(60);
    addFields_6915_2_0(list);
    return new FileManDD.FileSchema("6915.2", "FA DOCUMENT LOG", "^ENG(6915.2,", List.copyOf(list));
  }

  private static void addFields_6915_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EQUIPMENT RECORD", "equipmentRecord", "POINTER", "0", "1", "6914", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER", "sender", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT 1 ID", "segment1Id", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE SYSTEM", "sourceSystem", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DESTINATION SYSTEM", "destinationSystem", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SUBMITTING STATION", "submittingStation", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION CLASS", "transactionClass", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION CODE", "transactionCode", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEC1 CODE", "sec1Code", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "BATCH NUMBER", "batchNumber", "STRING", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "TRANSACTION NUMBER", "transactionNumber", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TIME", "transactionTime", "STRING", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SEQUENCE TOTAL", "sequenceTotal", "STRING", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VERSION", "version", "STRING", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SEGMENT 2 ID", "segment2Id", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SEGMENT 3 ID", "segment3Id", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "TRANS CODE", "transCode", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TRANS DIVISION", "transDivision", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TRANS NUMBER", "transNumber", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FIXED ASSET NUMBER", "fixedAssetNumber", "STRING", "3", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "FIXED ASSET TYPE", "fixedAssetType", "STRING", "3", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "BETTERMENT NUMBER", "bettermentNumber", "STRING", "3", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "DESCRIPTION", "description", "STRING", "3", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "ACQ YR - BETTERMENT (4 digit)", "acqYrBetterment4Digit", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ACQUISITION MONTH (2 digit)", "acquisitionMonth2Digit", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ACQUISITION DAY (2 digit)", "acquisitionDay2Digit", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ACQUISITION METHOD", "acquisitionMethod", "SET_OF_CODES", "3", "12", "", List.of("C:CONSTRUCTED", "G:GIFT/BEQUEST/DONATION", "L:LEASED", "M:CAPITAL LEASE", "O:OTHER", "P:PURCHASED", "R:TRANSFERRED", "T:TRADED", "X:EXCESS"), true));
    list.add(new FileManDD.FieldSpec("29", "SEGMENT 4 ID", "segment4Id", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "UNITS", "units", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SALVAGE VALUE", "salvageValue", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUMMARY ASSET VALUE", "summaryAssetValue", "STRING", "4", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("33", "SEGMENT 5 ID", "segment5Id", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SEGMENT 6 ID", "segment6Id", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "EQUITY ACCOUNT 1", "equityAccount1", "SET_OF_CODES", "6", "2", "", List.of("3299:MEDICAL", "3210:NON-MEDICAL", "3402:DONATED"), false));
    list.add(new FileManDD.FieldSpec("36", "ASSET VALUE 1", "assetValue1", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ACQUISITION DATE", "acquisitionDate", "DATE_FM", "100", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("201", "ADJUSTED ASSET VALUE", "adjustedAssetValue", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "ADJUSTED DESCRIPTION", "adjustedDescription", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "ADJUSTED ACQUISITION DATE", "adjustedAcquisitionDate", "DATE_FM", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "ADJUSTED ACQUISITION METHOD", "adjustedAcquisitionMethod", "SET_OF_CODES", "200", "4", "", List.of("C:CONSTRUCTED", "G:GIFT/BEQUEST/DONATION", "L:LEASED", "M:LEASED/PURCHASED", "O:OTHER", "P:PURCHASED", "R:TRANSFERRED", "T:TRADED", "X:EXCESS"), false));
    list.add(new FileManDD.FieldSpec("301", "A.V. DATE", "aVDate", "DATE_FM", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "A.V. CREATED BY", "aVCreatedBy", "POINTER", "300", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "A.V. REASON", "aVReason", "POINTER", "300", "3", "6915.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "A.V. COMMENTS", "aVComments", "WORD_PROCESSING", "301", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_6915_3_0(list);
    return new FileManDD.FileSchema("6915.3", "FB DOCUMENT LOG", "^ENG(6915.3,", List.copyOf(list));
  }

  private static void addFields_6915_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EQUIPMENT RECORD", "equipmentRecord", "POINTER", "0", "1", "6914", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER", "sender", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT 1 ID", "segment1Id", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE SYSTEM", "sourceSystem", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DESTINATION SYSTEM", "destinationSystem", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SUBMITTING STATION", "submittingStation", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION CLASS", "transactionClass", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION CODE", "transactionCode", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEC1 CODE", "sec1Code", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "BATCH NUMBER", "batchNumber", "STRING", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "TRANSACTION NUMBER", "transactionNumber", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TIME", "transactionTime", "STRING", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SEQUENCE TOTAL", "sequenceTotal", "STRING", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VERSION", "version", "STRING", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SEGMENT 2 ID", "segment2Id", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "SEGMENT 3 ID", "segment3Id", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "TRANS CODE", "transCode", "STRING", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "TRANS DIVISION", "transDivision", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "TRANS NUMBER", "transNumber", "STRING", "3", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "BEG BUDGET YEAR", "begBudgetYear", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FIXED ASSET NUMBER", "fixedAssetNumber", "STRING", "3", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "FIXED ASSET TYPE", "fixedAssetType", "STRING", "3", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "BETTERMENT NUMBER", "bettermentNumber", "STRING", "3", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "FA GROUP", "faGroup", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LOCATION", "location", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DESCRIPTION", "description", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ACQUISITION YEAR", "acquisitionYear", "STRING", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ACQUISITION MONTH", "acquisitionMonth", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ACQUISITION DAY", "acquisitionDay", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ACQUISITION METHOD", "acquisitionMethod", "SET_OF_CODES", "3", "15", "", List.of("C:CONSTRUCTED", "G:GIFT/BEQUEST/DONATION", "L:LEASED", "M:CAPITAL LEASE", "O:OTHER", "P:PURCHASED", "R:TRANSFERRED", "T:TRADED", "X:EXCESS"), false));
    list.add(new FileManDD.FieldSpec("35", "SEGMENT 4 ID", "segment4Id", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "UNITS", "units", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "USEFUL LIFE", "usefulLife", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "SALVAGE VALUE", "salvageValue", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "DEPRECIATION METHOD", "depreciationMethod", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "SUMMARY ASSET VALUE", "summaryAssetValue", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SELLING PRICE", "sellingPrice", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "INCREASE-DECREASE", "increaseDecrease", "SET_OF_CODES", "4", "8", "", List.of("I:INCREASE", "D:DECREASE"), false));
    list.add(new FileManDD.FieldSpec("43", "DISPOSITION METHOD CODE", "dispositionMethodCode", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DISPOSITION YEAR", "dispositionYear", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DISPOSITION MONTH", "dispositionMonth", "STRING", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DISPOSITION DAY", "dispositionDay", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "FUNDING SOURCE", "fundingSource", "STRING", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "REPLACEMENT YEAR", "replacementYear", "STRING", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "REPLACEMENT MONTH", "replacementMonth", "STRING", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REPLACEMENT DAY", "replacementDay", "STRING", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SEGMENT 5 ID", "segment5Id", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "SEGMENT 6", "segment6", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "EQUITY ACCOUNT 1", "equityAccount1", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ASSET VALUE 1", "assetValue1", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CATEGORY STOCK NUMBER", "categoryStockNumber", "POINTER", "100", "1", "6917", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CMR", "cmr", "POINTER", "100", "2", "6914.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DISPOSITION METHOD", "dispositionMethod", "POINTER", "100", "3", "6914.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "PREVIOUS VALUE", "previousValue", "NUMBER", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "BETTERMENT POINTER", "bettermentPointer", "POINTER", "100", "5", "6915.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "ACQUISITION DATE", "acquisitionDate", "DATE_FM", "100", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "REPLACEMENT DATE", "replacementDate", "DATE_FM", "100", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "A.V. DATE", "aVDate", "DATE_FM", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "A.V. CREATED BY", "aVCreatedBy", "POINTER", "300", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "A.V. REASON", "aVReason", "POINTER", "300", "3", "6915.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "A.V. COMMENTS", "aVComments", "WORD_PROCESSING", "301", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(64);
    addFields_6915_4_0(list);
    return new FileManDD.FileSchema("6915.4", "FC DOCUMENT LOG", "^ENG(6915.4,", List.copyOf(list));
  }

  private static void addFields_6915_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EQUIPMENT RECORD", "equipmentRecord", "POINTER", "0", "1", "6914", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER", "sender", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT 1 ID", "segment1Id", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE SYSTEM", "sourceSystem", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESTINATION SYSTEM", "destinationSystem", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SUBMITTING STATION", "submittingStation", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION CLASS", "transactionClass", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION CODE", "transactionCode", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEC1 CODE", "sec1Code", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "BATCH NUMBER", "batchNumber", "STRING", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "TRANSACTION NUMBER", "transactionNumber", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TIME", "transactionTime", "STRING", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SEQUENCE TOTAL", "sequenceTotal", "STRING", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VERSION", "version", "STRING", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SEGMENT 2 ID", "segment2Id", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "SEGMENT 3 ID", "segment3Id", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TRANS CODE", "transCode", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TRANS DIVISION", "transDivision", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TRANS NUMBER", "transNumber", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BEG BUDGET YEAR", "begBudgetYear", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SEGMENT 4 ID", "segment4Id", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SEGMENT 5 ID", "segment5Id", "STRING", "5", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "FIXED ASSET NUMBER", "fixedAssetNumber", "STRING", "5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "FIXED ASSET TYPE", "fixedAssetType", "STRING", "5", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "DISPOSITION METHOD CODE", "dispositionMethodCode", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DISPOSITION YEAR", "dispositionYear", "STRING", "5", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "DISPOSITION MONTH", "dispositionMonth", "STRING", "5", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "DISPOSITION DAY", "dispositionDay", "STRING", "5", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("33", "SELLING PRICE", "sellingPrice", "STRING", "5", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("34", "DISPOSITION AUTHORITY", "dispositionAuthority", "STRING", "5", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "TURN-IN OR DISPOSITION?", "turnInOrDisposition", "SET_OF_CODES", "100", "1", "", List.of("T:TURN-IN", "D:FINAL DISPOSITION"), true));
    list.add(new FileManDD.FieldSpec("101", "ASSET VALUE", "assetValue", "NUMBER", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DISPOSITION DATE", "dispositionDate", "DATE_FM", "100", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "DISPOSITION METHOD", "dispositionMethod", "POINTER", "100", "4", "6914.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "FAIR MARKET VALUE", "fairMarketValue", "NUMBER", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "A.V. DATE", "aVDate", "DATE_FM", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "A.V. CREATED BY", "aVCreatedBy", "POINTER", "300", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "A.V. REASON", "aVReason", "POINTER", "300", "3", "6915.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "A.V. COMMENTS", "aVComments", "WORD_PROCESSING", "301", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(42);
    addFields_6915_5_0(list);
    return new FileManDD.FileSchema("6915.5", "FD DOCUMENT LOG", "^ENG(6915.5,", List.copyOf(list));
  }

  private static void addFields_6915_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EQUIPMENT RECORD", "equipmentRecord", "POINTER", "0", "1", "6914", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SENDER", "sender", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT 1 ID", "segment1Id", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE SYSTEM", "sourceSystem", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DESTINATION SYSTEM", "destinationSystem", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SUBMITTING STATION", "submittingStation", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION CLASS", "transactionClass", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION CODE", "transactionCode", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEC1 CODE", "sec1Code", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "BATCH NUMBER", "batchNumber", "STRING", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "TRANSACTION NUMBER", "transactionNumber", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TIME", "transactionTime", "STRING", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SEQUENCE TOTAL", "sequenceTotal", "STRING", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VERSION", "version", "STRING", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SEGMENT 2 ID", "segment2Id", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "SEGMENT 3 ID", "segment3Id", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "TRANS CODE", "transCode", "STRING", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "TRANS DIVISION", "transDivision", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "TRANS NUMBER", "transNumber", "STRING", "3", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "FIXED ASSET NUMBER", "fixedAssetNumber", "STRING", "3", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "FIXED ASSET TYPE", "fixedAssetType", "STRING", "3", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "NEW FA GROUP", "newFaGroup", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "BEG BUDGET FY", "begBudgetFy", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NEW FUND (TEXT)", "newFundText", "STRING", "3", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "NEW A/O (TEXT)", "newAOText", "STRING", "3", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "NEW OWNING STATION", "newOwningStation", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "NEW XPROGRAM", "newXprogram", "STRING", "3", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "NEW BOC (TEXT)", "newBocText", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "NEW LOCATION", "newLocation", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "NEW COST ORG", "newCostOrg", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "NEW SUB ORG", "newSubOrg", "STRING", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NEW SATELLITE STATION", "newSatelliteStation", "STRING", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "NEW XAREA", "newXarea", "STRING", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "NEW CATEGORY STOCK NUMBER", "newCategoryStockNumber", "POINTER", "100", "1", "6917", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NEW FUND", "newFund", "POINTER", "100", "2", "6914.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "NEW ADMINISTRATIVE/OFFICE", "newAdministrativeOffice", "POINTER", "100", "3", "6914.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "NEW FUND CONTROL POINT", "newFundControlPoint", "STRING", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NEW BOC", "newBoc", "POINTER", "100", "5", "6914.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "NEW CMR", "newCmr", "POINTER", "100", "6", "6914.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "*NEW COST CENTER", "newCostCenter", "POINTER", "100", "7", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "ASSET VALUE", "assetValue", "NUMBER", "100", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "A.V. DATE", "aVDate", "DATE_FM", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "A.V. CREATED BY", "aVCreatedBy", "POINTER", "300", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "A.V. REASON", "aVReason", "POINTER", "300", "3", "6915.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "A.V. COMMENTS", "aVComments", "WORD_PROCESSING", "301", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_6915_6_0(list);
    return new FileManDD.FileSchema("6915.6", "FR DOCUMENT LOG", "^ENG(6915.6,", List.copyOf(list));
  }

  private static void addFields_6915_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NUMBER", "stationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FUND", "fund", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6915_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_6915_9_0(list);
    return new FileManDD.FileSchema("6915.9", "FAP BALANCES", "^ENG(6915.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6910.9) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double maxline,
      String previous,
      String security,
      String rightlinked,
      Double ddNumber,
      String description,
      Double fileLevel,
      Double highestNumberUsed,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6910.9",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (maxline != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(maxline));
      if (previous != null && !previous.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, previous);
      if (security != null && !security.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, security);
      if (rightlinked != null && !rightlinked.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, rightlinked);
      if (ddNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(ddNumber));
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, description);
      if (fileLevel != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(fileLevel));
      if (highestNumberUsed != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(highestNumberUsed));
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
      return new State(id, "ENXI", 497, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enxi-497-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enxi-497-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enxi-497-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENXI497Entity(EventSourcedEntityContext context) {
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

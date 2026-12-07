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
 *   Prefix: ENXG | Name: ENXG | ^DIC(9.4) IEN: 478 | Wave: 1
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 153 total ^DD fields) | Primary File: #6914.1 (^ENG(6914.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-enxg-478")
public class ENXG478Entity extends EventSourcedEntity<ENXG478Entity.State, ENXG478Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6910:^DIC(6910,", "6910.9:^ENG(6910.9,", "6914:^ENG(6914,", "6914.1:^ENG(6914.1,", "6914.3:^ENG(6914.3,", "6914.4:^ENG(6914.4,", "6914.6:^ENG(6914.6,", "6914.7:^ENG(6914.7,", "6914.8:^ENG(6914.8,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6914.1";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 153;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6910", buildSchema_6910());
    map.put("6910.9", buildSchema_6910_9());
    map.put("6914", buildSchema_6914());
    map.put("6914.1", buildSchema_6914_1());
    map.put("6914.3", buildSchema_6914_3());
    map.put("6914.4", buildSchema_6914_4());
    map.put("6914.6", buildSchema_6914_6());
    map.put("6914.7", buildSchema_6914_7());
    map.put("6914.8", buildSchema_6914_8());
    return Map.copyOf(map);
  }

  private static void addFields_6910_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NAME", "stationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF 2237 FORM", "typeOf2237Form", "SET_OF_CODES", "0", "3", "", List.of("O:OLD SINGLE SHEET FORM (8 X 10 1/2)", "N:NEW SINGLE SHEET FORM (8 1/2 X 11)", "P:PIN-FEED FORM (8 1/2 X 11)", "M:MADE-TO-ORDER PIN-FEED FORM (8 X 11)"), false));
    list.add(new FileManDD.FieldSpec("3", "PM HOURLY LABOR COST", "pmHourlyLaborCost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DELETE PM WORK ORDERS?", "deletePmWorkOrders", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "TEMPORARY WORK ORDER SECTION", "temporaryWorkOrderSection", "POINTER", "0", "6", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "INCOMING INSPECTION SECTION", "incomingInspectionSection", "POINTER", "0", "13", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REGION", "region", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EQPT CAT ON BAR CODE LABEL?", "eqptCatOnBarCodeLabel", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "EQPT LABEL PRINT FIELD", "eqptLabelPrintField", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "COMP LIST PRINT FIELD", "compListPrintField", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPACE FUNCT ON LOCATION LABEL?", "spaceFunctOnLocationLabel", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "MULTI-DIVISION (Y/N)", "multiDivisionYN", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "ALTERNATE STATION NUMBER", "alternateStationNumber", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VISN", "visn", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NETWORK", "network", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "EQUIPMENT TURN-IN SECTION", "equipmentTurnInSection", "POINTER", "20", "1", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "WORK ORDER MESSAGE TEXT", "workOrderMessageText", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PROJECT PLANNING ROLLUP DOMAIN", "projectPlanningRollupDomain", "POINTER", "9", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROJECT TRACKING ROLLUP DOMAIN", "projectTrackingRollupDomain", "POINTER", "9", "2", "4.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6910() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_6910_0(list);
    return new FileManDD.FileSchema("6910", "ENG INIT PARAMETERS", "^DIC(6910,", List.copyOf(list));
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

  private static void addFields_6914_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SERVICE", "service", "POINTER", "0", "5", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESPONSIBLE OFFICIAL", "responsibleOfficial", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PHONE (RESP OFFICIAL)", "phoneRespOfficial", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST RECONCILED", "lastReconciled", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESEARCH?", "research", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IT TRACKING", "itTracking", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ALTERNATE RESPONSIBLE OFFICIAL", "alternateResponsibleOfficial", "POINTER", "20", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DAYS BETWEEN RETURNS", "daysBetweenReturns", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOAN FORM PHONE", "loanFormPhone", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_6914_1_0(list);
    return new FileManDD.FileSchema("6914.1", "CMR", "^ENG(6914.1,", List.copyOf(list));
  }

  private static void addFields_6914_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCOUNT", "account", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACCOUNT DESCRIPTION", "accountDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FA TYPE", "faType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DEACTIVATED DATE", "deactivatedDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FA GROUP", "faGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_6914_3_0(list);
    return new FileManDD.FileSchema("6914.3", "NX SGL", "^ENG(6914.3,", List.copyOf(list));
  }

  private static void addFields_6914_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CAPITALIZED BUDGET OBJECT CODE", "capitalizedBudgetObjectCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BOC TITLE", "bocTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CORRESPONDING SGL", "correspondingSgl", "POINTER", "0", "3", "6914.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DEACTIVATED DATE", "deactivatedDate", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_6914_4_0(list);
    return new FileManDD.FileSchema("6914.4", "NX BOC", "^ENG(6914.4,", List.copyOf(list));
  }

  private static void addFields_6914_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NX FUND CODE", "nxFundCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REVOVLING FUND?", "revovlingFund", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DEACTIVATED DATE", "deactivatedDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ASSOCIATED FUND", "associatedFund", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_6914_6_0(list);
    return new FileManDD.FileSchema("6914.6", "NX FUND", "^ENG(6914.6,", List.copyOf(list));
  }

  private static void addFields_6914_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ADMIN/OFFICE CODE", "adminOfficeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_6914_7_0(list);
    return new FileManDD.FileSchema("6914.7", "NX A/O", "^ENG(6914.7,", List.copyOf(list));
  }

  private static void addFields_6914_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "METHOD", "method", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "METHOD NAME", "methodName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_6914_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_6914_8_0(list);
    return new FileManDD.FileSchema("6914.8", "NX DISPOSITION METHOD", "^ENG(6914.8,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6914.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String responsibleOfficial,
      String phoneRespOfficial,
      String lastReconciled,
      String service,
      String research,
      String stationNumber,
      String briefDescription,
      String itTracking,
      String alternateResponsibleOfficial,
      Double daysBetweenReturns,
      String loanFormPhone,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6914.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("20", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (responsibleOfficial != null && !responsibleOfficial.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, responsibleOfficial);
      if (phoneRespOfficial != null && !phoneRespOfficial.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, phoneRespOfficial);
      if (lastReconciled != null && !lastReconciled.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, lastReconciled);
      if (service != null && !service.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, service);
      if (research != null && !research.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, research);
      if (stationNumber != null && !stationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, stationNumber);
      if (briefDescription != null && !briefDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, briefDescription);
      if (itTracking != null && !itTracking.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, itTracking);
      if (alternateResponsibleOfficial != null && !alternateResponsibleOfficial.isEmpty()) byNode.computeIfAbsent("20", k -> new LinkedHashMap<>()).put(1, alternateResponsibleOfficial);
      if (daysBetweenReturns != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, String.valueOf(daysBetweenReturns));
      if (loanFormPhone != null && !loanFormPhone.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, loanFormPhone);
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
      return new State(id, "ENXG", 478, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enxg-478-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enxg-478-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enxg-478-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENXG478Entity(EventSourcedEntityContext context) {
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

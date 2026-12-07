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
 *   Prefix: PRCP | Name: GENERIC INVENTORY PACKAGE | ^DIC(9.4) IEN: 326 | Wave: 2
 *   Owned FileMan Files: 17 (17 with live ^DD schemas, 179 total ^DD fields) | Primary File: #445.6 (^PRCP(445.6,)
 *   Mapped RPCs: 0 | MUMPS Routines: 384
 */
@Component(id = "vista-prcp-326")
public class PRCP326Entity extends EventSourcedEntity<PRCP326Entity.State, PRCP326Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("445:^PRCP(445,", "445.1:^PRCP(445.1,", "445.2:^PRCP(445.2,", "445.3:^PRCP(445.3,", "445.4:^PRCP(445.4,", "445.5:^PRCP(445.5,", "445.6:^PRCP(445.6,", "445.7:^PRCP(445.7,", "445.8:^PRCP(445.8,", "446:^PRCP(446,", "446.1:^PRCP(446.1,", "446.4:^PRCT(446.4,", "446.5:^PRCT(446.5,", "446.6:^PRCT(446.6,", "446.7:^PRCP(446.7,", "447:^PRCP(447,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "445.6";
  public static final int DD_FILES_TYPED = 17;
  public static final int DD_FIELDS_TYPED = 179;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("445", buildSchema_445());
    map.put("445.1", buildSchema_445_1());
    map.put("445.2", buildSchema_445_2());
    map.put("445.3", buildSchema_445_3());
    map.put("445.4", buildSchema_445_4());
    map.put("445.5", buildSchema_445_5());
    map.put("445.6", buildSchema_445_6());
    map.put("445.7", buildSchema_445_7());
    map.put("445.8", buildSchema_445_8());
    map.put("446", buildSchema_446());
    map.put("446.1", buildSchema_446_1());
    map.put("446.4", buildSchema_446_4());
    map.put("446.5", buildSchema_446_5());
    map.put("446.6", buildSchema_446_6());
    map.put("446.7", buildSchema_446_7());
    map.put("447", buildSchema_447());
    map.put("447.1", buildSchema_447_1());
    return Map.copyOf(map);
  }

  private static void addFields_445_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVENTORY POINT", "inventoryPoint", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "KEEP PERPETUAL INVENTORY?", "keepPerpetualInventory", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".6", "KEEP DETAILED TRX. HISTORY?", "keepDetailedTrxHistory", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".7", "TYPE OF INVENTORY POINT", "typeOfInventoryPoint", "SET_OF_CODES", "0", "3", "", List.of("W:SUPPLY WAREHOUSE", "P:PRIMARY", "S:SECONDARY"), true));
    list.add(new FileManDD.FieldSpec(".8", "ABBREVIATED NAME", "abbreviatedName", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".9", "COST CENTER", "costCenter", "POINTER", "0", "7", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INVENTORY ITEM", "inventoryItem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISTRIBUTION POINT", "distributionPoint", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEPARTMENT NUMBER", "departmentNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "ISSUE BOOK SORT", "issueBookSort", "SET_OF_CODES", "0", "10", "", List.of("A:ALPHA SORT", "N:NSN SORT", "S:SEQUENCE (NOT USED)"), false));
    list.add(new FileManDD.FieldSpec("6", "INVENTORY USER", "inventoryUser", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRINT STOCK AT CRITICAL LEVEL?", "printStockAtCriticalLevel", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7.4", "LAST OPEN BALANCES SET", "lastOpenBalancesSet", "DATE_FM", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "LAST PURGE USAGE", "lastPurgeUsage", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.6", "LAST PURGE RECEIPTS", "lastPurgeReceipts", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "LAST PURGE TRANS REGISTER", "lastPurgeTransRegister", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.8", "LAST PURGE DISTRIBUTION", "lastPurgeDistribution", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.9", "AUTOMATIC PURGE", "automaticPurge", "SET_OF_CODES", "0", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "*ENTER ITEM DESCRIPTIONS", "enterItemDescriptions", "SET_OF_CODES", "0", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "REGULAR WHSE. ISSUES SCHEDULE", "regularWhseIssuesSchedule", "SET_OF_CODES", "0", "4", "", List.of("W:WEEKLY", "2:EVERY 2 WEEKS", "M:MONTHLY", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("10", "REGULAR WHSE. ISSUES DUE DATE", "regularWhseIssuesDueDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MIS COSTING SECTION", "misCostingSection", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MOS INACTIVE BEFORE ITEM DEL.", "mosInactiveBeforeItemDel", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*PARAMETERS CAN BE EDITED BY", "parametersCanBeEditedBy", "POINTER", "0", "15", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRIMARY UPDATED BY WAREHOUSE", "primaryUpdatedByWarehouse", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "SPECIAL INVENTORY POINT TYPE", "specialInventoryPointType", "SET_OF_CODES", "0", "20", "", List.of("D:DRUG ACCOUNTABILITY", "S:SPD"), false));
    list.add(new FileManDD.FieldSpec("16", "PICKING TICKET PRINTER", "pickingTicketPrinter", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PRE-CONVERSION HEADER (NO EDITS)", "preConversionHeaderNoEdits", "STRING", "SEC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "CONVERTED BY", "convertedBy", "POINTER", "SEC", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "CONVERSION DATE", "conversionDate", "DATE_FM", "SEC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.7", "PRE-CONVERSION STOCKED BY", "preConversionStockedBy", "POINTER", "SEC", "4", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PRE-CONVERSION ITEM (NO EDITS)", "preConversionItemNoEdits", "MULTIPLE", "SECITM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PRE-CONVERSION MIS (NO EDITS)", "preConversionMisNoEdits", "MULTIPLE", "SECMIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SS PROVIDER", "ssProvider", "POINTER", "5", "1", "445.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SS QUANTITY LAST TRANSMITTED", "ssQuantityLastTransmitted", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "QUANTITY REPLACEMENT REQUESTOR", "quantityReplacementRequestor", "POINTER", "7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "QUANTITY REPLACEMENT REQUESTED", "quantityReplacementRequested", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "QUANTITY REPLACEMENT USER", "quantityReplacementUser", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ON-DEMAND USERS", "onDemandUsers", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_445_0(list);
    return new FileManDD.FileSchema("445", "GENERIC INVENTORY", "^PRCP(445,", List.copyOf(list));
  }

  private static void addFields_445_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVENTORY POINT", "inventoryPoint", "POINTER", "0", "1", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVENTORY ITEM", "inventoryItem", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_445_1_0(list);
    return new FileManDD.FileSchema("445.1", "INVENTORY BALANCES", "^PRCP(445.1,", List.copyOf(list));
  }

  private static void addFields_445_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVENTORY POINT", "inventoryPoint", "POINTER", "0", "1", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION ID", "transactionId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE OF TRANSACTION", "dateOfTransaction", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "DATE POSTED", "datePosted", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "4", "", List.of("RC:RECEIVING", "R:DISTR.(REGULAR)", "U:USAGE", "A:MANUAL ADJ.", "C:DISTR.(CALL-IN)", "S:SET/PACKS", "P:PHYSICAL COUNT", "E:DISTR.(EMERGENCY)", "Q:QTY ON SUPPLY STATION"), true));
    list.add(new FileManDD.FieldSpec("4", "ITEM NO.", "itemNo", "POINTER", "0", "5", "441", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PACKAGING UNIT", "packagingUnit", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUANTITY", "quantity", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "INVENTORY VALUE", "inventoryValue", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "SELL VALUE", "sellValue", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AVG.UNIT COST", "avgUnitCost", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SELLING UNIT PRICE", "sellingUnitPrice", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "POSTED BY", "postedBy", "POINTER", "0", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "REASON CODE", "reasonCode", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "ADDITIONAL REASON TEXT", "additionalReasonText", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ISSUABLE/NONISSUABLE", "issuableNonissuable", "SET_OF_CODES", "0", "11", "", List.of("I:ISSUABLE", "N:NON-ISSUABLE"), false));
    list.add(new FileManDD.FieldSpec("10.5", "LOG TRANSACTION CODE", "logTransactionCode", "POINTER", "0", "13", "420.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SOURCE CODE", "sourceCode", "POINTER", "0", "12", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACCOUNT CODE", "accountCode", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VOUCHER NUMBER", "voucherNumber", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "OTHER INVENTORY POINT AFFECTED", "otherInventoryPointAffected", "POINTER", "0", "18", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ADJUSTMENT APPROVED DATE@TIME", "adjustmentApprovedDateTime", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ADJUSTMENT APPROVED BY", "adjustmentApprovedBy", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SUPPLY STATION USER", "supplyStationUser", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "RECIPIENT", "recipient", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "TRANSACTION/P.O. NUMBER", "transactionPONumber", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("411", "ISSUE BOOK LINE NUMBER", "issueBookLineNumber", "NUMBER", "0", "24", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_445_2_0(list);
    return new FileManDD.FileSchema("445.2", "INVENTORY TRANSACTION", "^PRCP(445.2,", List.copyOf(list));
  }

  private static void addFields_445_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRIMARY INVENTORY POINT", "primaryInventoryPoint", "POINTER", "0", "2", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SECONDARY INVENTORY POINT", "secondaryInventoryPoint", "POINTER", "0", "3", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE", "date", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.5", "TYPE", "type", "SET_OF_CODES", "0", "8", "", List.of("R:REGULAR ORDER", "C:CALL-IN ORDER", "E:EMERGENCY"), false));
    list.add(new FileManDD.FieldSpec("4", "ENTERED BY", "enteredBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER STATUS", "orderStatus", "SET_OF_CODES", "0", "6", "", List.of("R:RELEASED TO FILL", "P:POSTED", "B:BACKORDERED", "F:BACK-ORDER FILLED"), false));
    list.add(new FileManDD.FieldSpec("6", "PICKING TICKET PRINTED", "pickingTicketPrinted", "SET_OF_CODES", "0", "7", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "ITEM NO.", "itemNo", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REMARKS", "remarks", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE POSTED", "datePosted", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PATIENT NAME", "patientName", "POINTER", "2", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "SCHEDULED OPERATION", "scheduledOperation", "POINTER", "2", "2", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "INVENTORY PATIENT LINK", "inventoryPatientLink", "POINTER", "2", "3", "446.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_445_3_0(list);
    return new FileManDD.FileSchema("445.3", "INTERNAL DISTRIBUTION ORDER/ADJ.", "^PRCP(445.3,", List.copyOf(list));
  }

  private static void addFields_445_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STORAGE LOCATION", "storageLocation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVENTORY/DISTRIBUTION POINT", "inventoryDistributionPoint", "POINTER", "0", "2", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXPANDED DESCRIPTION", "expandedDescription", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_445_4_0(list);
    return new FileManDD.FileSchema("445.4", "STORAGE LOCATION", "^PRCP(445.4,", List.copyOf(list));
  }

  private static void addFields_445_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVENTORY UPDATES", "inventoryUpdates", "SET_OF_CODES", "0", "2", "", List.of("O:ONE NAME PER ITEM", "S:STATION SPECIFIC ALLOWED"), true));
    list.add(new FileManDD.FieldSpec("2", "Link Name", "linkName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_445_5_0(list);
    return new FileManDD.FileSchema("445.5", "AUTOMATED SUPPLY STATIONS", "^PRCP(445.5,", List.copyOf(list));
  }

  private static void addFields_445_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GROUP CATEGORY CODE", "groupCategoryCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVENTORY/DISTRIBUTION POINT", "inventoryDistributionPoint", "POINTER", "0", "2", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_445_6_0(list);
    return new FileManDD.FileSchema("445.6", "GROUP CATEGORY", "^PRCP(445.6,", List.copyOf(list));
  }

  private static void addFields_445_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CASE CART ITEM", "caseCartItem", "POINTER", "0", "1", "441", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEMS", "items", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INVENTORY POINT", "inventoryPoint", "POINTER", "0", "2", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER CREATING CASE CART", "userCreatingCaseCart", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE CREATED", "dateCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER LAST EDIT", "userLastEdit", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE LAST EDIT", "dateLastEdit", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL ASSEMBLY CHARGE", "totalAssemblyCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIAL INSTRUCTIONS/REMARKS", "specialInstructionsRemarks", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "OPERATION CODES", "operationCodes", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_445_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_445_7_0(list);
    return new FileManDD.FileSchema("445.7", "CASE CARTS", "^PRCP(445.7,", List.copyOf(list));
  }

  private static void addFields_445_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT KIT ITEM", "instrumentKitItem", "POINTER", "0", "1", "441", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEMS", "items", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INVENTORY POINT", "inventoryPoint", "POINTER", "0", "2", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER CREATING INSTRUMENT KIT", "userCreatingInstrumentKit", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE CREATED", "dateCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER LAST EDIT", "userLastEdit", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE LAST EDIT", "dateLastEdit", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL ASSEMBLY CHARGE", "totalAssemblyCharge", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPECIAL INSTRUCTIONS/REMARKS", "specialInstructionsRemarks", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "METHOD OF STERILIZATION", "methodOfSterilization", "SET_OF_CODES", "0", "7", "", List.of("S:STEAM", "G:GAS", "CG:COLD GAS", "PA:PERACETIC ACID"), false));
    list.add(new FileManDD.FieldSpec("12", "METHOD OF WRAPPING/PACKAGING", "methodOfWrappingPackaging", "SET_OF_CODES", "0", "8", "", List.of("PP:PEEL DOWN POUCH", "C:CONTAINER", "M:MUSLIN/CLOTH", "NW:NON-WOVEN WRAP"), false));
  }

  private static FileManDD.FileSchema buildSchema_445_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_445_8_0(list);
    return new FileManDD.FileSchema("445.8", "INSTRUMENT KITS", "^PRCP(445.8,", List.copyOf(list));
  }

  private static void addFields_446_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISTRIBUTED TO", "distributedTo", "POINTER", "0", "1", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MONTH/YEAR DISTRIBUTED", "monthYearDistributed", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISTRIBUTED FROM", "distributedFrom", "POINTER", "0", "3", "445", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "COST CENTER", "costCenter", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TOTAL COST", "totalCost", "NUMBER", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_446_0(list);
    return new FileManDD.FileSchema("446", "DISTRIBUTION/USAGE HISTORY", "^PRCP(446,", List.copyOf(list));
  }

  private static void addFields_446_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF ENTRY", "typeOfEntry", "SET_OF_CODES", "0", "2", "", List.of("S:SURGERY CC/IK"), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IN/OUT-PATIENT STATUS", "inOutPatientStatus", "SET_OF_CODES", "0", "4", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("4", "FROM INVENTORY POINT", "fromInventoryPoint", "POINTER", "0", "6", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.01", "PRINCIPAL PROCEDURE CODE", "principalProcedureCode", "POINTER", "130", "1", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.02", "OPERATING ROOM", "operatingRoom", "POINTER", "130", "2", "131.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.03", "SURGICAL SPECIALTY", "surgicalSpecialty", "POINTER", "130", "3", "137.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.04", "SURGEON", "surgeon", "POINTER", "130", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("445.01", "ITEM", "item", "MULTIPLE", "445", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445.02", "TOTAL COST", "totalCost", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_446_1_0(list);
    return new FileManDD.FileSchema("446.1", "INVENTORY DISTRIBUTED PATIENT SUPPLIES", "^PRCP(446.1,", List.copyOf(list));
  }

  private static void addFields_446_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IDENTIFIER", "identifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "POST UPLOAD ROUTINE", "postUploadRoutine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATA PROCESSOR ROUTINE", "dataProcessorRoutine", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TIME TO QUEUE ROUTINE", "timeToQueueRoutine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "IS DEVICE REQUIRED ?", "isDeviceRequired", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "PURGE DAYS", "purgeDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST DATA PURGE FLAG", "lastDataPurgeFlag", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SPECIALTY COMMANDS", "specialtyCommands", "POINTER", "0", "9", "446.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CREATED BY", "createdBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SITE", "site", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "GENERIC DOWNLOADING?", "genericDownloading", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "BARCODE PROGRAM", "barcodeProgram", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME OF DATA UPLOAD", "dateTimeOfDataUpload", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_446_4_0(list);
    return new FileManDD.FileSchema("446.4", "BARCODE PROGRAM", "^PRCT(446.4,", List.copyOf(list));
  }

  private static void addFields_446_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE", "file", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LABEL ROUTINE", "labelRoutine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SPECIALTY COMMANDS", "specialtyCommands", "POINTER", "0", "6", "446.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARAMETER", "parameter", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FILEMAN CODE", "filemanCode", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MUMPS CODE", "mumpsCode", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_446_5_0(list);
    return new FileManDD.FileSchema("446.5", "CUSTOM LABEL", "^PRCT(446.5,", List.copyOf(list));
  }

  private static void addFields_446_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AFTER OPEN", "afterOpen", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BEFORE EACH LABEL", "beforeEachLabel", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AFTER EACH LABEL", "afterEachLabel", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_446_6_0(list);
    return new FileManDD.FileSchema("446.6", "SPECIALTY COMMANDS", "^PRCT(446.6,", List.copyOf(list));
  }

  private static void addFields_446_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION/INVENTORY POINT", "stationInventoryPoint", "NUMBER", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SOH REPORT DATA", "sohReportData", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SOH REPORT DATA PT2", "sohReportDataPt2", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SSR REPORT DATA", "ssrReportData", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SSR REPORT DATA PT2", "ssrReportDataPt2", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSR REPORT DATA PT3", "ssrReportDataPt3", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SSR REPORT DATA PT4", "ssrReportDataPt4", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SSR REPORT DATA PT5", "ssrReportDataPt5", "STRING", "7", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_446_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_446_7_0(list);
    return new FileManDD.FileSchema("446.7", "CLRS REPORT STORAGE", "^PRCP(446.7,", List.copyOf(list));
  }

  private static void addFields_447_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE-ENTRY-SUBENTRY", "fileEntrySubentry", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE@TIME LOCKED", "dateTimeLocked", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCESS", "process", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_447() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_447_0(list);
    return new FileManDD.FileSchema("447", "INVENTORY LOCK MANAGEMENT", "^PRCP(447,", List.copyOf(list));
  }

  private static void addFields_447_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SECONDARY INVENTORY POINT", "secondaryInventoryPoint", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSACTION RECEIVED", "transactionReceived", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MESSAGE/EVENT", "messageEvent", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HL7 TRANSACTION NUMBERS", "hl7TransactionNumbers", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ORDER NUMBER", "orderNumber", "POINTER", "0", "7", "445.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ITEM SPECIFIC INFORMATION", "itemSpecificInformation", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVITY DATE/TIME", "activityDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RECIPIENT", "recipient", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USER", "user", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REASON", "reason", "STRING", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_447_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_447_1_0(list);
    return new FileManDD.FileSchema("447.1", "AUTOMATED SUPPLY STATION PROCESSING QUEUE", "^PRCP(447.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(445.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String groupCategoryCode,
      String inventoryDistributionPoint,
      String description,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "445.6",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (groupCategoryCode != null && !groupCategoryCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, groupCategoryCode);
      if (inventoryDistributionPoint != null && !inventoryDistributionPoint.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, inventoryDistributionPoint);
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, description);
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
      return new State(id, "PRCP", 326, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prcp-326-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prcp-326-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prcp-326-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRCP326Entity(EventSourcedEntityContext context) {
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

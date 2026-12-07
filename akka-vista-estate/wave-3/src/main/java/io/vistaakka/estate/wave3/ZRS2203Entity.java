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
 *   Prefix: ZRS2 | Name: ZRS2 | ^DIC(9.4) IEN: 203 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 369 total ^DD fields) | Primary File: #423 (^PRCF(423,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-zrs2-203")
public class ZRS2203Entity extends EventSourcedEntity<ZRS2203Entity.State, ZRS2203Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("420.4:^PRCD(420.4,", "423:^PRCF(423,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "423";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 369;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("420.4", buildSchema_420_4());
    map.put("423", buildSchema_423());
    return Map.copyOf(map);
  }

  private static void addFields_420_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TRANS.STATUS CODE", "transStatusCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "EDIT TEMPLATE", "editTemplate", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "BATCH PROMPT", "batchPrompt", "POINTER", "0", "4", "423.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE CODE SHEET", "activeCodeSheet", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2", "GENERAL PURPOSE", "generalPurpose", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYSTEM IDENTIFIER", "systemIdentifier", "SET_OF_CODES", "0", "6", "", List.of("CLM:CLM", "LOG:LOG", "FEE:FEE", "FEN:FEN", "DLA:DLA", "CAP:CAPPS", "IRS:IRS", "ISM:ISMS", "PHA:PHA", "CLI:CALM", "PRC:PRC", "PHM:PHM"), true));
    list.add(new FileManDD.FieldSpec("4", "A/R CODE SHEET", "aRCodeSheet", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "CODE SHEET LENGTH", "codeSheetLength", "NUMBER", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_420_4_0(list);
    return new FileManDD.FileSchema("420.4", "CALM/LOG TRANSACTIONS CODE LIST", "^PRCD(420.4,", List.copyOf(list));
  }

  private static void addFields_423_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE CREATED", "dateCreated", "DATE_FM", "TRANS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SYSTEM IDENTIFIER", "systemIdentifier", "SET_OF_CODES", "0", "10", "", List.of("LOG:LOG", "CLM:CALM", "FEE:FEE", "FEN:FEN", "CAP:CAPPS", "IRS:IRS", "ISM:ISMS", "PHA:PHA", "CLI:CALM", "PRC:PRC"), false));
    list.add(new FileManDD.FieldSpec(".2", "CODE", "code", "MULTIPLE", "CODE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "BATCH LIST KEY", "batchListKey", "STRING", "TRANS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "TRANSMIT LIST KEY", "transmitListKey", "STRING", "TRANS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ERROR IN BATCHING KEY", "errorInBatchingKey", "STRING", "TRANS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".231", "BATCHING ERROR", "batchingError", "SET_OF_CODES", "TRANS", "14", "", List.of("1:NO 'ZEROTH' NODE", "2:NO 'TRANS' NODE", "3:MISSING TRANSMISSION DATE", "4:MISSING TECHNICIAN", "5:INVALID OR MISSING STATION #", "6:INVALID OR MISSING BATCH TYPE"), false));
    list.add(new FileManDD.FieldSpec(".24", "REPRINT LIST KEY", "reprintListKey", "STRING", "TRANS", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "ON BUDGET LIST", "onBudgetList", "SET_OF_CODES", "TRANS", "16", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".3", "BATCHED?", "batched", "SET_OF_CODES", "TRANS", "1", "", List.of("N:NO", "I:BATCHFLAG", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".31", "BACKGROUND BATCH", "backgroundBatch", "SET_OF_CODES", "21", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".4", "DATE PRINTED", "datePrinted", "DATE_FM", "TRANS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "TRANS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "BATCH TYPE", "batchType", "POINTER", "TRANS", "4", "423.9", List.of(), true));
    list.add(new FileManDD.FieldSpec(".7", "BATCH NUMBER", "batchNumber", "STRING", "TRANS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "BATCH PRIORITY", "batchPriority", "NUMBER", "TRANS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "TRANSMISSION NUMBER", "transmissionNumber", "STRING", "TRANS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".95", "CODE SHEET LENGTH", "codeSheetLength", "NUMBER", "TRANS", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EDIT TEMPLATE", "editTemplate", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSACTION TYPE", "transactionType", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION DATE", "transactionDate", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "DOCUMENT DATE", "documentDate", "DATE_FM", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REFERENCE NUMBER", "referenceNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.1", "PAT NUMBER", "patNumber", "POINTER", "1", "29", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "VOUCHER/TICKET NUMBER", "voucherTicketNumber", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "YALD CODE", "yaldCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELIVERY MONTH", "deliveryMonth", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE CODE", "sourceCode", "SET_OF_CODES", "1", "3", "", List.of("1:VA SUPPLY FUND - DEPOT", "2:VA SUPPLY FUND - STATION", "3:NON-FEDERAL SOURCES", "4:GSA", "5:OTHER FED AGENCIES, A/C, OTHER VA", "6:ACCRUED SVCS PAY - FEDERAL", "7:ACCRUED SVCS PAY - NON FEDERAL"), false));
    list.add(new FileManDD.FieldSpec("9", "DATE", "date", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CONTROL POINT ($ ALLOWED)", "controlPointAllowed", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COST CENTER", "costCenter", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ANALYSIS ACCOUNT", "analysisAccount", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUBACCOUNT 1", "subaccount1", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AMOUNT", "amount", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SUBACCOUNT 2", "subaccount2", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "AMOUNT 2", "amount2", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LIQUIDATION CODE", "liquidationCode", "SET_OF_CODES", "1", "12", "", List.of("C:C", "P:P", "F:F", "$:$"), false));
    list.add(new FileManDD.FieldSpec("18", "LIQUIDATION AMOUNT 1", "liquidationAmount1", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "LIQUIDATION AMOUNT 2", "liquidationAmount2", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RECEIVABLE CODE", "receivableCode", "SET_OF_CODES", "1", "15", "", List.of("0:CONTING ASSET T/C 932", "1:FEDERAL G/L 3011", "2:NON FEDERAL G/L 3012", "3:REIMB - FED  G/L 1022", "4:REIMB - NON FED G/L 1022", "5:REIMB - Q&S G/L 1022"), false));
    list.add(new FileManDD.FieldSpec("21", "SUB ACCOUNT/PAYROLL ANALYSIS", "subAccountPayrollAnalysis", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SOC SEC NUMBER", "socSecNumber", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "STUB NAME", "stubName", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LINE NUMBER (1-38)", "lineNumber138", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PAT REFERENCE NUMBER", "patReferenceNumber", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SECOND STATION NUMBER", "secondStationNumber", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "INVENTORY ACCOUNT CODE", "inventoryAccountCode", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TRANSFER FROM STATION NUMBER", "transferFromStationNumber", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TRANSFER TO STATION NUMBER", "transferToStationNumber", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ACCRUAL COST CENTER LINE #", "accrualCostCenterLine", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SECTION A", "sectionA", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SECTION B", "sectionB", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SECTION C", "sectionC", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SECTION D", "sectionD", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SECTION B LINE NUMBER", "sectionBLineNumber", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "Q & S AMOUNT", "qSAmount", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "Q & S STATION NUMBER", "qSStationNumber", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "TERMINAL LEAVE PAYMENTS", "terminalLeavePayments", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ACCOUNTING MONTH", "accountingMonth", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REC STA OR FCP", "recStaOrFcp", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LIQ CODE 1", "liqCode1", "SET_OF_CODES", "6", "5", "", List.of("C:C", "P:P", "F:F", "1:1", "2:2", "3:3"), true));
    list.add(new FileManDD.FieldSpec("42", "LIQ CODE 2", "liqCode2", "SET_OF_CODES", "6", "6", "", List.of("F:F", "C:C", "P:P"), true));
    list.add(new FileManDD.FieldSpec("43", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "6", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("44", "CHECK ENCLOSURE CODE", "checkEnclosureCode", "SET_OF_CODES", "6", "8", "", List.of("1:1", "2:2", "5:5", "F:F", "P:P", "X:X"), true));
    list.add(new FileManDD.FieldSpec("45", "VENDOR NAME", "vendorName", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "FIRST ADDRESS LINE", "firstAddressLine", "STRING", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "SECOND ADDRESS LINE", "secondAddressLine", "STRING", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "CITY", "city", "STRING", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "STATE", "state", "STRING", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ZIP CODE", "zipCode", "STRING", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "INVOICE/BILL NUMBER", "invoiceBillNumber", "STRING", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "COST CENTER 1", "costCenter1", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ANALYSIS ACCOUNT 2", "analysisAccount2", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COST CENTER 2", "costCenter2", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "VENDOR/AGENT CASHIER ID", "vendorAgentCashierId", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PAT ADVANCE REF #", "patAdvanceRef", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ADVANCE AMT/APPLIED", "advanceAmtApplied", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "AMOUNT CLAIMED 1", "amountClaimed1", "NUMBER", "8", "7", "", List.of(), false));
  }

  private static void addFields_423_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("59", "AMOUNT CLAIMED 2", "amountClaimed2", "NUMBER", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "NAME", "name", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DELIVERY MONTH - 921.60", "deliveryMonth92160", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "DELIVERY DATE - 920", "deliveryDate920", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "RECEIVING STATION", "receivingStation", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "CONTROL POINT ($ NOT ALLOWED)", "controlPointNotAllowed", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DOCUMENT NUMBER", "documentNumber", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "SF ACCT CODE LINE #", "sfAcctCodeLine", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "FROM SECTION", "fromSection", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "APPROPRIATION CODE 1", "appropriationCode1", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "ACCOUNT CODE", "accountCode", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COST CENTER 'A' LINE #", "costCenterALine", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "TO SECTION", "toSection", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "APPROPRIATION CODE 2", "appropriationCode2", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "FUND CONTROL POINT", "fundControlPoint", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "COST CENTER 'B' LINE #", "costCenterBLine", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TT974 LINE NUMBER", "tt974LineNumber", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "LINE #", "line", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ACTION CODE 1", "actionCode1", "SET_OF_CODES", "0", "21", "", List.of("1:ADDITIONS", "2:SUBTRACTIONS", "3:DATA OR POSITIVE AMT (OVERLAY)", "4:NEGATIVE AMOUNTS (OVERLAY)"), false));
    list.add(new FileManDD.FieldSpec("78", "ACTION CODE 2", "actionCode2", "SET_OF_CODES", "0", "22", "", List.of("1:ADDITIONS", "2:SUBTRACTIONS", "3:DATA OR POSITIVE AMT (OVERLAY)", "4:NEGATIVE AMOUNTS (OVERLAY)", "$:$"), false));
    list.add(new FileManDD.FieldSpec("79", "AMOUNT 1", "amount1", "NUMBER", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "AMOUNT 2 (9)", "amount29", "NUMBER", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LIQ. CODE", "liqCode", "SET_OF_CODES", "6", "18", "", List.of("C:C", "P:P", "F:F"), false));
    list.add(new FileManDD.FieldSpec("82", "SUB ACCT/GL ACCT", "subAcctGlAcct", "STRING", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "GROSS PAYMENT AMOUNT", "grossPaymentAmount", "NUMBER", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "AMOUNT TO BE LIQUIDATED", "amountToBeLiquidated", "NUMBER", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "GENERAL LEDGER ACCOUNT", "generalLedgerAccount", "STRING", "6", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OFFSET AMOUNT", "offsetAmount", "NUMBER", "6", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "OFFSET REFERENCE NUMBER", "offsetReferenceNumber", "STRING", "6", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "OFFSET STATION NUMBER", "offsetStationNumber", "STRING", "6", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "REF # (2ND LINE)", "ref2ndLine", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "941 LINE NUMBER", "f90_941LineNumber", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "CREDITOR SSN OR VENDOR ID", "creditorSsnOrVendorId", "STRING", "0", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "VENDOR TYPE", "vendorType", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "ORIGINAL TRANSACTION CODE", "originalTransactionCode", "STRING", "1", "28", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("94", "ORIGINAL STATUS CODE", "originalStatusCode", "STRING", "6", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "ORIGINAL TRANSACTION DATE", "originalTransactionDate", "DATE_FM", "6", "27", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("96", "PAT TYPE CODE", "patTypeCode", "SET_OF_CODES", "6", "28", "", List.of("B:B", "C:C", "J:J", "L:L", "S:S", "T:T", "W:W"), false));
    list.add(new FileManDD.FieldSpec("97", "945 LINE NUMBER", "f97_945LineNumber", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "946 LINE NUMBER", "f98_946LineNumber", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "SUB ACCOUNT", "subAccount", "POINTER", "8", "10", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "LINE NUMBER (1-5)", "lineNumber15", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ACCOMPLISHED DATE", "accomplishedDate", "DATE_FM", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PAT ACTION CODE", "patActionCode", "SET_OF_CODES", "8", "13", "", List.of("1:UPDATE EXISTING PAT RECORD", "2:REESTABLISH RECEIVABLE PAT RECORD"), false));
    list.add(new FileManDD.FieldSpec("103", "SERVICE CODE", "serviceCode", "SET_OF_CODES", "19", "1", "", List.of("01:01", "02:02", "03:03", "04:04", "05:05", "06:06", "07:07", "08:08", "09:09", "10:10", "11:11", "12:12"), false));
    list.add(new FileManDD.FieldSpec("104", "INVOICE OR BILL #", "invoiceOrBill", "STRING", "8", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("105", "DOCUMENT #", "document", "STRING", "8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "929 ANALYSIS ACCOUNT", "f106_929AnalysisAccount", "STRING", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "929 ANALYSIS ACCOUNT 2", "f107_929AnalysisAccount2", "STRING", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "BALANCE AMOUNT", "balanceAmount", "NUMBER", "8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "BALANCE AMOUNT 2", "balanceAmount2", "NUMBER", "8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "CP/ALD CODE", "cpAldCode", "STRING", "8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "P/S ANALYSIS ACCOUNT", "pSAnalysisAccount", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "KEYPUNCH CODE", "keypunchCode", "WORD_PROCESSING", "KEY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "BLANK FIELD", "blankField", "STRING", "19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "RECEIVING STATION - 920.04", "receivingStation92004", "STRING", "6", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "939 YALD CODE", "f115_939YaldCode", "STRING", "6", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "COST CENTER #1", "costCenter12", "POINTER", "21", "7", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.1", "PERCENT 1", "percent1", "NUMBER", "21", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.2", "YALD 1", "yald1", "STRING", "21", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.3", "CP 1", "cp1", "STRING", "21", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.4", "COST CENTER #2", "costCenter22", "POINTER", "21", "11", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.5", "PERCENT 2", "percent2", "NUMBER", "21", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.6", "YALD 2", "yald2", "STRING", "21", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.7", "CP 2", "cp2", "STRING", "21", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.8", "COST CENTER 3", "costCenter3", "POINTER", "21", "12", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.9", "PERCENT 3", "percent3", "NUMBER", "21", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "P&R CC (1-7)", "pRCc17", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.1", "YALD 3", "yald3", "STRING", "21", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.2", "CP 3", "cp3", "STRING", "21", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.3", "COST CENTER 4", "costCenter4", "POINTER", "21", "13", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.4", "PERCENT 4", "percent4", "NUMBER", "21", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.5", "YALD 4", "yald4", "STRING", "21", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.6", "CP 4", "cp4", "STRING", "21", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "TRANSPORTATION AMOUNT", "transportationAmount", "NUMBER", "24", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "MARK UP AMOUNT", "markUpAmount", "NUMBER", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "PAYABLE AMOUNT", "payableAmount", "NUMBER", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DOCUMENT TYPE", "documentType", "SET_OF_CODES", "100", "1", "", List.of("C:CERTIFIED INVOICE"), true));
    list.add(new FileManDD.FieldSpec("151", "DOCUMENT LOCATOR NUMBER", "documentLocatorNumber", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "DISCOUNT PERCENT", "discountPercent", "NUMBER", "100", "11", "", List.of(), false));
  }

  private static void addFields_423_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("153", "DISCOUNT DAYS", "discountDays", "NUMBER", "100", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "DISCOUNT TERMS", "discountTerms", "SET_OF_CODES", "100", "13", "", List.of("X:STANDARD", "P:PROX", "E:EOM"), true));
    list.add(new FileManDD.FieldSpec("155", "DISCOUNT AMOUNT", "discountAmount", "NUMBER", "100", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "INVOICE NUMBER", "invoiceNumber", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "INVOICE DATE", "invoiceDate", "DATE_FM", "100", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("158", "INVOICE AMOUNT", "invoiceAmount", "NUMBER", "100", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "SHIPPING AMOUNT", "shippingAmount", "NUMBER", "100", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "DATE INVOICE RECEIVED", "dateInvoiceReceived", "DATE_FM", "100", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("161", "MEMO 1", "memo1", "STRING", "100", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "MEMO 2", "memo2", "STRING", "100", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "MEMO 3", "memo3", "STRING", "100", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "INTEREST INDICATOR", "interestIndicator", "SET_OF_CODES", "100", "23", "", List.of("X:BLANK", "I:INTEREST ONLY", "P:PAYMENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("165", "INVOICE SUFFIX", "invoiceSuffix", "NUMBER", "100", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "CAPPS LIQUIDATION CODE", "cappsLiquidationCode", "SET_OF_CODES", "100", "16", "", List.of("C:COMPLETE", "P:PARTIAL"), false));
    list.add(new FileManDD.FieldSpec("167", "CAPPS LIQUIDATION AMT 1", "cappsLiquidationAmt1", "NUMBER", "100", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "CAPPS LIQUIDATION AMT 2", "cappsLiquidationAmt2", "NUMBER", "100", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "DATE SERVICE RECEIVED", "dateServiceReceived", "DATE_FM", "100", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "MONEY MANAGEMENT EXEMPT", "moneyManagementExempt", "SET_OF_CODES", "100", "22", "", List.of("B:BLANK", "X:EXEMPT"), false));
    list.add(new FileManDD.FieldSpec("171", "CAPPS PRODUCT TYPE", "cappsProductType", "SET_OF_CODES", "100", "6", "", List.of("X:NORMAL", "P:PRODUCE", "M:MEAT", "F:PROGRESS", "D:DAIRY", "C:CONTRACT", "V:PRIME VENDOR"), false));
    list.add(new FileManDD.FieldSpec("172", "CAPPS SUBACCOUNT 1", "cappsSubaccount1", "STRING", "100", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "CAPPS SUBACCOUNT 2", "cappsSubaccount2", "STRING", "100", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "LINE ITEM NUMBER", "lineItemNumber", "NUMBER", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.1", "LOG BATCH NO.", "logBatchNo", "STRING", "300", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "TOTAL VALUE", "totalValue", "NUMBER", "300", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "QUANTITY", "quantity", "STRING", "300", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("303", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "300", "4", "420.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("304", "FISCAL YEAR OF FUNDING", "fiscalYearOfFunding", "NUMBER", "300", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("305", "FISCAL MONTH", "fiscalMonth", "SET_OF_CODES", "300", "6", "", List.of("1:JANUARY", "2:FEBRUARY", "3:MARCH", "4:APRIL", "5:MAY", "6:JUNE", "7:JULY", "8:AUGUST", "9:SEPTEMBER", "0:OCTOBER", "J:NOVEMBER", "K:DECEMBER"), true));
    list.add(new FileManDD.FieldSpec("306", "DUE-IN DATE", "dueInDate", "DATE_FM", "300", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("306.1", "DATE OF RECEIPT", "dateOfReceipt", "DATE_FM", "300", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306.2", "DATE", "date2", "DATE_FM", "300", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("307", "STOCK NUMBER (NSN)", "stockNumberNsn", "STRING", "300", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "N.I.I.N. (STOCK NO.)", "nIINStockNo", "STRING", "300", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("309", "NOMENCLATURE (21)", "nomenclature21", "STRING", "300", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "NOMENCLATURE (15)", "nomenclature15", "STRING", "300", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310.5", "NOMENCLATURE (20)", "nomenclature20", "STRING", "301", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310.6", "SERIAL NO./NOMENCLATURE (GSA)", "serialNoNomenclatureGsa", "STRING", "301", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "ACTIVITY ADDRESS CODE", "activityAddressCode", "STRING", "300", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("312", "ROUTING IDENTIFIER CODE", "routingIdentifierCode", "POINTER", "300", "16", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("313", "DOCUMENT IDENTIFIER CODE", "documentIdentifierCode", "STRING", "300", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("314", "FUND CONTROL POINT", "fundControlPoint2", "STRING", "300", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("315", "COST CENTER NO.", "costCenterNo", "STRING", "300", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("325", "BLANK (1)", "blank1", "STRING", "300", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("326", "BLANK (3)", "blank3", "STRING", "300", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("327", "BLANK (5)", "blank5", "STRING", "300", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("330", "DEPARTMENT NUMBER", "departmentNumber", "STRING", "301", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("331", "DO NOT SUB", "doNotSub", "SET_OF_CODES", "301", "2", "", List.of("1:NO SUBSTITUTION"), false));
    list.add(new FileManDD.FieldSpec("332", "DO NOT B/O", "doNotBO", "SET_OF_CODES", "301", "3", "", List.of("1:NO BACKORDER"), false));
    list.add(new FileManDD.FieldSpec("333", "DIETETIC PERIOD", "dieteticPeriod", "SET_OF_CODES", "301", "4", "", List.of("1:FIRST REPORT (1ST-15TH)", "2:SECOND REPORT (16TH-31ST)", "N:NO REPORT-DIETETICS SUPPLIES"), false));
    list.add(new FileManDD.FieldSpec("334", "FOOD GROUP", "foodGroup", "SET_OF_CODES", "301", "5", "", List.of("1:Meat, Fish, Poultry, Eggs & Convenience Entrees", "2:Milk, Milk Products", "3:Fruits, Vegetables", "4:Bread, Flour, Cereal, etc.", "5:Commercial Nutritional Products, Tube feedings & supplements", "6:Miscellaneous, Foods"), false));
    list.add(new FileManDD.FieldSpec("335", "CONVERSION FACTOR", "conversionFactor", "STRING", "301", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("336", "COMMODITY CODE", "commodityCode", "SET_OF_CODES", "301", "7", "", List.of("1:DRUGS", "2:OTHER MEDICAL", "3:GENERAL", "6:FUEL", "8:SUBSISTENCE"), false));
    list.add(new FileManDD.FieldSpec("337", "GROUP SPLIT CIV", "groupSplitCiv", "STRING", "301", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("338", "CONSUMER LEVEL", "consumerLevel", "STRING", "301", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("339", "CONSUMER LEVEL OVERRIDE", "consumerLevelOverride", "SET_OF_CODES", "301", "10", "", List.of("1:IGNORE CONSUMER LEVEL", "A:IGNORE FIS ISSURE MULTIPLE AND CONSUMER LEVEL"), false));
    list.add(new FileManDD.FieldSpec("340", "REASON CODE", "reasonCode", "SET_OF_CODES", "301", "11", "", List.of("1:REGULAR", "2:RESUBMISSION OF REJECTS", "3:CALM BYPASS", "G:ACQUISITIONS DIRECT TO GSA"), true));
    list.add(new FileManDD.FieldSpec("341", "SOURCE CODE (LOG)", "sourceCodeLog", "STRING", "301", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("342", "SOURCE DEVIATION", "sourceDeviation", "POINTER", "302", "2", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("343", "COMPLETE INDICATOR", "completeIndicator", "SET_OF_CODES", "301", "14", "", List.of("P:PARTIAL"), false));
    list.add(new FileManDD.FieldSpec("344", "DOCUMENT IDENTIFIER", "documentIdentifier", "STRING", "301", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("345", "DEPOT (OR RELEASING FACILITY)", "depotOrReleasingFacility", "STRING", "301", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("346", "PAYABLE CODE", "payableCode", "SET_OF_CODES", "301", "17", "", List.of("A:REGULAR POSTED", "B:IMPREST FUND", "J:DONATED"), false));
    list.add(new FileManDD.FieldSpec("347", "BACKORDER CONTROL", "backorderControl", "SET_OF_CODES", "301", "18", "", List.of("-:ESTABLISH BACKORDER"), false));
    list.add(new FileManDD.FieldSpec("348", "SUBSTITUTE CONTROL", "substituteControl", "SET_OF_CODES", "301", "19", "", List.of("-:NO SUBSTITUTION"), false));
    list.add(new FileManDD.FieldSpec("349", "MAXIMUM OVERRIDE", "maximumOverride", "SET_OF_CODES", "301", "20", "", List.of("1:OVERRIDE THE MAXIMUM ORDER QUANTITY"), false));
    list.add(new FileManDD.FieldSpec("350", "MEDIA & STATUS CODE", "mediaStatusCode", "POINTER", "300", "20", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("351", "DEPT.DESIGNATION (DEMAND CODE)", "deptDesignationDemandCode", "POINTER", "301", "21", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("352", "SIGNAL CODE", "signalCode", "SET_OF_CODES", "301", "22", "", List.of("A:Ship to Requisitioner. Bill to Requisitioner (cc 30-35)"), true));
    list.add(new FileManDD.FieldSpec("353", "FUND CODE", "fundCode", "STRING", "301", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("354", "DISTRIBUTION CODE (OPTIONAL)", "distributionCodeOptional", "STRING", "301", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("355", "PROJECT CODE", "projectCode", "STRING", "301", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("356", "PRIORITY CODE", "priorityCode", "POINTER", "301", "26", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("357", "ADVICE CODE", "adviceCode", "POINTER", "301", "27", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("358", "DELIVERY DATE", "deliveryDate", "DATE_FM", "301", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "SOURCE DEVIATION/SERIAL NUMBER", "sourceDeviationSerialNumber", "STRING", "300", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "SPECIAL CODE", "specialCode", "SET_OF_CODES", "301", "29", "", List.of("Y:MUST ENTER 'Y'"), true));
    list.add(new FileManDD.FieldSpec("361", "CANCEL", "cancel", "SET_OF_CODES", "301", "30", "", List.of("C:CANCEL DUE-IN", "A:ADJUST DUE-IN", "*:GSA FOLLOW-UP", "X:GSA CANCELLATION"), false));
    list.add(new FileManDD.FieldSpec("362", "PUSH RELEASE", "pushRelease", "STRING", "301", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("364", "FEDERAL SUPPLY CLASSIFICATION", "federalSupplyClassification", "POINTER", "301", "35", "441.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("365", "SERIAL NO.(FOLLOW-UP/CANCEL)", "serialNoFollowUpCancel", "STRING", "301", "36", "", List.of(), false));
  }

  private static void addFields_423_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("366", "SERIAL NO.(DLA)", "serialNoDla", "NUMBER", "301", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("367", "DOCUMENT IDENTIFIER (DLA)", "documentIdentifierDla", "STRING", "301", "37", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("368", "DEPOT VOUCHER", "depotVoucher", "STRING", "301", "38", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("369", "REQUISITION NO.", "requisitionNo", "STRING", "301", "39", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("370", "CANCEL/ADJUST/RELEASE", "cancelAdjustRelease", "SET_OF_CODES", "301", "40", "", List.of("C:CANCEL ALL TRANSACTIONS", "R:RELEASE ALL/ADJUST SINGLE ITEM", "P:RELEASE SINGLE ITEM"), true));
    list.add(new FileManDD.FieldSpec("371", "VALUE (OLD)", "valueOld", "NUMBER", "301", "41", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("372", "VALUE (NEW)", "valueNew", "NUMBER", "301", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("373", "QUANTITY (OLD)", "quantityOld", "NUMBER", "301", "43", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("374", "QUANTITY (NEW)", "quantityNew", "NUMBER", "301", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("375", "NONISSUABLE", "nonissuable", "SET_OF_CODES", "301", "45", "", List.of("N:PICK UP INTO NONISSUABLE"), false));
    list.add(new FileManDD.FieldSpec("376", "ACCOUNT (NONISSUABLE)", "accountNonissuable", "STRING", "301", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("377", "DOCUMENT NUMBER (LOG)", "documentNumberLog", "STRING", "302", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("378", "DOCUMENT IDENTIFIER (DRUGS)", "documentIdentifierDrugs", "STRING", "302", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("379", "DOCUMENT ID (SUBSISTENCE)", "documentIdSubsistence", "STRING", "302", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("380", "COMMON NUMBER (DRUGS)", "commonNumberDrugs", "STRING", "302", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("381", "COMMON NUMBER (SUBSISTENCE)", "commonNumberSubsistence", "STRING", "302", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("382", "COMMON NUMBER (DEPOT REGULAR)", "commonNumberDepotRegular", "STRING", "302", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("383", "EMERGENCY SOURCE 2 PROCUREMENT", "emergencySource2Procurement", "SET_OF_CODES", "302", "8", "", List.of("*:YES"), false));
    list.add(new FileManDD.FieldSpec("384", "AMENDMENT NUMBER", "amendmentNumber", "NUMBER", "302", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("385", "PURCHASE ORDER DATE", "purchaseOrderDate", "DATE_FM", "302", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("386", "PURCHASE AUTHORIZATION NUMBER", "purchaseAuthorizationNumber", "NUMBER", "303", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("387", "DELIVERY POINT", "deliveryPoint", "SET_OF_CODES", "303", "2", "", List.of("793:HINES", "794:SOMMERVILLE", "79A:BELL"), true));
    list.add(new FileManDD.FieldSpec("388", "UNIT COST (LOG)", "unitCostLog", "NUMBER", "303", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("389", "REASON CODE (LOG)", "reasonCodeLog", "SET_OF_CODES", "303", "4", "", List.of("R:REGULAR", "T:TEST", "C:CORRECTION", ":BLANK"), true));
    list.add(new FileManDD.FieldSpec("390", "CORRECTED QUANTITY", "correctedQuantity", "NUMBER", "303", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391", "CORRECTED UNIT COST", "correctedUnitCost", "NUMBER", "303", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("392", "CORRECTED DELIVERY DATE", "correctedDeliveryDate", "DATE_FM", "303", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("393", "LOG DATE", "logDate", "DATE_FM", "304", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("394", "EXPIRATION/DATE OF PACK", "expirationDateOfPack", "DATE_FM", "304", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("395", "COMPLETION CODE (LOG)", "completionCodeLog", "SET_OF_CODES", "304", "3", "", List.of("1:COMPLETE", "2:COMP IN 2 LINES", "3:COMP IN 3 LINES", "4:COMP IN 4 LINES", "5:COMP IN 5 LINES", "6:COMP IN 6 LINES", "7:COMP IN 7 LINES", "8:COMP IN 8 LINES", "9:COMP IN 9 LINES", "0:PARTIAL", "-:NO DUE-IN EST.", "T:TEST"), true));
    list.add(new FileManDD.FieldSpec("396", "CONDITION CODE (LOG)", "conditionCodeLog", "SET_OF_CODES", "304", "4", "", List.of("1:ISSUABLE"), true));
    list.add(new FileManDD.FieldSpec("397", "PRIORITY CODE (LOG)", "priorityCodeLog", "SET_OF_CODES", "304", "5", "", List.of("N:NORMAL", "P:PRIORITY", "B:BROKEN", "L:LOOSE"), true));
    list.add(new FileManDD.FieldSpec("398", "WEIGHT", "weight", "NUMBER", "304", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("399", "CUBE", "cube", "NUMBER", "304", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "FCC SUFFIX", "fccSuffix", "SET_OF_CODES", "304", "8", "", List.of(":DEFAULT"), false));
    list.add(new FileManDD.FieldSpec("401", "LOCATION", "location", "STRING", "304", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "UNITS IN O/P", "unitsInOP", "NUMBER", "304", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("403", "TRANSPORTATION COSTS", "transportationCosts", "NUMBER", "304", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "VALUE (LOG)", "valueLog", "NUMBER", "304", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "QUANTITY (401)", "quantity401", "NUMBER", "304", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "DUE-IN (401)", "dueIn401", "DATE_FM", "304", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("407", "DEPOT (HINES)", "depotHines", "SET_OF_CODES", "304", "15", "", List.of("793:HINES", "794:SOMMERVILLE", "79A:BELL"), true));
    list.add(new FileManDD.FieldSpec("408", "DEPOT CODE", "depotCode", "SET_OF_CODES", "304", "16", "", List.of("7M1:MEDICAL SUPPLIES", "7M4:SUBSISTENCE", "7M5:DRUGS"), true));
    list.add(new FileManDD.FieldSpec("409", "CONTAINER TYPE", "containerType", "SET_OF_CODES", "304", "17", "", List.of("CT:CARTON", "SA:SACK", "XX:OTHER"), true));
    list.add(new FileManDD.FieldSpec("410", "SUFFIX (664)", "suffix664", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("411", "TYPE TRANS (664)", "typeTrans664", "SET_OF_CODES", "200", "2", "", List.of("A:ESTABLISH NEW DEPARTMENT", "C:CHANGE", "D:DELETE", "A:ADD", "L:LABELS", "M:REPORT 039", "P:ISSUE BOOKS AND WORKDECKS", "X:EXPANDED NOMENCLATURE CATALOG"), true));
    list.add(new FileManDD.FieldSpec("412", "LEVEL (664)", "level664", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("413", "SEQUENCE (664)", "sequence664", "STRING", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("414", "FREQUENCY (664)", "frequency664", "SET_OF_CODES", "200", "5", "", List.of("M:MONTHLY", "Q:QUARTERLY", "0:DEFAULT"), false));
    list.add(new FileManDD.FieldSpec("415", "COPIES (664)", "copies664", "NUMBER", "200", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("416", "DECKS (664)", "decks664", "NUMBER", "200", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("417", "SUPPL ID (664)", "supplId664", "STRING", "200", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("418", "COST CENTER (664)", "costCenter664", "NUMBER", "200", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("419", "CONTROL POINT (664)", "controlPoint664", "STRING", "200", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "DEPT NO. (664)", "deptNo664", "STRING", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("421", "NON ADJ REASON CODE", "nonAdjReasonCode", "SET_OF_CODES", "201", "1", "", List.of("A:ISSUABLE TO NONISSUABLE", "B:NONISSUABLE TO ISSUABLE", "C:+ OR - NONISSUABLE", "D:RECALL ISSUABLE TO NON", "E:RELEASE NON TO ISSUABLE", "F:RECALL, RETURNS, CREDITS", "G:INVENTORY", "H:DAMAGE", "I:ERROR", "J:SURVEY"), true));
    list.add(new FileManDD.FieldSpec("422", "GL ACCOUNT CODE", "glAccountCode", "POINTER", "201", "2", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("423", "+ OR -", "or", "SET_OF_CODES", "201", "3", "", List.of("+:PLUS", "-:MINUS"), false));
    list.add(new FileManDD.FieldSpec("424", "QUANTITY (605)", "quantity605", "NUMBER", "201", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("425", "VALUE (605)", "value605", "NUMBER", "201", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("426", "QUAN/VAL ADJ REASON CODE", "quanValAdjReasonCode", "SET_OF_CODES", "201", "6", "", List.of("A:WAREHOUSE INVENTORY", "B:REPORT OF SURVEY", "C:DAMAGE", "E:ERRONEOUS INPUT", "F:RECALLS, RETURNS AND CREDITS"), true));
    list.add(new FileManDD.FieldSpec("427", "CHANGE ADJ REASON CODE", "changeAdjReasonCode", "SET_OF_CODES", "201", "7", "", List.of("A:CHANGE OF ISSUE", "C:CHANGE OF ISSUE TO NONISSUABLE", "D:CHANGE OF ISSUE-DROP", "E:CHANGE OF ISSUE-DIETETIC ONLY"), true));
    list.add(new FileManDD.FieldSpec("428", "COMMON NUMBER (607D)", "commonNumber607d", "STRING", "201", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("429", "SELLING COST", "sellingCost", "NUMBER", "201", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("430", "ORIGINAL TRANS CODE", "originalTransCode", "STRING", "201", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("500", "ISMS IDENTIFIER", "ismsIdentifier", "SET_OF_CODES", "50", "1", "", List.of("ISM:ISMS", "PSM:PRISM"), true));
    list.add(new FileManDD.FieldSpec("501", "ISMS TRANS DATE", "ismsTransDate", "DATE_FM", "50", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("502", "ISMS TRANS TIME", "ismsTransTime", "DATE_FM", "50", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503", "ISMS REFERENCE NO.", "ismsReferenceNo", "STRING", "50", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503.1", "ISMS SEQUENCE NUMBER", "ismsSequenceNumber", "NUMBER", "50", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503.2", "ISMS TOTAL SEQUENCE", "ismsTotalSequence", "NUMBER", "50", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "ISMS TRANS INT VER", "ismsTransIntVer", "NUMBER", "50", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("505", "NATIONAL STOCK NUMBER", "nationalStockNumber", "STRING", "50", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("506", "ISMS SEGMENT TYPE", "ismsSegmentType", "STRING", "50", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("507", "ISMS TRANS TERMINATOR", "ismsTransTerminator", "STRING", "50", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("515.85", "ISMS VENDOR STATE", "ismsVendorState", "STRING", "56", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("516", "SEGMENT 6 TYPE", "segment6Type", "STRING", "50", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "LINE COUNT", "lineCount", "NUMBER", "50", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521", "L/C REFERENCE NO.", "lCReferenceNo", "STRING", "50", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("530", "ISMS LINE ITEM", "ismsLineItem", "MULTIPLE", "52", "0", "", List.of(), false));
  }

  private static void addFields_423_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("550", "NX ITEMS", "nxItems", "MULTIPLE", "57", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("581", "ISMS COST CENTER", "ismsCostCenter", "NUMBER", "56", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("582", "ISMS FCP #", "ismsFcp", "NUMBER", "56", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("997", "APPROVED BY", "approvedBy", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("998", "AUTOMATIC TERMINATOR", "automaticTerminator", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "COMPLETED BY", "completedBy", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("999.1", "COMPLETED BY INITIALS", "completedByInitials", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.2", "USER LOGGED IN", "userLoggedIn", "POINTER", "TRANS", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.3", "VALIDATION CODE", "validationCode", "STRING", "8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.5", "VALIDATION VERSION", "validationVersion", "NUMBER", "8.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.7", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "8.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.8", "ESIG CODE", "esigCode", "STRING", "8.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "PAYMENT TYPE", "paymentType", "SET_OF_CODES", "21", "1", "", List.of("0:CHECK REPLENISHMENT", "1:CTP DIRECT DEPOSIT REPLENISHMENT", "2:CCD+ DIRECT DEPOSIT REPLENISHMENT"), true));
    list.add(new FileManDD.FieldSpec("1001", "ACCOUNT TYPE", "accountType", "SET_OF_CODES", "21", "2", "", List.of("C:CHECKING", "S:SAVINGS"), true));
    list.add(new FileManDD.FieldSpec("1002", "DEPOSITOR ACCOUNT NO.", "depositorAccountNo", "STRING", "21", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "ROUTING NO.", "routingNo", "STRING", "21", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "CHECK DIGIT", "checkDigit", "STRING", "21", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.01", "AGENCY CODE", "agencyCode", "STRING", "1005", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.02", "SUBAGENCY CODE", "subagencyCode", "STRING", "1005", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.03", "NAME CONTROL", "nameControl", "STRING", "1005", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.04", "SSN", "ssn", "STRING", "1005", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.05", "TYPE INDICATOR", "typeIndicator", "SET_OF_CODES", "1005", "5", "", List.of("0:DECREASE OR DELETION IN AMOUNT"), true));
    list.add(new FileManDD.FieldSpec("1005.06", "FILLER-14", "filler14", "STRING", "1005", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.07", "FILLER-2", "filler2", "STRING", "1005", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.08", "YEAR OF ORIGINAL OFFSET", "yearOfOriginalOffset", "STRING", "1005", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.09", "DMF PROGRAM YEAR", "dmfProgramYear", "STRING", "1005", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.11", "SUBAGENCY PRIORITY CODE", "subagencyPriorityCode", "STRING", "1005", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.12", "LAST NAME", "lastName", "STRING", "1005", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.13", "FIRST NAME", "firstName", "STRING", "1005", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.14", "AMOUNT (IRS)", "amountIrs", "NUMBER", "1005", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.15", "AGENCY INFORMATION", "agencyInformation", "STRING", "1005", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.16", "LOCAL CODE", "localCode", "STRING", "1005", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.17", "VA IDENT NO.", "vaIdentNo", "POINTER", "1005", "17", "412", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.18", "DELINQUENT DATE", "delinquentDate", "DATE_FM", "1005", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.19", "JUDGEMENT DEBT INDICATOR", "judgementDebtIndicator", "STRING", "1005", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.2", "MASTER FILE CODE", "masterFileCode", "NUMBER", "1005", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.21", "FILLER-54", "filler54", "STRING", "1005", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.22", "FILLER-12", "filler12", "STRING", "1005", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1006.01", "FILLER-52", "filler52", "STRING", "1006", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1006.02", "FILLER-15", "filler15", "STRING", "1006", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_423() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(360);
    addFields_423_0(list);
    addFields_423_1(list);
    addFields_423_2(list);
    addFields_423_3(list);
    addFields_423_4(list);
    return new FileManDD.FileSchema("423", "CALM/LOG CODE SHEET", "^PRCF(423,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(423) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String id,
      String stationNumber,
      String editTemplate,
      String transactionType,
      String transactionDate,
      String referenceNumber,
      String approvedBy,
      String completedBy,
      String deliveryMonth92160,
      String systemIdentifier,
      String deliveryDate920,
      String receivingStation,
      String controlPointNotAllowed,
      String documentNumber,
      String appropriationCode1,
      String accountCode,
      String fromSection,
      String toSection,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "423",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (id != null && !id.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, id);
      if (stationNumber != null && !stationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, stationNumber);
      if (editTemplate != null && !editTemplate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, editTemplate);
      if (transactionType != null && !transactionType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, transactionType);
      if (transactionDate != null && !transactionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, transactionDate);
      if (referenceNumber != null && !referenceNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, referenceNumber);
      if (approvedBy != null && !approvedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, approvedBy);
      if (completedBy != null && !completedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, completedBy);
      if (deliveryMonth92160 != null && !deliveryMonth92160.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, deliveryMonth92160);
      if (systemIdentifier != null && !systemIdentifier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, systemIdentifier);
      if (deliveryDate920 != null && !deliveryDate920.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, deliveryDate920);
      if (receivingStation != null && !receivingStation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, receivingStation);
      if (controlPointNotAllowed != null && !controlPointNotAllowed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, controlPointNotAllowed);
      if (documentNumber != null && !documentNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, documentNumber);
      if (appropriationCode1 != null && !appropriationCode1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, appropriationCode1);
      if (accountCode != null && !accountCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, accountCode);
      if (fromSection != null && !fromSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, fromSection);
      if (toSection != null && !toSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, toSection);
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
      return new State(id, "ZRS2", 203, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("zrs2-203-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("zrs2-203-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("zrs2-203-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ZRS2203Entity(EventSourcedEntityContext context) {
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

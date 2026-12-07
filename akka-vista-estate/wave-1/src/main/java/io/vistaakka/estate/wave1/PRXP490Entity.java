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
 *   Prefix: PRXP | Name: PRXP | ^DIC(9.4) IEN: 490 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 168 total ^DD fields) | Primary File: #442 (^PRC(442,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-prxp-490")
public class PRXP490Entity extends EventSourcedEntity<PRXP490Entity.State, PRXP490Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("442:^PRC(442,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "442";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 168;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("442", buildSchema_442());
    return Map.copyOf(map);
  }

  private static void addFields_442_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "METHOD OF PROCESSING", "methodOfProcessing", "POINTER", "0", "2", "442.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SPECIAL FUND CONTROL POINT", "specialFundControlPoint", "SET_OF_CODES", "0", "19", "", List.of("1:GENERAL POST FUNDS", "2:SUPPLY FUND", "3:CASCA", "4:CANTEEN"), false));
    list.add(new FileManDD.FieldSpec(".04", "INVOICE ADDRESS", "invoiceAddress", "STRING", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "2237 REFERENCE NUMBER", "f_05_2237ReferenceNumber", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PRIORITY OF 2237", "priorityOf2237", "SET_OF_CODES", "1", "9", "", List.of("EM:EMERGENCY", "SP:SPECIAL", "ST:STANDARD"), false));
    list.add(new FileManDD.FieldSpec(".07", "PRIMARY 2237", "primary2237", "POINTER", "0", "12", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ESTIMATED ORDER?", "estimatedOrder", "SET_OF_CODES", "7", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "DEPOT VOUCHER NO.", "depotVoucherNo", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "P.O. DATE", "pODate", "DATE_FM", "1", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "EMERGENCY ORDER?", "emergencyOrder", "SET_OF_CODES", "1", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "LOCAL PROCUREMENT REASON CODE", "localProcurementReasonCode", "POINTER", "1", "19", "443.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "EXPENDABLE/NONEXPENDABLE", "expendableNonexpendable", "SET_OF_CODES", "1", "18", "", List.of("E:EXPENDABLE", "N:NON-EXPENDABLE"), true));
    list.add(new FileManDD.FieldSpec(".5", "SUPPLY STATUS", "supplyStatus", "POINTER", "7", "1", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "PARTIAL", "partial", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "SUPPLY STATUS ORDER", "supplyStatusOrder", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "FISCAL STATUS ORDER", "fiscalStatusOrder", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FCP", "fcp", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.4", "APPROPRIATION", "appropriation", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COST CENTER", "costCenter", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.4", "OBLIGATION DATA", "obligationData", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBACCOUNT1", "subaccount1", "POINTER", "0", "6", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "SUBAMOUNT1", "subamount1", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUBACCOUNT2", "subaccount2", "POINTER", "0", "8", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "SUBAMOUNT2", "subamount2", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR", "vendor", "POINTER", "1", "1", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.1", "DEBTOR", "debtor", "POINTER", "1", "16", "412", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "REQUESTING SERVICE", "requestingService", "POINTER", "1", "2", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.3", "DIRECT DELIVERY PATIENT", "directDeliveryPatient", "POINTER", "1", "12", "440.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "SHIP TO", "shipTo", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "DELIVERY LOCATION", "deliveryLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "DELIVERY LOCATIONS/DATES", "deliveryLocationsDates", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VERBAL PURCHASE ORDER (Y/N)", "verbalPurchaseOrderYN", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("6.2", "CONFIRMATION COPY (Y/N)", "confirmationCopyYN", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("6.4", "F.O.B. POINT", "fOBPoint", "SET_OF_CODES", "1", "6", "", List.of("D:DESTINATION", "O:ORIGIN"), false));
    list.add(new FileManDD.FieldSpec("6.9", "ORIGINAL DELIVERY DATE", "originalDeliveryDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.2", "ESTIMATED COST", "estimatedCost", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE CODE", "sourceCode", "POINTER", "1", "7", "420.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "ASTR. FOR SOURCE CODE", "astrForSourceCode", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "PROPOSAL", "proposal", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "PURCHASE METHOD", "purchaseMethod", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "PROMPT PAYMENT TERMS", "promptPaymentTerms", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EST. SHIPPING AND/OR HANDLING", "estShippingAndOrHandling", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "EST. SHIPPING BOC", "estShippingBoc", "STRING", "23", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13.1", "EST. SHIPPING LINE ITEM NO.", "estShippingLineItemNo", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "GOV'T B/L NO.", "govTBLNo", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "SHIP VIA", "shipVia", "STRING", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "GBL P.O.NUMBER", "gblPONumber", "STRING", "12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DISCOUNT", "discount", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LINE ITEM COUNT", "lineItemCount", "NUMBER", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "PA/PPM/AUTHORIZED BUYER", "paPpmAuthorizedBuyer", "POINTER", "1", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("16.5", "VALIDATION CODE", "validationCode", "STRING", "12", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16.7", "VALIDATION VERSION", "validationVersion", "NUMBER", "12", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ESIG CODE", "esigCode", "STRING", "12", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PO PRINTED TIME", "poPrintedTime", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "EDI MESSAGE NO.", "ediMessageNo", "NUMBER", "12", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.6", "NEED SPECIAL HANDLING?", "needSpecialHandling", "SET_OF_CODES", "12", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("18.7", "TYPE OF SPECIAL HANDLING", "typeOfSpecialHandling", "POINTER", "12", "14", "443.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "AGENT ASSIGNED P.O.", "agentAssignedPO", "POINTER", "12", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DATE P.O. ASSIGNED", "datePOAssigned", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COMMENTS", "comments", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MONTH", "month", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "QUARTER", "quarter", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LAST DIGIT OF FISCAL YEAR", "lastDigitOfFiscalYear", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ADMINISTRATIVE CERTIFICATIONS", "administrativeCertifications", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REMARKS", "remarks", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BBFY", "bbfy", "DATE_FM", "23", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "OLD PO RECORD", "oldPoRecord", "POINTER", "23", "3", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NEW PO RECORD", "newPoRecord", "POINTER", "23", "4", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "END DATE FOR SERVICE ORDER", "endDateForServiceOrder", "DATE_FM", "23", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUTO ACCRUE", "autoAccrue", "SET_OF_CODES", "23", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "SUBSTATION", "substation", "POINTER", "23", "7", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AMOUNT", "amount", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ITEM", "item", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BOC", "boc", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "RFQ NBR", "rfqNbr", "STRING", "21", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DISPUTED", "disputed", "SET_OF_CODES", "23", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "PURCHASE CARD NUMBER", "purchaseCardNumber", "POINTER", "23", "8", "440.5", List.of(), true));
  }

  private static void addFields_442_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("47", "DELIVERY ORDER", "deliveryOrder", "SET_OF_CODES", "23", "10", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "TYPE OF ORDER", "typeOfOrder", "SET_OF_CODES", "23", "11", "", List.of("D:DELIVERY ORDER", "P:DETAILED PURCHASE CARD ORDER", "S:SIMPLIFED PURCHASE CARD ORDER"), false));
    list.add(new FileManDD.FieldSpec("50", "AMENDMENT", "amendment", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SORT GROUP", "sortGroup", "POINTER", "23", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CLASSIFICATION OF REQUEST", "classificationOfRequest", "POINTER", "23", "12", "410.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PCDO VENDOR", "pcdoVendor", "POINTER", "23", "14", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "RECEIVING REQUIRED?", "receivingRequired", "SET_OF_CODES", "23", "15", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("55", "PURCHASE CARD EXT. NO.", "purchaseCardExtNo", "STRING", "23", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PURCHASE CARD USER", "purchaseCardUser", "POINTER", "23", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "APPROVE RECONCILIATION USER", "approveReconciliationUser", "POINTER", "23", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "DATE RECONCILED", "dateReconciled", "DATE_FM", "23", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PURCHASE COST", "purchaseCost", "NUMBER", "23", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("61", "PURCHASE CARD HOLDER", "purchaseCardHolder", "POINTER", "23", "22", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PCDO 2237", "pcdo2237", "POINTER", "23", "23", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PROCESSING REQUIRED IN FISCAL", "processingRequiredInFiscal", "SET_OF_CODES", "24", "1", "", List.of("1:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "FREE TEXT VENDOR", "freeTextVendor", "STRING", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "INTERFACE PACKAGE PREFIX", "interfacePackagePrefix", "STRING", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DEPARTMENT NUMBER", "departmentNumber", "STRING", "17", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("71", "DOCUMENT IDENTIFIER CODE", "documentIdentifierCode", "STRING", "17", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("72", "ROUTING INDENTIFIER CODE", "routingIndentifierCode", "POINTER", "17", "3", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("72.4", "ACTIVITY ADDRESS CODE", "activityAddressCode", "STRING", "17", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DEPT.DESIGNATION (DEMAND CODE)", "deptDesignationDemandCode", "POINTER", "17", "4", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("73.4", "SPECIAL CODE", "specialCode", "STRING", "17", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "SIGNAL CODE", "signalCode", "STRING", "17", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "FUND CODE", "fundCode", "STRING", "17", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("76", "DISTRIBUTION CODE (OPTIONAL)", "distributionCodeOptional", "STRING", "17", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "PROJECT CODE", "projectCode", "STRING", "17", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "PRIORITY CODE", "priorityCode", "POINTER", "17", "9", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("79", "ADVICE CODE", "adviceCode", "POINTER", "17", "10", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("80", "MEDIA & STATUS CODE", "mediaStatusCode", "POINTER", "17", "11", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("81", "*SUPPLEMENTARY ADDRESS", "supplementaryAddress", "STRING", "17", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("82", "*SOURCE DEVIATION CODE", "sourceDeviationCode", "SET_OF_CODES", "17", "13", "", List.of("1:NOT AVAILABLE FROM MANDATORY SOURCE", "2:OUT OF STOCK-GSA/DEPOT", "3:EMERGENCY ORDER", "4:CANNOT MEET MINIMUM QTY", "5:QIR PENDING", "6:SHARED PROCUREMENT", "7:NONCONTRACT SOURCE,LOWER PRICE"), false));
    list.add(new FileManDD.FieldSpec("83", "REASON CODE", "reasonCode", "SET_OF_CODES", "17", "14", "", List.of("1:REGULAR", "2:RESUBMISSION OF REJECTS", "3:CALM BYPASS"), true));
    list.add(new FileManDD.FieldSpec("84", "*PAYABLE CODE", "payableCode", "SET_OF_CODES", "17", "15", "", List.of("A:REGULAR POSTED", "B:IMPREST FUND", "J:DONATED"), true));
    list.add(new FileManDD.FieldSpec("91", "TOTAL AMOUNT", "totalAmount", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "NET AMOUNT", "netAmount", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "LIQUIDATED AMOUNT", "liquidatedAmount", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "ACTUAL 1358 BALANCE", "actual1358Balance", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "FISCAL 1358 BALANCE", "fiscal1358Balance", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "ESTIMATED 1358 BALANCE", "estimated1358Balance", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96.5", "CONVERTED 1358", "converted1358", "SET_OF_CODES", "8", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("96.6", "AUTH. AMOUNT REMAINING", "authAmountRemaining", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96.7", "BULLETIN SENT", "bulletinSent", "SET_OF_CODES", "8", "6", "", List.of("1:SENT", "0:CLEAR SENT"), false));
    list.add(new FileManDD.FieldSpec("97", "PROMPT PAY TYPE", "promptPayType", "SET_OF_CODES", "12", "15", "", List.of("A:NORMAL", "C:CONTRACT", "D:DAIRY", "E:EXEMPT", "F:PROGRESS", "M:MEAT", "P:PRODUCE", "V:PRIME VENDOR", "X:MONEY MANAGEMENT EXEMPT - NORMAL"), true));
    list.add(new FileManDD.FieldSpec("101", "PAYABLE CODE", "payableCode2", "SET_OF_CODES", "18", "2", "", List.of("A:REGULAR POSTED", "B:IMPREST FUNDS", "J:DONATED"), false));
    list.add(new FileManDD.FieldSpec("102", "DOCUMENT IDENTIFIER/COMMON NO.", "documentIdentifierCommonNo", "STRING", "18", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.4", "REQUISITION NO.(SUPPLY)", "requisitionNoSupply", "STRING", "18", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.5", "ISSUE VOUCHER NO.(SUPPLY)", "issueVoucherNoSupply", "STRING", "18", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.6", "ISSUE VOUCHER NO.(FISCAL)", "issueVoucherNoFiscal", "STRING", "18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "LOG BATCH NO.(ACQUISITIONS)", "logBatchNoAcquisitions", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.5", "LOG ACQ.CODE SHEETS DONE?", "logAcqCodeSheetsDone", "SET_OF_CODES", "18", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("104", "LOG CODE SHEETS SENT BY", "logCodeSheetsSentBy", "POINTER", "18", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "LOG CODE SH. VALIDATION CODE", "logCodeShValidationCode", "STRING", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.5", "LOG CS VALIDATION VERSION", "logCsValidationVersion", "NUMBER", "18", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.7", "LOG CS ESIG CODE", "logCsEsigCode", "STRING", "18", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "DATE SIGNED", "dateSigned", "DATE_FM", "18", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.4", "SUPPLY FUND ORDER OBLIGATED?", "supplyFundOrderObligated", "SET_OF_CODES", "18", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "RELEASING FACILITY NUMBER", "releasingFacilityNumber", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "CASCA PROJECT NO.", "cascaProjectNo", "STRING", "18", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CASCA TRANS TYPE", "cascaTransType", "STRING", "18", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "ISMS ORDER NO.", "ismsOrderNo", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ISMS BATCH NO.", "ismsBatchNo", "STRING", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "ISMS CODE SHEETS DONE?", "ismsCodeSheetsDone", "SET_OF_CODES", "21", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("113", "ISMS CODE SHEETS SENT BY", "ismsCodeSheetsSentBy", "POINTER", "21", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ISMS CODE SH. VALIDATION CODE", "ismsCodeShValidationCode", "STRING", "21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.5", "ISMS VALIDATION VERSION", "ismsValidationVersion", "NUMBER", "21", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.7", "ISMS ESIG CODE", "ismsEsigCode", "STRING", "21", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "ISMS DATE SIGNED", "ismsDateSigned", "DATE_FM", "21", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "DO YOU WANT TO SEND THIS EDI?", "doYouWantToSendThisEdi", "SET_OF_CODES", "12", "16", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("117", "REASON NOT COMPETED", "reasonNotCompeted", "POINTER", "25", "1", "420.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "NUMBER OF OFFERS", "numberOfOffers", "NUMBER", "25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "PRE AWARD SYNOPSIS", "preAwardSynopsis", "SET_OF_CODES", "25", "3", "", List.of("Y:ORDER SUBMITTED TO FED. BUS. OPS.", "N:ORDER NOT SUBMITTED TO FED. BUS. OPS."), false));
    list.add(new FileManDD.FieldSpec("120", "ALTERNATIVE ADVERTISING", "alternativeAdvertising", "SET_OF_CODES", "25", "4", "", List.of("Y:ALTERNATIVE ADVERTISING USED", "N:NO ATERNATIVE ADVERTISING USED"), false));
    list.add(new FileManDD.FieldSpec("121", "SOLICITATION PROCEDURE", "solicitationProcedure", "POINTER", "25", "5", "420.52", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "EVALUATED PREFERENCE", "evaluatedPreference", "POINTER", "25", "6", "420.54", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "FUNDING AGENCY CODE", "fundingAgencyCode", "STRING", "25", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "FUNDING AGENCY OFFICE CODE", "fundingAgencyOfficeCode", "STRING", "25", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "MULTIYEAR", "multiyear", "SET_OF_CODES", "25", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("126", "EPA DESIGNATED PRODUCT", "epaDesignatedProduct", "POINTER", "25", "10", "420.55", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "CONTRACT BUNDLING", "contractBundling", "SET_OF_CODES", "25", "11", "", List.of("A:BUNDLING WAS MISSION CRITICAL", "B:BUNDLING BASED ON A-76", "C:REQS. BUNDLED BY OTHER REASONS", "D:NOT BUNDLED"), false));
  }

  private static void addFields_442_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("128", "EXTENT COMPETED", "extentCompeted", "POINTER", "25", "12", "420.53", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PERF. BASED SERVICE CONTRACT", "perfBasedServiceContract", "SET_OF_CODES", "25", "13", "", List.of("NA:THIS IS NOT A SERVICE CONTRACT", "Y:FOR THIS CONTRACT 50% OR MORE IS PERF. BASED", "N:FOR THIS CONTRACT 50% OR LESS IS PERF. BASED"), false));
    list.add(new FileManDD.FieldSpec("130", "CLINGER COHEN", "clingerCohen", "SET_OF_CODES", "25", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("131", "PLACE OF PERF. THIS STATION?", "placeOfPerfThisStation", "SET_OF_CODES", "25", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("132", "PLACE OF PERFORMANCE", "placeOfPerformance", "STRING", "25", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "SEND TO FPDS?", "sendToFpds", "SET_OF_CODES", "25", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("500.01", "BILL #", "bill", "STRING", "AR", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("501", "CERTIFIED P.O.", "certifiedPO", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_442() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(168);
    addFields_442_0(list);
    addFields_442_1(list);
    addFields_442_2(list);
    return new FileManDD.FileSchema("442", "PROCUREMENT & ACCOUNTING TRANSACTIONS", "^PRC(442,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(442) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String purchaseOrderNumber,
      String methodOfProcessing,
      String fcp,
      String appropriation,
      String costCenter,
      String subaccount1,
      Double subamount1,
      String subaccount2,
      Double subamount2,
      String deliveryDate,
      Double estimatedCost,
      String primary2237,
      Double estShippingAndOrHandling,
      Double lineItemCount,
      Double totalAmount,
      Double netAmount,
      Double liquidatedAmount,
      Double estShippingLineItemNo,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "442",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (purchaseOrderNumber != null && !purchaseOrderNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, purchaseOrderNumber);
      if (methodOfProcessing != null && !methodOfProcessing.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, methodOfProcessing);
      if (fcp != null && !fcp.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, fcp);
      if (appropriation != null && !appropriation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, appropriation);
      if (costCenter != null && !costCenter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, costCenter);
      if (subaccount1 != null && !subaccount1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, subaccount1);
      if (subamount1 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(subamount1));
      if (subaccount2 != null && !subaccount2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, subaccount2);
      if (subamount2 != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(subamount2));
      if (deliveryDate != null && !deliveryDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, deliveryDate);
      if (estimatedCost != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(estimatedCost));
      if (primary2237 != null && !primary2237.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, primary2237);
      if (estShippingAndOrHandling != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(estShippingAndOrHandling));
      if (lineItemCount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, String.valueOf(lineItemCount));
      if (totalAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(totalAmount));
      if (netAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, String.valueOf(netAmount));
      if (liquidatedAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(liquidatedAmount));
      if (estShippingLineItemNo != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(estShippingLineItemNo));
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
      return new State(id, "PRXP", 490, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prxp-490-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prxp-490-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prxp-490-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRXP490Entity(EventSourcedEntityContext context) {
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

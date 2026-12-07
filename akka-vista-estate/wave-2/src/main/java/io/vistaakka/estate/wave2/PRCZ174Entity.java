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
 *   Prefix: PRCZ | Name: IFCAP ACCOUNTS RECEIVABLE | ^DIC(9.4) IEN: 174 | Wave: 2
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 228 total ^DD fields) | Primary File: #430 (^PRCA(430,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-prcz-174")
public class PRCZ174Entity extends EventSourcedEntity<PRCZ174Entity.State, PRCZ174Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("430:^PRCA(430,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "430";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 228;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("430", buildSchema_430());
    return Map.copyOf(map);
  }

  private static void addFields_430_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NO.", "billNo", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LAST INTEREST CHARGE DATE", "lastInterestChargeDate", "DATE_FM", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LAST ADMIN CHARGE DATE", "lastAdminChargeDate", "DATE_FM", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "LAST PENALTY CHARGE DATE", "lastPenaltyChargeDate", "DATE_FM", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CATEGORY", "category", "POINTER", "0", "2", "430.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ORIGINAL AMOUNT", "originalAmount", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "GL NO.", "glNo", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "BILL RESULTING FROM", "billResultingFrom", "POINTER", "0", "5", "430.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "PATIENT", "patient", "POINTER", "0", "7", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "CURRENT STATUS", "currentStatus", "POINTER", "0", "8", "430.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "DEBTOR", "debtor", "POINTER", "0", "9", "340", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "DATE BILL PREPARED", "dateBillPrepared", "DATE_FM", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "CURRENT BALANCE", "currentBalance", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SITE", "site", "POINTER", "0", "12", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AGENT CASHIER", "agentCashier", "POINTER", "0", "13", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "ACCOUNT RECEIVABLE SECTION", "accountReceivableSection", "POINTER", "0", "6", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE STATUS UPDATED", "dateStatusUpdated", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATUS REMARK", "statusRemark", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.1", "TYPE OF CARE", "typeOfCare", "POINTER", "0", "16", "430.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "DATE CALM DONE", "dateCalmDone", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "STATUS UPDATED BY", "statusUpdatedBy", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "APPROPRIATION SYMBOL", "appropriationSymbol", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SECONDARY INSURANCE CARRIER", "secondaryInsuranceCarrier", "POINTER", "0", "19", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "TERTIARY INSURANCE CARRIER", "tertiaryInsuranceCarrier", "POINTER", "0", "20", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "SEGMENT", "segment", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "HOLD LETTER DATE", "holdLetterDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "HOLD LETTER REASON", "holdLetterReason", "SET_OF_CODES", "1", "2", "", List.of("L:PERSONAL LETTER", "P:PHONE CALL", "V:PERSONAL VISIT", "O:OTHERS"), false));
    list.add(new FileManDD.FieldSpec("23", "HOLD LETTER COMMENTS", "holdLetterComments", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE RETURNED TO SERVICE", "dateReturnedToService", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "RETURNED BY", "returnedBy", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "AMENDED DATE", "amendedDate", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AMENDED BY", "amendedBy", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AMENDED AMOUNT", "amendedAmount", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "FISCAL COMMENTS (RETURN)", "fiscalCommentsReturn", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "SERVICE COMMENTS (AMEND)", "serviceCommentsAmend", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "REPAYMENT PLAN DATE", "repaymentPlanDate", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "*DAY OF MON. PAYMENT DUE", "dayOfMonPaymentDue", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "*REPAYMENT AMOUNT DUE", "repaymentAmountDue", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "*NUMBER OF PAYMENTS", "numberOfPayments", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "AR REPAYMENT PLAN", "arRepaymentPlan", "POINTER", "4", "5", "340.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "*REPAYMENT DUE DATES", "repaymentDueDates", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DATE ACCOUNT ACTIVATED", "dateAccountActivated", "DATE_FM", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "LETTER1", "letter1", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "LETTER2", "letter2", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LETTER3", "letter3", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "REFERRAL DATE", "referralDate", "DATE_FM", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "REFERRAL CODE", "referralCode", "SET_OF_CODES", "6", "5", "", List.of("RC:REGIONAL COUNSEL", "DOJ:DEPT.OF JUSTICE", "DC:REGIONAL COUNSEL"), false));
    list.add(new FileManDD.FieldSpec("66", "REFERRAL AMOUNT", "referralAmount", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "LAST INT/ADM CHARGE DATE", "lastIntAdmChargeDate", "DATE_FM", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "LETTER4", "letter4", "DATE_FM", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.1", "LAST LETTER DATE", "lastLetterDate", "DATE_FM", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.2", "RE-REFERRAL DATE", "reReferralDate", "DATE_FM", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.3", "RETURNED DATE BY RC/DOJ", "returnedDateByRcDoj", "DATE_FM", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.4", "REFERRAL DATE TO COWC", "referralDateToCowc", "DATE_FM", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.5", "REFERRED AMOUNT TO COWC", "referredAmountToCowc", "NUMBER", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.6", "IRS OFFSET LETTER", "irsOffsetLetter", "DATE_FM", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.7", "DATE FORWARDED TO IRS", "dateForwardedToIrs", "DATE_FM", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.8", "IRS PRINCIPAL BALANCE", "irsPrincipalBalance", "NUMBER", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.9", "IRS INTEREST BALANCE", "irsInterestBalance", "NUMBER", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.91", "IRS ADMIN. BALANCE", "irsAdminBalance", "NUMBER", "6", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.92", "ORIGINAL IRS LETTER AMOUNT", "originalIrsLetterAmount", "NUMBER", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.93", "ORIGINAL IRS OFFSET AMOUNT", "originalIrsOffsetAmount", "NUMBER", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68.94", "REFERRAL REASON CODE", "referralReasonCode", "SET_OF_CODES", "6", "22", "", List.of("1:LITIGATION ISSUES", "2:VET NOT RESP FOR COST OF CARE", "3:REFUSAL TO PAY GOV HOSPITAL", "4:VETERAN PAID DIRECTLY", "5:MCCR REF WITH RC CONSENT"), true));
    list.add(new FileManDD.FieldSpec("68.95", "REFERRAL COMMENT", "referralComment", "STRING", "6", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("69", "OVER LETTER3", "overLetter3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DELINQUENT DAYS", "delinquentDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "PRINCIPAL BALANCE", "principalBalance", "NUMBER", "7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("72", "INTEREST BALANCE", "interestBalance", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "ADMINISTRATIVE COST BALANCE", "administrativeCostBalance", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "MARSHAL FEE", "marshalFee", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "COURT COST", "courtCost", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "TOTAL PAID PRINCIPAL", "totalPaidPrincipal", "NUMBER", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "TOTAL PAID INTEREST", "totalPaidInterest", "NUMBER", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "TOTAL PAID ADMINISTRATIVE COST", "totalPaidAdministrativeCost", "NUMBER", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.1", "TOTAL PAID MARSHAL FEE", "totalPaidMarshalFee", "NUMBER", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.12", "OUTSTANDING PB", "outstandingPb", "NUMBER", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.13", "OUTSTANDING IB", "outstandingIb", "NUMBER", "7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.14", "OUTSTANDING AB", "outstandingAb", "NUMBER", "7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.15", "OUTSTANDING MF", "outstandingMf", "NUMBER", "7", "15", "", List.of(), false));
  }

  private static void addFields_430_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79.16", "OUTSTANDING CC", "outstandingCc", "NUMBER", "7", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.17", "EXCESS PAYMENT AMOUNT", "excessPaymentAmount", "NUMBER", "7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.18", "REFUNDED AMOUNT", "refundedAmount", "NUMBER", "7", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.19", "REFUNDED DATE", "refundedDate", "DATE_FM", "7", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2", "TOTAL PAID COURT COST", "totalPaidCourtCost", "NUMBER", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.21", "REFUNDED BY", "refundedBy", "POINTER", "7", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "IRS LOCATION COST", "irsLocationCost", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CREDIT REP. COST", "creditRepCost", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "DMV LOCATION COST", "dmvLocationCost", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83.1", "DMV LOCATION CHECK", "dmvLocationCheck", "SET_OF_CODES", "8", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("84", "CONSUMER REP. AGENCY COST", "consumerRepAgencyCost", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "POSTAL LOCATION COST", "postalLocationCost", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "ABLE TO PAY", "ableToPay", "SET_OF_CODES", "8", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "ABLE TO LOCATE", "ableToLocate", "SET_OF_CODES", "8", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "POSTAL LOC.DATE SENT", "postalLocDateSent", "DATE_FM", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "POSTAL LOC.DATE RECEIVED", "postalLocDateReceived", "DATE_FM", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.1", "IRS ABLE TO LOCATE", "irsAbleToLocate", "SET_OF_CODES", "8", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89.2", "IRS LOC. DATE SENT", "irsLocDateSent", "DATE_FM", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.3", "IRS LOC. DATE RECEIVED", "irsLocDateReceived", "DATE_FM", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.4", "CREDIT REP. ABLE TO PAY", "creditRepAbleToPay", "SET_OF_CODES", "8", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89.5", "CREDIT REPT. DATE SENT", "creditReptDateSent", "DATE_FM", "8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.6", "CREDIT REP. DATE RECEIVED", "creditRepDateReceived", "DATE_FM", "8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.7", "PATIENT FOLDER REVIEWED", "patientFolderReviewed", "SET_OF_CODES", "8", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89.8", "DATE FOLDER REVIEWED", "dateFolderReviewed", "DATE_FM", "8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "APPROVED BY (FISCAL)", "approvedByFiscal", "POINTER", "9", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "AR ELECTRONIC SIGNATURE", "arElectronicSignature", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "AR DATE SIGNED", "arDateSigned", "DATE_FM", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "AR APPR.OFFICIAL'S TITLE", "arApprOfficialSTitle", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "APPROVED BY (BILLING)", "approvedByBilling", "POINTER", "9", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "PREVIOUS STATUS", "previousStatus", "POINTER", "9", "6", "430.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "APPROVED DATE (SERVICE)", "approvedDateService", "DATE_FM", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "PROCESSED BY (SERVICE)", "processedByService", "POINTER", "9", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "FORM TYPE", "formType", "SET_OF_CODES", "100", "1", "", List.of("1:1081", "2:1080", "3:1114"), true));
    list.add(new FileManDD.FieldSpec("101", "SERVICE", "service", "POINTER", "100", "2", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "VOUCHER NUMBER", "voucherNumber", "STRING", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "DESCRIPTION", "description", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "BILLING AGENCY", "billingAgency", "POINTER", "100", "7", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "AGENCY LOCATION CODE (ALC)", "agencyLocationCodeAlc", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "DOCUMENT NUMBER", "documentNumber", "NUMBER", "100", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "APPROVING OFFICIAL (SERVICE)", "approvingOfficialService", "POINTER", "104", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "ELECTRONIC SIGNATURE", "electronicSignature", "STRING", "104", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "DATE SIGNED (APPROVED)", "dateSignedApproved", "DATE_FM", "104", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "APPR. OFFICIAL'S TITLE", "apprOfficialSTitle", "STRING", "104", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "DATE SENT TO DMC", "dateSentToDmc", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "DMC PRINCIPAL BALANCE", "dmcPrincipalBalance", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "DMC INTEREST BALANCE", "dmcInterestBalance", "NUMBER", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DMC ADMIN BALANCE", "dmcAdminBalance", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "DMC Debt Valid", "dmcDebtValid", "SET_OF_CODES", "12.1", "1", "", List.of("Y:YES", "N:NO", "P:PENDING"), false));
    list.add(new FileManDD.FieldSpec("126", "DMC Debt Valid Edited By", "dmcDebtValidEditedBy", "POINTER", "12.1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "DMC Debt Valid Edited Date", "dmcDebtValidEditedDate", "DATE_FM", "12.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "MEDICARE CONT. ADJUSTMENT", "medicareContAdjustment", "NUMBER", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "MEDICARE UNREIMBURSABLE", "medicareUnreimbursable", "NUMBER", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "DATE BILL REFERRED TO TOP", "dateBillReferredToTop", "DATE_FM", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "TOP REFUND STATUS", "topRefundStatus", "SET_OF_CODES", "14", "2", "", List.of("1:REFUND", "2:REFUND TRANSMITTED", "3:REVERSAL", "4:REVERSAL TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("143", "TOP TRACE NUMBER", "topTraceNumber", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "TOP REFUND YEAR", "topRefundYear", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "DATE BILL REFERRED TO TCSP", "dateBillReferredToTcsp", "DATE_FM", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "TCSP RECALL FLAG", "tcspRecallFlag", "SET_OF_CODES", "15", "2", "", List.of("1:CROSS-SERVICING RECALL SET"), false));
    list.add(new FileManDD.FieldSpec("153", "TCSP RECALL EFF. DATE", "tcspRecallEffDate", "DATE_FM", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "TCSP RECALL REASON", "tcspRecallReason", "SET_OF_CODES", "15", "4", "", List.of("01:DEBT REFERRED IN ERROR", "07:AGENCY IS FORGIVING DEBT", "08:AGENCY CAN COLLECT THROUGH INTERNAL OFFSET", "15:DEBTOR WAS INCORRECTLY ASSOCIATED WITH THE DEBT", "03:BANKRUPTCY", "05:DEBTOR DISABLED", "06:DEBTOR DECEASED"), false));
    list.add(new FileManDD.FieldSpec("155", "RECALL AMOUNT", "recallAmount", "NUMBER", "15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "ORIGINAL DATE REFERRED TO TCSP", "originalDateReferredToTcsp", "DATE_FM", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "STOP TCSP REFERRAL FLAG", "stopTcspReferralFlag", "SET_OF_CODES", "15", "7", "", List.of("1:STOP TCSP REFERRAL SET"), false));
    list.add(new FileManDD.FieldSpec("158", "STOP TCSP REFERRAL EFF. DATE", "stopTcspReferralEffDate", "DATE_FM", "15", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("159", "STOP TCSP REFERRAL REASON", "stopTcspReferralReason", "SET_OF_CODES", "15", "9", "", List.of("B:BANKRUPTCY", "W:WAIVER", "O:OTHER", "R:REJECTED BY CROSS-SERVICING"), false));
    list.add(new FileManDD.FieldSpec("159.1", "STOP TCSP REFERRAL COMMENT", "stopTcspReferralComment", "STRING", "15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.2", "TCSP CASE RECALL FLAG", "tcspCaseRecallFlag", "SET_OF_CODES", "15", "11", "", List.of("1:CROSS-SERVICING CASE RECALL SET"), false));
    list.add(new FileManDD.FieldSpec("159.3", "TCSP CASE RECALL EFF. DATE", "tcspCaseRecallEffDate", "DATE_FM", "15", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.4", "TCSP CASE RECALL REASON", "tcspCaseRecallReason", "SET_OF_CODES", "15", "13", "", List.of("15:DEBTOR WAS INCORRECTLY ASSOCIATED WITH THE DEBT"), false));
    list.add(new FileManDD.FieldSpec("159.5", "TCSP GENDER", "tcspGender", "SET_OF_CODES", "15", "14", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("159.9", "TCSP RE-REFERRAL", "tcspReReferral", "MULTIPLE", "15.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "TCSP TIN", "tcspTin", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "TCSP DEBTOR NAME", "tcspDebtorName", "STRING", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "TCSP DELINQUENCY DATE", "tcspDelinquencyDate", "DATE_FM", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "TCSP DEBTOR ADDRESS, LINE 1", "tcspDebtorAddressLine1", "STRING", "16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "TCSP DEBTOR ADDRESS, LINE 2", "tcspDebtorAddressLine2", "STRING", "16", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "TCSP DEBTOR ADDRESS, CITY", "tcspDebtorAddressCity", "STRING", "16", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "TCSP DEBTOR ADDRESS, STATE", "tcspDebtorAddressState", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "TCSP DEBTOR ZIP CODE", "tcspDebtorZipCode", "STRING", "16", "8", "", List.of(), false));
  }

  private static void addFields_430_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("169", "ORIGINAL TCSP AMOUNT", "originalTcspAmount", "NUMBER", "16", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.1", "CURRENT TCSP AMOUNT", "currentTcspAmount", "NUMBER", "16", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.2", "TCSP DEBTOR PHONE", "tcspDebtorPhone", "STRING", "16", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.3", "TCSP COUNTRY CODE", "tcspCountryCode", "POINTER", "16", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.4", "TCSP DOB", "tcspDob", "DATE_FM", "16", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "CS ADJ TRANS NUMBER", "csAdjTransNumber", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172", "REJECT DATE", "rejectDate", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "DUE PROCESS NOTIFICATION FLAG", "dueProcessNotificationFlag", "SET_OF_CODES", "20", "3", "", List.of("1:YES, CHECK FOR DPN"), false));
    list.add(new FileManDD.FieldSpec("174", "DUE PROCESS REQUEST DATE", "dueProcessRequestDate", "DATE_FM", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "DUE PROCESS LETTER PRINT DATE", "dueProcessLetterPrintDate", "DATE_FM", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176", "DUE PROCESS REFERRAL DATE", "dueProcessReferralDate", "DATE_FM", "20", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177", "DUE PROCESS ERROR DATE", "dueProcessErrorDate", "DATE_FM", "20", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "DUE PROCESS ERROR CODES", "dueProcessErrorCodes", "STRING", "20", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191", "SEND TCSP RECORD 1", "sendTcspRecord1", "SET_OF_CODES", "19", "1", "", List.of("1:SEND 1 ACTION U"), false));
    list.add(new FileManDD.FieldSpec("192", "SEND TCSP RECORD 2", "sendTcspRecord2", "SET_OF_CODES", "19", "2", "", List.of("1:SEND 2 ACTION U"), false));
    list.add(new FileManDD.FieldSpec("193", "SEND TCSP RECORD 2A", "sendTcspRecord2a", "SET_OF_CODES", "19", "3", "", List.of("1:SEND 2A ACTION U"), false));
    list.add(new FileManDD.FieldSpec("194", "SEND TCSP RECORD 2C", "sendTcspRecord2c", "SET_OF_CODES", "19", "4", "", List.of("1:SEND 2C ACTION A"), false));
    list.add(new FileManDD.FieldSpec("199.2", "STOP INTEREST ADMIN CALC", "stopInterestAdminCalc", "SET_OF_CODES", "19", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "RECEIVABLE CODE", "receivableCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.2", "TYPE OF BILL", "typeOfBill", "STRING", "200", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "BEGINNING BUDGET FY", "beginningBudgetFy", "STRING", "11", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "ENDING BUDGET FY", "endingBudgetFy", "STRING", "11", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "FUND", "fund", "STRING", "11", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("204", "ADMIN OFFICE", "adminOffice", "SET_OF_CODES", "11", "18", "", List.of("10:VHA", "20:VBA", "30:NCS"), false));
    list.add(new FileManDD.FieldSpec("205", "ORGANIZATIONAL CTRL POINT", "organizationalCtrlPoint", "STRING", "11", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "FCP/PROJ", "fcpProj", "STRING", "11", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("239", "INSURED NAME", "insuredName", "STRING", "202", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "INSURED SEX", "insuredSex", "SET_OF_CODES", "202", "2", "", List.of("M:MALE", "F:FEMALE", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("241", "PT RELATIONSHIP", "ptRelationship", "STRING", "202", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "CERT SSN HIC ID NO.", "certSsnHicIdNo", "STRING", "202", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "GROUP NAME", "groupName", "STRING", "202", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "GROUP NUMBER", "groupNumber", "STRING", "202", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "EMPLOYEE INFORMATION DATA", "employeeInformationData", "STRING", "202", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "EMPLOYMENT STATUS CODE", "employmentStatusCode", "STRING", "202", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "EMPLOYER NAME", "employerName", "STRING", "202", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "EMPLOYEE ID NUMBER", "employeeIdNumber", "STRING", "202", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("249", "EMPLOYER LOCATION", "employerLocation", "STRING", "202", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "CONTROL POINT", "controlPoint", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "COST CENTER", "costCenter", "STRING", "11", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("252", "SUB COST CENTER", "subCostCenter", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "BOC (SUB ACCOUNT)", "bocSubAccount", "STRING", "11", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("254", "SUB BOC", "subBoc", "STRING", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "REVENUE SOURCE", "revenueSource", "POINTER", "11", "6", "347.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("255.1", "RSC (CALC FOR ACCRUED BILLS)", "rscCalcForAccruedBills", "STRING", "11", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "SUB-REV SOURCE", "subRevSource", "STRING", "11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("257", "STATION", "station", "STRING", "11", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("258", "FEDERAL/NON-FEDERAL/EMPLOYEE", "federalNonFederalEmployee", "SET_OF_CODES", "11", "9", "", List.of("0:FEDERAL", "1:NON-FEDERAL", "2:EMPLOYEE"), false));
    list.add(new FileManDD.FieldSpec("259", "REFUND/REIBURSMENT", "refundReibursment", "SET_OF_CODES", "11", "10", "", List.of("01:REFUND", "02:REIMBURSEMENT", "3:SF REIBURSMENT", "4:SF REFUND", "24:INELIG. HEALTH", "09:GENERAL FUND", "20:EMPLOYEE", "50:TORT FEASOR"), false));
    list.add(new FileManDD.FieldSpec("260", "SAT STATION", "satStation", "STRING", "11", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "JOB NUMBER", "jobNumber", "STRING", "11", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "XPROGAM", "xprogam", "STRING", "11", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "REPORTING CATEGORY", "reportingCategory", "STRING", "11", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "FMS LINE NUMBER", "fmsLineNumber", "STRING", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "VENDOR ID", "vendorId", "STRING", "11", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "FMS TRANSMISSION DATE", "fmsTransmissionDate", "DATE_FM", "203", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "RETURNED DATE", "returnedDate", "DATE_FM", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "RETURN REASON CODE", "returnReasonCode", "POINTER", "30", "2", "430.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "COMPROMISE INDICATOR", "compromiseIndicator", "SET_OF_CODES", "30", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("304", "COMPROMISE AMOUNT", "compromiseAmount", "NUMBER", "30", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "CLOSED DATE", "closedDate", "DATE_FM", "30", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "BANKRUPTCY DATE", "bankruptcyDate", "DATE_FM", "30", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "DATE OF DEATH", "dateOfDeath", "DATE_FM", "30", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "DATE OF DISSOLUTION", "dateOfDissolution", "DATE_FM", "30", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "REMOVED FROM RECONCILATION?", "removedFromReconcilation", "SET_OF_CODES", "30", "9", "", List.of("0:no, not removed", "1:yes, removed"), false));
    list.add(new FileManDD.FieldSpec("310", "REC ORIGINAL TCSP AMOUNT", "recOriginalTcspAmount", "NUMBER", "30", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "REC CURRENT TCSP AMOUNT", "recCurrentTcspAmount", "NUMBER", "30", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "REC TCSP RECALL EFF. DATE", "recTcspRecallEffDate", "DATE_FM", "30", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313", "TCSP AGENCY DEBT ID LAST 2", "tcspAgencyDebtIdLast2", "STRING", "21", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_430() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(228);
    addFields_430_0(list);
    addFields_430_1(list);
    addFields_430_2(list);
    return new FileManDD.FileSchema("430", "ACCOUNTS RECEIVABLE", "^PRCA(430,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(430) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String billNo,
      String category,
      Double originalAmount,
      String glNo,
      String billResultingFrom,
      String accountReceivableSection,
      String patient,
      String currentStatus,
      String debtor,
      String dateBillPrepared,
      String dateCalmDone,
      String fm12,
      String agentCashier,
      String dateStatusUpdated,
      String statusRemark,
      String typeOfCare,
      String statusUpdatedBy,
      String appropriationSymbol,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "430",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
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
      if (billNo != null && !billNo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, billNo);
      if (category != null && !category.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, category);
      if (originalAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(originalAmount));
      if (glNo != null && !glNo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, glNo);
      if (billResultingFrom != null && !billResultingFrom.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, billResultingFrom);
      if (accountReceivableSection != null && !accountReceivableSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, accountReceivableSection);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, patient);
      if (currentStatus != null && !currentStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, currentStatus);
      if (debtor != null && !debtor.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, debtor);
      if (dateBillPrepared != null && !dateBillPrepared.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, dateBillPrepared);
      if (dateCalmDone != null && !dateCalmDone.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dateCalmDone);
      if (fm12 != null && !fm12.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, fm12);
      if (agentCashier != null && !agentCashier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, agentCashier);
      if (dateStatusUpdated != null && !dateStatusUpdated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, dateStatusUpdated);
      if (statusRemark != null && !statusRemark.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, statusRemark);
      if (typeOfCare != null && !typeOfCare.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, typeOfCare);
      if (statusUpdatedBy != null && !statusUpdatedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, statusUpdatedBy);
      if (appropriationSymbol != null && !appropriationSymbol.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, appropriationSymbol);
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
      return new State(id, "PRCZ", 174, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prcz-174-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prcz-174-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prcz-174-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRCZ174Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: PRCA | Name: ACCOUNTS RECEIVABLE | ^DIC(9.4) IEN: 261 | Wave: 2
 *   Owned FileMan Files: 61 (61 with live ^DD schemas, 1049 total ^DD fields) | Primary File: #346 (^RC(346,)
 *   Mapped RPCs: 1 | MUMPS Routines: 781
 */
@Component(id = "vista-prca-261")
public class PRCA261Entity extends EventSourcedEntity<PRCA261Entity.State, PRCA261Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("340:^RCD(340,", "340.5:^RCRP(340.5,", "340.501:^RCRP(340.501,", "340.7:^RCSTAT(340.7,", "341:^RC(341,", "341.1:^RC(341.1,", "342:^RC(342,", "342.1:^RC(342.1,", "342.2:^RC(342.2,", "342.3:^RC(342.3,", "343:^RC(343,", "344:^RCY(344,", "344.1:^RCY(344.1,", "344.2:^RCY(344.2,", "344.3:^RCY(344.3,", "344.31:^RCY(344.31,");
  public static final List<String> MAPPED_RPCS = List.of("RCTAS 835EFT");
  public static final String PRIMARY_FILE_NUM = "346";
  public static final int DD_FILES_TYPED = 61;
  public static final int DD_FIELDS_TYPED = 1049;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("340", buildSchema_340());
    map.put("340.5", buildSchema_340_5());
    map.put("340.501", buildSchema_340_501());
    map.put("340.7", buildSchema_340_7());
    map.put("341", buildSchema_341());
    map.put("341.1", buildSchema_341_1());
    map.put("342", buildSchema_342());
    map.put("342.1", buildSchema_342_1());
    map.put("342.2", buildSchema_342_2());
    map.put("342.3", buildSchema_342_3());
    map.put("343", buildSchema_343());
    map.put("344", buildSchema_344());
    map.put("344.1", buildSchema_344_1());
    map.put("344.2", buildSchema_344_2());
    map.put("344.3", buildSchema_344_3());
    map.put("344.31", buildSchema_344_31());
    map.put("344.4", buildSchema_344_4());
    map.put("344.49", buildSchema_344_49());
    map.put("344.5", buildSchema_344_5());
    map.put("344.6", buildSchema_344_6());
    map.put("344.61", buildSchema_344_61());
    map.put("344.62", buildSchema_344_62());
    map.put("344.7", buildSchema_344_7());
    map.put("344.71", buildSchema_344_71());
    map.put("344.72", buildSchema_344_72());
    map.put("344.73", buildSchema_344_73());
    map.put("344.74", buildSchema_344_74());
    map.put("344.9", buildSchema_344_9());
    map.put("344.91", buildSchema_344_91());
    map.put("345", buildSchema_345());
    map.put("345.1", buildSchema_345_1());
    map.put("346", buildSchema_346());
    map.put("347", buildSchema_347());
    map.put("347.1", buildSchema_347_1());
    map.put("347.3", buildSchema_347_3());
    map.put("347.4", buildSchema_347_4());
    map.put("348", buildSchema_348());
    map.put("348.1", buildSchema_348_1());
    map.put("348.2", buildSchema_348_2());
    map.put("348.4", buildSchema_348_4());
    map.put("348.5", buildSchema_348_5());
    map.put("348.6", buildSchema_348_6());
    map.put("348.7", buildSchema_348_7());
    map.put("349", buildSchema_349());
    map.put("349.1", buildSchema_349_1());
    map.put("349.2", buildSchema_349_2());
    map.put("349.3", buildSchema_349_3());
    map.put("349.4", buildSchema_349_4());
    map.put("349.7", buildSchema_349_7());
    map.put("349.8", buildSchema_349_8());
    map.put("349.9", buildSchema_349_9());
    map.put("430", buildSchema_430());
    map.put("430.2", buildSchema_430_2());
    map.put("430.3", buildSchema_430_3());
    map.put("430.5", buildSchema_430_5());
    map.put("430.6", buildSchema_430_6());
    map.put("430.7", buildSchema_430_7());
    map.put("430.8", buildSchema_430_8());
    map.put("433", buildSchema_433());
    map.put("433.001", buildSchema_433_001());
    map.put("436.1", buildSchema_436_1());
    return Map.copyOf(map);
  }

  private static void addFields_340_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DEBTOR", "debtor", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT STATEMENT DETAIL", "patientStatementDetail", "SET_OF_CODES", "0", "2", "", List.of("0:USE SITE DEFAULT", "1:BRIEF", "2:EXPANDED"), false));
    list.add(new FileManDD.FieldSpec(".03", "STATEMENT DAY", "statementDay", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RECEIVABLE CODE", "receivableCode", "SET_OF_CODES", "0", "5", "", List.of("0:DEFAULT", "1:FEDERAL", "2:NON-FEDERAL", "3:OWCP"), false));
    list.add(new FileManDD.FieldSpec(".06", "VENDOR LINK", "vendorLink", "POINTER", "0", "6", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACCT. PROCESSED (KATRINA)", "acctProcessedKatrina", "SET_OF_CODES", "0", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "COPAY CHARGES CANCELLED?", "copayChargesCancelled", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "LAST DATE ACCT CHARGED ADMIN", "lastDateAcctChargedAdmin", "DATE_FM", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "STREET ADDRESS #1", "streetAddress1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "STREET ADDRESS #2", "streetAddress2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "STREET ADDRESS #3", "streetAddress3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "STATE", "state", "POINTER", "1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PHONE NUMBER", "phoneNumber", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "FOREIGN COUNTRY CODE", "foreignCountryCode", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ADDRESS UNKNOWN", "addressUnknown", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.1", "DEBTOR ADDR UPDATED BY", "debtorAddrUpdatedBy", "POINTER", "1", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "DEBTOR ADDR LAST UPDATED", "debtorAddrLastUpdated", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMMENT", "comment", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "ACCOUNT AT DMC?", "accountAtDmc", "SET_OF_CODES", "3", "1", "", List.of("1:ACCOUNT FORWARDED TO DMC"), false));
    list.add(new FileManDD.FieldSpec("3.02", "DATE SENT TO DMC", "dateSentToDmc", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "DMC DISCOVERY DATE", "dmcDiscoveryDate", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "CURRENT TOTAL AT DMC", "currentTotalAtDmc", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "CURRENT PRINCIPAL AT DMC", "currentPrincipalAtDmc", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "CURRENT INTEREST AT DMC", "currentInterestAtDmc", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "CURRENT ADMIN AT DMC", "currentAdminAtDmc", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "LESSER WITHHOLDING AMOUNT", "lesserWithholdingAmount", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "SITE DELETION FLAG", "siteDeletionFlag", "SET_OF_CODES", "3", "10", "", List.of("1:DELETED BY SITE"), false));
    list.add(new FileManDD.FieldSpec("4.01", "ORIGINAL TOP TIN", "originalTopTin", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ORIGINAL TOP DEBTOR NAME", "originalTopDebtorName", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "CURRENT TOP DEBT AMOUNT", "currentTopDebtAmount", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "ALIAS TOP TIN", "aliasTopTin", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "ALIAS TOP NAME", "aliasTopName", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "TOP DELINQUENCY DATE", "topDelinquencyDate", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "TOP DEBTOR ADDRESS, LINE 1", "topDebtorAddressLine1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "TOP DEBTOR ADDRESS, LINE 2", "topDebtorAddressLine2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "TOP DEBTOR ADDRESS, CITY", "topDebtorAddressCity", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "TOP DEBTOR ADDRESS, STATE", "topDebtorAddressState", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "TOP DEBTOR ADDRESS, ZIP CODE", "topDebtorAddressZipCode", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "DATE DEBTOR REFERRED TO TOP", "dateDebtorReferredToTop", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "STOP TOP REFERRAL FLAG", "stopTopReferralFlag", "SET_OF_CODES", "6", "2", "", List.of("1:STOP TOP REFERRAL FLAG SET"), false));
    list.add(new FileManDD.FieldSpec("6.03", "STOP TOP REFERRAL EFF. DATE", "stopTopReferralEffDate", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "STOP TOP REFERRAL REASON", "stopTopReferralReason", "SET_OF_CODES", "6", "4", "", List.of("W:WAIVER", "B:BANKRUPTCY", "N:NOT FORWARDED BY AAC", "O:OTHER", "R:REJECTED BY TOP"), false));
    list.add(new FileManDD.FieldSpec("6.05", "STOP TOP REFERRAL COMMENT", "stopTopReferralComment", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.06", "TOP REFERRAL HOLD DATE", "topReferralHoldDate", "DATE_FM", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "CURRENT TOP TRACE NUMBER", "currentTopTraceNumber", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "TCSP RECALL FLAG", "tcspRecallFlag", "SET_OF_CODES", "7", "2", "", List.of("1:TCSP RECALL FLAG SET"), false));
    list.add(new FileManDD.FieldSpec("7.03", "TCSP RECALL DATE", "tcspRecallDate", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.04", "TCSP RECALL REASON", "tcspRecallReason", "SET_OF_CODES", "7", "4", "", List.of("03:BANKRUPTCY WITH AUTOMATIC STAY", "05:DEBTOR IS DISABLED WITH INABILITY TO PAY", "06:DEBTOR IS DECEASED"), false));
    list.add(new FileManDD.FieldSpec("7.05", "DATE DEBTOR REFERRED TO TCSP", "dateDebtorReferredToTcsp", "DATE_FM", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TCSP REFERRAL STOP FLAG", "tcspReferralStopFlag", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "AR REPAYMENT PLANS", "arRepaymentPlans", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "LARGE PRINT NEEDED ON STMT", "largePrintNeededOnStmt", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "LOCAL PRINT", "localPrint", "SET_OF_CODES", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "LOCAL PRT DATA", "localPrtData", "STRING", "10", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_340() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(57);
    addFields_340_0(list);
    return new FileManDD.FileSchema("340", "AR DEBTOR", "^RCD(340,", List.copyOf(list));
  }

  private static void addFields_340_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPAYMENT PLAN ID", "repaymentPlanId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEBTOR", "debtor", "POINTER", "0", "2", "340", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CREATION DATE", "creationDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "START DATE", "startDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NO. OF PAYMENTS", "noOfPayments", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "AMOUNT PER MONTH", "amountPerMonth", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("1:NEW", "2:CURRENT", "3:LATE", "4:DELINQUENT", "5:DEFAULTED", "6:TERMINATED", "7:CLOSED", "8:PAID IN FULL"), true));
    list.add(new FileManDD.FieldSpec(".08", "STATUS DATE", "statusDate", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "NO. OF FORBEARANCES", "noOfForbearances", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PLAN AMOUNT OWED", "planAmountOwed", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AUTO ADD", "autoAdd", "SET_OF_CODES", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "ORIGINAL BALANCE", "originalBalance", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ORIGINAL NO. PAYMENTS", "originalNoPayments", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REVIEW?", "review", "SET_OF_CODES", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PRINT DEFAULT?", "printDefault", "SET_OF_CODES", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PRINT DELINQUENT?", "printDelinquent", "SET_OF_CODES", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "AT CS?", "atCs", "SET_OF_CODES", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "TERM LIMIT EXCEEDED DATE", "termLimitExceededDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "36 MONTHS REVIEW", "f1_06_36MonthsReview", "SET_OF_CODES", "1", "6", "", List.of("0:NEEDS APPROVAL", "1:APPROVED", "2:DENIED"), false));
    list.add(new FileManDD.FieldSpec("2", "SCHEDULE", "schedule", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PAYMENT", "payment", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AUDIT", "audit", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FORBEARANCE", "forbearance", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "AR BILL", "arBill", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_340_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_340_5_0(list);
    return new FileManDD.FileSchema("340.5", "AR REPAYMENT PLAN", "^RCRP(340.5,", List.copyOf(list));
  }

  private static void addFields_340_501_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_340_501() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_340_501_0(list);
    return new FileManDD.FileSchema("340.501", "AR RPP AUDIT LOG COMMENT", "^RCRP(340.501,", List.copyOf(list));
  }

  private static void addFields_340_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "RPP NO. BILLS ADDED MANUALLY", "rppNoBillsAddedManually", "NUMBER", "RPP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "RPP NO. BILLS NP ADDED", "rppNoBillsNpAdded", "NUMBER", "RPP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "RPP NO. PLANS INTO REVIEW ", "rppNoPlansIntoReview", "NUMBER", "RPP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "RPP NO. PLANS REMOVED REVIEW", "rppNoPlansRemovedReview", "NUMBER", "RPP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "RPP NO. PLANS NEW CS AUTO", "rppNoPlansNewCsAuto", "NUMBER", "RPP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "RPP NO. PLANS NEW CS NO AUTO", "rppNoPlansNewCsNoAuto", "NUMBER", "RPP", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "RPP NO. PLANS CS ENTER", "rppNoPlansCsEnter", "NUMBER", "RPP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "RPP NO. PLANS CS REMOVED", "rppNoPlansCsRemoved", "NUMBER", "RPP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "RPP NO. FORBEARANCES GRANTED", "rppNoForbearancesGranted", "NUMBER", "RPP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "NO. PLANS NEW TO CURRENT", "noPlansNewToCurrent", "NUMBER", "RPP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "NO. PLANS CURRENT TO LATE", "noPlansCurrentToLate", "NUMBER", "RPP", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "NO. PLANS LATE TO DELINQUENT", "noPlansLateToDelinquent", "NUMBER", "RPP", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "NO. PLANS DELINQ TO DEFAULT", "noPlansDelinqToDefault", "NUMBER", "RPP", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "NO. PLANS DEFAULT TO TERM", "noPlansDefaultToTerm", "NUMBER", "RPP", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "NO. PLANS LATE TO CURRENT", "noPlansLateToCurrent", "NUMBER", "RPP", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "NO. PLANS DELINQUENT TO LATE", "noPlansDelinquentToLate", "NUMBER", "RPP", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.18", "NO. PLANS DELINQ TO CURRENT", "noPlansDelinqToCurrent", "NUMBER", "RPP", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.19", "NO. PLANS DEFAULT TO DELINQ", "noPlansDefaultToDelinq", "NUMBER", "RPP", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.21", "NO. PLANS DEFAULTED TO LATE", "noPlansDefaultedToLate", "NUMBER", "RPP", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.22", "NO. PLANS DEFAULT TO CURRENT", "noPlansDefaultToCurrent", "NUMBER", "RPP", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.23", "NO. PLANS CURRENT TO PAID", "noPlansCurrentToPaid", "NUMBER", "RPP", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.24", "NO. PLANS LATE TO PAID", "noPlansLateToPaid", "NUMBER", "RPP", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.25", "NO. PLANS DELINQUENT TO PAID", "noPlansDelinquentToPaid", "NUMBER", "RPP", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.26", "NO. PLANS DEFAULTED TO PAID", "noPlansDefaultedToPaid", "NUMBER", "RPP", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.27", "NO. PLANS CLOSED ADMIN", "noPlansClosedAdmin", "NUMBER", "RPP", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.28", "NO. PLANS CLOSED DEFAULT", "noPlansClosedDefault", "NUMBER", "RPP", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.29", "NO. PLANS NEW TO CLOSED", "noPlansNewToClosed", "NUMBER", "RPP", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.31", "NO. PLANS CURRENT TO CLOSED", "noPlansCurrentToClosed", "NUMBER", "RPP", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.32", "NO. PLANS LATE TO CLOSED", "noPlansLateToClosed", "NUMBER", "RPP", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.33", "NO. PLANS DELINQ TO CLOSED", "noPlansDelinqToClosed", "NUMBER", "RPP", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.34", "NO. PLANS NEW TO PAID", "noPlansNewToPaid", "NUMBER", "RPP", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.35", "NO. PLANS NEW", "noPlansNew", "NUMBER", "RPP", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NO. SECS AT CS PROCESSING", "noSecsAtCsProcessing", "NUMBER", "RPPTECH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "NO. SECS RPP ADD BILLS", "noSecsRppAddBills", "NUMBER", "RPPTECH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "NO. SECS RPP STATUS UPDATE", "noSecsRppStatusUpdate", "NUMBER", "RPPTECH", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_340_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_340_7_0(list);
    return new FileManDD.FileSchema("340.7", "AR METRICS", "^RCSTAT(340.7,", List.copyOf(list));
  }

  private static void addFields_341_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT IDENTIFIER", "eventIdentifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF EVENT", "typeOfEvent", "POINTER", "0", "2", "341.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DEBTOR", "debtor", "POINTER", "0", "5", "340", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME OF EVENT", "dateTimeOfEvent", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME CLOSED", "dateTimeClosed", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "CREATED BY", "createdBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SITE", "site", "POINTER", "0", "9", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("0:OPEN", "1:CLOSED"), true));
    list.add(new FileManDD.FieldSpec("1.01", "PRINCIPAL AMOUNT", "principalAmount", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "INTEREST AMOUNT", "interestAmount", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "ADMINISTRATIVE", "administrative", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "COURT AMOUNT", "courtAmount", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "MARSHAL AMOUNT", "marshalAmount", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COMMENT", "comment", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "BRIEF COMMENT", "briefComment", "STRING", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.02", "FOLLOW-UP DATE", "followUpDate", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "BILL NUMBER", "billNumber", "POINTER", "5", "1", "430", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "NOTIFICATION NUMBER", "notificationNumber", "SET_OF_CODES", "5", "2", "", List.of("1:FIRST", "2:SECOND", "3:THIRD", "4:LAST"), false));
    list.add(new FileManDD.FieldSpec("6.01", "CCPC STATEMENT DATE", "ccpcStatementDate", "DATE_FM", "6", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_341() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_341_0(list);
    return new FileManDD.FileSchema("341", "AR EVENT", "^RC(341,", List.copyOf(list));
  }

  private static void addFields_341_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT NUMBER", "eventNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CATEGORY", "category", "SET_OF_CODES", "0", "6", "", List.of("1:PAYMENT", "2:NOTIFICATION"), false));
    list.add(new FileManDD.FieldSpec("1.01", "INPUT TEMPLATE", "inputTemplate", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PRINT TEMPLATE", "printTemplate", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_341_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_341_1_0(list);
    return new FileManDD.FileSchema("341.1", "AR EVENT TYPE", "^RC(341.1,", List.copyOf(list));
  }

  private static void addFields_342_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUPPRESS RIGHTS & OBLIGATIONS", "suppressRightsObligations", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "LAST BILL NUMBER", "lastBillNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UB PRINTER", "ubPrinter", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PHARMACY COPAY STATEMENT INFO", "pharmacyCopayStatementInfo", "SET_OF_CODES", "0", "5", "", List.of("1:BRIEF", "2:EXPANDED"), false));
    list.add(new FileManDD.FieldSpec(".06", "LAST EVENT NUMBER", "lastEventNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ALC (DEPOSITS)", "alcDeposits", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "REPORT PRINTER", "reportPrinter", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SUPPRESS ZERO BALANCE", "suppressZeroBalance", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE/TIME SYSTEM LAST UPDATED", "dateTimeSystemLastUpdated", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SITE STATEMENT DAY", "siteStatementDay", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL CCPC STATEMENTS", "localCcpcStatements", "SET_OF_CODES", "0", "12", "", List.of("0:NO STATEMENTS TO LOCAL MAIL GROUP", "1:SEND STATEMENTS TO LOCAL MAIL GROUP"), false));
    list.add(new FileManDD.FieldSpec(".13", "CCPC START-UP DATE", "ccpcStartUpDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "AUTO-DECREASE FIRST PARTY", "autoDecreaseFirstParty", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "AUTO-DECREASE FIRST PARTY DAYS", "autoDecreaseFirstPartyDays", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "METRICS RETENTION DAYS", "metricsRetentionDays", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "AUTO-DECREASE 1ST PARTY MANUAL", "autoDecrease1stPartyManual", "SET_OF_CODES", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "STATEMENT COMMENT 1", "statementComment1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "STATEMENT COMMENT 2", "statementComment2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "DATE OF MASTER IRS OFFSET", "dateOfMasterIrsOffset", "DATE_FM", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.02", "DATE OF IRS OFFSET LETTER", "dateOfIrsOffsetLetter", "DATE_FM", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.03", "IRS OFFSET AMOUNT", "irsOffsetAmount", "NUMBER", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.04", "RESPONSIBLE FOR IRS CODESHEETS", "responsibleForIrsCodesheets", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "TOP STATION CODE", "topStationCode", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RATE EFFECTIVE DATE", "rateEffectiveDate", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BURSTER MACHINE CODE", "bursterMachineCode", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INTEGRATED SITE", "integratedSite", "SET_OF_CODES", "6", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7.02", "NUMBER OF DAYS EFT UNMATCHED", "numberOfDaysEftUnmatched", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "NUMBER OF DAYS ERA UNMATCHED", "numberOfDaysEraUnmatched", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.04", "#DAYS ENTRY CAN REMAIN IN SUSP", "daysEntryCanRemainInSusp", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.05", "AUTO-AUDIT MEDICAL PAPER BILLS", "autoAuditMedicalPaperBills", "SET_OF_CODES", "7", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("7.06", "AUTO-AUDIT RX PAPER BILLS", "autoAuditRxPaperBills", "SET_OF_CODES", "7", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("7.07", "AUTO-AUDIT MEDICAL EDI BILLS", "autoAuditMedicalEdiBills", "SET_OF_CODES", "7", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("7.08", "AUTO-AUDIT RX EDI BILLS", "autoAuditRxEdiBills", "SET_OF_CODES", "7", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("7.09", "AUTO-AUDIT TRICARE BILLS", "autoAuditTricareBills", "SET_OF_CODES", "7", "9", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("8.01", "# OF DAYS FOR RD ELIG CHG RPT", "ofDaysForRdEligChgRpt", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "NUMBER OF DAYS FOR DMC REPORTS", "numberOfDaysForDmcReports", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "PATCH POST INIT HISTORY", "patchPostInitHistory", "MULTIPLE", "9.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "1ST PARTY AUTO-DECREASE TYPES", "f14_1stPartyAutoDecreaseTypes", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "VITRIA STANDARD DIRECTORY", "vitriaStandardDirectory", "STRING", "20", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.02", "MAIL GROUP", "mailGroup", "POINTER", "20", "2", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.03", "DATE OF LAST TRANSMISSION", "dateOfLastTransmission", "DATE_FM", "20", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.04", "CBO STATUS", "cboStatus", "SET_OF_CODES", "20", "4", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec("20.05", "MAXIMUM NUMBER RECORDS", "maximumNumberRecords", "NUMBER", "20", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.06", "SYSTEM TYPE", "systemType", "SET_OF_CODES", "20", "6", "", List.of("T:TEST", "P:PRODUCTION"), false));
    list.add(new FileManDD.FieldSpec("20.07", "LEGACY SITE?", "legacySite", "SET_OF_CODES", "20", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20.08", "PRIMARY DOMAIN", "primaryDomain", "STRING", "20", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.09", "EXTRACT RUNNING?", "extractRunning", "DATE_FM", "20", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "EMERGENCY RESPONSE BEGIN DATE", "emergencyResponseBeginDate", "DATE_FM", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "EMERGENCY RESPONSE END DATE", "emergencyResponseEndDate", "DATE_FM", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "TCSP REFERRAL STOP FLAG", "tcspReferralStopFlag", "MULTIPLE", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CROSS-SERVICING START DATE", "crossServicingStartDate", "DATE_FM", "CS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "STATEMENT SIZE", "statementSize", "NUMBER", "CCPC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LOCAL STATEMENT PRINTER", "localStatementPrinter", "STRING", "CCPC", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_342() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_342_0(list);
    return new FileManDD.FileSchema("342", "AR SITE PARAMETER", "^RC(342,", List.copyOf(list));
  }

  private static void addFields_342_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "POINTER", "0", "2", "342.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "STREET ADDRESS #1", "streetAddress1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "STREET ADDRESS #2", "streetAddress2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "STREET ADDRESS #3", "streetAddress3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "STATE", "state", "POINTER", "1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PHONE NUMBER", "phoneNumber", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "HOURS OF OPERATION", "hoursOfOperation", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "MINIMUM REFERRAL AMOUNT", "minimumReferralAmount", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "MAXIMUM REFERRAL AMOUNT", "maximumReferralAmount", "NUMBER", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_342_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_342_1_0(list);
    return new FileManDD.FileSchema("342.1", "AR GROUP", "^RC(342.1,", List.copyOf(list));
  }

  private static void addFields_342_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MULTIPLE GROUP?", "multipleGroup", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("1.01", "INPUT TEMPLATE", "inputTemplate", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_342_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_342_2_0(list);
    return new FileManDD.FileSchema("342.2", "AR GROUP TYPE", "^RC(342.2,", List.copyOf(list));
  }

  private static void addFields_342_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCREEN/OPTIONS", "screenOptions", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER PARAMETERS", "userParameters", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_342_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_342_3_0(list);
    return new FileManDD.FileSchema("342.3", "AR USER CUSTOMIZE", "^RC(342.3,", List.copyOf(list));
  }

  private static void addFields_343_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAIN FORM BODY", "mainFormBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "2", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_343() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_343_0(list);
    return new FileManDD.FileSchema("343", "AR FORM LETTER", "^RC(343,", List.copyOf(list));
  }

  private static void addFields_344_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECEIPT #", "receipt", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OPENED BY", "openedBy", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OPENED", "dateOpened", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF PAYMENT", "typeOfPayment", "POINTER", "0", "4", "341.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "*QUEUED TO POST", "queuedToPost", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEPOSIT TICKET", "depositTicket", "POINTER", "0", "6", "344.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PROCESSED BY", "processedBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME PROCESSED", "dateTimeProcessed", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "*START DATE/TIME", "startDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "*END DATE/TIME", "endDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE/TIME LAST EDIT", "dateTimeLastEdit", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "STATUS", "status", "SET_OF_CODES", "0", "14", "", List.of("0:CLOSED", "1:OPEN"), true));
    list.add(new FileManDD.FieldSpec(".15", "TOTAL AMOUNT OF RECEIPTS", "totalAmountOfReceipts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "LOCKBOX ACH NUMBER", "lockboxAchNumber", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "EFT RECORD", "eftRecord", "POINTER", "0", "17", "344.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ERA REFERENCE", "eraReference", "POINTER", "0", "18", "344.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "RECEIPT PAY TYPE", "receiptPayType", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "DATE/TIME AUTO-DECREASED", "dateTimeAutoDecreased", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "RECEIPT TOTAL", "receiptTotal", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION", "transaction", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MCCF DATE/TIME", "mccfDateTime", "DATE_FM", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "*PROGRESS", "progress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NUMBER OF TRANSACTIONS", "numberOfTransactions", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FMS DOCUMENT NUMBER", "fmsDocumentNumber", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "CR DOCUMENT ENTERED ON LINE", "crDocumentEnteredOnLine", "SET_OF_CODES", "2", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("202", "ORIGINAL FMS DOCUMENT", "originalFmsDocument", "STRING", "2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_344_0(list);
    return new FileManDD.FileSchema("344", "AR BATCH PAYMENT", "^RCY(344,", List.copyOf(list));
  }

  private static void addFields_344_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TICKET #", "ticket", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "*DATE PRESENTED TO BANK", "datePresentedToBank", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BANK DEPOSIT DATE", "bankDepositDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "AMOUNT OF DEPOSIT", "amountOfDeposit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BANK TRACE NUMBER", "bankTraceNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OPENED BY", "openedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME OPENED", "dateTimeOpened", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "*DEPOSITED BY", "depositedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "*DATE/TIME DEPOSITED", "dateTimeDeposited", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CONFIRMED BY", "confirmedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE/TIME CONFIRMED", "dateTimeConfirmed", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "STATUS", "status", "SET_OF_CODES", "0", "12", "", List.of("1:OPEN", "2:DEPOSITED(not used)", "3:CONFIRMED", "4:PROCESSED(not used)", "5:VOID(not used)"), false));
    list.add(new FileManDD.FieldSpec(".13", "BANK", "bank", "POINTER", "0", "13", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "AGENCY LOCATION CODE", "agencyLocationCode", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "*START DATE/TIME", "startDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "*END DATE/TIME", "endDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "AGENCY TITLE", "agencyTitle", "POINTER", "0", "17", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "TOTAL AMOUNT OF RECEIPTS", "totalAmountOfReceipts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "TOTAL RECEIPTS", "totalReceipts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FMS DOCUMENT NUMBER", "fmsDocumentNumber", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_344_1_0(list);
    return new FileManDD.FileSchema("344.1", "AR DEPOSIT", "^RCY(344.1,", List.copyOf(list));
  }

  private static void addFields_344_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TOTAL SEQUENCES", "totalSequences", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOTAL DOLLARS", "totalDollars", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("r:RECEIVING", "p:PROCESSING", "e:ERROR"), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS DATE", "statusDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CHECKSUM", "checksum", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SEQUENCE", "sequence", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR MESSAGES", "errorMessages", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_344_2_0(list);
    return new FileManDD.FileSchema("344.2", "AR PAYMENT TRANSACTIONS", "^RCY(344.2,", List.copyOf(list));
  }

  private static void addFields_344_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE DATE/TIME", "fileDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AR DEPOSIT RECORD", "arDepositRecord", "POINTER", "0", "3", "344.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL MESSAGE", "mailMessage", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEPOSIT NUMBER", "depositNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEPOSIT DATE", "depositDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TOTAL DEPOSIT AMOUNT", "totalDepositAmount", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EFT CHECKSUM", "eftChecksum", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CHECKSUM ERROR", "checksumError", "SET_OF_CODES", "0", "10", "", List.of("0:NO ERROR", "1:CHECKSUM ERROR EXISTS"), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE POSTED", "datePosted", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AMOUNT POSTED TO DEPOSIT", "amountPostedToDeposit", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE/TIME ADDED", "dateTimeAdded", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TOTAL AMOUNT MATCHED", "totalAmountMatched", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "UNBALANCED FLAG", "unbalancedFlag", "SET_OF_CODES", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR MESSAGES", "errorMessages", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBSEQUENT MAIL MESSAGE", "subsequentMailMessage", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_344_3_0(list);
    return new FileManDD.FileSchema("344.3", "EDI LOCKBOX DEPOSIT", "^RCY(344.3,", List.copyOf(list));
  }

  private static void addFields_344_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFT TRANSACTION", "eftTransaction", "POINTER", "0", "1", "344.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PAYER NAME", "payerName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PAYER ID", "payerId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRACE #", "trace", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROVIDER TAX ID SENT", "providerTaxIdSent", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TAX ID CORRECTION", "taxIdCorrection", "SET_OF_CODES", "0", "6", "", List.of("0:NO CHANGE", "E:CHANGE BY EPHRA", "C:CHANGE BY CLAIM DATA"), false));
    list.add(new FileManDD.FieldSpec(".07", "AMOUNT OF PAYMENT", "amountOfPayment", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MATCH STATUS", "matchStatus", "SET_OF_CODES", "0", "8", "", List.of("-1:MATCHED WITH ERRORS", "0:UNMATCHED", "1:MATCHED", "2:PAPER EOB MATCH"), false));
    list.add(new FileManDD.FieldSpec(".09", "RECEIPT #", "receipt", "POINTER", "0", "9", "344", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ERA RECORD", "eraRecord", "POINTER", "0", "10", "344.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "EFT RECORDED AT SITE", "eftRecordedAtSite", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE CLAIMS PAID", "dateClaimsPaid", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TRANSACTION #", "transaction", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ACH TRACE#", "achTrace", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "MANUAL TR DOCUMENT", "manualTrDocument", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "USER WHO REMOVED EFT", "userWhoRemovedEft", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DATE/TIME DUPLICATE REMOVED", "dateTimeDuplicateRemoved", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "EFT REMOVAL REASON", "eftRemovalReason", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "REMOVAL TYPE", "removalType", "SET_OF_CODES", "3", "4", "", List.of("D:DUPLICATE EFT", "M:MILLENNIUM"), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR MESSAGES", "errorMessages", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEBIT/CREDIT FLAG", "debitCreditFlag", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MATCH STATUS HISTORY", "matchStatusHistory", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MCCF DATE/TIME", "mccfDateTime", "DATE_FM", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_344_31_0(list);
    return new FileManDD.FileSchema("344.31", "EDI THIRD PARTY EFT DETAIL", "^RCY(344.31,", List.copyOf(list));
  }

  private static void addFields_344_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY", "entry", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACE NUMBER", "traceNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INSURANCE CO ID", "insuranceCoId", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ERA DATE", "eraDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TOTAL AMOUNT PAID", "totalAmountPaid", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PAYMENT FROM", "paymentFrom", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILE DATE/TIME", "fileDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RECEIPT", "receipt", "POINTER", "0", "8", "344", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EFT MATCH STATUS", "eftMatchStatus", "SET_OF_CODES", "0", "9", "", List.of("0:UNMATCHED", "-1:MATCHED WITH ERRORS", "1:MATCHED", "2:MATCHED TO PAPER CHECK", "3:MATCH-0 PAYMENT", "4:REMOVED FROM WORKLIST", "5:MATCHED TO TDA"), false));
    list.add(new FileManDD.FieldSpec(".1", "ERA TYPE", "eraType", "SET_OF_CODES", "0", "10", "", List.of("0:MRA", "1:ERA"), false));
    list.add(new FileManDD.FieldSpec(".11", "INDIVIDUAL EOB COUNT", "individualEobCount", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "MAIL MESSAGE", "mailMessage", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CHECK #", "check", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ERA DETAIL POST STATUS", "eraDetailPostStatus", "SET_OF_CODES", "0", "14", "", List.of("0:NOT POSTED", "1:POSTED", "2:MANUALLY POSTED", "3:POSTING NOT NEEDED", "4:NOT POSTED-REMOVED", "5:PARTIAL"), false));
    list.add(new FileManDD.FieldSpec(".15", "EXPECTED PAYMENT METHOD CODE", "expectedPaymentMethodCode", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REMOVED BY", "removedBy", "POINTER", "6", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "REMOVED DATE", "removedDate", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "REMOVE REASON", "removeReason", "STRING", "6", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".19", "AUTO-DECREASE BLOCKED", "autoDecreaseBlocked", "SET_OF_CODES", "6", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "ERA DETAIL", "eraDetail", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERA LEVEL ADJUSTMENTS", "eraLevelAdjustments", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "CONTACT NAME", "contactName", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "CONTACT NUMBER 1", "contactNumber1", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "CONTACT TYPE 1", "contactType1", "SET_OF_CODES", "3", "3", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("3.04", "CONTACT NUMBER 2", "contactNumber2", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "CONTACT TYPE 2", "contactType2", "SET_OF_CODES", "3", "5", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("3.06", "CONTACT NUMBER 3", "contactNumber3", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "CONTACT TYPE 3", "contactType3", "SET_OF_CODES", "3", "7", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("4.01", "AUTO-POST DATE", "autoPostDate", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "AUTO-POST STATUS", "autoPostStatus", "SET_OF_CODES", "4", "2", "", List.of("0:UNPOSTED", "1:PARTIAL", "2:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("4.03", "LATEST AUTO-DECREASE DATE", "latestAutoDecreaseDate", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "MARKED FOR AUTOPOST USER", "markedForAutopostUser", "POINTER", "4", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "PAYER WEB SITE ADDRESS", "payerWebSiteAddress", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "DATE CHECK MATCHED", "dateCheckMatched", "DATE_FM", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "CHECK MATCHED USER", "checkMatchedUser", "POINTER", "5", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "DATE/TIME ERA LINKED", "dateTimeEraLinked", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "ERA LINKED BY", "eraLinkedBy", "POINTER", "7", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OTHER RECEIPT NUMBERS", "otherReceiptNumbers", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MCCF DATE/TIME", "mccfDateTime", "DATE_FM", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MATCH STATUS AUDIT", "matchStatusAudit", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "DATE POSTED TO SUSPENSE", "datePostedToSuspense", "DATE_FM", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "POSTED TO SUSPENSE BY", "postedToSuspenseBy", "POINTER", "20", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "PAPER EOB ENTRY", "paperEobEntry", "SET_OF_CODES", "20", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_344_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_344_4_0(list);
    return new FileManDD.FileSchema("344.4", "ELECTRONIC REMITTANCE ADVICE", "^RCY(344.4,", List.copyOf(list));
  }

  private static void addFields_344_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERA REFERENCE", "eraReference", "POINTER", "0", "1", "344.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RECEIPT #", "receipt", "POINTER", "0", "2", "344", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOTAL PAYMENT RECEIVED", "totalPaymentReceived", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CHECK #", "check", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CHECK DATE", "checkDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BANK ROUTING #", "bankRouting", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SEQUENCE #", "sequence", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "USER PREFERENCE", "userPreference", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BATCH", "batch", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OTHER RECEIPT NUMBERS", "otherReceiptNumbers", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_344_49_0(list);
    return new FileManDD.FileSchema("344.49", "EDI LOCKBOX EOB WORKLIST", "^RCY(344.49,", List.copyOf(list));
  }

  private static void addFields_344_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE TYPE", "messageType", "SET_OF_CODES", "0", "2", "", List.of("835ERA:ERA RECORD", "835XFR:EOB TRANSFER"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE RECORDED", "dateRecorded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UPDATE STATUS", "updateStatus", "SET_OF_CODES", "0", "4", "", List.of("0:NOT UPDATING", "1:UPDATING"), false));
    list.add(new FileManDD.FieldSpec(".05", "UPDATE TASK", "updateTask", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW AUTO-UPDATE", "allowAutoUpdate", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "ERA TOTALS RECORD", "eraTotalsRecord", "POINTER", "0", "7", "344.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EXCEPTION STATUS", "exceptionStatus", "SET_OF_CODES", "0", "8", "", List.of("0:NO EXCEPTION", "1:EXCEPTION EXISTS"), false));
    list.add(new FileManDD.FieldSpec(".09", "MULTI SEQUENCE NUMBER", "multiSequenceNumber", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "EXCEPTION CATEGORY", "exceptionCategory", "SET_OF_CODES", "0", "10", "", List.of("1:SUMMARY RECORD STORE ERROR", "2:PARTIAL MESSAGE RECEIVED", "3:EOB TRANSFERRED IN", "4:TRANSMISSION STORE ERROR", "5:ERROR STORING EOB TRANSFER IN", "6:NO VALID CLAIMS", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".11", "MAIL MESSAGE", "mailMessage", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TRANSFERRED EOB RECEIVED FROM", "transferredEobReceivedFrom", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "REFERENCE AT OTHER SITE", "referenceAtOtherSite", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "EOB ACCEPTANCE SENT", "eobAcceptanceSent", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "DUPLICATE INDICATOR", "duplicateIndicator", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY DATA", "displayData", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RAW MESSAGE DATA", "rawMessageData", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SEQUENCE RECEIVED", "sequenceReceived", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "ERA PAYER NAME", "eraPayerName", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BILL REFERENCE", "billReference", "MULTIPLE", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXCEPTION MESSAGES", "exceptionMessages", "WORD_PROCESSING", "EX", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_344_5_0(list);
    return new FileManDD.FileSchema("344.5", "AR EDI LOCKBOX MESSAGES", "^RCY(344.5,", List.copyOf(list));
  }

  private static void addFields_344_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAYER NAME", "payerName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PAYER ID", "payerId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE ADDED", "dateAdded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UPDATED BY", "updatedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EXCLUDE MED CLAIMS POSTING", "excludeMedClaimsPosting", "SET_OF_CODES", "0", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".07", "EXCLUDE MED CLAIMS DECREASE", "excludeMedClaimsDecrease", "SET_OF_CODES", "0", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".08", "EXCLUDE RX CLAIM POSTING", "excludeRxClaimPosting", "SET_OF_CODES", "0", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".09", "PHARMACY PAYER", "pharmacyPayer", "SET_OF_CODES", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TRICARE PAYER", "tricarePayer", "SET_OF_CODES", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PAYER ADDED FROM EFT", "payerAddedFromEft", "SET_OF_CODES", "0", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "EXCLUDE PHARM CLAIMS DECREASE", "excludePharmClaimsDecrease", "SET_OF_CODES", "0", "12", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".13", "EXCLUDE TRICARE CLAIM POSTING", "excludeTricareClaimPosting", "SET_OF_CODES", "0", "13", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".14", "EXCLUDE TRICARE CLAIM DECREASE", "excludeTricareClaimDecrease", "SET_OF_CODES", "0", "14", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".15", "CHAMPVA PAYER", "champvaPayer", "SET_OF_CODES", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "AUTO-POST COMMENT", "autoPostComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AUTO-DECREASE COMMENT", "autoDecreaseComment", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PHARMACY AUTO-POST COMMENT", "pharmacyAutoPostComment", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PHARMACY AUTO-DECREASE COMMENT", "pharmacyAutoDecreaseComment", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRICARE AUTO-POST COMMENT", "tricareAutoPostComment", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRICARE AUTO-DECREASE COMMENT", "tricareAutoDecreaseComment", "STRING", "4", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_344_6_0(list);
    return new FileManDD.FileSchema("344.6", "RCDPE AUTO-PAY EXCLUSION", "^RCY(344.6,", List.copyOf(list));
  }

  private static void addFields_344_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTO-POST MED CLAIMS ENABLED", "autoPostMedClaimsEnabled", "SET_OF_CODES", "0", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".03", "AUTO-DECREASE MED ENABLED", "autoDecreaseMedEnabled", "SET_OF_CODES", "0", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".04", "AUTO-DECREASE MED DAYS DEFAULT", "autoDecreaseMedDaysDefault", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AUTO-DECREASE MED AMT DEFAULT", "autoDecreaseMedAmtDefault", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MEDICAL EFT POST PREVENT DAYS", "medicalEftPostPreventDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PHARMACY EFT POST PREVENT DAYS", "pharmacyEftPostPreventDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST UPDATE PAYER EXCLUSIONS", "lastUpdatePayerExclusions", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EFT CUTOFF DATE", "eftCutoffDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DAY FOR WORKLOAD NOTIFICATIONS", "dayForWorkloadNotifications", "SET_OF_CODES", "0", "10", "", List.of("MO:MONDAY", "TU:TUESDAY", "WE:WEDNESDAY", "TH:THURSDAY", "FR:FRIDAY", "SA:SATURDAY", "SU:SUNDAY"), true));
    list.add(new FileManDD.FieldSpec(".11", "AUTO-DECREASE MED ZERO ENABLED", "autoDecreaseMedZeroEnabled", "SET_OF_CODES", "0", "11", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".12", "AUTO-DECREASE MED NO PAY DAYS", "autoDecreaseMedNoPayDays", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "TRICARE EFT POST PREVENT DAYS", "tricareEftPostPreventDays", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "AUTO-POST RX CLAIMS ENABLED", "autoPostRxClaimsEnabled", "SET_OF_CODES", "1", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.02", "AUTO-DECREASE PHARM ENABLED", "autoDecreasePharmEnabled", "SET_OF_CODES", "1", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.03", "AUTO-DECREASE PHARM DAYS DEFAU", "autoDecreasePharmDaysDefau", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "AUTO-DECREASE PHARM AMT DEFAUL", "autoDecreasePharmAmtDefaul", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "AUTO-POST TRICARE CLAIMS ENBLD", "autoPostTricareClaimsEnbld", "SET_OF_CODES", "1", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.06", "AUTO-DECREASE TRICARE PD ENBLD", "autoDecreaseTricarePdEnbld", "SET_OF_CODES", "1", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.07", "AUTO-DECREASE TRICARE AMT DFLT", "autoDecreaseTricareAmtDflt", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "AUTO-DECREASE TRICARE DYS DFLT", "autoDecreaseTricareDysDflt", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "AUTO-DECREASE TRICARE ZRO ENBL", "autoDecreaseTricareZroEnbl", "SET_OF_CODES", "1", "9", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.1", "AUTO-DECREASE TRICARE DYS ZERO", "autoDecreaseTricareDysZero", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "AUTO-POST ZERO PAY ENABLED", "autoPostZeroPayEnabled", "SET_OF_CODES", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HISTORY", "history", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EFT LOCKOUT OVERRIDE HISTORY", "eftLockoutOverrideHistory", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MEDICAL EFT OVERRIDE", "medicalEftOverride", "DATE_FM", "OVERRIDE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PHARMACY EFT OVERRIDE", "pharmacyEftOverride", "DATE_FM", "OVERRIDE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "USER - MEDICAL OVERRIDE", "userMedicalOverride", "POINTER", "OVERRIDE", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "USER - PHARMACY OVERRIDE", "userPharmacyOverride", "POINTER", "OVERRIDE", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "COMMENT - MEDICAL OVERRIDE", "commentMedicalOverride", "STRING", "OVERRIDE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COMMENT - PHARMACY OVERRIDE", "commentPharmacyOverride", "STRING", "OVERRIDE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TRICARE EFT OVERRIDE", "tricareEftOverride", "DATE_FM", "OVERRIDE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "USER - TRICARE OVERRIDE", "userTricareOverride", "POINTER", "OVERRIDE", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "COMMENT - TRICARE OVERRIDE", "commentTricareOverride", "STRING", "OVERRIDE", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_344_61_0(list);
    return new FileManDD.FileSchema("344.61", "RCDPE PARAMETER", "^RCY(344.61,", List.copyOf(list));
  }

  private static void addFields_344_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARC/RARC CODE", "carcRarcCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CARC AUTO DECREASE", "carcAutoDecrease", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:Y"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE ADDED", "dateAdded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UPDATED BY", "updatedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CARC DECREASE AMOUNT", "carcDecreaseAmount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COMMENT", "comment", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CARC AUTO DECREASE NO-PAY", "carcAutoDecreaseNoPay", "SET_OF_CODES", "1", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE ADDED NO-PAY", "dateAddedNoPay", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "UPDATED BY (NO-PAY)", "updatedByNoPay", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE LAST UPDATED NO-PAY", "dateLastUpdatedNoPay", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CARC DECREASE AMOUNT NO-PAY", "carcDecreaseAmountNoPay", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COMMENT NO-PAY", "commentNoPay", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CARC PHARM AUTO DECREASE", "carcPharmAutoDecrease", "SET_OF_CODES", "2", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("2.02", "PHARM WITH PAYMENTS DATE ADDED", "pharmWithPaymentsDateAdded", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "PHARM WITH PAYMENTS UPDATED BY", "pharmWithPaymentsUpdatedBy", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "PHARM W. PAYMNTS DT LAST UPDTD", "pharmWPaymntsDtLastUpdtd", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "PHARM W. PAYMNTS CARC DEC AMNT", "pharmWPaymntsCarcDecAmnt", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "PHARM WITH PAYMENTS COMMENT", "pharmWithPaymentsComment", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "CARC TRICARE W PYMNTS AUTO-DEC", "carcTricareWPymntsAutoDec", "SET_OF_CODES", "3", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("3.02", "TRICARE W. PAYMENTS DATE ADDED", "tricareWPaymentsDateAdded", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "TRICARE W. PAYMENTS UPDATED BY", "tricareWPaymentsUpdatedBy", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "TRICARE W. PAYMENTS LAST UPDTD", "tricareWPaymentsLastUpdtd", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "TRICARE W PYMNTS CARC DEC AMNT", "tricareWPymntsCarcDecAmnt", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "TRICARE WITH PAYMENTS COMMENT", "tricareWithPaymentsComment", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "CARC TRICARE AUTO-DECRS NO-PAY", "carcTricareAutoDecrsNoPay", "SET_OF_CODES", "3", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("3.08", "DATE ADDED TRICARE NO-PAY", "dateAddedTricareNoPay", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "TRICARE NO-PAY UPDATED BY", "tricareNoPayUpdatedBy", "POINTER", "3", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TRICARE DATE LAST UPDTD NO-PAY", "tricareDateLastUpdtdNoPay", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "CARC DECR AMNT TRICARE NO-PAY", "carcDecrAmntTricareNoPay", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "COMMENT TRICARE NO-PAY", "commentTricareNoPay", "STRING", "3", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_344_62_0(list);
    return new FileManDD.FileSchema("344.62", "RCDPE CARC-RARC AUTO DEC", "^RCY(344.62,", List.copyOf(list));
  }

  private static void addFields_344_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIMESTAMP", "timestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MODIFIED IEN", "modifiedIen", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CHANGED BY", "changedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CHANGED FIELD", "changedField", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MODIFIED FILE", "modifiedFile", "SET_OF_CODES", "0", "5", "", List.of("344.6:RCDPE AUTO-PAY EXCLUSION", "344.61:RCDPE PARAMETER"), false));
    list.add(new FileManDD.FieldSpec(".06", "NEW VALUE", "newValue", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "OLD VALUE", "oldValue", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "COMMENT", "comment", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_344_7_0(list);
    return new FileManDD.FileSchema("344.7", "RCDPE PARAMETER AUDIT", "^RCY(344.7,", List.copyOf(list));
  }

  private static void addFields_344_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIMESTAMP", "timestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RECEIPT #", "receipt", "POINTER", "0", "3", "344", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSACTION #", "transaction", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AMOUNT", "amount", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLAIM #", "claim", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DISPOSITION OF SUSPENSE", "dispositionOfSuspense", "SET_OF_CODES", "0", "7", "", List.of("I:In Suspense", "P:Paid", "R:Refund Sent"), false));
    list.add(new FileManDD.FieldSpec(".08", "REASON TEXT", "reasonText", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MULTI TRANS SPLIT", "multiTransSplit", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_344_71_0(list);
    return new FileManDD.FileSchema("344.71", "RCDPE SUSPENSE AUDIT", "^RCY(344.71,", List.copyOf(list));
  }

  private static void addFields_344_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIMESTAMP", "timestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ERA #", "era", "POINTER", "0", "3", "344.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "OLD STATUS", "oldStatus", "SET_OF_CODES", "0", "4", "", List.of("0:UNPOSTED", "1:PARTIAL", "2:COMPLETE", "3:QUEUED"), false));
    list.add(new FileManDD.FieldSpec(".05", "NEW STATUS", "newStatus", "SET_OF_CODES", "0", "5", "", List.of("0:UNPOSTED", "1:PARTIAL", "2:COMPLETE", "3:QUEUED"), false));
    list.add(new FileManDD.FieldSpec(".06", "REASON", "reason", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_344_72_0(list);
    return new FileManDD.FileSchema("344.72", "RCDPE AUTO-POST AUDIT", "^RCY(344.72,", List.copyOf(list));
  }

  private static void addFields_344_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECEIPT #", "receipt", "POINTER", "0", "1", "344", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LINE NUMBER", "lineNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "RECEIPT COMMENT", "receiptComment", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_344_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_344_73_0(list);
    return new FileManDD.FileSchema("344.73", "RCDPE COMMENT HISTORY", "^RCY(344.73,", List.copyOf(list));
  }

  private static void addFields_344_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHARGE", "charge", "POINTER", "0", "1", "350", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "THIRD PARTY BILL", "thirdPartyBill", "POINTER", "0", "2", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ERA DETAIL", "eraDetail", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RECEIPT TRANSACTION", "receiptTransaction", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_344_74_0(list);
    return new FileManDD.FileSchema("344.74", "RCDPE FIRST PARTY CHARGE QUEUE", "^RCY(344.74,", List.copyOf(list));
  }

  private static void addFields_344_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENABLED/DISABLE", "enabledDisable", "SET_OF_CODES", "0", "2", "", List.of("0:DISABLED", "1:ENABLED"), false));
    list.add(new FileManDD.FieldSpec("1", "ROUTINE", "routine", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_344_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_344_9_0(list);
    return new FileManDD.FileSchema("344.9", "RCDPE DM REPORT PARAMETERS", "^RCDM(344.9,", List.copyOf(list));
  }

  private static void addFields_344_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MONTH/YEAR", "monthYear", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:REPORT QUEUED", "2:REPORT STARTED", "3:REPORT COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".04", "START RUN DATE", "startRunDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "END RUN DATE", "endRunDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EXTRACT MESSAGE", "extractMessage", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EXTRACT MESSAGE SENT", "extractMessageSent", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_344_91_0(list);
    return new FileManDD.FileSchema("344.91", "RCDPE DM REPORT ARCHIVE", "^RCDM(344.91,", List.copyOf(list));
  }

  private static void addFields_345_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STOP DATE", "stopDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODIFIED DATE", "modifiedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NOTES", "notes", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RECORD CHANGE DATE", "recordChangeDate", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_345() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_345_0(list);
    return new FileManDD.FileSchema("345", "AR EDI CARC DATA", "^RC(345,", List.copyOf(list));
  }

  private static void addFields_345_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PLB CODE", "plbCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STOP DATE", "stopDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MODIFIED DATE", "modifiedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DESCRIPTION", "description", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_345_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_345_1_0(list);
    return new FileManDD.FileSchema("345.1", "AR PLB ADJUST CODE", "^RC(345.1,", List.copyOf(list));
  }

  private static void addFields_346_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STOP DATE", "stopDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODIFIED DATE", "modifiedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NOTES", "notes", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RECORD CHANGE DATE", "recordChangeDate", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_346() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_346_0(list);
    return new FileManDD.FileSchema("346", "AR EDI RARC DATA", "^RC(346,", List.copyOf(list));
  }

  private static void addFields_347_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "POINTER", "0", "2", "347.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:NOT-SENT", "1:SENT", "2:ACCEPTED", "3:REJECTED"), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "IDENTIFIER", "identifier", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "AR BILL NUMBER", "arBillNumber", "POINTER", "0", "7", "430", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "AR TRANSACTION", "arTransaction", "POINTER", "0", "8", "433", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FMS DOCUMENT NUMBER", "fmsDocumentNumber", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "FMS BATCH NUMBER", "fmsBatchNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "FUND", "fund", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "AMOUNT", "amount", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "RECEIPT #", "receipt", "POINTER", "1", "3", "344", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FMS TRANSMISSION DATE", "fmsTransmissionDate", "DATE_FM", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_347() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_347_0(list);
    return new FileManDD.FileSchema("347", "AR FMS DOCUMENT", "^RC(347,", List.copyOf(list));
  }

  private static void addFields_347_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_347_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_347_1_0(list);
    return new FileManDD.FileSchema("347.1", "AR FMS DOCUMENT TYPE", "^RC(347.1,", List.copyOf(list));
  }

  private static void addFields_347_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE CODE", "sourceCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_347_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_347_3_0(list);
    return new FileManDD.FileSchema("347.3", "REVENUE SOURCE CODE", "^RC(347.3,", List.copyOf(list));
  }

  private static void addFields_347_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANS TYPE", "transType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOCUMENT TYPE", "documentType", "SET_OF_CODES", "0", "2", "", List.of("1:BILLING DOCUMENT (DETAIL)", "2:CASH RECEIPT (DEATIL)", "3:CASH RECEIPT (SUMMARY)", "4:OVER PAYMENT", "5:WRITE OFF (DETAIL)", "6:WRITE OFF (SUMMARY)", "7:STANDARD VOUCHER (SUMMARY)", "0:INACTIVE DOCUMENT TYPE"), false));
    list.add(new FileManDD.FieldSpec(".03", "CR TYPE", "crType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "WR TYPE", "wrType", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BD TYPE", "bdType", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("1:EMPLOYEE/EX-EMPLOYEE", "2:VENDOR", "3:ALL"), false));
    list.add(new FileManDD.FieldSpec(".07", "TR TYPE", "trType", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_347_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_347_4_0(list);
    return new FileManDD.FileSchema("347.4", "AR/FMS DOCUMENTS", "^PRCA(347.4,", List.copyOf(list));
  }

  private static void addFields_348_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_348() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_348_0(list);
    return new FileManDD.FileSchema("348", "AR NATIONAL DATA BASE CRITERIA", "^RC(348,", List.copyOf(list));
  }

  private static void addFields_348_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SGL ACCOUNT", "sglAccount", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COLLECTION %", "collection", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "WRITE-OFF %", "writeOff", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CONTRACTUAL ADJUSTMENT %", "contractualAdjustment", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "CANCELLATION %", "cancellation", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PENDING DISPOSITION %", "pendingDisposition", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PREV. WO EST.", "prevWoEst", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "CURRENT EST. WRITE-OFF AMT.", "currentEstWriteOffAmt", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PREV. CA EST.", "prevCaEst", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "CURRENT EST. CONT. ADJ. AMT.", "currentEstContAdjAmt", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "CONT. ADJ. CODESHEET AMT.", "contAdjCodesheetAmt", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "WRITE OFF CODESHEET AMT.", "writeOffCodesheetAmt", "NUMBER", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "CURR. ACT. WO AMOUNT", "currActWoAmount", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CURR. ACT. CA AMOUNT", "currActCaAmount", "NUMBER", "0", "14", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_348_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_348_1_0(list);
    return new FileManDD.FileSchema("348.1", "BAD DEBT ALLOWANCE", "^RC(348.1,", List.copyOf(list));
  }

  private static void addFields_348_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CALENDAR YEAR", "calendarYear", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REFUND CODE", "refundCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REVERSAL CODE", "reversalCode", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_348_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_348_2_0(list);
    return new FileManDD.FileSchema("348.2", "TOP REFUND/REVERSAL CODES", "^RC(348.2,", List.copyOf(list));
  }

  private static void addFields_348_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATCH NUMBER", "batchNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BATCH DATE", "batchDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("P:PENDING", "T:TRANSMITTED", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".04", "BATCH TYPE", "batchType", "SET_OF_CODES", "0", "4", "", List.of("D:DAILY", "H:HISTORICAL", "A:ACTIVE", "R:DEPOSITS/RECEIPTS", "C:CURRENT FY", "E:FY 05", "P:PRE-REGISTRATION", "B:BUFFER", "I:IB COPAY"), false));
    list.add(new FileManDD.FieldSpec(".05", "BATCH SEQUENCE NUMBER", "batchSequenceNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TOTAL BATCH SEQUENCE NUMBER", "totalBatchSequenceNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF RECORDS", "numberOfRecords", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACK RECEIVED DATE/TIME", "ackReceivedDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ARC ACK RECEIVED DATE/TIME", "arcAckReceivedDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "COPAY MONTH/YEAR", "copayMonthYear", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "BILL NUMBER", "billNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "AR BATCH PAYMENT", "arBatchPayment", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "COPAY PATIENT", "copayPatient", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRE-REGISTRATION MONTH/YEAR", "preRegistrationMonthYear", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INSURANCE BUFFER MONTH/YEAR", "insuranceBufferMonthYear", "DATE_FM", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_348_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_348_4_0(list);
    return new FileManDD.FileSchema("348.4", "AR DATA QUEUE", "^RCXV(", List.copyOf(list));
  }

  private static void addFields_348_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE ID", "errorCodeId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELD NAME/ACTION", "fieldNameAction", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECORD TYPE", "recordType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR MESSAGE", "errorMessage", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_348_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_348_5_0(list);
    return new FileManDD.FileSchema("348.5", "TCS IAI ERROR CODES", "^RC(348.5,", List.copyOf(list));
  }

  private static void addFields_348_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACTION CODE", "actionCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTION DESCRIPTION", "actionDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RECORD TYPE", "recordType", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_348_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_348_6_0(list);
    return new FileManDD.FileSchema("348.6", "TCS IAI ACTION CODES", "^RC(348.6,", List.copyOf(list));
  }

  private static void addFields_348_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD TYPE ID", "recordTypeId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECORD TYPE DESCRIPTION", "recordTypeDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATA TYPE", "dataType", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_348_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_348_7_0(list);
    return new FileManDD.FileSchema("348.7", "TCS IAI RECORD TYPES", "^RC(348.7,", List.copyOf(list));
  }

  private static void addFields_349_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMISSION RECORD ID", "transmissionRecordId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSMISSION TYPE", "transmissionType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE SEQUENCE", "messageSequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MESSAGE TOTAL", "messageTotal", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SITE", "site", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FACILITY PHONE NUMBER", "facilityPhoneNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL RECORDS IN MESSAGE", "totalRecordsInMessage", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MESSAGE AMOUNT", "messageAmount", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATEMENT DATE", "statementDate", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROCESS DATE", "processDate", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE CREATED", "dateCreated", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "MAILMAN MESSAGE", "mailmanMessage", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SITE STREET ADDRESS1", "siteStreetAddress1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SITE STREET ADDRESS2", "siteStreetAddress2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SITE CITY", "siteCity", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SITE STATE", "siteState", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SITE ZIP CODE", "siteZipCode", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMOTE RECEPIENT", "remoteRecepient", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REMOTE DOMAIN", "remoteDomain", "POINTER", "2", "2", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LOCAL MAILGROUP", "localMailgroup", "POINTER", "2", "3", "3.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_349() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_349_0(list);
    return new FileManDD.FileSchema("349", "AR TRANSMISSION RECORDS", "^RCT(349,", List.copyOf(list));
  }

  private static void addFields_349_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPANDED NAME", "expandedName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "PURGE FREQUENCY", "purgeFrequency", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LOCAL ADDRESSEE", "localAddressee", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCAL MAILGROUP", "localMailgroup", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "REMOTE ADDRESSEE", "remoteAddressee", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "REMOTE DOMAIN", "remoteDomain", "POINTER", "3", "2", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DOMAIN NAME", "domainName", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "RC MAIL ADDRESS", "rcMailAddress", "STRING", "3", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("35", "RC DEATH NOTIFICATION ADDRESS", "rcDeathNotificationAddress", "STRING", "3", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("41", "LAST MESSAGE ACK", "lastMessageAck", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "FINAL MESSAGE ACK", "finalMessageAck", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "LAST MESSAGE NUMBER", "lastMessageNumber", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ACK MESSAGES", "ackMessages", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DIVISION OF CARE", "divisionOfCare", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_349_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_349_1_0(list);
    return new FileManDD.FileSchema("349.1", "AR TRANSMISSION TYPE", "^RCT(349.1,", List.copyOf(list));
  }

  private static void addFields_349_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "340", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SSN", "ssn", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT NAME", "patientName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AMOUNT DUE", "amountDue", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PREV BAL", "prevBal", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TOTAL CHARGES", "totalCharges", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL CREDITS", "totalCredits", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NEW BALANCE", "newBalance", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROCESS#", "process", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROCESS END TIME", "processEndTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PS SEGMENT", "psSegment", "POINTER", "0", "11", "349", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "INVALID STATEMENT ERROR", "invalidStatementError", "POINTER", "0", "12", "349.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PRINCIPAL", "principal", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "INTEREST", "interest", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ADMIN", "admin", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "MARSHAL FEES", "marshalFees", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "COURT COSTS", "courtCosts", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "CCPC FILE BUILT", "ccpcFileBuilt", "SET_OF_CODES", "0", "18", "", List.of("0:NOT BUILT", "1:BUILT"), false));
    list.add(new FileManDD.FieldSpec("11", "ADDRESS 1", "address1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ADDRESS 2", "address2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ADDRESS 3", "address3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATE", "state", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FOREIGN COUNTRY", "foreignCountry", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PD LINE", "pdLine", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SPECIAL NOTICES", "specialNotices", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PARAGRAPH CODES", "paragraphCodes", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ERROR CODE(S)", "errorCodeS", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CCPC PRINTED", "ccpcPrinted", "SET_OF_CODES", "6", "1", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("62", "LARGE PRINT NEEDED ON STMT", "largePrintNeededOnStmt", "SET_OF_CODES", "7", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_349_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_349_2_0(list);
    return new FileManDD.FileSchema("349.2", "AR CCPC STATEMENTS", "^RCPS(349.2,", List.copyOf(list));
  }

  private static void addFields_349_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE NUMBER", "messageNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUBJECT", "subject", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SENDER", "sender", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RECEIPIENT", "receipient", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE", "date", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CONFIRMATION", "confirmation", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ERROR", "error", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMMENTS", "comments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PURGE DATE", "purgeDate", "DATE_FM", "4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_349_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_349_3_0(list);
    return new FileManDD.FileSchema("349.3", "AR RC TRANSMISSIONS", "^RCT(349.3,", List.copyOf(list));
  }

  private static void addFields_349_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXPANDED NAME", "expandedName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "430.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONTRACTUAL ADJUSTMENT", "contractualAdjustment", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_349_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_349_4_0(list);
    return new FileManDD.FileSchema("349.4", "AR RC TRANSACTION CODES", "^RCT(349.4,", List.copyOf(list));
  }

  private static void addFields_349_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR NAME", "errorName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ERROR TYPE", "errorType", "POINTER", "0", "2", "349.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR ACTION", "errorAction", "SET_OF_CODES", "0", "3", "", List.of("R:RE-TRANSMIT", "S:SEND MESSAGE"), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR DESCRIPTION", "errorDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXPANDED DESCRIPTION", "expandedDescription", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_349_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_349_7_0(list);
    return new FileManDD.FileSchema("349.7", "CCPC STATEMENT ERRORS", "^RCPSE(349.7,", List.copyOf(list));
  }

  private static void addFields_349_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_349_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_349_8_0(list);
    return new FileManDD.FileSchema("349.8", "CCPC ERROR TYPE", "^RCPSS(349.8,", List.copyOf(list));
  }

  private static void addFields_349_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "349.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE SEQUENCE RECEIVED", "messageSequenceReceived", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LAST MESSAGE SEQUENCE RECEIVED", "lastMessageSequenceReceived", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REMOTE USER", "remoteUser", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DOMAIN NAME", "domainName", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DOMAIN", "domain", "POINTER", "1", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ACTIVE", "active", "SET_OF_CODES", "2", "1", "", List.of("1:ACTIVE", "0:NOT ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_349_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_349_9_0(list);
    return new FileManDD.FileSchema("349.9", "AR TRANSMISSION SEGMENTS", "^RCT(349.9,", List.copyOf(list));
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

  private static void addFields_430_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REFER TO DMC?", "referToDmc", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES", "2:PRIOR TO 8/1/15", "3:8/1/15 AND AFTER", "4:PRIOR TO 8/1/19", "5:8/1/19 AND AFTER"), false));
    list.add(new FileManDD.FieldSpec("1.02", "REFER TO TOP?", "referToTop", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES", "2:PRIOR TO 8/1/15", "3:8/1/15 AND AFTER", "4:PRIOR TO 8/1/19", "5:8/1/19 AND AFTER"), false));
    list.add(new FileManDD.FieldSpec("1.03", "REFER TO CS?", "referToCs", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES", "2:PRIOR TO 8/1/15", "3:8/1/15 AND AFTER", "4:PRIOR TO 8/1/19", "5:8/1/19 AND AFTER"), false));
    list.add(new FileManDD.FieldSpec("1.04", "DISPLAY IN BILL PROFILE?", "displayInBillProfile", "SET_OF_CODES", "1", "4", "", List.of("1:RX", "2:OUTPATIENT", "3:LTC", "4:INPATIENT", "5:CC RX"), false));
    list.add(new FileManDD.FieldSpec("1.05", "DISP BILL PROF DESC INFO?", "dispBillProfDescInfo", "SET_OF_CODES", "1", "5", "", List.of("1:RX DISPLAY", "2:OUTPATIENT DISPLAY", "3:INPATIENT DISPLAY", "4:COMM CARE RX DISPLAY", "5:OPT LTC DISPLAY", "6:INPT LTC DISPLAY", "7:CC LTC DISPLAY"), false));
    list.add(new FileManDD.FieldSpec("1.06", "ELIG FOR RPP", "eligForRpp", "SET_OF_CODES", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PRINT SPECIAL NOTICE?", "printSpecialNotice", "SET_OF_CODES", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT", "segment", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GL #", "gl", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ALD CODE", "aldCode", "POINTER", "0", "5", "420.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("P:PATIENT", "O:OTHER-PERSON", "T:THIRD PARTY", "V:VENDOR", "C:MEANS TEST PATIENT", "N:INSTITUTION"), true));
    list.add(new FileManDD.FieldSpec("6", "CATEGORY NUMBER", "categoryNumber", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "RECEIVABLE CODE", "receivableCode", "SET_OF_CODES", "0", "8", "", List.of("1:FEDERAL", "2:NON-FEDERAL"), false));
    list.add(new FileManDD.FieldSpec("9", "CHARGE INTEREST?", "chargeInterest", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("10", "CHARGE ADMINISTRATIVE?", "chargeAdministrative", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("11", "CHARGE PENALTY?", "chargePenalty", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "ACCRUED?", "accrued", "SET_OF_CODES", "0", "9", "", List.of("1:ACCRUED", "0:NON-ACCRUED", "2:EITHER"), false));
    list.add(new FileManDD.FieldSpec("13", "REFUND/REIMBURSEMENT", "refundReimbursement", "SET_OF_CODES", "0", "13", "", List.of("1:REFUND", "2:REIMBURSEMENT"), false));
    list.add(new FileManDD.FieldSpec("14", "PARAGRAPH CODES", "paragraphCodes", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("580000.01", "COLLECT?", "collect", "SET_OF_CODES", "AJK1UB", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_430_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_430_2_0(list);
    return new FileManDD.FileSchema("430.2", "ACCOUNTS RECEIVABLE CATEGORY", "^PRCA(430.2,", List.copyOf(list));
  }

  private static void addFields_430_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS NUMBER", "statusNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CALM CODE TYPE", "calmCodeType", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "OLD BILL STATUS", "oldBillStatus", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "CBO EXTRACT FLAG", "cboExtractFlag", "SET_OF_CODES", "0", "6", "", List.of("1:Include", "0:Do not Include"), false));
    list.add(new FileManDD.FieldSpec("6", "REPAYMENT PLAN PROCESSING", "repaymentPlanProcessing", "SET_OF_CODES", "0", "7", "", List.of("I:INCREASE", "P:PAYMENT", "D:DECREASE"), false));
    list.add(new FileManDD.FieldSpec("580000.01", "TRANSACTION CODE", "transactionCode", "POINTER", "580000", "1", "580950.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_430_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_430_3_0(list);
    return new FileManDD.FileSchema("430.3", "ACCOUNTS RECEIVABLE TRANS.TYPE", "^PRCA(430.3,", List.copyOf(list));
  }

  private static void addFields_430_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CATEGORY", "category", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_430_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_430_5_0(list);
    return new FileManDD.FileSchema("430.5", "AR RETURN REASON CODE", "^PRCA(430.5,", List.copyOf(list));
  }

  private static void addFields_430_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BRIEF NAME", "briefName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("CP:PATIENT", "V:VENDOR", "NT:THIRD PARTY/INSTITUTION", "O:PERSON", "X:ALL TYPE", "NOPV:VENDOR/PERSON/PATIENT/INSTITUTION", "IO:INSURANCE/PERSON", "NV:INSTITUTION/VENDOR", "VO:VENDOR/PERSON", "VON:VENDOR/PERSON/INSTITUTION"), true));
  }

  private static FileManDD.FileSchema buildSchema_430_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_430_6_0(list);
    return new FileManDD.FileSchema("430.6", "AR DEBT LIST", "^PRCA(430.6,", List.copyOf(list));
  }

  private static void addFields_430_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPORT MONTH/YEAR", "reportMonthYear", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT START DATE", "reportStartDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORT END DATE", "reportEndDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE REPORT UPDATED", "dateReportUpdated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "AR BILL NUMBER", "arBillNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_430_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_430_7_0(list);
    return new FileManDD.FileSchema("430.7", "AR DEBT COLLECTOR DATA", "^PRCA(430.7,", List.copyOf(list));
  }

  private static void addFields_430_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER", "identifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEBTOR", "debtor", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SSN", "ssn", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSACTION NO.", "transactionNo", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RECORD", "recordVal", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_430_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_430_8_0(list);
    return new FileManDD.FileSchema("430.8", "AR ARCHIVE", "^PRCAK(430.8,", List.copyOf(list));
  }

  private static void addFields_433_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BILL NUMBER", "billNumber", "POINTER", "0", "2", "430", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CALM CODE DONE", "calmCodeDone", "SET_OF_CODES", "0", "3", "", List.of("1:NOT DONE", "0:DONE"), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION STATUS", "transactionStatus", "SET_OF_CODES", "0", "4", "", List.of("1:INCOMPLETE", "2:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("5", "DATE CALM DONE", "dateCalmDone", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "BRIEF COMMENT", "briefComment", "STRING", "5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.03", "FOLLOW-UP DATE", "followUpDate", "DATE_FM", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SEGMENT", "segment", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "RC DOJ CODE", "rcDojCode", "SET_OF_CODES", "0", "7", "", List.of("DC:REGIONAL COUNSEL", "DOJ:DEPARTMENT OF JUSTICE", "IRS:INTERNAL REVENUE SERVICE", "RC:REGIONAL COUNSEL", "TOP:TREASURY OFFSET PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("8", "APPROPRIATION SYMBOL", "appropriationSymbol", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INCOMPLETE TRANSACTION FLAG", "incompleteTransactionFlag", "SET_OF_CODES", "0", "10", "", List.of("1:INCOMPLETE TRANSACTION"), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSACTION DATE", "transactionDate", "DATE_FM", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "TRANSACTION TYPE", "transactionType", "POINTER", "1", "2", "430.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "RECEIPT #", "receipt", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADJUSTMENT NUMBER", "adjustmentNumber", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TRANS. AMOUNT", "transAmount", "NUMBER", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SENT RECEIPT", "sentReceipt", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "TERMINATION REASON", "terminationReason", "SET_OF_CODES", "1", "7", "", List.of("1:DEBTOR'S DEATH", "2:BANKRUPTCY", "3:INABILITY TO LOCATE", "4:WAIVED", "5:COMPROMISED", "6:A DEBT UNDER $25", "7:INABILITY TO COLLECT", "8:INCORRECT BILLING", "9:OTHERS"), false));
    list.add(new FileManDD.FieldSpec("18", "AMENDMENT TYPE", "amendmentType", "POINTER", "1", "8", "430.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PREPAYMT TRANS.", "prepaymtTrans", "POINTER", "5", "1", "433", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "IRS LOC.COST", "irsLocCost", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "CREDIT REP.COST", "creditRepCost", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DMV LOC.COST", "dmvLocCost", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CONSUMER REP.AGENCY COST", "consumerRepAgencyCost", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MARSHAL FEE", "marshalFee", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COURT COST", "courtCost", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "INT.CHARGE", "intCharge", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ADM.CHARGE", "admCharge", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PENALTY CHARGE", "penaltyCharge", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PRIN.COLLECTED", "prinCollected", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "INTEREST COLLECTED", "interestCollected", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ADMIN.COLLECTED", "adminCollected", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MARSHAL FEE COLLECTED", "marshalFeeCollected", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "COURT COST COLLECTED", "courtCostCollected", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "COMMENTS", "comments", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PROCESSED BY", "processedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "EOB CODE", "eobCode", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DESCRIPTION", "description", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "PRINCIPAL BALANCE", "principalBalance", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "INTEREST BALANCE", "interestBalance", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "ADMIN. BALANCE", "adminBalance", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "MARSHAL FEE", "marshalFee2", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "COURT COST", "courtCost2", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "TRANS. COMMENTS", "transComments", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "EXCESS PAYMENT", "excessPayment", "NUMBER", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "CONTRACTUAL ADJUSTMENT", "contractualAdjustment", "SET_OF_CODES", "8", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("89", "CO-PAY EXEMPTION TRANSACTION?", "coPayExemptionTransaction", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("90", "*SUSPENSION TYPE", "suspensionType", "SET_OF_CODES", "1", "11", "", List.of("0:NON-COPAY SUSPENSION", "1:INITIAL CO-PAY WAIVER", "2:APPEAL CO-PAY WAIVER", "3:ADMINISTRATIVE SUSPENSION", "4:COMPROMISE", "5:TERMINATION", "6:BANKRUPTCY CHAP 7", "7:BANKRUPTCY CHAP 13", "8:BANKRUPTCY OTHER", "9:PROBATE", "10:CHOICE", "11:DISPUTE"), false));
    list.add(new FileManDD.FieldSpec("90.1", "SUSPENSION TYPE", "suspensionType2", "POINTER", "1", "12", "433.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "AMOUNT PAID TO MCCF", "amountPaidToMccf", "NUMBER", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "AMOUNT PAID TO HSIF", "amountPaidToHsif", "NUMBER", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "HARTFORD/USAA SETTLEMENT", "hartfordUsaaSettlement", "SET_OF_CODES", "9", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("94", "AUTO-DECREASE 3RD PARTY BILL", "autoDecrease3rdPartyBill", "POINTER", "9", "4", "430", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "ERA", "era", "POINTER", "0", "11", "344.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_433() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(56);
    addFields_433_0(list);
    return new FileManDD.FileSchema("433", "AR TRANSACTION", "^PRCA(433,", List.copyOf(list));
  }

  private static void addFields_433_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_433_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_433_001_0(list);
    return new FileManDD.FileSchema("433.001", "AR SUSPENSION TYPES", "^PRCA(433.001,", List.copyOf(list));
  }

  private static void addFields_436_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT ACCOUNT NUMBER", "patientAccountNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MEDICARE TYPE", "medicareType", "SET_OF_CODES", "0", "2", "", List.of("A:PART A"), false));
    list.add(new FileManDD.FieldSpec(".03", "SUBSCRIBER ID (HICN)", "subscriberIdHicn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CLAIM YEAR", "claimYear", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DCN", "dcn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CASH DEDUCTIBLE SUBMITTED", "cashDeductibleSubmitted", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CASH DEDUCTIBLE AVAILABLE", "cashDeductibleAvailable", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SERVICE START DATE", "serviceStartDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SERVICE END DATE", "serviceEndDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "REPORT DATE", "reportDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "BILL NO.", "billNo", "POINTER", "1", "1", "430", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "MDA REVIEW STATUS", "mdaReviewStatus", "SET_OF_CODES", "1", "2", "", List.of("0:NOT REVIEWED", "1:REVIEW IN PROCESS", "2:REVIEW COMPLETE", "3:REVIEW COMPLETE/REMOVE ENTRY"), false));
    list.add(new FileManDD.FieldSpec("1.03", "DIVISION", "division", "POINTER", "1", "3", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMMENT DATE TIME", "commentDateTime", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_436_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_436_1_0(list);
    return new FileManDD.FileSchema("436.1", "AR MEDICARE DEDUCTIBLE ALERTS PART A", "^PRCA(436.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(346) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String code,
      String startDate,
      String stopDate,
      String modifiedDate,
      String recordChangeDate,
      String notes,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "346",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, code);
      if (startDate != null && !startDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, startDate);
      if (stopDate != null && !stopDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, stopDate);
      if (modifiedDate != null && !modifiedDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, modifiedDate);
      if (recordChangeDate != null && !recordChangeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, recordChangeDate);
      if (notes != null && !notes.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, notes);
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
      return new State(id, "PRCA", 261, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prca-261-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prca-261-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prca-261-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRCA261Entity(EventSourcedEntityContext context) {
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

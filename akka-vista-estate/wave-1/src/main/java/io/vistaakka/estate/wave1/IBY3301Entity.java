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
 *   Prefix: IBY3 | Name: INCOME EXEMPTION PATCH | ^DIC(9.4) IEN: 301 | Wave: 1
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 371 total ^DD fields) | Primary File: #354.1 (^IBA(354.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 8
 */
@Component(id = "vista-iby3-301")
public class IBY3301Entity extends EventSourcedEntity<IBY3301Entity.State, IBY3301Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("350:^IB(", "350.9:^IBE(350.9,", "354:^IBA(354,", "354.1:^IBA(354.1,", "354.2:^IBE(354.2,", "354.3:^IBE(354.3,", "354.4:^IBA(354.4,", "354.5:^IBE(354.5,", "354.6:^IBE(354.6,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "354.1";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 371;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("350", buildSchema_350());
    map.put("350.9", buildSchema_350_9());
    map.put("354", buildSchema_354());
    map.put("354.1", buildSchema_354_1());
    map.put("354.2", buildSchema_354_2());
    map.put("354.3", buildSchema_354_3());
    map.put("354.4", buildSchema_354_4());
    map.put("354.5", buildSchema_354_5());
    map.put("354.6", buildSchema_354_6());
    return Map.copyOf(map);
  }

  private static void addFields_350_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTION TYPE", "actionType", "POINTER", "0", "3", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RESULTING FROM", "resultingFrom", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "POINTER", "0", "5", "350.21", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "UNITS", "units", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL CHARGE", "totalCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PARENT CHARGE", "parentCharge", "POINTER", "0", "9", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCELLATION REASON", "cancellationReason", "POINTER", "0", "10", "350.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "AR BILL NUMBER", "arBillNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AR TRANSACTION NUMBER", "arTransactionNumber", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INSTITUTION", "institution", "POINTER", "0", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE BILLED FROM", "dateBilledFrom", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE BILLED TO", "dateBilledTo", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PARENT EVENT", "parentEvent", "POINTER", "0", "16", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "EVENT DATE", "eventDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DATE LAST BILLED", "dateLastBilled", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "IB COPAY TRANSACTION NUMBER", "ibCopayTransactionNumber", "POINTER", "0", "19", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CLINIC STOP", "clinicStop", "POINTER", "0", "20", "352.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "GMT RELATED", "gmtRelated", "SET_OF_CODES", "0", "21", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "COPAYMENT TIER", "copaymentTier", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER LAST UPDATING", "userLastUpdating", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHAMPVA ADM DATE", "champvaAdmDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ON HOLD DATE", "onHoldDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HOLD-REVIEW DATE", "holdReviewDate", "DATE_FM", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_350_0(list);
    return new FileManDD.FileSchema("350", "INTEGRATED BILLING ACTION", "^IB(", List.copyOf(list));
  }

  private static void addFields_350_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FACILITY NAME", "facilityName", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FILE IN BACKGROUND", "fileInBackground", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "FILER STARTED", "filerStarted", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FILER STOPPED", "filerStopped", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FILER LAST RAN", "filerLastRan", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILER UCI,VOL", "filerUciVol", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FILER HANG TIME", "filerHangTime", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "COPAY BACKGROUND ERROR GROUP", "copayBackgroundErrorGroup", "POINTER", "0", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "FILER QUEUED", "filerQueued", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "MEANS TEST BILLING MAIL GROUP", "meansTestBillingMailGroup", "POINTER", "0", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PER DIEM START DATE", "perDiemStartDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COPAY EXEMPTION MAIL GROUP", "copayExemptionMailGroup", "POINTER", "0", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "USE ALERTS", "useAlerts", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "SUPPRESS MT INS BULLETIN", "suppressMtInsBulletin", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "LAST LTC COMPLETION DATE", "lastLtcCompletionDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DATE/TIME SYSTEM LAST UPDATED", "dateTimeSystemLastUpdated", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "NAME OF CLAIM FORM SIGNER", "nameOfClaimFormSigner", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "TITLE OF CLAIM FORM SIGNER", "titleOfClaimFormSigner", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.04", "*REMARKS ON EACH EDI CLAIM", "remarksOnEachEdiClaim", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.06", "BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.07", "BILL CANCELLATION MAILGROUP", "billCancellationMailgroup", "POINTER", "1", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "1", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.09", "BILL DISAPPROVED MAILGROUP", "billDisapprovedMailgroup", "POINTER", "1", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "*CAN INITIATOR REVIEW", "canInitiatorReview", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.14", "MAS SERVICE POINTER", "masServicePointer", "POINTER", "1", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.15", "CAN CLERK ENTER NON-PTF CODES?", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.16", "ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.17", "USE OP CPT SCREEN?", "useOpCptScreen", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.18", "*DEFAULT AMB SURG REV CODE", "defaultAmbSurgRevCode", "POINTER", "1", "18", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.19", "TRANSFER PROCEDURES TO SCHED?", "transferProceduresToSched", "SET_OF_CODES", "1", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.2", "HOLD MT BILLS W/INS", "holdMtBillsWIns", "SET_OF_CODES", "1", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.21", "MEDICARE PROVIDER NUMBER", "medicareProviderNumber", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.22", "MULTIPLE FORM TYPES", "multipleFormTypes", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.23", "CAN INITIATOR AUTHORIZE?", "canInitiatorAuthorize", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.24", "BASC START DATE", "bascStartDate", "DATE_FM", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.25", "DEFAULT DIVISION", "defaultDivision", "POINTER", "1", "25", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.27", "CMS-1500 ADDRESS COLUMN", "cms1500AddressColumn", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.28", "*DEFAULT RX REFILL REV CODE", "defaultRxRefillRevCode", "POINTER", "1", "28", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.29", "DEFAULT RX REFILL DX", "defaultRxRefillDx", "POINTER", "1", "29", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "DEFAULT RX REFILL CPT", "defaultRxRefillCpt", "POINTER", "1", "30", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.31", "UB-04 ADDRESS COLUMN", "ub04AddressColumn", "NUMBER", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.32", "CMS-1500 PRINT LEGACY ID", "cms1500PrintLegacyId", "SET_OF_CODES", "1", "32", "", List.of("Y:YES", "N:NO", "C:CONDITIONAL"), false));
    list.add(new FileManDD.FieldSpec("1.33", "UB-04 PRINT LEGACY ID", "ub04PrintLegacyId", "SET_OF_CODES", "1", "33", "", List.of("Y:YES", "N:NO", "C:CONDITIONAL"), false));
    list.add(new FileManDD.FieldSpec("2.01", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "2", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "CANCELLATION REMARK FOR FISCAL", "cancellationRemarkForFiscal", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "INPT HEALTH SUMMARY", "inptHealthSummary", "POINTER", "2", "8", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "OUTPT HEALTH SUMMARY", "outptHealthSummary", "POINTER", "2", "9", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "*FACILITY NAME FOR BILLING", "facilityNameForBilling", "STRING", "2", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.11", "SITE CONTACT PHONE NUMBER", "siteContactPhoneNumber", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "*CONVERSION LAST BILL DATE", "conversionLastBillDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "*CONVERSION BREAK DATE", "conversionBreakDate", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "COPAY EXEMPTION CONV. STARTED", "copayExemptionConvStarted", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "COPAY EXEMPTION LAST DFN", "copayExemptionLastDfn", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "TOTAL PATIENTS CONVERTED", "totalPatientsConverted", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "TOTAL PATIENTS EXEMPT", "totalPatientsExempt", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "TOTAL PATIENT NON-EXEMPT", "totalPatientNonExempt", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "COUNT OF EXEMPT BILLS", "countOfExemptBills", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "AMOUNT OF CHARGES CHECKED", "amountOfChargesChecked", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TOTAL EXEMPT DOLLAR AMOUNT", "totalExemptDollarAmount", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "AMOUNT OF NON-EXEMPT CHARGES", "amountOfNonExemptCharges", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "AMOUNT OF CANCELED CHARGES", "amountOfCanceledCharges", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.13", "COPAY EXEMPTION START DATE", "copayExemptionStartDate", "DATE_FM", "3", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.14", "COPAY EXEMPTION STOP DATE", "copayExemptionStopDate", "DATE_FM", "3", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.15", "NON-EXEMPT PATIENTS CONVERTED", "nonExemptPatientsConverted", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.16", "TOTAL BILLS DURING CONVERSION", "totalBillsDuringConversion", "NUMBER", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.17", "COUNT OF BILLS CANCELED", "countOfBillsCanceled", "NUMBER", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.18", "INSURANCE CONVERSION COMPLETE", "insuranceConversionComplete", "DATE_FM", "3", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.19", "BILL/CLAIMS CONV. COMPLETE", "billClaimsConvComplete", "DATE_FM", "3", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.2", "CURRENT INPATIENTS LOADED", "currentInpatientsLoaded", "DATE_FM", "3", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.01", "INSURANCE EXTENDED HELP", "insuranceExtendedHelp", "SET_OF_CODES", "4", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("4.02", "PATIENT OR INSURANCE COMPANY", "patientOrInsuranceCompany", "POINTER", "4", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "HEALTH INSURANCE POLICY", "healthInsurancePolicy", "STRING", "4", "3", "", List.of(), false));
  }

  private static void addFields_350_9_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("4.04", "NEW INSURANCE MAIL GROUP", "newInsuranceMailGroup", "POINTER", "4", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "CENTRAL COLLECTION MAIL GROUP", "centralCollectionMailGroup", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "4", "6", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "IVM CENTER MAIL GROUP", "ivmCenterMailGroup", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "INS. CO. DELETION TASK", "insCoDeletionTask", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "ADMISSION SHEET HEADER LINE 1", "admissionSheetHeaderLine1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "ADMISSION SHEET HEADER LINE 2", "admissionSheetHeaderLine2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "ADMISSION SHEET HEADER LINE 3", "admissionSheetHeaderLine3", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "CLAIMS TRACKING START DATE", "claimsTrackingStartDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "INPATIENT CLAIMS TRACKING", "inpatientClaimsTracking", "SET_OF_CODES", "6", "2", "", List.of("0:OFF", "1:INSURED AND UR ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.03", "OUTPATIENT CLAIMS TRACKING", "outpatientClaimsTracking", "SET_OF_CODES", "6", "3", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.04", "PRESCRIPTION CLAIMS TRACKING", "prescriptionClaimsTracking", "SET_OF_CODES", "6", "4", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.05", "PROSTHETICS CLAIMS TRACKING", "prostheticsClaimsTracking", "SET_OF_CODES", "6", "5", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.06", "USE ADMISSION SHEETS", "useAdmissionSheets", "SET_OF_CODES", "6", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.07", "RANDOM SAMPLE DATE", "randomSampleDate", "DATE_FM", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.08", "MEDICINE SAMPLE SIZE", "medicineSampleSize", "NUMBER", "6", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.09", "MEDICINE WEEKLY ADMISSIONS", "medicineWeeklyAdmissions", "NUMBER", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "MEDICINE RANDOM NUMBER", "medicineRandomNumber", "NUMBER", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.11", "MEDICINE ENTRIES MET", "medicineEntriesMet", "NUMBER", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "MEDICINE ADMISSION COUNTER", "medicineAdmissionCounter", "NUMBER", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "SURGERY SAMPLE SIZE", "surgerySampleSize", "NUMBER", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.14", "SURGERY WEEKLY ADMISSIONS", "surgeryWeeklyAdmissions", "NUMBER", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.15", "SURGERY RANDOM NUMBER", "surgeryRandomNumber", "NUMBER", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.16", "SURGERY ENTRIES MET", "surgeryEntriesMet", "NUMBER", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.17", "SURGERY ADMISSION COUNTER", "surgeryAdmissionCounter", "NUMBER", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.18", "PSYCH SAMPLE SIZE", "psychSampleSize", "NUMBER", "6", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.19", "PSYCH WEEKLY ADMISSIONS", "psychWeeklyAdmissions", "NUMBER", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "PSYCH RANDOM NUMBER", "psychRandomNumber", "NUMBER", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.21", "PSYCH ENTRIES MET", "psychEntriesMet", "NUMBER", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.22", "PSYCH ADMISSION COUNTER", "psychAdmissionCounter", "NUMBER", "6", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.23", "REPORTS ADD TO CLAIMS TRACKING", "reportsAddToClaimsTracking", "SET_OF_CODES", "6", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.24", "AUTO PRINT UNBILLED LIST", "autoPrintUnbilledList", "SET_OF_CODES", "6", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.25", "UNBILLED MAIL GROUP", "unbilledMailGroup", "POINTER", "6", "25", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "AUTO BILLER FREQUENCY", "autoBillerFrequency", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "LAST AUTO BILLER DATE", "lastAutoBillerDate", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "INPATIENT STATUS (AB)", "inpatientStatusAb", "SET_OF_CODES", "7", "3", "", List.of("1:Closed", "2:Released", "3:Transmitted"), false));
    list.add(new FileManDD.FieldSpec("7.04", "NUMBER OF DAYS PT CHARGES HELD", "numberOfDaysPtChargesHeld", "NUMBER", "7", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.05", "DEFAULT RX REFILL DX ICD-10", "defaultRxRefillDxIcd10", "POINTER", "7", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "LIVE TRANSMIT 837 QUEUE", "liveTransmit837Queue", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "DAYS TO WAIT TO PURGE MSGS", "daysToWaitToPurgeMsgs", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "AUTO TRANSMIT BILL FREQUENCY", "autoTransmitBillFrequency", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "MAX # BILLS IN A BATCH", "maxBillsInABatch", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "LAST 837 AUTO-TRANSMIT DATE", "last837AutoTransmitDate", "DATE_FM", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "HOURS TO TRANSMIT BILLS", "hoursToTransmitBills", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "ONLY 1 INS CO PER CLAIM BATCH", "only1InsCoPerClaimBatch", "SET_OF_CODES", "8", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.09", "TEST TRANSMIT 837 QUEUE", "testTransmit837Queue", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "EDI/MRA ACTIVATED", "ediMraActivated", "SET_OF_CODES", "8", "10", "", List.of("0:NOT EDI OR MRA", "1:EDI ONLY", "2:MRA ONLY", "3:BOTH EDI AND MRA"), false));
    list.add(new FileManDD.FieldSpec("8.11", "AUTOMATIC MRA EOB PROCESS?", "automaticMraEobProcess", "SET_OF_CODES", "8", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.12", "ALLOW MRA EOB PROCESSING?", "allowMraEobProcessing", "SET_OF_CODES", "8", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.13", "DATE MRA FIRST ACTIVATED", "dateMraFirstActivated", "DATE_FM", "8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "CMS-1500 AUTO PRINTER", "cms1500AutoPrinter", "POINTER", "8", "14", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.15", "UB-04 AUTO PRINTER", "ub04AutoPrinter", "POINTER", "8", "15", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.16", "EOB AUTO PRINTER", "eobAutoPrinter", "POINTER", "8", "16", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.17", "AUTOMATIC REG EOB PROCESS?", "automaticRegEobProcess", "SET_OF_CODES", "8", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.19", "MRA AUTO PRINTER", "mraAutoPrinter", "POINTER", "8", "19", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "DENTAL ENABLED?", "dentalEnabled", "SET_OF_CODES", "8", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.21", "837 FHIR ENABLED?", "f8_21_837FhirEnabled", "SET_OF_CODES", "8", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.22", "PCR LAST SEARCH DATE", "pcrLastSearchDate", "DATE_FM", "8", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.23", "PAYERID SWITCH DISABLED?", "payeridSwitchDisabled", "SET_OF_CODES", "8", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "BILLING PORT", "billingPort", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "AWP PORT", "awpPort", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.03", "TCP/IP ADDRESS", "tcpIpAddress", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.04", "PRIMARY BILLING TASK", "primaryBillingTask", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.05", "SECONDARY BILLING TASK", "secondaryBillingTask", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.06", "PRIMARY AWP TASK", "primaryAwpTask", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.07", "SECONDARY AWP TASK", "secondaryAwpTask", "STRING", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.08", "DATE PRIMARY TASK STARTED", "datePrimaryTaskStarted", "DATE_FM", "9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.09", "DATE PRIMARY TASK LAST RAN", "datePrimaryTaskLastRan", "DATE_FM", "9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "SHUTDOWN BACKGROUND JOBS", "shutdownBackgroundJobs", "SET_OF_CODES", "9", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.11", "TASK UCI,VOL", "taskUciVol", "STRING", "9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.12", "AWP CHARGE SET", "awpChargeSet", "POINTER", "9", "12", "363.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.13", "PRESCRIBER ID", "prescriberId", "STRING", "9", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.14", "DEA# OVERRIDE PRESC. ID ", "deaOverridePrescId", "SET_OF_CODES", "9", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.15", "PHARM CALC COMPOUND CODE", "pharmCalcCompoundCode", "SET_OF_CODES", "9", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.01", "PATIENT OR FACILITY", "patientOrFacility", "POINTER", "10", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "TP INPATIENT ACTIVE", "tpInpatientActive", "SET_OF_CODES", "10", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.03", "TP OUTPATIENT ACTIVE", "tpOutpatientActive", "SET_OF_CODES", "10", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.04", "TP PHARMACY ACTIVE", "tpPharmacyActive", "SET_OF_CODES", "10", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.05", "TP PROSTHETICS ACTIVE", "tpProstheticsActive", "SET_OF_CODES", "10", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11.01", "HIPAA NCPDP ACTIVE FLAG", "hipaaNcpdpActiveFlag", "SET_OF_CODES", "11", "1", "", List.of("1:Active", "0:Not Active"), false));
  }

  private static void addFields_350_9_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("11.03", "DEFAULT PAY-TO PROVIDER", "defaultPayToProvider", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "DEFAULT TRICARE PAY-TO PROV", "defaultTricarePayToProv", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "HMS DIRECTORY", "hmsDirectory", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "EII ACTIVE", "eiiActive", "SET_OF_CODES", "13", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13.03", "RESULT FILE NAME", "resultFileName", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.04", "DAY OF MONTH RESULT FILE DUE", "dayOfMonthResultFileDue", "NUMBER", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "DAYS BEFORE LATE MESSAGE SENT", "daysBeforeLateMessageSent", "NUMBER", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.06", "MAX EXT FILE QUE CONFIRM TIME", "maxExtFileQueConfirmTime", "NUMBER", "13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.07", "MAX NUM OF RECORDS PER MESSAGE", "maxNumOfRecordsPerMessage", "NUMBER", "13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.08", "EXTRACT FILES", "extractFiles", "MULTIPLE", "13.08", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRINTED CLAIMS RC EXCLUSIONS", "printedClaimsRcExclusions", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CMN CPT CODES", "cmnCptCodes", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PAY-TO PROVIDERS", "payToProviders", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BILLING PROVIDER FAC TYPES", "billingProviderFacTypes", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NON-MCCF RATE TYPES FOR PTP", "nonMccfRateTypesForPtp", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TRICARE PAY-TO PROVIDERS", "tricarePayToProviders", "MULTIPLE", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "RUNNING CLAIMSMANAGER?", "runningClaimsmanager", "SET_OF_CODES", "50", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.02", "CLAIMSMANAGER WORKING OK?", "claimsmanagerWorkingOk", "SET_OF_CODES", "50", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.03", "GENERAL ERROR MSG MAIL GROUP", "generalErrorMsgMailGroup", "POINTER", "50", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.04", "COMM ERR MSG MAIL GROUP", "commErrMsgMailGroup", "POINTER", "50", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.05", "CLAIMSMANAGER TCP/IP", "claimsmanagerTcpIp", "STRING", "50", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.06", "CLAIMSMANAGER PORTS", "claimsmanagerPorts", "MULTIPLE", "50.06", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.07", "MAILMAN MESSAGE FLAG", "mailmanMessageFlag", "SET_OF_CODES", "50", "7", "", List.of("P:PRIORITY", "N:NORMAL"), false));
    list.add(new FileManDD.FieldSpec("51.01", "FRESHNESS DAYS", "freshnessDays", "NUMBER", "51", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.02", "DAILY MAILMAN MSG", "dailyMailmanMsg", "SET_OF_CODES", "51", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.03", "DAILY MSG TIME", "dailyMsgTime", "STRING", "51", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.04", "MESSAGES MAILGROUP", "messagesMailgroup", "POINTER", "51", "4", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.05", "TIMEOUT DAYS", "timeoutDays", "NUMBER", "51", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.06", "NUMBER RETRIES", "numberRetries", "NUMBER", "51", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.07", "TIMEOUT MAILMAN MSG", "timeoutMailmanMsg", "SET_OF_CODES", "51", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.08", "INQUIRE INACTIVE INSURANCE", "inquireInactiveInsurance", "SET_OF_CODES", "51", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.09", "*INQUIRE POPULAR PAYERS", "inquirePopularPayers", "SET_OF_CODES", "51", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.1", "*NO. POPULAR PAYERS", "noPopularPayers", "NUMBER", "51", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.11", "*POPULAR INSUR CO. FROM DATE", "popularInsurCoFromDate", "DATE_FM", "51", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.12", "*POPULAR INSUR CO. THRU DATE", "popularInsurCoThruDate", "DATE_FM", "51", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.13", "HL7 RESPONSE PROCESSING", "hl7ResponseProcessing", "SET_OF_CODES", "51", "13", "", List.of("B:Batch", "I:Immediate"), true));
    list.add(new FileManDD.FieldSpec("51.14", "HL7 START TIME", "hl7StartTime", "STRING", "51", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.15", "HL7 MAXIMUM NUMBER", "hl7MaximumNumber", "NUMBER", "51", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.16", "*CONTACT PERSON", "contactPerson", "POINTER", "51", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.17", "BATCH EXTRACTS", "batchExtracts", "MULTIPLE", "51.17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.18", "*POPULAR PAYERS", "popularPayers", "MULTIPLE", "51.18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.19", "HL7 STOP TIME", "hl7StopTime", "STRING", "51", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.2", "FAILURE MAILMAN MSG", "failureMailmanMsg", "SET_OF_CODES", "51", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.21", "*MOST POPULAR LAST SAVE DATE", "mostPopularLastSaveDate", "DATE_FM", "51", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.22", "REGISTRATION COMPLETE", "registrationComplete", "SET_OF_CODES", "51", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.23", "INQUIRE SECONDARY INSURANCES", "inquireSecondaryInsurances", "SET_OF_CODES", "51", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.24", "*MOST POPULAR LAST SAVED BY", "mostPopularLastSavedBy", "POINTER", "51", "24", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.25", "MEDICARE PAYER", "medicarePayer", "POINTER", "51", "25", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.26", "RETRY FLAG", "retryFlag", "SET_OF_CODES", "51", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.27", "270 MASTER SWITCH REALTIME", "f51_27_270MasterSwitchRealtime", "SET_OF_CODES", "51", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.28", "270 MASTER SWITCH NIGHTLY", "f51_28_270MasterSwitchNightly", "SET_OF_CODES", "51", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.29", "DAILY NIF STATUS CHECK TIME", "dailyNifStatusCheckTime", "STRING", "51", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.3", "MBI PAYER", "mbiPayer", "POINTER", "51", "30", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.31", "EICD PAYER", "eicdPayer", "POINTER", "51", "31", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.32", "MEDICARE FRESHNESS DAYS", "medicareFreshnessDays", "NUMBER", "51", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.33", "MANILA EIV IIU ENABLED", "manilaEivIiuEnabled", "SET_OF_CODES", "51", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.34", "EIV NO GRP NUM A/U", "eivNoGrpNumAU", "NUMBER", "51", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.01", "PURGE DAYS 277 RFAI", "purgeDays277Rfai", "NUMBER", "52", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.02", "WORKLIST PURGE DAYS 277 RFAI", "worklistPurgeDays277Rfai", "NUMBER", "52", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "IIU MASTER SWITCH", "iiuMasterSwitch", "SET_OF_CODES", "53", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("53.02", "IIU ENABLED", "iiuEnabled", "SET_OF_CODES", "53", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.03", "IIU RECENT VISIT DAYS", "iiuRecentVisitDays", "NUMBER", "53", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.04", "IIU MIN DAYS BEFORE SHARING", "iiuMinDaysBeforeSharing", "NUMBER", "53", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.05", "IIU PURGE SENT RECORDS", "iiuPurgeSentRecords", "NUMBER", "53", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.06", "IIU PURGE CANDIDATE RECORDS", "iiuPurgeCandidateRecords", "NUMBER", "53", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.07", "IIU PURGE RECEIVED RECORDS", "iiuPurgeReceivedRecords", "NUMBER", "53", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.01", "INSURANCE IMPORT ENABLED", "insuranceImportEnabled", "SET_OF_CODES", "54", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("54.02", "Daily Buffer Rpt Mail Group", "dailyBufferRptMailGroup", "STRING", "54", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.03", "BUFFER CLEANUP ENABLED", "bufferCleanupEnabled", "SET_OF_CODES", "54", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.04", "BUFFER CLEANUP LAST RUN", "bufferCleanupLastRun", "DATE_FM", "54", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.05", "E1 TRANSACTIONS ENABLED", "e1TransactionsEnabled", "SET_OF_CODES", "54", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.06", "FUTURE EFFECT DATE PROCESSING", "futureEffectDateProcessing", "SET_OF_CODES", "54", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "DEFAULT SERVICE TYPE CODE 1", "defaultServiceTypeCode1", "POINTER", "60", "1", "365.013", List.of(), true));
    list.add(new FileManDD.FieldSpec("60.02", "DEFAULT SERVICE TYPE CODE 2", "defaultServiceTypeCode2", "POINTER", "60", "2", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.03", "DEFAULT SERVICE TYPE CODE 3", "defaultServiceTypeCode3", "POINTER", "60", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.04", "DEFAULT SERVICE TYPE CODE 4", "defaultServiceTypeCode4", "POINTER", "60", "4", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.05", "DEFAULT SERVICE TYPE CODE 5", "defaultServiceTypeCode5", "POINTER", "60", "5", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.06", "DEFAULT SERVICE TYPE CODE 6", "defaultServiceTypeCode6", "POINTER", "60", "6", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.07", "DEFAULT SERVICE TYPE CODE 7", "defaultServiceTypeCode7", "POINTER", "60", "7", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.08", "DEFAULT SERVICE TYPE CODE 8", "defaultServiceTypeCode8", "POINTER", "60", "8", "365.013", List.of(), false));
  }

  private static void addFields_350_9_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("60.09", "DEFAULT SERVICE TYPE CODE 9", "defaultServiceTypeCode9", "POINTER", "60", "9", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "DEFAULT SERVICE TYPE CODE 10", "defaultServiceTypeCode10", "POINTER", "60", "10", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.11", "DEFAULT SERVICE TYPE CODE 11", "defaultServiceTypeCode11", "POINTER", "60", "11", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.01", "SITE SELECTED SERVICE CODE 1", "siteSelectedServiceCode1", "POINTER", "61", "1", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.02", "SITE SELECTED SERVICE CODE 2", "siteSelectedServiceCode2", "POINTER", "61", "2", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.03", "SITE SELECTED SERIVCE CODE 3", "siteSelectedSerivceCode3", "POINTER", "61", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.04", "SITE SELECTED SERVICE CODE 4", "siteSelectedServiceCode4", "POINTER", "61", "4", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.05", "SITE SELECTED SERVICE CODE 5", "siteSelectedServiceCode5", "POINTER", "61", "5", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.06", "SITE SELECTED SERVICE CODE 6", "siteSelectedServiceCode6", "POINTER", "61", "6", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.07", "SITE SELECTED SERVICE CODE 7", "siteSelectedServiceCode7", "POINTER", "61", "7", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.08", "SITE SELECTED SERVICE CODE 8", "siteSelectedServiceCode8", "POINTER", "61", "8", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.09", "SITE SELECTED SERVICE CODE 9", "siteSelectedServiceCode9", "POINTER", "61", "9", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "LIMIT LENGTH OF EIV FIELDS?", "limitLengthOfEivFields", "SET_OF_CODES", "62", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("62.02", "CPAC ADM FUTURE DAYS", "cpacAdmFutureDays", "NUMBER", "62", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "CPAC APPT PAST DAYS", "cpacApptPastDays", "NUMBER", "62", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "CPAC ADM PAST DAYS", "cpacAdmPastDays", "NUMBER", "62", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "TRICARE APPT FUTURE DAYS", "tricareApptFutureDays", "NUMBER", "62", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "TRICARE ADM FUTURE DAYS", "tricareAdmFutureDays", "NUMBER", "62", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "TRICARE APPT PAST DAYS", "tricareApptPastDays", "NUMBER", "62", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.08", "TRICARE ADM PAST DAYS", "tricareAdmPastDays", "NUMBER", "62", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.09", "PURGE DAYS", "purgeDays", "NUMBER", "62", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62.1", "INQUIRY TRIGGER APPT", "inquiryTriggerAppt", "NUMBER", "62", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.11", "INQUIRY TRIGGER ADM", "inquiryTriggerAdm", "NUMBER", "62", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.12", "HSCR RESPONSE PURGE DAYS", "hscrResponsePurgeDays", "NUMBER", "62", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.13", "CPAC APPT FUTURE DAYS", "cpacApptFutureDays", "NUMBER", "62", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "HCSR CLINIC LIST", "hcsrClinicList", "MULTIPLE", "63", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "HCSR WARD LIST", "hcsrWardList", "MULTIPLE", "64", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "HCSR INSCO APPT LIST", "hcsrInscoApptList", "MULTIPLE", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "HCSR INSCO ADM LIST", "hcsrInscoAdmList", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.01", "HPID/OEID ACTIVE?", "hpidOeidActive", "SET_OF_CODES", "70", "1", "", List.of("0:Not Active", "1:Active"), false));
    list.add(new FileManDD.FieldSpec("70.02", "SHRPE ACTIVATION DATE", "shrpeActivationDate", "DATE_FM", "70", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.01", "COVID-19 RELIEF END DATE", "covid19ReliefEndDate", "DATE_FM", "71", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.02", "COMPACT EFFECTIVE DATE", "compactEffectiveDate", "DATE_FM", "71", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.03", "CLELAND-DOLE EFFECTIVE DATE", "clelandDoleEffectiveDate", "DATE_FM", "71", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.04", "CLELAND-DOLE END DATE", "clelandDoleEndDate", "DATE_FM", "71", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "PRIMARY PAYER ID TYPES MED", "primaryPayerIdTypesMed", "MULTIPLE", "81", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "PRIMARY PAYER ID TYPES COM", "primaryPayerIdTypesCom", "MULTIPLE", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INS. CO's WITHHOLDING SUPPLIMENTAL PAYMENTS", "insCoSWithholdingSupplimentalPayments", "MULTIPLE", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(278);
    addFields_350_9_0(list);
    addFields_350_9_1(list);
    addFields_350_9_2(list);
    addFields_350_9_3(list);
    return new FileManDD.FileSchema("350.9", "IB SITE PARAMETERS", "^IBE(350.9,", List.copyOf(list));
  }

  private static void addFields_354_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "COPAY EXEMPTION STATUS DATE", "copayExemptionStatusDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COPAY INCOME EXEMPTION STATUS", "copayIncomeExemptionStatus", "SET_OF_CODES", "0", "4", "", List.of("1:EXEMPT", "0:NON-EXEMPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "COPAY EXEMPTION REASON", "copayExemptionReason", "POINTER", "0", "5", "354.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "EVER HAD IVM INSURANCE?", "everHadIvmInsurance", "SET_OF_CODES", "IVM", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("60", "NO COVERAGE VERIFICATION DATE", "noCoverageVerificationDate", "DATE_FM", "60", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_354_0(list);
    return new FileManDD.FileSchema("354", "BILLING PATIENT", "^IBA(354,", List.copyOf(list));
  }

  private static void addFields_354_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "354", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:COPAY INCOME EXEMPTION"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:EXEMPT", "0:NON-EXEMPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "EXEMPTION REASON", "exemptionReason", "POINTER", "0", "5", "354.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "HOW ADDED", "howAdded", "SET_OF_CODES", "0", "6", "", List.of("1:SYSTEM", "2:MANUAL"), false));
    list.add(new FileManDD.FieldSpec(".07", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME ADDED", "dateTimeAdded", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ALERT", "alert", "POINTER", "0", "9", "354.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "0", "10", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".11", "ELECTRONIC SIGNATURE", "electronicSignature", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SECOND ELECTRONIC SIGNATURE", "secondElectronicSignature", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "RETRO CANCEL BILLS START DATE", "retroCancelBillsStartDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RETRO CANCEL BILLS END DATE", "retroCancelBillsEndDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIOR YEAR THRESHOLDS", "priorYearThresholds", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REMINDER LETTER DATE", "reminderLetterDate", "DATE_FM", "0", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_354_1_0(list);
    return new FileManDD.FileSchema("354.1", "BILLING EXEMPTIONS", "^IBA(354.1,", List.copyOf(list));
  }

  private static void addFields_354_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LONG NAME", "longName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:COPAY INCOME EXEMPTION"), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("0:NON-EXEMPT", "1:EXEMPT"), false));
    list.add(new FileManDD.FieldSpec(".05", "CODE", "code", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "10", "1", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_354_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_354_2_0(list);
    return new FileManDD.FileSchema("354.2", "EXEMPTION REASON", "^IBE(354.2,", List.copyOf(list));
  }

  private static void addFields_354_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:BASIC PENSION", "2:PENSION PLUS A&A"), true));
    list.add(new FileManDD.FieldSpec(".03", "BASE RATE FOR VETERAN", "baseRateForVeteran", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BASE RATE WITH 1 DEPENDENT", "baseRateWith1Dependent", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BASE RATE WITH 2 DEPENDENTS", "baseRateWith2Dependents", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BASE RATE WITH 3 DEPENDENTS", "baseRateWith3Dependents", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "BASE RATE WITH 4 DEPENDENTS", "baseRateWith4Dependents", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BASE RATE WITH 5 DEPENDENTS", "baseRateWith5Dependents", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BASE RATE WITH 6 DEPENDENTS", "baseRateWith6Dependents", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "BASE RATE WITH 7 DEPENDENTS", "baseRateWith7Dependents", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BASE RATE WITH 8 DEPENDENTS", "baseRateWith8Dependents", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ADDITIONAL DEPENDENT AMOUNT", "additionalDependentAmount", "NUMBER", "0", "12", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_354_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_354_3_0(list);
    return new FileManDD.FileSchema("354.3", "BILLING THRESHOLDS", "^IBE(354.3,", List.copyOf(list));
  }

  private static void addFields_354_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILLING ALERT", "billingAlert", "POINTER", "0", "1", "354.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME OF ALERT", "dateTimeOfAlert", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RESOLVED BY", "resolvedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "WHEN RESOLVED", "whenResolved", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_354_4_0(list);
    return new FileManDD.FileSchema("354.4", "BILLING ALERTS", "^IBA(354.4,", List.copyOf(list));
  }

  private static void addFields_354_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE ID", "packageId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE TEXT", "messageText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACTION FLAG", "actionFlag", "SET_OF_CODES", "0", "5", "", List.of("I:INFORMATION ONLY", "R:RUN ROUTINE"), false));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY POINT", "entryPoint", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ROUTINE NAME", "routineName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT GROUPS", "recipientGroups", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCESSING FLAG", "processingFlag", "SET_OF_CODES", "3", "1", "", List.of("D:DISABLED", "E:ENABLED", "M:MANDATORY"), false));
    list.add(new FileManDD.FieldSpec("200", "RECIPIENT USERS", "recipientUsers", "MULTIPLE", "200", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_354_5_0(list);
    return new FileManDD.FileSchema("354.5", "BILLING ALERT DEFINITION", "^IBE(354.5,", List.copyOf(list));
  }

  private static void addFields_354_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LONG NAME", "longName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:INITIAL EXEMPTION", "2:INCOME TEST REMINDER"), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ADDRESS LINE", "startingAddressLine", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LETTER DEVICE", "letterDevice", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "JOB SCHEDULE", "jobSchedule", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REPRINT DATE", "reprintDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EXCLUDE DOM PATIENTS", "excludeDomPatients", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "MAIN BODY", "mainBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HEADER", "header", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_354_6_0(list);
    return new FileManDD.FileSchema("354.6", "IB FORM LETTER", "^IBE(354.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(354.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String effectiveDate,
      String patient,
      String type,
      String status,
      String exemptionReason,
      String howAdded,
      String userAddingEntry,
      String dateTimeAdded,
      String alert,
      String active,
      String electronicSignature,
      String secondElectronicSignature,
      String retroCancelBillsStartDate,
      String retroCancelBillsEndDate,
      String priorYearThresholds,
      String reminderLetterDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "354.1",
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
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (effectiveDate != null && !effectiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, effectiveDate);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, type);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, status);
      if (exemptionReason != null && !exemptionReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, exemptionReason);
      if (howAdded != null && !howAdded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, howAdded);
      if (userAddingEntry != null && !userAddingEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, userAddingEntry);
      if (dateTimeAdded != null && !dateTimeAdded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, dateTimeAdded);
      if (alert != null && !alert.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, alert);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, active);
      if (electronicSignature != null && !electronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, electronicSignature);
      if (secondElectronicSignature != null && !secondElectronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, secondElectronicSignature);
      if (retroCancelBillsStartDate != null && !retroCancelBillsStartDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, retroCancelBillsStartDate);
      if (retroCancelBillsEndDate != null && !retroCancelBillsEndDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, retroCancelBillsEndDate);
      if (priorYearThresholds != null && !priorYearThresholds.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, priorYearThresholds);
      if (reminderLetterDate != null && !reminderLetterDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, reminderLetterDate);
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
      return new State(id, "IBY3", 301, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("iby3-301-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("iby3-301-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("iby3-301-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBY3301Entity(EventSourcedEntityContext context) {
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

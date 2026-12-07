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
 *   Prefix: IBYF | Name: IBYF - PATCH IB*2*46 | ^DIC(9.4) IEN: 549 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 419 total ^DD fields) | Primary File: #36 (^DIC(36,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-ibyf-549")
public class IBYF549Entity extends EventSourcedEntity<IBYF549Entity.State, IBYF549Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("350.9:^IBE(350.9,", "36:^DIC(36,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "36";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 419;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("350.9", buildSchema_350_9());
    map.put("36", buildSchema_36());
    return Map.copyOf(map);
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

  private static void addFields_36_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW MULTIPLE BEDSECTIONS", "allowMultipleBedsections", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "DIFFERENT REVENUE CODES TO USE", "differentRevenueCodesToUse", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ONE OPT. VISIT ON BILL ONLY", "oneOptVisitOnBillOnly", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AMBULATORY SURG. REV. CODE", "ambulatorySurgRevCode", "POINTER", "0", "9", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ATTENDING PHYSICIAN ID.", "attendingPhysicianId", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "*HOSPITAL PROVIDER NUMBER", "hospitalProviderNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", ".11", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "BILLING COMPANY NAME", "billingCompanyName", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".119", "FAX NUMBER", "faxNumber", "STRING", ".11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "FILING TIME FRAME", "filingTimeFrame", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".121", "CLAIMS (INPT) STREET ADDRESS 1", "claimsInptStreetAddress1", "STRING", ".12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "CLAIMS (INPT) STREET ADDRESS 2", "claimsInptStreetAddress2", "STRING", ".12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".123", "CLAIMS (INPT) STREET ADDRESS 3", "claimsInptStreetAddress3", "STRING", ".12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".124", "CLAIMS (INPT) PROCESS CITY", "claimsInptProcessCity", "STRING", ".12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "CLAIMS (INPT) PROCESS STATE", "claimsInptProcessState", "POINTER", ".12", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".126", "CLAIMS (INPT) PROCESS ZIP", "claimsInptProcessZip", "STRING", ".12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".127", "CLAIMS (INPT) COMPANY NAME", "claimsInptCompanyName", "POINTER", ".12", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".128", "ANOTHER CO. PROCESS IP CLAIMS?", "anotherCoProcessIpClaims", "SET_OF_CODES", ".12", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".129", "CLAIMS (INPT) FAX", "claimsInptFax", "STRING", ".12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "TYPE OF COVERAGE", "typeOfCoverage", "POINTER", "0", "13", "355.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE NUMBER", "phoneNumber", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1311", "CLAIMS (RX) PHONE NUMBER", "claimsRxPhoneNumber", "STRING", ".13", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PRECERTIFICATION PHONE NUMBER", "precertificationPhoneNumber", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1331", "PRECERTIFICATION PORTAL", "precertificationPortal", "STRING", ".13", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "VERIFICATION PHONE NUMBER", "verificationPhoneNumber", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "CLAIMS (INPT) PHONE NUMBER", "claimsInptPhoneNumber", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "CLAIMS (OPT) PHONE NUMBER", "claimsOptPhoneNumber", "STRING", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "APPEALS PHONE NUMBER", "appealsPhoneNumber", "STRING", ".13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".138", "INQUIRY PHONE NUMBER", "inquiryPhoneNumber", "STRING", ".13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".139", "PRECERT COMPANY NAME", "precertCompanyName", "POINTER", ".13", "9", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "APPEALS ADDRESS ST. [LINE 1]", "appealsAddressStLine1", "STRING", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".142", "APPEALS ADDRESS ST. [LINE 2]", "appealsAddressStLine2", "STRING", ".14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".143", "APPEALS ADDRESS ST. [LINE 3]", "appealsAddressStLine3", "STRING", ".14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".144", "APPEALS ADDRESS CITY", "appealsAddressCity", "STRING", ".14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".145", "APPEALS ADDRESS STATE", "appealsAddressState", "POINTER", ".14", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".146", "APPEALS ADDRESS ZIP", "appealsAddressZip", "STRING", ".14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".147", "APPEALS COMPANY NAME", "appealsCompanyName", "POINTER", ".14", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".148", "ANOTHER CO. PROCESS APPEALS?", "anotherCoProcessAppeals", "SET_OF_CODES", ".14", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".149", "APPEALS FAX", "appealsFax", "STRING", ".14", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRESCRIPTION REFILL REV. CODE", "prescriptionRefillRevCode", "POINTER", "0", "15", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".151", "INQUIRY ADDRESS ST. [LINE 1]", "inquiryAddressStLine1", "STRING", ".15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".152", "INQUIRY ADDRESS ST. [LINE 2]", "inquiryAddressStLine2", "STRING", ".15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".153", "INQUIRY ADDRESS ST. [LINE 3]", "inquiryAddressStLine3", "STRING", ".15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".154", "INQUIRY ADDRESS CITY", "inquiryAddressCity", "STRING", ".15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".155", "INQUIRY ADDRESS STATE", "inquiryAddressState", "POINTER", ".15", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".156", "INQUIRY ADDRESS ZIP CODE", "inquiryAddressZipCode", "STRING", ".15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".157", "INQUIRY COMPANY NAME", "inquiryCompanyName", "POINTER", ".15", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".158", "ANOTHER CO. PROCESS INQUIRIES?", "anotherCoProcessInquiries", "SET_OF_CODES", ".15", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".159", "INQUIRY FAX", "inquiryFax", "STRING", ".15", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REPOINT PATIENTS TO", "repointPatientsTo", "POINTER", "0", "16", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".161", "CLAIMS (OPT) STREET ADDRESS 1", "claimsOptStreetAddress1", "STRING", ".16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".162", "CLAIMS (OPT) STREET ADDRESS 2", "claimsOptStreetAddress2", "STRING", ".16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".163", "CLAIMS (OPT) STREET ADDRESS 3", "claimsOptStreetAddress3", "STRING", ".16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".164", "CLAIMS (OPT) PROCESS CITY", "claimsOptProcessCity", "STRING", ".16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".165", "CLAIMS (OPT) PROCESS STATE", "claimsOptProcessState", "POINTER", ".16", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".166", "CLAIMS (OPT) PROCESS ZIP", "claimsOptProcessZip", "STRING", ".16", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".167", "CLAIMS (OPT) COMPANY NAME", "claimsOptCompanyName", "POINTER", ".16", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".168", "ANOTHER CO. PROCESS OP CLAIMS?", "anotherCoProcessOpClaims", "SET_OF_CODES", ".16", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".169", "CLAIMS (OPT) FAX", "claimsOptFax", "STRING", ".16", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PROFESSIONAL PROVIDER NUMBER", "professionalProviderNumber", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".178", "ANOTHER CO. PROCESS PRECERTS?", "anotherCoProcessPrecerts", "SET_OF_CODES", ".17", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "STANDARD FTF", "standardFtf", "POINTER", "0", "18", "355.13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".181", "CLAIMS (RX) STREET ADDRESS 1", "claimsRxStreetAddress1", "STRING", ".18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".182", "CLAIMS (RX) STREET ADDRESS 2", "claimsRxStreetAddress2", "STRING", ".18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".183", "CLAIMS (RX) STREET ADDRESS 3", "claimsRxStreetAddress3", "STRING", ".18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".184", "CLAIMS (RX) CITY", "claimsRxCity", "STRING", ".18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".185", "CLAIMS (RX) STATE", "claimsRxState", "POINTER", ".18", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".186", "CLAIMS (RX) ZIP", "claimsRxZip", "STRING", ".18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".187", "CLAIMS (RX) COMPANY NAME", "claimsRxCompanyName", "POINTER", ".18", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".188", "ANOTHER CO. PROCESS RX CLAIMS?", "anotherCoProcessRxClaims", "SET_OF_CODES", ".18", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".189", "CLAIMS (RX) FAX", "claimsRxFax", "STRING", ".18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "STANDARD FTF VALUE", "standardFtfValue", "NUMBER", "0", "19", "", List.of(), false));
  }

  private static void addFields_36_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".191", "CLAIMS (DENTAL) STREET ADDR 1", "claimsDentalStreetAddr1", "STRING", ".19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1911", "CLAIMS (DENTAL) PHONE NUMBER", "claimsDentalPhoneNumber", "STRING", ".19", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".192", "CLAIMS (DENTAL) STREET ADDR 2", "claimsDentalStreetAddr2", "STRING", ".19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".193", "BLANK", "blank", "STRING", ".19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".194", "CLAIMS (DENTAL) PROCESS CITY", "claimsDentalProcessCity", "STRING", ".19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".195", "CLAIMS (DENTAL) PROCESS STATE", "claimsDentalProcessState", "POINTER", ".19", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".196", "CLAIMS (DENTAL) PROCESS ZIP", "claimsDentalProcessZip", "STRING", ".19", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".197", "CLAIMS (DENTAL) COMPANY NAME", "claimsDentalCompanyName", "POINTER", ".19", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".198", "ANOTHER CO. PROC DENT CLAIMS?", "anotherCoProcDentClaims", "SET_OF_CODES", ".19", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".199", "CLAIMS (DENTAL) FAX", "claimsDentalFax", "STRING", ".19", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REIMBURSE?", "reimburse", "SET_OF_CODES", "0", "2", "", List.of("Y:WILL REIMBURSE", "*:WILL REIMBURSE IF TREATED UNDER VAR 6046(C) OR VAR 6060.2(A)", "**:DEPENDS ON POLICY, CHECK WITH COMPANY", "N:WILL NOT REIMBURSE"), true));
    list.add(new FileManDD.FieldSpec("2", "SIGNATURE REQUIRED ON BILL?", "signatureRequiredOnBill", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("3.01", "TRANSMIT ELECTRONICALLY", "transmitElectronically", "SET_OF_CODES", "3", "1", "", List.of("1:YES-LIVE", "2:YES-TEST"), true));
    list.add(new FileManDD.FieldSpec("3.02", "EDI ID NUMBER - PROF", "ediIdNumberProf", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "BIN NUMBER", "binNumber", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "EDI ID NUMBER - INST", "ediIdNumberInst", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "LAST EXTRACT DATE FOR TEST", "lastExtractDateForTest", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "MAX NUMBER TEST BILLS PER DAY", "maxNumberTestBillsPerDay", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "NUMBER TEST BILLS FOR LAST DT", "numberTestBillsForLastDt", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "ELECTRONIC INSURANCE TYPE", "electronicInsuranceType", "SET_OF_CODES", "3", "9", "", List.of("1:HMO", "2:COMMERCIAL", "3:MEDICARE", "4:MEDICAID", "5:GROUP POLICY", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("3.1", "PAYER", "payer", "POINTER", "3", "10", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.13", "INS COMPANY LINK TYPE", "insCompanyLinkType", "SET_OF_CODES", "3", "13", "", List.of("P:PARENT", "C:CHILD"), false));
    list.add(new FileManDD.FieldSpec("3.14", "INS COMPANY LINK PARENT", "insCompanyLinkParent", "POINTER", "3", "14", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.15", "EDI ID NUMBER - DENTAL", "ediIdNumberDental", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "PERF PROV SECOND ID TYPE 1500", "perfProvSecondIdType1500", "POINTER", "4", "1", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "PERF PROV SECOND ID TYPE UB", "perfProvSecondIdTypeUb", "POINTER", "4", "2", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "SECONDARY ID REQUIREMENTS", "secondaryIdRequirements", "SET_OF_CODES", "4", "3", "", List.of("0:NONE REQUIRED", "1:CMS-1500 REQUIRED", "2:UB-04 REQUIRED", "3:BOTH UB-04 AND CMS-1500 REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("4.04", "REF PROV SEC ID DEF CMS-1500", "refProvSecIdDefCms1500", "POINTER", "4", "4", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "REF PROV SEC ID REQ ON CLAIMS", "refProvSecIdReqOnClaims", "SET_OF_CODES", "4", "5", "", List.of("1:CMS-1500", "0:NONE"), false));
    list.add(new FileManDD.FieldSpec("4.06", "ATT/REND ID BILL SEC ID PROF", "attRendIdBillSecIdProf", "SET_OF_CODES", "4", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.07", "*SEND LAB OR FAC IDS FOR VAMC", "sendLabOrFacIdsForVamc", "SET_OF_CODES", "4", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.08", "ATT/REND ID BILL SEC ID INST", "attRendIdBillSecIdInst", "SET_OF_CODES", "4", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.09", "PERF PROV CARE UNIT PROMPT", "perfProvCareUnitPrompt", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "DELETE 2006 4.1", "delete200641", "POINTER", "4", "10", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "*USE VAMC AS BILL PROV ON 1500", "useVamcAsBillProvOn1500", "SET_OF_CODES", "4", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.12", "*USE VAMC AS BILL PROV ON UB04", "useVamcAsBillProvOnUb04", "SET_OF_CODES", "4", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.13", "*USE BILL PROV VAMC ADDRESS", "useBillProvVamcAddress", "SET_OF_CODES", "4", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.01", "SCHEDULED FOR DELETION", "scheduledForDeletion", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.02", "REPOINT DELETED COMPANY TO", "repointDeletedCompanyTo", "POINTER", "5", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "EDI INST SECONDARY ID QUAL(1)", "ediInstSecondaryIdQual1", "SET_OF_CODES", "6", "1", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.02", "EDI INST SECONDARY ID(1)", "ediInstSecondaryId1", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "EDI INST SECONDARY ID QUAL(2)", "ediInstSecondaryIdQual2", "SET_OF_CODES", "6", "3", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.04", "EDI INST SECONDARY ID(2)", "ediInstSecondaryId2", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "EDI PROF SECONDARY ID QUAL(1)", "ediProfSecondaryIdQual1", "SET_OF_CODES", "6", "5", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.06", "EDI PROF SECONDARY ID(1)", "ediProfSecondaryId1", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "EDI PROF SECONDARY ID QUAL(2)", "ediProfSecondaryIdQual2", "SET_OF_CODES", "6", "7", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.08", "EDI PROF SECONDARY ID(2)", "ediProfSecondaryId2", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.09", "PRINT SEC/TERT AUTO CLAIMS?", "printSecTertAutoClaims", "SET_OF_CODES", "6", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.1", "PRINT SEC MED CLAIMS W/O MRA?", "printSecMedClaimsWOMra", "SET_OF_CODES", "6", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.01", "EDI - UMO (278) ID", "ediUmo278Id", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "HPID/OEID", "hpidOeid", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "CHP/SHP", "chpShp", "SET_OF_CODES", "8", "2", "", List.of("C:Controlling Health Plan (CHP)", "S:Subhealth Plan (SHP)"), false));
    list.add(new FileManDD.FieldSpec("8.03", "PARENT CHP (HPID)", "parentChpHpid", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "NIF ID", "nifId", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SYNONYM", "synonym", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REMARKS", "remarks", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PLAN TYPES NO BILL PRV SEC ID", "planTypesNoBillPrvSecId", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ALTERNATE INST PAYER ID TYPE", "alternateInstPayerIdType", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ALTERNATE PROF PAYER ID TYPE", "alternateProfPayerIdType", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "277EDI ID NUMBER", "f17_277ediIdNumber", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("580950.01", "COLLECTIONS DOLLAR LIMIT", "collectionsDollarLimit", "STRING", "AJK1UB", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_36() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(141);
    addFields_36_0(list);
    addFields_36_1(list);
    return new FileManDD.FileSchema("36", "INSURANCE COMPANY", "^DIC(36,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(36) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String reimburse,
      String signatureRequiredOnBill,
      String inactive,
      String allowMultipleBedsections,
      String differentRevenueCodesToUse,
      String oneOptVisitOnBillOnly,
      String ambulatorySurgRevCode,
      String attendingPhysicianId,
      String hospitalProviderNumber,
      String filingTimeFrame,
      String typeOfCoverage,
      String prescriptionRefillRevCode,
      String repointPatientsTo,
      String professionalProviderNumber,
      String standardFtf,
      Double standardFtfValue,
      String streetAddressLine1,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "36",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19")),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (reimburse != null && !reimburse.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, reimburse);
      if (signatureRequiredOnBill != null && !signatureRequiredOnBill.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, signatureRequiredOnBill);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, inactive);
      if (allowMultipleBedsections != null && !allowMultipleBedsections.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, allowMultipleBedsections);
      if (differentRevenueCodesToUse != null && !differentRevenueCodesToUse.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, differentRevenueCodesToUse);
      if (oneOptVisitOnBillOnly != null && !oneOptVisitOnBillOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, oneOptVisitOnBillOnly);
      if (ambulatorySurgRevCode != null && !ambulatorySurgRevCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, ambulatorySurgRevCode);
      if (attendingPhysicianId != null && !attendingPhysicianId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, attendingPhysicianId);
      if (hospitalProviderNumber != null && !hospitalProviderNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, hospitalProviderNumber);
      if (filingTimeFrame != null && !filingTimeFrame.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, filingTimeFrame);
      if (typeOfCoverage != null && !typeOfCoverage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, typeOfCoverage);
      if (prescriptionRefillRevCode != null && !prescriptionRefillRevCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, prescriptionRefillRevCode);
      if (repointPatientsTo != null && !repointPatientsTo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, repointPatientsTo);
      if (professionalProviderNumber != null && !professionalProviderNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, professionalProviderNumber);
      if (standardFtf != null && !standardFtf.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, standardFtf);
      if (standardFtfValue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, String.valueOf(standardFtfValue));
      if (streetAddressLine1 != null && !streetAddressLine1.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(1, streetAddressLine1);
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
      return new State(id, "IBYF", 549, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibyf-549-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibyf-549-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibyf-549-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBYF549Entity(EventSourcedEntityContext context) {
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

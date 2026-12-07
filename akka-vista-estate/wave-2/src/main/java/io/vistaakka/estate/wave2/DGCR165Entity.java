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
 *   Prefix: DGCR | Name: UB-82 BILLING | ^DIC(9.4) IEN: 165 | Wave: 2
 *   Owned FileMan Files: 11 (11 with live ^DD schemas, 686 total ^DD fields) | Primary File: #45 (^DGPT()
 *   Mapped RPCs: 0 | MUMPS Routines: 4
 */
@Component(id = "vista-dgcr-165")
public class DGCR165Entity extends EventSourcedEntity<DGCR165Entity.State, DGCR165Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("399:^DGCR(399,", "399.1:^DGCR(399.1,", "399.2:^DGCR(399.2,", "399.3:^DGCR(399.3,", "399.4:^DGCR(399.4,", "409.5:^SDV(", "43:^DG(43,", "43.4:^DIC(43.4,", "45:^DGPT(", "45.1:^DIC(45.1,", "48:^DG(48,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "45";
  public static final int DD_FILES_TYPED = 11;
  public static final int DD_FIELDS_TYPED = 686;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("399", buildSchema_399());
    map.put("399.1", buildSchema_399_1());
    map.put("399.2", buildSchema_399_2());
    map.put("399.3", buildSchema_399_3());
    map.put("399.4", buildSchema_399_4());
    map.put("409.5", buildSchema_409_5());
    map.put("43", buildSchema_43());
    map.put("43.4", buildSchema_43_4());
    map.put("45", buildSchema_45());
    map.put("45.1", buildSchema_45_1());
    map.put("48", buildSchema_48());
    return Map.copyOf(map);
  }

  private static void addFields_399_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NUMBER", "billNumber", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT DATE", "eventDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LOCATION OF CARE", "locationOfCare", "SET_OF_CODES", "0", "4", "", List.of("1:HOSPITAL (INCLUDES CLINIC) - INPT. OR OPT.", "2:SKILLED NURSING (NHCU)", "7:CLINIC (WHEN INDEPENDENT OR SATELLITE)"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL CLASSIFICATION", "billClassification", "SET_OF_CODES", "0", "5", "", List.of("1:INPATIENT (MEDICARE PART A)", "2:HUMANITARIAN EMERGENCY (INPT./MEDICARE PART B)", "3:OUTPATIENT", "4:HUMANITARIAN EMERGENCY (OPT./ESRD)"), true));
    list.add(new FileManDD.FieldSpec(".06", "TIMEFRAME OF BILL", "timeframeOfBill", "SET_OF_CODES", "0", "6", "", List.of("1:ADMIT THRU DISCHARGE", "2:INTERIM - FIRST CLAIM", "3:INTERIM - CONTINUING CLAIM", "4:INTERIM - LAST CLAIM", "5:LATE CHARGES ONLY", "6:ADJUSTMENT PRIOR CLAIM", "7:REPLACEMENT PRIOR CLAIM", "8:VOID/CANCEL PRIOR CLAIM", "0:NON-PAY/ZERO CLAIM"), true));
    list.add(new FileManDD.FieldSpec(".07", "RATE TYPE", "rateType", "POINTER", "0", "7", "399.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PTF ENTRY NUMBER", "ptfEntryNumber", "POINTER", "0", "8", "45", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PROCEDURE CODING METHOD", "procedureCodingMethod", "SET_OF_CODES", "0", "9", "", List.of("4:CPT-4", "5:HCPCS (HCFA COMMON PROCEDURE CODING SYSTEM)", "9:ICD"), false));
    list.add(new FileManDD.FieldSpec(".11", "WHO'S RESPONSIBLE FOR BILL?", "whoSResponsibleForBill", "SET_OF_CODES", "0", "11", "", List.of("p:PATIENT", "i:INSURER", "o:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".13", "STATUS", "status", "SET_OF_CODES", "0", "13", "", List.of("0:CLOSED", "1:ENTERED/NOT REVIEWED", "2:REQUEST MRA", "3:AUTHORIZED", "4:PRNT/TX", "5:**NOT USED**", "7:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec(".14", "STATUS DATE", "statusDate", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "BILL COPIED FROM", "billCopiedFrom", "POINTER", "0", "15", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "NON-VA DISCHARGE DATE", "nonVaDischargeDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PRIMARY BILL", "primaryBill", "POINTER", "0", "17", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "SC AT TIME OF CARE", "scAtTimeOfCare", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "FORM TYPE", "formType", "POINTER", "0", "19", "353", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "AUTO", "auto", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "CURRENT BILL PAYER SEQUENCE", "currentBillPayerSequence", "SET_OF_CODES", "0", "21", "", List.of("P:PRIMARY INSURANCE", "S:SECONDARY INSURANCE", "T:TERTIARY INSURANCE", "A:PATIENT"), false));
    list.add(new FileManDD.FieldSpec(".22", "DEFAULT DIVISION", "defaultDivision", "POINTER", "0", "22", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "UB-04 LOCATION OF CARE", "ub04LocationOfCare", "SET_OF_CODES", "0", "24", "", List.of("1:HOSPITAL - INPT OR OPT (INCLUDES CLINICS)", "2:SKILLED NURSING (NHCU)", "3:HOME HEALTH AGENCY", "7:CLINIC (ONLY INDEPENDENT/SATELITE)", "8:SPEC. FACILITY HOSP/AMB SURG CTR"), true));
    list.add(new FileManDD.FieldSpec(".25", "UB-04 BILL CLASSIFICATION", "ub04BillClassification", "POINTER", "0", "25", "399.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".26", "UB-04 TIMEFRAME OF BILL", "ub04TimeframeOfBill", "SET_OF_CODES", "0", "26", "", List.of("1:ADMIT THRU DISCHARGE", "2:INTERIM - 1ST CLAIM", "3:INTERIM - CONTINUING CLAIM", "4:INTERIM - LAST CLAIM", "5:LATE CHARGES ONLY", "6:ADJUSTMENT CLAIM", "7:REPLACEMENT CLAIM", "8:VOID/CANCEL PRIOR CLAIM", "0:NON-PAY/ZERO CLAIM"), true));
    list.add(new FileManDD.FieldSpec(".27", "BILL CHARGE TYPE", "billChargeType", "SET_OF_CODES", "0", "27", "", List.of("1:INSTITUTIONAL", "2:PROFESSIONAL"), false));
    list.add(new FileManDD.FieldSpec(".28", "INITIAL DATE OF SERVICE", "initialDateOfService", "DATE_FM", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATE ENTERED", "dateEntered", "DATE_FM", "S", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENTERED/EDITED BY", "enteredEditedBy", "POINTER", "S", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INITIAL REVIEW", "initialReview", "STRING", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INITIAL REVIEW DATE", "initialReviewDate", "DATE_FM", "S", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INITIAL REVIEWER", "initialReviewer", "POINTER", "S", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SECONDARY REVIEW", "secondaryReview", "STRING", "S", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MRA REQUESTED DATE", "mraRequestedDate", "DATE_FM", "S", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MRA REQUESTOR", "mraRequestor", "POINTER", "S", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "AUTHORIZE BILL GENERATION?", "authorizeBillGeneration", "STRING", "S", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AUTHORIZATION DATE", "authorizationDate", "DATE_FM", "S", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTHORIZER", "authorizer", "POINTER", "S", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE FIRST PRINTED", "dateFirstPrinted", "DATE_FM", "S", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "FIRST PRINTED BY", "firstPrintedBy", "POINTER", "S", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST PRINTED", "dateLastPrinted", "DATE_FM", "S", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LAST PRINTED BY", "lastPrintedBy", "POINTER", "S", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CANCEL BILL?", "cancelBill", "STRING", "S", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE BILL CANCELLED", "dateBillCancelled", "DATE_FM", "S", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "BILL CANCELLED BY", "billCancelledBy", "POINTER", "S", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "REASON CANCELLED", "reasonCancelled", "STRING", "S", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "LAST AUSTIN CONFIRM DATE", "lastAustinConfirmDate", "DATE_FM", "TX", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LAST ELECTRONIC EXTRACT DATE", "lastElectronicExtractDate", "DATE_FM", "TX", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MRA RECORDED DATE", "mraRecordedDate", "DATE_FM", "TX", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "IS DUPLICATE?", "isDuplicate", "SET_OF_CODES", "S", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("24", "CLAIM MRA STATUS", "claimMraStatus", "SET_OF_CODES", "TX", "5", "", List.of("0:NO MRA NEEDED", "1N:MRA NEEDED/NOT YET REQUESTED", "1R:MRA REQUESTED", "C:VALID MRA RECEIVED", "A:MRA SKIPPED"), false));
    list.add(new FileManDD.FieldSpec("25", "REQUEST AN MRA?", "requestAnMra", "STRING", "TX", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRINTED VIA EDI?", "printedViaEdi", "SET_OF_CODES", "TX", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("27", "FORCE CLAIM TO PRINT", "forceClaimToPrint", "SET_OF_CODES", "TX", "8", "", List.of("0:NO FORCED PRINT", "1:FORCE LOCAL PRINT", "2:*FORCE CLEARINGHOUSE PRINT"), false));
    list.add(new FileManDD.FieldSpec("28", "FORCE PRINT MRA SECONDARY", "forcePrintMraSecondary", "SET_OF_CODES", "TX", "9", "", List.of("0:NO FORCED PRINT", "1:MEDICARE SECONDARY FORCE LOCAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("28.1", "MRA REVIEW STATUS", "mraReviewStatus", "SET_OF_CODES", "TX", "10", "", List.of("0:NOT BEING REVIEWED", "1:REVIEW IN PROCESS"), false));
    list.add(new FileManDD.FieldSpec("29", "BILL CLONED TO", "billClonedTo", "POINTER", "S1", "1", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "BILL CLONED FROM", "billClonedFrom", "POINTER", "S1", "2", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE BILL CLONED", "dateBillCloned", "DATE_FM", "S1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "BILL CLONED BY", "billClonedBy", "POINTER", "S1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REASON CLONED", "reasonCloned", "STRING", "S1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AUTO PROCESSED FROM CLAIM", "autoProcessedFromClaim", "POINTER", "S1", "6", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AUTO PROCESS", "autoProcess", "SET_OF_CODES", "S1", "7", "", List.of("1:WORKLIST", "2:AUTO LOCAL PRINT", "3:AUTO EDI", "4:NO LONGER ON WORKLIST"), false));
    list.add(new FileManDD.FieldSpec("36", "AUTO PROCESS REASON", "autoProcessReason", "POINTER", "S1", "8", "350.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "REMOVED FROM WORKLIST BY", "removedFromWorklistBy", "POINTER", "S1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "ON TAS PCR?", "onTasPcr", "SET_OF_CODES", "S1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "REMOVED FROM WORKLIST HOW", "removedFromWorklistHow", "SET_OF_CODES", "UF32", "4", "", List.of("RM:REMOVE ACTION", "PC:PROCESS COB ACTION", "CL:CLONE ACTION", "CA:CANCELLED ACTION", "CR:CORRECTED ACTION"), false));
    list.add(new FileManDD.FieldSpec("39", "REMOVED FROM WORKLIST DATE", "removedFromWorklistDate", "DATE_FM", "UF32", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CONDITION CODE", "conditionCode", "MULTIPLE", "CC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OCCURRENCE CODE", "occurrenceCode", "MULTIPLE", "OC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "REVENUE CODE", "revenueCode", "MULTIPLE", "RC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "OP VISITS DATE(S)", "opVisitsDateS", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "REASON(S) DISAPPROVED-INITIAL", "reasonSDisapprovedInitial", "MULTIPLE", "D1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "REASON(S) DISAPPROVED-SECOND", "reasonSDisapprovedSecond", "MULTIPLE", "D2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "RETURNED LOG DATE/TIME", "returnedLogDateTime", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "VALUE CODE", "valueCode", "MULTIPLE", "CV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "OTHER CARE", "otherCare", "MULTIPLE", "OT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "*CPT PROCEDURE CODE (1)", "cptProcedureCode1", "POINTER", "C", "1", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "*CPT PROCEDURE CODE (2)", "cptProcedureCode2", "POINTER", "C", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "*CPT PROCEDURE CODE (3)", "cptProcedureCode3", "POINTER", "C", "3", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "*ICD PROCEDURE CODE (1)", "icdProcedureCode1", "POINTER", "C", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "*ICD PROCEDURE CODE (2)", "icdProcedureCode2", "POINTER", "C", "5", "80.1", List.of(), false));
  }

  private static void addFields_399_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("56", "*ICD PROCEDURE CODE (3)", "icdProcedureCode3", "POINTER", "C", "6", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "*HCFA PROCEDURE CODE (1)", "hcfaProcedureCode1", "POINTER", "C", "7", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "*HCFA PROCEDURE CODE (2)", "hcfaProcedureCode2", "POINTER", "C", "8", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "*HCFA PROCEDURE CODE (3)", "hcfaProcedureCode3", "POINTER", "C", "9", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OUTPATIENT DIAGNOSIS", "outpatientDiagnosis", "STRING", "C", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "*PROCDEDURE DATE (1)", "procdedureDate1", "DATE_FM", "C", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "*PROCEDURE DATE (2)", "procedureDate2", "DATE_FM", "C", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "*PROCEDURE DATE (3)", "procedureDate3", "DATE_FM", "C", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("65", "*ICD DIAGNOSIS CODE (2)", "icdDiagnosisCode2", "POINTER", "C", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "*ICD DIAGNOSIS CODE (3)", "icdDiagnosisCode3", "POINTER", "C", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "*ICD DIAGNOSIS CODE (4)", "icdDiagnosisCode4", "POINTER", "C", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "*ICD DIAGNOSIS CODE (5)", "icdDiagnosisCode5", "POINTER", "C", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "MRA REQUEST CLAIM COMMENTS", "mraRequestClaimComments", "MULTIPLE", "TXC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "EOB CLAIM COMMENTS", "eobClaimComments", "MULTIPLE", "TXC2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "BANDING DATE", "bandingDate", "DATE_FM", "DEN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "TREATMENT MONTHS COUNT", "treatmentMonthsCount", "NUMBER", "DEN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "TREATMENT MONTHS REMAINING", "treatmentMonthsRemaining", "NUMBER", "DEN", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "TREATMENT INDICATOR", "treatmentIndicator", "SET_OF_CODES", "DEN", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("96", "TOOTH NUMBER", "toothNumber", "MULTIPLE", "DEN1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "DENTAL CLAIM NOTE", "dentalClaimNote", "STRING", "DEN2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PRIMARY INSURANCE CARRIER", "primaryInsuranceCarrier", "POINTER", "M", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "SECONDARY INSURANCE CARRIER", "secondaryInsuranceCarrier", "POINTER", "M", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TERTIARY INSURANCE CARRIER", "tertiaryInsuranceCarrier", "POINTER", "M", "3", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "MAILING ADDRESS NAME", "mailingAddressName", "STRING", "M", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "MAILING ADDRESS STREET", "mailingAddressStreet", "STRING", "M", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "MAILING ADDRESS STREET2", "mailingAddressStreet2", "STRING", "M", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "MAILING ADDRESS CITY", "mailingAddressCity", "STRING", "M", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "MAILING ADDRESS STATE", "mailingAddressState", "POINTER", "M", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "MAILING ADDRESS ZIP CODE", "mailingAddressZipCode", "STRING", "M", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*PATIENT SHORT MAILING ADDRESS", "patientShortMailingAddress", "STRING", "M", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("111", "RESPONSIBLE INSTITUTION", "responsibleInstitution", "POINTER", "M", "11", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("112", "PRIMARY INSURANCE POLICY", "primaryInsurancePolicy", "STRING", "M", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "SECONDARY INSURANCE POLICY", "secondaryInsurancePolicy", "STRING", "M", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "TERTIARY INSURANCE POLICY", "tertiaryInsurancePolicy", "STRING", "M", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "MAILING ADDRESS STREET3", "mailingAddressStreet3", "STRING", "M1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "PRIMARY PROVIDER #", "primaryProvider", "STRING", "M1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "SECONDARY PROVIDER #", "secondaryProvider", "STRING", "M1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "TERTIARY PROVIDER #", "tertiaryProvider", "STRING", "M1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PRIMARY BILL #", "primaryBill2", "POINTER", "M1", "5", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "SECONDARY BILL #", "secondaryBill", "POINTER", "M1", "6", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "TERTIARY BILL #", "tertiaryBill", "POINTER", "M1", "7", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "PRIMARY ID QUALIFIER", "primaryIdQualifier", "POINTER", "M1", "10", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "SECONDARY ID QUALIFIER", "secondaryIdQualifier", "POINTER", "M1", "11", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "TERTIARY ID QUALIFIER", "tertiaryIdQualifier", "POINTER", "M1", "12", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "BILL PAYER CARRIER", "billPayerCarrier", "POINTER", "MP", "1", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "BILL PAYER POLICY", "billPayerPolicy", "STRING", "MP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PRIMARY PAYER-ALT ID TYPE", "primaryPayerAltIdType", "POINTER", "M2", "1", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "PRIMARY PAYER-ALT ID", "primaryPayerAltId", "STRING", "M2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "SECONDARY PAYER-ALT ID TYPE", "secondaryPayerAltIdType", "POINTER", "M2", "3", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "SECONDARY PAYER-ALT ID", "secondaryPayerAltId", "STRING", "M2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "TERTIARY PAYER-ALT ID TYPE", "tertiaryPayerAltIdType", "POINTER", "M2", "5", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "TERTIARY PAYER-ALT ID", "tertiaryPayerAltId", "STRING", "M2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "STATEMENT COVERS FROM", "statementCoversFrom", "DATE_FM", "U", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("152", "STATEMENT COVERS TO", "statementCoversTo", "DATE_FM", "U", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("153", "POWER OF ATTORNEY COMPLETED?", "powerOfAttorneyCompleted", "STRING", "U", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("154", "WHOSE EMPLOYMENT INFO.?", "whoseEmploymentInfo", "SET_OF_CODES", "U", "4", "", List.of("p:PATIENT", "s:SPOUSE"), true));
    list.add(new FileManDD.FieldSpec("155", "IS THIS A SENSITIVE RECORD?", "isThisASensitiveRecord", "STRING", "U", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("156", "ASSIGNMENT OF BENEFITS", "assignmentOfBenefits", "STRING", "U", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("157", "R.O.I. FORM(S) COMPLETED?", "rOIFormSCompleted", "STRING", "U", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "TYPE OF ADMISSION", "typeOfAdmission", "SET_OF_CODES", "U", "8", "", List.of("1:EMERGENCY", "2:URGENT", "3:ELECTIVE", "4:NEWBORN", "5:TRAUMA", "9:INFORMATION NOT AVAILABLE"), false));
    list.add(new FileManDD.FieldSpec("159", "SOURCE OF ADMISSION", "sourceOfAdmission", "SET_OF_CODES", "U", "9", "", List.of("1:PHYSICIAN REFERRAL", "2:CLINIC REFERRAL", "3:HMO REFERRAL", "4:TRANSFER FROM HOSPITAL", "5:TRANSFER FROM SKILLED NURSING FAC.", "6:TRANSFER FROM OTHER HEALTH CARE FAC.", "7:EMERGENCY ROOM", "8:COURT/LAW ENFORCEMENT", "9:INFO NOT AVAILABLE"), false));
    list.add(new FileManDD.FieldSpec("159.5", "NON-PTF ADMISSION HOUR", "nonPtfAdmissionHour", "STRING", "U", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "ACCIDENT HOUR", "accidentHour", "STRING", "U", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "DISCHARGE BEDSECTION", "dischargeBedsection", "POINTER", "U", "11", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "DISCHARGE STATUS", "dischargeStatus", "POINTER", "U", "12", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "TREATMENT AUTHORIZATION CODE", "treatmentAuthorizationCode", "STRING", "U", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "BC/BS PROVIDER #", "bcBsProvider", "STRING", "U", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("165", "LENGTH OF STAY", "lengthOfStay", "STRING", "U", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "UNABLE TO WORK FROM", "unableToWorkFrom", "DATE_FM", "U", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "UNABLE TO WORK TO", "unableToWorkTo", "DATE_FM", "U", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "*PLACE OF SERVICE", "placeOfService", "POINTER", "U", "18", "353.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "*TYPE OF SERVICE", "typeOfService", "POINTER", "U", "19", "353.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "PPS", "pps", "POINTER", "U1", "15", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "TOTAL CHARGES", "totalCharges", "NUMBER", "U1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "OFFSET AMOUNT", "offsetAmount", "NUMBER", "U1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "OFFSET DESCRIPTION", "offsetDescription", "STRING", "U1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "*UB82 FORM LOCATOR 2", "ub82FormLocator2", "STRING", "U1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "*FORM LOCATOR 9", "formLocator9", "STRING", "U1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "*FORM LOCATOR 27", "formLocator27", "STRING", "U1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "*FORM LOCATOR 45", "formLocator45", "STRING", "U1", "7", "", List.of(), false));
  }

  private static void addFields_399_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("208", "*BILL COMMENT", "billComment", "STRING", "U1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "FISCAL YEAR 1", "fiscalYear1", "STRING", "U1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("210", "*FY 1 CHARGES", "fy1Charges", "NUMBER", "U1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("211", "FISCAL YEAR 2", "fiscalYear2", "STRING", "U1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "*FY 2 CHARGES", "fy2Charges", "NUMBER", "U1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "*FORM LOCATOR 92", "formLocator92", "STRING", "U1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "*FORM LOCATOR 93", "formLocator93", "STRING", "U1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "POINTER", "U2", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "COVERED DAYS", "coveredDays", "NUMBER", "U2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "NON-COVERED DAYS", "nonCoveredDays", "NUMBER", "U2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "PRIMARY PRIOR PAYMENT", "primaryPriorPayment", "NUMBER", "U2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "SECONDARY PRIOR PAYMENT", "secondaryPriorPayment", "NUMBER", "U2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "TERTIARY PRIOR PAYMENT", "tertiaryPriorPayment", "NUMBER", "U2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "CO-INSURANCE DAYS", "coInsuranceDays", "NUMBER", "U2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "PROVIDER", "provider", "MULTIPLE", "PRV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "SECONDARY AUTHORIZATION CODE", "secondaryAuthorizationCode", "STRING", "U2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "TERTIARY AUTHORIZATION CODE", "tertiaryAuthorizationCode", "STRING", "U2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "NON-VA FACILITY", "nonVaFacility", "POINTER", "U2", "10", "355.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "NON-VA CARE TYPE", "nonVaCareType", "SET_OF_CODES", "U2", "11", "", List.of("1:FEE BASIS, NON-LAB", "2:FEE BASIS, LAB", "3:NON-FEE BASIS, NON-LAB", "4:NON-FEE BASIS, LAB"), false));
    list.add(new FileManDD.FieldSpec("234", "NON-VA CARE ID #", "nonVaCareId", "STRING", "U2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "LAB CLIA NUMBER", "labCliaNumber", "STRING", "U2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236", "HOMEBOUND", "homebound", "SET_OF_CODES", "U2", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("237", "DATE LAST SEEN", "dateLastSeen", "DATE_FM", "U2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "SPECIAL PROGRAM INDICATOR", "specialProgramIndicator", "SET_OF_CODES", "U2", "16", "", List.of("01:EPSDT/CHAP", "02:Phys Handicapped Children Program", "03:Special Fed Funding", "05:Disability", "07:Induced Abortion - Danger to Life", "08:Induced Abortion - Rape or Incest", "09:2nd Opinion/Surgery"), false));
    list.add(new FileManDD.FieldSpec("239", "PRIMARY EMC ID CARE UNIT", "primaryEmcIdCareUnit", "STRING", "U2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "SECONDARY EMC ID CARE UNIT", "secondaryEmcIdCareUnit", "STRING", "U2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "TERTIARY EMC ID CARE UNIT", "tertiaryEmcIdCareUnit", "STRING", "U2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "MAMMOGRAPHY CERT NUMBER", "mammographyCertNumber", "STRING", "U3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "SERVICE FACILITY TAXONOMY", "serviceFacilityTaxonomy", "POINTER", "U3", "2", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "NON-VA FACILITY TAXONOMY", "nonVaFacilityTaxonomy", "POINTER", "U3", "3", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "LAST XRAY DATE", "lastXrayDate", "DATE_FM", "U3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "DATE OF INITIAL TREATMENT", "dateOfInitialTreatment", "DATE_FM", "U3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "DATE OF ACUTE MANIFESTATION", "dateOfAcuteManifestation", "DATE_FM", "U3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "PATIENT CONDITION CODE", "patientConditionCode", "SET_OF_CODES", "U3", "7", "", List.of("A:Acute Condition", "C:Chronic Condition", "D:Non-acute Condition", "E:Non-Life Threatening", "F:Routine", "G:Symptomatic", "M:Acute Manifestation of a Chronic Condition"), false));
    list.add(new FileManDD.FieldSpec("249", "PRV DIAGNOSIS (1)", "prvDiagnosis1", "POINTER", "U3", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "PRV DIAGNOSIS (2)", "prvDiagnosis2", "POINTER", "U3", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "PRV DIAGNOSIS (3)", "prvDiagnosis3", "POINTER", "U3", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "BILLING PROVIDER TAXONOMY", "billingProviderTaxonomy", "POINTER", "U3", "11", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "PRIMARY REFERRAL NUMBER", "primaryReferralNumber", "STRING", "UF32", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "SECONDARY REFERRAL NUMBER", "secondaryReferralNumber", "STRING", "UF32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "TERTIARY REFERRAL NUMBER", "tertiaryReferralNumber", "STRING", "UF32", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "COB TOTAL NON-COVERED AMOUNT", "cobTotalNonCoveredAmount", "NUMBER", "U4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "PROPERTY/CASUALTY CLAIM NUMBER", "propertyCasualtyClaimNumber", "STRING", "U4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "PROP/CAS DATE OF 1ST CONTACT", "propCasDateOf1stContact", "DATE_FM", "U4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "DISABILITY START DATE", "disabilityStartDate", "DATE_FM", "U4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "DISABILITY END DATE", "disabilityEndDate", "DATE_FM", "U4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "PRIMARY SURGICAL PROC CODE", "primarySurgicalProcCode", "POINTER", "U4", "7", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("267", "SECONDARY SURGICAL PROC CODE", "secondarySurgicalProcCode", "POINTER", "U4", "8", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("268", "PROPERTY/CASUALTY CONTACT NAME", "propertyCasualtyContactName", "STRING", "U4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269", "PROP/CAS COMMUNICATION NUMBER", "propCasCommunicationNumber", "NUMBER", "U4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269.1", "PROP/CAS EXTENSION NUMBER", "propCasExtensionNumber", "NUMBER", "U4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "AMBULANCE P/U ADDRESS 1", "ambulancePUAddress1", "STRING", "U5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272", "AMBULANCE P/U ADDRESS 2", "ambulancePUAddress2", "STRING", "U5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "AMBULANCE P/U CITY", "ambulancePUCity", "STRING", "U5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "AMBULANCE P/U STATE", "ambulancePUState", "POINTER", "U5", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "AMBULANCE P/U ZIP", "ambulancePUZip", "STRING", "U5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("276", "AMBULANCE D/O LOCATION", "ambulanceDOLocation", "STRING", "U6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("277", "AMBULANCE D/O ADDRESS 1", "ambulanceDOAddress1", "STRING", "U6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "AMBULANCE D/O ADDRESS 2", "ambulanceDOAddress2", "STRING", "U6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "AMBULANCE D/O CITY", "ambulanceDOCity", "STRING", "U6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "AMBULANCE D/O STATE", "ambulanceDOState", "POINTER", "U6", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "AMBULANCE D/O ZIP", "ambulanceDOZip", "STRING", "U6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("282", "ASSUMED CARE DATE", "assumedCareDate", "DATE_FM", "U4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("283", "RELINQUISHED CARE DATE", "relinquishedCareDate", "DATE_FM", "U4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284", "ATTACHMENT CONTROL NUMBER", "attachmentControlNumber", "STRING", "U8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("285", "ATTACHMENT REPORT TYPE", "attachmentReportType", "POINTER", "U8", "2", "353.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("286", "ATTACHMENT REPORT TRANS CODE", "attachmentReportTransCode", "SET_OF_CODES", "U8", "3", "", List.of("AA:Available on Request at Provider Site", "BM:By Mail", "EL:Electronically Only", "EM:E-Mail", "FT:File Transfer", "FX:By Fax"), false));
    list.add(new FileManDD.FieldSpec("287", "PATIENT WEIGHT (LB)", "patientWeightLb", "NUMBER", "U7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("288", "TRANSPORT REASON CODE", "transportReasonCode", "POINTER", "U7", "2", "353.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("289", "AMBULANCE TRANSPORT DISTANCE", "ambulanceTransportDistance", "NUMBER", "U7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "ROUND TRIP PURPOSE DESCRIPTION", "roundTripPurposeDescription", "STRING", "U7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "STRETCHER PURPOSE DESCRIPTION", "stretcherPurposeDescription", "STRING", "U7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "AMBULANCE CONDITION INDICATOR", "ambulanceConditionIndicator", "MULTIPLE", "U9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "PRIMARY NODE", "primaryNode", "STRING", "I1", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "SECONDARY NODE", "secondaryNode", "STRING", "I2", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("303", "TERTIARY NODE", "tertiaryNode", "STRING", "I3", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("304", "PROCEDURES", "procedures", "MULTIPLE", "CP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("371", "PRIMARY NODE 7", "primaryNode7", "STRING", "I17", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("372", "SECONDARY NODE 7", "secondaryNode7", "STRING", "I27", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("373", "TERTIARY NODE 7", "tertiaryNode7", "STRING", "I37", "E1,240", "", List.of(), true));
  }

  private static void addFields_399_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("400", "BLOCK 31", "block31", "STRING", "UF2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "BILL REMARKS", "billRemarks", "STRING", "UF2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("453", "FORM LOCATOR 64A", "formLocator64a", "STRING", "UF3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("454", "FORM LOCATOR 64B", "formLocator64b", "STRING", "UF3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("455", "FORM LOCATOR 64C", "formLocator64c", "STRING", "UF3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("457", "*FORM LOCATOR 57", "formLocator57", "STRING", "UF31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("458", "*FORM LOCATOR 78", "formLocator78", "STRING", "UF31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("459", "FORM LOC 19-UNSPECIFIED DATA", "formLoc19UnspecifiedData", "STRING", "UF31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460", "ECME NUMBER", "ecmeNumber", "STRING", "M1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("461", "ECME APPROVAL", "ecmeApproval", "STRING", "M1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("471", "PRIMARY INSURANCE HPID", "primaryInsuranceHpid", "NUMBER", "M1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("472", "SECONDARY INSURANCE HPID", "secondaryInsuranceHpid", "NUMBER", "M1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("473", "TERTIARY INSURANCE HPID", "tertiaryInsuranceHpid", "NUMBER", "M1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("474", "PRIMARY HPID EDIT DATE/TIME", "primaryHpidEditDateTime", "DATE_FM", "MP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("475", "PRIMARY HPID CHANGES MADE BY", "primaryHpidChangesMadeBy", "POINTER", "MP", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("476", "SECONDARY HPID EDIT DATE/TIME", "secondaryHpidEditDateTime", "DATE_FM", "MP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("477", "SECONDARY HPID CHANGES MADE BY", "secondaryHpidChangesMadeBy", "POINTER", "MP", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("478", "TERTIARY HPID EDIT DATE/TIME", "tertiaryHpidEditDateTime", "DATE_FM", "MP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("479", "TERTIARY HPID CHANGES MADE BY", "tertiaryHpidChangesMadeBy", "POINTER", "MP", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10003", "FL-24K", "fl24k", "STRING", "10001", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10004", "PROVIDER NAME", "providerName", "POINTER", "10001", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "L-SPONSOR CODE/SSN", "lSponsorCodeSsn", "STRING", "500001", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500002", "L-CHECK BOX 1 OTH", "lCheckBox1Oth", "STRING", "10001", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500003", "L-BLK1 CHOICES", "lBlk1Choices", "SET_OF_CODES", "500003", "1", "", List.of("GRP:                              X", "OTH:                                            X"), false));
  }

  private static FileManDD.FileSchema buildSchema_399() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(264);
    addFields_399_0(list);
    addFields_399_1(list);
    addFields_399_2(list);
    addFields_399_3(list);
    return new FileManDD.FileSchema("399", "BILL/CLAIMS", "^DGCR(399,", List.copyOf(list));
  }

  private static void addFields_399_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "OCCURRENCE CODE", "occurrenceCode", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "BEDSECTION", "bedsection", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "IB ACTION TYPE (COPAYMENT)", "ibActionTypeCopayment", "POINTER", "0", "7", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "IB ACTION TYPE (PER DIEM)", "ibActionTypePerDiem", "POINTER", "0", "8", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "OCC RELATED TO", "occRelatedTo", "SET_OF_CODES", "0", "9", "", List.of("1:EMPLOYMENT", "2:AUTO ACCIDENT", "3:OTHER ACCIDENT"), false));
    list.add(new FileManDD.FieldSpec(".17", "OCCURRENCE SPAN", "occurrenceSpan", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "VALUE CODE", "valueCode", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "VALUE CODE AMOUNT", "valueCodeAmount", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "BILLABLE SERVICE", "billableService", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "BILLABLE EVENT", "billableEvent", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".22", "CONDITION CODE", "conditionCode", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".23", "BILL CLASSIFICATION", "billClassification", "SET_OF_CODES", "0", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".24", "VALID LOCATION OF CARE VALUES", "validLocationOfCareValues", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "OTHER CARE", "otherCare", "POINTER", "0", "25", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "VALUE CODE OBSOLETE DATE", "valueCodeObsoleteDate", "DATE_FM", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "VALUE CODE HELP TEXT", "valueCodeHelpText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VALUE CODE AMOUNT SCREEN", "valueCodeAmountScreen", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_399_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_399_1_0(list);
    return new FileManDD.FileSchema("399.1", "MCCR UTILITY", "^DGCR(399.1,", List.copyOf(list));
  }

  private static void addFields_399_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVENUE CODE", "revenueCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STANDARD ABBREVIATION", "standardAbbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVATE", "activate", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVATE CODE", "0:INACTIVATE CODE"), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ALL INCLUSIVE", "allInclusive", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_399_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_399_2_0(list);
    return new FileManDD.FileSchema("399.2", "REVENUE CODE", "^DGCR(399.2,", List.copyOf(list));
  }

  private static void addFields_399_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NAME", "billName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "IS THIS A THIRD PARTY BILL?", "isThisAThirdPartyBill", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "ACCOUNTS RECEIVABLE CATEGORY", "accountsReceivableCategory", "POINTER", "0", "6", "430.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "WHO'S RESPONSIBLE", "whoSResponsible", "SET_OF_CODES", "0", "7", "", List.of("p:PATIENT", "i:INSURER", "o:OTHER (INSTITUTION)"), false));
    list.add(new FileManDD.FieldSpec(".08", "REIMBURSABLE INSURANCE?", "reimbursableInsurance", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "NSC STATEMENT ON UB BILLS", "nscStatementOnUbBills", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "ELECTRONIC TRANSMIT", "electronicTransmit", "SET_OF_CODES", "0", "10", "", List.of("0:NOT ALLOWED", "1:ALLOWED"), false));
    list.add(new FileManDD.FieldSpec(".11", "BILL RESULTING FROM", "billResultingFrom", "POINTER", "0", "11", "430.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("580950.1", "COLLECT?", "collect", "SET_OF_CODES", "AJK1UB", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_399_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_399_3_0(list);
    return new FileManDD.FileSchema("399.3", "RATE TYPE", "^DGCR(399.3,", List.copyOf(list));
  }

  private static void addFields_399_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_399_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_399_4_0(list);
    return new FileManDD.FileSchema("399.4", "MCCR INCONSISTENT DATA ELEMENTS", "^DGCR(399.4,", List.copyOf(list));
  }

  private static void addFields_409_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "3", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CLINIC STOP CODE", "clinicStopCode", "MULTIPLE", "CS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "# OF AMBULATORY PROCEDURES", "ofAmbulatoryProcedures", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "PROCEDURE REIMBURSEMENT", "procedureReimbursement", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "TOTAL LOCAL COST", "totalLocalCost", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_409_5_0(list);
    return new FileManDD.FileSchema("409.5", "SCHEDULING VISITS", "^SDV(", List.copyOf(list));
  }

  private static void addFields_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEMODIALYSIS WARD", "hemodialysisWard", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM TIMEOUT", "systemTimeout", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS TO MAINTAIN G&L CORR", "daysToMaintainGLCorr", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FOR LATE DISPOSITION", "timeForLateDisposition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPPLEMENTAL 10/10", "supplemental1010", "SET_OF_CODES", "0", "8", "", List.of("1:DO NOT PRINT WITH 10 10", "0:PRINT WITH 10 10"), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT DRUG PROFILES WITH 10-10", "printDrugProfilesWith1010", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT PTF MESSAGE PRINTER", "defaultPtfMessagePrinter", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "PRINT PTF MESSAGES?", "printPtfMessages", "SET_OF_CODES", "0", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.6", "AUTOMATIC PTF MESSAGES?", "automaticPtfMessages", "SET_OF_CODES", "0", "40", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLIEST DATE FOR G&L", "earliestDateForGL", "DATE_FM", "GL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIDIVISION MED CENTER?", "multidivisionMedCenter", "SET_OF_CODES", "GL", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL CENTER NAME", "medicalCenterName", "POINTER", "GL", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "AFFILIATED", "affiliated", "SET_OF_CODES", "GL", "4", "", List.of("0:NO", "1:YES", "2:INTERMEDIATE"), true));
    list.add(new FileManDD.FieldSpec("14", "*HONEYWELL SITE", "honeywellSite", "SET_OF_CODES", "H", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "NURSING HOME WARDS?", "nursingHomeWards", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DOMICILIARY WARDS?", "domiciliaryWards", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "USE HINQ INQUIRY?", "useHinqInquiry", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "EMBOSSERS ON-LINE", "embossersOnLine", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "USE CLOSEST PRINTER", "useClosestPrinter", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT CODE SHEET PRINTER", "defaultCodeSheetPrinter", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "VIEW CHECK OUT INFO DEFAULT", "viewCheckOutInfoDefault", "SET_OF_CODES", "0", "32", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("33", "DAYS TO MAINTAIN SENSITIVITY", "daysToMaintainSensitivity", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SHOW STATUS SCREEN", "showStatusScreen", "SET_OF_CODES", "0", "34", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("37", "CONSISTENCY CHECKER ON?", "consistencyCheckerOn", "SET_OF_CODES", "0", "37", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ABBREVIATED PATIENT INQUIRY?", "abbreviatedPatientInquiry", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "ASK DEVICE IN REGISTRATION", "askDeviceInRegistration", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "RUN CO-PAY SOFTWARE?", "runCoPaySoftware", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT HEALTH SUMMARY?", "printHealthSummary", "SET_OF_CODES", "0", "42", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "DEFAULT HEALTH SUMMARY", "defaultHealthSummary", "POINTER", "0", "43", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "CHOICE OF DRUG PROFILE TYPE?", "choiceOfDrugProfileType", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT TYPE OF DRUG PROFILE", "defaultTypeOfDrugProfile", "SET_OF_CODES", "0", "45", "", List.of("A:ACTION", "I:INFORMATIONAL"), false));
    list.add(new FileManDD.FieldSpec("46", "DAYS TO UPDATE MEDICAID", "daysToUpdateMedicaid", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRINT ENCOUNTER FORM AT REG.", "printEncounterFormAtReg", "SET_OF_CODES", "0", "47", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "DEFAULT EF PRINTER", "defaultEfPrinter", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "G&L STARTED", "gLStarted", "DATE_FM", "GLS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECALC STARTED", "recalcStarted", "DATE_FM", "GLS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RECALC UP TO", "recalcUpTo", "DATE_FM", "GLS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ZTSK(RECALC)", "ztskRecalc", "NUMBER", "GLS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SCHEDULED(RECALC)", "scheduledRecalc", "DATE_FM", "GLS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CPU(RECALC)", "cpuRecalc", "STRING", "GLS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTO RECALC LAST STARTED", "autoRecalcLastStarted", "DATE_FM", "GLS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CPU(AUTO RECALC)", "cpuAutoRecalc", "STRING", "GLS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTO RECALC FINISHED", "autoRecalcFinished", "DATE_FM", "GLS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTO RECALC BACK TO", "autoRecalcBackTo", "DATE_FM", "GLS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "G&L LAST RUN", "gLLastRun", "DATE_FM", "GLS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REGISTRATION TEMPLATE (LOCAL)", "registrationTemplateLocal", "POINTER", "0", "35", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "USE HIGH INTENSITY ON SCREENS?", "useHighIntensityOnScreens", "SET_OF_CODES", "0", "36", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "EXCLUDE WHICH TERMINAL TYPES?", "excludeWhichTerminalTypes", "MULTIPLE", "TERM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONSISTENCY PURGE STARTED", "consistencyPurgeStarted", "DATE_FM", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONSISTENCY PURGE LAST RAN", "consistencyPurgeLastRan", "DATE_FM", "CON", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONSISTENCY REBUILD STARTED", "consistencyRebuildStarted", "DATE_FM", "CON", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONSISTENCY REBUILD LAST RAN", "consistencyRebuildLastRan", "DATE_FM", "CON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONSISTENCY UPDATE STARTED", "consistencyUpdateStarted", "DATE_FM", "CON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CONSISTENCY UPDATE LAST RAN", "consistencyUpdateLastRan", "DATE_FM", "CON", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OVERDUE ABSENCE SEARCH DATE", "overdueAbsenceSearchDate", "DATE_FM", "CON", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "PROVIDER CONVERSION", "providerConversion", "MULTIPLE", "PCON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PROVIDER CONVERSION LOG", "providerConversionLog", "WORD_PROCESSING", "PCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SUSPENSE FILE PENDING", "suspenseFilePending", "SET_OF_CODES", "HQ", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "AUTO-REQUEUE OF PROCESSING", "autoRequeueOfProcessing", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("108", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*TARGET ROUTING SYMBOL", "targetRoutingSymbol", "SET_OF_CODES", "HQ", "10", "", List.of("TGE:TGE (Philly)", "TGC:TGC (Hines)", "TGW:TGW (Austin)"), false));
    list.add(new FileManDD.FieldSpec("111", "MAILMAN INTERFACE", "mailmanInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "14", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("140", "VADATS CODE", "vadatsCode", "MULTIPLE", "HQVD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "HINQ NOMAIL GROUP", "hinqNomailGroup", "POINTER", "HQNMG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "SCLR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "SCHEDULING ARCHIVE DATE", "schedulingArchiveDate", "MULTIPLE", "SDAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "APPT SEARCH THRESHOLD", "apptSearchThreshold", "NUMBER", "SCLR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "PATIENT OR CLINIC", "patientOrClinic", "POINTER", "SCLR", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "APPT. UPDATE MAIL GROUP", "apptUpdateMailGroup", "POINTER", "SCLR", "15", "3.8", List.of(), false));
  }

  private static void addFields_43_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("216", "NPCDB MAIL GROUP", "npcdbMailGroup", "POINTER", "SCLR", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "LATE ACTIVITY MAIL GROUP", "lateActivityMailGroup", "POINTER", "SCLR", "17", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE CHECK OUT REQUIRED", "dateCheckOutRequired", "DATE_FM", "SCLR", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("224", "ALLOW UP-ARROW OUT OF CLASS.", "allowUpArrowOutOfClass", "SET_OF_CODES", "SCLR", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("226", "API ERRORS MAIL GROUP", "apiErrorsMailGroup", "POINTER", "SCLR", "26", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "API NOTIFICATIONS TO PROCESS", "apiNotificationsToProcess", "SET_OF_CODES", "SCLR", "27", "", List.of("E:ERRORS ONLY", "WE:WARNINGS & ERRORS", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("250", "MEANS TEST DATA", "meansTestData", "MULTIPLE", "MT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "*CARE COSTS", "careCosts", "MULTIPLE", "MT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.701", "CURRENT PIVOT ENTRY", "currentPivotEntry", "NUMBER", "HL7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("391.7012", "SEND PIMS HL7 V2.2 MESSAGES", "sendPimsHl7V22Messages", "SET_OF_CODES", "HL7", "2", "", List.of("1:SEND", "0:STOP"), false));
    list.add(new FileManDD.FieldSpec("391.7013", "SEND PIMS HL7 V2.3 MESSAGES", "sendPimsHl7V23Messages", "SET_OF_CODES", "HL7", "3", "", List.of("1:SEND", "0:STOP", "2:SUSPEND"), false));
    list.add(new FileManDD.FieldSpec("391.7014", "CREATE MFU FOR RAI MDS", "createMfuForRaiMds", "SET_OF_CODES", "HL7", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("391.702", "PIVOT FILE DAYS TO RETAIN", "pivotFileDaysToRetain", "NUMBER", "HL7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.705", "RAI INTEGRATED SITE", "raiIntegratedSite", "SET_OF_CODES", "HL7", "5", "", List.of("0:NOT INTEGRATED", "1:INTEGRATED, SINGLE DB", "2:INTEGRATED, MULTIPLE DB"), false));
    list.add(new FileManDD.FieldSpec("401", "IRT BACKGROUND JOB LAST RUN", "irtBackgroundJobLastRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "DEATH GROUP", "deathGroup", "POINTER", "NOT", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "NEW PATIENT GROUP", "newPatientGroup", "POINTER", "NOT", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "NAME CHANGE GROUP", "nameChangeGroup", "POINTER", "NOT", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SSN CHANGE GROUP", "ssnChangeGroup", "POINTER", "NOT", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "UNVERIFIED ADMIT GROUP", "unverifiedAdmitGroup", "POINTER", "NOT", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "INCONSISTENCY EDIT GROUP", "inconsistencyEditGroup", "POINTER", "NOT", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "NON-VETERAN ADMIT GROUP", "nonVeteranAdmitGroup", "POINTER", "NOT", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "OVERDUE ABSENCES GROUP", "overdueAbsencesGroup", "POINTER", "NOT", "8", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "PATIENT DELETED GROUP", "patientDeletedGroup", "POINTER", "NOT", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "SENSITIVE REC ACCESSED GROUP", "sensitiveRecAccessedGroup", "POINTER", "NOT", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "SENSITIVITY REMOVED GROUP", "sensitivityRemovedGroup", "POINTER", "NOT", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "AUTO RECALC GROUP", "autoRecalcGroup", "POINTER", "NOT", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "MEANS TEST REQUIRED GROUP", "meansTestRequiredGroup", "POINTER", "NOT", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "IRT SHORT FORM LIST GROUP", "irtShortFormListGroup", "POINTER", "NOT", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "AMIS 420 STARTED", "amis420Started", "DATE_FM", "AMIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "AMIS 420 LAST COMPLETED", "amis420LastCompleted", "DATE_FM", "AMIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "AMIS 420 TASK NUMBER", "amis420TaskNumber", "NUMBER", "AMIS", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("603", "AMIS 420 STARTED BY", "amis420StartedBy", "POINTER", "AMIS", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("604", "AMIS 420 RUNNING", "amis420Running", "SET_OF_CODES", "AMIS", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("605", "PERIOD CHECKED", "periodChecked", "STRING", "AMIS", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "RUG BACKGROUND JOB LAST RUN", "rugBackgroundJobLastRun", "DATE_FM", "RUG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "RUG17 CONVERSION DATE", "rug17ConversionDate", "DATE_FM", "RUG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "BT CERTIFYING OFFICIAL", "btCertifyingOfficial", "POINTER", "BT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "BT OTHER EXPENSES ASKED", "btOtherExpensesAsked", "SET_OF_CODES", "BT", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("722", "USE TEMPORARY ADDRESS", "useTemporaryAddress", "SET_OF_CODES", "BT", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("723", "COREFLS ACTIVE", "coreflsActive", "SET_OF_CODES", "BT", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "ROUTINE", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*NAME OF UB82 SIGNER", "nameOfUb82Signer", "STRING", "UB82", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "*TITLE OF UB82 SIGNER", "titleOfUb82Signer", "STRING", "UB82", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "UB82", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("903", "*REMARK TO APPEAR ON EACH UB82", "remarkToAppearOnEachUb82", "STRING", "UB82", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "*FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "UB82", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("905", "*BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "UB82", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("906", "*UB82 CANCELLATION MAILGROUP", "ub82CancellationMailgroup", "POINTER", "UB82", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "*BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "UB82", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("908", "*UB82 DISAPPROVED MAILGROUP", "ub82DisapprovedMailgroup", "POINTER", "UB82", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "*PRINT '001' FOR TOTAL CHARGES", "print001ForTotalCharges", "SET_OF_CODES", "UB82", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("910", "*CAN INITIATOR REVIEW?", "canInitiatorReview", "SET_OF_CODES", "UB82", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("911", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "UB82-1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("912", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "UB82-1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "UB82-1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "UB82-1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("915", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "UB82-1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "UB82-1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("917", "*UB-82 INITIALIZATION NUMBER", "ub82InitializationNumber", "STRING", "UB82", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("918", "*UB-82 BILL NUMBER ASSIGNMENT", "ub82BillNumberAssignment", "STRING", "UB82", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "*MAS SERVICE POINTER", "masServicePointer", "POINTER", "UB82", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("920", "*CANCELLATION REMARK FOR FISCA", "cancellationRemarkForFisca", "STRING", "UB82-1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("921", "*CAN CLERK ENTER NON-PTF CODES", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "UB82", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("922", "*ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "UB82", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("923", "*USE OP CPT SCREEN", "useOpCptScreen", "SET_OF_CODES", "UB82", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("926", "*LAST MEANS TEST CONVERTED", "lastMeansTestConverted", "NUMBER", "MTC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("927", "*DATE MT CONVERSION STARTED", "dateMtConversionStarted", "DATE_FM", "MTC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("928", "*DATE MT CONVERSION COMPLETED", "dateMtConversionCompleted", "DATE_FM", "MTC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "VERSION", "version", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.01", "G&L INITIALIZATION DATE", "gLInitializationDate", "DATE_FM", "G", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.02", "SSN FORMAT", "ssnFormat", "SET_OF_CODES", "G", "2", "", List.of("1:WHOLE SSN", "6:LAST FOUR"), true));
    list.add(new FileManDD.FieldSpec("1000.03", "MEANS TEST DISPLAY", "meansTestDisplay", "SET_OF_CODES", "G", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.04", "PATIENT'S TREATING SPECIALTY", "patientSTreatingSpecialty", "SET_OF_CODES", "G", "4", "", List.of("1:SHOW", "0:DON'T SHOW"), true));
    list.add(new FileManDD.FieldSpec("1000.05", "TWO/THREE COLUMN DISPLAY", "twoThreeColumnDisplay", "SET_OF_CODES", "G", "5", "", List.of("2:TWO", "3:THREE"), true));
    list.add(new FileManDD.FieldSpec("1000.06", "SHOW NON-MOVEMENTS ON G&L", "showNonMovementsOnGL", "SET_OF_CODES", "G", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.07", "RECALCULATE FROM", "recalculateFrom", "DATE_FM", "G", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.08", "COUNT VIETNAM VETS REMAINING", "countVietnamVetsRemaining", "SET_OF_CODES", "G", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.09", "COUNT OVER 65'S REMAINING", "countOver65SRemaining", "SET_OF_CODES", "G", "9", "", List.of("1:YES", "0:NO"), true));
  }

  private static void addFields_43_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1000.1", "DEFAULT TREATING SPECIALTY", "defaultTreatingSpecialty", "POINTER", "G", "10", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.11", "TSR INITIALIZATION DATE", "tsrInitializationDate", "DATE_FM", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "PRE-REGISTRATION SORT", "preRegistrationSort", "SET_OF_CODES", "DGPRE", "1", "", List.of("P:PATIENT NAME", "S:MEDICAL SERVICE"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "DAYS BETWEEN CALLS", "daysBetweenCalls", "NUMBER", "DGPRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "BACKGROUND JOB FUNCTION", "backgroundJobFunction", "SET_OF_CODES", "DGPRE", "3", "", List.of("D:DELETE ALL ENTRIES", "P:DELETE CALLED PATIENTS", "DA:DELETE ENTRIES AND ADD NEW", "PA:DELETE CALLED PATIENTS AND ADD NEW", "AO:ADD NEW ENTRIES ONLY", "N:NOTHING"), false));
    list.add(new FileManDD.FieldSpec("1100.04", "DAYS TO MAINTAIN LOG", "daysToMaintainLog", "NUMBER", "DGPRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "DAYS TO PULL APPOINTMENT", "daysToPullAppointment", "NUMBER", "DGPRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.06", "RUN FOR WEEKEND", "runForWeekend", "SET_OF_CODES", "DGPRE", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1100.07", "Enable My HealtheVet Prompts?", "enableMyHealthevetPrompts", "SET_OF_CODES", "DGPRE", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1110", "CLINIC EXCLUSION", "clinicExclusion", "MULTIPLE", "DGPREC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1120", "ELIGIBILITY EXCLUSION", "eligibilityExclusion", "MULTIPLE", "DGPREE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "INTEGRATED NAME", "integratedName", "STRING", "INTEG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RESTRICT PATIENT RECORD ACCESS", "restrictPatientRecordAccess", "SET_OF_CODES", "REC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1202", "PURPLE HEART SORT", "purpleHeartSort", "SET_OF_CODES", "PH", "1", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("1203", "NET WORTH CALCULATION", "netWorthCalculation", "SET_OF_CODES", "GMT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1205", "VFA START DATE", "vfaStartDate", "DATE_FM", "VFA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "AO STA EXP DATE", "aoStaExpDate", "DATE_FM", "ENR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "SWAC STA EXP DATE", "swacStaExpDate", "DATE_FM", "ENR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PROCESS MVI DOD UPDATE?", "processMviDodUpdate", "SET_OF_CODES", "MVI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1402", "BWN ACTIVE DATE", "bwnActiveDate", "DATE_FM", "BWN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "ENABLE REALTIME ADDRESS UPDATE", "enableRealtimeAddressUpdate", "SET_OF_CODES", "RTAU", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(181);
    addFields_43_0(list);
    addFields_43_1(list);
    addFields_43_2(list);
    return new FileManDD.FileSchema("43", "MAS PARAMETERS", "^DG(43,", List.copyOf(list));
  }

  private static void addFields_43_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*REGULATION #", "regulation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CFR #", "cfr", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "NURSING HOME", "nursingHome", "SET_OF_CODES", "0", "5", "", List.of("1:USE FOR NH"), false));
    list.add(new FileManDD.FieldSpec("6", "EDR CODE", "edrCode", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_43_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_43_4_0(list);
    return new FileManDD.FileSchema("43.4", "VA ADMITTING REGULATION", "^DIC(43.4,", List.copyOf(list));
  }

  private static void addFields_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "INTERNAL ADMISSION #", "internalAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FEE BASIS", "feeBasis", "SET_OF_CODES", "0", "4", "", List.of("1:FEE BASIS"), false));
    list.add(new FileManDD.FieldSpec("5", "SUFFIX", "suffix", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("0:Open", "1:Closed", "2:Released", "3:Transmitted"), false));
    list.add(new FileManDD.FieldSpec("7", "CLOSED OUT BY", "closedOutBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "CLOSE OUT FILE", "closeOutFile", "POINTER", "0", "9", "45.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CLOSE OUT DATE", "closeOutDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "RELEASE DATE", "releaseDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "TRANSMISSION DATE", "transmissionDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FIRST CLOSED OUT AT", "firstClosedOutAt", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DRG", "drg", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MEANS TEST INDICATOR", "meansTestIndicator", "SET_OF_CODES", "0", "10", "", List.of("AS:SERVICE CONNECTED", "AN:NSC MT COPAY EXEMPT", "B:CAT B", "C:MT COPAY REQUIRED", "N:NON VET", "X:NOT APPLICABLE", "U:NOT DONE/COMPLETED", "G:GMT COPAY REQUIRED"), true));
    list.add(new FileManDD.FieldSpec("11", "TYPE OF RECORD", "typeOfRecord", "SET_OF_CODES", "0", "11", "", List.of("1:PTF", "2:CENSUS"), true));
    list.add(new FileManDD.FieldSpec("12", "CORRESPONDING PTF RECORD", "correspondingPtfRecord", "POINTER", "0", "12", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CENSUS DATE", "censusDate", "POINTER", "0", "13", "45.86", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INITIAL DATE OF SERVICE", "initialDateOfService", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SOURCE OF ADMISSION", "sourceOfAdmission", "POINTER", "101", "1", "45.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "101", "8", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*TRANSFERING FACILITY", "transferingFacility", "POINTER", "101", "2", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "TRANSFERRING FACILITY", "transferringFacility", "NUMBER", "101", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.2", "TRANSFERRING SUFFIX", "transferringSuffix", "STRING", "101", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SOURCE OF PAYMENT", "sourceOfPayment", "SET_OF_CODES", "101", "3", "", List.of("1:CONTRACT-PUBLIC&PRIV", "2:SHARING", "3:CONTRACT-MILT&FED AGENCY", "4:PAID UNAUTH"), false));
    list.add(new FileManDD.FieldSpec("23", "CATEGORY OF BENEFICIARY", "categoryOfBeneficiary", "POINTER", "101", "4", "45.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CPT RECORD DATE/TIME", "cptRecordDateTime", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "401", "f40_401", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.01", "PROCEDURE 1", "procedure1", "POINTER", "401P", "1", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.02", "PROCEDURE 2", "procedure2", "POINTER", "401P", "2", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.03", "PROCEDURE 3", "procedure3", "POINTER", "401P", "3", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.04", "PROCEDURE 4", "procedure4", "POINTER", "401P", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.05", "PROCEDURE 5", "procedure5", "POINTER", "401P", "5", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "501", "f50_501", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "601", "f60_601", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DISCHARGE SPECIALTY", "dischargeSpecialty", "POINTER", "70", "2", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "TYPE OF DISPOSITION", "typeOfDisposition", "SET_OF_CODES", "70", "3", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), false));
    list.add(new FileManDD.FieldSpec("72.1", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "70", "14", "", List.of("1:BED OCCUPANT", "2:ON PASS", "3:ON LEAVE", "4:ASIH"), false));
    list.add(new FileManDD.FieldSpec("73", "OUTPATIENT TREATMENT", "outpatientTreatment", "SET_OF_CODES", "70", "4", "", List.of("1:YES", "3:NO"), false));
    list.add(new FileManDD.FieldSpec("74", "VA AUSPICES", "vaAuspices", "SET_OF_CODES", "70", "5", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("75", "PLACE OF DISPOSITION", "placeOfDisposition", "POINTER", "70", "6", "45.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "*RECEIVING FACILITY", "receivingFacility", "POINTER", "70", "7", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.1", "RECEIVING FACILITY", "receivingFacility2", "NUMBER", "70", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.2", "RECEIVING SUFFIX", "receivingSuffix", "STRING", "70", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ASIH DAYS", "asihDays", "NUMBER", "70", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "C&P STATUS", "cPStatus", "SET_OF_CODES", "70", "9", "", List.of("1:COMP/SC COND >10%", "2:NON-COMP/SC COND<10%", "3:COMP/SC (+10%) NO MED CARE", "4:NON-COMP(-10%) SC NO MED CARE-VA PENSION", "5:VA PENSION-NO SC COND", "6:NON-COMP(-10%) SC NO MED CARE NO PENSION", "7:NO PENSION-NO SC", "8:NON-VET"), false));
    list.add(new FileManDD.FieldSpec("79", "PRINCIPAL DIAGNOSIS", "principalDiagnosis", "POINTER", "70", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.1", "PROVIDER", "provider", "POINTER", "70", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.16", "SECONDARY DIAGNOSIS 1", "secondaryDiagnosis1", "POINTER", "70", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.17", "SECONDARY DIAGNOSIS 2", "secondaryDiagnosis2", "POINTER", "70", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.18", "SECONDARY DIAGNOSIS 3", "secondaryDiagnosis3", "POINTER", "70", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.19", "SECONDARY DIAGNOSIS 4", "secondaryDiagnosis4", "POINTER", "70", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2", "PROVIDER SSN", "providerSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.201", "SECONDARY DIAGNOSIS 5", "secondaryDiagnosis5", "POINTER", "70", "20", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.21", "SECONDARY DIAGNOSIS 6", "secondaryDiagnosis6", "POINTER", "70", "21", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.22", "SECONDARY DIAGNOSIS 7", "secondaryDiagnosis7", "POINTER", "70", "22", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.23", "SECONDARY DIAGNOSIS 8", "secondaryDiagnosis8", "POINTER", "70", "23", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24", "SECONDARY DIAGNOSIS 9", "secondaryDiagnosis9", "POINTER", "70", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.241", "SECONDARY DIAGNOSIS 10", "secondaryDiagnosis10", "POINTER", "71", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.242", "SECONDARY DIAGNOSIS 11", "secondaryDiagnosis11", "POINTER", "71", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.243", "SECONDARY DIAGNOSIS 12", "secondaryDiagnosis12", "POINTER", "71", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.244", "SECONDARY DIAGNOSIS 13", "secondaryDiagnosis13", "POINTER", "71", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.245", "SECONDARY DIAGNOSIS 14", "secondaryDiagnosis14", "POINTER", "71", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.246", "SECONDARY DIAGNOSIS 15", "secondaryDiagnosis15", "POINTER", "71", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.247", "SECONDARY DIAGNOSIS 16", "secondaryDiagnosis16", "POINTER", "71", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.248", "SECONDARY DIAGNOSIS 17", "secondaryDiagnosis17", "POINTER", "71", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.249", "SECONDARY DIAGNOSIS 18", "secondaryDiagnosis18", "POINTER", "71", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2491", "SECONDARY DIAGNOSIS 19", "secondaryDiagnosis19", "POINTER", "71", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24911", "SECONDARY DIAGNOSIS 20", "secondaryDiagnosis20", "POINTER", "71", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24912", "SECONDARY DIAGNOSIS 21", "secondaryDiagnosis21", "POINTER", "71", "12", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24913", "SECONDARY DIAGNOSIS 22", "secondaryDiagnosis22", "POINTER", "71", "13", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24914", "SECONDARY DIAGNOSIS 23", "secondaryDiagnosis23", "POINTER", "71", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24915", "SECONDARY DIAGNOSIS 24", "secondaryDiagnosis24", "POINTER", "71", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.25", "TREATED FOR SC CONDITION", "treatedForScCondition", "SET_OF_CODES", "70", "25", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("79.26", "TREATED FOR AO CONDITION", "treatedForAoCondition", "SET_OF_CODES", "70", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.27", "TREATED FOR IR CONDITION", "treatedForIrCondition", "SET_OF_CODES", "70", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.28", "EXPOSED TO SW ASIA CONDITIONS", "exposedToSwAsiaConditions", "SET_OF_CODES", "70", "28", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_45_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79.29", "TREATMENT FOR MST", "treatmentForMst", "SET_OF_CODES", "70", "29", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.3", "TREATMENT FOR HEAD/NECK CA", "treatmentForHeadNeckCa", "SET_OF_CODES", "70", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.31", "POTENTIALLY RELATED TO COMBAT", "potentiallyRelatedToCombat", "SET_OF_CODES", "70", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.32", "TREATMENT FOR SHAD", "treatmentForShad", "SET_OF_CODES", "70", "32", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.33", "TRT FOR ACUTE SUICIDAL CRISIS", "trtForAcuteSuicidalCrisis", "SET_OF_CODES", "70", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "PRINCIPAL DIAGNOSIS pre 1986", "principalDiagnosisPre1986", "POINTER", "70", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LOS", "los", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82.01", "POA PRINCIPAL DIAGNOSIS", "poaPrincipalDiagnosis", "SET_OF_CODES", "82", "1", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.02", "POA SECONDARY DIAGNOSIS 1", "poaSecondaryDiagnosis1", "SET_OF_CODES", "82", "2", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.03", "POA SECONDARY DIAGNOSIS 2", "poaSecondaryDiagnosis2", "SET_OF_CODES", "82", "3", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.04", "POA SECONDARY DIAGNOSIS 3", "poaSecondaryDiagnosis3", "SET_OF_CODES", "82", "4", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.05", "POA SECONDARY DIAGNOSIS 4", "poaSecondaryDiagnosis4", "SET_OF_CODES", "82", "5", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.06", "POA SECONDARY DIAGNOSIS 5", "poaSecondaryDiagnosis5", "SET_OF_CODES", "82", "6", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.07", "POA SECONDARY DIAGNOSIS 6", "poaSecondaryDiagnosis6", "SET_OF_CODES", "82", "7", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.08", "POA SECONDARY DIAGNOSIS 7", "poaSecondaryDiagnosis7", "SET_OF_CODES", "82", "8", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.09", "POA SECONDARY DIAGNOSIS 8", "poaSecondaryDiagnosis8", "SET_OF_CODES", "82", "9", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.1", "POA SECONDARY DIAGNOSIS 9", "poaSecondaryDiagnosis9", "SET_OF_CODES", "82", "10", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.11", "POA SECONDARY DIAGNOSIS 10", "poaSecondaryDiagnosis10", "SET_OF_CODES", "82", "11", "", List.of("Y:Present on  Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.12", "POA SECONDARY DIAGNOSIS 11", "poaSecondaryDiagnosis11", "SET_OF_CODES", "82", "12", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.13", "POA SECONDARY DIAGNOSIS 12", "poaSecondaryDiagnosis12", "SET_OF_CODES", "82", "13", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.14", "POA SECONDARY DIAGNOSIS 13", "poaSecondaryDiagnosis13", "SET_OF_CODES", "82", "14", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.15", "POA SECONDARY DIAGNOSIS 14", "poaSecondaryDiagnosis14", "SET_OF_CODES", "82", "15", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.16", "POA SECONDARY DIAGNOSIS 15", "poaSecondaryDiagnosis15", "SET_OF_CODES", "82", "16", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.17", "POA SECONDARY DIAGNOSIS 16", "poaSecondaryDiagnosis16", "SET_OF_CODES", "82", "17", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.18", "POA SECONDARY DIAGNOSIS 17", "poaSecondaryDiagnosis17", "SET_OF_CODES", "82", "18", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.19", "POA SECONDARY DIAGNOSIS 18", "poaSecondaryDiagnosis18", "SET_OF_CODES", "82", "19", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.2", "POA SECONDARY DIAGNOSIS 19", "poaSecondaryDiagnosis19", "SET_OF_CODES", "82", "20", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.21", "POA SECONDARY DIAGNOSIS 20", "poaSecondaryDiagnosis20", "SET_OF_CODES", "82", "21", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.22", "POA SECONDARY DIAGNOSIS 21", "poaSecondaryDiagnosis21", "SET_OF_CODES", "82", "22", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.23", "POA SECONDARY DIAGNOSIS 22", "poaSecondaryDiagnosis22", "SET_OF_CODES", "82", "23", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.24", "POA SECONDARY DIAGNOSIS 23", "poaSecondaryDiagnosis23", "SET_OF_CODES", "82", "24", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.25", "POA SECONDARY DIAGNOSIS 24", "poaSecondaryDiagnosis24", "SET_OF_CODES", "82", "25", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("99", "TERMINAL DIGIT", "terminalDigit", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CODING CLERK", "codingClerk", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.07", "INCOME", "income", "NUMBER", "101", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CENSUS YEAR", "censusYear", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.01", "KIDNEY SOURCE", "kidneySource", "SET_OF_CODES", "300", "1", "", List.of("1:Live Donor", "2:Cadaver"), false));
    list.add(new FileManDD.FieldSpec("300.02", "SUICIDE/SELF INFLICT INDICATOR", "suicideSelfInflictIndicator", "SET_OF_CODES", "300", "2", "", List.of("1:Attempted Suicide", "2:Accomplished Suicide", "3:Self Inflicted Injury"), false));
    list.add(new FileManDD.FieldSpec("300.03", "LEGIONNAIRE'S DISEASE", "legionnaireSDisease", "SET_OF_CODES", "300", "3", "", List.of("1:Yes", "2:No"), false));
    list.add(new FileManDD.FieldSpec("300.04", "SUBSTANCE ABUSE", "substanceAbuse", "POINTER", "300", "4", "45.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.05", "PSYCHIATRY CLASS. SEVERITY", "psychiatryClassSeverity", "SET_OF_CODES", "300", "5", "", List.of("0:INADEQUATE INFORMATION OR NO CHANGE IN CONDITION", "1:NONE", "2:MILD", "3:MODERATE", "4:SEVERE", "5:EXTREME", "6:CATASTROPHIC"), false));
    list.add(new FileManDD.FieldSpec("300.06", "CURRENT FUNCTIONAL ASSESSMENT", "currentFunctionalAssessment", "NUMBER", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.07", "HIGH LEVEL PSYCH CLASS", "highLevelPsychClass", "NUMBER", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("535", "535", "f535_535", "MULTIPLE", "535", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460000", "CENSUS RECORD", "censusRecord", "SET_OF_CODES", "460", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("460001", "AUSTIN ACCEPTANCE", "austinAcceptance", "DATE_FM", "460", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460002", "AUSTIN EAL ERROR", "austinEalError", "DATE_FM", "460", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460003", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "460", "5", "6", List.of(), false));
    list.add(new FileManDD.FieldSpec("460004", "ATTENDING RESIDENT", "attendingResident", "POINTER", "460", "6", "6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(129);
    addFields_45_0(list);
    addFields_45_1(list);
    return new FileManDD.FileSchema("45", "PTF", "^DGPT(", List.copyOf(list));
  }

  private static void addFields_45_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PTF CODE", "ptfCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "PRINT NAME", "printName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMIT TYPE", "admitType", "POINTER", "0", "3", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MEANS TEST X FLAG", "meansTestXFlag", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "STATION TYPE", "stationType", "MULTIPLE", "ST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PLACE OF ADMISSION", "placeOfAdmission", "SET_OF_CODES", "0", "11", "", List.of("1:HOSPITAL", "2:NHCU", "3:DOMICILIARY", "4:MILITARY HOSPITAL", "5:CNH"), true));
  }

  private static FileManDD.FileSchema buildSchema_45_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_45_1_0(list);
    return new FileManDD.FileSchema("45.1", "SOURCE OF ADMISSION", "^DIC(45.1,", List.copyOf(list));
  }

  private static void addFields_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VERSION NUMBER", "versionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NOTIFICATION MESSAGE SENT", "notificationMessageSent", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TRANSMISSION METHOD", "transmissionMethod", "SET_OF_CODES", "0", "3", "", List.of("L:LETTER", "M:MAILMAN MESSAGE"), true));
    list.add(new FileManDD.FieldSpec("4", "SCHEDULING RELEASE TOO", "schedulingReleaseToo", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("5", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VERSION REQUIRED TO INSTALL", "versionRequiredToInstall", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "RELEASE DATE", "releaseDate", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "OPENING COMMENTS", "openingComments", "WORD_PROCESSING", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NEW OPTIONS", "newOptions", "MULTIPLE", "NO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "NEW SECURITY KEYS", "newSecurityKeys", "MULTIPLE", "NK", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NEW MAIL GROUPS", "newMailGroups", "MULTIPLE", "MG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CHANGED OPTIONS", "changedOptions", "MULTIPLE", "CO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DELETED OPTIONS", "deletedOptions", "MULTIPLE", "DO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "NEW ROUTINES", "newRoutines", "MULTIPLE", "NR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "OBSOLETE ROUTINE", "obsoleteRoutine", "MULTIPLE", "DR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "SUGGEST MAPPING FOR ROUTINES", "suggestMappingForRoutines", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "JOURNALLING RECOMMENDATIONS", "journallingRecommendations", "MULTIPLE", "J", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "FILE (DD) CHANGES", "fileDdChanges", "WORD_PROCESSING", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PTF COMMENTS", "ptfComments", "WORD_PROCESSING", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "RUG COMMENTS", "rugComments", "WORD_PROCESSING", "RU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "LOOKUP COMMENTS", "lookupComments", "WORD_PROCESSING", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "BILLING COMMENTS", "billingComments", "WORD_PROCESSING", "BILL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.5", "SCHEDULING COMMENTS", "schedulingComments", "WORD_PROCESSING", "SCH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.7", "DISC. WORKLOAD COMMENTS", "discWorkloadComments", "WORD_PROCESSING", "DW", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.8", "IRT COMMENTS", "irtComments", "WORD_PROCESSING", "49.8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CLOSING COMMENTS", "closingComments", "WORD_PROCESSING", "C1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DG PRE-INIT START", "dgPreInitStart", "DATE_FM", "R", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "DG INIT START", "dgInitStart", "DATE_FM", "R", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "DG POST-INIT START", "dgPostInitStart", "DATE_FM", "R", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "DG INIT END", "dgInitEnd", "DATE_FM", "R", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "DPT PRE-INIT START", "dptPreInitStart", "DATE_FM", "R", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("105", "DPT INIT START", "dptInitStart", "DATE_FM", "R", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("106", "DPT POST-INIT START", "dptPostInitStart", "DATE_FM", "R", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("107", "DPT INIT END", "dptInitEnd", "DATE_FM", "R", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("108", "SD PRE-INIT START", "sdPreInitStart", "DATE_FM", "R", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("109", "SD INIT START", "sdInitStart", "DATE_FM", "R", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("110", "SD POST-INIT START", "sdPostInitStart", "DATE_FM", "R", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("111", "SD INIT END", "sdInitEnd", "DATE_FM", "R", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("115", "SPECIAL JOB STARTED", "specialJobStarted", "DATE_FM", "R", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("116", "SPECIAL JOB ENDED", "specialJobEnded", "DATE_FM", "R", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("117", "SPECIAL JOB2 DONE", "specialJob2Done", "SET_OF_CODES", "R", "18", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("120", "MAY I INCLUDE YOUR FILE SIZES?", "mayIIncludeYourFileSizes", "SET_OF_CODES", "S", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("121", "DOCUMENTATION QUALITY", "documentationQuality", "SET_OF_CODES", "S", "2", "", List.of("0:NONE INCLUDED", "1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("122", "INSTALLATION GUIDE", "installationGuide", "SET_OF_CODES", "S", "3", "", List.of("1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("123", "RELEASE NOTES", "releaseNotes", "SET_OF_CODES", "S", "4", "", List.of("1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("124", "INITIALIZATION SATISFACTION", "initializationSatisfaction", "SET_OF_CODES", "S", "5", "", List.of("1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("125", "USER SATISFACTION", "userSatisfaction", "SET_OF_CODES", "S", "6", "", List.of("1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("126", "OVERALL SATISFACTION", "overallSatisfaction", "SET_OF_CODES", "S", "7", "", List.of("1:POOR", "2:FAIR", "3:GOOD", "4:VERY GOOD", "5:EXCELLENT"), true));
    list.add(new FileManDD.FieldSpec("150", "USER COMMENTS/SUGGESTIONS", "userCommentsSuggestions", "WORD_PROCESSING", "UC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_48_0(list);
    return new FileManDD.FileSchema("48", "MAS RELEASE NOTES", "^DG(48,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(45) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      String admissionDate,
      Double facility,
      String feeBasis,
      String suffix,
      String status,
      String closedOutBy,
      String firstClosedOutAt,
      String closeOutFile,
      String meansTestIndicator,
      String typeOfRecord,
      String correspondingPtfRecord,
      String censusDate,
      String initialDateOfService,
      Double number,
      String sourceOfAdmission,
      String admittingEligibility,
      String transferingFacility,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "45",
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
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
      if (admissionDate != null && !admissionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, admissionDate);
      if (facility != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(facility));
      if (feeBasis != null && !feeBasis.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, feeBasis);
      if (suffix != null && !suffix.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, suffix);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, status);
      if (closedOutBy != null && !closedOutBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, closedOutBy);
      if (firstClosedOutAt != null && !firstClosedOutAt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, firstClosedOutAt);
      if (closeOutFile != null && !closeOutFile.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, closeOutFile);
      if (meansTestIndicator != null && !meansTestIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, meansTestIndicator);
      if (typeOfRecord != null && !typeOfRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, typeOfRecord);
      if (correspondingPtfRecord != null && !correspondingPtfRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, correspondingPtfRecord);
      if (censusDate != null && !censusDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, censusDate);
      if (initialDateOfService != null && !initialDateOfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, initialDateOfService);
      if (sourceOfAdmission != null && !sourceOfAdmission.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(1, sourceOfAdmission);
      if (admittingEligibility != null && !admittingEligibility.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(8, admittingEligibility);
      if (transferingFacility != null && !transferingFacility.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(2, transferingFacility);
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
      return new State(id, "DGCR", 165, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgcr-165-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgcr-165-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgcr-165-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGCR165Entity(EventSourcedEntityContext context) {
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

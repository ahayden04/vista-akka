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
 *   Prefix: IBY2 | Name: IB V1.5 PATCH 6 | ^DIC(9.4) IEN: 278 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 405 total ^DD fields) | Primary File: #399 (^DGCR(399,)
 *   Mapped RPCs: 0 | MUMPS Routines: 9
 */
@Component(id = "vista-iby2-278")
public class IBY2278Entity extends EventSourcedEntity<IBY2278Entity.State, IBY2278Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("36:^DIC(36,", "399:^DGCR(399,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "399";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 405;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("36", buildSchema_36());
    map.put("399", buildSchema_399());
    return Map.copyOf(map);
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(399) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String billNumber,
      String patientName,
      String eventDate,
      String locationOfCare,
      String billClassification,
      String timeframeOfBill,
      String rateType,
      String ptfEntryNumber,
      String procedureCodingMethod,
      String whoSResponsibleForBill,
      String status,
      String statusDate,
      String billCopiedFrom,
      String nonVaDischargeDate,
      String primaryBill,
      String scAtTimeOfCare,
      String formType,
      String auto,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "399",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (billNumber != null && !billNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, billNumber);
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patientName);
      if (eventDate != null && !eventDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, eventDate);
      if (locationOfCare != null && !locationOfCare.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, locationOfCare);
      if (billClassification != null && !billClassification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, billClassification);
      if (timeframeOfBill != null && !timeframeOfBill.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, timeframeOfBill);
      if (rateType != null && !rateType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, rateType);
      if (ptfEntryNumber != null && !ptfEntryNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, ptfEntryNumber);
      if (procedureCodingMethod != null && !procedureCodingMethod.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, procedureCodingMethod);
      if (whoSResponsibleForBill != null && !whoSResponsibleForBill.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, whoSResponsibleForBill);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, status);
      if (statusDate != null && !statusDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, statusDate);
      if (billCopiedFrom != null && !billCopiedFrom.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, billCopiedFrom);
      if (nonVaDischargeDate != null && !nonVaDischargeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, nonVaDischargeDate);
      if (primaryBill != null && !primaryBill.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, primaryBill);
      if (scAtTimeOfCare != null && !scAtTimeOfCare.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, scAtTimeOfCare);
      if (formType != null && !formType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, formType);
      if (auto != null && !auto.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, auto);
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
      return new State(id, "IBY2", 278, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("iby2-278-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("iby2-278-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("iby2-278-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBY2278Entity(EventSourcedEntityContext context) {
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

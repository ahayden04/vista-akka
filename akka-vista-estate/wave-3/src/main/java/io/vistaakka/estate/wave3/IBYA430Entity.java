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
 *   Prefix: IBYA | Name: IBYA - PATCH IB*2*28 | ^DIC(9.4) IEN: 430 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 173 total ^DD fields) | Primary File: #355.3 (^IBA(355.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 8
 */
@Component(id = "vista-ibya-430")
public class IBYA430Entity extends EventSourcedEntity<IBYA430Entity.State, IBYA430Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("355.3:^IBA(355.3,", "36:^DIC(36,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "355.3";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 173;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("355.3", buildSchema_355_3());
    map.put("36", buildSchema_36());
    return Map.copyOf(map);
  }

  private static void addFields_355_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IS THIS A GROUP POLICY?", "isThisAGroupPolicy", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "*GROUP NAME", "groupName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "*GROUP NUMBER", "groupNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "IS UTILIZATION REVIEW REQUIRED", "isUtilizationReviewRequired", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "IS PRE-CERTIFICATION REQUIRED?", "isPreCertificationRequired", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "EXCLUDE PRE-EXISTING CONDITION", "excludePreExistingCondition", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "BENEFITS ASSIGNABLE?", "benefitsAssignable", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "TYPE OF PLAN", "typeOfPlan", "POINTER", "0", "9", "355.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "INDIVIDUAL POLICY PATIENT", "individualPolicyPatient", "POINTER", "0", "10", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INACTIVE", "inactive", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "AMBULATORY CARE CERTIFICATION", "ambulatoryCareCertification", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "PLAN FILING TIME FRAME", "planFilingTimeFrame", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PLAN CATEGORY", "planCategory", "SET_OF_CODES", "0", "14", "", List.of("A:MEDICARE PART A", "B:MEDICARE PART B", "C:MEDICARE OTHER"), false));
    list.add(new FileManDD.FieldSpec(".15", "ELECTRONIC PLAN TYPE", "electronicPlanType", "SET_OF_CODES", "0", "15", "", List.of("16:HMO MEDICARE", "MX:MEDICARE A or B", "TV:TITLE V", "MC:MEDICAID", "BL:BC/BS", "CH:TRICARE", "15:INDEMNITY", "CI:COMMERCIAL", "HM:HMO", "DS:DISABILITY", "12:PPO", "13:POS"), false));
    list.add(new FileManDD.FieldSpec(".16", "PLAN STANDARD FTF", "planStandardFtf", "POINTER", "0", "16", "355.13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PLAN STANDARD FTF VALUE", "planStandardFtfValue", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST VERIFIED", "dateLastVerified", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "VERIFIED BY", "verifiedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "DATE LAST MATCHED", "dateLastMatched", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "LAST MATCHED BY", "lastMatchedBy", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "GROUP NAME", "groupName2", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "GROUP NUMBER", "groupNumber2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "DELETE REASON", "deleteReason", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "PLAN ID", "planId", "POINTER", "6", "1", "366.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "BANKING IDENTIFICATION NUMBER", "bankingIdentificationNumber", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "PROCESSOR CONTROL NUMBER (PCN)", "processorControlNumberPcn", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMMENTS", "comments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_355_3_0(list);
    return new FileManDD.FileSchema("355.3", "GROUP INSURANCE PLAN", "^IBA(355.3,", List.copyOf(list));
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(355.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String insuranceCompany,
      String isThisAGroupPolicy,
      String groupName,
      String groupNumber,
      String isUtilizationReviewRequired,
      String isPreCertificationRequired,
      String excludePreExistingCondition,
      String benefitsAssignable,
      String typeOfPlan,
      String individualPolicyPatient,
      String inactive,
      String ambulatoryCareCertification,
      String planFilingTimeFrame,
      String planCategory,
      String electronicPlanType,
      String planStandardFtf,
      Double planStandardFtfValue,
      String dateEntered,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "355.3",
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
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (insuranceCompany != null && !insuranceCompany.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, insuranceCompany);
      if (isThisAGroupPolicy != null && !isThisAGroupPolicy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, isThisAGroupPolicy);
      if (groupName != null && !groupName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, groupName);
      if (groupNumber != null && !groupNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, groupNumber);
      if (isUtilizationReviewRequired != null && !isUtilizationReviewRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, isUtilizationReviewRequired);
      if (isPreCertificationRequired != null && !isPreCertificationRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, isPreCertificationRequired);
      if (excludePreExistingCondition != null && !excludePreExistingCondition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, excludePreExistingCondition);
      if (benefitsAssignable != null && !benefitsAssignable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, benefitsAssignable);
      if (typeOfPlan != null && !typeOfPlan.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, typeOfPlan);
      if (individualPolicyPatient != null && !individualPolicyPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, individualPolicyPatient);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, inactive);
      if (ambulatoryCareCertification != null && !ambulatoryCareCertification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, ambulatoryCareCertification);
      if (planFilingTimeFrame != null && !planFilingTimeFrame.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, planFilingTimeFrame);
      if (planCategory != null && !planCategory.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, planCategory);
      if (electronicPlanType != null && !electronicPlanType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, electronicPlanType);
      if (planStandardFtf != null && !planStandardFtf.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, planStandardFtf);
      if (planStandardFtfValue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(planStandardFtfValue));
      if (dateEntered != null && !dateEntered.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, dateEntered);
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
      return new State(id, "IBYA", 430, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibya-430-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibya-430-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibya-430-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBYA430Entity(EventSourcedEntityContext context) {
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

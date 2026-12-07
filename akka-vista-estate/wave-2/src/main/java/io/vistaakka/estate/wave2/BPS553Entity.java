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
 *   Prefix: BPS | Name: E CLAIMS MGMT ENGINE | ^DIC(9.4) IEN: 553 | Wave: 2
 *   Owned FileMan Files: 44 (44 with live ^DD schemas, 787 total ^DD fields) | Primary File: #9002313.93 (^BPSF(9002313.93,)
 *   Mapped RPCs: 4 | MUMPS Routines: 220
 */
@Component(id = "vista-bps-553")
public class BPS553Entity extends EventSourcedEntity<BPS553Entity.State, BPS553Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("9002313.02:^BPSC(", "9002313.03:^BPSR(", "9002313.12:^BPS(9002313.12,", "9002313.15:^BPS(9002313.15,", "9002313.19:^BPS(9002313.19,", "9002313.2:^BPS(9002313.2,", "9002313.21:^BPS(9002313.21,", "9002313.22:^BPS(9002313.22,", "9002313.23:^BPS(9002313.23,", "9002313.24:^BPS(9002313.24,", "9002313.25:^BPS(9002313.25,", "9002313.26:^BPS(9002313.26,", "9002313.27:^BPS(9002313.27,", "9002313.28:^BPS(9002313.28,", "9002313.29:^BPS(9002313.29,", "9002313.31:^BPS(9002313.31,");
  public static final List<String> MAPPED_RPCS = List.of("BPS TAS CLAIM DATA EXTRACT", "BPS TAS TXN IENS NEW", "BPS TAS CLAIM WRITE BACK", "BPS TAS DATABASE RESET");
  public static final String PRIMARY_FILE_NUM = "9002313.93";
  public static final int DD_FILES_TYPED = 44;
  public static final int DD_FIELDS_TYPED = 787;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("9002313.02", buildSchema_9002313_02());
    map.put("9002313.03", buildSchema_9002313_03());
    map.put("9002313.12", buildSchema_9002313_12());
    map.put("9002313.15", buildSchema_9002313_15());
    map.put("9002313.19", buildSchema_9002313_19());
    map.put("9002313.2", buildSchema_9002313_2());
    map.put("9002313.21", buildSchema_9002313_21());
    map.put("9002313.22", buildSchema_9002313_22());
    map.put("9002313.23", buildSchema_9002313_23());
    map.put("9002313.24", buildSchema_9002313_24());
    map.put("9002313.25", buildSchema_9002313_25());
    map.put("9002313.26", buildSchema_9002313_26());
    map.put("9002313.27", buildSchema_9002313_27());
    map.put("9002313.28", buildSchema_9002313_28());
    map.put("9002313.29", buildSchema_9002313_29());
    map.put("9002313.31", buildSchema_9002313_31());
    map.put("9002313.32", buildSchema_9002313_32());
    map.put("9002313.34", buildSchema_9002313_34());
    map.put("9002313.35", buildSchema_9002313_35());
    map.put("9002313.36", buildSchema_9002313_36());
    map.put("9002313.37", buildSchema_9002313_37());
    map.put("9002313.38", buildSchema_9002313_38());
    map.put("9002313.39", buildSchema_9002313_39());
    map.put("9002313.4", buildSchema_9002313_4());
    map.put("9002313.41", buildSchema_9002313_41());
    map.put("9002313.42", buildSchema_9002313_42());
    map.put("9002313.43", buildSchema_9002313_43());
    map.put("9002313.44", buildSchema_9002313_44());
    map.put("9002313.45", buildSchema_9002313_45());
    map.put("9002313.511", buildSchema_9002313_511());
    map.put("9002313.56", buildSchema_9002313_56());
    map.put("9002313.57", buildSchema_9002313_57());
    map.put("9002313.58", buildSchema_9002313_58());
    map.put("9002313.59", buildSchema_9002313_59());
    map.put("9002313.77", buildSchema_9002313_77());
    map.put("9002313.78", buildSchema_9002313_78());
    map.put("9002313.83", buildSchema_9002313_83());
    map.put("9002313.89", buildSchema_9002313_89());
    map.put("9002313.9", buildSchema_9002313_9());
    map.put("9002313.91", buildSchema_9002313_91());
    map.put("9002313.92", buildSchema_9002313_92());
    map.put("9002313.93", buildSchema_9002313_93());
    map.put("9002313.94", buildSchema_9002313_94());
    map.put("9002313.99", buildSchema_9002313_99());
    return Map.copyOf(map);
  }

  private static void addFields_9002313_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLAIM ID", "claimId", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "ELECTRONIC PAYER", "electronicPayer", "POINTER", "0", "2", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMIT FLAG", "transmitFlag", "SET_OF_CODES", "0", "4", "", List.of("1:YES (BATCH FILE)", "0:NO", "2:YES (POINT OF SALE)"), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMITTED ON", "transmittedOn", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CREATED ON", "createdOn", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "AUTO REVERSE FLAG", "autoReverseFlag", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:UNRELEASED CLAIM", "2:INPATIENT CLAIM"), false));
    list.add(new FileManDD.FieldSpec(".08", "TRANSACTION", "transaction", "POINTER", "0", "8", "9002313.59", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PATIENT NAME", "patientName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "GROUP INSURANCE PLAN", "groupInsurancePlan", "POINTER", "1", "4", "355.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "IIN NUMBER", "iinNumber", "STRING", "100", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "VERSION/RELEASE NUMBER", "versionReleaseNumber", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TRANSACTION CODE", "transactionCode", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "PROCESSOR CONTROL NUMBER", "processorControlNumber", "STRING", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "TRANSACTION COUNT", "transactionCount", "STRING", "100", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SOFTWARE VENDOR/CERT ID", "softwareVendorCertId", "STRING", "100", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "MEDICAID SUBROGATION ICN/TCN", "medicaidSubrogationIcnTcn", "STRING", "110", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "MEDICAID ID NUMBER", "medicaidIdNumber", "STRING", "110", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "MEDICAID AGENCY NUMBER", "medicaidAgencyNumber", "STRING", "110", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "SERVICE PROVIDER ID", "serviceProviderId", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "SERV PROVIDER ID QUALIFIER", "servProviderIdQualifier", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "GROUP ID", "groupId", "STRING", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "CARDHOLDER ID", "cardholderId", "STRING", "300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "PERSON CODE", "personCode", "STRING", "300", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "DATE OF BIRTH", "dateOfBirth", "STRING", "300", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "PATIENT GENDER CODE", "patientGenderCode", "SET_OF_CODES", "300", "5", "", List.of("C50:NOT SPECIFIED", "C51:MALE", "C52:FEMALE", "C53:NON-BINARY"), false));
    list.add(new FileManDD.FieldSpec("306", "PATIENT RELATIONSHIP CODE", "patientRelationshipCode", "STRING", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "PLACE OF SERVICE", "placeOfService", "STRING", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "ELIGIBILITY CLARIFICATION CODE", "eligibilityClarificationCode", "STRING", "300", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "PATIENT FIRST NAME", "patientFirstName", "STRING", "300", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "PATIENT LAST NAME", "patientLastName", "STRING", "300", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "CARDHOLDER FIRST NAME", "cardholderFirstName", "STRING", "300", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313", "CARDHOLDER LAST NAME", "cardholderLastName", "STRING", "300", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314", "HOME PLAN", "homePlan", "STRING", "300", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("322", "PATIENT STREET ADDRESS", "patientStreetAddress", "STRING", "321", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("323", "PATIENT CITY ADDRESS", "patientCityAddress", "STRING", "321", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("324", "PATIENT STATE/PROVINCE ADDRESS", "patientStateProvinceAddress", "STRING", "321", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("325", "PATIENT ZIP/POSTAL ZONE", "patientZipPostalZone", "STRING", "321", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("326", "PATIENT TELEPHONE NUMBER", "patientTelephoneNumber", "STRING", "321", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("331", "PATIENT ID QUALIFIER", "patientIdQualifier", "STRING", "330", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("332", "PATIENT ID", "patientId", "STRING", "330", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("333", "EMPLOYER ID", "employerId", "STRING", "330", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("334", "SMOKER/NONSMOKER", "smokerNonsmoker", "STRING", "330", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("335", "PREGNANCY INDICATOR", "pregnancyIndicator", "STRING", "330", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("336", "FACILITY ID", "facilityId", "STRING", "330", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("350", "PATIENT E-MAIL ADDRESS", "patientEMailAddress", "STRING", "340", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("356", "OTHER PAYER CARDHOLDER ID", "otherPayerCardholderId", "STRING", "350", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "MEDIGAP ID", "medigapId", "STRING", "350", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "MEDICAID INDICATOR", "medicaidIndicator", "STRING", "350", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("361", "PROVIDER ACCEPT ASSGNMT INDCTR", "providerAcceptAssgnmtIndctr", "STRING", "360", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("384", "PATIENT RESIDENCE", "patientResidence", "STRING", "380", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "TRANSACTIONS", "transactions", "MULTIPLE", "400", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "DATE OF SERVICE", "dateOfService", "STRING", "401", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("524", "PLAN ID", "planId", "STRING", "520", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("618", "PATIENT ID COUNT", "patientIdCount", "NUMBER", "610", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "CLOSED", "closed", "SET_OF_CODES", "900", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("902", "DATE CLOSED", "dateClosed", "DATE_FM", "900", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "CLOSED BY", "closedBy", "POINTER", "900", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "CLOSED REASON", "closedReason", "POINTER", "900", "4", "356.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "DROP TO PAPER", "dropToPaper", "SET_OF_CODES", "900", "5", "", List.of("D:DROP TO PAPER", "N:NON-BILLABLE"), false));
    list.add(new FileManDD.FieldSpec("906", "DATE REOPENED", "dateReopened", "DATE_FM", "900", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "REOPENED BY", "reopenedBy", "POINTER", "900", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("908", "REOPENED COMMENT", "reopenedComment", "STRING", "900", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("990", "OTHER PAYER BIN NUMBER", "otherPayerBinNumber", "STRING", "980", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991", "OTHER PAYER PROC CONTROL NUM", "otherPayerProcControlNum", "STRING", "990", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("992", "OTHER PAYER GROUP ID", "otherPayerGroupId", "STRING", "990", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("997", "CMS PART D DEFND QLFD FACILITY", "cmsPartDDefndQlfdFacility", "STRING", "990", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1022", "PATIENT ID STATE/PROVINCE", "patientIdStateProvince", "STRING", "A20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1043", "PATIENT COUNTRY CODE", "patientCountryCode", "STRING", "A40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1045", "VETERINARY USE INDICATOR", "veterinaryUseIndicator", "STRING", "A40", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "PATIENT STREET ADDRESS LINE 1", "patientStreetAddressLine1", "STRING", "B00", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "PATIENT STREET ADDRESS LINE 2", "patientStreetAddressLine2", "STRING", "B00", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2038", "PATIENT ID ASSOC COUNTRY CODE", "patientIdAssocCountryCode", "STRING", "B30", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2306", "SPECIES", "species", "STRING", "E00", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2309", "PATIENT MIDDLE NAME", "patientMiddleName", "STRING", "E00", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2310", "PATIENT NAME PREFIX", "patientNamePrefix", "STRING", "E00", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2311", "PATIENT NAME SUFFIX", "patientNameSuffix", "STRING", "E10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999", "RAW DATA SENT", "rawDataSent", "WORD_PROCESSING", "M", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(77);
    addFields_9002313_02_0(list);
    return new FileManDD.FileSchema("9002313.02", "BPS CLAIMS", "^BPSC(", List.copyOf(list));
  }

  private static void addFields_9002313_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BPS CLAIM", "bpsClaim", "POINTER", "0", "1", "9002313.02", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE RESPONSE RECEIVED", "dateResponseReceived", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "VERSION/RELEASE NUMBER", "versionReleaseNumber", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TRANSACTION CODE", "transactionCode", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "TRANSACTION COUNT", "transactionCount", "NUMBER", "100", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "MEDICAID ID NUMBER", "medicaidIdNumber", "STRING", "100", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "MEDICAID AGENCY NUMBER", "medicaidAgencyNumber", "STRING", "100", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "SERVICE PROVIDER ID", "serviceProviderId", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "SERV PROVIDER ID QUALIFIER", "servProviderIdQualifier", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "GROUP ID", "groupId", "STRING", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "CARDHOLDER ID", "cardholderId", "STRING", "300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "DATE OF BIRTH", "dateOfBirth", "STRING", "300", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "PATIENT FIRST NAME", "patientFirstName", "STRING", "300", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "PATIENT LAST NAME", "patientLastName", "STRING", "310", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "DATE OF SERVICE", "dateOfService", "STRING", "400", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "HEADER RESPONSE STATUS", "headerResponseStatus", "SET_OF_CODES", "500", "1", "", List.of("A:ACCEPTED", "R:REJECTED"), false));
    list.add(new FileManDD.FieldSpec("504", "MESSAGE", "message", "STRING", "504", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("524", "PLAN ID", "planId", "STRING", "500", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("545", "NETWORK REIMBURSEMENT ID", "networkReimbursementId", "STRING", "540", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("568", "PAYER/HEALTH PLAN ID QUALIFIER", "payerHealthPlanIdQualifier", "SET_OF_CODES", "560", "8", "", List.of("01:STANDARD UNIQUE HEALTH PLAN ID", "02:HIN", "03:BIN", "04:NAIC", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec("569", "PAYER/HEALTH PLAN ID", "payerHealthPlanId", "STRING", "560", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "RESPONSES", "responses", "MULTIPLE", "1000", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999", "RAW DATA RECEIVED", "rawDataReceived", "WORD_PROCESSING", "M", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_9002313_03_0(list);
    return new FileManDD.FileSchema("9002313.03", "BPS RESPONSES", "^BPSR(", List.copyOf(list));
  }

  private static void addFields_9002313_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOG NAME", "logName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LOG ENTRY", "logEntry", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_12_0(list);
    return new FileManDD.FileSchema("9002313.12", "BPS LOG", "^BPS(9002313.12,", List.copyOf(list));
  }

  private static void addFields_9002313_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAYER PLAN", "payerPlan", "POINTER", "0", "1", "355.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RETRY COUNT", "retryCount", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "IGNORE ASLEEP", "ignoreAsleep", "SET_OF_CODES", "0", "3", "", List.of("0:DON'T IGNORE", "1:IGNORE"), false));
    list.add(new FileManDD.FieldSpec(".04", "PROBER CLAIM", "proberClaim", "POINTER", "0", "4", "9002313.59", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RETRY TIME", "retryTime", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_9002313_15_0(list);
    return new FileManDD.FileSchema("9002313.15", "BPS ASLEEP PAYERS", "^BPS(9002313.15,", List.copyOf(list));
  }

  private static void addFields_9002313_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_9002313_19_0(list);
    return new FileManDD.FileSchema("9002313.19", "BPS NCPDP PATIENT RELATIONSHIP CODE", "^BPS(9002313.19,", List.copyOf(list));
  }

  private static void addFields_9002313_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NCPDP VERSION", "ncpdpVersion", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_2_0(list);
    return new FileManDD.FileSchema("9002313.2", "BPS NCPDP OTHER PAYER AMT PAID QUAL", "^BPS(9002313.2,", List.copyOf(list));
  }

  private static void addFields_9002313_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_21_0(list);
    return new FileManDD.FileSchema("9002313.21", "BPS NCPDP PROFESSIONAL SERVICE CODE", "^BPS(9002313.21,", List.copyOf(list));
  }

  private static void addFields_9002313_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_22_0(list);
    return new FileManDD.FileSchema("9002313.22", "BPS NCPDP RESULT OF SERVICE CODE", "^BPS(9002313.22,", List.copyOf(list));
  }

  private static void addFields_9002313_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_23_0(list);
    return new FileManDD.FileSchema("9002313.23", "BPS NCPDP REASON FOR SERVICE CODE", "^BPS(9002313.23,", List.copyOf(list));
  }

  private static void addFields_9002313_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_24_0(list);
    return new FileManDD.FileSchema("9002313.24", "BPS NCPDP DAW CODE", "^BPS(9002313.24,", List.copyOf(list));
  }

  private static void addFields_9002313_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_25_0(list);
    return new FileManDD.FileSchema("9002313.25", "BPS NCPDP CLARIFICATION CODES", "^BPS(9002313.25,", List.copyOf(list));
  }

  private static void addFields_9002313_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_9002313_26_0(list);
    return new FileManDD.FileSchema("9002313.26", "BPS NCPDP PRIOR AUTHORIZATION TYPE CODE", "^BPS(9002313.26,", List.copyOf(list));
  }

  private static void addFields_9002313_27_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_27() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_27_0(list);
    return new FileManDD.FileSchema("9002313.27", "BPS NCPDP PATIENT RESIDENCE CODE", "^BPS(9002313.27,", List.copyOf(list));
  }

  private static void addFields_9002313_28_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_28() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_9002313_28_0(list);
    return new FileManDD.FileSchema("9002313.28", "BPS NCPDP PHARMACY SERVICE TYPE", "^BPS(9002313.28,", List.copyOf(list));
  }

  private static void addFields_9002313_29_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_29() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_9002313_29_0(list);
    return new FileManDD.FileSchema("9002313.29", "BPS NCPDP DELAY REASON CODE", "^BPS(9002313.29,", List.copyOf(list));
  }

  private static void addFields_9002313_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CLAIM", "claim", "POINTER", "0", "3", "9002313.02", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BILLING PAYER SHEET", "billingPayerSheet", "POINTER", "0", "4", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "REVERSAL PAYER SHEET", "reversalPayerSheet", "POINTER", "0", "5", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAX CLAIMS PER TRANSMISSION", "maxClaimsPerTransmission", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COB INDICATOR", "cobIndicator", "SET_OF_CODES", "0", "7", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec(".08", "ELIGIBILITY PAYER SHEET", "eligibilityPayerSheet", "POINTER", "0", "8", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NCPDP FIELD #", "ncpdpField", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RX IN POSITION #", "rxInPosition", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "PATIENT IEN", "patientIen", "POINTER", "4", "2", "2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_9002313_31_0(list);
    return new FileManDD.FileSchema("9002313.31", "BPS CERTIFICATION", "^BPS(9002313.31,", List.copyOf(list));
  }

  private static void addFields_9002313_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("R:REVERSAL", "RS:RESUBMIT WITH REVERSAL", "S:SUBMIT", "E:ELIGIBILITY"), false));
    list.add(new FileManDD.FieldSpec(".03", "SUBMISSION RESPONSE", "submissionResponse", "SET_OF_CODES", "0", "3", "", List.of("D:DUPLICATE OF PAID", "P:PAID", "Q:DUPLICATE OF CAPTURED", "R:REJECTED", "S:DUPLICATE OF APPROVED", "T:STRANDED"), false));
    list.add(new FileManDD.FieldSpec(".04", "TOTAL AMOUNT PAID", "totalAmountPaid", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "REVERSAL RESPONSE", "reversalResponse", "SET_OF_CODES", "0", "5", "", List.of("A:ACCEPTED", "D:DUPLICATE", "R:REJECTED", "S:STRANDED"), false));
    list.add(new FileManDD.FieldSpec(".06", "AMOUNT OF COPAY", "amountOfCopay", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DELAY", "delay", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ELIGIBILITY RESPONSE", "eligibilityResponse", "SET_OF_CODES", "0", "8", "", List.of("A:ACCEPTED", "R:REJECTED", "S:STRANDED"), false));
    list.add(new FileManDD.FieldSpec(".09", "NEXT AVAILABLE FILL DATE", "nextAvailableFillDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ADJUDICATED PROGRAM TYPE", "adjudicatedProgramType", "SET_OF_CODES", "0", "10", "", List.of("1:MEDICAID", "2:MEDICARE", "3:COMMERCIAL", "4:WORKERS COMPENSATION", "5:DISCOUNT PROGRAM", "6:COUPON REIMBURSEMENT", "7:VOUCHER", "8:MILITARY/VA", "9:UNKNOWN", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".11", "QUAN LIMIT PER SPC TIME PERIOD", "quanLimitPerSpcTimePeriod", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "QUANTITY LIMIT TIME PERIOD", "quantityLimitTimePeriod", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DAYS SUP LIM PER SPC TM PERIOD", "daysSupLimPerSpcTmPeriod", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DAYS SUPPLY LIMIT TIME PERIOD", "daysSupplyLimitTimePeriod", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "INGREDIENT COST PAID", "ingredientCostPaid", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DISPENSING FEE PAID", "dispensingFeePaid", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "REMAINING DEDUCTIBLE AMOUNT", "remainingDeductibleAmount", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "AMT APPLIED TO PERIODIC DEDUCT", "amtAppliedToPeriodicDeduct", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REJECT CODES", "rejectCodes", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PERCENTAGE TAX BASIS PAID", "percentageTaxBasisPaid", "SET_OF_CODES", "2", "1", "", List.of("01:GROSS AMOUNT DUE", "02:INGREDIENT COST", "03:INGREDIENT COST + DISPENSING FEE", "04:PROFESSIONAL SERVICE FEE"), false));
    list.add(new FileManDD.FieldSpec("2.02", "OTHER AMOUNT PAID QUALIFIER", "otherAmountPaidQualifier", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "PAYER/HEALTH PLAN ID QUALIFIER", "payerHealthPlanIdQualifier", "SET_OF_CODES", "2", "3", "", List.of("01:STANDARD UNIQUE HEALTH PLAN ID", "02:HIN", "03:BIN", "04:NAIC", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec("2.04", "HELP DESK TELEPHONE NUMBER EXT", "helpDeskTelephoneNumberExt", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "PRO SERVICE FEE CONT/REIM AMT", "proServiceFeeContReimAmt", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "OTHER PAYER HELPDESK PHONE EXT", "otherPayerHelpdeskPhoneExt", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "RESPONSE INTERMED AUTH TYPE ID", "responseIntermedAuthTypeId", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "RESPONSE INTERMEDIARY AUTH ID", "responseIntermediaryAuthId", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "RECONCILIATION ID", "reconciliationId", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PATIENT PAY AMOUNT", "patientPayAmount", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "REASON FOR SERVICE CODE", "reasonForServiceCode", "POINTER", "2", "11", "9002313.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "INTERMEDIARY MESSAGE", "intermediaryMessage", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "MAXIMUM AGE QUALIFIER", "maximumAgeQualifier", "SET_OF_CODES", "4", "1", "", List.of("D:DAYS (24-hr periods)", "Y:YEARS (12-month periods)"), false));
    list.add(new FileManDD.FieldSpec("4.02", "MAXIMUM AGE", "maximumAge", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "MAXIMUM AMOUNT", "maximumAmount", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "MAXIMUM AMOUNT QUALIFIER", "maximumAmountQualifier", "SET_OF_CODES", "4", "4", "", List.of("DL:DOLLAR AMOUNT", "DS:DAYS SUPPLY", "FL:FILLS", "QY:QUANTITY"), false));
    list.add(new FileManDD.FieldSpec("4.05", "MAXIMUM AMOUNT TIME PERIOD", "maximumAmountTimePeriod", "SET_OF_CODES", "4", "5", "", List.of("CM:CALENDAR MONTH", "CQ:CALENDAR QUARTER", "CY:CALENDAR YEAR", "DY:DAYS", "LT:LIFETIME", "PD:PER DISPENSING", "SP:SPECIFIC DATE RANGE"), false));
    list.add(new FileManDD.FieldSpec("4.06", "MAX AMT TIME PERIOD START DATE", "maxAmtTimePeriodStartDate", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "MAX AMT TIME PERIOD END DATE", "maxAmtTimePeriodEndDate", "DATE_FM", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "MAX AMT TIME PERIOD UNITS", "maxAmtTimePeriodUnits", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "MINIMUM AGE QUALIFIER", "minimumAgeQualifier", "SET_OF_CODES", "4", "9", "", List.of("D:DAYS", "Y:YEARS"), false));
    list.add(new FileManDD.FieldSpec("4.1", "MINIMUM AGE", "minimumAge", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "OTHER PAYER PROGRAM TYPE", "otherPayerProgramType", "POINTER", "4", "11", "9002313.38", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.12", "PATIENT PAY COMPONENT AMOUNT", "patientPayComponentAmount", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.13", "PATIENT PAY COMPONENT COUNT", "patientPayComponentCount", "NUMBER", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.14", "PATIENT PAY COMPONENT QUAL", "patientPayComponentQual", "POINTER", "4", "14", "9002313.37", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.15", "MINIMUM AMOUNT", "minimumAmount", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.16", "MINIMUM AMOUNT QUALIFIER", "minimumAmountQualifier", "SET_OF_CODES", "4", "16", "", List.of("MDL:MIN DOLLAR AMT", "MDS:MIN DAY SUPPLY", "MFL:MIN FILLS", "MQY:MIN QTY"), false));
    list.add(new FileManDD.FieldSpec("4.17", "OTHER PAYER NAME", "otherPayerName", "STRING", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.18", "REMAINING AMOUNT", "remainingAmount", "NUMBER", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.19", "REMAINING AMOUNT QUALIFIER", "remainingAmountQualifier", "SET_OF_CODES", "4", "19", "", List.of("RFL:REMAINING FILLS", "RQY:REMAINING QTY", "RDS:REMAINING DAYS SUPPLY"), false));
    list.add(new FileManDD.FieldSpec("4.2", "OTHER PAYER RELATIONSHIP TYPE", "otherPayerRelationshipType", "SET_OF_CODES", "4", "20", "", List.of("CP:COB COVERAGE PRIOR TO RESPONDING PAYER", "CS:COB COVERAGE SUBSEQUENT TO RESPONDING PAYER", "MX:MUTUALLY EXCLUSIVE BENEFITS", "CC:CHANGE IN COVERAGE", "RP:RESPONDING PAYER", "CE:CENTRALIZED ELIGIBILITY"), false));
    list.add(new FileManDD.FieldSpec("5.01", "INVALID PROVIDER DATA SOURCE", "invalidProviderDataSource", "POINTER", "5", "1", "9002313.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "FORMULARY ALTERNATIVE EFF DATE", "formularyAlternativeEffDate", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "DUR/DUE CO-AGENT DESCRIPTION", "durDueCoAgentDescription", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "UNIT OF PRIOR DISPENSED QTY", "unitOfPriorDispensedQty", "SET_OF_CODES", "5", "4", "", List.of("EA:Each", "GM:Grams", "ML:Milliliters"), false));
    list.add(new FileManDD.FieldSpec("5.05", "OTHER PHARMACY ID QUALIFIER", "otherPharmacyIdQualifier", "POINTER", "5", "5", "9002313.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.06", "OTHER PHARMACY NAME", "otherPharmacyName", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.07", "OTHER PHARMACY TELEPHONE", "otherPharmacyTelephone", "NUMBER", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.08", "OTHER PRESCRIBER LAST NAME", "otherPrescriberLastName", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.09", "OTHER PRESCRIBER ID QUALIFIER", "otherPrescriberIdQualifier", "POINTER", "5", "9", "9002313.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "OTHER PRESCRIBER ID", "otherPrescriberId", "STRING", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.11", "OTHER PRESCRIBER PHONE NUMBER", "otherPrescriberPhoneNumber", "NUMBER", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.12", "DUR/DUE COMPOUND PRODUCT ID", "durDueCompoundProductId", "STRING", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.13", "DUR/DUE CMPND PRDUCT ID QUALIF", "durDueCmpndPrductIdQualif", "POINTER", "5", "13", "9002313.39", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.14", "DUR/DUE MAXIMUM DAILY DOSE QTY", "durDueMaximumDailyDoseQty", "NUMBER", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.15", "DUR/DUE MAX DAILY DOSE - UNIT", "durDueMaxDailyDoseUnit", "SET_OF_CODES", "5", "15", "", List.of("MME:Morphine Milligram Equivalent(s) (MME)", "GM:Gram(s)", "EA:Each(es)", "MG:Milligram(s)", "UN:Unit(s)", "ML:Milliliter(s)", "INH:Inhalation(s)", "DRP:Drop(s)"), false));
    list.add(new FileManDD.FieldSpec("5.16", "DUR/DUE MINIMUM DAILY DOSE QTY", "durDueMinimumDailyDoseQty", "NUMBER", "5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.17", "DUR/DUE MIN DAILY DOSE - UNIT", "durDueMinDailyDoseUnit", "SET_OF_CODES", "5", "17", "", List.of("MME:Morphine Milligram Equivalent(s) (MME)", "GM:Gram(s)", "EA:Each(es)", "MG:Milligram(s)", "UN:Unit(s)", "ML:Milliliter(s)", "INH:Inhalation(s)", "DRP:Drop(s)"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(68);
    addFields_9002313_32_0(list);
    return new FileManDD.FileSchema("9002313.32", "BPS PAYER RESPONSE OVERRIDES", "^BPS(9002313.32,", List.copyOf(list));
  }

  private static void addFields_9002313_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_34_0(list);
    return new FileManDD.FileSchema("9002313.34", "BPS NCPDP PRESCRIBER PLACE OF SERVICE", "^BPS(9002313.34,", List.copyOf(list));
  }

  private static void addFields_9002313_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_35_0(list);
    return new FileManDD.FileSchema("9002313.35", "BPS NCPDP BENEFIT STAGE INDICATOR", "^BPS(9002313.35,", List.copyOf(list));
  }

  private static void addFields_9002313_36_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_36() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_36_0(list);
    return new FileManDD.FileSchema("9002313.36", "BPS NCPDP LTPAC DISPENSE FREQUENCY", "^BPS(9002313.36,", List.copyOf(list));
  }

  private static void addFields_9002313_37_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_37() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_37_0(list);
    return new FileManDD.FileSchema("9002313.37", "BPS NCPDP PATIENT PAY COMPONENT QUALIFIER", "^BPS(9002313.37,", List.copyOf(list));
  }

  private static void addFields_9002313_38_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_38() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_38_0(list);
    return new FileManDD.FileSchema("9002313.38", "BPS NCPDP OTHER PAYER PROGRAM TYPE", "^BPS(9002313.38,", List.copyOf(list));
  }

  private static void addFields_9002313_39_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_39() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_39_0(list);
    return new FileManDD.FileSchema("9002313.39", "BPS NCPDP COMPOUND PROD ID QUALIFIER", "^BPS(9002313.39,", List.copyOf(list));
  }

  private static void addFields_9002313_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_4_0(list);
    return new FileManDD.FileSchema("9002313.4", "BPS NCPDP OTHER PHARMACY ID QUALIFIER", "^BPS(9002313.4,", List.copyOf(list));
  }

  private static void addFields_9002313_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_41_0(list);
    return new FileManDD.FileSchema("9002313.41", "BPS NCPDP OTHER PRESCRIBER ID QUALIFIER", "^BPS(9002313.41,", List.copyOf(list));
  }

  private static void addFields_9002313_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_42_0(list);
    return new FileManDD.FileSchema("9002313.42", "BPS NCPDP INVALID PROVIDER DATA SOURCE", "^BPS(9002313.42,", List.copyOf(list));
  }

  private static void addFields_9002313_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_43_0(list);
    return new FileManDD.FileSchema("9002313.43", "BPS NCPDP OTHER PAYER ID QUALIFIER", "^BPS(9002313.43,", List.copyOf(list));
  }

  private static void addFields_9002313_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_44_0(list);
    return new FileManDD.FileSchema("9002313.44", "BPS NCPDP HELP DESK PHONE NUMBER QUALIFIER", "^BPS(9002313.44,", List.copyOf(list));
  }

  private static void addFields_9002313_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_45_0(list);
    return new FileManDD.FileSchema("9002313.45", "BPS NCPDP MEDICARE PART D COVERAGE CODE", "^BPS(9002313.45,", List.copyOf(list));
  }

  private static void addFields_9002313_511_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CREATED ON", "createdOn", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NCPDP FIELD", "ncpdpField", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ADDL NCPDP FIELD", "addlNcpdpField", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_511() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_9002313_511_0(list);
    return new FileManDD.FileSchema("9002313.511", "BPS NCPDP OVERRIDE", "^BPS(9002313.511,", List.copyOf(list));
  }

  private static void addFields_9002313_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NCPDP #", "ncpdp", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT DEA #", "defaultDea", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LAST REGISTERED STATUS", "lastRegisteredStatus", "SET_OF_CODES", "0", "4", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".09", "AUTO-REVERSE PARAMETER", "autoReverseParameter", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "STATUS", "status", "SET_OF_CODES", "0", "10", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1", "CMOP SWITCH", "cmopSwitch", "SET_OF_CODES", "0", "8", "", List.of("0:CMOP OFF", "1:CMOP ON"), true));
    list.add(new FileManDD.FieldSpec("2", "BPS PHARMACY FOR CS", "bpsPharmacyForCs", "POINTER", "0", "11", "9002313.56", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.01", "NPI", "npi", "STRING", "NPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.02", "DATE/TIME OF LAST NPI CHANGE", "dateTimeOfLastNpiChange", "DATE_FM", "NPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.03", "SITE CITY", "siteCity", "STRING", "ADDR", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("120.01", "SITE ADDRESS 1", "siteAddress1", "STRING", "ADDR", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("120.02", "SITE ADDRESS 2", "siteAddress2", "STRING", "ADDR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.03", "SITE ADDRESS NAME", "siteAddressName", "STRING", "ADDR", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("120.04", "SITE STATE", "siteState", "POINTER", "ADDR", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("120.05", "SITE ZIP CODE", "siteZipCode", "STRING", "ADDR", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("120.06", "SITE PHONE", "sitePhone", "STRING", "ADDR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.07", "SITE FAX", "siteFax", "STRING", "ADDR", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.01", "REMITTANCE ADDRESS NAME", "remittanceAddressName", "STRING", "REMIT", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("130.02", "REMIT ADDRESS 1", "remitAddress1", "STRING", "REMIT", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("130.03", "REMIT ADDRESS 2", "remitAddress2", "STRING", "REMIT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.04", "REMIT DWELLING NUMBER", "remitDwellingNumber", "STRING", "REMIT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.07", "REMIT STATE", "remitState", "POINTER", "REMIT", "7", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("130.08", "REMIT ZIP", "remitZip", "STRING", "REMIT", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("130.5", "REMIT OTHER DESIGNATION", "remitOtherDesignation", "STRING", "REMIT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.6", "REMIT CITY", "remitCity", "STRING", "REMIT", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1830.01", "CONTACT NAMES", "contactNames", "STRING", "REP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1830.02", "CONTACT PHONES", "contactPhones", "STRING", "REP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1900.01", "VA CONTACT", "vaContact", "POINTER", "REP", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1900.02", "VA ALTERNATE CONTACT", "vaAlternateContact", "POINTER", "REP", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1900.03", "VA LEAD PHARMACIST", "vaLeadPharmacist", "POINTER", "REP", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1900.04", "VA LEAD PHARMACIST LICENSE #", "vaLeadPharmacistLicense", "STRING", "REP1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13800", "OUTPATIENT SITE", "outpatientSite", "MULTIPLE", "OPSITE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_9002313_56_0(list);
    return new FileManDD.FileSchema("9002313.56", "BPS PHARMACIES", "^BPS(9002313.56,", List.copyOf(list));
  }

  private static void addFields_9002313_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "POLICY NUMBER", "policyNumber", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PHARMACY", "pharmacy", "POINTER", "1", "7", "9002313.56", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "PINS PIECE", "pinsPiece", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "PRIOR AUTHORIZATION NUMBER", "priorAuthorizationNumber", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "1", "11", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1199", "RXI INTERNAL", "rxiInternal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "RESUBMIT AFTER REVERSAL", "resubmitAfterReversal", "SET_OF_CODES", "1", "12", "", List.of("0:DONE", "1:RESUBMIT AFTER REVERSAL", "2:RESUBMITTING"), false));
    list.add(new FileManDD.FieldSpec("1.13", "NCPDP OVERRIDES", "ncpdpOverrides", "POINTER", "1", "13", "9002313.511", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "PRIOR AUTHORIZATION TYPE CODE", "priorAuthorizationTypeCode", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HL7 MESSAGE ID", "hl7MessageId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CLAIM", "claim", "POINTER", "0", "4", "9002313.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "CLAIM IEN", "claimIen", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESPONSE", "response", "POINTER", "0", "5", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.0098", "RESULT WITH REVERSAL", "resultWithReversal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.0099", "RESULT", "result", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "RESPONSE IEN", "responseIen", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT", "patient", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SUBMIT DATE", "submitDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FILL NUMBER", "fillNumber", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "NDC", "ndc", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.0099", "USER NUMBER", "userNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PHARMACY DIVISION", "pharmacyDivision", "POINTER", "1", "4", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER", "user", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "POSITION IN CLAIM", "positionInClaim", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "START TIME", "startTime", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SUBMIT REQUEST", "submitRequest", "POINTER", "0", "12", "9002313.77", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SUBMIT REQUEST DATE TIME", "submitRequestDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "COB INDICATOR", "cobIndicator", "SET_OF_CODES", "0", "14", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("19", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "15", "", List.of("C:CLAIM", "E:ELIGIBILITY", "U:UNCLAIM", "N:NON-BILLABLE"), false));
    list.add(new FileManDD.FieldSpec("20", "MCCF EDI TAS PROGRESS", "mccfEdiTasProgress", "SET_OF_CODES", "15", "1", "", List.of("1:READY TO SEND", "2:SENT", "3:WRITTEN"), false));
    list.add(new FileManDD.FieldSpec("111", "COMMENT MULTIPLE", "commentMultiple", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "RESULT CODE", "resultCode", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "RESULT TEXT", "resultText", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "NON-BILLABLE REASON", "nonBillableReason", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "NON-BILLABLE CLOSED", "nonBillableClosed", "SET_OF_CODES", "3", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("303", "NON-BILLABLE DATE CLOSED", "nonBillableDateClosed", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "NON-BILLABLE CLOSED BY", "nonBillableClosedBy", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "NON-BILLABLE CLOSED COMMENT", "nonBillableClosedComment", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "NON-BILLABLE DATE RE-OPENED", "nonBillableDateReOpened", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "NON-BILLABLE RE-OPENED BY", "nonBillableReOpenedBy", "POINTER", "3", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "NON-BILLABLE RE-OPENED COMMENT", "nonBillableReOpenedComment", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "REVERSAL CLAIM", "reversalClaim", "POINTER", "4", "1", "9002313.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "REVERSAL RESPONSE", "reversalResponse", "POINTER", "4", "2", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "REVERSAL REASON", "reversalReason", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "REVERSAL REQUEST", "reversalRequest", "POINTER", "4", "5", "9002313.77", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "REVERSAL REQUEST DATE TIME", "reversalRequestDateTime", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "QUANTITY", "quantity", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "UNIT PRICE", "unitPrice", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SUBTOTAL", "subtotal", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "DISPENSING FEE", "dispensingFee", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "TOTAL PRICE", "totalPrice", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "ADMINISTRATIVE FEE", "administrativeFee", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "UNIT OF MEASURE", "unitOfMeasure", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "BILLING QUANTITY", "billingQuantity", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "BILLING UNIT", "billingUnit", "STRING", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("801", "ASLEEP PAYER", "asleepPayer", "POINTER", "8", "1", "9002313.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "CURRENT VA INSURER", "currentVaInsurer", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901.04", "ELIGIBILITY", "eligibility", "SET_OF_CODES", "9", "4", "", List.of("V:VETERAN", "T:TRICARE", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("902", "PATIENT INSURANCE MULTIPLE", "patientInsuranceMultiple", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RX ACTION", "rxAction", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1202", "DATE OF SERVICE", "dateOfService", "DATE_FM", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1203", "SUBMISSION CLARIFICATION CODE", "submissionClarificationCode", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1204", "COB OTHER PAYMENTS COUNT", "cobOtherPaymentsCount", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1205", "OTHER COVERAGE CODE", "otherCoverageCode", "SET_OF_CODES", "12", "5", "", List.of("00:NOT SPECIFIED", "01:NO OTH COVERAGE", "02:PYMT COLLECT/OTH PAYER", "03:CLAIM NOT COVER/OTH PAYER", "04:PYMT NOT COLLECT/OTH PAYER", "05:PLAN DENIAL", "06:NONPARTICIPAT PROV/OTH PAYER", "07:OTH COVER NOT EFFECT ON DOS", "08:COPAY BILLING"), false));
    list.add(new FileManDD.FieldSpec("1300", "DUR DATA", "durData", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400", "COB OTHER PAYERS", "cobOtherPayers", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.92", "HRN FAC", "hrnFac", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.93", "DRUG NAME", "drugName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.94", "DRUG IEN", "drugIen", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.95", "RELEASED DATE", "releasedDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.96", "NET PAID BY INSURER", "netPaidByInsurer", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.97", "ELAPSED TIME PRINTABLE", "elapsedTimePrintable", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.98", "ELAPSED TIME SECONDS", "elapsedTimeSeconds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.99", "RESULT CATEGORY", "resultCategory", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10101", "BIN NUMBER", "binNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10102", "VERSION RELEASE NUMBER", "versionReleaseNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10103", "TRANSACTION CODE", "transactionCode", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static void addFields_9002313_57_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("10104", "PROCESSOR CONTROL NUMBER", "processorControlNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10201", "PHARMACY NUMBER", "pharmacyNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10301", "GROUP NUMBER", "groupNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10302", "CARDHOLDER ID NUMBER", "cardholderIdNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10303", "PERSON CODE", "personCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10304", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10305", "SEX CODE", "sexCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10306", "RELATIONSHIP CODE", "relationshipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10307", "CUSTOMER LOCATION", "customerLocation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10308", "OTHER COVERAGE CODE CALCULATED", "otherCoverageCodeCalculated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10309", "ELIGIBILITY CLARIFICATION CODE", "eligibilityClarificationCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10310", "PATIENT FIRST NAME", "patientFirstName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10311", "PATIENT LAST NAME", "patientLastName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10312", "CARDHOLDER FIRST NAME", "cardholderFirstName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10313", "CARDHOLDER LAST NAME", "cardholderLastName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10314", "HOME PLAN", "homePlan", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10315", "EMPLOYER NAME", "employerName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10316", "EMPLOYER STREET ADDRESS", "employerStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10317", "EMPLOYER CITY ADDRESS", "employerCityAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10318", "EMPLOYER STATE", "employerState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10319", "EMPLOYER ZIP CODE", "employerZipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10320", "EMPLOYER PHONE NUMBER", "employerPhoneNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10321", "EMPLOYER CONTACT NAME", "employerContactName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10322", "PATIENT STREET ADDRESS", "patientStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10323", "PATIENT CITY ADDRESS", "patientCityAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10324", "PATIENT STATE", "patientState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10325", "PATIENT ZIP CODE", "patientZipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10326", "PATIENT PHONE NUMBER", "patientPhoneNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10327", "CARRIER ID NUMBER", "carrierIdNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10328", "PATIENT WEIGHT", "patientWeight", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10329", "PATIENT SSN", "patientSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10401", "DATE FILLED", "dateFilled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10402", "PRESCRIPTION NUMBER SEVEN", "prescriptionNumberSeven", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10403", "NEW REFILL CODE", "newRefillCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10404", "METRIC QUANTITY", "metricQuantity", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10405", "DAYS SUPPLY", "daysSupply", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10406", "COMPOUND CODE", "compoundCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10407", "NDC NUMBER", "ndcNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10408", "DISPENSE AS WRITTEN", "dispenseAsWritten", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10409", "INGREDIENT COST", "ingredientCost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10410", "SALES TAX", "salesTax", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10411", "PRESCRIBER ID", "prescriberId", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10412", "DISPENSING FEE SUBMITTED", "dispensingFeeSubmitted", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10414", "DATE PRESCRIPTION WRITTEN", "datePrescriptionWritten", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10415", "NUMBER OF REFILLS AUTHORIZED", "numberOfRefillsAuthorized", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10416", "PRIOR AUTH/MC CODE AND NUMBER", "priorAuthMcCodeAndNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10418", "LEVEL OF SERVICE", "levelOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10419", "PRESCRIPTION ORIGIN CODE", "prescriptionOriginCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10420", "PRESCRIPTION CLARIFICATION", "prescriptionClarification", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10421", "PRIMARY PRESCRIBER", "primaryPrescriber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10422", "CLINIC ID NUMBER", "clinicIdNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10423", "BASIS OF COST DETERMINATION", "basisOfCostDetermination", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10424", "DIAGNOSIS CODE", "diagnosisCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10425", "DRUG TYPE", "drugType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10426", "USUAL AND CUSTOMARY CHARGE", "usualAndCustomaryCharge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10427", "PRESCRIBER LAST NAME", "prescriberLastName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10428", "POSTAGE AMOUNT CLAIMED", "postageAmountClaimed", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10429", "UNIT DOSE INDICATOR", "unitDoseIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10430", "GROSS AMOUNT DUE", "grossAmountDue", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10431", "OTHER PAYOR AMOUNT", "otherPayorAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10432", "BASIS OF DAYS SUPPLY DET", "basisOfDaysSupplyDet", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10433", "PATIENT PAID AMOUNT", "patientPaidAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10434", "DATE OF INJURY", "dateOfInjury", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10435", "CLAIM REF ID NUMBER", "claimRefIdNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10436", "ALT PRODUCT TYPE", "altProductType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10437", "ALT PRODUCT CODE", "altProductCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10438", "INCENTIVE AMOUNT SUBMITTED", "incentiveAmountSubmitted", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10439", "DUR CONFLICT CODE", "durConflictCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10440", "DUR INTERVENTION CODE", "durInterventionCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10441", "DUR OUTCOME CODE", "durOutcomeCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10442", "METRIC DECIMAL QUANTITY", "metricDecimalQuantity", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10443", "OTHER PAYOR DATE", "otherPayorDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10444", "PHARMACIST ID", "pharmacistId", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10501", "RESPONSE STATUS", "responseStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10503", "AUTHORIZATION NUMBER", "authorizationNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10504", "MESSAGE", "message", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10505", "PATIENT PAY AMOUNT", "patientPayAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10506", "INGREDIENT COST PAID", "ingredientCostPaid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10507", "CONTRACT FEE PAID", "contractFeePaid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10508", "SALES TAX PAID", "salesTaxPaid", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static void addFields_9002313_57_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("10509", "TOTAL AMOUNT PAID", "totalAmountPaid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10510", "REJECT COUNT", "rejectCount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511", "REJECT CODES", "rejectCodes", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.01", "REJECT CODE 1", "rejectCode1", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.02", "REJECT CODE 2", "rejectCode2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.03", "REJECT CODE 3", "rejectCode3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.04", "REJECT CODE 4", "rejectCode4", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.05", "REJECT CODE 5", "rejectCode5", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.06", "REJECT CODE 6", "rejectCode6", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.07", "REJECT CODE 7", "rejectCode7", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.08", "REJECT CODE 8", "rejectCode8", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.09", "REJECT CODE 9", "rejectCode9", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.1", "REJECT CODE 10", "rejectCode10", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.11", "REJECT CODE 11", "rejectCode11", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.12", "REJECT CODE 12", "rejectCode12", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.13", "REJECT CODE 13", "rejectCode13", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.14", "REJECT CODE 14", "rejectCode14", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.15", "REJECT CODE 15", "rejectCode15", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.16", "REJECT CODE 16", "rejectCode16", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.17", "REJECT CODE 17", "rejectCode17", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.18", "REJECT CODE 18", "rejectCode18", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.19", "REJECT CODE 19", "rejectCode19", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10511.2", "REJECT CODE 20", "rejectCode20", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10512", "ACCUMULATED DEDUCTIBLE AMOUNT", "accumulatedDeductibleAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10513", "REMAINING DEDUCTIBLE AMOUNT", "remainingDeductibleAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10514", "REMAINING BENEFIT AMOUNT", "remainingBenefitAmount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10515", "POSTAGE AMOUNT PAID", "postageAmountPaid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10516", "DRUG DESCRIPTION", "drugDescription", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10517", "AMOUNT APP TO PER DEDUCTIBLE", "amountAppToPerDeductible", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10518", "AMOUNT OF COPAY COINSURANCE", "amountOfCopayCoinsurance", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10519", "AMOUNT ATTR TO PRODUCT SELECT", "amountAttrToProductSelect", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10520", "AMOUNT EXCEED PER BENEFIT MAX", "amountExceedPerBenefitMax", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10521", "INCENTIVE FEE PAID", "incentiveFeePaid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10522", "BASIS OF REIMBURSEMENT DET", "basisOfReimbursementDet", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10523", "AMOUNT ATTRIBUTED TO SALES TAX", "amountAttributedToSalesTax", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10524", "PLAN ID", "planId", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525", "DUR RESPONSE DATA", "durResponseData", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.01", "DUR COUNT", "durCount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1", "DUR 1 RAW DATA", "dur1RawData", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1439", "DUR 1 DRUG CONFLICT CODE", "dur1DrugConflictCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1528", "DUR 1 SEVERITY INDEX CODE", "dur1SeverityIndexCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1529", "DUR 1 OTHER PHARMACY INDIC", "dur1OtherPharmacyIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.153", "DUR 1 PREVIOUS DATE OF FILL", "dur1PreviousDateOfFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1531", "DUR 1 QTY OF PREVIOUS FILL", "dur1QtyOfPreviousFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1532", "DUR 1 DATABASE INDICATOR", "dur1DatabaseIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1533", "DUR 1 OTHER PRESCRIBER INDIC", "dur1OtherPrescriberIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1544", "DUR 1 FREE TEXT", "dur1FreeText", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.1999", "DUR 1 RESERVE SPACE", "dur1ReserveSpace", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2", "DUR 2 RAW DATA", "dur2RawData", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2439", "DUR 2 DRUG CONFLICT CODE", "dur2DrugConflictCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2528", "DUR 2 SEVERITY INDEX CODE", "dur2SeverityIndexCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2529", "DUR 2 OTHER PHARMACY INDIC", "dur2OtherPharmacyIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.253", "DUR 2 PREVIOUS DATE OF FILL", "dur2PreviousDateOfFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2531", "DUR 2 QTY OF PREVIOUS FILL", "dur2QtyOfPreviousFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2532", "DUR 2 DATABASE INDICATOR", "dur2DatabaseIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2533", "DUR 2 OTHER PRESCRIBER INDIC", "dur2OtherPrescriberIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2544", "DUR 2 FREE TEXT", "dur2FreeText", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.2999", "DUR 2 RESERVE SPACE", "dur2ReserveSpace", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3", "DUR 3 RAW DATA", "dur3RawData", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3439", "DUR 3 DRUG CONFLICT CODE", "dur3DrugConflictCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3528", "DUR 3 SEVERITY INDEX CODE", "dur3SeverityIndexCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3529", "DUR 3 OTHER PHARMACY INDIC", "dur3OtherPharmacyIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.353", "DUR 3 PREVIOUS DATE OF FILL", "dur3PreviousDateOfFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3531", "DUR 3 QTY OF PREVIOUS FILL", "dur3QtyOfPreviousFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3532", "DUR 3 DATABASE INDICATOR", "dur3DatabaseIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3533", "DUR 3 OTHER PRESCRIBER INDIC", "dur3OtherPrescriberIndic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3544", "DUR 3 FREE TEXT", "dur3FreeText", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10525.3999", "DUR 3 RESERVE SPACE", "dur3ReserveSpace", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10526", "ADDITIONAL MESSAGE INFORMATION", "additionalMessageInformation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10528", "CLINICAL SIGNIFICANCE CODE", "clinicalSignificanceCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10529", "OTHER PHARMACY INDICATOR", "otherPharmacyIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10530", "PREVIOUS DATE OF FILL", "previousDateOfFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10531", "QUANTITY OF PREVIOUS FILL", "quantityOfPreviousFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10532", "DATABASE INDICATOR", "databaseIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10533", "OTHER PRESCRIBER INDICATOR", "otherPrescriberIndicator", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10535", "DUR OVERFLOW", "durOverflow", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10544", "FREE TEXT", "freeText", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(237);
    addFields_9002313_57_0(list);
    addFields_9002313_57_1(list);
    addFields_9002313_57_2(list);
    return new FileManDD.FileSchema("9002313.57", "BPS LOG OF TRANSACTIONS", "^BPSTL(", List.copyOf(list));
  }

  private static void addFields_9002313_58_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "Date/Time Cleared", "dateTimeCleared", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "Submissions - Total", "submissionsTotal", "NUMBER", "S", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "Submissions - Unique", "submissionsUnique", "NUMBER", "S", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "Submissions - Repeat", "submissionsRepeat", "NUMBER", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "Result - Count", "resultCount", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "Result - Unbillable", "resultUnbillable", "NUMBER", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "Result - Rejected", "resultRejected", "NUMBER", "R", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "Result - Paid", "resultPaid", "NUMBER", "R", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "Result - Duplicate", "resultDuplicate", "NUMBER", "R", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "Result - Captured", "resultCaptured", "NUMBER", "R", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "Result - Accepted Reversal", "resultAcceptedReversal", "NUMBER", "R", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "Result - Rejected Reversal", "resultRejectedReversal", "NUMBER", "R", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "Result - Dropped to Paper", "resultDroppedToPaper", "NUMBER", "R", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "RESULT - ELIGIBILITY ACCEPTED", "resultEligibilityAccepted", "NUMBER", "R", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "RESULT - ELIGIBILITY REJECTED", "resultEligibilityRejected", "NUMBER", "R", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "Result - Other", "resultOther", "NUMBER", "R", "19", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_58() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_9002313_58_0(list);
    return new FileManDD.FileSchema("9002313.58", "BPS STATISTICS", "^BPSECX(\"S\",", List.copyOf(list));
  }

  private static void addFields_9002313_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "POLICY NUMBER", "policyNumber", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PHARMACY", "pharmacy", "POINTER", "1", "7", "9002313.56", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "PINS PIECE", "pinsPiece", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "PRIOR AUTHORIZATION NUMBER", "priorAuthorizationNumber", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "1", "11", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1199", "RXI INTERNAL", "rxiInternal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "RESUBMIT AFTER REVERSAL", "resubmitAfterReversal", "SET_OF_CODES", "1", "12", "", List.of("1:RESUBMIT AFTER REVERSAL", "0:DONE", "2:RESUBMITTING"), false));
    list.add(new FileManDD.FieldSpec("1.13", "NCPDP OVERRIDES", "ncpdpOverrides", "POINTER", "1", "13", "9002313.511", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "PRIOR AUTHORIZATION TYPE CODE", "priorAuthorizationTypeCode", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HL7 MESSAGE ID", "hl7MessageId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CLAIM", "claim", "POINTER", "0", "4", "9002313.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "CLAIM IEN", "claimIen", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESPONSE", "response", "POINTER", "0", "5", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.0098", "RESULT WITH REVERSAL", "resultWithReversal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.0099", "RESULT", "result", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "RESPONSE IEN", "responseIen", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT", "patient", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SUBMIT DATE", "submitDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FILL NUMBER", "fillNumber", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "NDC", "ndc", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.0099", "USER NUMBER", "userNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PHARMACY DIVISION", "pharmacyDivision", "POINTER", "1", "4", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER", "user", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "POSITION IN CLAIM", "positionInClaim", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "START TIME", "startTime", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SUBMIT REQUEST", "submitRequest", "POINTER", "0", "12", "9002313.77", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SUBMIT REQUEST DATE TIME", "submitRequestDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "COB INDICATOR", "cobIndicator", "SET_OF_CODES", "0", "14", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("19", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "15", "", List.of("C:CLAIM", "E:ELIGIBILITY", "U:UNCLAIM", "N:NON-BILLABLE"), false));
    list.add(new FileManDD.FieldSpec("111", "COMMENT MULTIPLE", "commentMultiple", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "RESULT CODE", "resultCode", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "RESULT TEXT", "resultText", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "NON-BILLABLE REASON", "nonBillableReason", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "NON-BILLABLE CLOSED", "nonBillableClosed", "SET_OF_CODES", "3", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("303", "NON-BILLABLE DATE CLOSED", "nonBillableDateClosed", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "NON-BILLABLE CLOSED BY", "nonBillableClosedBy", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "NON-BILLABLE CLOSED COMMENT", "nonBillableClosedComment", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "NON-BILLABLE DATE RE-OPENED", "nonBillableDateReOpened", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "NON-BILLABLE RE-OPENED BY", "nonBillableReOpenedBy", "POINTER", "3", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "NON-BILLABLE RE-OPENED COMMENT", "nonBillableReOpenedComment", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "REVERSAL CLAIM", "reversalClaim", "POINTER", "4", "1", "9002313.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "REVERSAL RESPONSE", "reversalResponse", "POINTER", "4", "2", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "REVERSAL REASON", "reversalReason", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "REVERSAL REQUEST", "reversalRequest", "POINTER", "4", "5", "9002313.77", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "REVERSAL REQUEST DATE TIME", "reversalRequestDateTime", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "QUANTITY", "quantity", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "UNIT PRICE", "unitPrice", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SUBTOTAL", "subtotal", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "DISPENSING FEE", "dispensingFee", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "TOTAL PRICE", "totalPrice", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "ADMINISTRATIVE FEE", "administrativeFee", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "UNIT OF MEASURE", "unitOfMeasure", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "BILLING QUANTITY", "billingQuantity", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "BILLING UNIT", "billingUnit", "STRING", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("801", "ASLEEP PAYER", "asleepPayer", "POINTER", "8", "1", "9002313.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "CURRENT VA INSURER", "currentVaInsurer", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901.04", "ELIGIBILITY", "eligibility", "SET_OF_CODES", "9", "4", "", List.of("V:VETERAN", "T:TRICARE", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("902", "PATIENT INSURANCE MULTIPLE", "patientInsuranceMultiple", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RX ACTION", "rxAction", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1202", "DATE OF SERVICE", "dateOfService", "DATE_FM", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1203", "SUBMISSION CLARIFICATION CODE", "submissionClarificationCode", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1204", "COB OTHER PAYMENTS COUNT", "cobOtherPaymentsCount", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1205", "OTHER COVERAGE CODE", "otherCoverageCode", "SET_OF_CODES", "12", "5", "", List.of("00:NOT SPECIFIED", "01:NO OTH COVERAGE", "02:PYMT COLLECT/OTH PAYER", "03:CLAIM NOT COVER/OTH PAYER", "04:PYMT NOT COLLECT/OTH PAYER", "05:ZZPLAN DENIAL", "06:ZZNONPART PROV/OTH PAYER", "07:ZZOTH COVER NOT EFFECT ON DOS", "08:COPAY BILLING"), false));
    list.add(new FileManDD.FieldSpec("1300", "DUR DATA", "durData", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400", "COB OTHER PAYERS", "cobOtherPayers", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.96", "NET PAID BY INSURER", "netPaidByInsurer", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.97", "ELAPSED TIME (PRINTABLE)", "elapsedTimePrintable", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.98", "ELAPSED TIME (SECONDS)", "elapsedTimeSeconds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999.99", "RESULT CATEGORY", "resultCategory", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(72);
    addFields_9002313_59_0(list);
    return new FileManDD.FileSchema("9002313.59", "BPS TRANSACTION", "^BPST(", List.copyOf(list));
  }

  private static void addFields_9002313_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "KEY1", "key1", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "KEY2", "key2", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ACTING COB", "actingCob", "SET_OF_CODES", "0", "3", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec(".04", "PROCESS FLAG", "processFlag", "SET_OF_CODES", "0", "4", "", List.of("0:SCHEDULED", "1:ACTIVATED", "2:IN PROCESS", "3:COMPLETED", "4:CANCELLED", "5:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "NEXT REQUEST", "nextRequest", "POINTER", "0", "5", "9002313.77", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ECME TRANSACTION RECORD", "ecmeTransactionRecord", "POINTER", "0", "6", "9002313.59", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "WAITING RESOLUTION?", "waitingResolution", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "DONT PROCESS UNTIL", "dontProcessUntil", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "RX ACTION", "rxAction", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "OUTPATIENT SITE", "outpatientSite", "POINTER", "1", "2", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "1", "4", "", List.of("C:CLAIM", "E:ELIGIBILITY", "U:UNCLAIM"), false));
    list.add(new FileManDD.FieldSpec("1.05", "BILLING DETERMINATION", "billingDetermination", "SET_OF_CODES", "1", "5", "", List.of("0:NOT BILLABLE", "1:BILLABLE"), false));
    list.add(new FileManDD.FieldSpec("1.06", "ELIGIBILITY", "eligibility", "SET_OF_CODES", "1", "6", "", List.of("V:VETERAN", "T:TRICARE", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("1.07", "CLAIM STATUS", "claimStatus", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "RATE TYPE", "rateType", "POINTER", "1", "8", "399.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "PRIMARY PAYER BILL", "primaryPayerBill", "POINTER", "1", "9", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PRIOR PAYMENT", "priorPayment", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "COB OTHER PAYMENTS COUNT", "cobOtherPaymentsCount", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "OTHER COVERAGE CODE", "otherCoverageCode", "SET_OF_CODES", "1", "12", "", List.of("00:NOT SPECIFIED", "01:NO OTH COVERAGE", "02:PYMT COLLECT/OTH PAYER", "03:CLAIM NOT COVER/OTH PAYER", "04:PYMT NOT COLLECT/OTH PAYER", "05:ZZPLAN DENIAL", "06:ZZNONPART PROV/OTH PAYER", "07:ZZOTH COVER NOT EFFECT ON DOS", "08:COPAY BILLING"), false));
    list.add(new FileManDD.FieldSpec("1.13", "RX NUMBER", "rxNumber", "POINTER", "1", "13", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "FILL NO", "fillNo", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "PATIENT", "patient", "POINTER", "1", "15", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "POLICY NUMBER", "policyNumber", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DATE OF SERVICE", "dateOfService", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "REVERSAL REASON", "reversalReason", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "DURREC", "durrec", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "OVERRIDE CODE", "overrideCode", "POINTER", "2", "4", "9002313.511", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "CLARIFICATION CODE", "clarificationCode", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "BILL NDC", "billNdc", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "PRE AUTH TYPE CODE", "preAuthTypeCode", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PRE AUTH NUM SUB", "preAuthNumSub", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "SC AND EI OVERRIDE FLAG", "scAndEiOverrideFlag", "SET_OF_CODES", "2", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.1", "DELAY REASON CODE", "delayReasonCode", "POINTER", "2", "10", "9002313.29", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "DIAGNOSIS CODE", "diagnosisCode", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "PREGNANCY INDICATOR", "pregnancyIndicator", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DUR", "dur", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "QUANTITY", "quantity", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "UNIT PRICE", "unitPrice", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "NDC", "ndc", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "REFILL", "refill", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "CERTIFY MODE", "certifyMode", "SET_OF_CODES", "4", "5", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("4.06", "CERTIFICATION IEN", "certificationIen", "POINTER", "4", "6", "9002313.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "UNIT OF MEASURE", "unitOfMeasure", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "BILLING QUANTITY", "billingQuantity", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "BILLING UNIT", "billingUnit", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INSURER DATA", "insurerData", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "REQUEST DATE AND TIME", "requestDateAndTime", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "USER WHO MADE THE REQUEST", "userWhoMadeTheRequest", "POINTER", "6", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "ACTIVATED DATE TIME", "activatedDateTime", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "USER WHO ACTIVATED REQUEST", "userWhoActivatedRequest", "POINTER", "6", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "DATE AND TIME UPDATED", "dateAndTimeUpdated", "DATE_FM", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.06", "USER WHO UPDATED THE REQUEST", "userWhoUpdatedTheRequest", "POINTER", "6", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "CLOSE AFT REV", "closeAftRev", "SET_OF_CODES", "7", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.02", "CLOSE AFT REV REASON", "closeAftRevReason", "POINTER", "7", "2", "356.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "CLOSE AFT REV COMMENT", "closeAftRevComment", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COB OTHER PAYERS", "cobOtherPayers", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "INACTIVATION REASON", "inactivationReason", "STRING", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(57);
    addFields_9002313_77_0(list);
    return new FileManDD.FileSchema("9002313.77", "BPS REQUESTS", "^BPS(9002313.77,", List.copyOf(list));
  }

  private static void addFields_9002313_78_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "B1 PAYER SHEET", "b1PayerSheet", "POINTER", "0", "2", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "B2 PAYER SHEET", "b2PayerSheet", "POINTER", "0", "3", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "B3 PAYER SHEET", "b3PayerSheet", "POINTER", "0", "4", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CERTIFY MODE", "certifyMode", "SET_OF_CODES", "0", "5", "", List.of("0:CERTIFY MODE OFF", "1:CERTFIY MODE ON"), false));
    list.add(new FileManDD.FieldSpec(".06", "CERTIFICATION", "certification", "POINTER", "0", "6", "9002313.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "INSURANCE NAME", "insuranceName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PLAN ID", "planId", "POINTER", "0", "8", "355.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "COB INDICATOR", "cobIndicator", "SET_OF_CODES", "0", "9", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec(".1", "E1 PAYER SHEET", "e1PayerSheet", "POINTER", "0", "10", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "POLICY NUMBER", "policyNumber", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "BIN", "bin", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PCN", "pcn", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "GROUP ID", "groupId", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "CARDHOLDER ID", "cardholderId", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "PATIENT RELATIONSHIP CODE", "patientRelationshipCode", "SET_OF_CODES", "1", "5", "", List.of("0:NOT SPECIFIED", "1:CARDHOLDER (SELF)", "2:SPOUSE", "3:CHILD", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1.06", "CARDHOLDER FIRST NAME", "cardholderFirstName", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "CARDHOLDER LAST NAME", "cardholderLastName", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "HOME PLAN STATE", "homePlanState", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "PERSON CODE", "personCode", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DISPENSING FEE SUBMITTED", "dispensingFeeSubmitted", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "BASIS OF COST DETERMINATION", "basisOfCostDetermination", "SET_OF_CODES", "2", "2", "", List.of("01:AWP", "05:Cost Calculations", "07:Usual & Customary"), false));
    list.add(new FileManDD.FieldSpec("2.03", "USUAL & CUSTOMARY CHARGE", "usualCustomaryCharge", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "GROSS AMOUNT DUE", "grossAmountDue", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "ADMINISTRATIVE FEE", "administrativeFee", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "SOFTWARE VENDOR CERT ID", "softwareVendorCertId", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "MAXIMUM NCPDP TRANSACTIONS", "maximumNcpdpTransactions", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "INGREDIENT COST", "ingredientCost", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "GROUP NAME", "groupName", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "INSURANCE CO PHONE #", "insuranceCoPhone", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PHARMACY PLAN ID", "pharmacyPlanId", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "ELIGIBILITY", "eligibility", "SET_OF_CODES", "3", "4", "", List.of("V:VETERAN", "T:TRICARE", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("3.05", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "3", "5", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "PLAN COB", "planCob", "SET_OF_CODES", "3", "6", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("4.01", "B1 PAYER SHEET NAME", "b1PayerSheetName", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "B2 PAYER SHEET NAME", "b2PayerSheetName", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "B3 PAYER SHEET NAME", "b3PayerSheetName", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "E1 PAYER SHEET NAME", "e1PayerSheetName", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "USER", "user", "POINTER", "5", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "DATE AND TIME WAS CREATED", "dateAndTimeWasCreated", "DATE_FM", "5", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_78() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_9002313_78_0(list);
    return new FileManDD.FileSchema("9002313.78", "BPS INSURER DATA", "^BPS(9002313.78,", List.copyOf(list));
  }

  private static void addFields_9002313_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OTHER NAME", "otherName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_83_0(list);
    return new FileManDD.FileSchema("9002313.83", "BPS RESULT CATEGORY", "^BPSF(9002313.83,", List.copyOf(list));
  }

  private static void addFields_9002313_89_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Code", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Description", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_89() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_89_0(list);
    return new FileManDD.FileSchema("9002313.89", "BPS ERROR CODES", "^BPSF(9002313.89,", List.copyOf(list));
  }

  private static void addFields_9002313_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VISTA SEGMENT NUMBER", "vistaSegmentNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("C:CLAIM", "R:RESPONSE", "B:BOTH"), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_9_0(list);
    return new FileManDD.FileSchema("9002313.9", "BPS NCPDP SEGMENTS", "^BPSF(9002313.9,", List.copyOf(list));
  }

  private static void addFields_9002313_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NCPDP FIELD NUMBER", "ncpdpFieldNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "F6 LENGTH", "f6Length", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NAME", "name", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORMAT", "format", "SET_OF_CODES", "0", "4", "", List.of("N:NUMERIC", "A/N:ALPHA/NUMERIC", "D:SIGNED NUMERIC"), false));
    list.add(new FileManDD.FieldSpec(".05", "F6 FORMAT", "f6Format", "SET_OF_CODES", "0", "5", "", List.of("N:NUMERIC", "A/N:ALPHANUMERIC", "D:SIGNED NUMERIC"), false));
    list.add(new FileManDD.FieldSpec(".06", "ID", "id", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LENGTH", "length", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "D0 LENGTH", "d0Length", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "D0 FORMAT", "d0Format", "SET_OF_CODES", "0", "9", "", List.of("N:NUMERIC", "A/N:ALPHANUMERIC", "D:SIGNED NUMERIC"), false));
    list.add(new FileManDD.FieldSpec("1", "VISTA FIELD NUMBER", "vistaFieldNumber", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "STANDARD NCPDP FIELD NAME", "standardNcpdpFieldName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REQUEST SEGMENT", "requestSegment", "POINTER", "5", "4", "9002313.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RESPONSE SEGMENT", "responseSegment", "POINTER", "5", "5", "9002313.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "GET CODE", "getCode", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "D0 FORMAT CODE", "d0FormatCode", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SET CODE", "setCode", "WORD_PROCESSING", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "FORMAT CODE", "formatCode", "WORD_PROCESSING", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "F6 FORMAT CODE", "f6FormatCode", "WORD_PROCESSING", "15", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_9002313_91_0(list);
    return new FileManDD.FileSchema("9002313.91", "BPS NCPDP FIELD DEFS", "^BPSF(9002313.91,", List.copyOf(list));
  }

  private static void addFields_9002313_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD FORMAT NAME", "recordFormatName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.02", "VERSION", "version", "SET_OF_CODES", "1", "2", "", List.of("51:Version 5.1", "D0:Version D.0", "F6:Version F6"), false));
    list.add(new FileManDD.FieldSpec("1.06", "PRODUCTION STATUS", "productionStatus", "SET_OF_CODES", "1", "6", "", List.of("0:DISABLED", "1:DEVELOPMENT", "2:FIELD TESTING", "3:PRODUCTION"), false));
    list.add(new FileManDD.FieldSpec("1.1", "TOTAL EXCLUSIVE PATIENT AMOUNT", "totalExclusivePatientAmount", "SET_OF_CODES", "1", "10", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("1.11", "ASLEEP PROBER", "asleepProber", "POINTER", "1", "11", "9002313.59", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "ASLEEP RETRY TIME", "asleepRetryTime", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "PAYER SHEET VERSION", "payerSheetVersion", "NUMBER", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "TRANSACTION HEADER SEGMENT", "transactionHeaderSegment", "MULTIPLE", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "PATIENT SEGMENT", "patientSegment", "MULTIPLE", "110", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "INSURANCE SEGMENT", "insuranceSegment", "MULTIPLE", "120", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "CLAIM SEGMENT", "claimSegment", "MULTIPLE", "130", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PHARMACY PROVIDER SEGMENT", "pharmacyProviderSegment", "MULTIPLE", "140", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "PRESCRIBER SEGMENT", "prescriberSegment", "MULTIPLE", "150", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "COB OTHER PAYMENTS SEGMENT", "cobOtherPaymentsSegment", "MULTIPLE", "160", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "WORKERS COMP SEGMENT", "workersCompSegment", "MULTIPLE", "170", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "DUR PPS SEGMENT", "durPpsSegment", "MULTIPLE", "180", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "PRICING SEGMENT", "pricingSegment", "MULTIPLE", "190", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "COUPON SEGMENT", "couponSegment", "MULTIPLE", "200", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "COMPOUND SEGMENT", "compoundSegment", "MULTIPLE", "210", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "PRIOR AUTH SEGMENT", "priorAuthSegment", "MULTIPLE", "220", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "CLINICAL SEGMENT", "clinicalSegment", "MULTIPLE", "230", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "ADDL DOC SEGMENT", "addlDocSegment", "MULTIPLE", "240", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "FACILITY SEGMENT", "facilitySegment", "MULTIPLE", "250", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "NARRATIVE SEGMENT", "narrativeSegment", "MULTIPLE", "260", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "PURCHASER SEGMENT", "purchaserSegment", "MULTIPLE", "270", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "SERVICE PROVIDER SEGMENT", "serviceProviderSegment", "MULTIPLE", "280", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "INTERMEDIARY SEGMENT", "intermediarySegment", "MULTIPLE", "290", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "LAST KNOWN 4RX SEGMENT", "lastKnown4rxSegment", "MULTIPLE", "300", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "DEVELOPMENT REMARKS", "developmentRemarks", "WORD_PROCESSING", "DEVELOPER'S REMARKS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_9002313_92_0(list);
    return new FileManDD.FileSchema("9002313.92", "BPS NCPDP FORMATS", "^BPSF(9002313.92,", List.copyOf(list));
  }

  private static void addFields_9002313_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9002313_93_0(list);
    return new FileManDD.FileSchema("9002313.93", "BPS NCPDP REJECT CODES", "^BPSF(9002313.93,", List.copyOf(list));
  }

  private static void addFields_9002313_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTO CLOSE REJECT CODE", "autoCloseRejectCode", "POINTER", "0", "1", "9002313.93", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RNB PTR", "rnbPtr", "POINTER", "0", "2", "356.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DOLLAR THRESHOLD", "dollarThreshold", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9002313_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_9002313_94_0(list);
    return new FileManDD.FileSchema("9002313.94", "BPS AUTO CLOSE REJECT CODE", "^BPSACR(", List.copyOf(list));
  }

  private static void addFields_9002313_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE SITE LAST REGISTERED", "dateSiteLastRegistered", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INSURER ASLEEP INTERVAL", "insurerAsleepInterval", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "INSURER ASLEEP RETRIES", "insurerAsleepRetries", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "DATE SITE LAST CONFIRMED", "dateSiteLastConfirmed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DEFAULT ELIGIBILITY PHARMACY", "defaultEligibilityPharmacy", "POINTER", "0", "8", "9002313.56", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "8E", "f1_01_8e", "SET_OF_CODES", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "8G", "f1_02_8g", "SET_OF_CODES", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INEL", "inel", "SET_OF_CODES", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "ECME TIMEOUT", "ecmeTimeout", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.02", "PAYER RESPONSE TEST MODE", "payerResponseTestMode", "SET_OF_CODES", "0", "3", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec("2341.01", "WINNOW TESTING FLAG", "winnowTestingFlag", "SET_OF_CODES", "WINNOW", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2341.03", "WINNOW BPS LOG", "winnowBpsLog", "NUMBER", "WINNOW", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2500", "CERTIFIER", "certifier", "POINTER", "CERTIFIER", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3000", "BILLING PARAMETER HISTORY", "billingParameterHistory", "MULTIPLE", "EBP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6000", "SITE CONTACT", "siteContact", "POINTER", "VITRIA", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6001", "ALTERNATE SITE CONTACT", "alternateSiteContact", "POINTER", "VITRIA", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6003", "VITRIA INTERFACE VERSION", "vitriaInterfaceVersion", "STRING", "VITRIA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999", "SITE TYPE", "siteType", "SET_OF_CODES", "SITE TYPE", "1", "", List.of("0:VA", "1:IHS"), true));
    list.add(new FileManDD.FieldSpec("10000", "LAST SEQUENCE", "lastSequence", "NUMBER", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9002313_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_9002313_99_0(list);
    return new FileManDD.FileSchema("9002313.99", "BPS SETUP", "^BPS(9002313.99,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(9002313.93) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String code,
      String explanation,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "9002313.93",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, code);
      if (explanation != null && !explanation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, explanation);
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
      return new State(id, "BPS", 553, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("bps-553-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("bps-553-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("bps-553-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public BPS553Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: FB | Name: FEE BASIS | ^DIC(9.4) IEN: 344 | Wave: 2
 *   Owned FileMan Files: 51 (51 with live ^DD schemas, 601 total ^DD fields) | Primary File: #162.96 (^FB(162.96,)
 *   Mapped RPCs: 0 | MUMPS Routines: 469
 */
@Component(id = "vista-fb-344")
public class FB344Entity extends EventSourcedEntity<FB344Entity.State, FB344Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("161:^FBAAA(", "161.2:^FBAAV(", "161.21:^FBAA(161.21,", "161.22:^FBAA(161.22,", "161.23:^FBAA(161.23,", "161.25:^FBAA(161.25,", "161.26:^FBAA(161.26,", "161.27:^FBAA(161.27,", "161.3:^FBAA(161.3,", "161.35:^FBAA(161.35,", "161.4:^FBAA(161.4,", "161.43:^FBAA(161.43,", "161.45:^FBAA(161.45,", "161.5:^FBAA(161.5,", "161.6:^FBAA(161.6,", "161.7:^FBAA(161.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "162.96";
  public static final int DD_FILES_TYPED = 51;
  public static final int DD_FIELDS_TYPED = 601;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("161", buildSchema_161());
    map.put("161.2", buildSchema_161_2());
    map.put("161.21", buildSchema_161_21());
    map.put("161.22", buildSchema_161_22());
    map.put("161.23", buildSchema_161_23());
    map.put("161.25", buildSchema_161_25());
    map.put("161.26", buildSchema_161_26());
    map.put("161.27", buildSchema_161_27());
    map.put("161.3", buildSchema_161_3());
    map.put("161.35", buildSchema_161_35());
    map.put("161.4", buildSchema_161_4());
    map.put("161.43", buildSchema_161_43());
    map.put("161.45", buildSchema_161_45());
    map.put("161.5", buildSchema_161_5());
    map.put("161.6", buildSchema_161_6());
    map.put("161.7", buildSchema_161_7());
    map.put("161.8", buildSchema_161_8());
    map.put("161.81", buildSchema_161_81());
    map.put("161.82", buildSchema_161_82());
    map.put("161.83", buildSchema_161_83());
    map.put("161.9", buildSchema_161_9());
    map.put("161.91", buildSchema_161_91());
    map.put("161.92", buildSchema_161_92());
    map.put("161.93", buildSchema_161_93());
    map.put("161.94", buildSchema_161_94());
    map.put("161.95", buildSchema_161_95());
    map.put("161.96", buildSchema_161_96());
    map.put("161.99", buildSchema_161_99());
    map.put("162", buildSchema_162());
    map.put("162.1", buildSchema_162_1());
    map.put("162.2", buildSchema_162_2());
    map.put("162.3", buildSchema_162_3());
    map.put("162.4", buildSchema_162_4());
    map.put("162.5", buildSchema_162_5());
    map.put("162.6", buildSchema_162_6());
    map.put("162.7", buildSchema_162_7());
    map.put("162.8", buildSchema_162_8());
    map.put("162.91", buildSchema_162_91());
    map.put("162.92", buildSchema_162_92());
    map.put("162.93", buildSchema_162_93());
    map.put("162.94", buildSchema_162_94());
    map.put("162.95", buildSchema_162_95());
    map.put("162.96", buildSchema_162_96());
    map.put("162.97", buildSchema_162_97());
    map.put("162.98", buildSchema_162_98());
    map.put("162.99", buildSchema_162_99());
    map.put("163.5", buildSchema_163_5());
    map.put("163.7", buildSchema_163_7());
    map.put("163.85", buildSchema_163_85());
    map.put("163.98", buildSchema_163_98());
    map.put("163.99", buildSchema_163_99());
    return Map.copyOf(map);
  }

  private static void addFields_161_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "FEE ID CARD NUMBER", "feeIdCardNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "FEE ID CARD ISSUE DATE", "feeIdCardIssueDate", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".65", "FEE ID CARD EXPIRATION DATE", "feeIdCardExpirationDate", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "REASON FOR CARD NUMBER CHANGE", "reasonForCardNumberChange", "STRING", "4", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUTHORIZATION", "authorization", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT OF CONTACT", "reportOfContact", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ARCH ELIGIBILITY", "archEligibility", "MULTIPLE", "ARCHFEE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_161_0(list);
    return new FileManDD.FileSchema("161", "FEE BASIS PATIENT", "^FBAAA(", List.copyOf(list));
  }

  private static void addFields_161_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SPECIALTY CODE", "specialtyCode", "POINTER", "0", "8", "161.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "NUMBER OF CNH BEDS", "numberOfCnhBeds", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ID NUMBER", "idNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STREET ADDRESS", "streetAddress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "STREET ADDRESS 2", "streetAddress2", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CITY", "city", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATE", "state", "POINTER", "0", "5", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.18", "MAIL ROUTE CODE", "mailRouteCode", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "COUNTY", "county", "NUMBER", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF VENDOR", "typeOfVendor", "SET_OF_CODES", "0", "7", "", List.of("1:PUBLIC HOSPITAL", "2:PHYSICIAN", "3:PHARMACY", "4:PROSTHETICS", "5:TRAVEL", "6:RADIOLOGY", "7:LABORATORY", "8:OTHER", "9:PRIVATE HOSPITAL", "10:FEDERAL HOSPITAL"), true));
    list.add(new FileManDD.FieldSpec("7", "PART CODE", "partCode", "POINTER", "0", "9", "161.81", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "CHAIN", "chain", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "AUSTIN DELETED", "austinDeleted", "SET_OF_CODES", "ADEL", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "CLINIC AFFILIATION", "clinicAffiliation", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE LAST CORRECTION TO AUSTIN", "dateLastCorrectionToAustin", "DATE_FM", "ADEL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "DATE LAST UPDATE FROM AUSTIN", "dateLastUpdateFromAustin", "DATE_FM", "ADEL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE OF AUSTIN DELETE", "dateOfAustinDelete", "DATE_FM", "ADEL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "STATION AFFECTING LAST CHANGE", "stationAffectingLastChange", "STRING", "ADEL", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PHONE NUMBER", "phoneNumber", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INSPECTED/ACCREDITED", "inspectedAccredited", "SET_OF_CODES", "1", "4", "", List.of("I:INSPECTED BY VA", "A:ACCREDITED BY JCAH", "B:BOTH INSPECTED AND ACCREDITED"), true));
    list.add(new FileManDD.FieldSpec("19", "CERTIFIED MEDICARE/MEDICAID", "certifiedMedicareMedicaid", "SET_OF_CODES", "1", "5", "", List.of("1:NOT CERTIFIED FOR EITHER", "2:CERTIFIED FOR MEDICARE", "3:CERTIFIED FOR MEDICAID", "4:CERTIFIED FOR BOTH"), true));
    list.add(new FileManDD.FieldSpec("20", "DATE OF LAST ASSESSMENT", "dateOfLastAssessment", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MEDICARE ID NUMBER", "medicareIdNumber", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FAX NUMBER", "faxNumber", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BUSINESS TYPE (FPDS)", "businessTypeFpds", "SET_OF_CODES", "1", "10", "", List.of("1:SMALL BUSINESS", "2:LARGE BUSINESS", "3:OUTSIDE U.S.", "4:OTHER ENTITIES"), false));
    list.add(new FileManDD.FieldSpec("25", "SOCIOECONOMIC GROUP (FPDS)", "socioeconomicGroupFpds", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "AUSTIN NAME FIELD", "austinNameField", "STRING", "AMS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.02", "PRICER EXEMPT", "pricerExempt", "STRING", "AMS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "1099 VENDOR", "f30_03_1099Vendor", "STRING", "AMS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.04", "FMS VENDOR TYPE", "fmsVendorType", "SET_OF_CODES", "AMS", "4", "", List.of("C:commercial", "I:individual", "F:federal"), false));
    list.add(new FileManDD.FieldSpec("30.05", "PROVIDER CODE", "providerCode", "SET_OF_CODES", "AMS", "5", "", List.of("B:both", "V:vendor only", "P:provider only"), false));
    list.add(new FileManDD.FieldSpec("30.06", "TAX ID/SSN FLAG", "taxIdSsnFlag", "SET_OF_CODES", "AMS", "6", "", List.of("T:TAX ID NUMBER", "S:SSN NUMBER"), true));
    list.add(new FileManDD.FieldSpec("40", "DATE/TIME OF LAST NPI CHANGE", "dateTimeOfLastNpiChange", "MULTIPLE", "NPI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.01", "NPI", "npi", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TAXONOMY CODE", "taxonomyCode", "STRING", "3", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(37);
    addFields_161_2_0(list);
    return new FileManDD.FileSchema("161.2", "FEE BASIS VENDOR", "^FBAAV(", List.copyOf(list));
  }

  private static void addFields_161_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "VENDOR", "vendor", "POINTER", "0", "4", "161.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_161_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_161_21_0(list);
    return new FileManDD.FileSchema("161.21", "FEE BASIS CNH CONTRACT", "^FBAA(161.21,", List.copyOf(list));
  }

  private static void addFields_161_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOLLAR AMOUNT", "dollarAmount", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CONTRACT", "contract", "POINTER", "0", "3", "161.21", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_161_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_22_0(list);
    return new FileManDD.FileSchema("161.22", "FEE BASIS CNH RATE", "^FBAA(161.22,", List.copyOf(list));
  }

  private static void addFields_161_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FROM DATE", "fromDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TO DATE", "toDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ASSOCIATED 7078", "associated7078", "POINTER", "0", "3", "162.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "161", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PER DIEM RATE", "perDiemRate", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "CONTRACT", "contract", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_161_23_0(list);
    return new FileManDD.FileSchema("161.23", "FEE BASIS CNH AUTHORIZATION RATE", "^FBAA(161.23,", List.copyOf(list));
  }

  private static void addFields_161_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PHARMACY TYPE ACTION", "pharmacyTypeAction", "SET_OF_CODES", "0", "2", "", List.of("N:NEW", "C:CHANGE", "D:DELETE", "R:REINSTATE", "F:FPDS ONLY CHANGE"), false));
    list.add(new FileManDD.FieldSpec("2", "NON PHARMACY TYPE OF CORR", "nonPharmacyTypeOfCorr", "SET_OF_CODES", "0", "3", "", List.of("N:NEW", "C:CHANGE", "D:DELETED", "R:REINSTATE", "F:FPDS ONLY CHANGE"), true));
    list.add(new FileManDD.FieldSpec("3", "FEE ONLY INDICATOR", "feeOnlyIndicator", "SET_OF_CODES", "0", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LINKED VENDOR", "linkedVendor", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_161_25_0(list);
    return new FileManDD.FileSchema("161.25", "FEE BASIS VENDOR CORRECTION", "^FBAA(161.25,", List.copyOf(list));
  }

  private static void addFields_161_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("P:PENDING TRANSMISSION", "T:TRANSMITTED"), true));
    list.add(new FileManDD.FieldSpec("2", "POINTER TO AUTHORIZATION NODE", "pointerToAuthorizationNode", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("A:ADD", "R:REINSTATE", "D:DELETE", "C:CHANGE"), true));
    list.add(new FileManDD.FieldSpec("4", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AUTH. FROM DATE CHANGED", "authFromDateChanged", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "SHORT TERM MRA", "shortTermMra", "SET_OF_CODES", "0", "7", "", List.of("Y:yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_161_26_0(list);
    return new FileManDD.FileSchema("161.26", "FEE BASIS PATIENT MRA", "^FBAA(161.26,", List.copyOf(list));
  }

  private static void addFields_161_27_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SHORT DESCRIPTION", "shortDescription", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_27() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_27_0(list);
    return new FileManDD.FileSchema("161.27", "FEE BASIS SUSPENSION", "^FBAA(161.27,", List.copyOf(list));
  }

  private static void addFields_161_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF LETTER", "typeOfLetter", "SET_OF_CODES", "0", "2", "", List.of("1:UNAUTHORIZED CLAIM"), false));
    list.add(new FileManDD.FieldSpec("1", "BEGINNING OF LETTER", "beginningOfLetter", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "END OF LETTER", "endOfLetter", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_161_3_0(list);
    return new FileManDD.FileSchema("161.3", "FEE BASIS LETTER", "^FBAA(161.3,", List.copyOf(list));
  }

  private static void addFields_161_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROJECT ARCH JUSTIFICATION", "projectArchJustification", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_161_35_0(list);
    return new FileManDD.FileSchema("161.35", "FEE BASIS PROJECT ARCH JUSTIFICATION", "^FBAA(161.35,", List.copyOf(list));
  }

  private static void addFields_161_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "STATION OF JURISDICTION NAME", "stationOfJurisdictionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION ADDRESS LINE 1", "stationAddressLine1", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATION ADDRESS LINE 2", "stationAddressLine2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CITY", "city", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATE", "state", "POINTER", "0", "5", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ZIP", "zip", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.5", "MAIL CODE", "mailCode", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATION TELEPHONE NUMBER", "stationTelephoneNumber", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "APPROVING OFFICIAL FOR 7079", "approvingOfficialFor7079", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "TITLE OF APPROVING OFFICIAL", "titleOfApprovingOfficial", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "MEDICAID DISPENSING FEE", "medicaidDispensingFee", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "NEXT BATCH NUMBER", "nextBatchNumber", "NUMBER", "FBNUM", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "NEXT INVOICE NUMBER", "nextInvoiceNumber", "NUMBER", "FBNUM", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL PAYMENT VENDOR DISPLAY", "medicalPaymentVendorDisplay", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PHARMACY PAYMNT VENDOR DISPLAY", "pharmacyPaymntVendorDisplay", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DEFAULT AUTH. TIME RANGE", "defaultAuthTimeRange", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ASK VENDOR DURING AUTH.", "askVendorDuringAuth", "SET_OF_CODES", "1", "1", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "STATION ADDRESS LINE 3", "stationAddressLine3", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "MAX # PAYMENT LINE ITEMS", "maxPaymentLineItems", "NUMBER", "FBNUM", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.1", "MAX # CH PAYMENT LINES", "maxChPaymentLines", "NUMBER", "FBNUM", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.2", "MAX # CNH PAYMENT LINES", "maxCnhPaymentLines", "NUMBER", "FBNUM", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "*EDIT AUTH. DURING PAYMENT", "editAuthDuringPayment", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*ASK PROGRAM SPECIFIC AUTH.", "askProgramSpecificAuth", "SET_OF_CODES", "1", "6", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "APPROVING OFFICIAL FOR 7078", "approvingOfficialFor7078", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TITLE 7078 APPROVING OFFICIAL", "title7078ApprovingOfficial", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COPIES OF 7078 TO BE PRINTED", "copiesOf7078ToBePrinted", "NUMBER", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "PSA DEFAULT INSTITUTION", "psaDefaultInstitution", "POINTER", "1", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "7078 DEFAULT AUTH SERVICE TEXT", "f28_7078DefaultAuthServiceText", "WORD_PROCESSING", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DATE BATCH PURGE LAST RUN", "dateBatchPurgeLastRun", "DATE_FM", "PURGE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OUTPATIENT MONTHLY LIMITATION", "outpatientMonthlyLimitation", "NUMBER", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "TRANSMISSION HEADER", "transmissionHeader", "STRING", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "TRACK INCOMPLETE UNAUTH CLAIM?", "trackIncompleteUnauthClaim", "SET_OF_CODES", "UC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32.5", "'INITIAL ENTRY' STATUS FOR U/C", "initialEntryStatusForUC", "SET_OF_CODES", "UC", "7", "", List.of("1:ACTIVATE"), false));
    list.add(new FileManDD.FieldSpec("33", "UNAUTHORIZED CLAIM PRINTER", "unauthorizedClaimPrinter", "STRING", "UC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "UNAUTHORIZED CLAIM LETTER", "unauthorizedClaimLetter", "SET_OF_CODES", "UC", "3", "", List.of("A:AUTOMATIC PRINT", "B:BATCH PRINT"), false));
    list.add(new FileManDD.FieldSpec("35", "NUMBER OF COPIES", "numberOfCopies", "NUMBER", "UC", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.5", "PRINT U/C ON LETTERHEAD?", "printUCOnLetterhead", "SET_OF_CODES", "UC", "8", "", List.of("1:Y"), false));
    list.add(new FileManDD.FieldSpec("35.6", "STATION NAME (EDITABLE)", "stationNameEditable", "STRING", "UC", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("35.7", "UC LETTER LINES AFTER CC", "ucLetterLinesAfterCc", "NUMBER", "UC", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "FPPS TRANSMIT START", "fppsTransmitStart", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "FPPS TRANSMIT END", "fppsTransmitEnd", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PROJECT ARCH REMINDER DELAY", "projectArchReminderDelay", "NUMBER", "ARCH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "UNIQUE CLAIM IDENTIFIER SEQ", "uniqueClaimIdentifierSeq", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ALLOW FB PAID TO IB", "allowFbPaidToIb", "SET_OF_CODES", "2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "LAST IPAC NUMBER", "lastIpacNumber", "NUMBER", "IPAC", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(46);
    addFields_161_4_0(list);
    return new FileManDD.FileSchema("161.4", "FEE BASIS SITE PARAMETERS", "^FBAA(161.4,", List.copyOf(list));
  }

  private static void addFields_161_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONTRACT NUMBER", "contractNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("3", "APPLICABLE VENDORS", "applicableVendors", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CHOICE INDICATOR", "choiceIndicator", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "CHOICE PROVIDER AGREEMENT", "choiceProviderAgreement", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_161_43_0(list);
    return new FileManDD.FileSchema("161.43", "FEE BASIS CONTRACT", "^FBAA(161.43,", List.copyOf(list));
  }

  private static void addFields_161_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE #", "file", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OLD IENS", "oldIens", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NEW IENS", "newIens", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_161_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_45_0(list);
    return new FileManDD.FileSchema("161.45", "FEE BASIS PAYMENT MOVES", "^FBAA(161.45,", List.copyOf(list));
  }

  private static void addFields_161_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ASSOCIATED REQUEST", "associatedRequest", "POINTER", "0", "1", "162.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "POINTER", "0", "2", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VETERAN", "veteran", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INITIAL DATE OF CONTACT", "initialDateOfContact", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AUTHORIZATION FROM DATE", "authorizationFromDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF CONTACT", "typeOfContact", "SET_OF_CODES", "0", "6", "", List.of("T:telephone", "P:personal"), true));
    list.add(new FileManDD.FieldSpec("6", "PERSON CONTACTED", "personContacted", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "PHONE # OF PERSON CONTACTED", "phoneOfPersonContacted", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STREET ADDRESS[1] OF CONTACT", "streetAddress1OfContact", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STREET ADDRESS[2] OF CONTACT", "streetAddress2OfContact", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CITY OF CONTACT", "cityOfContact", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATE OF CONTACT", "stateOfContact", "POINTER", "0", "11", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ZIP CODE OF CONTACT", "zipCodeOfContact", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ATTENDING PHYSICIAN", "attendingPhysician", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ATTEND.PHYSICIAN TELEPHONE NO.", "attendPhysicianTelephoneNo", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TENTATIVE DIAGNOSIS", "tentativeDiagnosis", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "INSURANCE TYPE", "insuranceType", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MODE OF TRANSPORTATION", "modeOfTransportation", "POINTER", "1", "3", "392.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "VETERAN HAVE OTHER INSURANCE", "veteranHaveOtherInsurance", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE/TIME OF CONTACT", "dateTimeOfContact", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "APPROVING OFFICIAL", "approvingOfficial", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE/TIME OF ADMISSION", "dateTimeOfAdmission", "DATE_FM", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_161_5_0(list);
    return new FileManDD.FileSchema("161.5", "FEE CH REPORT OF CONTACT", "^FBAA(161.5,", List.copyOf(list));
  }

  private static void addFields_161_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPECIALTY CODE", "specialtyCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_161_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_161_6_0(list);
    return new FileManDD.FileSchema("161.6", "FEE BASIS SPECIALTY CODE", "^FBAA(161.6,", List.copyOf(list));
  }

  private static void addFields_161_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OBLIGATION NUMBER", "obligationNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("B3:MEDICAL PAYMENTS", "B5:HOMETOWN PHARMACY PAYMENTS", "C1:VENDOR FILE ACTIVITIES", "C2:VETERAN MRA ACTIVITIES", "C4:PHARMACY FILE ACTIVITIES", "B2:TRAVEL PAYMENTS", "B9:CH/CNH"), true));
    list.add(new FileManDD.FieldSpec("3", "DATE OPENED", "dateOpened", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CLERK WHO OPENED", "clerkWhoOpened", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "DATE CLERK CLOSED", "dateClerkClosed", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE SUPERVISOR CLOSED", "dateSupervisorClosed", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SUPERVISOR WHO CERTIFIED", "supervisorWhoCertified", "POINTER", "0", "7", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "TOTAL DOLLARS", "totalDollars", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "INVOICE COUNT", "invoiceCount", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PAYMENT LINE COUNT", "paymentLineCount", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "STATUS", "status", "SET_OF_CODES", "ST", "1", "", List.of("C:CLERK CLOSED", "S:SUPERVISOR CLOSED", "O:OPEN", "T:TRANSMITTED", "F:CENTRAL FEE ACCEPTED", "V:VOUCHERED", "P:FORWARDED TO PRICER", "A:ASSIGNED PRICE", "R:REVIEWED AFTER PRICER"), true));
    list.add(new FileManDD.FieldSpec("12", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE FINALIZED", "dateFinalized", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PERSON WHO COMPLETED", "personWhoCompleted", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REJECTS PENDING", "rejectsPending", "SET_OF_CODES", "0", "17", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "STATION NUMBER", "stationNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CONTRACT HOSPITAL BATCH", "contractHospitalBatch", "SET_OF_CODES", "0", "15", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("18", "BATCH EXEMPT", "batchExempt", "SET_OF_CODES", "0", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "STATISTICAL BATCH", "statisticalBatch", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "FINALIZED WITH VISTA", "finalizedWithVista", "SET_OF_CODES", "1", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "VOUCHER MSG DATE", "voucherMsgDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "VOUCHER MSG ACK STATUS", "voucherMsgAckStatus", "SET_OF_CODES", "1", "3", "", List.of("P:PENDING", "E:ERROR", "A:ACKNOWLEDGED"), false));
    list.add(new FileManDD.FieldSpec("23", "STATUS SET TO RETRANSMIT BY", "statusSetToRetransmitBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "STATUS SET TO RETRANSMIT DATE", "statusSetToRetransmitDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TRANSMITTED BATCH WAS REJECTED", "transmittedBatchWasRejected", "SET_OF_CODES", "1", "6", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_161_7_0(list);
    return new FileManDD.FileSchema("161.7", "FEE BASIS BATCH", "^FBAA(161.7,", List.copyOf(list));
  }

  private static void addFields_161_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CENTRAL FEE SYSTEM IDENTIFIER", "centralFeeSystemIdentifier", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE?", "active", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_8_0(list);
    return new FileManDD.FileSchema("161.8", "FEE BASIS PROGRAM", "^FBAA(161.8,", List.copyOf(list));
  }

  private static void addFields_161_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE REPORTED TO AUSTIN", "codeReportedToAustin", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_161_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_81_0(list);
    return new FileManDD.FileSchema("161.81", "FEE BASIS PARTICIPATION CODE", "^FBAA(161.81,", List.copyOf(list));
  }

  private static void addFields_161_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FEE PROGRAM ASSOCIATED WITH", "feeProgramAssociatedWith", "POINTER", "0", "2", "161.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AUSTIN CODE", "austinCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LTC COPAY TYPE", "ltcCopayType", "SET_OF_CODES", "0", "4", "", List.of("1:LTC SERVICE IS A SUBJECT FOR LTC-COPAY", "2:LTC SERVICE IS EXEMPT FROM LTC-COPAY", "3:ALL OTHER LTC SERVICES"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_161_82_0(list);
    return new FileManDD.FileSchema("161.82", "FEE BASIS PURPOSE OF VISIT", "^FBAA(161.82,", List.copyOf(list));
  }

  private static void addFields_161_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CARD NUMBER CHANGED", "dateTimeCardNumberChanged", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_161_83_0(list);
    return new FileManDD.FileSchema("161.83", "FEE BASIS ID CARD AUDIT", "^FBAA(161.83,", List.copyOf(list));
  }

  private static void addFields_161_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROGRAM", "program", "SET_OF_CODES", "0", "2", "", List.of("3:OUTPATIENT", "9:INPATIENT"), false));
    list.add(new FileManDD.FieldSpec(".03", "FB INTERNAL CONTROL NUMBER", "fbInternalControlNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PROCESS DATE", "processDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LI NUMBER", "liNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "0", "6", "", List.of("V:VENDOR", "A:ATTENDING", "O:OPERATING", "R:RENDERING", "S:SERVICING", "F:REFERRING", "L:LI RENDERING"), false));
    list.add(new FileManDD.FieldSpec(".07", "IB NON/OTHER PROVIDER", "ibNonOtherProvider", "POINTER", "0", "7", "355.93", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NPI ADDED", "npiAdded", "SET_OF_CODES", "0", "8", "", List.of("0:NO NPI UPDATES ATTEMPTED", "1:NPI DATA INVALID", "2:NPI MATCHED ACTIVE, NO UPDATES", "3:NPI MATCHED INACTIVE, NO UPDATES", "4:NPI MATCHED ACTIVE, IB UPDATED", "5:NPI NEW, IB RECORD CREATED"), false));
    list.add(new FileManDD.FieldSpec(".09", "TAXONOMY ADDED", "taxonomyAdded", "SET_OF_CODES", "0", "9", "", List.of("0:NO TXY UPDATES ATTEMPTED", "1:TXY CODE NOT FOUND IN 8932.1", "2:MATCHED PRIMARY, NO UPDATES", "3:MATCHED NON-PRIMARY, IB TXY UPDATES", "4:NEW, IB TXY ENTRY CREATED"), false));
  }

  private static FileManDD.FileSchema buildSchema_161_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_161_9_0(list);
    return new FileManDD.FileSchema("161.9", "FEE BASIS PAID TO IB", "^FB(161.9,", List.copyOf(list));
  }

  private static void addFields_161_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS EFFECTIVE DATE", "statusEffectiveDate", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION EFFECTIVE DATE", "descriptionEffectiveDate", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ASSOCIATED SUSPEND CODE", "associatedSuspendCode", "POINTER", "0", "2", "161.27", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUSPENSION DESCRIPTION", "suspensionDescription", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REMITTANCE REMARK", "remittanceRemark", "MULTIPLE", "RARC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CORE SCENARIO", "coreScenario", "SET_OF_CODES", "0", "3", "", List.of("1:Incorrect Documentation", "2:Incorrect Claim Data", "3:Billed Service Not Covered", "4:Benefit for Service Not Payable"), false));
    list.add(new FileManDD.FieldSpec("7", "ADJUSTMENT GROUP", "adjustmentGroup", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_161_91_0(list);
    return new FileManDD.FileSchema("161.91", "ADJUSTMENT REASON", "^FB(161.91,", List.copyOf(list));
  }

  private static void addFields_161_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS EFFECTIVE DATE", "statusEffectiveDate", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION EFFECTIVE DATE", "descriptionEffectiveDate", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_92_0(list);
    return new FileManDD.FileSchema("161.92", "ADJUSTMENT GROUP", "^FB(161.92,", List.copyOf(list));
  }

  private static void addFields_161_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS EFFECTIVE DATE", "statusEffectiveDate", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION EFFECTIVE DATE", "descriptionEffectiveDate", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADJUSTMENT GROUP", "adjustmentGroup", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_161_93_0(list);
    return new FileManDD.FileSchema("161.93", "REMITTANCE REMARK", "^FB(161.93,", List.copyOf(list));
  }

  private static void addFields_161_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_161_94_0(list);
    return new FileManDD.FileSchema("161.94", "PRESENT ON ADMISSION", "^FB(161.94,", List.copyOf(list));
  }

  private static void addFields_161_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "POINTER", "0", "2", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FISCAL YEAR", "fiscalYear", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("N:NEW", "A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SHARING AGREEMENT NO.", "sharingAgreementNo", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CUSTOMER ALC", "customerAlc", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "RECEIVER TAS", "receiverTas", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.5", "SENDER TAS", "senderTas", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "AGENCY FIELD STATION NUMBER", "agencyFieldStationNumber", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "OBLIGATING DOCUMENT NO.", "obligatingDocumentNo", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "STATION CONTACT NAME", "stationContactName", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "STATION CONTACT PHONE", "stationContactPhone", "STRING", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "STATION CONTACT EMAIL", "stationContactEmail", "STRING", "2", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "COMPLETE LINE OF ACCOUNTING", "completeLineOfAccounting", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "DESC. OF GOODS & SERVICES", "descOfGoodsServices", "STRING", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "MISCELLANEOUS INFO (1)", "miscellaneousInfo1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MISCELLANEOUS INFO (2)", "miscellaneousInfo2", "STRING", "6", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_161_95_0(list);
    return new FileManDD.FileSchema("161.95", "IPAC VENDOR AGREEMENT FILE", "^FBAA(161.95,", List.copyOf(list));
  }

  private static void addFields_161_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IPAC VENDOR AGREEMENT", "ipacVendorAgreement", "POINTER", "0", "2", "161.95", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "IPAC VENDOR AGREEMENT ID", "ipacVendorAgreementId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACTION", "action", "SET_OF_CODES", "0", "4", "", List.of("A:ADD", "C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("P:PENDING", "T:TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("5", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_161_96_0(list);
    return new FileManDD.FileSchema("161.96", "IPAC VENDOR AGREEMENT MRA", "^FBAA(161.96,", List.copyOf(list));
  }

  private static void addFields_161_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_161_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_161_99_0(list);
    return new FileManDD.FileSchema("161.99", "FEE BASIS PAYMENT REJECT CODE", "^FBAA(161.99,", List.copyOf(list));
  }

  private static void addFields_162_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "VENDOR", "vendor", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TRAVEL PAYMENT DATE", "travelPaymentDate", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DATE OF PURGE", "dateOfPurge", "MULTIPLE", "PURGE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_162_0(list);
    return new FileManDD.FileSchema("162", "FEE BASIS PAYMENT", "^FBAAC(", List.copyOf(list));
  }

  private static void addFields_162_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE CORRECT INVOICE RECV'D", "dateCorrectInvoiceRecvD", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "DATE INVOICE ENTERED", "dateInvoiceEntered", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA ENTRY CLERK", "dataEntryClerk", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VENDOR", "vendor", "POINTER", "0", "4", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.1", "CHAIN STORE", "chainStore", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRESCRIPTION NUMBER", "prescriptionNumber", "MULTIPLE", "RX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INVOICE STATUS", "invoiceStatus", "SET_OF_CODES", "0", "5", "", List.of("1:PENDING PHARMACY DETERMINATION", "2:PENDING MAS COMPLETION", "3:PENDING PAYMENT PROCESS", "4:COMPLETED"), true));
    list.add(new FileManDD.FieldSpec("6", "TOTAL AMOUNT CLAIMED", "totalAmountClaimed", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL AMOUNT PAID", "totalAmountPaid", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TOTAL LINE COUNT", "totalLineCount", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "GENERIC DRUG NAME STATUS", "genericDrugNameStatus", "SET_OF_CODES", "0", "10", "", List.of("P:PENDING"), false));
    list.add(new FileManDD.FieldSpec("10", "BATCH ASSIGNED", "batchAssigned", "POINTER", "0", "11", "161.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PAID TO DATE", "paidToDate", "NUMBER", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "VENDOR INVOICE DATE", "vendorInvoiceDate", "DATE_FM", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "FPPS CLAIM ID", "fppsClaimId", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "IPAC VENDOR AGREEMENT", "ipacVendorAgreement", "POINTER", "0", "23", "161.95", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_162_1_0(list);
    return new FileManDD.FileSchema("162.1", "FEE BASIS PHARMACY INVOICE", "^FBAA(162.1,", List.copyOf(list));
  }

  private static void addFields_162_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "POINTER", "0", "2", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PERSON WHO CALLED", "personWhoCalled", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VETERAN", "veteran", "POINTER", "0", "4", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.5", "DATE/TIME OF ADMISSION", "dateTimeOfAdmission", "DATE_FM", "0", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "AUTHORIZED FROM DATE/TIME", "authorizedFromDateTime", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ATTENDING PHYSICIAN", "attendingPhysician", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "ATTEN.PHYSICIAN PHONE NUMBER", "attenPhysicianPhoneNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER ENTERING NOTIFICATION", "userEnteringNotification", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LEGAL ENTITLEMENT", "legalEntitlement", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE OF LEGAL DETERMINATION", "dateOfLegalDetermination", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USER ENTERING LEGAL DETERM.", "userEnteringLegalDeterm", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MEDICAL ENTITLEMENT", "medicalEntitlement", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE OF MEDICAL DETERMINATION", "dateOfMedicalDetermination", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER ENTERING MEDICAL DETERM.", "userEnteringMedicalDeterm", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SUSPENSE CODE", "suspenseCode", "POINTER", "0", "16", "161.27", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DESCRIPTION OF SUSPENSION", "descriptionOfSuspension", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ASSOCIATED 7078", "associated7078", "POINTER", "0", "17", "162.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "REFERRING PROVIDER", "referringProvider", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "REQUEST STATUS", "requestStatus", "SET_OF_CODES", "0", "15", "", List.of("1:PENDING ENTITLEMENT", "2:PENDING PHYSICIAN CONTACT", "3:COMPLETE"), true));
    list.add(new FileManDD.FieldSpec("292", "USER AUDIT", "userAudit", "MULTIPLE", "LOG1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_162_2_0(list);
    return new FileManDD.FileSchema("162.2", "FEE NOTIFICATION/REQUEST", "^FBAA(162.2,", List.copyOf(list));
  }

  private static void addFields_162_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VETERAN", "veteran", "POINTER", "0", "2", "161", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVITY TYPE", "activityType", "SET_OF_CODES", "0", "3", "", List.of("A:ADMISSION", "T:TRANSFER", "D:DISCHARGE"), false));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE ADMISSION", "activeAdmission", "SET_OF_CODES", "0", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "ASSOCIATED ADMISSION", "associatedAdmission", "POINTER", "0", "5", "162.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ADMISSION TYPE", "admissionType", "SET_OF_CODES", "0", "6", "", List.of("1:AFTER RE-HOSPITALIZATION > 15 DAYS", "2:TRANSFER FROM OTHER CNH", "3:FROM ASIH < 15 DAYS", "4:ALL OTHER"), true));
    list.add(new FileManDD.FieldSpec("6", "TRANSFER TYPE", "transferType", "SET_OF_CODES", "0", "7", "", List.of("1:TO AUTHORIZED ABSENCE", "2:TO UN-AUTHORIZED ABSENCE", "3:TO ASIH", "4:FROM AUTHORIZED ABSENCE", "5:FROM UN-AUTHORIZED ABSENCE", "6:FROM ASIH < 15 DAYS"), true));
    list.add(new FileManDD.FieldSpec("7", "DISCHARGE TYPE", "dischargeType", "SET_OF_CODES", "0", "8", "", List.of("1:REGULAR", "2:DEATH", "3:TRANSFER TO OTHER CNH", "4:ASIH", "5:DEATH WHILE ASIH", "6:REGULAR - PRIVATE PAY"), false));
    list.add(new FileManDD.FieldSpec("8", "NURSING HOME", "nursingHome", "POINTER", "0", "9", "161.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ASSOCIATED AUTHORIZATION", "associatedAuthorization", "NUMBER", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_162_3_0(list);
    return new FileManDD.FileSchema("162.3", "FEE CNH ACTIVITY", "^FBAACNH(", List.copyOf(list));
  }

  private static void addFields_162_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".013", "USER WHO CANCELLED", "userWhoCancelled", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".014", "DATE CANCELLED", "dateCancelled", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "FEE PROGRAM", "feeProgram", "POINTER", "0", "11", "161.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VETERAN", "veteran", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "AUTHORIZATION FROM DATE", "authorizationFromDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DATE OF ADMISSION", "dateOfAdmission", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AUTHORIZATION TO DATE", "authorizationToDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "DATE OF DISCHARGE", "dateOfDischarge", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AUTHORITY", "authority", "POINTER", "0", "6", "43.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "ESTIMATED AMOUNT", "estimatedAmount", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "AUTHORIZED SERVICES", "authorizedServices", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "USER ENTERING", "userEntering", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("C:COMPLETE", "I:INCOMPLETE", "DC:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("10", "DATE OF ISSUE", "dateOfIssue", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REASON FOR PENDING DISPOSITION", "reasonForPendingDisposition", "SET_OF_CODES", "0", "12", "", List.of("1:FOLLOW-UP/NOT STABLE", "2:AWAITING DISCHARGE/TRANSFER"), false));
    list.add(new FileManDD.FieldSpec("15", "REFERRING PROVIDER", "referringProvider", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REFERRING PROVIDER NPI", "referringProviderNpi", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "USER AUDIT", "userAudit", "MULTIPLE", "LOG1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_162_4_0(list);
    return new FileManDD.FileSchema("162.4", "VA FORM 10-7078", "^FB7078(", List.copyOf(list));
  }

  private static void addFields_162_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVOICE DATE RECEIVED", "invoiceDateReceived", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VENDOR", "vendor", "POINTER", "0", "3", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VETERAN", "veteran", "POINTER", "0", "4", "161", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ASSOCIATED 7078/583", "associated7078583", "POINTER", "0", "5", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TREATMENT FROM DATE", "treatmentFromDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TREATMENT TO DATE", "treatmentToDate", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "DISCHARGE TYPE CODE", "dischargeTypeCode", "POINTER", "0", "21", "162.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.6", "BILLED CHARGES", "billedCharges", "NUMBER", "0", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.7", "PAYMENT BY MEDICARE/FED AGENCY", "paymentByMedicareFedAgency", "STRING", "0", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "AMOUNT CLAIMED", "amountClaimed", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "AMOUNT PAID", "amountPaid", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "AMOUNT SUSPENDED", "amountSuspended", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUSPEND CODE", "suspendCode", "POINTER", "0", "11", "161.27", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FEE PROGRAM", "feeProgram", "POINTER", "0", "12", "161.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "PAYMENT TYPE CODE", "paymentTypeCode", "SET_OF_CODES", "0", "13", "", List.of("R:REIMBURSEMENT", "V:VENDOR", "S:STATISTICAL", "SR:STAT-REIMBURSEMENT"), false));
    list.add(new FileManDD.FieldSpec("13", "REJECT STATUS", "rejectStatus", "SET_OF_CODES", "FBREJ", "1", "", List.of("P:REJECTED, PENDING ACTION", "C:REJECTED, COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("14", "REJECT REASON", "rejectReason", "STRING", "FBREJ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OLD BATCH NUMBER", "oldBatchNumber", "POINTER", "FBREJ", "3", "161.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.3", "INTERFACE REJECT", "interfaceReject", "SET_OF_CODES", "FBREJ", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15.6", "REJECT CODE", "rejectCode", "MULTIPLE", "FBREJC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "VOID PAYMENT", "voidPayment", "SET_OF_CODES", "0", "14", "", List.of("VP:VOIDED PAYMENT"), false));
    list.add(new FileManDD.FieldSpec("16.5", "REASON FOR VOIDED PAYMENT", "reasonForVoidedPayment", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SUPERVISOR WHO VOIDED", "supervisorWhoVoided", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DESCRIPTION OF SUSPENSION", "descriptionOfSuspension", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE FINALIZED", "dateFinalized", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BATCH NUMBER", "batchNumber", "POINTER", "0", "17", "161.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PURPOSE OF VISIT", "purposeOfVisit", "POINTER", "0", "18", "161.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PATIENT TYPE CODE", "patientTypeCode", "SET_OF_CODES", "0", "19", "", List.of("00:SURGICAL", "10:MEDICAL", "60:HOME NURSING SERVICE", "85:PSYCHIATRIC-CONTRACT", "86:PSYCHIATRIC", "95:NEUROLOGICAL-CONTRACT", "96:NEUROLOGICAL"), false));
    list.add(new FileManDD.FieldSpec("23", "PRIMARY SERVICE FACILITY", "primaryServiceFacility", "POINTER", "0", "20", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DISCHARGE DRG", "dischargeDrg", "POINTER", "0", "24", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "DRG WEIGHT", "drgWeight", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "RESUBMISSION", "resubmission", "SET_OF_CODES", "0", "25", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26", "NVH PRICER AMOUNT", "nvhPricerAmount", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ICD1", "icd1", "POINTER", "DX", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "POA1", "poa1", "POINTER", "POA", "1", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ICD2", "icd2", "POINTER", "DX", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.02", "POA2", "poa2", "POINTER", "POA", "2", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ICD3", "icd3", "POINTER", "DX", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.02", "POA3", "poa3", "POINTER", "POA", "3", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ICD4", "icd4", "POINTER", "DX", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.02", "POA4", "poa4", "POINTER", "POA", "4", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ICD5", "icd5", "POINTER", "DX", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.02", "POA5", "poa5", "POINTER", "POA", "5", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ICD6", "icd6", "POINTER", "DX", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.02", "POA6", "poa6", "POINTER", "POA", "6", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.1", "ICD7", "icd7", "POINTER", "DX", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.12", "POA7", "poa7", "POINTER", "POA", "7", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.2", "ICD8", "icd8", "POINTER", "DX", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.22", "POA8", "poa8", "POINTER", "POA", "8", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.3", "ICD9", "icd9", "POINTER", "DX", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.32", "POA9", "poa9", "POINTER", "POA", "9", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.4", "ICD10", "icd10", "POINTER", "DX", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.42", "POA10", "poa10", "POINTER", "POA", "10", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.5", "ICD11", "icd11", "POINTER", "DX", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.52", "POA11", "poa11", "POINTER", "POA", "11", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.6", "ICD12", "icd12", "POINTER", "DX", "12", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.62", "POA12", "poa12", "POINTER", "POA", "12", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.7", "ICD13", "icd13", "POINTER", "DX", "13", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.72", "POA13", "poa13", "POINTER", "POA", "13", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.8", "ICD14", "icd14", "POINTER", "DX", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.82", "POA14", "poa14", "POINTER", "POA", "14", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.9", "ICD15", "icd15", "POINTER", "DX", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.92", "POA15", "poa15", "POINTER", "POA", "15", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ICD16", "icd16", "POINTER", "DX", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.02", "POA16", "poa16", "POINTER", "POA", "16", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.1", "ICD17", "icd17", "POINTER", "DX", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.12", "POA17", "poa17", "POINTER", "POA", "17", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.2", "ICD18", "icd18", "POINTER", "DX", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.22", "POA18", "poa18", "POINTER", "POA", "18", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.3", "ICD19", "icd19", "POINTER", "DX", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.32", "POA19", "poa19", "POINTER", "POA", "19", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.4", "ICD20", "icd20", "POINTER", "DX", "20", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.42", "POA20", "poa20", "POINTER", "POA", "20", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.5", "ICD21", "icd21", "POINTER", "DX", "21", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.52", "POA21", "poa21", "POINTER", "POA", "21", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.6", "ICD22", "icd22", "POINTER", "DX", "22", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.62", "POA22", "poa22", "POINTER", "POA", "22", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.7", "ICD23", "icd23", "POINTER", "DX", "23", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.72", "POA23", "poa23", "POINTER", "POA", "23", "161.94", List.of(), false));
  }

  private static void addFields_162_5_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("36.8", "ICD24", "icd24", "POINTER", "DX", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.82", "POA24", "poa24", "POINTER", "POA", "24", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.9", "ICD25", "icd25", "POINTER", "DX", "25", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.92", "POA25", "poa25", "POINTER", "POA", "25", "161.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "POINTER", "5", "9", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("40", "PROC1", "proc1", "POINTER", "PROC", "1", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PROC2", "proc2", "POINTER", "PROC", "2", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PROC3", "proc3", "POINTER", "PROC", "3", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROC4", "proc4", "POINTER", "PROC", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PROC5", "proc5", "POINTER", "PROC", "5", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.06", "PROC6", "proc6", "POINTER", "PROC", "6", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.07", "PROC7", "proc7", "POINTER", "PROC", "7", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.08", "PROC8", "proc8", "POINTER", "PROC", "8", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.09", "PROC9", "proc9", "POINTER", "PROC", "9", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.1", "PROC10", "proc10", "POINTER", "PROC", "10", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.11", "PROC11", "proc11", "POINTER", "PROC", "11", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.12", "PROC12", "proc12", "POINTER", "PROC", "12", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.13", "PROC13", "proc13", "POINTER", "PROC", "13", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.14", "PROC14", "proc14", "POINTER", "PROC", "14", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.15", "PROC15", "proc15", "POINTER", "PROC", "15", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.16", "PROC16", "proc16", "POINTER", "PROC", "16", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.17", "PROC17", "proc17", "POINTER", "PROC", "17", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.18", "PROC18", "proc18", "POINTER", "PROC", "18", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.19", "PROC19", "proc19", "POINTER", "PROC", "19", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.2", "PROC20", "proc20", "POINTER", "PROC", "20", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.21", "PROC21", "proc21", "POINTER", "PROC", "21", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.22", "PROC22", "proc22", "POINTER", "PROC", "22", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.23", "PROC23", "proc23", "POINTER", "PROC", "23", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.24", "PROC24", "proc24", "POINTER", "PROC", "24", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.25", "PROC25", "proc25", "POINTER", "PROC", "25", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DATE PAID", "datePaid", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "VENDOR INVOICE DATE", "vendorInvoiceDate", "DATE_FM", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("47", "PROMPT PAY TYPE", "promptPayType", "SET_OF_CODES", "2", "3", "", List.of("1:MONEY MANAGED"), false));
    list.add(new FileManDD.FieldSpec("48", "CHECK NUMBER", "checkNumber", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REASON CODE", "reasonCode", "POINTER", "2", "6", "162.95", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CANCELLATION ACTIVITY", "cancellationActivity", "SET_OF_CODES", "2", "7", "", List.of("R:WILL BE REPLACED", "C:WILL BE REISSUED", "X:WILL NOT BE REISSUED"), false));
    list.add(new FileManDD.FieldSpec("52", "DISBURSED AMOUNT", "disbursedAmount", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "INTEREST AMOUNT", "interestAmount", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COVERED DAYS", "coveredDays", "NUMBER", "2", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55", "PATIENT CONTROL NUMBER", "patientControlNumber", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "FPPS CLAIM ID", "fppsClaimId", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "FPPS LINE ITEM", "fppsLineItem", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ADJUSTMENT", "adjustment", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "REMITTANCE REMARK", "remittanceRemark", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CONTRACT", "contract", "POINTER", "5", "8", "161.43", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ROUTING NUMBER", "routingNumber", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "ACCOUNT NUMBER", "accountNumber", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "FINANCIAL INSTITUTION", "financialInstitution", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ATTENDING PROV NAME", "attendingProvName", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "ATTENDING PROV NPI", "attendingProvNpi", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "ATTENDING PROV TAXONOMY CODE", "attendingProvTaxonomyCode", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "OPERATING PROV NAME", "operatingProvName", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "OPERATING PROV NPI", "operatingProvNpi", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "RENDERING PROV NAME", "renderingProvName", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RENDERING PROV NPI", "renderingProvNpi", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "RENDERING PROV TAXONOMY CODE", "renderingProvTaxonomyCode", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "SERVICING PROV NAME", "servicingProvName", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "SERVICING PROV NPI", "servicingProvNpi", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "REFERRING PROV NAME", "referringProvName", "STRING", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "REFERRING PROV NPI", "referringProvNpi", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "LINE ITEM RENDERING PROV", "lineItemRenderingProv", "MULTIPLE", "RPROV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SERVICING FACILITY ADDRESS", "servicingFacilityAddress", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SERVICING FACILITY CITY", "servicingFacilityCity", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "SERVICING FACILITY STATE", "servicingFacilityState", "POINTER", "5", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "SERVICING FACILITY ZIP", "servicingFacilityZip", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "UNIQUE CLAIM IDENTIFIER", "uniqueClaimIdentifier", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "DoD INVOICE NUMBER", "dodInvoiceNumber", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "IPAC VENDOR AGREEMENT", "ipacVendorAgreement", "POINTER", "5", "10", "161.95", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "AUTHORIZATION NUMBER", "authorizationNumber", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "CLAIM LEVEL ALLOWED AMOUNT", "claimLevelAllowedAmount", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PAYMENT METHODOLOGY", "paymentMethodology", "POINTER", "2", "16", "163.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "ATTACHMENT ID", "attachmentId", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(153);
    addFields_162_5_0(list);
    addFields_162_5_1(list);
    return new FileManDD.FileSchema("162.5", "FEE BASIS INVOICE", "^FBAAI(", List.copyOf(list));
  }

  private static void addFields_162_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_162_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_162_6_0(list);
    return new FileManDD.FileSchema("162.6", "FEE BASIS DISPOSITION CODE", "^FBAA(162.6,", List.copyOf(list));
  }

  private static void addFields_162_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE CLAIM RECEIVED", "dateClaimReceived", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "FEE PROGRAM", "feeProgram", "POINTER", "0", "2", "161.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "POINTER", "0", "3", "161.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VETERAN", "veteran", "POINTER", "0", "4", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TREATMENT FROM DATE", "treatmentFromDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TREATMENT TO DATE", "treatmentToDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DIAGNOSIS", "diagnosis", "STRING", "DX", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ICD DIAGNOSIS", "icdDiagnosis", "POINTER", "DX", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRIMARY SERVICE FACILITY", "primaryServiceFacility", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE VALID CLAIM RECEIVED", "dateValidClaimReceived", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "AMOUNT CLAIMED", "amountClaimed", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PATIENT TYPE CODE", "patientTypeCode", "SET_OF_CODES", "0", "10", "", List.of("00:SURGICAL", "10:MEDICAL", "86:PSYCHIATRIC"), true));
    list.add(new FileManDD.FieldSpec("10", "DISPOSITION", "disposition", "POINTER", "0", "11", "162.91", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "DISPOSITION REMARKS", "dispositionRemarks", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.6", "APPEAL DISPOSITION REMARKS", "appealDispositionRemarks", "WORD_PROCESSING", "A1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.7", "COVA DISPOSITION REMARKS", "covaDispositionRemarks", "WORD_PROCESSING", "A2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE OF DISPOSITION", "dateOfDisposition", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "AUTHORIZED FROM DATE", "authorizedFromDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AUTHORIZED TO DATE", "authorizedToDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AMOUNT APPROVED", "amountApproved", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REASON FOR DISAPPROVAL", "reasonForDisapproval", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*DISPOSITON DESCRIPTION", "dispositonDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "*REASON FOR PENDING", "reasonForPending", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PRINT LETTER?", "printLetter", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("19.5", "DATE LETTER SENT", "dateLetterSent", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "DATE REQ INFO SENT", "dateReqInfoSent", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MASTER CLAIM", "masterClaim", "POINTER", "0", "20", "162.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "REOPEN CLAIM DATE", "reopenClaimDate", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE OF ORIGINAL DISPOSITION", "dateOfOriginalDisposition", "DATE_FM", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CLAIM SUBMITTED BY", "claimSubmittedBy", "POINTER", "0", "23", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "STATUS", "status", "POINTER", "0", "24", "162.92", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "DATE OF CURRENT STATUS", "dateOfCurrentStatus", "DATE_FM", "0", "25", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "EXPIRATION DATE OF CLAIM", "expirationDateOfClaim", "DATE_FM", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.5", "EXTENSIONS", "extensions", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ENTERED/LAST EDITED BY", "enteredLastEditedBy", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "DATE ENTERED/LAST EDITED", "dateEnteredLastEdited", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DISCHARGE TYPE", "dischargeType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUTHORIZATION", "authorization", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "38 U.S.C. 1725", "f31_38USC1725", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "FPPS CLAIM ID", "fppsClaimId", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "NOTICE OF DISAGREEMENT RECV'D", "noticeOfDisagreementRecvD", "DATE_FM", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "STATEMENT OF THE CASE ISSUED", "statementOfTheCaseIssued", "DATE_FM", "A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DATE SUBSTANTIVE APPEAL RECV'D", "dateSubstantiveAppealRecvD", "DATE_FM", "A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "DATE APPEAL DISPOSITIONED", "dateAppealDispositioned", "DATE_FM", "A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "DATE APPEALED TO COVA", "dateAppealedToCova", "DATE_FM", "A", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "DATE COVA APPEAL DISPOSITIONED", "dateCovaAppealDispositioned", "DATE_FM", "A", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "USER AUDIT", "userAudit", "MULTIPLE", "LOG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("293", "DATA AUDIT", "dataAudit", "MULTIPLE", "LOG2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_162_7_0(list);
    return new FileManDD.FileSchema("162.7", "FEE BASIS UNAUTHORIZED CLAIMS", "^FB583(", List.copyOf(list));
  }

  private static void addFields_162_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE INFORMATION REQUESTED", "dateInformationRequested", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "UNAUTHORIZED CLAIM", "unauthorizedClaim", "POINTER", "0", "2", "162.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INFORMATION REQUESTED", "informationRequested", "POINTER", "0", "3", "162.93", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COMMENTS", "comments", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE INFORMATION RECEIVED", "dateInformationReceived", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "RECEIVED BY", "receivedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REQUESTED BY", "requestedBy", "POINTER", "0", "7", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_162_8_0(list);
    return new FileManDD.FileSchema("162.8", "FEE BASIS UNAUTHORIZED CLAIMS PENDING INFO", "^FBAA(162.8,", List.copyOf(list));
  }

  private static void addFields_162_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DISPOSITION", "disposition", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "1725 DESCRIPTION", "f2_1725Description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADDITIONAL DESCRIPTION", "additionalDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_162_91_0(list);
    return new FileManDD.FileSchema("162.91", "FEE BASIS UNAUTHORIZED CLAIMS DISPOSITIONS", "^FB(162.91,", List.copyOf(list));
  }

  private static void addFields_162_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "DAYS PRIOR EXPIRATION", "daysPriorExpiration", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS ORDER", "statusOrder", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "LETTER", "letter", "POINTER", "0", "5", "161.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "1725 LETTER", "f_06_1725Letter", "POINTER", "0", "6", "161.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DAYS PRIOR 1725 EXPIRATION", "daysPrior1725Expiration", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_162_92_0(list);
    return new FileManDD.FileSchema("162.92", "FEE BASIS UNAUTHORIZED CLAIMS STATUS", "^FB(162.92,", List.copyOf(list));
  }

  private static void addFields_162_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "POSTSCRIPT", "postscript", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_162_93_0(list);
    return new FileManDD.FileSchema("162.93", "FEE BASIS UNAUTHORIZED REQUESTED INFORMATION", "^FB(162.93,", List.copyOf(list));
  }

  private static void addFields_162_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_162_94_0(list);
    return new FileManDD.FileSchema("162.94", "FEE BASIS UNAUTHORIZED DISAPPROVAL REASONS", "^FB(162.94,", List.copyOf(list));
  }

  private static void addFields_162_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CANCELLATION REASON", "cancellationReason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON CODE", "reasonCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVATION FLAG", "inactivationFlag", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_162_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_162_95_0(list);
    return new FileManDD.FileSchema("162.95", "FEE BASIS CHECK CANCELLATION REASON", "^FB(162.95,", List.copyOf(list));
  }

  private static void addFields_162_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ZIP CODE", "zipCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CALENDAR YEAR", "calendarYear", "MULTIPLE", "CY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_162_96_0(list);
    return new FileManDD.FileSchema("162.96", "FEE BASIS GEOGRAPHIC INDEX", "^FB(162.96,", List.copyOf(list));
  }

  private static void addFields_162_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE-MODIFIER", "cptCodeModifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CONVERSION CATEGORY", "conversionCategory", "POINTER", "0", "2", "162.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CALENDAR YEAR", "calendarYear", "MULTIPLE", "CY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_162_97_0(list);
    return new FileManDD.FileSchema("162.97", "FEE BASIS CPT RVU", "^FB(162.97,", List.copyOf(list));
  }

  private static void addFields_162_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODIFIER RATE LEVEL", "modifierRateLevel", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MODIFIER", "modifier", "MULTIPLE", "M", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_162_98_0(list);
    return new FileManDD.FileSchema("162.98", "FEE BASIS MODIFIER TABLE INDEX", "^FB(162.98,", List.copyOf(list));
  }

  private static void addFields_162_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CATEGORY", "cptCategory", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CALENDAR YEAR", "calendarYear", "MULTIPLE", "CY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_162_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_162_99_0(list);
    return new FileManDD.FileSchema("162.99", "FEE BASIS HCFA CONVERSION", "^FB(162.99,", List.copyOf(list));
  }

  private static void addFields_163_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVOICE NUMBER", "invoiceNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INVOICE FILE NUMBER", "invoiceFileNumber", "SET_OF_CODES", "0", "2", "", List.of("3:162 (OUTP)", "5:162.1 (PHARM)", "9:162.5 (INP)"), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:PENDING", "1:TRANSMITTED", "2:ACKNOWLEDGED"), true));
    list.add(new FileManDD.FieldSpec("3", "MESSAGE ID", "messageId", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MESSAGE DATE/TIME", "messageDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "6", "", List.of("C:CLAIM LEVEL", "L:LINE LEVEL", "X:CANCELLATION"), false));
    list.add(new FileManDD.FieldSpec("6", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE TEXT", "messageText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACK FLAG", "ackFlag", "SET_OF_CODES", "0", "8", "", List.of("A:ACCEPTED", "R:REJECTED"), false));
    list.add(new FileManDD.FieldSpec("9", "ACK DATE/TIME", "ackDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REJECT STATUS", "rejectStatus", "SET_OF_CODES", "0", "10", "", List.of("N:NOT REPORTED", "R:REPORTED"), false));
    list.add(new FileManDD.FieldSpec("11", "REJECT TEXT", "rejectText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_163_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_163_5_0(list);
    return new FileManDD.FileSchema("163.5", "FPPS QUEUED INVOICES", "^FBHL(163.5,", List.copyOf(list));
  }

  private static void addFields_163_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVOICE NUMBER", "invoiceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME CHANGED", "dateTimeChanged", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FILE #", "file", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "IENS", "iens", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FIELD #", "field", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "OLD VALUE", "oldValue", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NEW VALUE", "newValue", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER", "user", "POINTER", "0", "8", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_163_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_163_7_0(list);
    return new FileManDD.FileSchema("163.7", "FEE BASIS FPPS AUDIT", "^FB(163.7,", List.copyOf(list));
  }

  private static void addFields_163_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VA CODE", "vaCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_163_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_163_85_0(list);
    return new FileManDD.FileSchema("163.85", "FEE BASIS VA TYPE OF SERVICE", "^FBAA(163.85,", List.copyOf(list));
  }

  private static void addFields_163_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_163_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_163_98_0(list);
    return new FileManDD.FileSchema("163.98", "FEE BASIS PAYMENT METHODOLOGY", "^FBAA(163.98,", List.copyOf(list));
  }

  private static void addFields_163_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE-MODIFIER", "cptCodeModifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_163_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_163_99_0(list);
    return new FileManDD.FileSchema("163.99", "FEE BASIS FEE SCHEDULE", "^FBAA(163.99,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(162.96) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String zipCode,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "162.96",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (zipCode != null && !zipCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, zipCode);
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
      return new State(id, "FB", 344, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("fb-344-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("fb-344-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("fb-344-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public FB344Entity(EventSourcedEntityContext context) {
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

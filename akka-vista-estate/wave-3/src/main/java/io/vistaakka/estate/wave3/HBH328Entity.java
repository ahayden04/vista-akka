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
 *   Prefix: HBH | Name: HOSPITAL BASED HOME CARE | ^DIC(9.4) IEN: 328 | Wave: 3
 *   Owned FileMan Files: 21 (21 with live ^DD schemas, 110 total ^DD fields) | Primary File: #632 (^HBHC(632,)
 *   Mapped RPCs: 0 | MUMPS Routines: 81
 */
@Component(id = "vista-hbh-328")
public class HBH328Entity extends EventSourcedEntity<HBH328Entity.State, HBH328Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("631.1:^HBHC(631.1,", "631.2:^HBHC(631.2,", "631.3:^HBHC(631.3,", "631.4:^HBHC(631.4,", "631.5:^HBHC(631.5,", "631.6:^HBHC(631.6,", "631.7:^HBHC(631.7,", "631.8:^HBHC(631.8,", "631.9:^HBHC(631.9,", "632:^HBHC(632,", "633:^HBHC(633,", "633.1:^HBHC(633.1,", "633.2:^HBHC(633.2,", "634:^HBHC(634,", "634.1:^HBHC(634.1,", "634.2:^HBHC(634.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "632";
  public static final int DD_FILES_TYPED = 21;
  public static final int DD_FIELDS_TYPED = 110;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("631.1", buildSchema_631_1());
    map.put("631.2", buildSchema_631_2());
    map.put("631.3", buildSchema_631_3());
    map.put("631.4", buildSchema_631_4());
    map.put("631.5", buildSchema_631_5());
    map.put("631.6", buildSchema_631_6());
    map.put("631.7", buildSchema_631_7());
    map.put("631.8", buildSchema_631_8());
    map.put("631.9", buildSchema_631_9());
    map.put("632", buildSchema_632());
    map.put("633", buildSchema_633());
    map.put("633.1", buildSchema_633_1());
    map.put("633.2", buildSchema_633_2());
    map.put("634", buildSchema_634());
    map.put("634.1", buildSchema_634_1());
    map.put("634.2", buildSchema_634_2());
    map.put("634.3", buildSchema_634_3());
    map.put("634.4", buildSchema_634_4());
    map.put("634.5", buildSchema_634_5());
    map.put("634.6", buildSchema_634_6());
    map.put("634.7", buildSchema_634_7());
    return Map.copyOf(map);
  }

  private static void addFields_631_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REJECT/WITHDRAW REASON", "rejectWithdrawReason", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_631_1_0(list);
    return new FileManDD.FileSchema("631.1", "HBHC REJECT/WITHDRAW REASON", "^HBHC(631.1,", List.copyOf(list));
  }

  private static void addFields_631_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_631_2_0(list);
    return new FileManDD.FileSchema("631.2", "HBHC EXPRESSIVE COMMUNICATION", "^HBHC(631.2,", List.copyOf(list));
  }

  private static void addFields_631_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_631_3_0(list);
    return new FileManDD.FileSchema("631.3", "HBHC RECEPTIVE COMMUNICATION", "^HBHC(631.3,", List.copyOf(list));
  }

  private static void addFields_631_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HBHC ID", "hbhcId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROVIDER NAME", "providerName", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DEGREE", "degree", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GRADE/STEP", "gradeStep", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FTEE ON HBHC", "fteeOnHbhc", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HBHC TEAM", "hbhcTeam", "POINTER", "0", "6", "633", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE PROVIDER NUMBER", "inactiveProviderNumber", "SET_OF_CODES", "0", "7", "", List.of("1:Inactive Provider Number"), false));
  }

  private static FileManDD.FileSchema buildSchema_631_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_631_4_0(list);
    return new FileManDD.FileSchema("631.4", "HBHC PROVIDER", "^HBHC(631.4,", List.copyOf(list));
  }

  private static void addFields_631_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_631_5_0(list);
    return new FileManDD.FileSchema("631.5", "HBHC TYPE OF VISIT", "^HBHC(631.5,", List.copyOf(list));
  }

  private static void addFields_631_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "44", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_631_6_0(list);
    return new FileManDD.FileSchema("631.6", "HBHC CLINIC", "^HBHC(631.6,", List.copyOf(list));
  }

  private static void addFields_631_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PERIOD OF SERVICE TEXT", "periodOfServiceText", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_631_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_631_7_0(list);
    return new FileManDD.FileSchema("631.7", "HBHC PERIOD OF SERVICE", "^HBHC(631.7,", List.copyOf(list));
  }

  private static void addFields_631_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "POINTER", "0", "1", "5", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_631_8_0(list);
    return new FileManDD.FileSchema("631.8", "HBHC VALID STATE CODE", "^HBHC(631.8,", List.copyOf(list));
  }

  private static void addFields_631_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PACKAGE NAME", "packageName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST MAIL MESSAGE DATE", "lastMailMessageDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PACKAGE STARTUP DATE", "packageStartupDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NUMBER OF VISIT DAYS TO SCAN", "numberOfVisitDaysToScan", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "HOSPITAL NUMBER", "hospitalNumber", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TRANSMISSION IN PROGRESS FLAG", "transmissionInProgressFlag", "SET_OF_CODES", "0", "6", "", List.of("1:Transmission in Progress"), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSMIT REPORT PRINTER", "transmitReportPrinter", "POINTER", "0", "7", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FILE UPDATE IN PROGRESS FLAG", "fileUpdateInProgressFlag", "SET_OF_CODES", "0", "8", "", List.of("1:File Update in Progress"), false));
    list.add(new FileManDD.FieldSpec("8", "MED FOSTER HOME SANCTION DATE", "medFosterHomeSanctionDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PARENT SITE", "parentSite", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_631_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_631_9_0(list);
    return new FileManDD.FileSchema("631.9", "HBHC SYSTEM PARAMETERS", "^HBHC(631.9,", List.copyOf(list));
  }

  private static void addFields_632_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLINIC NUMBER", "clinicNumber", "POINTER", "0", "3", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROVIDER", "provider", "POINTER", "0", "4", "631.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF VISIT", "typeOfVisit", "POINTER", "0", "5", "631.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CANCELLED APPOINTMENT", "cancelledAppointment", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FORM 4 TRANSMIT STATUS", "form4TransmitStatus", "SET_OF_CODES", "0", "8", "", List.of("C:Record Contains Cancelled Appointment", "F:Record in Transmit File", "N:Record Needs Transmitting", "P:Record Prior to Package Startup Date", "T:Record Transmitted", "O:Record Omitted, Pre-dates 10/1/96 PCE Usage"), false));
    list.add(new FileManDD.FieldSpec("8", "FORM 4 FILED IN HBHC(634) DATE", "form4FiledInHbhc634Date", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FORM 4 BATCH INITIAL MM MSG #", "form4BatchInitialMmMsg", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FORM 4 MAIL MESSAGE DATE", "form4MailMessageDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FORM 4 TRANSMIT FLAG EDIT DATE", "form4TransmitFlagEditDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FORM 4 TRANSMIT FLAG EDIT DUZ", "form4TransmitFlagEditDuz", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FORM 4 RE-TRANS BATCH MM MSG #", "form4ReTransBatchMmMsg", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FORM 4 RE-TRANSMIT DATE", "form4ReTransmitDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "QA INDICATOR", "qaIndicator", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "22", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CPT", "cpt", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DX", "dx", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_632() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_632_0(list);
    return new FileManDD.FileSchema("632", "HBHC VISIT", "^HBHC(632,", List.copyOf(list));
  }

  private static void addFields_633_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_633() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_633_0(list);
    return new FileManDD.FileSchema("633", "HBHC TEAM", "^HBHC(633,", List.copyOf(list));
  }

  private static void addFields_633_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR MESSAGE TEXT", "errorMessageText", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_633_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_633_1_0(list);
    return new FileManDD.FileSchema("633.1", "HBHC ERROR MESSAGES FOR VISITS", "^HBHC(633.1,", List.copyOf(list));
  }

  private static void addFields_633_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OPENED DATE", "openedDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY CAREGIVER NAME", "primaryCaregiverName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MAXIMUM PATIENTS", "maximumPatients", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "BEDBOUND PATIENT MAXIMUM", "bedboundPatientMaximum", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLOSURE DATE", "closureDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VOLUNTARY CLOSURE", "voluntaryClosure", "SET_OF_CODES", "0", "7", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("7", "ADDRESS", "address", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "CITY", "city", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "STATE CODE", "stateCode", "POINTER", "0", "10", "631.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ZIP CODE", "zipCode", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "LICENSE REQUIRED", "licenseRequired", "SET_OF_CODES", "0", "12", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("12", "LICENSE EXPIRATION DATE", "licenseExpirationDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NURSE INSPECTION", "nurseInspection", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SOCIAL WORK INSPECTION", "socialWorkInspection", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DIETITIAN INSPECTION", "dietitianInspection", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FIRE/SAFETY INSPECTION", "fireSafetyInspection", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PHONE NUMBER", "phoneNumber", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "HOME OPERATION TRAINING DATE", "homeOperationTrainingDate", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FIRE/SAFETY TRAINING DATE", "fireSafetyTrainingDate", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MEDICATION MANAGEMENT TRN DATE", "medicationManagementTrnDate", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PERSONAL CARE TRAINING DATE", "personalCareTrainingDate", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "INFECTION CONTROL TRAIN DATE", "infectionControlTrainDate", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "END OF LIFE ISSUES TRAIN DATE", "endOfLifeIssuesTrainDate", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "OTHER TRAINING DATE", "otherTrainingDate", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COUNTY CODE", "countyCode", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "CAREGIVER DATE OF BIRTH", "caregiverDateOfBirth", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "FORM 7 TRANSMIT STATUS", "form7TransmitStatus", "SET_OF_CODES", "12", "1", "", List.of("F:Record in Transmit File", "N:Record Needs Transmitting", "T:Record Transmitted"), false));
    list.add(new FileManDD.FieldSpec("28", "FORM 7 FILED IN HBHC(634)", "form7FiledInHbhc634", "DATE_FM", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "FORM 7 BATCH INITIAL MM MSG #", "form7BatchInitialMmMsg", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FORM 7 MAIL MESSAGE DATE", "form7MailMessageDate", "DATE_FM", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "FORM 7 TRANSMIT FLAG EDIT DATE", "form7TransmitFlagEditDate", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "FORM 7 TRANSMIT FLAG EDIT DUZ", "form7TransmitFlagEditDuz", "POINTER", "12", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "FORM 7 RE-TRANS BATCH MM MSG #", "form7ReTransBatchMmMsg", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FORM 7 RE-TRANSMIT DATE", "form7ReTransmitDate", "DATE_FM", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PARENT SITE", "parentSite", "POINTER", "13", "1", "40.8", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_633_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_633_2_0(list);
    return new FileManDD.FileSchema("633.2", "HBHC MEDICAL FOSTER HOME", "^HBHC(633.2,", List.copyOf(list));
  }

  private static void addFields_634_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMIT RECORD", "transmitRecord", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_634() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_634_0(list);
    return new FileManDD.FileSchema("634", "HBHC TRANSMIT", "^HBHC(634,", List.copyOf(list));
  }

  private static void addFields_634_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HBHC EVALUATION", "hbhcEvaluation", "POINTER", "0", "2", "631", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELDS TO UPDATE", "fieldsToUpdate", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_634_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_634_1_0(list);
    return new FileManDD.FileSchema("634.1", "HBHC EVALUATION/ADMISSION ERROR(S)", "^HBHC(634.1,", List.copyOf(list));
  }

  private static void addFields_634_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HBHC VISIT", "hbhcVisit", "POINTER", "0", "2", "632", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELDS TO UPDATE", "fieldsToUpdate", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR MESSAGE", "errorMessage", "POINTER", "0", "3", "633.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "4", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VISIT DATE", "visitDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CLINIC NUMBER", "clinicNumber", "POINTER", "0", "6", "44", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_634_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_634_2_0(list);
    return new FileManDD.FileSchema("634.2", "HBHC VISIT ERROR(S)", "^HBHC(634.2,", List.copyOf(list));
  }

  private static void addFields_634_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HBHC DISCHARGE", "hbhcDischarge", "POINTER", "0", "2", "631", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELDS 39:48 DR STRING", "fields3948DrString", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FIELDS 49:51 DR STRING", "fields4951DrString", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FIELDS 52:55 DR STRING", "fields5255DrString", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FIELDS 56:59 DR STRING", "fields5659DrString", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FIELDS 60:64 DR STRING", "fields6064DrString", "STRING", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_634_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_634_3_0(list);
    return new FileManDD.FileSchema("634.3", "HBHC DISCHARGE ERROR(S)", "^HBHC(634.3,", List.copyOf(list));
  }

  private static void addFields_634_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CORRECTION TRANSMIT RECORD", "correctionTransmitRecord", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_634_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_634_4_0(list);
    return new FileManDD.FileSchema("634.4", "HBHC FORM 6 CORRECTIONS", "^HBHC(634.4,", List.copyOf(list));
  }

  private static void addFields_634_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_634_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_634_5_0(list);
    return new FileManDD.FileSchema("634.5", "HBHC PSEUDO SSN ERROR(S)", "^HBHC(634.5,", List.copyOf(list));
  }

  private static void addFields_634_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMIT RECORD", "transmitRecord", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSMIT DATE", "transmitDate", "DATE_FM", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_634_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_634_6_0(list);
    return new FileManDD.FileSchema("634.6", "HBHC TRANSMIT HISTORY", "^HBHC(634.6,", List.copyOf(list));
  }

  private static void addFields_634_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEDICAL FOSTER HOME NAME", "medicalFosterHomeName", "POINTER", "0", "1", "633.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELDS TO UPDATE", "fieldsToUpdate", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_634_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_634_7_0(list);
    return new FileManDD.FileSchema("634.7", "HBHC MEDICAL FOSTER HOME ERROR(S)", "^HBHC(634.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(632) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patientName,
      String date,
      String clinicNumber,
      String provider,
      String typeOfVisit,
      String comments,
      String cancelledAppointment,
      String form4TransmitStatus,
      String form4FiledInHbhc634Date,
      String form4BatchInitialMmMsg,
      String form4MailMessageDate,
      String form4TransmitFlagEditDate,
      String form4TransmitFlagEditDuz,
      String form4ReTransBatchMmMsg,
      String form4ReTransmitDate,
      String qaIndicator,
      String outpatientEncounter,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "632",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "22"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patientName);
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, date);
      if (clinicNumber != null && !clinicNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, clinicNumber);
      if (provider != null && !provider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, provider);
      if (typeOfVisit != null && !typeOfVisit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, typeOfVisit);
      if (comments != null && !comments.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, comments);
      if (cancelledAppointment != null && !cancelledAppointment.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, cancelledAppointment);
      if (form4TransmitStatus != null && !form4TransmitStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, form4TransmitStatus);
      if (form4FiledInHbhc634Date != null && !form4FiledInHbhc634Date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, form4FiledInHbhc634Date);
      if (form4BatchInitialMmMsg != null && !form4BatchInitialMmMsg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, form4BatchInitialMmMsg);
      if (form4MailMessageDate != null && !form4MailMessageDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, form4MailMessageDate);
      if (form4TransmitFlagEditDate != null && !form4TransmitFlagEditDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, form4TransmitFlagEditDate);
      if (form4TransmitFlagEditDuz != null && !form4TransmitFlagEditDuz.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, form4TransmitFlagEditDuz);
      if (form4ReTransBatchMmMsg != null && !form4ReTransBatchMmMsg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, form4ReTransBatchMmMsg);
      if (form4ReTransmitDate != null && !form4ReTransmitDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, form4ReTransmitDate);
      if (qaIndicator != null && !qaIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, qaIndicator);
      if (outpatientEncounter != null && !outpatientEncounter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(22, outpatientEncounter);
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
      return new State(id, "HBH", 328, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("hbh-328-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("hbh-328-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("hbh-328-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public HBH328Entity(EventSourcedEntityContext context) {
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

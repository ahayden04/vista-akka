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
 *   Prefix: NUR | Name: NURSING SERVICE | ^DIC(9.4) IEN: 28 | Wave: 2
 *   Owned FileMan Files: 13 (13 with live ^DD schemas, 153 total ^DD fields) | Primary File: #214 (^NURSF(214,)
 *   Mapped RPCs: 0 | MUMPS Routines: 84
 */
@Component(id = "vista-nur-28")
public class NUR28Entity extends EventSourcedEntity<NUR28Entity.State, NUR28Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("210:^NURSF(210,", "211.4:^NURSF(211.4,", "211.8:^NURSF(211.8,", "211.9:^NURSF(211.9,", "212.4:^NURSF(212.4,", "212.42:^NURSF(212.42,", "212.6:^NURSF(212.6,", "212.7:^NURSF(212.7,", "212.8:^NURSF(212.8,", "213.3:^NURSF(213.3,", "213.9:^DIC(213.9,", "214:^NURSF(214,", "219.7:^NURSF(219.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "214";
  public static final int DD_FILES_TYPED = 13;
  public static final int DD_FIELDS_TYPED = 153;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("210", buildSchema_210());
    map.put("211.4", buildSchema_211_4());
    map.put("211.8", buildSchema_211_8());
    map.put("211.9", buildSchema_211_9());
    map.put("212.4", buildSchema_212_4());
    map.put("212.42", buildSchema_212_42());
    map.put("212.6", buildSchema_212_6());
    map.put("212.7", buildSchema_212_7());
    map.put("212.8", buildSchema_212_8());
    map.put("213.3", buildSchema_213_3());
    map.put("213.9", buildSchema_213_9());
    map.put("214", buildSchema_214());
    map.put("219.7", buildSchema_219_7());
    return Map.copyOf(map);
  }

  private static void addFields_210_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EMPLOYEE NAME", "employeeName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY SERVICE POSITION", "primaryServicePosition", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCATION PRIMARY PRODUCT LINE", "locationPrimaryProductLine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "SVC POS PRIMARY PRODUCT LINE", "svcPosPrimaryProductLine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIMARY FACILITY", "primaryFacility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TOTAL ASSIGNMENT FTEE", "totalAssignmentFtee", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INTERMITTENT", "R:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("6", "LOCATION", "location", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "ASSIGN TOUR OF DUTY", "assignTourOfDuty", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "GRADE/STEP CODE", "gradeStepCode", "POINTER", "7", "1", "211.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.7", "UNIFORM ALLOWANCE", "uniformAllowance", "SET_OF_CODES", "13", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SEX", "sex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOME ADDRESS", "homeAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HOME CITY", "homeCity", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "HOME STATE", "homeState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "HOME ZIP CODE", "homeZipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "MAILING ADDRESS", "mailingAddress", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.35", "MAILING ADDRESS 2", "mailingAddress2", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "MAILING ADDRESS 3", "mailingAddress3", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "MAILING CITY", "mailingCity", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "MAILING STATE", "mailingState", "POINTER", "15", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.9", "MAILING ZIP CODE", "mailingZipCode", "STRING", "15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TELEPHONE NUMBER", "telephoneNumber", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NAME OF EMERGENCY CONTACT", "nameOfEmergencyContact", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STATE ISSUING LICENSE", "stateIssuingLicense", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "VETERAN PREFERENCE", "veteranPreference", "SET_OF_CODES", "0", "8", "", List.of("0:NO SERVICE", "1:NONE", "2:5 PT.", "3:10 PT. DISAB.", "4:10 PT. COMP.", "5:10 PT. OTHER", "6:10 PT./30% COMP"), false));
    list.add(new FileManDD.FieldSpec("17", "STATION ENTRY ON DUTY DATE", "stationEntryOnDutyDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "VA EMPLOYMENT STARTING DATE", "vaEmploymentStartingDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SERVICE COMPUTATION DATE", "serviceComputationDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "END OF PROBATIONARY PERIOD", "endOfProbationaryPeriod", "DATE_FM", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.61", "DATE OF PROMOTION", "dateOfPromotion", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.86", "NPSB", "npsb", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.3", "PROFESSIONAL EDUCATION", "professionalEducation", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.5", "HIGHEST NURSING DEGREE", "highestNursingDegree", "POINTER", "17", "1", "212.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.51", "HIGHEST NURSING CODE", "highestNursingCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.7", "HIGHEST ACADEMIC DEGREE", "highestAcademicDegree", "POINTER", "17", "2", "212.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.71", "HIGHEST ACADEMIC CODE", "highestAcademicCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "PROFESSIONAL EXPERIENCE", "professionalExperience", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.1", "FACULTY", "faculty", "SET_OF_CODES", "15", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("23.2", "FACULTY APPOINTMENT", "facultyAppointment", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "INSTITUTION", "institution", "STRING", "15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "NATIONAL CERTIFICATION", "nationalCertification", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MILITARY EXPERIENCE", "militaryExperience", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "MILITARY STATUS", "militaryStatus", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "*CONTINUING EDUCATION PROGRAM", "continuingEducationProgram", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "*MANDATORY INSERVICE PROGRAM", "mandatoryInserviceProgram", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.1", "MI REVIEW GROUP", "miReviewGroup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PRIVILEGES", "privileges", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SERVICE CATEGORY", "serviceCategory", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "SALARY", "salary", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("620001", "LOCL FIELD", "loclField", "STRING", "620001", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_210() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_210_0(list);
    return new FileManDD.FileSchema("210", "NURS STAFF", "^NURSF(210,", List.copyOf(list));
  }

  private static void addFields_211_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FACILITY", "facility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRODUCT LINE", "productLine", "POINTER", "1", "4", "212.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "CARE SETTING", "careSetting", "SET_OF_CODES", "1", "5", "", List.of("I:Inpatient", "O:Other"), true));
    list.add(new FileManDD.FieldSpec(".6", "UNIT TYPE", "unitType", "POINTER", "1", "6", "212.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "INPATIENT DSS DEPARTMENT", "inpatientDssDepartment", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENT CARE FLAG", "patientCareFlag", "SET_OF_CODES", "1", "1", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1.5", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "I", "1", "", List.of("A:ACTIVE", "I:**INACTIVE**"), true));
    list.add(new FileManDD.FieldSpec("2", "MAS WARD", "masWard", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AMIS BED SECTION", "amisBedSection", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROFESSIONAL PERCENTAGE", "professionalPercentage", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "UNIT EXPERIENCE", "unitExperience", "POINTER", "1", "3", "211.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "POC DATA ENTRY PERSONNEL", "pocDataEntryPersonnel", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "POC DATA APPROVAL PERSONNEL", "pocDataApprovalPersonnel", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SERVICE DATES", "serviceDates", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "STAFF FLAG", "staffFlag", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_211_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_211_4_0(list);
    return new FileManDD.FileSchema("211.4", "NURS LOCATION", "^NURSF(211.4,", List.copyOf(list));
  }

  private static void addFields_211_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SERVICE CATEGORY", "serviceCategory", "SET_OF_CODES", "0", "2", "", List.of("R:REGISTERED NURSE", "L:LICENSED PRACTICAL NURSE", "N:NURSE ASSISTANT", "C:CLERICAL", "O:OTHER", "S:SUMMER EMPLOYEE", "A:ADMIN"), true));
    list.add(new FileManDD.FieldSpec("1", "BUDGETED FTEE", "budgetedFtee", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OCCUPANCY/TRANSFERRED DATE", "occupancyTransferredDate", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POSITION BUDGETED", "positionBudgeted", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_211_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_211_8_0(list);
    return new FileManDD.FileSchema("211.8", "NURS POSITION CONTROL", "^NURSF(211.8,", List.copyOf(list));
  }

  private static void addFields_211_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("A:ACTIVE", "I:INTERMITTENT", "R:INACTIVE"), true));
  }

  private static FileManDD.FileSchema buildSchema_211_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_211_9_0(list);
    return new FileManDD.FileSchema("211.9", "NURS VACANCY/TRANSFERRED REASONS", "^NURSF(211.9,", List.copyOf(list));
  }

  private static void addFields_212_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLASS NAME", "className", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REVIEW GROUP", "reviewGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_212_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_212_4_0(list);
    return new FileManDD.FileSchema("212.4", "*NURS MANDATORY INSERVICE", "^NURSF(212.4,", List.copyOf(list));
  }

  private static void addFields_212_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_212_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_212_42_0(list);
    return new FileManDD.FileSchema("212.42", "*NURS MI CLASS GROUP", "^NURSF(212.42,", List.copyOf(list));
  }

  private static void addFields_212_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_212_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_212_6_0(list);
    return new FileManDD.FileSchema("212.6", "NURS PRIVILEGE", "^NURSF(212.6,", List.copyOf(list));
  }

  private static void addFields_212_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_212_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_212_7_0(list);
    return new FileManDD.FileSchema("212.7", "NURS PRODUCT LINE", "^NURSF(212.7,", List.copyOf(list));
  }

  private static void addFields_212_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNIT TYPE NAME", "unitTypeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UNIT TYPE DEFINITION", "unitTypeDefinition", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SETTING", "setting", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_212_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_212_8_0(list);
    return new FileManDD.FileSchema("212.8", "VANOD UNIT TYPES", "^NURSF(212.8,", List.copyOf(list));
  }

  private static void addFields_213_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BED SECTION", "bedSection", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "WLFACT DAY1", "wlfactDay1", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "WLFACT DAY2", "wlfactDay2", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "WLFACT DAY3", "wlfactDay3", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "WLFACT DAY4", "wlfactDay4", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.31", "WLFACT DAY5", "wlfactDay5", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "WLFACT EVE1", "wlfactEve1", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "WLFACT EVE2", "wlfactEve2", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "WLFACT EVE3", "wlfactEve3", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "WLFACT EVE4", "wlfactEve4", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.71", "WLFACT EVE5", "wlfactEve5", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.8", "WLFACT NGH1", "wlfactNgh1", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.9", "WLFACT NGH2", "wlfactNgh2", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WLFACT NGH3", "wlfactNgh3", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "WLFACT NGH4", "wlfactNgh4", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "WLFACT NGH5", "wlfactNgh5", "NUMBER", "1", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_213_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_213_3_0(list);
    return new FileManDD.FileSchema("213.3", "NURS AMIS WARD", "^NURSF(213.3,", List.copyOf(list));
  }

  private static void addFields_213_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CNO PRINTER", "cnoPrinter", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NURSING OFFLINE/ONLINE", "nursingOfflineOnline", "SET_OF_CODES", "OFF", "1", "", List.of("1:OFF-LINE", "0:ON-LINE"), true));
    list.add(new FileManDD.FieldSpec("4", "NURSING NEW PERSON FILE ACCESS", "nursingNewPersonFileAccess", "SET_OF_CODES", "0", "3", "", List.of("1:ACCESS TO NEW PERSON FILE", "0:NO ACCESS TO NEW PERSON FILE"), false));
    list.add(new FileManDD.FieldSpec("5", "NURS INITIALIZATION SWITCH", "nursInitializationSwitch", "NUMBER", "INIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "NURA INITIALIZATION SWITCH", "nuraInitializationSwitch", "NUMBER", "INIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "NURQ INITIALIZATION SWITCH", "nurqInitializationSwitch", "NUMBER", "INIT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "NURC INITIALIZATION SWITCH", "nurcInitializationSwitch", "NUMBER", "INIT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "DATE AMIS JOB LAST RUN", "dateAmisJobLastRun", "DATE_FM", "DATE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.4", "AMIS JOB COMPLETION", "amisJobCompletion", "SET_OF_CODES", "DATE", "2", "", List.of("0:NOT COMPLETED", "1:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("6.5", "AMIS WARD LAST PROCESSED", "amisWardLastProcessed", "NUMBER", "DATE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.6", "AMIS PATIENT LAST PROCESSED", "amisPatientLastProcessed", "NUMBER", "DATE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.8", "EVENING ACUITY COMPLETION", "eveningAcuityCompletion", "SET_OF_CODES", "DATE", "6", "", List.of("0:NOT COMPLETED", "1:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("6.9", "EVENING WARD LAST PROCESSED", "eveningWardLastProcessed", "NUMBER", "DATE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.91", "EVENING PT LAST PROCESSED", "eveningPtLastProcessed", "NUMBER", "DATE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.92", "SEP/ACT JOB COMPLETION", "sepActJobCompletion", "SET_OF_CODES", "DATE", "9", "", List.of("0:NOT COMPLETED", "1:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("6.93", "NIGHT ACUITY COMPLETION", "nightAcuityCompletion", "SET_OF_CODES", "DATE", "10", "", List.of("0:NOT COMPLETED", "1:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("6.94", "NIGHT WARD LAST PROCESSED", "nightWardLastProcessed", "NUMBER", "DATE", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.95", "NIGHT PATIENT LAST PROCESSED", "nightPatientLastProcessed", "NUMBER", "DATE", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "DAY SHIFT ACUITY TIME", "dayShiftAcuityTime", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.2", "EVENING SHIFT ACUITY TIME", "eveningShiftAcuityTime", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.3", "NIGHT SHIFT ACUITY TIME", "nightShiftAcuityTime", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "PROFESSIONAL PERCENTAGE", "professionalPercentage", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "*MANHOURS BATCH JOB STATUS", "manhoursBatchJobStatus", "MULTIPLE", "MAN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*NURS VERSION", "nursVersion", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "*NURA VERSION", "nuraVersion", "NUMBER", "VERSION", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "*NURE VERSION", "nureVersion", "NUMBER", "VERSION", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "*NURC VERSION", "nurcVersion", "NUMBER", "VERSION", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PATIENT PLAN OF CARE HEADER", "patientPlanOfCareHeader", "STRING", "CPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "PATIENT PROBLEM HEADER", "patientProblemHeader", "STRING", "CPH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "GOALS/EXPECTED OUTCOMES HEADER", "goalsExpectedOutcomesHeader", "STRING", "CPH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "INTERVENTIONS/ORDERS HEADER", "interventionsOrdersHeader", "STRING", "CPH", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "DEFAULT EVALUATION DATE", "defaultEvaluationDate", "STRING", "CPD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "DEFAULT TARGET DATE", "defaultTargetDate", "STRING", "CPD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.6", "PRINT ATT NUMS ON EOS RPT", "printAttNumsOnEosRpt", "SET_OF_CODES", "0", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("11", "PRODUCT LINE", "productLine", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "MULTI-DIVISIONAL", "multiDivisional", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("55", "*AUTOMATED MAR BATCH ZTSK", "automatedMarBatchZtsk", "NUMBER", "MAR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "ACUITY TASK NUMBER", "acuityTaskNumber", "STRING", "DATE", "13", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_213_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_213_9_0(list);
    return new FileManDD.FileSchema("213.9", "NURS PARAMETERS", "^DIC(213.9,", List.copyOf(list));
  }

  private static void addFields_214_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMISSION STATUS", "admissionStatus", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("2", "NURS LOCATION", "nursLocation", "POINTER", "0", "3", "211.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "NURS BED SECTION", "nursBedSection", "POINTER", "0", "4", "213.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME ON UNIT", "dateTimeOnUnit", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DATE/TIME DISCHARGE", "dateTimeDischarge", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PHYSICIAN NOTIFIED", "physicianNotified", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "PHYSICIAN NOTIFIED DATE/TIME", "physicianNotifiedDateTime", "DATE_FM", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_214() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_214_0(list);
    return new FileManDD.FileSchema("214", "NURS PATIENT", "^NURSF(214,", List.copyOf(list));
  }

  private static void addFields_219_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OLD NAME", "oldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NEW NAME", "newName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("R:ROUTINE", "O:OPTION", "H:HELP FRAME", "B:BULLETIN"), true));
  }

  private static FileManDD.FileSchema buildSchema_219_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_219_7_0(list);
    return new FileManDD.FileSchema("219.7", "*NURS CONVERSION NAME CHANGE", "^NURSF(219.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(214) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String admissionStatus,
      String nursLocation,
      String nursBedSection,
      String dateTimeOnUnit,
      String dateTimeDischarge,
      String physicianNotified,
      String physicianNotifiedDateTime,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "214",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (admissionStatus != null && !admissionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, admissionStatus);
      if (nursLocation != null && !nursLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, nursLocation);
      if (nursBedSection != null && !nursBedSection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, nursBedSection);
      if (dateTimeOnUnit != null && !dateTimeOnUnit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, dateTimeOnUnit);
      if (dateTimeDischarge != null && !dateTimeDischarge.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, dateTimeDischarge);
      if (physicianNotified != null && !physicianNotified.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, physicianNotified);
      if (physicianNotifiedDateTime != null && !physicianNotifiedDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, physicianNotifiedDateTime);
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
      return new State(id, "NUR", 28, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nur-28-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nur-28-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nur-28-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NUR28Entity(EventSourcedEntityContext context) {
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

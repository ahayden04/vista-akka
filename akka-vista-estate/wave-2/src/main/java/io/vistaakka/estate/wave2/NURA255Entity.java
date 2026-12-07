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
 *   Prefix: NURA | Name: NURSING ADMINISTRATION | ^DIC(9.4) IEN: 255 | Wave: 2
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 102 total ^DD fields) | Primary File: #211.2 (^NURSF(211.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 126
 */
@Component(id = "vista-nura-255")
public class NURA255Entity extends EventSourcedEntity<NURA255Entity.State, NURA255Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("211.1:^NURSF(211.1,", "211.2:^NURSF(211.2,", "211.3:^NURSF(211.3,", "211.5:^NURSF(211.5,", "211.6:^NURSF(211.6,", "211.7:^NURSF(211.7,", "212.1:^NURSF(212.1,", "212.2:^NURSF(212.2,", "212.3:^NURSF(212.3,", "213.2:^NURSA(213.2,", "213.4:^NURSA(213.4,", "213.5:^NURSA(213.5,", "214.6:^NURSA(214.6,", "214.7:^NURSA(214.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "211.2";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 102;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("211.1", buildSchema_211_1());
    map.put("211.2", buildSchema_211_2());
    map.put("211.3", buildSchema_211_3());
    map.put("211.5", buildSchema_211_5());
    map.put("211.6", buildSchema_211_6());
    map.put("211.7", buildSchema_211_7());
    map.put("212.1", buildSchema_212_1());
    map.put("212.2", buildSchema_212_2());
    map.put("212.3", buildSchema_212_3());
    map.put("213.2", buildSchema_213_2());
    map.put("213.4", buildSchema_213_4());
    map.put("213.5", buildSchema_213_5());
    map.put("214.6", buildSchema_214_6());
    map.put("214.7", buildSchema_214_7());
    return Map.copyOf(map);
  }

  private static void addFields_211_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GRADE/STEP CODE", "gradeStepCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*GRADE/STEP", "gradeStep", "POINTER", "0", "2", "211.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_211_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_211_1_0(list);
    return new FileManDD.FileSchema("211.1", "NURS PAY SCALE", "^NURSF(211.1,", List.copyOf(list));
  }

  private static void addFields_211_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GRADE/STEP", "gradeStep", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GRADE/STEP SALARY", "gradeStepSalary", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_211_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_211_2_0(list);
    return new FileManDD.FileSchema("211.2", "*NURS GRADE/STEP", "^NURSF(211.2,", List.copyOf(list));
  }

  private static void addFields_211_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY SEQUENCE", "prioritySequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMIS POSITION", "amisPosition", "POINTER", "0", "4", "211.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SERVICE CATEGORY", "serviceCategory", "SET_OF_CODES", "0", "5", "", List.of("R:RN  REGISTERED NURSE", "L:LPN LIC. PRACTICAL NURSE", "N:NA  NURSING ASSISTANT", "C:CK  CLERICAL", "S:SE  SUMMER EMPLOYEE", "A:AO  ADMIN. OFFICER", "O:OT  OTHER"), false));
    list.add(new FileManDD.FieldSpec("5", "OTHER SERVICE CATEGORY", "otherServiceCategory", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRODUCT LINE", "productLine", "POINTER", "0", "7", "212.7", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_211_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_211_3_0(list);
    return new FileManDD.FileSchema("211.3", "NURS SERVICE POSITION", "^NURSF(211.3,", List.copyOf(list));
  }

  private static void addFields_211_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_211_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_211_5_0(list);
    return new FileManDD.FileSchema("211.5", "NURS CLINICAL BACKGROUND", "^NURSF(211.5,", List.copyOf(list));
  }

  private static void addFields_211_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TOUR OF DUTY", "tourOfDuty", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEAL INDICATOR", "mealIndicator", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_211_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_211_6_0(list);
    return new FileManDD.FileSchema("211.6", "NURS TOUR OF DUTY", "^NURSF(211.6,", List.copyOf(list));
  }

  private static void addFields_211_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AMIS NUMBER", "amisNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AMIS DESCRIPTION", "amisDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY", "priority", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_211_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_211_7_0(list);
    return new FileManDD.FileSchema("211.7", "NURS AMIS POSITION", "^NURSF(211.7,", List.copyOf(list));
  }

  private static void addFields_212_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NURSING NUMBER", "nursingNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "EDUCATION DESCRIPTION", "educationDescription", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NURSING CODE", "nursingCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NURSING CODE PRIORITY", "nursingCodePriority", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_212_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_212_1_0(list);
    return new FileManDD.FileSchema("212.1", "NURS EDUCATION", "^NURSF(212.1,", List.copyOf(list));
  }

  private static void addFields_212_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME OF CERTIFICATION", "nameOfCertification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NAME OF CERTIFYING AGENCY", "nameOfCertifyingAgency", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATED NAME OF AGENCY", "abbreviatedNameOfAgency", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_212_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_212_2_0(list);
    return new FileManDD.FileSchema("212.2", "NURS CERTIFICATION", "^NURSF(212.2,", List.copyOf(list));
  }

  private static void addFields_212_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "COLLEGE MAJOR CODE", "collegeMajorCode", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "COLLEGE MAJOR DESCRIPTION", "collegeMajorDescription", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_212_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_212_3_0(list);
    return new FileManDD.FileSchema("212.3", "NURS COLLEGE MAJOR", "^NURSF(212.3,", List.copyOf(list));
  }

  private static void addFields_213_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY", "facility", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "(01) BUDGETED RN", "f1_01BudgetedRn", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "(02) BUDGETED LPN", "f2_02BudgetedLpn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "(03) BUDGETED NA", "f3_03BudgetedNa", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "(04) BUDGETED CLERICAL", "f4_04BudgetedClerical", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "(05) BUDGETED ADMIN OFFICER", "f5_05BudgetedAdminOfficer", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "(06) BUDGETED CLIN SPECIALIST", "f6_06BudgetedClinSpecialist", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "(07) BUDGETED RN PRACTITIONER", "f7_07BudgetedRnPractitioner", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "(08) BUDGETED INFECT. CONTROL", "f8_08BudgetedInfectControl", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "(09) BUDGETED PUBLIC HEALTH", "f9_09BudgetedPublicHealth", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "(10) BUDGETED STAFF NURSE", "f10_10BudgetedStaffNurse", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "(11) BUDGETED CHIEF NURSE", "f11_11BudgetedChiefNurse", "NUMBER", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "(12) BUDGETED ASST CHIEF NURSE", "f12_12BudgetedAsstChiefNurse", "NUMBER", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "(13) BUDGETED ASSOC CHIEF N.S.", "f13_13BudgetedAssocChiefNS", "NUMBER", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "(14) BUDGETED SUPERVISOR", "f14_14BudgetedSupervisor", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "(15) BUDGETED HEAD NURSE", "f15_15BudgetedHeadNurse", "NUMBER", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "(16) BUDGETED OTHER NURSE", "f16_16BudgetedOtherNurse", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "(17) BUDGETED NURSE RESHR", "f17_17BudgetedNurseReshr", "NUMBER", ".5", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "(18) BUDGETED ASSOC CHIEF/RESH", "f18_18BudgetedAssocChiefResh", "NUMBER", ".5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "(19) BUDGETED ASSOC CHIEF/EDU", "f19_19BudgetedAssocChiefEdu", "NUMBER", ".5", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "(20) BUDGETED INSTR/EDU", "f20_20BudgetedInstrEdu", "NUMBER", ".5", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "(21) ACTUAL RN", "f21_21ActualRn", "NUMBER", ".5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "(22) ACTUAL LPN", "f22_22ActualLpn", "NUMBER", ".5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "(23) ACTUAL NA", "f23_23ActualNa", "NUMBER", ".5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "(24) ACTUAL CLERICAL", "f24_24ActualClerical", "NUMBER", ".5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "(25) ACTUAL ADMIN OFFICER", "f25_25ActualAdminOfficer", "NUMBER", ".5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "(26) ACTUAL CLIN SPECIALIST", "f26_26ActualClinSpecialist", "NUMBER", ".5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "(27) ACTUAL RN PRACTITIONER", "f27_27ActualRnPractitioner", "NUMBER", ".5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "(28) ACTUAL INFECTION CONTROL", "f28_28ActualInfectionControl", "NUMBER", ".5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "(29) ACTUAL PUBLIC HEALTH", "f29_29ActualPublicHealth", "NUMBER", ".5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "(30) ACTUAL STAFF NURSE", "f30_30ActualStaffNurse", "NUMBER", ".5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "(31) ACTUAL CHIEF NURSE", "f31_31ActualChiefNurse", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "(32) ACTUAL ASST CHIEF NURSE", "f32_32ActualAsstChiefNurse", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "(33) ACTUAL ASSOC CHIEF N.S.", "f33_33ActualAssocChiefNS", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "(34) ACTUAL SUPERVISOR", "f34_34ActualSupervisor", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "(35) ACTUAL HEAD NURSE", "f35_35ActualHeadNurse", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "(36) ACTUAL OTHER NURSE", "f36_36ActualOtherNurse", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "(37) ACTUAL NURSE RESHR", "f37_37ActualNurseReshr", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "(38) ACTUAL ASSOC CHIEF/RESHR", "f38_38ActualAssocChiefReshr", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "(39) ACTUAL ASSOC CHIEF/EDU", "f39_39ActualAssocChiefEdu", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "(40) ACTUAL INSTR/EDU", "f40_40ActualInstrEdu", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "TOTAL ACTUAL 26-40", "totalActual2640", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.5", "TOTAL BUDGET 6-20", "totalBudget620", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DISCREPANCY", "discrepancy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "DATE", "date", "DATE_FM", "1", "11", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_213_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(45);
    addFields_213_2_0(list);
    return new FileManDD.FileSchema("213.2", "NURS AMIS 1106B FTEE", "^NURSA(213.2,", List.copyOf(list));
  }

  private static void addFields_213_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/SHIFT/WARD", "dateShiftWard", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTUAL HOURS ON DUTY RN", "actualHoursOnDutyRn", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTUAL HOURS ON DUTY LPN", "actualHoursOnDutyLpn", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACTUAL HOURS ON DUTY NA", "actualHoursOnDutyNa", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACUITY", "acuity", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ENTERED BY", "enteredBy", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DATE", "date", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SHIFT", "shift", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "WARD", "ward", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_213_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_213_4_0(list);
    return new FileManDD.FileSchema("213.4", "NURS AMIS 1106 MANHOURS", "^NURSA(213.4,", List.copyOf(list));
  }

  private static void addFields_213_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AMIS TYPE", "amisType", "SET_OF_CODES", "0", "2", "", List.of("0:3 PM TOTALS", "1:MIDNIGHT TOTALS"), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STAFF EMPLOYEE", "staffEmployee", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_213_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_213_5_0(list);
    return new FileManDD.FileSchema("213.5", "NURS AMIS DAILY EXCEPTION REPORT", "^NURSA(213.5,", List.copyOf(list));
  }

  private static void addFields_214_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLASSIFICATION DATE/TIME", "classificationDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CATEGORY", "category", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FACTORS", "factors", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ENTERED BY", "enteredBy", "SET_OF_CODES", "0", "5", "", List.of("C:COMPUTER", "U:USER"), true));
    list.add(new FileManDD.FieldSpec("4", "CLASSIFIER", "classifier", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NURS LOCATION", "nursLocation", "POINTER", "0", "8", "211.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "NURSING BED SECTION", "nursingBedSection", "POINTER", "0", "9", "213.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "COUNT", "count", "SET_OF_CODES", "0", "10", "", List.of("H:HEMODIALYSIS", "R:RECOVERY ROOM"), false));
    list.add(new FileManDD.FieldSpec("9", "ROOM-BED", "roomBed", "STRING", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_214_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_214_6_0(list);
    return new FileManDD.FileSchema("214.6", "NURS CLASSIFICATION", "^NURSA(214.6,", List.copyOf(list));
  }

  private static void addFields_214_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVIEW DATE/TIME", "reviewDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CLASSIFICATION REVIEWED", "classificationReviewed", "POINTER", "0", "3", "214.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASSIFICATION CHANGED", "classificationChanged", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2", "NEW CLASSIFICATION DATE/TIME", "newClassificationDateTime", "POINTER", "0", "5", "214.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REVIEWER", "reviewer", "POINTER", "0", "6", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_214_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_214_7_0(list);
    return new FileManDD.FileSchema("214.7", "NURS REVIEW CLASSIFICATION", "^NURSA(214.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(211.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String gradeStep,
      Double gradeStepSalary,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "211.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (gradeStep != null && !gradeStep.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, gradeStep);
      if (gradeStepSalary != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(gradeStepSalary));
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
      return new State(id, "NURA", 255, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nura-255-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nura-255-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nura-255-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NURA255Entity(EventSourcedEntityContext context) {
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

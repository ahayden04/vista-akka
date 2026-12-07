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
 *   Prefix: YS | Name: MENTAL HEALTH | ^DIC(9.4) IEN: 166 | Wave: 2
 *   Owned FileMan Files: 43 (43 with live ^DD schemas, 632 total ^DD fields) | Primary File: #627.7 (^YSD(627.7,)
 *   Mapped RPCs: 2 | MUMPS Routines: 262
 */
@Component(id = "vista-ys-166")
public class YS166Entity extends EventSourcedEntity<YS166Entity.State, YS166Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("600.7:^YSG(\"CNT\",", "601:^YTT(601,", "601.2:^YTD(601.2,", "601.3:^YTT(601.3,", "601.4:^YTD(601.4,", "603.01:^YSCL(603.01,", "603.02:^YSCL(603.02,", "603.03:^YSCL(603.03,", "603.04:^YSCL(603.04,", "603.05:^YSCL(603.05,", "604:^YSTX(604,", "604.26:^YSTX(604.26,", "604.3:^YSTX(604.3,", "604.4:^YSTX(604.4,", "604.45:^YSTX(604.45,", "604.48:^YSTX(604.48,");
  public static final List<String> MAPPED_RPCS = List.of("YS GAF API", "YTAPI NEW GAF");
  public static final String PRIMARY_FILE_NUM = "627.7";
  public static final int DD_FILES_TYPED = 43;
  public static final int DD_FIELDS_TYPED = 632;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("600.7", buildSchema_600_7());
    map.put("601", buildSchema_601());
    map.put("601.2", buildSchema_601_2());
    map.put("601.3", buildSchema_601_3());
    map.put("601.4", buildSchema_601_4());
    map.put("603.01", buildSchema_603_01());
    map.put("603.02", buildSchema_603_02());
    map.put("603.03", buildSchema_603_03());
    map.put("603.04", buildSchema_603_04());
    map.put("603.05", buildSchema_603_05());
    map.put("604", buildSchema_604());
    map.put("604.26", buildSchema_604_26());
    map.put("604.3", buildSchema_604_3());
    map.put("604.4", buildSchema_604_4());
    map.put("604.45", buildSchema_604_45());
    map.put("604.48", buildSchema_604_48());
    map.put("604.5", buildSchema_604_5());
    map.put("604.55", buildSchema_604_55());
    map.put("604.66", buildSchema_604_66());
    map.put("604.68", buildSchema_604_68());
    map.put("604.77", buildSchema_604_77());
    map.put("604.8", buildSchema_604_8());
    map.put("605.1", buildSchema_605_1());
    map.put("615", buildSchema_615());
    map.put("615.2", buildSchema_615_2());
    map.put("615.5", buildSchema_615_5());
    map.put("615.6", buildSchema_615_6());
    map.put("615.7", buildSchema_615_7());
    map.put("615.8", buildSchema_615_8());
    map.put("615.9", buildSchema_615_9());
    map.put("617", buildSchema_617());
    map.put("618", buildSchema_618());
    map.put("618.2", buildSchema_618_2());
    map.put("618.4", buildSchema_618_4());
    map.put("620", buildSchema_620());
    map.put("625", buildSchema_625());
    map.put("627", buildSchema_627());
    map.put("627.5", buildSchema_627_5());
    map.put("627.7", buildSchema_627_7());
    map.put("627.8", buildSchema_627_8());
    map.put("627.9", buildSchema_627_9());
    map.put("90", buildSchema_90());
    map.put("99", buildSchema_99());
    return Map.copyOf(map);
  }

  private static void addFields_600_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME OF ACCESS", "dateTimeOfAccess", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_600_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_600_7_0(list);
    return new FileManDD.FileSchema("600.7", "CRISIS NOTE DISPLAY", "^YSG(\"CNT\",", List.copyOf(list));
  }

  private static void addFields_601_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT", "instrument", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM NUMBER", "itemNumber", "MULTIPLE", "Q", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEST ENTRY MODE", "testEntryMode", "SET_OF_CODES", "0", "2", "", List.of("I:INTERACTIVE ONLY"), false));
    list.add(new FileManDD.FieldSpec("3", "TEST CLERICAL ENTRY NUMBER", "testClericalEntryNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEST CLERICAL ENTRY STRING", "testClericalEntryString", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TEST UNIT PRICE", "testUnitPrice", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ADMINISTRATION CODE", "administrationCode", "STRING", "A", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REPORT CODE", "reportCode", "STRING", "R", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLERK TEST TRANSFORMATION CODE", "clerkTestTransformationCode", "STRING", "T", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TEST COPYRIGHT HOLDER", "testCopyrightHolder", "POINTER", "0", "6", "601.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TEST COPYRIGHT DATE", "testCopyrightDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TEST TYPE", "testType", "SET_OF_CODES", "0", "8", "", List.of("V:VOCATIONAL"), false));
    list.add(new FileManDD.FieldSpec("13", "PRINT TITLE", "printTitle", "STRING", "P", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TEST MAX SCALE LENGTH", "testMaxScaleLength", "NUMBER", "P", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TEST SCALE TYPE", "testScaleType", "STRING", "P", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TEST SCALE NUMBER", "testScaleNumber", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "GENERAL REPORT TEXT NO.", "generalReportTextNo", "MULTIPLE", "G", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MALE REPORT TEXT NUMBER", "maleReportTextNumber", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FEMALE REPORT TEXT NUMBER", "femaleReportTextNumber", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "INSTRUMENT TYPE", "instrumentType", "SET_OF_CODES", "0", "9", "", List.of("I:INTERVIEW", "T:TEST", "B:BATTERY", "U:UTILITY"), false));
    list.add(new FileManDD.FieldSpec("21", "EXEMPT TEST", "exemptTest", "SET_OF_CODES", "0", "10", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "NUMBER OF ITEMS", "numberOfItems", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "NUMBER OF TEST SCALES", "numberOfTestScales", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "TEST AUTHORS", "testAuthors", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TEST PUBLISHER", "testPublisher", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TEST FORM", "testForm", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "TEST NORMS DESCRIPTION", "testNormsDescription", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TEST USES", "testUses", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TEST REPORT DESCRIPTION", "testReportDescription", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INTERVIEW SOURCE", "interviewSource", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "INTERVIEW DESCRIPTION", "interviewDescription", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "OPERATIONAL", "operational", "SET_OF_CODES", "0", "13", "", List.of("N:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "SPECIAL ADMIN CODE", "specialAdminCode", "STRING", "C", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FORM NAME", "formName", "STRING", "P", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "LICENSE STATUS", "licenseStatus", "SET_OF_CODES", "0", "14", "", List.of("N:NONE"), false));
    list.add(new FileManDD.FieldSpec("36", "FORM NUMBER", "formNumber", "STRING", "P", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "EXEMPT BY", "exemptBy", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "DAY LIMIT FOR RESTART", "dayLimitForRestart", "NUMBER", "0", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(38);
    addFields_601_0(list);
    return new FileManDD.FileSchema("601", "MH INSTRUMENT", "^YTT(601,", List.copyOf(list));
  }

  private static void addFields_601_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_2_0(list);
    return new FileManDD.FileSchema("601.2", "PSYCH INSTRUMENT PATIENT", "^YTD(601.2,", List.copyOf(list));
  }

  private static void addFields_601_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_3_0(list);
    return new FileManDD.FileSchema("601.3", "COPYRIGHT HOLDER", "^YTT(601.3,", List.copyOf(list));
  }

  private static void addFields_601_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_4_0(list);
    return new FileManDD.FileSchema("601.4", "INCOMPLETE PSYCH TEST PATIENT", "^YTD(601.4,", List.copyOf(list));
  }

  private static void addFields_603_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLOZAPINE REGISTRATION NUMBER", "clozapineRegistrationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLOZAPINE PATIENT", "clozapinePatient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPENSE FREQUENCY", "dispenseFrequency", "SET_OF_CODES", "0", "3", "", List.of("W:WEEKLY", "B:BI-WEEKLY", "M:MONTHLY"), false));
    list.add(new FileManDD.FieldSpec("3", "OVERRIDE DATE", "overrideDate", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_603_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_603_01_0(list);
    return new FileManDD.FileSchema("603.01", "CLOZAPINE PATIENT LIST", "^YSCL(603.01,", List.copyOf(list));
  }

  private static void addFields_603_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WHITE BLOOD COUNT", "whiteBloodCount", "POINTER", "0", "1", "64", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NEUTROPHIL COUNT", "neutrophilCount", "POINTER", "0", "2", "64", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_603_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_603_02_0(list);
    return new FileManDD.FileSchema("603.02", "CLOZAPINE LAB TEST", "^YSCL(603.02,", List.copyOf(list));
  }

  private static void addFields_603_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "SET_OF_CODES", "0", "1", "", List.of("CLOZAPINE:CLOZAPINE"), true));
    list.add(new FileManDD.FieldSpec("2", "TRANSMISSION DAY", "transmissionDay", "SET_OF_CODES", "0", "2", "", List.of("SUNDAY:SUNDAY", "MONDAY:MONDAY", "TUESDAY:TUESDAY", "WEDNESDAY:WEDNESDAY", "THURSDAY:THURSDAY", "FRIDAY:FRIDAY", "SATURDAY:SATURDAY"), true));
    list.add(new FileManDD.FieldSpec("3", "DEBUG MODE", "debugMode", "SET_OF_CODES", "0", "3", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSMISSION START", "transmissionStart", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSMISSION END", "transmissionEnd", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST DEMOGRAPHICS TRANSMISSION", "lastDemographicsTransmission", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LOCK DOWN", "lockDown", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("8", "RX LAB PROD LISTENER", "rxLabProdListener", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEMOGRAPHIC PROD LISTENER", "demographicProdListener", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RX LAB TEST LISTENER", "rxLabTestListener", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEMOGRAPHIC TEST LISTENER", "demographicTestListener", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LAB LOOKBACK DEFAULT", "labLookbackDefault", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DISCONTINUE LOOKBACK", "discontinueLookback", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "HL7 TRANSMISSION START", "hl7TransmissionStart", "DATE_FM", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "HL7 TRANSMISSION END", "hl7TransmissionEnd", "DATE_FM", "20", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_603_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_603_03_0(list);
    return new FileManDD.FileSchema("603.03", "CLOZAPINE PARAMETERS", "^YSCL(603.03,", List.copyOf(list));
  }

  private static void addFields_603_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEST NAME", "testName", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_603_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_603_04_0(list);
    return new FileManDD.FileSchema("603.04", "CLOZAPINE TESTS", "^YSCL(603.04,", List.copyOf(list));
  }

  private static void addFields_603_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLOZAPINE PATIENT", "clozapinePatient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESCRIPTION TRANSMISSION", "prescriptionTransmission", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDER TRANSMISSION", "orderTransmission", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_603_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_603_05_0(list);
    return new FileManDD.FileSchema("603.05", "CLOZAPINE HL7 TRANSMISSION", "^YSCL(603.05,", List.copyOf(list));
  }

  private static void addFields_604_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID NUMBER", "idNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0203", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0209", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02111", "STREET LINE 1", "streetLine1", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".021112", "ZIP+4", "zip4", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02112", "STREET LINE 2", "streetLine2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02113", "STREET LINE 3", "streetLine3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02114", "CITY", "city", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02115", "STATE", "state", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02116", "ZIP", "zip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02131", "PHONE", "phone", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".033", "RESOLVED ADM DATE", "resolvedAdmDate", "STRING", "11", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CLASS", "classVal", "SET_OF_CODES", "0", "4", "", List.of("1:FULL", "2:LITE", "3:FOLLOWUP", "4:ASI-MV"), false));
    list.add(new FileManDD.FieldSpec(".044", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE OF INTERVIEW", "dateOfInterview", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".051", "TIME INTERVIEW BEGAN", "timeInterviewBegan", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".052", "TIME INTERVIEW ENDED", "timeInterviewEnded", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CONTACT CODE", "contactCode", "SET_OF_CODES", "0", "7", "", List.of("1:IN PERSON", "2:PHONE", "3:ASI-MV"), false));
    list.add(new FileManDD.FieldSpec(".08", "GENDER", "gender", "SET_OF_CODES", "0", "8", "", List.of("1:MALE", "2:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".09", "INTERVIEWER", "interviewer", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SPECIAL", "special", "SET_OF_CODES", "0", "11", "", List.of("1:PATIENT TERMINATED", "2:PATIENT REFUSED", "3:PATIENT UNABLE TO RESPOND", "N:INTERVIEW COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".12", "RECORD INITIALIZED DATE TIME", "recordInitializedDateTime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "RECORD COMPLETED DATE TIME", "recordCompletedDateTime", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RECORD INITIALIZED BY (TRANS)", "recordInitializedByTrans", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "RACE", "race", "SET_OF_CODES", "0", "16", "", List.of("1:WHITE (not Hisp)", "2:BLACK (not Hisp)", "3:AMERICAN INDIAN", "4:ALASKAN NATIVE", "5:ASIAN/PACIFIC", "6:HISPANIC-MEXICAN", "7:HISPANIC-PUERTO RICAN", "8:HISPANIC-CUBAN", "9:HISPANIC-OTHER"), false));
    list.add(new FileManDD.FieldSpec(".17", "RELIGIOUS PREFERENCE", "religiousPreference", "SET_OF_CODES", "0", "17", "", List.of("1:PROTESTANT", "2:CATHOLIC", "3:JEWISH", "4:ISLAMIC", "5:OTHER", "6:NONE"), false));
    list.add(new FileManDD.FieldSpec(".51", "ELECTRONICALLY SIGNED", "electronicallySigned", "SET_OF_CODES", ".5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".52", "E SIGNATURE INTERVIEWER", "eSignatureInterviewer", "POINTER", ".5", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "GENERAL COMMENT", "generalComment", "WORD_PROCESSING", ".6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "CS MEDICAL", "csMedical", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".62", "CS EMPLOYMENT", "csEmployment", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".63", "CS ALCOHOL", "csAlcohol", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".635", "CS DRUG", "csDrug", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".64", "CS LEGAL", "csLegal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".65", "CS FAMILY", "csFamily", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".66", "CS PSYCHIATRIC", "csPsychiatric", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".71", "E SIGNATURE TRANSCRIBER", "eSignatureTranscriber", "POINTER", ".7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".81", "PERSON ALLOWED TO EDIT", "personAllowedToEdit", "POINTER", ".8", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.201", "ADDR LIVED YRS", "addrLivedYrs", "STRING", "1.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.202", "ADDR LIVED MOS", "addrLivedMos", "STRING", "1.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.203", "ADDR OWN", "addrOwn", "SET_OF_CODES", "1.2", "3", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("2", "PROGRAM", "program", "POINTER", "0", "15", "604.26", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CONTROLLED ENVIRONMENT", "controlledEnvironment", "SET_OF_CODES", "2", "1", "", List.of("1:NO", "2:JAIL", "3:ALCOHOL OR DRUG TREATMENT", "4:MEDICAL TREATMENT", "5:PSYCHIATRIC TREATMENT", "6:OTHER", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("2.02", "OTHER", "other", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "HOW MANY DAYS", "howManyDays", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "SHIPLEY C.Q.", "shipleyCQ", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "SHIPLEY I.Q.", "shipleyIQ", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "BECK TOTAL SCORE", "beckTotalScore", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "AWAITING TRANSMISSION", "awaitingTransmission", "SET_OF_CODES", "5", "3", "", List.of("1:AWAITING TRANSMISSION"), false));
    list.add(new FileManDD.FieldSpec("5.6", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "HOSPITALIZATIONS", "hospitalizations", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "LAST HOSPITALIZATION YRS", "lastHospitalizationYrs", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.025", "LAST HOSPITALIZATION MOS", "lastHospitalizationMos", "STRING", "8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "CHRONIC PROBLEM", "chronicProblem", "SET_OF_CODES", "8", "3", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("8.04", "CHRONIC MEDICAL SPECIFY", "chronicMedicalSpecify", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "MEDICATION", "medication", "SET_OF_CODES", "8", "5", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("8.06", "DISABILITY PENSION", "disabilityPension", "SET_OF_CODES", "8", "6", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("8.07", "SPECIFY PENSION", "specifyPension", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.08", "PROBLEM PAST 30 DAYS", "problemPast30Days", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.09", "SCALE MED PROBLEM PAST 30D", "scaleMedProblemPast30d", "POINTER", "8", "9", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.11", "IMPORTANCE MEDICAL TREATMENT", "importanceMedicalTreatment", "POINTER", "8", "11", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.12", "INTERVIEWER'S RATING MEDICAL", "interviewerSRatingMedical", "STRING", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "PATIENT MISREP MEDICAL", "patientMisrepMedical", "SET_OF_CODES", "8", "14", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("8.15", "PATIENT INAB UNDSTND MEDICAL", "patientInabUndstndMedical", "SET_OF_CODES", "8", "15", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("8.5", "MEDICAL COMMENT", "medicalComment", "WORD_PROCESSING", "8.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "YEARS EDUCATION COMPLETED", "yearsEducationCompleted", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "MONTHS EDUCATION COMPLETED", "monthsEducationCompleted", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.03", "MONTHS TRAINING OR TECH", "monthsTrainingOrTech", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.04", "PROFESSION TRADE OR SKILL", "professionTradeOrSkill", "SET_OF_CODES", "9", "4", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.05", "SPECIFY PTS", "specifyPts", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.06", "VALID DRIVERS LICENSE", "validDriversLicense", "SET_OF_CODES", "9", "6", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.09", "AUTOMOBILE", "automobile", "SET_OF_CODES", "9", "9", "", List.of("0:NO", "1:YES", "N:QUESTION NOT APPLICABLE", "X:QUESTION NOT ANSWERED"), false));
    list.add(new FileManDD.FieldSpec("9.11", "LONGEST FULL-TIME JOB YRS", "longestFullTimeJobYrs", "STRING", "9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.12", "LONGEST FULL-TIME JOB MOS", "longestFullTimeJobMos", "STRING", "9", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.14", "USUAL OR LAST OCCUPATION", "usualOrLastOccupation", "STRING", "9", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.145", "USUAL OR LAST OCC TEXT", "usualOrLastOccText", "STRING", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.15", "SUPPORT", "support", "SET_OF_CODES", "9", "15", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.16", "MAJORITY OF SUPPORT", "majorityOfSupport", "SET_OF_CODES", "9", "16", "", List.of("0:NO", "1:YES", "N:QUESTION NOT APPLICABLE", "X:QUESTION NOT ANSWERED"), false));
  }

  private static void addFields_604_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("9.17", "EMPLOYMENT PATTERN", "employmentPattern", "SET_OF_CODES", "9", "17", "", List.of("1:FULL TIME (40 HRS./WK)", "2:PART TIME (REG. HRS.)", "3:PART TIME (IRREG., DAYWORK)", "4:STUDENT", "5:SERVICE", "6:RETIRED/DISABILITY", "7:UNEMPLOYED", "8:IN CONTROLLED ENVIRONMENT", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.18", "DAYS PAID LAST 30 DAYS", "daysPaidLast30Days", "STRING", "9", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.19", "EMPLOYMENT INCOME", "employmentIncome", "STRING", "9", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.21", "UNEMPLOYMENT COMPENSATION", "unemploymentCompensation", "STRING", "9", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.22", "WELFARE INCOME", "welfareIncome", "STRING", "9", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.23", "PENSION", "pension", "STRING", "9", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.24", "MATE FAMILY FRIENDS INCOME", "mateFamilyFriendsIncome", "STRING", "9", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.245", "MATE FAMILY FRIENDS SPECIFY", "mateFamilyFriendsSpecify", "STRING", "11", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.25", "ILLEGAL INCOME", "illegalIncome", "STRING", "9", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.29", "NUMBER OF DEPENDENTS", "numberOfDependents", "STRING", "9", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.31", "DAYS EMP PROB LAST 30", "daysEmpProbLast30", "STRING", "9", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.32", "EMPLOYMENT PROB 30 DAYS", "employmentProb30Days", "POINTER", "9", "32", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.33", "EMP COUNSELING IMPORTANT", "empCounselingImportant", "POINTER", "9", "33", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.34", "INTERVIEWER'S RATING EMPL", "interviewerSRatingEmpl", "STRING", "9", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.35", "PATIENT MISREP EMP", "patientMisrepEmp", "SET_OF_CODES", "9", "35", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.36", "PATIENT INAB UNDSTND EMP", "patientInabUndstndEmp", "SET_OF_CODES", "9", "36", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("9.5", "EMPLOYMENT COMMENT", "employmentComment", "WORD_PROCESSING", "9.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "ALCOHOL ANY USE L30DAYS", "alcoholAnyUseL30days", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "ALCOHOL ANY USE LIFETIME YRS", "alcoholAnyUseLifetimeYrs", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "ALCOHOL ANY USE ROA", "alcoholAnyUseRoa", "POINTER", "10", "3", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "ALCOHOL INTOX USE L30DAYS", "alcoholIntoxUseL30days", "STRING", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "ALCOHOL INTOX LIFETIME YRS", "alcoholIntoxLifetimeYrs", "STRING", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "ALCOHOL INTOX ROA", "alcoholIntoxRoa", "POINTER", "10", "6", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "HEROIN L30DAYS", "heroinL30days", "STRING", "10", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "HEROIN LIFETIME YRS", "heroinLifetimeYrs", "STRING", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "HEROIN ROA", "heroinRoa", "POINTER", "10", "9", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "METHADONE L30DAYS", "methadoneL30days", "STRING", "10", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.12", "METHADONE LIFETIME YRS", "methadoneLifetimeYrs", "STRING", "10", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.14", "METHADONE ROA", "methadoneRoa", "POINTER", "10", "14", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.15", "OTHER OPIATES/ANA L30DAYS", "otherOpiatesAnaL30days", "STRING", "10", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.16", "OTHER OPIATES/ANA LIFETIME YRS", "otherOpiatesAnaLifetimeYrs", "STRING", "10", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.17", "OTHER OPIATES/ANA ROA", "otherOpiatesAnaRoa", "POINTER", "10", "17", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.18", "BARBITUATES L30DAYS", "barbituatesL30days", "STRING", "10", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.19", "BARBITUATES LIFETIME YRS", "barbituatesLifetimeYrs", "STRING", "10", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.21", "BARBITUATES ROA", "barbituatesRoa", "POINTER", "10", "21", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.22", "OTHER S H T L30DAYS", "otherSHTL30days", "STRING", "10", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.23", "OTHER S H T LIFETIME YRS", "otherSHTLifetimeYrs", "STRING", "10", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.24", "OTHER S H T ROA", "otherSHTRoa", "POINTER", "10", "24", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.25", "COCAINE L30DAYS", "cocaineL30days", "STRING", "10", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.26", "COCAINE LIFETIME YRS", "cocaineLifetimeYrs", "STRING", "10", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.27", "COCAINE ROA", "cocaineRoa", "POINTER", "10", "27", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.28", "AMPHETAMINES L30DAYS", "amphetaminesL30days", "STRING", "10", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.29", "AMPHETAMINES LIFETIME YRS", "amphetaminesLifetimeYrs", "STRING", "10", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.31", "AMPHETAMINES ROA", "amphetaminesRoa", "POINTER", "10", "31", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.32", "CANNABIS L30DAYS", "cannabisL30days", "STRING", "10", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.33", "CANNABIS LIFETIME YRS", "cannabisLifetimeYrs", "STRING", "10", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.34", "CANNABIS ROA", "cannabisRoa", "POINTER", "10", "34", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.35", "HALLUCINOGENS L30DAYS", "hallucinogensL30days", "STRING", "10", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.36", "HALLUCINOGENS LIFETIME YRS", "hallucinogensLifetimeYrs", "STRING", "10", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.37", "HALLUCINOGENS ROA", "hallucinogensRoa", "POINTER", "10", "37", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.38", "INHALANTS L30DAYS", "inhalantsL30days", "STRING", "10", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.39", "INHALANTS LIFETIME YRS", "inhalantsLifetimeYrs", "STRING", "10", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.41", "INHALANTS ROA", "inhalantsRoa", "POINTER", "10", "41", "604.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.42", "MT1PD L30DAYS", "mt1pdL30days", "STRING", "10", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.43", "MT1PD LIFETIME YRS", "mt1pdLifetimeYrs", "STRING", "10", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.45", "MAJOR PROBLEM", "majorProblem", "POINTER", "10", "45", "604.77", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "DRUG/ALCOHOL COMMENT", "drugAlcoholComment", "WORD_PROCESSING", "10.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "ABSTINENT MONTHS", "abstinentMonths", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "ABSTINENT ENDED MONTHS AGO", "abstinentEndedMonthsAgo", "STRING", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.03", "TIMES HAD ALCOHOL D.T.'S", "timesHadAlcoholDTS", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "TIMES OVERDOSED ON DRUGS", "timesOverdosedOnDrugs", "STRING", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.05", "ALCOHOL ABUSE LIFETIME", "alcoholAbuseLifetime", "STRING", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.06", "DRUG ABUSE LIFETIME", "drugAbuseLifetime", "STRING", "11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.07", "TIMES DETOX ONLY ALCOHOL", "timesDetoxOnlyAlcohol", "STRING", "11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.08", "TIMES DETOX ONLY DRUG", "timesDetoxOnlyDrug", "STRING", "11", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.09", "SPENT L30D ALCOHOL", "spentL30dAlcohol", "STRING", "11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.11", "SPENT L30D DRUGS", "spentL30dDrugs", "STRING", "11", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.12", "DAYS TMT D/A L30D OUTP", "daysTmtDAL30dOutp", "STRING", "11", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.14", "DAYS L30D ALCOHOL PROB", "daysL30dAlcoholProb", "STRING", "11", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.15", "DAYS L30D DRUG PROB", "daysL30dDrugProb", "STRING", "11", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.16", "TROUBLED ALCOHOL L30D", "troubledAlcoholL30d", "POINTER", "11", "16", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.165", "TMT IMPORTANT ALCOHOL", "tmtImportantAlcohol", "POINTER", "11", "24", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.17", "TROUBLED DRUG L30D", "troubledDrugL30d", "POINTER", "11", "17", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.175", "TMT IMPORTANT DRUG", "tmtImportantDrug", "POINTER", "11", "25", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.18", "INTERVIEWER'S RATING ALCOHOL", "interviewerSRatingAlcohol", "STRING", "11", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.185", "INTERVIEWER'S RATING DRUG", "interviewerSRatingDrug", "STRING", "11", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.19", "PATIENT MISREP D/A", "patientMisrepDA", "SET_OF_CODES", "11", "19", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("11.21", "PATIENT INAB UNDSTND D/A", "patientInabUndstndDA", "SET_OF_CODES", "11", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("14.01", "ADM PROMPTED BY CJS", "admPromptedByCjs", "SET_OF_CODES", "14", "1", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14.02", "ON PROBATION OR PAROLE", "onProbationOrParole", "SET_OF_CODES", "14", "2", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
  }

  private static void addFields_604_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("14.03", "SHOPLIFTING/VANDALISM", "shopliftingVandalism", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.04", "PAROLE/PROBATION VIOLATIONS", "paroleProbationViolations", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.05", "DRUG CHARGES", "drugCharges", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.06", "FORGERY", "forgery", "STRING", "14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.07", "WEAPONS OFFENSE", "weaponsOffense", "STRING", "14", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.08", "BURGLARY LARCENY B & E", "burglaryLarcenyBE", "STRING", "14", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.09", "ROBBERY", "robbery", "STRING", "14", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.11", "ASSAULT", "assault", "STRING", "14", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.12", "ARSON", "arson", "STRING", "14", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.14", "RAPE", "rape", "STRING", "14", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.15", "HOMICIDE MANSLAUGHTER", "homicideManslaughter", "STRING", "14", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.16", "PROSTITUTION", "prostitution", "STRING", "14", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.17", "CONTEMPT OF COURT", "contemptOfCourt", "STRING", "14", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.18", "OTHER CHARGES", "otherCharges", "STRING", "14", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.19", "CONVICTIONS", "convictions", "STRING", "14", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.21", "DCVPI", "dcvpi", "STRING", "14", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.22", "DRIVING WHILE INTOXICATED", "drivingWhileIntoxicated", "STRING", "14", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.23", "MAJOR DRIVING VIOLATIONS", "majorDrivingViolations", "STRING", "14", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.24", "MONTH INCARCERATED LIFETIME", "monthIncarceratedLifetime", "STRING", "14", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.25", "MONTHS LAST INCARCERATION", "monthsLastIncarceration", "STRING", "14", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.26", "LAST INCARCERATED FOR", "lastIncarceratedFor", "POINTER", "14", "26", "604.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.265", "INCARCERATION CODE", "incarcerationCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.27", "AWAITING CTS", "awaitingCts", "SET_OF_CODES", "14", "27", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14.28", "FOR WHAT", "forWhat", "POINTER", "14", "28", "604.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.29", "DETAINED/INCARCERATED L30D", "detainedIncarceratedL30d", "STRING", "14", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.31", "ILLEGAL ACTIVITIES/PROFIT L30D", "illegalActivitiesProfitL30d", "STRING", "14", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.32", "LEGAL PROB SCALE", "legalProbScale", "POINTER", "14", "32", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.33", "LEGAL IMPORTANCE SCALE", "legalImportanceScale", "POINTER", "14", "33", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.34", "INTERVIEWER'S RATING LEGAL", "interviewerSRatingLegal", "STRING", "14", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.35", "PATIENT MISREP LEGAL", "patientMisrepLegal", "SET_OF_CODES", "14", "35", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14.36", "PATIENT INAB UNDSTND LEGAL", "patientInabUndstndLegal", "SET_OF_CODES", "14", "36", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14.5", "LEGAL COMMENT", "legalComment", "WORD_PROCESSING", "14.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.01", "MS GRANDMOTHER ALC", "msGrandmotherAlc", "POINTER", "15", "1", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.02", "MS GRANDMOTHER DRUG", "msGrandmotherDrug", "POINTER", "15", "2", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.03", "MS GRANDMOTHER PSYCH", "msGrandmotherPsych", "POINTER", "15", "3", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.04", "MS GRANDFATHER ALC", "msGrandfatherAlc", "POINTER", "15", "4", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.05", "MS GRANDFATHER DRUG", "msGrandfatherDrug", "POINTER", "15", "5", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.06", "MS GRANDFATHER PSYCH", "msGrandfatherPsych", "POINTER", "15", "6", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.07", "MS MOTHER ALC", "msMotherAlc", "POINTER", "15", "7", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.08", "MS MOTHER DRUG", "msMotherDrug", "POINTER", "15", "8", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.09", "MS MOTHER PSYCH", "msMotherPsych", "POINTER", "15", "9", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.11", "MS AUNT ALC", "msAuntAlc", "POINTER", "15", "11", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.12", "MS AUNT DRUG", "msAuntDrug", "POINTER", "15", "12", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.14", "MS AUNT PSYCH", "msAuntPsych", "POINTER", "15", "14", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.15", "MS UNCLE ALC", "msUncleAlc", "POINTER", "15", "15", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.16", "MS UNCLE DRUG", "msUncleDrug", "POINTER", "15", "16", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.17", "MS UNCLE PSYCH", "msUnclePsych", "POINTER", "15", "17", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.18", "FS GRANDMOTHER ALC", "fsGrandmotherAlc", "POINTER", "15", "18", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.19", "FS GRANDMOTHER DRUG", "fsGrandmotherDrug", "POINTER", "15", "19", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.21", "FS GRANDMOTHER PSYCH", "fsGrandmotherPsych", "POINTER", "15", "21", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.22", "FS GRANDFATHER ALC", "fsGrandfatherAlc", "POINTER", "15", "22", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.23", "FS GRANDFATHER DRUG", "fsGrandfatherDrug", "POINTER", "15", "23", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.24", "FS GRANDFATHER PSYCH", "fsGrandfatherPsych", "POINTER", "15", "24", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.25", "FS FATHER ALC", "fsFatherAlc", "POINTER", "15", "25", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.26", "FS FATHER DRUG", "fsFatherDrug", "POINTER", "15", "26", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.27", "FS FATHER PSYCH", "fsFatherPsych", "POINTER", "15", "27", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.01", "FS AUNT ALC", "fsAuntAlc", "POINTER", "16", "1", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.02", "FS AUNT DRUG", "fsAuntDrug", "POINTER", "16", "2", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.03", "FS AUNT PSYCH", "fsAuntPsych", "POINTER", "16", "3", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.04", "FS UNCLE ALC", "fsUncleAlc", "POINTER", "16", "4", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.05", "FS UNCLE DRUG", "fsUncleDrug", "POINTER", "16", "5", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.06", "FS UNCLE PSYCH", "fsUnclePsych", "POINTER", "16", "6", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.07", "BROTHER ALC", "brotherAlc", "POINTER", "16", "7", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.08", "BROTHER DRUG", "brotherDrug", "POINTER", "16", "8", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.09", "BROTHER PSYCH", "brotherPsych", "POINTER", "16", "9", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.11", "SISTER ALC", "sisterAlc", "POINTER", "16", "11", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.12", "SISTER DRUG", "sisterDrug", "POINTER", "16", "12", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.14", "SISTER PSYCH", "sisterPsych", "POINTER", "16", "14", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "FAMILY HISTORY COMMENT", "familyHistoryComment", "WORD_PROCESSING", "16.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "MARITIAL STATUS", "maritialStatus", "SET_OF_CODES", "17", "1", "", List.of("1:MARRIED", "2:REMARRIED", "3:WIDOWED", "4:SEPARATED", "5:DIVORCED", "6:NEVER MARRIED", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.02", "MARITIAL STATUS YRS", "maritialStatusYrs", "STRING", "17", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.03", "MARITIAL STATUS MOS", "maritialStatusMos", "STRING", "17", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.04", "SATISFIED WITH SITUATION", "satisfiedWithSituation", "SET_OF_CODES", "17", "4", "", List.of("0:NO", "1:INDIFFERENT", "2:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.05", "USUAL LIVING ARGMENTS P3Y", "usualLivingArgmentsP3y", "POINTER", "17", "5", "604.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.06", "ARRANGEMENTS LOT YRS", "arrangementsLotYrs", "STRING", "17", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.07", "ARRANGEMENTS LOT MOS", "arrangementsLotMos", "STRING", "17", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.08", "ARRANGEMENTS SATISFACTION", "arrangementsSatisfaction", "SET_OF_CODES", "17", "8", "", List.of("0:NO", "1:INDIFFERENT", "2:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.09", "LIVE W/ ANYONE W/ ALC PROB", "liveWAnyoneWAlcProb", "SET_OF_CODES", "17", "9", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.11", "LIVE W/ ANYONE W/ DRUG PROB", "liveWAnyoneWDrugProb", "SET_OF_CODES", "17", "11", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.12", "SPEND FREE TIME WITH", "spendFreeTimeWith", "SET_OF_CODES", "17", "12", "", List.of("1:FAMILY", "2:FRIENDS", "3:ALONE", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
  }

  private static void addFields_604_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("17.14", "SATISFIED SPENDING FREE TIME", "satisfiedSpendingFreeTime", "SET_OF_CODES", "17", "14", "", List.of("0:NO", "1:INDIFFERENT", "2:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17.15", "HOW MANY CLOSE FRIENDS", "howManyCloseFriends", "STRING", "17", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.16", "CLOSE WITH MOTHER", "closeWithMother", "POINTER", "17", "16", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.17", "CLOSE WITH FATHER", "closeWithFather", "POINTER", "17", "17", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.18", "CLOSE WITH BROTHERS/SISTERS", "closeWithBrothersSisters", "POINTER", "17", "18", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.19", "CLOSE WITH SEX PARTNER/SPOUSE", "closeWithSexPartnerSpouse", "POINTER", "17", "19", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.21", "CLOSE WITH CHILDREN", "closeWithChildren", "POINTER", "17", "21", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.22", "CLOSE WITH FRIENDS", "closeWithFriends", "POINTER", "17", "22", "604.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "PROBLEM W/ MOTHER P30D", "problemWMotherP30d", "SET_OF_CODES", "18", "1", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.02", "PROBLEM W/ MOTHER LIFE", "problemWMotherLife", "SET_OF_CODES", "18", "2", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.03", "PROBLEM W/ FATHER P30D", "problemWFatherP30d", "SET_OF_CODES", "18", "3", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.04", "PROBLEM W/ FATHER LIFE", "problemWFatherLife", "SET_OF_CODES", "18", "4", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.05", "PROBLEM W/ BRO/SIS P30D", "problemWBroSisP30d", "SET_OF_CODES", "18", "5", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.06", "PROBLEM W/ BRO/SIS LIFE", "problemWBroSisLife", "SET_OF_CODES", "18", "6", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.07", "PROBLEM W/ SEX PARTNER/SP P30D", "problemWSexPartnerSpP30d", "SET_OF_CODES", "18", "7", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.08", "PROBLEM W/ SEX PARTNER/SP LIFE", "problemWSexPartnerSpLife", "SET_OF_CODES", "18", "8", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.09", "PROBLEM W/ CHILDREN P30D", "problemWChildrenP30d", "SET_OF_CODES", "18", "9", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.11", "PROBLEM W/ CHILDREN LIFE", "problemWChildrenLife", "SET_OF_CODES", "18", "11", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.12", "PROBLEM W/ OSF P30D", "problemWOsfP30d", "SET_OF_CODES", "18", "12", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.125", "PROBLEM W/ OSF SPECIFY", "problemWOsfSpecify", "STRING", "18", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.14", "PROBLEM W/ OSF LIFE", "problemWOsfLife", "SET_OF_CODES", "18", "14", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.15", "PROBLEM W/ CF P30D", "problemWCfP30d", "SET_OF_CODES", "18", "15", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.16", "PROBLEM W/ CF LIFE", "problemWCfLife", "SET_OF_CODES", "18", "16", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.17", "PROBLEM W/ NEIGHBORS L30D", "problemWNeighborsL30d", "SET_OF_CODES", "18", "17", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.18", "PROBLEM W/ NEIGHBORS LIFE", "problemWNeighborsLife", "SET_OF_CODES", "18", "18", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.185", "PROBLEM W/CO WKRS P30D", "problemWCoWkrsP30d", "SET_OF_CODES", "18", "13", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.186", "PROBLEM W/CO WKRS LIFE", "problemWCoWkrsLife", "SET_OF_CODES", "18", "20", "", List.of("0:NO", "1:YES", "N:N/A", "X:uncertain/don't know"), false));
    list.add(new FileManDD.FieldSpec("18.19", "ABUSE EMOTIONALLY L30D", "abuseEmotionallyL30d", "SET_OF_CODES", "18", "19", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.195", "ABUSE EMOTIONALLY LIFE", "abuseEmotionallyLife", "SET_OF_CODES", "18", "30", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.21", "ABUSE PHYSICALLY L30D", "abusePhysicallyL30d", "SET_OF_CODES", "18", "21", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.215", "ABUSE PHYSICALLY LIFE", "abusePhysicallyLife", "SET_OF_CODES", "18", "33", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.22", "ABUSE SEXUALLY L30D", "abuseSexuallyL30d", "SET_OF_CODES", "18", "22", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.225", "ABUSE SEXUALLY LIFE", "abuseSexuallyLife", "SET_OF_CODES", "18", "34", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.23", "CONFLICT FAMILY P30D", "conflictFamilyP30d", "STRING", "18", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.24", "CONFILCT OTHER P30D", "confilctOtherP30d", "STRING", "18", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.25", "TROUBLED FAMILY PROBLEMS", "troubledFamilyProblems", "POINTER", "18", "25", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.26", "TROUBLED SOCIAL PROBLEMS", "troubledSocialProblems", "POINTER", "18", "26", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.27", "TREATMENT FAMILY PROBLEMS", "treatmentFamilyProblems", "POINTER", "18", "27", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.28", "TREATMENT SOCIAL PROBLEMS", "treatmentSocialProblems", "POINTER", "18", "28", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.29", "INTERVIEWER'S RATING FAMILY", "interviewerSRatingFamily", "STRING", "18", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.31", "FAMILY/SOC CONFIDENCE MISREP", "familySocConfidenceMisrep", "SET_OF_CODES", "18", "31", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.32", "FAMILY/SOC CONFIDENCE ITU", "familySocConfidenceItu", "SET_OF_CODES", "18", "32", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("18.5", "FAMILY/SOCIAL COMMENT", "familySocialComment", "WORD_PROCESSING", "18.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "TREATED IN HOSPITAL", "treatedInHospital", "STRING", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.02", "TREATED AS OPT OR PRIV PT", "treatedAsOptOrPrivPt", "STRING", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.03", "PENSION FOR PSY DIS", "pensionForPsyDis", "SET_OF_CODES", "19", "3", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.04", "EXP DEPRESSION P30D", "expDepressionP30d", "SET_OF_CODES", "19", "4", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.05", "EXP DEPRESSION LIFE", "expDepressionLife", "SET_OF_CODES", "19", "5", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.06", "EXP ANXIETY P30D", "expAnxietyP30d", "SET_OF_CODES", "19", "6", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.07", "EXP ANXIETY LIFE", "expAnxietyLife", "SET_OF_CODES", "19", "7", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.08", "EXP HALLUCINATIONS L30D", "expHallucinationsL30d", "SET_OF_CODES", "19", "8", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.09", "EXP HALLUCINATIONS LIFE", "expHallucinationsLife", "SET_OF_CODES", "19", "9", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.11", "EXP UCR L30D", "expUcrL30d", "SET_OF_CODES", "19", "11", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.12", "EXP UCR LIFE", "expUcrLife", "SET_OF_CODES", "19", "12", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.14", "EXP CONT VIO BEHAVIOR L30D", "expContVioBehaviorL30d", "SET_OF_CODES", "19", "14", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.15", "EXP CONT VIO BEHAVIOR LIFE", "expContVioBehaviorLife", "SET_OF_CODES", "19", "15", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.16", "EXP THOUGHTS SUICIDE L30D", "expThoughtsSuicideL30d", "SET_OF_CODES", "19", "16", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.17", "EXP THOUGHTS SUCIDE LIFE", "expThoughtsSucideLife", "SET_OF_CODES", "19", "17", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.18", "EXP ATTEMPTED SUICIDE L30D", "expAttemptedSuicideL30d", "SET_OF_CODES", "19", "18", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.19", "EXP ATTEMPTED SUICIDE LIFE", "expAttemptedSuicideLife", "SET_OF_CODES", "19", "19", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.21", "MEDS FOR PSY PROB L30D", "medsForPsyProbL30d", "SET_OF_CODES", "19", "21", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.22", "MEDS FOR PSY PROB LIFE", "medsForPsyProbLife", "SET_OF_CODES", "19", "22", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.23", "DAYS EXP PROB L30D", "daysExpProbL30d", "STRING", "19", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.24", "PSY PROB L30D RATING", "psyProbL30dRating", "POINTER", "19", "24", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.25", "PSY TMT RATING", "psyTmtRating", "POINTER", "19", "25", "604.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.26", "INTV DEPRESSED/WITHDRAWN", "intvDepressedWithdrawn", "SET_OF_CODES", "19", "26", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.27", "INTV HOSTILE", "intvHostile", "SET_OF_CODES", "19", "27", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.28", "INTV ANXIOUS/NERVOUS", "intvAnxiousNervous", "SET_OF_CODES", "19", "28", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.29", "INTV TROUBLE WITH RTTDPT", "intvTroubleWithRttdpt", "SET_OF_CODES", "19", "29", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.31", "INTV TROUBLE CCR", "intvTroubleCcr", "SET_OF_CODES", "19", "31", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.32", "INTV SUICIDAL THOUGHTS", "intvSuicidalThoughts", "SET_OF_CODES", "19", "32", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.33", "INTERVIEWER'S RATING PSY", "interviewerSRatingPsy", "STRING", "19", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.34", "PSY PATIENT'S MISREPRESENTATIN", "psyPatientSMisrepresentatin", "SET_OF_CODES", "19", "34", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.35", "PSY PATIENT'S INABILITY TO UND", "psyPatientSInabilityToUnd", "SET_OF_CODES", "19", "35", "", List.of("0:NO", "1:YES", "X:QUESTION NOT ANSWERED", "N:QUESTION NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("19.5", "PSYCHIATRIC COMMENT", "psychiatricComment", "WORD_PROCESSING", "19.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "LEISURE TIME ISSUES", "leisureTimeIssues", "WORD_PROCESSING", "200", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188", "SPIRITUAL ISSUES", "spiritualIssues", "WORD_PROCESSING", "201", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(317);
    addFields_604_0(list);
    addFields_604_1(list);
    addFields_604_2(list);
    addFields_604_3(list);
    return new FileManDD.FileSchema("604", "ADDICTION SEVERITY INDEX", "^YSTX(604,", List.copyOf(list));
  }

  private static void addFields_604_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TITLE", "title", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_604_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_604_26_0(list);
    return new FileManDD.FileSchema("604.26", "ASI PROGRAM TYPE", "^YSTX(604.26,", List.copyOf(list));
  }

  private static void addFields_604_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_3_0(list);
    return new FileManDD.FileSchema("604.3", "ASI LEGAL CODE", "^YSTX(604.3,", List.copyOf(list));
  }

  private static void addFields_604_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ARRANGEMENT", "arrangement", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_4_0(list);
    return new FileManDD.FileSchema("604.4", "ASI LIVING ARRANGEMENTS", "^YSTX(604.4,", List.copyOf(list));
  }

  private static void addFields_604_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RATING", "rating", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_45_0(list);
    return new FileManDD.FileSchema("604.45", "ASI PATIENT RATING SCALE", "^YSTX(604.45,", List.copyOf(list));
  }

  private static void addFields_604_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ROA", "roa", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_48_0(list);
    return new FileManDD.FileSchema("604.48", "ASI ROUTE OF ADMINISTRATION", "^YSTX(604.48,", List.copyOf(list));
  }

  private static void addFields_604_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CATEGORY", "category", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_5_0(list);
    return new FileManDD.FileSchema("604.5", "ASI FAMILY HX CODES", "^YSTX(604.5,", List.copyOf(list));
  }

  private static void addFields_604_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_604_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_604_55_0(list);
    return new FileManDD.FileSchema("604.55", "ASI FOLLOW UP", "^YSTX(604.55,", List.copyOf(list));
  }

  private static void addFields_604_66_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER NUMBER", "orderNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTION", "question", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FIELD NUMBER", "fieldNumber", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FULL", "full", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LITE", "lite", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FOLLOWUP", "followup", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEFAULT", "defaultVal", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ENTRY EXECUTE", "entryExecute", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EXIT EXECUTE", "exitExecute", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REQUIRED", "required", "SET_OF_CODES", "0", "8", "", List.of("1:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("12", "ID", "id", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VERBOSE QUESTION", "verboseQuestion", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "HINT", "hint", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REPHRASE", "rephrase", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_604_66() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_604_66_0(list);
    return new FileManDD.FileSchema("604.66", "ASI QUICK FORM", "^YSTX(604.66,", List.copyOf(list));
  }

  private static void addFields_604_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_68_0(list);
    return new FileManDD.FileSchema("604.68", "ASI NARRATIVE", "^YSTX(604.68,", List.copyOf(list));
  }

  private static void addFields_604_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROBLEM", "problem", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_604_77_0(list);
    return new FileManDD.FileSchema("604.77", "ASI SUBSTANCE CODE", "^YSTX(604.77,", List.copyOf(list));
  }

  private static void addFields_604_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUGGESTED FORM", "suggestedForm", "SET_OF_CODES", "0", "2", "", List.of("F:FULL", "L:LITE"), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTRY MODE PROMPT", "entryModePrompt", "SET_OF_CODES", "0", "3", "", List.of("O:ON-LINE", "C:CLERK"), false));
    list.add(new FileManDD.FieldSpec(".04", "ALLOW DEFAULTS", "allowDefaults", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "ASK TIU PROGRESS NOTES", "askTiuProgressNotes", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "ALLOW BRANCHING", "allowBranching", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "ASI MANAGERS", "asiManagers", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NATIONAL DATABASE ADDRESS", "nationalDatabaseAddress", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_604_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_604_8_0(list);
    return new FileManDD.FileSchema("604.8", "ASI PARAMETERS", "^YSTX(604.8,", List.copyOf(list));
  }

  private static void addFields_605_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE DATE", "inactiveDate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COLUMNS", "columns", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENTS", "instruments", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_605_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_605_1_0(list);
    return new FileManDD.FileSchema("605.1", "MH DASHBOARD WIDGET", "^YSD(605.1,", List.copyOf(list));
  }

  private static void addFields_615_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROBLEM", "problem", "MULTIPLE", "PL", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_615() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_0(list);
    return new FileManDD.FileSchema("615", "MH CLINICAL FILE", "^YS(615,", List.copyOf(list));
  }

  private static void addFields_615_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE ENTRY DATE", "fileEntryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME APPLIED", "dateTimeApplied", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "WARD", "ward", "POINTER", "0", "4", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NAME OF NURSE PRESENT", "nameOfNursePresent", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "NURSING SHIFT", "nursingShift", "POINTER", "0", "6", "211.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PATIENT SEARCHED", "patientSearched", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "SEARCH COMMENT", "searchComment", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INITIAL TRANSCRIBER", "initialTranscriber", "POINTER", "1", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF SECLUSION/RESTRAINT", "typeOfSeclusionRestraint", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ATTEMPTED ALTERNATIVES", "attemptedAlternatives", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DIAGNOSIS", "diagnosis", "STRING", "7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "LAST4 SSN", "last4Ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REASONS FOR S/R", "reasonsForSR", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "MEDICATIONS", "medications", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BEHAVIOR REQUIRED FOR RELEASE", "behaviorRequiredForRelease", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ORDERED BY", "orderedBy", "POINTER", "25", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "ORDER TYPE", "orderType", "SET_OF_CODES", "25", "2", "", List.of("w:WRITTEN", "e:EMERGENCY", "p:PHONE"), true));
    list.add(new FileManDD.FieldSpec("27", "DATE/TIME OF ORDER", "dateTimeOfOrder", "DATE_FM", "25", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "DATE ORDER CHANGED", "dateOrderChanged", "DATE_FM", "25", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "GENERAL COMMENTS", "generalComments", "WORD_PROCESSING", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "RELEASE ORDERED BY", "releaseOrderedBy", "POINTER", "40", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("41", "PERSONNEL EFFECTING RELEASE", "personnelEffectingRelease", "POINTER", "40", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("42", "TIME REMOVED", "timeRemoved", "DATE_FM", "40", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("43", "RELEASE TRANSCRIBER", "releaseTranscriber", "POINTER", "40", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("44", "RELEASE FILED", "releaseFiled", "DATE_FM", "40", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("45", "CIRCUMSTANCES/FURTHER ACTIONS", "circumstancesFurtherActions", "WORD_PROCESSING", "45", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REVIEWED BY", "reviewedBy", "POINTER", "50", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("51", "ACTION", "action", "SET_OF_CODES", "50", "2", "", List.of("A:APPROPRIATE", "I:INAPPROPRIATE", "O:OTHER (See Reviewer's Comments)"), true));
    list.add(new FileManDD.FieldSpec("52", "ACTUAL DATE OF REVIEW", "actualDateOfReview", "DATE_FM", "50", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("53", "REVIEW TRANSCRIBER", "reviewTranscriber", "POINTER", "50", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("54", "REVIEW FILED", "reviewFiled", "DATE_FM", "50", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55", "REVIEWER'S COMMENTS", "reviewerSComments", "WORD_PROCESSING", "55", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OBSERVATION CHECK TIME", "observationCheckTime", "MULTIPLE", "60", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_615_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_615_2_0(list);
    return new FileManDD.FileSchema("615.2", "SECLUSION/RESTRAINT", "^YS(615.2,", List.copyOf(list));
  }

  private static void addFields_615_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_615_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_5_0(list);
    return new FileManDD.FileSchema("615.5", "S/R REASONS", "^YSR(615.5,", List.copyOf(list));
  }

  private static void addFields_615_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_615_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_6_0(list);
    return new FileManDD.FileSchema("615.6", "S/R CATEGORY", "^YSR(615.6,", List.copyOf(list));
  }

  private static void addFields_615_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CRITERIA", "criteria", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_615_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_7_0(list);
    return new FileManDD.FileSchema("615.7", "S/R RELEASE CRITERIA", "^YSR(615.7,", List.copyOf(list));
  }

  private static void addFields_615_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ALTERNATIVE", "alternative", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_615_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_8_0(list);
    return new FileManDD.FileSchema("615.8", "S/R ALTERNATIVES", "^YSR(615.8,", List.copyOf(list));
  }

  private static void addFields_615_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CHECKLIST ITEM", "checklistItem", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_615_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_615_9_0(list);
    return new FileManDD.FileSchema("615.9", "S/R OBSERVATION CHECKLIST", "^YSR(615.9,", List.copyOf(list));
  }

  private static void addFields_617_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WARD", "ward", "POINTER", "0", "2", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "SORT BY ELIGIBILITY", "sortByEligibility", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_617() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_617_0(list);
    return new FileManDD.FileSchema("617", "MH WAIT LIST", "^YSG(\"WAIT\",", List.copyOf(list));
  }

  private static void addFields_618_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WARD", "ward", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FACE SHEET ORDER", "faceSheetOrder", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.2", "LIST SUBTOTAL", "listSubtotal", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("2.3", "ZERO SUBTOTAL", "zeroSubtotal", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.4", "SUBTOTAL TITLE", "subtotalTitle", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "LINE FEED", "lineFeed", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.7", "WARD NOT DIVIDED INTO TEAMS", "wardNotDividedIntoTeams", "SET_OF_CODES", "0", "8", "", List.of("1:NOT DIVIDED INTO TEAMS/ONLY 1 TEAM", "0:HAS MULTIPLE TEAMS"), false));
    list.add(new FileManDD.FieldSpec("2.8", "DEFAULT TEAM", "defaultTeam", "POINTER", "0", "9", "618.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TEAM ROTATION 1", "teamRotation1", "POINTER", "ROT", "1", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TEAM ROTATION 2", "teamRotation2", "POINTER", "ROT", "2", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "TEAM ROTATION 3", "teamRotation3", "POINTER", "ROT", "3", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "TEAM ROTATION 4", "teamRotation4", "POINTER", "ROT", "4", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "TEAM ROTATION 5", "teamRotation5", "POINTER", "ROT", "5", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COST OF TREATMENT PER DAY", "costOfTreatmentPerDay", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "11", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "BEDSECTION", "bedsection", "POINTER", "0", "12", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BOARDED ON PSYCHIATRY", "boardedOnPsychiatry", "MULTIPLE", "BED", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVATE WARD", "inactivateWard", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_618() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_618_0(list);
    return new FileManDD.FileSchema("618", "MENTAL HEALTH CENSUS", "^YSG(\"CEN\",", List.copyOf(list));
  }

  private static void addFields_618_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "WARD LOCATION", "wardLocation", "POINTER", "1", "1", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "SYNONYM", "synonym", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".8", "INACTIVE", "inactive", "SET_OF_CODES", "1", "5", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".9", "REPORT ORDER", "reportOrder", "NUMBER", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PHYSICIAN", "physician", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PSYCHOLOGIST", "psychologist", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SOCIAL WORKER", "socialWorker", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIMARY NURSE", "primaryNurse", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VOCATIONAL SPECIALIST", "vocationalSpecialist", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "THERAPIST 1", "therapist1", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "THERAPIST 2", "therapist2", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TEAM LEADER", "teamLeader", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TEAM BEDS", "teamBeds", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ADMIT IN ROTATION", "admitInRotation", "SET_OF_CODES", "1", "4", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("11", "LOCAL TITLE FOR LISTED STAFF", "localTitleForListedStaff", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "MASTER TX PLAN DUE", "masterTxPlanDue", "NUMBER", "TXP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TREATMENT PLAN UPDATE DUE", "treatmentPlanUpdateDue", "NUMBER", "TXP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "INTERVIEW/TEST", "interviewTest", "MULTIPLE", "TEST", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_618_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_618_2_0(list);
    return new FileManDD.FileSchema("618.2", "MENTAL HEALTH TEAM", "^YSG(\"SUB\",", List.copyOf(list));
  }

  private static void addFields_618_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE ENTRY DATE", "fileEntryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UNIT ENTRY DATE", "unitEntryDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TEAM", "team", "POINTER", "0", "4", "618.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STAFF", "staff", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PHYSICIAN", "physician", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RESIDENT", "resident", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LEGAL STATUS", "legalStatus", "SET_OF_CODES", "1", "1", "", List.of("v:VOLUNTARY", "i:INVOLUNTARY"), false));
    list.add(new FileManDD.FieldSpec("8", "OPEN/CLOSED", "openClosed", "SET_OF_CODES", "1", "2", "", List.of("o:OPEN", "c:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("9", "LEVEL", "level", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MASTER TX PLAN", "masterTxPlan", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TX PLAN UPDATE", "txPlanUpdate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "HAIR COLOR", "hairColor", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EYE COLOR", "eyeColor", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "HEIGHT (INCHES)", "heightInches", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "WEIGHT", "weight", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PHYSICAL DESCRIPTION", "physicalDescription", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MEDICAL ALERT", "medicalAlert", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SPECIAL DIET", "specialDiet", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INPATIENT COMMENTS", "inpatientComments", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PAST TEAMS", "pastTeams", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "WARD", "ward", "POINTER", "7", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "DISCHARGE/TRANSFER DATE", "dischargeTransferDate", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ADMISSION POINTER", "admissionPointer", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CURRENT TEAM", "currentTeam", "POINTER", "7", "4", "618.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("500000", "LAST PHYSICAL EXAM", "lastPhysicalExam", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_618_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_618_4_0(list);
    return new FileManDD.FileSchema("618.4", "MENTAL HEALTH INPT", "^YSG(\"INP\",", List.copyOf(list));
  }

  private static void addFields_620_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PROBLEM", "problem", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UPPER", "upper", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_620() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_620_0(list);
    return new FileManDD.FileSchema("620", "PROBLEM", "^DIC(620,", List.copyOf(list));
  }

  private static void addFields_625_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INDICATOR", "indicator", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UPPER", "upper", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_625() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_625_0(list);
    return new FileManDD.FileSchema("625", "INDICATOR", "^DIC(625,", List.copyOf(list));
  }

  private static void addFields_627_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "*NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "*ICDA NUMBER", "icdaNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "*DSMIII SPECIFICATION", "dsmiiiSpecification", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "*KEYWORD FRAGMENTS", "keywordFragments", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "*NUMERIC", "numeric", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DSM DISORDER IEN", "dsmDisorderIen", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_627() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_627_0(list);
    return new FileManDD.FileSchema("627", "DSM3", "^DIC(627,", List.copyOf(list));
  }

  private static void addFields_627_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ICD9 NUMBER", "icd9Number", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUALIFIER STRING", "qualifierString", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DSM DISORDER IEN", "dsmDisorderIen", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "KEY WORD FRAGMENTS", "keyWordFragments", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SHORT TITLE", "shortTitle", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_627_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_627_5_0(list);
    return new FileManDD.FileSchema("627.5", "DSM-III-R", "^DIC(627.5,", List.copyOf(list));
  }

  private static void addFields_627_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DSM VERSION", "dsmVersion", "SET_OF_CODES", "0", "2", "", List.of("3:DSM3", "3R:DSM-III-R", "4:DSM-IV"), false));
    list.add(new FileManDD.FieldSpec("3", "SOURCE IEN", "sourceIen", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DSM3 SPECIFICATION", "dsm3Specification", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ICD VERSION", "icdVersion", "SET_OF_CODES", "0", "8", "", List.of("9:ICD9", "10:ICD10"), false));
    list.add(new FileManDD.FieldSpec("9", "ICDA NUMBER", "icdaNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SHORT NAME", "shortName", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "COMMENT", "comment", "STRING", "C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DISORDER NAME", "disorderName", "STRING", "D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "KEYWORDS", "keywords", "STRING", "K", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "QUALIFIER STRING", "qualifierString", "MULTIPLE", "Q", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_627_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_627_7_0(list);
    return new FileManDD.FileSchema("627.7", "DSM", "^YSD(627.7,", List.copyOf(list));
  }

  private static void addFields_627_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE ENTRY DATE", "fileEntryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME OF DIAGNOSIS", "dateTimeOfDiagnosis", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DIAGNOSIS BY", "diagnosisBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSCRIBER", "transcriber", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DIAGNOSIS", "diagnosis", "POINTER", "1", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS (V/P/R/I/N/RU)", "statusVPRINRu", "SET_OF_CODES", "1", "2", "", List.of("v:VERIFIED", "p:PROVISIONAL", "r:REFORMULATED", "i:INACTIVE", "n:NOT FOUND", "ru:RULE OUT"), true));
    list.add(new FileManDD.FieldSpec("7", "CONDITION", "condition", "SET_OF_CODES", "1", "4", "", List.of("A:ACTIVE", "I:INACTIVATED"), true));
    list.add(new FileManDD.FieldSpec("8", "INACTIVATED DATE", "inactivatedDate", "DATE_FM", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "STATUS CHANGED", "statusChanged", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "DXLS", "dxls", "SET_OF_CODES", "1", "3", "", List.of("y:YES", "n:NO", "c:CHANGED"), true));
    list.add(new FileManDD.FieldSpec("50", "MODIFIERS", "modifiers", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PSYCHOSOCIAL STRESSOR", "psychosocialStressor", "STRING", "60", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SEVERITY CODE", "severityCode", "SET_OF_CODES", "60", "2", "", List.of("1:NONE", "2:MILD", "3:MODERATE", "4:SEVERE", "5:EXTREME", "6:CATASTROPHIC", "0:INADEQUATE INFORMATION/NO CHANGE IN CONDITION"), false));
    list.add(new FileManDD.FieldSpec("65", "AXIS 5", "axis5", "NUMBER", "60", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PATIENT TYPE", "patientType", "SET_OF_CODES", "60", "4", "", List.of("I:In-Patient", "O:Out-Patient"), false));
    list.add(new FileManDD.FieldSpec("80", "COMMENT", "comment", "WORD_PROCESSING", "80", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_627_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_627_8_0(list);
    return new FileManDD.FileSchema("627.8", "DIAGNOSTIC RESULTS - MENTAL HEALTH", "^YSD(627.8,", List.copyOf(list));
  }

  private static void addFields_627_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NAME", "entryName", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROMPT", "prompt", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REPLIES", "replies", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ASK MORE THAN ONCE", "askMoreThanOnce", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "DSM VERSIONS", "dsmVersions", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_627_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_627_9_0(list);
    return new FileManDD.FileSchema("627.9", "DSM MODIFIERS", "^DIC(627.9,", List.copyOf(list));
  }

  private static void addFields_90_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "PHY", "phy", "MULTIPLE", "PE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "*PRINCIPAL DSM-III DX DATE", "principalDsmIiiDxDate", "DATE_FM", "DX1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*PRINCIPAL DSM-III DIAGNOSIS", "principalDsmIiiDiagnosis", "POINTER", "DX1", "2", "627", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.4", "*X DSM-III DIAGNOSIS DATE", "xDsmIiiDiagnosisDate", "DATE_FM", "DX1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.6", "*X DSM-III DIAGNOSIS", "xDsmIiiDiagnosis", "POINTER", "DX1", "4", "627", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "*DSM-III DIAGNOSIS", "dsmIiiDiagnosis", "MULTIPLE", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "*AXIS 4", "axis4", "SET_OF_CODES", "DXM", "1", "", List.of("1:NONE", "2:MINIMAL", "3:MILD", "4:MODERATE", "5:SEVERE", "6:EXTREME", "7:CATASTROPHIC", "0:UNSPECIFIED"), false));
    list.add(new FileManDD.FieldSpec("105", "*AXIS 4 DATE", "axis4Date", "DATE_FM", "DXM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "*AXIS 4 BY", "axis4By", "POINTER", "DXM", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "*AXIS 5", "axis5", "SET_OF_CODES", "DXM", "4", "", List.of("1:SUPERIOR", "2:VERY GOOD", "3:GOOD", "4:FAIR", "5:POOR", "6:VERY POOR", "7:GROSSLY IMPAIRED", "0:UNSPECIFIED"), false));
    list.add(new FileManDD.FieldSpec("108", "*AXIS 5 DATE", "axis5Date", "DATE_FM", "DXM", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "*AXIS 5 BY", "axis5By", "POINTER", "DXM", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*PAST PRINCIPAL DX", "pastPrincipalDx", "MULTIPLE", "PDX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "*PAST X DIAGNOSIS", "pastXDiagnosis", "MULTIPLE", "XDX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "*PRINCIPLE ICD9 DX DATE", "principleIcd9DxDate", "DATE_FM", "DX2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "*PRINCIPAL ICD9 DIAGNOSIS", "principalIcd9Diagnosis", "POINTER", "DX2", "2", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("113.4", "*X ICD9 DIAGNOSIS DATE", "xIcd9DiagnosisDate", "DATE_FM", "DX2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.6", "*X ICD9 DIAGNOSIS", "xIcd9Diagnosis", "POINTER", "DX2", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "*ICD9 DIAGNOSIS", "icd9Diagnosis", "MULTIPLE", "PHDX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "*PAST PRINCIPAL ICD9 DX", "pastPrincipalIcd9Dx", "MULTIPLE", "PPDX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "*PAST ICD9 X DIAGNOSIS", "pastIcd9XDiagnosis", "MULTIPLE", "XPDX", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_90() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_90_0(list);
    return new FileManDD.FileSchema("90", "MEDICAL RECORD", "^MR(", List.copyOf(list));
  }

  private static void addFields_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "*PROGRESS NOTES", "progressNotes", "MULTIPLE", "PN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HISTORY PART ONE", "historyPartOne", "MULTIPLE", "HX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*TXP DESCRIPTION", "txpDescription", "MULTIPLE", "TP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*TXP ADDITIONAL PLANS", "txpAdditionalPlans", "MULTIPLE", "TPA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CRISIS NOTES", "crisisNotes", "MULTIPLE", "CN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MESSAGES", "messages", "MULTIPLE", "MS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_99_0(list);
    return new FileManDD.FileSchema("99", "PT. TEXT", "^PTX(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(627.7) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String code,
      String dsmVersion,
      Double sourceIen,
      String dsm3Specification,
      String icdVersion,
      String icdaNumber,
      String shortName,
      String comment,
      String disorderName,
      String keywords,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "627.7",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("C", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("K", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, code);
      if (dsmVersion != null && !dsmVersion.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, dsmVersion);
      if (sourceIen != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(sourceIen));
      if (dsm3Specification != null && !dsm3Specification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dsm3Specification);
      if (icdVersion != null && !icdVersion.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, icdVersion);
      if (icdaNumber != null && !icdaNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, icdaNumber);
      if (shortName != null && !shortName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, shortName);
      if (comment != null && !comment.isEmpty()) byNode.computeIfAbsent("C", k -> new LinkedHashMap<>()).put(1, comment);
      if (disorderName != null && !disorderName.isEmpty()) byNode.computeIfAbsent("D", k -> new LinkedHashMap<>()).put(1, disorderName);
      if (keywords != null && !keywords.isEmpty()) byNode.computeIfAbsent("K", k -> new LinkedHashMap<>()).put(1, keywords);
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
      return new State(id, "YS", 166, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ys-166-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ys-166-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ys-166-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public YS166Entity(EventSourcedEntityContext context) {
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

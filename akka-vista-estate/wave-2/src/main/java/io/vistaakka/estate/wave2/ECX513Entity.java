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
 *   Prefix: ECX | Name: DSS EXTRACTS | ^DIC(9.4) IEN: 513 | Wave: 2
 *   Owned FileMan Files: 37 (37 with live ^DD schemas, 1906 total ^DD fields) | Primary File: #728.441 (^ECX(728.441,)
 *   Mapped RPCs: 0 | MUMPS Routines: 307
 */
@Component(id = "vista-ecx-513")
public class ECX513Entity extends EventSourcedEntity<ECX513Entity.State, ECX513Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("727.1:^ECX(727.1,", "727.2:^ECX(727.2,", "727.29:^ECX(727.29,", "727.3:^ECX(727.3,", "727.4:^ECX(727.4,", "727.5:^ECX(727.5,", "727.7:^ECX(727.7,", "727.802:^ECX(727.802,", "727.804:^ECX(727.804,", "727.805:^ECX(727.805,", "727.806:^ECX(727.806,", "727.808:^ECX(727.808,", "727.809:^ECX(727.809,", "727.81:^ECX(727.81,", "727.811:^ECX(727.811,", "727.812:^ECX(727.812,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "728.441";
  public static final int DD_FILES_TYPED = 37;
  public static final int DD_FIELDS_TYPED = 1906;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("727.1", buildSchema_727_1());
    map.put("727.2", buildSchema_727_2());
    map.put("727.29", buildSchema_727_29());
    map.put("727.3", buildSchema_727_3());
    map.put("727.4", buildSchema_727_4());
    map.put("727.5", buildSchema_727_5());
    map.put("727.7", buildSchema_727_7());
    map.put("727.802", buildSchema_727_802());
    map.put("727.804", buildSchema_727_804());
    map.put("727.805", buildSchema_727_805());
    map.put("727.806", buildSchema_727_806());
    map.put("727.808", buildSchema_727_808());
    map.put("727.809", buildSchema_727_809());
    map.put("727.81", buildSchema_727_81());
    map.put("727.811", buildSchema_727_811());
    map.put("727.812", buildSchema_727_812());
    map.put("727.813", buildSchema_727_813());
    map.put("727.814", buildSchema_727_814());
    map.put("727.815", buildSchema_727_815());
    map.put("727.817", buildSchema_727_817());
    map.put("727.819", buildSchema_727_819());
    map.put("727.823", buildSchema_727_823());
    map.put("727.824", buildSchema_727_824());
    map.put("727.825", buildSchema_727_825());
    map.put("727.826", buildSchema_727_826());
    map.put("727.827", buildSchema_727_827());
    map.put("727.829", buildSchema_727_829());
    map.put("727.831", buildSchema_727_831());
    map.put("727.832", buildSchema_727_832());
    map.put("727.833", buildSchema_727_833());
    map.put("728", buildSchema_728());
    map.put("728.44", buildSchema_728_44());
    map.put("728.441", buildSchema_728_441());
    map.put("728.442", buildSchema_728_442());
    map.put("728.45", buildSchema_728_45());
    map.put("728.46", buildSchema_728_46());
    map.put("729", buildSchema_729());
    return Map.copyOf(map);
  }

  private static void addFields_727_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXTRACT NAME", "extractName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FREQUENCY", "frequency", "SET_OF_CODES", "0", "3", "", List.of("D:DAILY", "W:WEEKLY", "M:MONTHLY"), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS AGO", "daysAgo", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ROUTINE", "routine", "STRING", "ROU", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "OFFSET", "offset", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUEUED", "queued", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE", "type", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "HEADER CODE", "headerCode", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "GROUP", "group", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "AUDIT DESCRIPTION", "auditDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RUNNING PIECE", "runningPiece", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "MAX. LINES PER MESSAGE", "maxLinesPerMessage", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "INACTIVE", "inactive", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_727_1_0(list);
    return new FileManDD.FileSchema("727.1", "EXTRACT DEFINITIONS", "^ECX(727.1,", List.copyOf(list));
  }

  private static void addFields_727_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DSS LAB TEST", "dssLabTest", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BLOOD SPECIMEN", "bloodSpecimen", "MULTIPLE", "BL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "URINE SPECIMEN", "urineSpecimen", "MULTIPLE", "UR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FECES SPECIMEN", "fecesSpecimen", "MULTIPLE", "FE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_727_2_0(list);
    return new FileManDD.FileSchema("727.2", "DSS LAB TESTS", "^ECX(727.2,", List.copyOf(list));
  }

  private static void addFields_727_29_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOINC CODE", "loincCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DSS LAR TEST NUMBER", "dssLarTestNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DSS TEST NAME", "dssTestName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DSS REPORTING UNITS", "dssReportingUnits", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LOINC NAME", "loincName", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_29() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_727_29_0(list);
    return new FileManDD.FileSchema("727.29", "DSS LOINC FILE", "^ECX(727.29,", List.copyOf(list));
  }

  private static void addFields_727_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DSS DIVISION IDENTIFIER", "dssDivisionIdentifier", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_727_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_727_3_0(list);
    return new FileManDD.FileSchema("727.3", "DSS DIVISION IDENTIFIER", "^ECX(727.3,", List.copyOf(list));
  }

  private static void addFields_727_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEDICAL CENTER WARD", "medicalCenterWard", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DSS DEPARTMENT", "dssDepartment", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_727_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_727_4_0(list);
    return new FileManDD.FileSchema("727.4", "DSS WARD", "^ECX(727.4,", List.copyOf(list));
  }

  private static void addFields_727_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEST NAME", "testName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVATION DATE", "activationDate", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_727_5_0(list);
    return new FileManDD.FileSchema("727.5", "DSS MH TESTS", "^ECX(727.5,", List.copyOf(list));
  }

  private static void addFields_727_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESULT", "result", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSLATION CODE", "translationCode", "SET_OF_CODES", "0", "2", "", List.of("0:Negative, Non-Reactive", "1:Positive, Reactive", "2:Borderline, Indeterminate", "3:Test Not Performed, Qty not sufficient or other reason", "5:Result cannot be translated"), true));
  }

  private static FileManDD.FileSchema buildSchema_727_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_727_7_0(list);
    return new FileManDD.FileSchema("727.7", "LAB RESULTS TRANSLATION", "^ECX(727.7,", List.copyOf(list));
  }

  private static void addFields_727_802_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "SET_OF_CODES", "0", "11", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("11", "DATE OF BIRTH", "dateOfBirth", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PLACEHOLD RELIGION", "placeholdReligion", "POINTER", "0", "13", "13", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EMPLOYMENT STATUS", "employmentStatus", "SET_OF_CODES", "0", "14", "", List.of("1:EMPLOYED FULL TIME", "2:EMPLOYED PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLOYED", "5:RETIRED", "6:ACTIVE DUTY MILITARY", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14", "HEALTH INSURANCE", "healthInsurance", "SET_OF_CODES", "0", "15", "", List.of("1:INSURED", "0:UNINSURED"), false));
    list.add(new FileManDD.FieldSpec("15", "STATE", "state", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "COUNTY", "county", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ZIP+4", "zip4", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ELIGIBILITY", "eligibility", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "VETERAN", "veteran", "SET_OF_CODES", "0", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "VIETNAM", "vietnam", "SET_OF_CODES", "0", "21", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("21", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "0", "22", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "0", "23", "", List.of("N:NO", "Y:YES", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("23", "POW STATUS", "powStatus", "SET_OF_CODES", "0", "24", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("24", "PERIOD OF SERVICE", "periodOfService", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "SET_OF_CODES", "0", "26", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("26", "MARITAL STATUS", "maritalStatus", "POINTER", "0", "27", "11", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "WARD", "ward", "POINTER", "0", "28", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ATTENDING PHYSICIAN", "attendingPhysician", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "31", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLD DRG", "placeholdDrg", "POINTER", "0", "32", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PLACEHOLDER", "placeholder", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TIME", "time", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PLACEHOLD RACE", "placeholdRace", "STRING", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PRIMARY WARD PROVIDER", "primaryWardProvider", "STRING", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PLACEHOLDER", "placeholder2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER", "placeholder3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PLACEHOLDER", "placeholder4", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PLACEHOLDER", "placeholder5", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ADMISSION ELIGIBILITY", "admissionEligibility", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "7", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("44", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "1", "8", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLD SHARE AGREEMNT PAYOR", "placeholdShareAgreemntPayor", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLD SHARE AGREEMNT INSUR", "placeholdShareAgreemntInsur", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLDER", "placeholder6", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DOM, PRRTP AND SAARTP", "domPrrtpAndSaartp", "SET_OF_CODES", "1", "16", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("53", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ENCOUNTER SHAD", "encounterShad", "SET_OF_CODES", "1", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("56", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "21", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("58", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "POW LOCATION", "powLocation", "POINTER", "1", "25", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SOURCE OF ADMISSION", "sourceOfAdmission", "SET_OF_CODES", "1", "26", "", List.of("1:HOSPITAL", "2:NHCU", "3:DOMICILIARY", "4:MILITARY HOSPITAL", "5:CNH"), false));
    list.add(new FileManDD.FieldSpec("63", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "31", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("68", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "32", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("69", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "33", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("70", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "1", "35", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("72", "PLACEHOLD NAT'L PAT REC FLAG", "placeholdNatLPatRecFlag", "SET_OF_CODES", "1", "36", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("73", "ATTENDING PHYSICIAN PC", "attendingPhysicianPc", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PRIMARY WARD PROVIDER PC", "primaryWardProviderPc", "STRING", "1", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "1", "39", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("76", "ERI", "eri", "STRING", "1", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "AGENT ORANGE ENC INDICATOR", "agentOrangeEncIndicator", "SET_OF_CODES", "1", "41", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("78", "ENCOUNTER SWAC", "encounterSwac", "STRING", "1", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "ENC HEAD/NECK CA", "encHeadNeckCa", "STRING", "1", "43", "", List.of(), false));
  }

  private static void addFields_727_802_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "ENCOUNTER MST", "encounterMst", "STRING", "1", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "RADIATION ENCOUNTER INDICATOR", "radiationEncounterIndicator", "STRING", "1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "OEF/OIF", "oefOif", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "ATTENDING PHYSICIAN NPI", "attendingPhysicianNpi", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "PRIMARY WARD PROVIDER NPI", "primaryWardProviderNpi", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "ADMIT OUTPATIENT TX FLAG", "admitOutpatientTxFlag", "SET_OF_CODES", "2", "7", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("89", "COUNTRY CODE", "countryCode", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PATCAT", "patcat", "SET_OF_CODES", "2", "9", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("91", "ADMIT SOURCE", "admitSource", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "ED DISPOSITION CODE", "edDispositionCode", "SET_OF_CODES", "2", "11", "", List.of("A:ADMIT", "D:DECEASED", "E:ERROR", "L:LEFT", "R:REFERRED", "T:TRANSFERRED", "U:UNKNOWN", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("93", "PRIMARY ICD-10 CODE", "primaryIcd10Code", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("95", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "2", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("96", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "2", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("97", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "2", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "PATIENT DIVISION", "patientDivision", "STRING", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NEW MPI", "newMpi", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "4", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_802() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(103);
    addFields_727_802_0(list);
    addFields_727_802_1(list);
    return new FileManDD.FileSchema("727.802", "ADMISSION EXTRACT", "^ECX(727.802,", List.copyOf(list));
  }

  private static void addFields_727_804_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLACEHOLDER1", "placeholder1", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "11", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "12", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE OF BIRTH", "dateOfBirth", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ELIGIBILITY", "eligibility", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "VETERAN", "veteran", "SET_OF_CODES", "0", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "TIME", "time", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PRIMARY CARE TEAM", "primaryCareTeam", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PRIMARY CARE PROVIDER", "primaryCareProvider", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROVIDER", "provider", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RACE", "race", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DSS IDENTIFIER", "dssIdentifier", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DSS DEPT.", "dssDept", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PC PROVIDER NPI", "pcProviderNpi", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SET PIECE", "setPiece", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "7", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("29", "POW LOCATION", "powLocation", "POINTER", "1", "8", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "1", "9", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("31", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "10", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("32", "SHARING AGREEMENT PAYOR", "sharingAgreementPayor", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SHARING AGREEMENT INSURANCE", "sharingAgreementInsurance", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "13", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer"), false));
    list.add(new FileManDD.FieldSpec("35", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "STATE", "state", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "COUNTY", "county", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ZIP+4", "zip4", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SEX", "sex", "SET_OF_CODES", "1", "18", "", List.of("M:MALE", "F:FEMALE"), true));
    list.add(new FileManDD.FieldSpec("40", "ASSOCIATE PC PROVIDER", "associatePcProvider", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ASSOC. PC PROV. PERSON CLASS", "assocPcProvPersonClass", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ASSOCIATE PC PROVIDER NPI", "associatePcProviderNpi", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "CLINIC NAME", "clinicName", "POINTER", "1", "31", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("55", "ETHNICITY", "ethnicity", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "RACE 1", "race1", "STRING", "1", "35", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_804() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(56);
    addFields_727_804_0(list);
    return new FileManDD.FileSchema("727.804", "CLINIC NOSHOW EXTRACT", "^ECX(727.804,", List.copyOf(list));
  }

  private static void addFields_727_805_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACUITY LEVEL", "acuityLevel", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ENTERED BY", "enteredBy", "SET_OF_CODES", "0", "11", "", List.of("C:COMPUTER", "U:USER"), false));
    list.add(new FileManDD.FieldSpec("11", "CLASSIFIER", "classifier", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "NURSE LOCATION", "nurseLocation", "POINTER", "0", "13", "211.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NURSING BEDSECTION", "nursingBedsection", "POINTER", "0", "14", "213.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "15", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ADMISSION DATE", "admissionDate", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ADMISSION TIME", "admissionTime", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DSS PRODUCT DEPARTMENT", "dssProductDepartment", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DSS IP #", "dssIp", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PATCAT", "patcat", "SET_OF_CODES", "1", "8", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_805() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_727_805_0(list);
    return new FileManDD.FileSchema("727.805", "NURSING EXTRACT", "^ECX(727.805,", List.copyOf(list));
  }

  private static void addFields_727_806_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PROVIDER", "provider", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SCREENING/COMPLETE EXAM", "screeningCompleteExam", "SET_OF_CODES", "0", "11", "", List.of("S:SCREENING", "C:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("11", "ADMIN PROCEDURE", "adminProcedure", "SET_OF_CODES", "0", "12", "", List.of("1:ADMIN PROCEDURE"), false));
    list.add(new FileManDD.FieldSpec("12", "X-RAYS EXTRAORAL #", "xRaysExtraoral", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "X-RAYS INTRAORAL #", "xRaysIntraoral", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PROPHY NATURAL DENTITION", "prophyNaturalDentition", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "PROPHY DENTURE", "prophyDenture", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "OPERATING ROOM", "operatingRoom", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "NEOPLASM CONFIRMED MALIGNANT #", "neoplasmConfirmedMalignant", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "NEOPLASM REMOVED #", "neoplasmRemoved", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "BIOPSY/SMEAR #", "biopsySmear", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FRACTURE #", "fracture", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PATIENT CATEGORY", "patientCategory", "POINTER", "0", "22", "220.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "OTHER SIGNIF. SURG. (CTV)", "otherSignifSurgCtv", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SURFACES RESTORED #", "surfacesRestored", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ROOT CANAL THERAPY #", "rootCanalTherapy", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PERIDONTAL QUADS (SURGICAL) #", "peridontalQuadsSurgical", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PERIO QUADS (ROOT PLANE) #", "perioQuadsRootPlane", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PATIENT ED (CTV)", "patientEdCtv", "SET_OF_CODES", "0", "28", "", List.of("0:NONE", "3:INDIVIDUAL", "4:GROUP"), false));
    list.add(new FileManDD.FieldSpec("28", "SPOT CHECK EXAM", "spotCheckExam", "SET_OF_CODES", "0", "29", "", List.of("1:STAFF", "3:FEE"), false));
    list.add(new FileManDD.FieldSpec("29", "INDIVIDUAL CROWNS #", "individualCrowns", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "POST & CORES #", "postCores", "NUMBER", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "FIXED PARTIALS (ABUT) #", "fixedPartialsAbut", "NUMBER", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "FIXED PARTIALS (PONT ONLY) #", "fixedPartialsPontOnly", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REMOVABLE PARTIALS #", "removablePartials", "NUMBER", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "COMPLETE DENTURES #", "completeDentures", "NUMBER", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PROSTHETIC REPAIR #", "prostheticRepair", "NUMBER", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "SPLINT AND SPEC. PROCESS (CTV)", "splintAndSpecProcessCtv", "NUMBER", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "EXTRACTIONS #", "extractions", "NUMBER", "0", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "SURGICAL EXTRACTIONS #", "surgicalExtractions", "NUMBER", "0", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "OTHER SIG TREATMENT (CTV)", "otherSigTreatmentCtv", "NUMBER", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DIVISION (STATION DIVISION)", "divisionStationDivision", "STRING", "0", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "COMPLETIONS/TERMINATIONS", "completionsTerminations", "SET_OF_CODES", "0", "42", "", List.of("2:COMPLETION", "3:TERMINATION"), false));
    list.add(new FileManDD.FieldSpec("42", "INTERDISCIPLINARY CONSULT", "interdisciplinaryConsult", "SET_OF_CODES", "0", "43", "", List.of("1:INTERDISCIPLINARY CONSULT"), false));
    list.add(new FileManDD.FieldSpec("43", "EVALUATIONS", "evaluations", "SET_OF_CODES", "0", "44", "", List.of("1:Evaluation"), false));
    list.add(new FileManDD.FieldSpec("44", "PRE AUTHORIZATION/2ND OPINION", "preAuthorization2ndOpinion", "SET_OF_CODES", "0", "45", "", List.of("2:PRE-AUTH/2ND OPINION"), false));
    list.add(new FileManDD.FieldSpec("45", "SPOT CHECK DISCREPANCY", "spotCheckDiscrepancy", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "47", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "48", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PRIMARY CARE TEAM", "primaryCareTeam", "STRING", "0", "49", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PRIMARY CARE PROVIDER", "primaryCareProvider", "STRING", "0", "50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "TIME", "time", "STRING", "0", "51", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DSS DEPARTMENT", "dssDepartment", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PROVIDER NPI", "providerNpi", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "SET PIECE", "setPiece", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "ASSOCIATE PC PROVIDER", "associatePcProvider", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ASSOC. PC PROV. PERSON CLASS", "assocPcProvPersonClass", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ASSOCIATE PC PROVIDER NPI", "associatePcProviderNpi", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_806() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(63);
    addFields_727_806_0(list);
    return new FileManDD.FileSchema("727.806", "DENTAL EXTRACT", "^ECX(727.806,", List.copyOf(list));
  }

  private static void addFields_727_808_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRODUCT", "product", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ADMISSION DATE", "admissionDate", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISCHARGE DATE", "dischargeDate", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "13", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PLACEHOLD TYPE", "placeholdType", "SET_OF_CODES", "0", "14", "", List.of("2:TRANSFER", "3:DISCHARGE"), false));
    list.add(new FileManDD.FieldSpec("14", "LOSING WARD", "losingWard", "POINTER", "0", "15", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "LOSING WARD LOS", "losingWardLos", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PLACEHOLDER1", "placeholder1", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MOVEMENT TYPE", "movementType", "POINTER", "0", "19", "405.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MOV TIME", "movTime", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "GAINING WARD", "gainingWard", "POINTER", "0", "21", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ADMISSION TIME", "admissionTime", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLDER2", "placeholder2", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLDER3", "placeholder3", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "3", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("27", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "4", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("28", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DISCHARGE PC PROVIDER", "dischargePcProvider", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DISCHARGE PC TEAM", "dischargePcTeam", "POINTER", "1", "7", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DISCHARGE ASSOC PC PROVIDER", "dischargeAssocPcProvider", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DISCHARGE PC PROV PERSON CLASS", "dischargePcProvPersonClass", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DISCH ASSOC PC PROVIDER PC", "dischAssocPcProviderPc", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "DISCH ASSOC PC PROV NPI", "dischAssocPcProvNpi", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DISCHARGE PC PROVIDER NPI", "dischargePcProviderNpi", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PATCAT", "patcat", "SET_OF_CODES", "1", "14", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("38", "PATIENT DIVISION", "patientDivision", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "NEW MPI", "newMpi", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "3", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_808() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(42);
    addFields_727_808_0(list);
    return new FileManDD.FileSchema("727.808", "PHYSICAL MOVEMENT EXTRACT", "^ECX(727.808,", List.copyOf(list));
  }

  private static void addFields_727_809_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VA DRUG CLASSIFICATION", "vaDrugClassification", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUANTITY", "quantity", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "WARD", "ward", "POINTER", "0", "12", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER", "provider", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COST", "cost", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "15", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "NDC", "ndc", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NEW FEEDER KEY", "newFeederKey", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "SET_OF_CODES", "0", "19", "", List.of("I:INVESTIGATIONAL", "1:SCHEDULE 1 ITEM", "2:SCHEDULE 2 ITEM", "3:SCHEDULE 3 ITEM", "4:SCHEDULE 4 ITEM", "5:SCHEDULE 5 ITEM"), false));
    list.add(new FileManDD.FieldSpec("19", "UDP TIME", "udpTime", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ADMISSION DATE", "admissionDate", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ADMISSION TIME", "admissionTime", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLDER", "placeholder2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "4", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("26", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "5", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("27", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ELIGIBILITY", "eligibility", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SEX", "sex", "SET_OF_CODES", "1", "11", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("33", "STATE", "state", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "COUNTY", "county", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ZIP+4", "zip4", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "VETERAN", "veteran", "SET_OF_CODES", "1", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "17", "", List.of("Y:YES", "N:NO", "U:UKNOWN"), false));
    list.add(new FileManDD.FieldSpec("39", "POW LOCATION", "powLocation", "POINTER", "1", "18", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "1", "19", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("41", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("42", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "23", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("45", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "24", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "ENROLLMENT CATEGORY", "enrollmentCategory", "SET_OF_CODES", "1", "26", "", List.of("E:Enrolled", "N:Not Enrolled", "P:In Process"), false));
    list.add(new FileManDD.FieldSpec("48", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "1", "27", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "1", "28", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PLACEHOLDER", "placeholder3", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "PLACEHOLDER", "placeholder4", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ORDERING DATE", "orderingDate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ORDERING STOP CODE", "orderingStopCode", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "2", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PLACEHOLDER", "placeholder5", "POINTER", "2", "6", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PLACEHOLDER", "placeholder6", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "PLACEHOLDER", "placeholder7", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PLACEHOLDER", "placeholder8", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "2", "13", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("70", "PATIENT TYPE", "patientType", "SET_OF_CODES", "2", "14", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("71", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "2", "15", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("72", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "2", "17", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("74", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "2", "18", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("75", "ERI", "eri", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "2", "20", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("77", "OEF/OIF", "oefOif", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "23", "", List.of(), false));
  }

  private static void addFields_727_809_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "PROVIDER NPI", "providerNpi", "STRING", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "COUNTRY CODE", "countryCode", "STRING", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "PATCAT", "patcat", "SET_OF_CODES", "2", "27", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("84", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "2", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("85", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "29", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "2", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "2", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "2", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "NEW SCRIPT", "newScript", "SET_OF_CODES", "2", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("90", "PATIENT DIVISION", "patientDivision", "STRING", "2", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "VISTA DEA SPECIAL HDLG", "vistaDeaSpecialHdlg", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "NEW MPI", "newMpi", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "5", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec("95", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "DISPENSE UNIT", "dispenseUnit", "STRING", "5", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_809() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(97);
    addFields_727_809_0(list);
    addFields_727_809_1(list);
    return new FileManDD.FileSchema("727.809", "UNIT DOSE LOCAL EXTRACT", "^ECX(727.809,", List.copyOf(list));
  }

  private static void addFields_727_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DIVISION", "division", "POINTER", "0", "10", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROVIDER", "provider", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VA DRUG CLASSIFICATION", "vaDrugClassification", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MAIL", "mail", "SET_OF_CODES", "0", "13", "", List.of("1:MAIL", "2:CMOP"), false));
    list.add(new FileManDD.FieldSpec("13", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NEW", "newVal", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("16", "QUANTITY", "quantity", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COST", "cost", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PLACEHOLD ENCOUNTER SHAD", "placeholdEncounterShad", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "20", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLDER4", "placeholder4", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "UNIT OF ISSUE", "unitOfIssue", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DATE OF BIRTH", "dateOfBirth", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ELIGIBILITY", "eligibility", "STRING", "0", "25", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "VETERAN", "veteran", "SET_OF_CODES", "0", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "COPAY", "copay", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("27", "FEEDER KEY", "feederKey", "STRING", "0", "28", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "SET_OF_CODES", "0", "29", "", List.of("I:INVESTIGATIONAL", "1:SCHEDULE 1 ITEM", "2:SCHEDULE 2 ITEM", "3:SCHEDULE 3 ITEM", "4:SCHEDULE 4 ITEM", "5:SCHEDULE 5 ITEM"), false));
    list.add(new FileManDD.FieldSpec("29", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "POINTER", "0", "31", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "TIME", "time", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLD RACE", "placeholdRace", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "SEX", "sex", "SET_OF_CODES", "1", "3", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("37", "ZIP+4", "zip4", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PLACEHOLDER", "placeholder2", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER", "placeholder3", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "STATE", "state", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "COUNTY", "county", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "10", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("44", "POW LOCATION", "powLocation", "POINTER", "1", "11", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "1", "12", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("46", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "13", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("47", "PLACEHOLD SHARE AGREEMNT PAYOR", "placeholdShareAgreemntPayor", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PLACEHOLD SHARE AGREEMNT INSUR", "placeholdShareAgreemntInsur", "POINTER", "1", "15", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "16", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("50", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PLACEHOLDER", "placeholder4", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "21", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("55", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("56", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "1", "24", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PLACEHOLDER", "placeholder5", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "CNHU STATUS", "cnhuStatus", "SET_OF_CODES", "1", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "28", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("62", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ORDERING PHYSICIAN", "orderingPhysician", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "ORDERING STOP CODE", "orderingStopCode", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "ORDERING DATE", "orderingDate", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "34", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("68", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "SET_OF_CODES", "1", "36", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("70", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "37", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "USER ENROLLEE", "userEnrollee", "STRING", "1", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "PATIENT TYPE", "patientType", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "2", "2", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("78", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "PLACEHOLD ENCOUNTER CV", "placeholdEncounterCv", "SET_OF_CODES", "2", "4", "", List.of("Y:YES"), false));
  }

  private static void addFields_727_81_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "2", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("81", "RX PATIENT STATUS", "rxPatientStatus", "SET_OF_CODES", "2", "6", "", List.of("SC:SERVICE CONNECTED", "AA:A&A", "OTH:OTHER", "INP:INPATIENT", "NON:NON-VA"), false));
    list.add(new FileManDD.FieldSpec("82", "NON VA PRESCRIBER", "nonVaPrescriber", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("83", "RX ORDER NUMBER", "rxOrderNumber", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "ERI", "eri", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "PLACEHOLD AGENT ORANGE ENC", "placeholdAgentOrangeEnc", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "PLACEHOLD ENCOUNTER SWAC", "placeholdEncounterSwac", "SET_OF_CODES", "2", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "PLACEHOLD ENC HEAD/NECK CA", "placeholdEncHeadNeckCa", "SET_OF_CODES", "2", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "PLACEHOLD ENCOUNTER MST", "placeholdEncounterMst", "SET_OF_CODES", "2", "13", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("89", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "2", "14", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("90", "PLACEHOLD RADIATION ENCOUNTER", "placeholdRadiationEncounter", "SET_OF_CODES", "2", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("91", "SERVICE CONNECTED RX", "serviceConnectedRx", "SET_OF_CODES", "2", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("92", "OEF/OIF", "oefOif", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "PROVIDER NPI", "providerNpi", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "COUNTRY CODE", "countryCode", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "PATCAT", "patcat", "SET_OF_CODES", "2", "23", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("99", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "2", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "VIETNAM", "vietnam", "SET_OF_CODES", "2", "25", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("101", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "PLACEHOLD ENC CAMP LEJEUNE", "placeholdEncCampLejeune", "SET_OF_CODES", "2", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("103", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "2", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("104", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "REMARKS", "remarks", "SET_OF_CODES", "2", "30", "", List.of("C:CHOICE or CCNRX"), false));
    list.add(new FileManDD.FieldSpec("106", "PATIENT DIVISION", "patientDivision", "STRING", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "VISTA DEA SPECIAL HDLG", "vistaDeaSpecialHdlg", "STRING", "2", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "NEW MPI", "newMpi", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "4", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec("111", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "DISPENSE UNIT", "dispenseUnit", "STRING", "4", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(113);
    addFields_727_81_0(list);
    addFields_727_81_1(list);
    return new FileManDD.FileSchema("727.81", "PRESCRIPTION EXTRACT", "^ECX(727.81,", List.copyOf(list));
  }

  private static void addFields_727_811_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CASE NUMBER", "caseNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SURGICAL SPECIALTY", "surgicalSpecialty", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "OR ROOM NUMBER", "orRoomNumber", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SURGEON", "surgeon", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ATTENDING SURGEON", "attendingSurgeon", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ANESTHESIA SUPERVISOR", "anesthesiaSupervisor", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ANESTHESIA TECHNIQUE", "anesthesiaTechnique", "SET_OF_CODES", "0", "16", "", List.of("S:SPINAL", "E:EPIDURAL", "O:OTHER", "G:GENERAL", "M:MONITORED ANESTHESIA CARE", "L:LOCAL", "R:REGIONAL", "N:NO ANESTHESIA"), false));
    list.add(new FileManDD.FieldSpec("16", "PRIMARY/SECONDARY/PROSTHETICS", "primarySecondaryProsthetics", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PLACEHOLDER", "placeholder", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PATIENT TIME", "patientTime", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "OPERATION TIME", "operationTime", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ANESTHESIA TIME", "anesthesiaTime", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PROSTHESIS", "prosthesis", "POINTER", "0", "23", "131.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "QUANTITY", "quantity", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "26", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CANCELLED", "cancelled", "SET_OF_CODES", "0", "28", "", List.of("C:C"), false));
    list.add(new FileManDD.FieldSpec("28", "TIME", "time", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "OR TYPE", "orType", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ATTENDING'S SERVICE", "attendingSService", "STRING", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "NON-OR DSS IDENTIFIER", "nonOrDssIdentifier", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "RECOVERY ROOM (PACU) TIME", "recoveryRoomPacuTime", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLDER3", "placeholder3", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ADMISSION DATE", "admissionDate", "STRING", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PLACEHOLDER", "placeholder2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER", "placeholder3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PLACEHOLDER", "placeholder4", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PLACEHOLDER", "placeholder5", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PLACEHOLDER", "placeholder6", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLDER", "placeholder7", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "CPT CODE QUANTITY MODIFIERS", "cptCodeQuantityModifiers", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "12", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("49", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLDER", "placeholder8", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "18", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("55", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "NEW QUANTITY", "newQuantity", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DSS IP #", "dssIp", "NUMBER", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "28", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("65", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "29", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("66", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "30", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("67", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "1", "32", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("69", "ROOM CLEANING TIME", "roomCleaningTime", "NUMBER", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "HOLDING AREA TIME", "holdingAreaTime", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "1", "35", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("72", "PRINCIPAL ANESTHETIST", "principalAnesthetist", "STRING", "1", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "SURGEON PERSON CLASS", "surgeonPersonClass", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ATTENDING SURGEON PC", "attendingSurgeonPc", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "ANESTHESIA SUPERVISOR PC", "anesthesiaSupervisorPc", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "PRINCIPAL ANESTHETIST PC", "principalAnesthetistPc", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ERI", "eri", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "AGENT ORANGE ENC INDICATOR", "agentOrangeEncIndicator", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79", "ENC HEAD/NECK CA", "encHeadNeckCa", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("80", "OEF/OIF", "oefOif", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "8", "", List.of(), false));
  }

  private static void addFields_727_811_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("82", "CLINIC POINTER", "clinicPointer", "POINTER", "2", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CREDIT STOP", "creditStop", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "STOP CODE", "stopCode", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "PLACEHOLD PRINC POSTOP DX", "placeholdPrincPostopDx", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "PLACEHOLD OTHER POSTOP DX #1", "placeholdOtherPostopDx1", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "PLACEHOLD OTHER POSTOP DX #2", "placeholdOtherPostopDx2", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "PLACEHOLD OTHER POSTOP DX #3", "placeholdOtherPostopDx3", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "PLACEHOLD OTHER POSTOP DX #4", "placeholdOtherPostopDx4", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PLACEHOLD OTHER POSTOP DX #5", "placeholdOtherPostopDx5", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "ANESTHESIA SUPERVISOR NPI", "anesthesiaSupervisorNpi", "STRING", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "ATTENDING SURGEON NPI", "attendingSurgeonNpi", "STRING", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "PRINCIPLE ANESTHETIST NPI", "principleAnesthetistNpi", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "SURGEON NPI", "surgeonNpi", "STRING", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "ENCOUNTER SWAC", "encounterSwac", "SET_OF_CODES", "2", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "RADIATION ENCOUNTER INDICATOR", "radiationEncounterIndicator", "SET_OF_CODES", "2", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "MST ENCOUNTER INDICATOR", "mstEncounterIndicator", "SET_OF_CODES", "2", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "2", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "2", "28", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("102", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "2", "29", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("103", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "2", "30", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("104", "MST STATUS", "mstStatus", "SET_OF_CODES", "2", "31", "", List.of("Y:Screened, reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("105", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "32", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("106", "ENCOUNTER SHAD", "encounterShad", "SET_OF_CODES", "2", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "FIRST ASST", "firstAsst", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "FIRST ASST PC", "firstAsstPc", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "FIRST ASST NPI", "firstAsstNpi", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SECOND ASST", "secondAsst", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "SECOND ASST PC", "secondAsstPc", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "SECOND ASST NPI", "secondAsstNpi", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "PERFUSIONIST", "perfusionist", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PERFUSIONIST PC", "perfusionistPc", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PERFUSIONIST NPI", "perfusionistNpi", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "ASST PERFUSIONIST", "asstPerfusionist", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "ASST PERFUSIONIST PC", "asstPerfusionistPc", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "ASST PERFUSIONIST NPI", "asstPerfusionistNpi", "STRING", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "ANESTHESIA SEVERITY ASSESSMENT", "anesthesiaSeverityAssessment", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "PATCAT", "patcat", "SET_OF_CODES", "3", "14", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("121", "DATE OF BIRTH", "dateOfBirth", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "VIETNAM", "vietnam", "SET_OF_CODES", "3", "16", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("123", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "3", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("124", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "3", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("125", "CONCURRENT CASE", "concurrentCase", "SET_OF_CODES", "3", "19", "", List.of("C:CONCURRENT CASE"), false));
    list.add(new FileManDD.FieldSpec("126", "PRINCIPLE POSTOP ICD-10 CODE", "principlePostopIcd10Code", "STRING", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "OTHER POSTOP ICD-10 CODE #1", "otherPostopIcd10Code1", "STRING", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "OTHER POSTOP ICD-10 CODE #2", "otherPostopIcd10Code2", "STRING", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "OTHER POSTOP ICD-10 CODE #3", "otherPostopIcd10Code3", "STRING", "3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "OTHER POSTOP ICD-10 CODE #4", "otherPostopIcd10Code4", "STRING", "3", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "OTHER POSTOP ICD-10 CODE #5", "otherPostopIcd10Code5", "STRING", "3", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "3", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("133", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "3", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "MEDICAL SPECIALTY", "medicalSpecialty", "POINTER", "4", "1", "723", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "ORGAN1", "organ1", "SET_OF_CODES", "4", "2", "", List.of("HART:HEART", "LUNG:LUNG", "KDNY:KIDNEY", "LIVR:LIVER", "PCRS:PANCREAS", "INTN:INTESTINE", "OTHR:OTHER"), false));
    list.add(new FileManDD.FieldSpec("136", "ORGAN2", "organ2", "SET_OF_CODES", "4", "3", "", List.of("HART:HEART", "LUNG:LUNG", "KDNY:KIDNEY", "LIVR:LIVER", "PCRS:PANCREAS", "INTN:INTESTINE", "OTHR:OTHER"), false));
    list.add(new FileManDD.FieldSpec("137", "ORGAN3", "organ3", "SET_OF_CODES", "4", "4", "", List.of("HART:HEART", "LUNG:LUNG", "KDNY:KIDNEY", "LIVR:LIVER", "PCRS:PANCREAS", "INTN:INTESTINE", "OTHR:OTHER"), false));
    list.add(new FileManDD.FieldSpec("138", "PATIENT DIVISION", "patientDivision", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "NEW MPI", "newMpi", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "6", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_811() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(140);
    addFields_727_811_0(list);
    addFields_727_811_1(list);
    return new FileManDD.FileSchema("727.811", "SURGERY EXTRACT", "^ECX(727.811,", List.copyOf(list));
  }

  private static void addFields_727_812_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "PLACEHOLDER", "placeholder", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ADMISSION DATE", "admissionDate", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISCHARGE DATE", "dischargeDate", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DSS IDENTIFIER", "dssIdentifier", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRIMARY CARE TEAM", "primaryCareTeam", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRIMARY CARE PROVIDER", "primaryCareProvider", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PLACEHOLDER", "placeholder2", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER", "provider", "STRING", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "PLACEHOLDER", "placeholder3", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TEST NAME", "testName", "STRING", "0", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "TEST IEN", "testIen", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SCALE NUMBER", "scaleNumber", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCALE NAME", "scaleName", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "TEST SCORE", "testScore", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SCALE SCORE", "scaleScore", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ATTENDING PHYSICIAN", "attendingPhysician", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "WARD PROVIDER", "wardProvider", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ASSOCIATE PC PROVIDER", "associatePcProvider", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLDER", "placeholder4", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ASSOC. PC PROV. PERSON CLASS", "assocPcProvPersonClass", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CLASS FOR ASI", "classForAsi", "SET_OF_CODES", "1", "5", "", List.of("1:FULL", "2:LITE", "3:FOLLOW-UP", "4:ASI-MV"), false));
    list.add(new FileManDD.FieldSpec("33", "SPECIAL FOR ASI", "specialForAsi", "SET_OF_CODES", "1", "6", "", List.of("1:PATIENT TERMINATED", "2:PATIENT REFUSED", "3:PATIENT UNABLE TO RESPOND", "N:INTERVIEW COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("34", "ASI ENCOUNTER DATE", "asiEncounterDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER", "placeholder5", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PATIENT BIRTH DATE", "patientBirthDate", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DSS PRODUCT DEPARTMENT", "dssProductDepartment", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("48", "ETHNICITY", "ethnicity", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "RACE 1", "race1", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DSS IP #", "dssIp", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "USER ENROLLEE", "userEnrollee", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "DIVISION", "division", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PATIENT TYPE", "patientType", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ENCOUNTER CV", "encounterCv", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "ATTENDING PHYSICIAN PC", "attendingPhysicianPc", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "WARD PROVIDER PERSON CLASS", "wardProviderPersonClass", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "34", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("62", "ASSOCIATE PC PROVIDER NPI", "associatePcProviderNpi", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ATTENDING PHYSICIAN NPI", "attendingPhysicianNpi", "STRING", "1", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "PRIMARY CARE PROVIDER NPI", "primaryCareProviderNpi", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PROVIDER NPI", "providerNpi", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "WARD PROVIDER NPI", "wardProviderNpi", "STRING", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_812() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_727_812_0(list);
    return new FileManDD.FileSchema("727.812", "MENTAL HEALTH EXTRACT", "^ECX(727.812,", List.copyOf(list));
  }

  private static void addFields_727_813_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN IDENTIFYING NUMBER", "ssnIdentifyingNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACCESSION AREA", "accessionArea", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ABBREVIATION", "abbreviation", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TEST", "test", "POINTER", "0", "12", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "URGENCY OF TEST", "urgencyOfTest", "POINTER", "0", "13", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LOCATION", "location", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROVIDER", "provider", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "17", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FILE", "file", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "TIME", "time", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "WORKLOAD CODE", "workloadCode", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLDER", "placeholder2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLDER", "placeholder3", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder4", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "9", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("31", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "10", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ORDERING STOP CODE", "orderingStopCode", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ORDERING DATE", "orderingDate", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PRODUCTION DIVISION", "productionDivision", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ERI", "eri", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PROVIDER NPI", "providerNpi", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "LOINC CODE", "loincCode", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "LAB BILLABLE PROCEDURE", "labBillableProcedure", "SET_OF_CODES", "1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "DSS FEEDER KEY", "dssFeederKey", "SET_OF_CODES", "1", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DATA NAME", "dataName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DATA LOCATION", "dataLocation", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PATCAT", "patcat", "SET_OF_CODES", "2", "3", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("48", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "2", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("49", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "PATHOLOGIST", "pathologist", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PATHOLOGIST PERSON CLASS", "pathologistPersonClass", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PATHOLOGIST PROVIDER NPI", "pathologistProviderNpi", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CPT, QTY & MODIFIERS #1", "cptQtyModifiers1", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "NEW MPI", "newMpi", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "4", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_813() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(57);
    addFields_727_813_0(list);
    return new FileManDD.FileSchema("727.813", "LABORATORY EXTRACT", "^ECX(727.813,", List.copyOf(list));
  }

  private static void addFields_727_814_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CPT CODE & MODIFIERS", "cptCodeModifiers", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROCEDURE", "procedure", "POINTER", "0", "11", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IMAGING LOCATION", "imagingLocation", "POINTER", "0", "12", "79.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LOCATION (WARD OR CLINIC)", "locationWardOrClinic", "POINTER", "0", "13", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SERVICE", "service", "POINTER", "0", "14", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DIAGNOSTIC CODE", "diagnosticCode", "POINTER", "0", "15", "78.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REQUESTING PHYSICIAN", "requestingPhysician", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MODIFIERS", "modifiers", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "18", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TIME", "time", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "IMAGING TYPE", "imagingType", "POINTER", "0", "21", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLDER", "placeholder2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLDER", "placeholder3", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLDER", "placeholder4", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "9", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("32", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "10", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "RAD STOP CODE", "radStopCode", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ORDERING DATE", "orderingDate", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "INTERPRETING RADIOLOGIST", "interpretingRadiologist", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "INTERPRETING RADIOLOGIST PC", "interpretingRadiologistPc", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CLINIC NAME", "clinicName", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CLINIC STOP CODE", "clinicStopCode", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "ERI", "eri", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "INTERPRETING RADIOLOGIST NPI", "interpretingRadiologistNpi", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "REQUESTING PHYSICIAN NPI", "requestingPhysicianNpi", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PATCAT", "patcat", "SET_OF_CODES", "1", "26", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("49", "CREDIT METHOD", "creditMethod", "SET_OF_CODES", "1", "27", "", List.of("0:REGULAR CREDIT", "1:INTERPRETATION ONLY", "2:NO CREDIT", "3:TECHNICAL COMPONENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "PLACEHOLD ENC CAMP LEJEUNE", "placeholdEncCampLejeune", "SET_OF_CODES", "2", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("53", "RAD VERIFY DATE", "radVerifyDate", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PATIENT DIVISION", "patientDivision", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CASE NUMBER", "caseNumber", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "PROCEDURE NAME", "procedureName", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "NEW MPI", "newMpi", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "4", "4", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_814() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(60);
    addFields_727_814_0(list);
    return new FileManDD.FileSchema("727.814", "RADIOLOGY EXTRACT", "^ECX(727.814,", List.copyOf(list));
  }

  private static void addFields_727_815_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DSS UNIT", "dssUnit", "POINTER", "0", "10", "724", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CATEGORY", "category", "POINTER", "0", "11", "726", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROCEDURE", "procedure", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "VOLUME", "volume", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COST CENTER", "costCenter", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ORDERING SECTION", "orderingSection", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SECTION", "section", "POINTER", "0", "16", "723", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PROVIDER", "provider", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PROVIDER #2", "provider2", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROVIDER #2 PERSON CLASS", "provider2PersonClass", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PROVIDER #3", "provider3", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PROVIDER #3 PERSON CLASS", "provider3PersonClass", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLDER4", "placeholder4", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "MOVEMENT FILE #", "movementFile2", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "25", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PCE CPT CODE & MODIFIERS", "pceCptCodeModifiers", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLDER", "placeholder2", "STRING", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLDER", "placeholder3", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PLACEHOLDER", "placeholder4", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLDER", "placeholder5", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AGENT ORANGE", "agentOrange", "SET_OF_CODES", "0", "35", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("35", "RADIATION EXPOSURE", "radiationExposure", "SET_OF_CODES", "0", "36", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("36", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "0", "37", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("37", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "0", "38", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "PLACEHOLDER1", "placeholder1", "STRING", "0", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER5", "placeholder5", "STRING", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DSS IDENTIFIER", "dssIdentifier", "STRING", "0", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PLACEHOLDER1", "placeholder12", "STRING", "0", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PLACEHOLDER", "placeholder6", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLDER", "placeholder7", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLDER", "placeholder8", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PLACEHOLDER", "placeholder9", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLDER", "placeholder10", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DIVISION", "division", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "12", "", List.of("Y:Yes, Screened reports MST", "N:No, Screened does not report MST", "D:Screened Declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("54", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "13", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("55", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PLACEHOLDER", "placeholder11", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "20", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("62", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ORDERING DIVISION", "orderingDivision", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "CONTRACT START DATE", "contractStartDate", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "CONTRACT END DATE", "contractEndDate", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CONTRACT TYPE", "contractType", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "27", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("69", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "ELIGIBILITY", "eligibility", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "36", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("78", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "37", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("79", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "38", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
  }

  private static void addFields_727_815_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "2", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("82", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "2", "3", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "ERI", "eri", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "AGENT ORANGE ENC INDICATOR", "agentOrangeEncIndicator", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("85", "ENCOUNTER SWAC", "encounterSwac", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "ENC HEAD/NECK CA", "encHeadNeckCa", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "ENCOUNTER MST", "encounterMst", "SET_OF_CODES", "2", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "RADIATION ENCOUNTER INDICATOR", "radiationEncounterIndicator", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89", "PLACEHOLDER", "placeholder12", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "OEF/OIF", "oefOif", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "PROVIDER NPI", "providerNpi", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "PROVIDER #2 NPI", "provider2Npi", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "PROVIDER #3 NPI", "provider3Npi", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "18", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("98", "ENCOUNTER SHAD", "encounterShad", "SET_OF_CODES", "2", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "PATCAT", "patcat", "SET_OF_CODES", "2", "20", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("100", "PROVIDER #4", "provider4", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROVIDER #4 PERSON CLASS", "provider4PersonClass", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PROVIDER #4 NPI", "provider4Npi", "STRING", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "PROVIDER #5", "provider5", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "PROVIDER #5 PERSON CLASS", "provider5PersonClass", "STRING", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "PROVIDER #5 NPI", "provider5Npi", "STRING", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "PRIMARY ICD-10 CODE", "primaryIcd10Code", "STRING", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SECONDARY ICD-10 CODE #1", "secondaryIcd10Code1", "STRING", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "SECONDARY ICD-10 CODE #2", "secondaryIcd10Code2", "STRING", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "SECONDARY ICD-10 CODE #3", "secondaryIcd10Code3", "STRING", "2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SECONDARY ICD-10 CODE #4", "secondaryIcd10Code4", "STRING", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "3", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "VIETNAM", "vietnam", "SET_OF_CODES", "3", "2", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("113", "PROVIDER #6", "provider6", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PROVIDER #6 PERSON CLASS", "provider6PersonClass", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PROVIDER #6 NPI", "provider6Npi", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "PROVIDER #7", "provider7", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "PROVIDER #7 PERSON CLASS", "provider7PersonClass", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "PROVIDER #7 NPI", "provider7Npi", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "4CHAR", "f119_4char", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "PLACEHOLDER", "placeholder13", "POINTER", "3", "10", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "3", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("122", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "3", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("123", "REASON 1", "reason1", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "REASON 2", "reason2", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "REASON 3", "reason3", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "3", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("127", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "CLINIC IEN", "clinicIen", "POINTER", "3", "18", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PATIENT DIVISION", "patientDivision", "STRING", "3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "STATE HOME NAME", "stateHomeName", "STRING", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "NEW MPI", "newMpi", "STRING", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "3", "23", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_815() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(134);
    addFields_727_815_0(list);
    addFields_727_815_1(list);
    return new FileManDD.FileSchema("727.815", "EVENT CAPTURE LOCAL EXTRACT", "^ECX(727.815,", List.copyOf(list));
  }

  private static void addFields_727_817_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRODUCT", "product", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ADMISSION DATE", "admissionDate", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISCHARGE DATE", "dischargeDate", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "13", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TYPE", "type", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NEW TREATING SPECIALTY", "newTreatingSpecialty", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LOSING TREATING SPECIALTY", "losingTreatingSpecialty", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "LOSING TREATING SPECIALTY LOS", "losingTreatingSpecialtyLos", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LOSING ATTENDING PHYSICIAN", "losingAttendingPhysician", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MOVEMENT TYPE", "movementType", "POINTER", "0", "19", "405.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TRT TIME", "trtTime", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ADMISSION TIME", "admissionTime", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "NEW PRIMARY WARD PROVIDER", "newPrimaryWardProvider", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "NEW ATTENDING PHYSICIAN", "newAttendingPhysician", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LOSING PRIMARY WARD PROVIDER", "losingPrimaryWardProvider", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLDER", "placeholder2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLDER", "placeholder3", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PLACEHOLDER", "placeholder4", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder5", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ATTENDING PHYSICIAN LOS", "attendingPhysicianLos", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PRIMARY WARD PROVIDER LOS", "primaryWardProviderLos", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "9", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("33", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "10", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "LOSING ATTENDING PHYSICIAN PC", "losingAttendingPhysicianPc", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "NEW PRIMARY WARD PROVIDER PC", "newPrimaryWardProviderPc", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "NEW ATTENDING PHYSICIAN PC", "newAttendingPhysicianPc", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "LOSING PRIMARY WARD PROV PC", "losingPrimaryWardProvPc", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "LOSING ATTENDING PHYSICIAN NPI", "losingAttendingPhysicianNpi", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LOSING PRIM WARD PROVIDER NPI", "losingPrimWardProviderNpi", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "NEW ATTENDING PHYSICIAN NPI", "newAttendingPhysicianNpi", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "NEW PRIMARY WARD PROVIDER NPI", "newPrimaryWardProviderNpi", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PATCAT", "patcat", "SET_OF_CODES", "1", "21", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "NEW MPI", "newMpi", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "3", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec("48", "DISCHARGE TIME", "dischargeTime", "STRING", "3", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_817() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_727_817_0(list);
    return new FileManDD.FileSchema("727.817", "TREATING SPECIALTY CHANGE EXTRACT", "^ECX(727.817,", List.copyOf(list));
  }

  private static void addFields_727_819_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VA DRUG CLASSIFICATION", "vaDrugClassification", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUANTITY", "quantity", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "WARD", "ward", "POINTER", "0", "12", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COST", "cost", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "14", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "NDC", "ndc", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "SET_OF_CODES", "0", "17", "", List.of("I:INVESTIGATIONAL", "1:SCHEDULE 1 ITEM", "2:SCHEDULE 2 ITEM", "3:SCHEDULE 3 ITEM", "4:SCHEDULE 4 ITEM", "5:SCHEDULE 5 ITEM"), false));
    list.add(new FileManDD.FieldSpec("18", "PHARMACY IV DISPENSING FEE", "pharmacyIvDispensingFee", "SET_OF_CODES", "0", "18", "", List.of("A:ADMIXTURE", "P:PIGGYBACK", "H:HYPERAL", "S:SYRINGE", "C:CHEMOTHERAPY"), false));
    list.add(new FileManDD.FieldSpec("19", "NEW FEEDER KEY", "newFeederKey", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TOTAL DOSES PER DAY", "totalDosesPerDay", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "IVP TIME", "ivpTime", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ADMISSION DATE", "admissionDate", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ADMISSION TIME", "admissionTime", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DSS IDENTIFIER FOR ENCOUNTER", "dssIdentifierForEncounter", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLDER", "placeholder3", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "8", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("35", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "9", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("36", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ORDERING PROVIDER", "orderingProvider", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ORDERING STOP CODE", "orderingStopCode", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ORDERING DATE", "orderingDate", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REQUESTING PHYSICIAN", "requestingPhysician", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "SET_OF_CODES", "1", "16", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "ELIGIBILITY", "eligibility", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "SEX", "sex", "SET_OF_CODES", "1", "19", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("46", "STATE", "state", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "COUNTY", "county", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "ZIP+4", "zip4", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "VETERAN", "veteran", "SET_OF_CODES", "1", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "25", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("52", "POW LOCATION", "powLocation", "POINTER", "1", "26", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "1", "27", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("54", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "28", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("55", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "31", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("58", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "1", "35", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("62", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "36", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("63", "PLACEHOLDER", "placeholder4", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("65", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PLACEHOLDER", "placeholder5", "POINTER", "2", "4", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "PLACEHOLDER", "placeholder6", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PLACEHOLDER", "placeholder7", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PLACEHOLDER", "placeholder8", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "2", "11", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("75", "PATIENT TYPE", "patientType", "SET_OF_CODES", "2", "12", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("76", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "2", "13", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("77", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "2", "15", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("79", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "2", "16", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "ERI", "eri", "STRING", "2", "17", "", List.of(), false));
  }

  private static void addFields_727_819_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("81", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "2", "18", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("82", "OEF/OIF", "oefOif", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "ORDERING PROVIDER NPI", "orderingProviderNpi", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "COUNTRY CODE", "countryCode", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "PATCAT", "patcat", "SET_OF_CODES", "2", "25", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("89", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "2", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("90", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("91", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "2", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("92", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "2", "29", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("93", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "PATIENT DIVISION", "patientDivision", "STRING", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "VISTA DEA SPECIAL HDLG", "vistaDeaSpecialHdlg", "STRING", "2", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "NEW MPI", "newMpi", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "4", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec("99", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DISPENSE UNIT", "dispenseUnit", "STRING", "4", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_819() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(100);
    addFields_727_819_0(list);
    addFields_727_819_1(list);
    return new FileManDD.FileSchema("727.819", "IV DETAIL EXTRACT", "^ECX(727.819,", List.copyOf(list));
  }

  private static void addFields_727_823_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "POINTER", "0", "8", "40.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ADMISSION DATE", "admissionDate", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ADMISSION TIME", "admissionTime", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSFER/ADMISSION DATE", "transferAdmissionDate", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TRANSFER/ADMISSION TIME", "transferAdmissionTime", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RACE", "race", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SET PIECE", "setPiece", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "EXTENDED OP INDICATOR", "extendedOpIndicator", "STRING", "1", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_823() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_727_823_0(list);
    return new FileManDD.FileSchema("727.823", "PAI EXTRACT", "^ECX(727.823,", List.copyOf(list));
  }

  private static void addFields_727_824_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TEST CODE", "testCode", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PLACEHOLD RESULTS", "placeholdResults", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "HI/LO INDICATOR", "hiLoIndicator", "SET_OF_CODES", "0", "12", "", List.of("H:HIGH", "L:LOW"), false));
    list.add(new FileManDD.FieldSpec("13", "DATE ORDERED", "dateOrdered", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TIME ORDERED", "timeOrdered", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE RESULTS READY", "dateResultsReady", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TIME RESULTS READY", "timeResultsReady", "STRING", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "17", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "WORKLOAD CODE", "workloadCode", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLDER", "placeholder", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "3", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("23", "TIME COLLECTED", "timeCollected", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "5", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("25", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD LAB RESULTS TRANS", "placeholdLabResultsTrans", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ORDERING PROVIDER", "orderingProvider", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ORDERING PROVIDER NPI", "orderingProviderNpi", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOINC CODE", "loincCode", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PATCAT", "patcat", "SET_OF_CODES", "1", "13", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "1", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "1", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "PLACEHOLD ENC CAMP LEJEUNE", "placeholdEncCampLejeune", "SET_OF_CODES", "1", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "LONG RESULT", "longResult", "STRING", "1", "17", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_824() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_727_824_0(list);
    return new FileManDD.FileSchema("727.824", "LAB RESULTS EXTRACT", "^ECX(727.824,", List.copyOf(list));
  }

  private static void addFields_727_825_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DSS UNIT", "dssUnit", "POINTER", "0", "10", "724", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CATEGORY", "category", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROCEDURE", "procedure", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "VOLUME", "volume", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COST CENTER", "costCenter", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ORDERING SECTION", "orderingSection", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SECTION", "section", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PROVIDER", "provider", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PROVIDER #2", "provider2", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROVIDER #2 PERSON CLASS", "provider2PersonClass", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PROVIDER #3", "provider3", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PROVIDER #3 PERSON CLASS", "provider3PersonClass", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLDER4", "placeholder4", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "MOVEMENT FILE #", "movementFile", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "MOVEMENT FILE #", "movementFile2", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TIME", "time", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PCE CPT CODE & MODIFIERS", "pceCptCodeModifiers", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLDER", "placeholder2", "STRING", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLDER", "placeholder3", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PLACEHOLDER", "placeholder4", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PLACEHOLDER", "placeholder5", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AGENT ORANGE", "agentOrange", "SET_OF_CODES", "0", "35", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("35", "RADIATION EXPOSURE", "radiationExposure", "SET_OF_CODES", "0", "36", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("36", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "0", "37", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("37", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "0", "38", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "SENT TO PCE", "sentToPce", "SET_OF_CODES", "0", "39", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER5", "placeholder5", "STRING", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DSS IDENTIFIER", "dssIdentifier", "STRING", "0", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PLACEHOLDER1", "placeholder1", "STRING", "0", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PLACEHOLDER", "placeholder6", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLDER", "placeholder7", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLDER", "placeholder8", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PLACEHOLDER", "placeholder9", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLDER", "placeholder10", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DIVISION", "division", "POINTER", "1", "11", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "12", "", List.of("Y:Yes, Screened reports MST", "N:No, Screened does not report MST", "D:Screened Declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("54", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "13", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR/", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("55", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ENROLLMENT STATUS", "enrollmentStatus", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PLACEHOLDER", "placeholder11", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "20", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("62", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "AGENT ORANGE LOCATION", "agentOrangeLocation", "SET_OF_CODES", "1", "22", "", List.of("K:KOREAN DMZ", "V:VIETNAM", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("64", "ORDERING DIVISION", "orderingDivision", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "CONTRACT START DATE", "contractStartDate", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "CONTRACT END DATE", "contractEndDate", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CONTRACT TYPE", "contractType", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "27", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("69", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "ELIGIBILITY", "eligibility", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "36", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("78", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "37", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("79", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "38", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
  }

  private static void addFields_727_825_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "2", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("82", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "2", "3", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "ERI", "eri", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "AGENT ORANGE ENC INDICATOR", "agentOrangeEncIndicator", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("85", "ENCOUNTER SWAC", "encounterSwac", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "ENC HEAD/NECK CA", "encHeadNeckCa", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "ENCOUNTER MST", "encounterMst", "SET_OF_CODES", "2", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "RADIATION ENCOUNTER INDICATOR", "radiationEncounterIndicator", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89", "PLACEHOLDER", "placeholder12", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "OEF/OIF", "oefOif", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "PROVIDER NPI", "providerNpi", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "PROVIDER #2 NPI", "provider2Npi", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "PROVIDER #3 NPI", "provider3Npi", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "18", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("98", "ENCOUNTER SHAD", "encounterShad", "SET_OF_CODES", "2", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "PATCAT", "patcat", "SET_OF_CODES", "2", "20", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("100", "PROVIDER #4", "provider4", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROVIDER #4 PERSON CLASS", "provider4PersonClass", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PROVIDER #4 NPI", "provider4Npi", "STRING", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "PROVIDER #5", "provider5", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "PROVIDER #5 PERSON CLASS", "provider5PersonClass", "STRING", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "PROVIDER #5 NPI", "provider5Npi", "STRING", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "PRIMARY ICD-10 CODE", "primaryIcd10Code", "STRING", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SECONDARY ICD-10 CODE #1", "secondaryIcd10Code1", "STRING", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "SECONDARY ICD-10 CODE #2", "secondaryIcd10Code2", "STRING", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "SECONDARY ICD-10 CODE #3", "secondaryIcd10Code3", "STRING", "2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SECONDARY ICD-10 CODE #4", "secondaryIcd10Code4", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "3", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "VIETNAM", "vietnam", "SET_OF_CODES", "3", "3", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("113", "PROVIDER #6", "provider6", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PROVIDER #6 PERSON CLASS", "provider6PersonClass", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PROVIDER #6 NPI", "provider6Npi", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "PROVIDER #7", "provider7", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "PROVIDER #7 PERSON CLASS", "provider7PersonClass", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "PROVIDER #7 NPI", "provider7Npi", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "4CHAR", "f119_4char", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "PLACEHOLDER", "placeholder13", "POINTER", "3", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "3", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("122", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "3", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("123", "REASON 1", "reason1", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "REASON 2", "reason2", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "REASON 3", "reason3", "STRING", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "3", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("127", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "CLINIC IEN", "clinicIen", "POINTER", "3", "19", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PATIENT DIVISION", "patientDivision", "STRING", "3", "20", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_825() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(130);
    addFields_727_825_0(list);
    addFields_727_825_1(list);
    return new FileManDD.FileSchema("727.825", "QUASAR EXTRACT", "^ECX(727.825,", List.copyOf(list));
  }

  private static void addFields_727_826_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUTPATIENT INDICATOR", "inOutpatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DATE OF SERVICE", "dateOfService", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "FEEDER LOCATION", "feederLocation", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "FEEDER KEY", "feederKey", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "QUANTITY", "quantity", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PCE CPT/HCPCS CODE & MODIFIERS", "pceCptHcpcsCodeModifiers", "STRING", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "PLACEHOLDER", "placeholder", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PLACEHOLDER", "placeholder2", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PLACEHOLDER", "placeholder3", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PLACEHOLDER", "placeholder4", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PLACEHOLDER", "placeholder5", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "0", "21", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("21", "RADIATION EXPOSURE STATUS", "radiationExposureStatus", "SET_OF_CODES", "0", "22", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("22", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "0", "23", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23", "PATIENT ELIGIBILITY", "patientEligibility", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLD COST OF TRANSACTION", "placeholdCostOfTransaction", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLD LAB LABOR COST", "placeholdLabLaborCost", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLD LAB MATERIAL COST", "placeholdLabMaterialCost", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "BILLING STATUS", "billingStatus", "SET_OF_CODES", "0", "28", "", List.of("1:SC/OP (Service Connected Outpatient)", "2:SC/IP (Service Connected Inpatient)", "3:NSC/IP (Non Service Connected Inpatient)", "4:NSC/OP (Non Service Connected Outpatient)", "5:Other (Patient Category unknown)"), false));
    list.add(new FileManDD.FieldSpec("28", "VET/NON VET", "vetNonVet", "SET_OF_CODES", "0", "29", "", List.of("Y:Patient is a veteran", "N:Patient is not a veteran"), false));
    list.add(new FileManDD.FieldSpec("29", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "30", "", List.of("I:Initial issue", "R:Replacement", "S:Spare", "X:Repair", "5:Rental"), false));
    list.add(new FileManDD.FieldSpec("30", "REQUESTING STATION", "requestingStation", "STRING", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "RECEIVING STATION", "receivingStation", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "AMIS GROUPER", "amisGrouper", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ZIP CODE", "zipCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SEX", "sex", "SET_OF_CODES", "1", "3", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("36", "PC PROVIDER PERSON CLASS", "pcProviderPersonClass", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PLACEHOLDER", "placeholder6", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PLACEHOLDER", "placeholder7", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PLACEHOLD RACE", "placeholdRace", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "10", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("43", "POW LOCATION", "powLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PLACEHOLD SHARE AGREEMNT PAYOR", "placeholdShareAgreemntPayor", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PLACEHOLD SHARE AGREEMNT INSUR", "placeholdShareAgreemntInsur", "POINTER", "1", "13", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "14", "", List.of("Y:Yes, screened reports MST", "N:Screened, does not report MST", "D:Screened, declines to answer", "U:Unknown, not screened"), false));
    list.add(new FileManDD.FieldSpec("47", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "STATE", "state", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "COUNTY", "county", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PLACEHOLDER", "placeholder8", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "21", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("54", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "1", "23", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PLACEHOLDER", "placeholder9", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "1", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("58", "PERIOD OF SERVICE", "periodOfService", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "27", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("60", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "AGENT ORANGE LOCATION", "agentOrangeLocation", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "1", "30", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("63", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "1", "32", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("65", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "1", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "37", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("70", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "38", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("71", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "39", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("72", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "1", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PLACEHOLD ENCOUNTER CV", "placeholdEncounterCv", "SET_OF_CODES", "1", "41", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("74", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "1", "42", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("75", "ERI", "eri", "STRING", "1", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "PLACEHOLD AGENT ORANGE ENC", "placeholdAgentOrangeEnc", "SET_OF_CODES", "1", "44", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "PLACEHOLD ENCOUNTER SWAC", "placeholdEncounterSwac", "SET_OF_CODES", "1", "45", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("78", "PLACEHOLD ENC HEAD/NECK CA", "placeholdEncHeadNeckCa", "SET_OF_CODES", "1", "46", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79", "PLACEHOLD ENCOUNTER MST", "placeholdEncounterMst", "SET_OF_CODES", "1", "47", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_727_826_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "PLACEHOLD RADIATION ENCOUNTER", "placeholdRadiationEncounter", "SET_OF_CODES", "1", "48", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("81", "OEF/OIF", "oefOif", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "NPPD CODE", "nppdCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "NPPD ENTRY DATE", "nppdEntryDate", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "COUNTRY CODE", "countryCode", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "8", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("89", "PLACEHOLD ENCOUNTER SHAD", "placeholdEncounterShad", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("90", "LABOR HOURS", "laborHours", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PATCAT", "patcat", "SET_OF_CODES", "2", "11", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("92", "PRIMARY ICD-10 CODE", "primaryIcd10Code", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "SECONDARY ICD-10 CODE #1", "secondaryIcd10Code1", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "SECONDARY ICD-10 CODE #2", "secondaryIcd10Code2", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "SECONDARY ICD-10 CODE #3", "secondaryIcd10Code3", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "SECONDARY ICD-10 CODE #4", "secondaryIcd10Code4", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "2", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "VIETNAM", "vietnam", "SET_OF_CODES", "2", "18", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("99", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "2", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "PLACEHOLD ENC CAMP LEJEUNE", "placeholdEncCampLejeune", "SET_OF_CODES", "2", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "2", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "FORM REQUESTED ON", "formRequestedOn", "STRING", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "UNIT OF ISSUE", "unitOfIssue", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "NEW COST OF TRANSACTION", "newCostOfTransaction", "NUMBER", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "NEW LAB LABOR COST", "newLabLaborCost", "NUMBER", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "NEW LAB MATERIAL COST", "newLabMaterialCost", "NUMBER", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "NEW MPI", "newMpi", "STRING", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "2", "29", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_826() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(110);
    addFields_727_826_0(list);
    addFields_727_826_1(list);
    return new FileManDD.FileSchema("727.826", "PROSTHETICS EXTRACT", "^ECX(727.826,", List.copyOf(list));
  }

  private static void addFields_727_827_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN/OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLACEHOLD FEEDER KEY", "placeholdFeederKey", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OVERBOOKED INDICATOR", "overbookedIndicator", "SET_OF_CODES", "0", "11", "", List.of("O:OVERBOOKED"), false));
    list.add(new FileManDD.FieldSpec("11", "*PLACEHOLDER", "placeholder", "POINTER", "0", "12", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TREATING SPECIALITY", "treatingSpeciality", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TIME", "time", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "POINTER", "0", "15", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER", "provider", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PLACEHOLD CPT QTY & MODS #1", "placeholdCptQtyMods1", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PLACEHOLD CPT QTY & MODS #2", "placeholdCptQtyMods2", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLD CPT QTY & MODS #3", "placeholdCptQtyMods3", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD CPT QTY & MODS #4", "placeholdCptQtyMods4", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLD CPT QTY & MODS #5", "placeholdCptQtyMods5", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PLACEHOLD CPT QTY & MODS #6", "placeholdCptQtyMods6", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACEHOLD CPT QTY & MODS #7", "placeholdCptQtyMods7", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PLACEHOLD CPT QTY & MODS #8", "placeholdCptQtyMods8", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLACEHOLDER", "placeholder2", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PLACEHOLDER", "placeholder3", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PLACEHOLDER", "placeholder4", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLACEHOLDER", "placeholder5", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLDER", "placeholder6", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DATE OF BIRTH", "dateOfBirth", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ELIGIBILITY", "eligibility", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "VETERAN", "veteran", "SET_OF_CODES", "1", "11", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("35", "PLACEHOLD RACE", "placeholdRace", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "POW STATUS", "powStatus", "SET_OF_CODES", "1", "13", "", List.of("N:NO", "Y:YES", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("37", "POW LOCATION", "powLocation", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "1", "15", "", List.of("N:NO", "Y:YES", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("39", "RADIATION ENCOUNTER INDICATOR", "radiationEncounterIndicator", "SET_OF_CODES", "1", "16", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("40", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "1", "17", "", List.of("N:NO", "Y:YES", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("41", "AGENT ORANGE ENC INDICATOR", "agentOrangeEncIndicator", "SET_OF_CODES", "1", "18", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "PLACEHOLD MPI", "placeholdMpi", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PLACEHOLD DSS PRODUCT DEPT", "placeholdDssProductDept", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SEX", "sex", "SET_OF_CODES", "1", "21", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("45", "ZIP+4", "zip4", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLDER", "placeholder7", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PLACEHOLDER", "placeholder8", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "ENCOUNTER ELIGIBILITY", "encounterEligibility", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "MST STATUS", "mstStatus", "SET_OF_CODES", "1", "26", "", List.of("N:NO", "Y:YES", "U:UNKNOWN", "D:DENIED"), false));
    list.add(new FileManDD.FieldSpec("50", "MST ENCOUNTER INDICATOR", "mstEncounterIndicator", "SET_OF_CODES", "1", "27", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("51", "PLACEHOLD SHARE AGREEMNT PAYOR", "placeholdShareAgreemntPayor", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PLACEHOLD SHARE AGREEMNT INSUR", "placeholdShareAgreemntInsur", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "STATE CODE", "stateCode", "STRING", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "COUNTY CODE", "countyCode", "STRING", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PLACEHOLD ASSOC PC PROVIDER", "placeholdAssocPcProvider", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "PLACEHOLD AS PC PROV PERSON CL", "placeholdAsPcProvPersonCl", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PLACEHOLDER", "placeholder9", "STRING", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "DOM,PRRTP AND SAARTP INDICATOR", "domPrrtpAndSaartpIndicator", "SET_OF_CODES", "1", "36", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("60", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "2", "1", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "2", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("63", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "2", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "PERIOD OF SERVICE", "periodOfService", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "2", "5", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("66", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "AGENT ORANGE LOCATION", "agentOrangeLocation", "SET_OF_CODES", "2", "7", "", List.of("B:BLUE WATER NAVY", "K:KOREAN DMZ", "V:VIETNAM", "T:THAILAND(U.S. OR ROYAL THAI MIL BASE)", "L:LAOS", "C:CAMBODIA(MIMOT OR KREK,KAMPONG CHAM)", "G:GUAM, AMERICAN SAMOA, OR TERRITORIAL WATERS", "J:JOHNSTON ATOLL", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("68", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "APPOINTMENT TYPE", "appointmentType", "SET_OF_CODES", "2", "9", "", List.of("1:COMPENSATION & PENSION", "2:CLASS II DENTAL", "3:ORGAN DONORS", "4:EMPLOYEE", "5:PRIMA FACIA", "6:RESEARCH", "7:COLLATERAL OF VET.", "8:SHARING AGREEMENT", "9:REGULAR", "10:COMPUTER GENERATED"), false));
    list.add(new FileManDD.FieldSpec("70", "PURPOSE OF VISIT", "purposeOfVisit", "SET_OF_CODES", "2", "10", "", List.of("1:C&P Exam", "2:10-10", "3:Scheduled Appointment", "4:Unscheduled Visit"), false));
    list.add(new FileManDD.FieldSpec("71", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "SET_OF_CODES", "2", "11", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("72", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "2", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("73", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "CBOC STATUS INDICATOR", "cbocStatusIndicator", "SET_OF_CODES", "2", "15", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("76", "PLACEHOLD DSS IP #", "placeholdDssIp", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "2", "18", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("79", "PATIENT TYPE", "patientType", "SET_OF_CODES", "2", "19", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
  }

  private static void addFields_727_827_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "2", "20", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("81", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "2", "22", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "PLACEHOLD NAT'L PAT REC FLAG", "placeholdNatLPatRecFlag", "SET_OF_CODES", "2", "23", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("84", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "2", "24", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("85", "ENCOUNTER SWAC", "encounterSwac", "SET_OF_CODES", "2", "25", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("86", "ERI", "eri", "STRING", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "ENC HEAD/NECK CA", "encHeadNeckCa", "SET_OF_CODES", "2", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "OEF/OIF", "oefOif", "STRING", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PLACEHOLD ASSOC PC PROV NPI", "placeholdAssocPcProvNpi", "STRING", "2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PROVIDER NPI", "providerNpi", "STRING", "2", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "COUNTRY CODE", "countryCode", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "ENCOUNTER SHAD", "encounterShad", "SET_OF_CODES", "3", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("95", "PATCAT", "patcat", "SET_OF_CODES", "3", "3", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("96", "SECONDARY PROVIDER #1", "secondaryProvider1", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "SECONDARY PROVIDER #1 PC", "secondaryProvider1Pc", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "SECONDARY PROVIDER #1 NPI", "secondaryProvider1Npi", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "SECONDARY PROVIDER #2", "secondaryProvider2", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SECONDARY PROVIDER #2 PC", "secondaryProvider2Pc", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "SECONDARY PROVIDER #2 NPI", "secondaryProvider2Npi", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "SECONDARY PROVIDER #3", "secondaryProvider3", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "SECONDARY PROVIDER #3 PC", "secondaryProvider3Pc", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "SECONDARY PROVIDER #3 NPI", "secondaryProvider3Npi", "STRING", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "SECONDARY PROVIDER #4", "secondaryProvider4", "STRING", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "SECONDARY PROVIDER #4 PC", "secondaryProvider4Pc", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SECONDARY PROVIDER #4 NPI", "secondaryProvider4Npi", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "SECONDARY PROVIDER #5", "secondaryProvider5", "STRING", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "SECONDARY PROVIDER #5 PC", "secondaryProvider5Pc", "STRING", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "SECONDARY PROVIDER #5 NPI", "secondaryProvider5Npi", "STRING", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ED DISPOSITION CODE", "edDispositionCode", "SET_OF_CODES", "3", "19", "", List.of("A:ADMIT", "D:DECEASED", "E:ERROR", "L:LEFT", "R:REFERRED", "T:TRANSFERRED", "U:UNKNOWN", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("112", "PRIMARY ICD-10 CODE", "primaryIcd10Code", "STRING", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "SECONDARY ICD-10 CODE #1", "secondaryIcd10Code1", "STRING", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "SECONDARY ICD-10 CODE #2", "secondaryIcd10Code2", "STRING", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "SECONDARY ICD-10 CODE #3", "secondaryIcd10Code3", "STRING", "3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "SECONDARY ICD-10 CODE #4", "secondaryIcd10Code4", "STRING", "3", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "3", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("118", "VIETNAM", "vietnam", "SET_OF_CODES", "3", "26", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("119", "SECONDARY PROVIDER #6", "secondaryProvider6", "STRING", "3", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "SECONDARY PROVIDER #6 PC", "secondaryProvider6Pc", "STRING", "3", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "SECONDARY PROVIDER #6 NPI", "secondaryProvider6Npi", "STRING", "3", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "SECONDARY PROVIDER #7", "secondaryProvider7", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "SECONDARY PROVIDER #7 PC", "secondaryProvider7Pc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "SECONDARY PROVIDER #7 NPI", "secondaryProvider7Npi", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "4", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("126", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "4", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("127", "PRIMARY PROCEDURE", "primaryProcedure", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "4", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("129", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "CLINIC IEN", "clinicIen", "POINTER", "4", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "NEW FEEDER KEY", "newFeederKey", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "PATIENT DIVISION", "patientDivision", "STRING", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "CPT, QTY & MODIFIERS #1", "cptQtyModifiers1", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "CPT, QTY & MODIFIERS #2", "cptQtyModifiers2", "STRING", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "CPT, QTY & MODIFIERS #3", "cptQtyModifiers3", "STRING", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "CPT, QTY & MODIFIERS #4", "cptQtyModifiers4", "STRING", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "CPT, QTY & MODIFIERS #5", "cptQtyModifiers5", "STRING", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "CPT, QTY & MODIFIERS #6", "cptQtyModifiers6", "STRING", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "CPT, QTY & MODIFIERS #7", "cptQtyModifiers7", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "CPT, QTY & MODIFIERS #8", "cptQtyModifiers8", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "CPT, QTY & MODIFIERS #9", "cptQtyModifiers9", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "CPT, QTY & MODIFIERS #10", "cptQtyModifiers10", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "CPT, QTY & MODIFIERS #11", "cptQtyModifiers11", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "CPT, QTY & MODIFIERS #12", "cptQtyModifiers12", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "CPT, QTY & MODIFIERS #13", "cptQtyModifiers13", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "CPT, QTY & MODIFIERS #14", "cptQtyModifiers14", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147", "CPT, QTY & MODIFIERS #15", "cptQtyModifiers15", "STRING", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "CPT, QTY & MODIFIERS #16", "cptQtyModifiers16", "STRING", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("149", "CPT, QTY & MODIFIERS #17", "cptQtyModifiers17", "STRING", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "CPT, QTY & MODIFIERS #18", "cptQtyModifiers18", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "CPT, QTY & MODIFIERS #19", "cptQtyModifiers19", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "CPT, QTY & MODIFIERS #20", "cptQtyModifiers20", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "CPT, QTY & MODIFIERS #21", "cptQtyModifiers21", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "CPT, QTY & MODIFIERS #22", "cptQtyModifiers22", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "CPT, QTY & MODIFIERS #23", "cptQtyModifiers23", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "CPT, QTY & MODIFIERS #24", "cptQtyModifiers24", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "CPT, QTY & MODIFIERS #25", "cptQtyModifiers25", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "SERVICE CONNECTED STATUS", "serviceConnectedStatus", "SET_OF_CODES", "6", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("159", "NON-COUNT FLAG", "nonCountFlag", "SET_OF_CODES", "6", "10", "", List.of("Y:YES"), false));
  }

  private static void addFields_727_827_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("160", "PLACEHOLD CERNER1", "placeholdCerner1", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "ADMISSION DATE", "admissionDate", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "ADMISSION TIME", "admissionTime", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "PLACEHOLD CERNER2", "placeholdCerner2", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "NEW MPI", "newMpi", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "PROVIDER TAXONOMY", "providerTaxonomy", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "PROVIDER STATION", "providerStation", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "FEEDER LOCATION", "feederLocation", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "CPRS PROVIDER STATION", "cprsProviderStation", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "8", "9", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_827() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(170);
    addFields_727_827_0(list);
    addFields_727_827_1(list);
    addFields_727_827_2(list);
    return new FileManDD.FileSchema("727.827", "CLINIC EXTRACT", "^ECX(727.827,", List.copyOf(list));
  }

  private static void addFields_727_829_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN/OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE OF TRANSFUSION", "dateOfTransfusion", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TIME OF TRANSFUSION", "timeOfTransfusion", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMPONENT", "component", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COMPONENT ABBREVIATION", "componentAbbreviation", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NUMBER OF UNITS", "numberOfUnits", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "VOLUME", "volume", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REACTION", "reaction", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "REACTION TYPE", "reactionType", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FEEDER LOCATION", "feederLocation", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PLACEHOLDER", "placeholder", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PLACEHOLD DSS IP #", "placeholdDssIp", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ORDERING PROVIDER", "orderingProvider", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ERI", "eri", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "UNIT MODIFIED", "unitModified", "SET_OF_CODES", "0", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "UNIT MODIFICATION", "unitModification", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REQUESTING PROVIDER", "requestingProvider", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "REQUESTING PROVIDER PC", "requestingProviderPc", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ORDERING PROVIDER NPI", "orderingProviderNpi", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "REQUESTING PROVIDER NPI", "requestingProviderNpi", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PATCAT", "patcat", "SET_OF_CODES", "1", "2", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("31", "PLACEHOLD ENCOUNTER SC", "placeholdEncounterSc", "SET_OF_CODES", "1", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "PLACEHOLD CERNER", "placeholdCerner", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "NEW MPI", "newMpi", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "3", "2", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_829() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_727_829_0(list);
    return new FileManDD.FileSchema("727.829", "BLOOD BANK EXTRACT", "^ECX(727.829,", List.copyOf(list));
  }

  private static void addFields_727_831_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "1", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DOM/PRRTP/SARRTP CODE", "domPrrtpSarrtpCode", "SET_OF_CODES", "0", "2", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("3", "IN/OUT CODE", "inOutCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OBSERVATION PAT INDICATOR", "observationPatIndicator", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "INPAT/OUTPAT CODE", "inpatOutpatCode", "SET_OF_CODES", "0", "5", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("6", "OBSERVATION STOP CODE", "observationStopCode", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_831() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_727_831_0(list);
    return new FileManDD.FileSchema("727.831", "DSS TREATING SPECIALTY TRANSLATION", "^ECX(727.831,", List.copyOf(list));
  }

  private static void addFields_727_832_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN/OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TIME", "time", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ORDERING PROVIDER", "orderingProvider", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ORDERING PROVIDER PERSON CLASS", "orderingProviderPersonClass", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRIMARY CARE PROVIDER", "primaryCareProvider", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRIMARY CARE PRV PERSON CLASS", "primaryCarePrvPersonClass", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRIMARY CARE TEAM", "primaryCareTeam", "POINTER", "0", "16", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MASTER PATIENT INDEX", "masterPatientIndex", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE OF BIRTH", "dateOfBirth", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SEX", "sex", "SET_OF_CODES", "0", "19", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("19", "RACE 1", "race1", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ETHNICITY", "ethnicity", "SET_OF_CODES", "0", "21", "", List.of("D:DECLINED TO ANSWER", "H:HISPANIC OR LATINO", "N:NOT HISPANIC OR LATINO", "U:UNKNOWN BY PATIENT"), false));
    list.add(new FileManDD.FieldSpec("21", "VETERAN", "veteran", "SET_OF_CODES", "0", "22", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "0", "23", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ENROLLMENT CATEGORY", "enrollmentCategory", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ELIGIBILITY", "eligibility", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PERIOD OF SERVICE", "periodOfService", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "0", "29", "", List.of("N:NO", "Y:YES", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("29", "AGENT ORANGE LOCATION", "agentOrangeLocation", "SET_OF_CODES", "0", "30", "", List.of("K:KOREAN DMZ", "V:VIETNAM", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("30", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "0", "31", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("31", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "0", "32", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("32", "MST STATUS", "mstStatus", "SET_OF_CODES", "0", "33", "", List.of("N:No, Screened does not report MST", "Y:Yes, Screened reports MST", "U:Unknown, not screened", "D:Screened Declines to answer"), false));
    list.add(new FileManDD.FieldSpec("33", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "0", "34", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "POW STATUS", "powStatus", "SET_OF_CODES", "0", "35", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("35", "POW LOCATION", "powLocation", "POINTER", "0", "36", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "0", "37", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "MEANS TEST", "meansTest", "SET_OF_CODES", "0", "38", "", List.of("A:CATEGORY A", "B:CATEGORY B", "C:CATEGORY C", "P:PENDING ADJUDICATION", "R:REQUIRES MEANS TEST", "N:MEANS TEST NOT REQUIRED", "E:EXEMPT", "I:INCOMPLETE", "L:NO LONGER APPLICABLE", "M:NON-EXEMPT"), false));
    list.add(new FileManDD.FieldSpec("38", "STATE CODE", "stateCode", "STRING", "0", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "COUNTY CODE", "countyCode", "STRING", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ZIP+4", "zip4", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "1", "2", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "RRTP, PRRTP, SAARTP INDICATOR", "rrtpPrrtpSaartpIndicator", "SET_OF_CODES", "1", "3", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CET/TR"), false));
    list.add(new FileManDD.FieldSpec("43", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PATIENT DIVISION", "patientDivision", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "FOOD PRODUCTION DIVISION", "foodProductionDivision", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DELIVERY DIVISION", "deliveryDivision", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRODUCT FEEDER KEY", "productFeederKey", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "FOOD PRODUCTION FACILITY", "foodProductionFacility", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "DELIVERY LOCATION TYPE", "deliveryLocationType", "SET_OF_CODES", "1", "10", "", List.of("T:TRAY", "C:CAFETERIA", "D:DINING ROOM"), false));
    list.add(new FileManDD.FieldSpec("50", "DELIVERY FEEDER LOCATION", "deliveryFeederLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "QUANTITY", "quantity", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CBOC STATUS", "cbocStatus", "SET_OF_CODES", "1", "13", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("53", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "1", "14", "", List.of("U:USER ENROLLED"), false));
    list.add(new FileManDD.FieldSpec("54", "PATIENT TYPE", "patientType", "SET_OF_CODES", "1", "15", "", List.of("AC:ACTIVE DUTY", "AL:ALLIED VETERAN", "CO:COLLATERAL", "EM:EMPLOYEE", "IN:INELIGIBLE", "MI:MILITARY RETIREE", "NO:NON-VETERAN (OTHER)", "NS:NSC VETERAN", "SC:SC VETERAN", "TR:TRICARE"), false));
    list.add(new FileManDD.FieldSpec("55", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "1", "16", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("56", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "1", "17", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("57", "ERI", "eri", "SET_OF_CODES", "1", "18", "", List.of("K:HURRICANE KATRINA"), false));
    list.add(new FileManDD.FieldSpec("58", "ADMISSION DATE", "admissionDate", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "OEF/OIF", "oefOif", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TF UNITS", "tfUnits", "SET_OF_CODES", "1", "22", "", List.of("ML:ML", "GM:GM"), false));
    list.add(new FileManDD.FieldSpec("62", "ORDERING PROVIDER NPI", "orderingProviderNpi", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PRIMARY CARE PROVIDER NPI", "primaryCareProviderNpi", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "COUNTRY CODE", "countryCode", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "1", "26", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("66", "PATCAT", "patcat", "SET_OF_CODES", "1", "27", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
  }

  private static FileManDD.FileSchema buildSchema_727_832() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_727_832_0(list);
    return new FileManDD.FileSchema("727.832", "NUTRITION EXTRACT", "^ECX(727.832,", List.copyOf(list));
  }

  private static void addFields_727_833_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "YEAR MONTH", "yearMonth", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXTRACT NUMBER", "extractNumber", "POINTER", "0", "3", "727", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT NO. - DFN", "patientNoDfn", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME", "name", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IN OUT PATIENT INDICATOR", "inOutPatientIndicator", "SET_OF_CODES", "0", "8", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ASIH (OTHER FACILITY)"), false));
    list.add(new FileManDD.FieldSpec("8", "DAY", "day", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE OF BIRTH", "dateOfBirth", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "SET_OF_CODES", "0", "11", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("11", "STATE", "state", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COUNTY", "county", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ZIP +4", "zip4", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COUNTRY CODE", "countryCode", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "WARD", "ward", "POINTER", "0", "16", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROVIDER", "provider", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PROVIDER PERSON CLASS", "providerPersonClass", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROVIDER NPI", "providerNpi", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PLACEHOLD PC PROVIDER", "placeholdPcProvider", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACEHOLD PC PROV PERSON CLASS", "placeholdPcProvPersonClass", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACEHOLD PC PROVIDER NPI", "placeholdPcProviderNpi", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACEHOLD PRIMARY CARE TEAM", "placeholdPrimaryCareTeam", "POINTER", "0", "24", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ORDERING STOP CODE", "orderingStopCode", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PLACE ORDER NUMBER", "placeOrderNumber", "POINTER", "1", "1", "53.79", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ORDER REFERENCE NUMBER", "orderReferenceNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ROUTE", "route", "POINTER", "1", "3", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TIME", "time", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "COMPONENT CODE", "componentCode", "POINTER", "1", "5", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COMPONENT DOSE ORDERED", "componentDoseOrdered", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "COMPONENT DOSE GIVEN", "componentDoseGiven", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "COMPONENT UNITS", "componentUnits", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "COMPONENT TYPE", "componentType", "SET_OF_CODES", "1", "9", "", List.of("D:Dispensed Drug", "A:Additives", "S:Solutions"), false));
    list.add(new FileManDD.FieldSpec("34", "ACTION STATUS", "actionStatus", "SET_OF_CODES", "1", "10", "", List.of("G:GIVEN", "H:HELD", "R:REFUSED", "N:NOT GIVEN", "RM:REMOVED", "I:INFUSING", "S:STOPPED", "C:COMPLETED", "M:MISSING DOSE"), false));
    list.add(new FileManDD.FieldSpec("35", "ADMINISTRATION MEDICATION", "administrationMedication", "POINTER", "1", "11", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "SCHEDULED ADMINISTRATION DATE", "scheduledAdministrationDate", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "SCHEDULED ADMINISTRATION TIME", "scheduledAdministrationTime", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ORDER SCHEDULE", "orderSchedule", "SET_OF_CODES", "2", "2", "", List.of("C:CONTINUOUS", "P:PRN", "O:ONE-TIME", "OC:ON-CALL"), false));
    list.add(new FileManDD.FieldSpec("39", "IV UNIQUE ID", "ivUniqueId", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "INFUSION RATE", "infusionRate", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PRODUCTION DIVISION CODE", "productionDivisionCode", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DRUG IEN", "drugIen", "POINTER", "2", "6", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "NDC", "ndc", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "SET_OF_CODES", "2", "8", "", List.of("I:Investigational", "1:SCHEDULE 1 ITEM", "2:SCHEDULE 2 ITEM", "3:SCHEDULE 3 ITEM", "4:SCHEDULE 4 ITEM", "5:SCHEDULE 5 ITEM"), false));
    list.add(new FileManDD.FieldSpec("45", "VA DRUG CLASSIFICATION", "vaDrugClassification", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PLACEHOLD MPI", "placeholdMpi", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DOM, PRRTP & SAARTP INDICATOR", "domPrrtpSaartpIndicator", "SET_OF_CODES", "2", "11", "", List.of("P:GEN. PRRTP", "T:PTSD PRRTP", "S:DOM. PRRTP", "H:HOMELESS CWT/TR", "A:SA CWT/TR", "D:DOMICILIARY", "B:PTSD CWT/TR", "C:GEN. CWT/TR"), false));
    list.add(new FileManDD.FieldSpec("48", "OBSERVATION PATIENT INDICATOR", "observationPatientIndicator", "SET_OF_CODES", "2", "12", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("49", "ENCOUNTER NUMBER", "encounterNumber", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PLACEHOLD MEANS TEST", "placeholdMeansTest", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ELIGIBILITY", "eligibility", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "ENROLLMENT LOCATION", "enrollmentLocation", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ENROLLMENT CATEGORY", "enrollmentCategory", "SET_OF_CODES", "2", "17", "", List.of("E:ENROLLED", "N:NOT ENROLLED", "P:IN PROCESS"), false));
    list.add(new FileManDD.FieldSpec("54", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "2", "18", "27.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ENROLLMENT PRIORITY", "enrollmentPriority", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "USER ENROLLEE", "userEnrollee", "SET_OF_CODES", "2", "20", "", List.of("U:USER ENROLLEE"), false));
    list.add(new FileManDD.FieldSpec("57", "PLACEHOLD ETHNICITY", "placeholdEthnicity", "STRING", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PLACEHOLD RACE 1", "placeholdRace1", "STRING", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "VETERAN", "veteran", "SET_OF_CODES", "2", "23", "", List.of("Y:VETERAN", "N:NOT VETERAN"), false));
    list.add(new FileManDD.FieldSpec("60", "PERIOD OF SERVICE", "periodOfService", "STRING", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "POW STATUS", "powStatus", "SET_OF_CODES", "2", "25", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("62", "POW LOCATION", "powLocation", "POINTER", "2", "26", "22", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "RADIATION STATUS", "radiationStatus", "SET_OF_CODES", "2", "27", "", List.of("Y:YES", "N:NO", "U:UNKNOWN", "1:NO RADIATION", "2:HIROSHIMA/NAGASAKI", "3:ATMOSPHERIC NUCLEAR TESTING", "4:H/N AND ATMOSPHERIC TESTING", "5:UNDERGROUND NUCLEAR TESTING", "6:EXPOSURE AT NUCLEAR FACILITY", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("64", "AGENT ORANGE STATUS", "agentOrangeStatus", "SET_OF_CODES", "2", "28", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("65", "AGENT ORANGE LOCATION", "agentOrangeLocation", "SET_OF_CODES", "2", "29", "", List.of("B:BLUE WATER NAVY", "K:KOREAN DMZ", "V:VIETNAM", "T:THAILAND(U.S. OR ROYAL THAI MIL BASE)", "L:LAOS", "C:CAMBODIA(MIMOT OR KREK,KAMPONG CHAM)", "G:GUAM, AMERICAN SAMOA, OR TERRITORIAL WATERS", "J:JOHNSTON ATOLL", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("66", "PURPLE HEART INDICATOR", "purpleHeartIndicator", "SET_OF_CODES", "2", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("67", "MST STATUS", "mstStatus", "SET_OF_CODES", "2", "31", "", List.of("Y:Yes, Screened reports MST", "N:No, Screened does not report MST", "U:Unknown, not screened", "D:Screened Declines to answer"), false));
    list.add(new FileManDD.FieldSpec("68", "CNH STATUS", "cnhStatus", "SET_OF_CODES", "2", "32", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("69", "HEAD & NECK CANCER INDICATOR", "headNeckCancerIndicator", "SET_OF_CODES", "2", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("70", "SHAD STATUS", "shadStatus", "SET_OF_CODES", "2", "34", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "PATIENT TYPE", "patientType", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "CV STATUS ELIGIBILITY", "cvStatusEligibility", "SET_OF_CODES", "3", "2", "", List.of("Y:YES", "E:ELIGIBILITY EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("73", "CV ELIGIBILITY END DATE", "cvEligibilityEndDate", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ENCOUNTER CV", "encounterCv", "SET_OF_CODES", "3", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("75", "NATIONAL PATIENT RECORD FLAG", "nationalPatientRecordFlag", "SET_OF_CODES", "3", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("76", "ERI", "eri", "SET_OF_CODES", "3", "6", "", List.of("P:PANDEMIC", "K:HURRICANE KATRINA"), false));
    list.add(new FileManDD.FieldSpec("77", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "3", "7", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("78", "OEF/OIF", "oefOif", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "OEF/OIF RETURN DATE", "oefOifReturnDate", "STRING", "3", "9", "", List.of(), false));
  }

  private static void addFields_727_833_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "PATCAT", "patcat", "SET_OF_CODES", "3", "10", "", List.of("AD:Active Duty", "ADD:Active Duty Dependent", "FNRS:Former Non-Remarried Spouse", "RET:Retired", "RETD:Retiree Dependent", "RES:Reservist", "REC:Recruit", "TDRL:Temporary Disability", "TFL:TRICARE for Life"), false));
    list.add(new FileManDD.FieldSpec("81", "ENCOUNTER SC", "encounterSc", "SET_OF_CODES", "3", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("82", "IV ADDITIVE COST", "ivAdditiveCost", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "IV SOLUTION COST", "ivSolutionCost", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "DRUG COST", "drugCost", "NUMBER", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CAMP LEJEUNE STATUS", "campLejeuneStatus", "SET_OF_CODES", "3", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "ENCOUNTER CAMP LEJEUNE", "encounterCampLejeune", "SET_OF_CODES", "3", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "COMBAT VETERAN INDICATOR", "combatVeteranIndicator", "SET_OF_CODES", "3", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("88", "COMBAT VETERAN LOCATION", "combatVeteranLocation", "STRING", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "VISTA DEA SPECIAL HDLG", "vistaDeaSpecialHdlg", "STRING", "3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "NEW MPI", "newMpi", "STRING", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "FEEDER KEY", "feederKey", "STRING", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "*SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", "3", "23", "", List.of("M:Male", "F:Female", "TM:Transgender Male", "TF:Transgender Female", "O:Other", "N:Does not wish to disclose", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec("94", "DISPENSE UNIT", "dispenseUnit", "STRING", "3", "24", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_727_833() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(95);
    addFields_727_833_0(list);
    addFields_727_833_1(list);
    return new FileManDD.FileSchema("727.833", "BCMA EXTRACT", "^ECX(727.833,", List.copyOf(list));
  }

  private static void addFields_728_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "LAB LMIP", "labLmip", "SET_OF_CODES", "LMIP", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "LAST DATE LAB", "lastDateLab", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LAST DATE OP PHARMACY", "lastDateOpPharmacy", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST DATE EC", "lastDateEc", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LAST DATE ADT", "lastDateAdt", "DATE_FM", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LAST DATE SURGERY", "lastDateSurgery", "DATE_FM", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LAST DATE RADIOLOGY", "lastDateRadiology", "DATE_FM", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LAST DATE NURSING", "lastDateNursing", "DATE_FM", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LAST DATE UD MEDS", "lastDateUdMeds", "DATE_FM", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LAST DATE DENTAL", "lastDateDental", "DATE_FM", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "LAST DATE IFCAP", "lastDateIfcap", "DATE_FM", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LAST DATE CLINIC VISITS", "lastDateClinicVisits", "DATE_FM", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LAST DATE WARD STOCK", "lastDateWardStock", "DATE_FM", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "LAST DATE ADMISSIONS", "lastDateAdmissions", "DATE_FM", "7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LAST DATE MOVEMENT", "lastDateMovement", "DATE_FM", "7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LAST DATE NO SHOWS", "lastDateNoShows", "DATE_FM", "7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LAB", "lab", "SET_OF_CODES", "7.1", "1", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("23", "OP", "op", "SET_OF_CODES", "7.1", "2", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("24", "EC", "ec", "SET_OF_CODES", "7.1", "3", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("25", "SURGERY", "surgery", "SET_OF_CODES", "7.1", "5", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("26", "RADIOLOGY", "radiology", "SET_OF_CODES", "7.1", "6", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("27", "NURSING", "nursing", "SET_OF_CODES", "7.1", "7", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("28", "UD", "ud", "SET_OF_CODES", "7.1", "8", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("29", "ADT", "adt", "SET_OF_CODES", "7.1", "4", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("30", "DENTAL", "dental", "SET_OF_CODES", "7.1", "9", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("31", "IFCAP", "ifcap", "SET_OF_CODES", "7.1", "10", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("32", "CLINIC", "clinic", "SET_OF_CODES", "7.1", "11", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("33", "WARD STOCK", "wardStock", "SET_OF_CODES", "7.1", "12", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("34", "ADMISSIONS", "admissions", "SET_OF_CODES", "7.1", "13", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("35", "MOVES", "moves", "SET_OF_CODES", "7.1", "14", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("36", "NO SHOW", "noShow", "SET_OF_CODES", "7.1", "15", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("37", "LAST DATE IVS", "lastDateIvs", "DATE_FM", "7", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "IVS", "ivs", "SET_OF_CODES", "7.1", "16", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("39", "LAST DATE TREATING SPECIALTY", "lastDateTreatingSpecialty", "DATE_FM", "7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "TREATING SPEC", "treatingSpec", "SET_OF_CODES", "7.1", "17", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("41", "LAST DATE IFCAP SUMMARY", "lastDateIfcapSummary", "DATE_FM", "7", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "IFCAP SUMMARY", "ifcapSummary", "SET_OF_CODES", "7.1", "18", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("43", "LAST DATE IV DETAIL", "lastDateIvDetail", "DATE_FM", "7", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "IV DETAIL", "ivDetail", "SET_OF_CODES", "7.1", "19", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("45", "SETUP DATE", "setupDate", "DATE_FM", "S", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "SETUP RUNNING", "setupRunning", "SET_OF_CODES", "S", "2", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("47", "LAST DATE PAI", "lastDatePai", "DATE_FM", "7", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PAI", "pai", "SET_OF_CODES", "7.1", "20", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("49", "AUSTIN QUEUE NAME", "austinQueueName", "STRING", "QUEUE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LAST DATE LAB RESULTS", "lastDateLabResults", "DATE_FM", "7", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LAB RESULTS", "labResults", "SET_OF_CODES", "7.1", "21", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("52", "RECIPIENT", "recipient", "DATE_FM", "R1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PROVIDER", "provider", "DATE_FM", "R1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PHARMACY", "pharmacy", "DATE_FM", "R1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "HOSPITAL", "hospital", "DATE_FM", "R1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "IV CLAIM", "ivClaim", "DATE_FM", "R1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "LAST DATE QUASAR", "lastDateQuasar", "DATE_FM", "7", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "QUASAR", "quasar", "SET_OF_CODES", "7.1", "22", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("59", "LAST DATE PROSTHETICS", "lastDateProsthetics", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PROSTHETICS", "prosthetics", "SET_OF_CODES", "7.1", "23", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("61", "LAST DATE MENTAL HEALTH", "lastDateMentalHealth", "DATE_FM", "7", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "MENTAL HEALTH", "mentalHealth", "SET_OF_CODES", "7.1", "24", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("63", "LAST DATE CLINIC I", "lastDateClinicI", "DATE_FM", "7", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "CLINIC I", "clinicI", "SET_OF_CODES", "7.1", "25", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("65", "LAST DATE CLINIC II", "lastDateClinicIi", "DATE_FM", "7", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "CLINIC II", "clinicIi", "SET_OF_CODES", "7.1", "26", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("67", "AUSTIN TEST QUEUE NAME", "austinTestQueueName", "STRING", "QUEUE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "CBOC REPORT VIEWED INDICATOR", "cbocReportViewedIndicator", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "LAST DATE LBB", "lastDateLbb", "DATE_FM", "7", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "LBB STATUS", "lbbStatus", "SET_OF_CODES", "7.1", "27", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("71", "LAST DATE NUT", "lastDateNut", "DATE_FM", "7", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "NUT STATUS", "nutStatus", "SET_OF_CODES", "7.1", "28", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("73", "FY VERSION", "fyVersion", "STRING", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "BCM", "bcm", "SET_OF_CODES", "7.1", "29", "", List.of("R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("75", "LAST DATE BCM", "lastDateBcm", "DATE_FM", "7", "29", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_728() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(71);
    addFields_728_0(list);
    return new FileManDD.FileSchema("728", "DSS EXTRACTS", "^ECX(728,", List.copyOf(list));
  }

  private static void addFields_728_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC NAME", "clinicName", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STOP CODE", "stopCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CREDIT STOP CODE", "creditStopCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DSS STOP CODE", "dssStopCode", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DSS CREDIT STOP CODE", "dssCreditStopCode", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACTION TO SEND", "actionToSend", "SET_OF_CODES", "0", "6", "", List.of("4:SEND STOP CODE(S) WITH CHAR4 CODE", "5:SEND STOP CODE(S) WITHOUT CHAR4 CODE", "6:DO NOT SEND"), true));
    list.add(new FileManDD.FieldSpec("6", "DATE LAST REVIEWED", "dateLastReviewed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NATIONAL CODE", "nationalCode", "POINTER", "0", "8", "728.441", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "NON-OR DSS IDENTIFIER", "nonOrDssIdentifier", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DSS PRODUCT DEPARTMENT", "dssProductDepartment", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NON-COUNT CLINIC (Y/N)", "nonCountClinicYN", "SET_OF_CODES", "0", "12", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("12", "RECORD LAST SYNCHED", "recordLastSynched", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MCA LABOR CODE", "mcaLaborCode", "POINTER", "0", "14", "728.442", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PROVIDER STATION", "providerStation", "POINTER", "0", "15", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_728_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_728_44_0(list);
    return new FileManDD.FileSchema("728.44", "CLINICS AND STOP CODES", "^ECX(728.44,", List.copyOf(list));
  }

  private static void addFields_728_441_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_728_441() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_728_441_0(list);
    return new FileManDD.FileSchema("728.441", "NATIONAL CLINIC", "^ECX(728.441,", List.copyOf(list));
  }

  private static void addFields_728_442_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MCA LABOR CODE", "mcaLaborCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LABOR CODE DESCRIPTION", "laborCodeDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("I:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_728_442() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_728_442_0(list);
    return new FileManDD.FileSchema("728.442", "MCA LABOR CODE", "^ECX(728.442,", List.copyOf(list));
  }

  private static void addFields_728_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "SET_OF_CODES", "0", "1", "", List.of("PD:PRODUCTION DIET", "SF:SUPPLEMENTAL FEEDING", "TF:TUBE FEEDING", "SO:STANDING ORDER"), true));
    list.add(new FileManDD.FieldSpec("1", "DIET", "diet", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_728_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_728_45_0(list);
    return new FileManDD.FileSchema("728.45", "DSS NUTRITION PRODUCT WORKSHEET", "^ECX(728.45,", List.copyOf(list));
  }

  private static void addFields_728_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION NAME", "locationName", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ASSIGNED DIVISION", "assignedDivision", "POINTER", "0", "2", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_728_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_728_46_0(list);
    return new FileManDD.FileSchema("728.46", "DSS NUTRITION DIVISION WORKSHEET", "^ECX(728.46,", List.copyOf(list));
  }

  private static void addFields_729_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DSS PRODUCTION UNIT CODE", "dssProductionUnitCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LONG DESCRIPTION", "longDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_729() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_729_0(list);
    return new FileManDD.FileSchema("729", "DSS PRODUCTION UNIT", "^ECX(729,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(728.441) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String code,
      String shortDescription,
      String inactivationDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "728.441",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, code);
      if (shortDescription != null && !shortDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, shortDescription);
      if (inactivationDate != null && !inactivationDate.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, inactivationDate);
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
      return new State(id, "ECX", 513, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ecx-513-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ecx-513-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ecx-513-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ECX513Entity(EventSourcedEntityContext context) {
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

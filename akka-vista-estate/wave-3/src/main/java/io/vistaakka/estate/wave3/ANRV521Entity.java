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
 *   Prefix: ANRV | Name: VISUAL IMPAIRMENT SERVICE TEAM | ^DIC(9.4) IEN: 521 | Wave: 3
 *   Owned FileMan Files: 12 (12 with live ^DD schemas, 94 total ^DD fields) | Primary File: #2042 (^ANRV(2042,)
 *   Mapped RPCs: 17 | MUMPS Routines: 32
 */
@Component(id = "vista-anrv-521")
public class ANRV521Entity extends EventSourcedEntity<ANRV521Entity.State, ANRV521Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2040:^ANRV(2040,", "2041:^ANRV(2041,", "2041.5:^ANRV(2041.5,", "2041.6:^ANRV(2041.6,", "2041.7:^ANRV(2041.7,", "2042:^ANRV(2042,", "2042.5:^ANRV(2042.5,", "2043:^ANRV(2043,", "2043.5:^ANRV(2043.5,", "2044:^ANRV(2044,", "2048:^ANRV(2048,", "2048.1:^ANRV(2048.1,");
  public static final List<String> MAPPED_RPCS = List.of("ANRV CREATE OUTCOME", "ANRV GET OUTCOME TEXT", "ANRV GET PT OUTCOMES", "ANRV GET PTALL", "ANRV GET PTLAST5", "ANRV PTINFO CORE", "ANRV OUTCOME SECTION TEXT", "ANRV TANRVMESSAGE", "ANRV SET RECORD STATUS", "ANRV TANRVPATIENT", "ANRV GUI PARAMETER", "ANRV TANRVUSER", "ANRV FULLSSN", "ANRVJ1_RPC_MAIN", "ANRV CREATE ENCOUNTER", "ANRV PROBLEM LIST");
  public static final String PRIMARY_FILE_NUM = "2042";
  public static final int DD_FILES_TYPED = 12;
  public static final int DD_FIELDS_TYPED = 94;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2040", buildSchema_2040());
    map.put("2041", buildSchema_2041());
    map.put("2041.5", buildSchema_2041_5());
    map.put("2041.6", buildSchema_2041_6());
    map.put("2041.7", buildSchema_2041_7());
    map.put("2042", buildSchema_2042());
    map.put("2042.5", buildSchema_2042_5());
    map.put("2043", buildSchema_2043());
    map.put("2043.5", buildSchema_2043_5());
    map.put("2044", buildSchema_2044());
    map.put("2048", buildSchema_2048());
    map.put("2048.1", buildSchema_2048_1());
    return Map.copyOf(map);
  }

  private static void addFields_2040_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "ENROLLMENT DATE", "enrollmentDate", "DATE_FM", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "REFERRAL SOURCE", "referralSource", "SET_OF_CODES", "9", "1", "", List.of("1:VA EYE CLINIC", "2:NON-VA EYE CLINIC", "3:STATE AGENCY", "4:COMMUNITY AGENCY", "5:VA STAFF", "6:VETERANS SERVICE ORGANIZATION", "7:FAMILY/FRIEND", "8:SELF", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1", "NUMBER OF DEPENDENTS", "numberOfDependents", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "LIVING ARRANGEMENT", "livingArrangement", "SET_OF_CODES", "7", "5", "", List.of("1:ALONE", "2:FAMILY", "3:NURSING HOME", "4:STATE VETERANS CENTER", "5:UNKNOWN", "6:LIVES WITH FRIEND", "7:BOARD AND CARE", "8:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1.5", "SPOUSE'S NAME", "spouseSName", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DEPENDENT'S NAME & INFO", "dependentSNameInfo", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VIST ELIGIBILITY", "vistEligibility", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "PERIOD OF SERVICE", "periodOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "VA ENTITLEMENT (AMIS)", "vaEntitlementAmis", "SET_OF_CODES", "5", "1", "", List.of("022:0% ONLY (022)", "023:10% SC THRU SMC (023)", "024:SC FOR BLINDNESS (024)", "025:NSC PENSION A&A/HB (025)", "NSC:NSC PENSION ONLY", "OTH:NSC OTHER ELIGIBILITY"), false));
    list.add(new FileManDD.FieldSpec("4", "EYE EXAM DATE & VISUAL STATUS", "eyeExamDateVisualStatus", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "EYE DIAGNOSIS", "eyeDiagnosis", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "VISUAL ACTIVITY (AMIS)", "visualActivityAmis", "SET_OF_CODES", "7", "3", "", List.of("004:NO SIGHT (004)", "005:LP UP TO & INCLUDING 5/200 (005)", "006:LP OF 6/200 TO 20/200 (006)", "007:FIELD RESTRICTION (007)", "008:NOT KNOWN (008)"), true));
    list.add(new FileManDD.FieldSpec("5", "GENERAL HEALTH", "generalHealth", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VIS TEAM REVIEW DATE", "visTeamReviewDate", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "VIST FIELD VISIT DATE (AMIS)", "vistFieldVisitDateAmis", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VIST ELIGIBLE (AMIS)", "vistEligibleAmis", "SET_OF_CODES", "13", "2", "", List.of("001:YES (001)", "002:NO - REVIEWED FOR BRC ATTENDANCE (002)", "003:NO - OTHER (003)", "NO:NO - NOT LEGALLY BLIND", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("8", "NON VIST ELIGIBLE (AMIS)", "nonVistEligibleAmis", "SET_OF_CODES", "7", "2", "", List.of("002:REVIEWED FOR BRC (002)", "003:OTHER (003)"), false));
    list.add(new FileManDD.FieldSpec("8.5", "PERIOD OF SERVICE (AMIS)", "periodOfServiceAmis", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "PERIOD OF SERVICE (AMIS) II", "periodOfServiceAmisIi", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "AGE CATEGORY I", "ageCategoryI", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.9", "AGE CATEGORY II", "ageCategoryIi", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MAJOR ACTIVITY (AMIS)", "majorActivityAmis", "SET_OF_CODES", "7", "4", "", List.of("009:EMP FOR PAY (009)", "010:ENG IN TRN/SCHOOL (010)", "011:VOL WORK 10HRS/WK (011)", "012:RETIRED W/APPROP. ACT. (012)", "013:TOO ILL OR TOO DISABLED (013)", "014:NO WELL DEFINED ACT. (014)", "015:NOT KNOWN (015)"), true));
    list.add(new FileManDD.FieldSpec("10", "COUNTY", "county", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VIST COORDINATOR", "vistCoordinator", "POINTER", "7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "DATE VETERAN DISCHARGED (AMIS)", "dateVeteranDischargedAmis", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*ASSESSMENT", "assessment", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "FINANCIAL AND BENEFITS INFO", "financialAndBenefitsInfo", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "PATIENT HISTORY", "patientHistory", "WORD_PROCESSING", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "ACTIVITIES", "activities", "WORD_PROCESSING", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "ADJUSTMENT TO BLINDNESS", "adjustmentToBlindness", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "IMPRESSIONS", "impressions", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PLAN", "plan", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INACTIVATION DATE", "inactivationDate", "MULTIPLE", "8", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2040() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_2040_0(list);
    return new FileManDD.FileSchema("2040", "VIST ROSTER", "^ANRV(2040,", List.copyOf(list));
  }

  private static void addFields_2041_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VIST COORDINATOR", "vistCoordinator", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ROUTING SYMBOL OR PHONE", "routingSymbolOrPhone", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT REGIONAL OFFICE", "defaultRegionalOffice", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EMAIL AMIS REPORT TO", "emailAmisReportTo", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2041() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2041_0(list);
    return new FileManDD.FileSchema("2041", "VIST PARAMETERS", "^ANRV(2041,", List.copyOf(list));
  }

  private static void addFields_2041_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EYE DIAGNOSIS", "eyeDiagnosis", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2041_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2041_5_0(list);
    return new FileManDD.FileSchema("2041.5", "VIST EYE DIAGNOSIS", "^ANRV(2041.5,", List.copyOf(list));
  }

  private static void addFields_2041_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHECKLIST NAME", "checklistName", "STRING", "0", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2041_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2041_6_0(list);
    return new FileManDD.FileSchema("2041.6", "VIST CHECKLIST OPTIONS", "^ANRV(2041.6,", List.copyOf(list));
  }

  private static void addFields_2041_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2040", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUTO GRANT", "autoGrant", "POINTER", "0", "2", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BLIND REHAB. TRAINING", "blindRehabTraining", "POINTER", "0", "3", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CHAMPUS", "champus", "POINTER", "0", "4", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CHAMPVA", "champva", "POINTER", "0", "5", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLOTHING ALLOWANCE", "clothingAllowance", "POINTER", "0", "6", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "EDUCATION - VA", "educationVa", "POINTER", "0", "7", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "FEE BASIS", "feeBasis", "POINTER", "0", "8", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "HISA", "hisa", "POINTER", "0", "9", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "INSURANCE - SDVI", "insuranceSdvi", "POINTER", "0", "10", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INSURANCE - WAIVE PREMIUM", "insuranceWaivePremium", "POINTER", "0", "11", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "PROSTHETICS", "prosthetics", "POINTER", "0", "12", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "SAH - 801(a)", "sah801A", "POINTER", "0", "13", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SAH - 801(b)", "sah801B", "POINTER", "0", "14", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "VA VOCATIONAL REHABILITATION", "vaVocationalRehabilitation", "POINTER", "0", "15", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "VIST ANNUAL REVIEW", "vistAnnualReview", "POINTER", "0", "16", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "IDENTIFICATION CARD", "identificationCard", "POINTER", "0", "17", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "BLINDED VETERANS ASSOCIATION", "blindedVeteransAssociation", "POINTER", "0", "18", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "COMMISSARY AND EXCHANGE", "commissaryAndExchange", "POINTER", "0", "19", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "NATIONAL CONSUMER GROUPS", "nationalConsumerGroups", "POINTER", "0", "20", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "FREE POSTAGE", "freePostage", "POINTER", "0", "21", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "PHONE DIRECTORY ASSISTANCE", "phoneDirectoryAssistance", "POINTER", "0", "22", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "DOG GUIDE TRAINING", "dogGuideTraining", "POINTER", "0", "23", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "HADLEY SCHOOL FOR THE BLIND", "hadleySchoolForTheBlind", "POINTER", "0", "24", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "HANDICAP PARKING PLACARD", "handicapParkingPlacard", "POINTER", "1", "1", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "INCOME TAX DEDUCTION", "incomeTaxDeduction", "POINTER", "1", "2", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "NAT'L PARKS ADMISSION PERMIT", "natLParksAdmissionPermit", "POINTER", "1", "3", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "RADIO READING SERVICE", "radioReadingService", "POINTER", "1", "4", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "RECORDING FOR THE BLIND", "recordingForTheBlind", "POINTER", "1", "5", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "SOCIAL SECURITY", "socialSecurity", "POINTER", "1", "6", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "TALKING BOOKS", "talkingBooks", "POINTER", "1", "7", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "VOTING RIGHTS", "votingRights", "POINTER", "1", "8", "2041.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "LOCAL BENEFITS AND SERVICES", "localBenefitsAndServices", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2041_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_2041_7_0(list);
    return new FileManDD.FileSchema("2041.7", "VIST BENEFITS AND SERVICES CHECKLIST", "^ANRV(2041.7,", List.copyOf(list));
  }

  private static void addFields_2042_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2042() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2042_0(list);
    return new FileManDD.FileSchema("2042", "VIST REFERRAL FACILITY", "^ANRV(2042,", List.copyOf(list));
  }

  private static void addFields_2042_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2040", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REFERRAL DATE", "referralDate", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2042_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2042_5_0(list);
    return new FileManDD.FileSchema("2042.5", "VIST REFERRAL ROSTER", "^ANRV(2042.5,", List.copyOf(list));
  }

  private static void addFields_2043_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUIRES PATIENT NAME", "requiresPatientName", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "TEXT OF LETTER", "textOfLetter", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2043() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2043_0(list);
    return new FileManDD.FileSchema("2043", "VIST LETTER", "^ANRV(2043,", List.copyOf(list));
  }

  private static void addFields_2043_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2040", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLAIM", "claim", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2043_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2043_5_0(list);
    return new FileManDD.FileSchema("2043.5", "VARO CLAIMS", "^ANRV(2043.5,", List.copyOf(list));
  }

  private static void addFields_2044_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2044() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2044_0(list);
    return new FileManDD.FileSchema("2044", "VIST LOCAL BENEFITS AND SERVICES", "^ANRV(2044,", List.copyOf(list));
  }

  private static void addFields_2048_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE OF OUTCOME", "dateOfOutcome", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("I:Incomplete", "O:Other", "C:Complete"), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("R:PRE OUTCOME", "O:POST OUTCOME", "A:ANNUAL OUTCOME"), false));
    list.add(new FileManDD.FieldSpec("1", "SECTION", "section", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2048() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2048_0(list);
    return new FileManDD.FileSchema("2048", "ANRV PATIENT REVIEW", "^ANRV(2048,", List.copyOf(list));
  }

  private static void addFields_2048_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SECTION NUMBER", "sectionNumber", "NUMBER", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "EXE NAME", "exeName", "STRING", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2048_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2048_1_0(list);
    return new FileManDD.FileSchema("2048.1", "ANRV PATIENT REVIEW SECTIONS", "^ANRV(2048.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(2042) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "2042",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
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
      return new State(id, "ANRV", 521, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("anrv-521-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("anrv-521-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("anrv-521-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ANRV521Entity(EventSourcedEntityContext context) {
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

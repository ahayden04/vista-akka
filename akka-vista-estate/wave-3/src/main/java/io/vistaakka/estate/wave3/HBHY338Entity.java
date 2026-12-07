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
 *   Prefix: HBHY | Name: HBH PATCH 1 INITS | ^DIC(9.4) IEN: 338 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 93 total ^DD fields) | Primary File: #631 (^HBHC(631,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-hbhy-338")
public class HBHY338Entity extends EventSourcedEntity<HBHY338Entity.State, HBHY338Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("631:^HBHC(631,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "631";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 93;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("631", buildSchema_631());
    return Map.copyOf(map);
  }

  private static void addFields_631_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EVALUATION DATE", "evaluationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATE CODE", "stateCode", "POINTER", "0", "3", "631.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "COUNTY CODE", "countyCode", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ZIP CODE", "zipCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ELIGIBILITY @ EVALUATION", "eligibilityEvaluation", "SET_OF_CODES", "0", "6", "", List.of("01:Service Connected 50% or More  (01)", "02:Aid & Attendance or Housebound  (02)", "03:Service Connected Less Than 50%  (03)", "04:Non-Service Connected, Receiving VA Pension  (04)", "05:Other Non-Service Connected  (05)"), false));
    list.add(new FileManDD.FieldSpec("6", "BIRTH YEAR", "birthYear", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PERIOD OF SERVICE", "periodOfService", "POINTER", "0", "8", "631.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SEX", "sex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RACE", "race", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "RACECOMP", "racecomp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MARITAL STATUS @ EVALUATION", "maritalStatusEvaluation", "SET_OF_CODES", "0", "11", "", List.of("1:Married  (1)", "2:Widowed  (2)", "3:Separated  (3)", "4:Divorced  (4)", "5:Never Married  (5)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("11", "LIVING ARRANGEMENTS @ EVAL", "livingArrangementsEval", "SET_OF_CODES", "0", "12", "", List.of("1:Alone  (1)", "2:With Spouse  (2)", "3:With Relatives  (3)", "4:With Non-Relatives  (4)", "5:Group Quarters, Not Health Related  (5)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("12", "LAST AGENCY PROVIDING CARE", "lastAgencyProvidingCare", "SET_OF_CODES", "0", "13", "", List.of("1:VA Provided Care  (1)", "2:Non VA Care  (2)", "3:VA Fee Basis/Contract  (3)"), false));
    list.add(new FileManDD.FieldSpec("13", "TYPE OF LAST CARE AGENCY", "typeOfLastCareAgency", "SET_OF_CODES", "0", "14", "", List.of("1:General Hospital  (1)", "2:Specialty Hospital  (2)", "3:Nursing Home  (3)", "4:Residential Care Facility  (4)", "5:Hospice  (5)", "6:Community-Based Services  (6)", "7:Self/Family, No Regular Source  (7)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("14", "ADMIT/REJECT ACTION", "admitRejectAction", "SET_OF_CODES", "0", "15", "", List.of("1:Admit to HBHC  (1)", "2:Reject from HBHC  (2)"), false));
    list.add(new FileManDD.FieldSpec("15", "REJECT/WITHDRAW REASON", "rejectWithdrawReason", "POINTER", "0", "16", "631.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REJECT/WITHDRAW DISPOSITION", "rejectWithdrawDisposition", "SET_OF_CODES", "0", "17", "", List.of("1:Referred Back to Referral Source  (1)", "2:Disposition Made by HBHC  (2)"), false));
    list.add(new FileManDD.FieldSpec("17", "DATE", "date", "DATE_FM", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "PRIMARY DIAGNOSIS @ ADMISSION", "primaryDiagnosisAdmission", "POINTER", "0", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "VISION @ ADMISSION", "visionAdmission", "SET_OF_CODES", "0", "20", "", List.of("1:Normal or Minimal Loss  (1)", "2:Moderate Loss  (2)", "3:Severe Loss  (3)", "4:Total Blindness  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("20", "HEARING @ ADMISSION", "hearingAdmission", "SET_OF_CODES", "0", "21", "", List.of("1:Normal or Minimal Loss  (1)", "2:Moderate Loss  (2)", "3:Severe Loss  (3)", "4:Total Deafness  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("21", "EXPRESSIVE COMMUNICATION @ ADM", "expressiveCommunicationAdm", "POINTER", "0", "22", "631.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "RECEPTIVE COMMUNICATION @ ADM", "receptiveCommunicationAdm", "POINTER", "0", "23", "631.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "BATHING @ ADMISSION", "bathingAdmission", "SET_OF_CODES", "0", "24", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("24", "DRESSING @ ADMISSION", "dressingAdmission", "SET_OF_CODES", "0", "25", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("25", "TOILET USAGE @ ADMISSION", "toiletUsageAdmission", "SET_OF_CODES", "0", "26", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("26", "TRANSFERRING @ ADMISSION", "transferringAdmission", "SET_OF_CODES", "0", "27", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("27", "EATING @ ADMISSION", "eatingAdmission", "SET_OF_CODES", "0", "28", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("28", "WALKING @ ADMISSION", "walkingAdmission", "SET_OF_CODES", "0", "29", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("29", "BOWEL CONTINENCE @ ADMISSION", "bowelContinenceAdmission", "SET_OF_CODES", "0", "30", "", List.of("1:Continent or Ostomy/Catheter Self Care  (1)", "2:Incontinent Occasionally  (2)", "3:Incontinent or Ostomy/Catheter Not Self Care  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("30", "BLADDER CONTINENCE @ ADMISSION", "bladderContinenceAdmission", "SET_OF_CODES", "0", "31", "", List.of("1:Continent or Ostomy/Catheter Self Care  (1)", "2:Incontinent Occasionally  (2)", "3:Incontinent or Ostomy/Catheter Not Self Care  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("31", "MOBILITY @ ADMISSION", "mobilityAdmission", "SET_OF_CODES", "0", "32", "", List.of("1:Goes Outdoors Without Help  (1)", "2:Goes Outdoors With Help  (2)", "3:Confined Indoors, Not Bed Disabled  (3)", "4:Bed Disabled  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("32", "ADAPTIVE TASKS @ ADMISSION", "adaptiveTasksAdmission", "SET_OF_CODES", "0", "33", "", List.of("1:No Help  (1)", "2:Requires Help  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("33", "BEHAVIOR PROBLEMS @ ADMISSION", "behaviorProblemsAdmission", "SET_OF_CODES", "0", "34", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("34", "DISORIENTATION @ ADMISSION", "disorientationAdmission", "SET_OF_CODES", "0", "35", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("35", "MOOD DISTURBANCE @ ADMISSION", "moodDisturbanceAdmission", "SET_OF_CODES", "0", "36", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("36", "CAREGIVER LIMITATIONS @ ADM", "caregiverLimitationsAdm", "SET_OF_CODES", "0", "37", "", List.of("1:Minimal or None  (1)", "2:Moderate  (2)", "3:Moderately Severe  (3)", "4:No Caregiver  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("37", "PERSON COMPLETING EVL/ADM FORM", "personCompletingEvlAdmForm", "POINTER", "0", "38", "631.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "DATE EVAL/ADM FORM COMPLETED", "dateEvalAdmFormCompleted", "DATE_FM", "0", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ELIGIBILITY @ DISCHARGE", "eligibilityDischarge", "SET_OF_CODES", "0", "41", "", List.of("01:Service Connected 50% or More  (01)", "02:Aid & Attendance or Housebound  (02)", "03:Service Connected Less Than 50%  (03)", "04:Non-Service Connected, Receiving VA Pension  (04)", "05:Other Non-Service Connected  (05)"), false));
    list.add(new FileManDD.FieldSpec("41", "MARITAL STATUS @ DISCHARGE", "maritalStatusDischarge", "SET_OF_CODES", "0", "42", "", List.of("1:Married  (1)", "2:Widowed  (2)", "3:Separated  (3)", "4:Divorced  (4)", "5:Never Married  (5)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("42", "LIVING ARRANGEMENTS @ D/C", "livingArrangementsDC", "SET_OF_CODES", "0", "43", "", List.of("1:Alone  (1)", "2:With Spouse  (2)", "3:With Relatives  (3)", "4:With Non-Relatives  (4)", "5:Group Quarters, Not Health Related  (5)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("43", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "0", "44", "", List.of("1:Transferred to Other Provider  (1)", "2:Anticipated Institutionalization  (2)", "3:Family or Self Care/No Regular Source  (3)", "4:Died on HBHC  (4)", "5:Moved Away/Lost to Contact  (5)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("44", "TRANSFER DESTINATION", "transferDestination", "SET_OF_CODES", "0", "45", "", List.of("1:VA Provided Care  (1)", "2:Non VA Care  (2)", "3:VA Fee Basis/Contract  (3)"), false));
    list.add(new FileManDD.FieldSpec("45", "TYPE OF DESTINATION AGENCY", "typeOfDestinationAgency", "SET_OF_CODES", "0", "46", "", List.of("1:General Hospital  (1)", "2:Specialty Hospital  (2)", "3:Nursing Home  (3)", "4:Residential Care Facility/Domicillary  (4)", "5:Hospice  (5)", "6:Community-Based Services  (6)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("46", "PRIMARY DIAGNOSIS @ DISCHARGE", "primaryDiagnosisDischarge", "POINTER", "0", "47", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "VISION @ DISCHARGE", "visionDischarge", "SET_OF_CODES", "0", "48", "", List.of("1:Normal or Minimal Loss  (1)", "2:Moderate Loss  (2)", "3:Severe Loss  (3)", "4:Total Blindness  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("48", "HEARING @ DISCHARGE", "hearingDischarge", "SET_OF_CODES", "0", "49", "", List.of("1:Normal or Minimal Loss  (1)", "2:Moderate Loss  (2)", "3:Severe Loss  (3)", "4:Total Deafness  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("49", "EXPRESSIVE COMMUNICATION @ D/C", "expressiveCommunicationDC", "POINTER", "0", "50", "631.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "RECEPTIVE COMMUNICATION @ D/C", "receptiveCommunicationDC", "POINTER", "0", "51", "631.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "BATHING @ DISCHARGE", "bathingDischarge", "SET_OF_CODES", "0", "52", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("52", "DRESSING @ DISCHARGE", "dressingDischarge", "SET_OF_CODES", "0", "53", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("53", "TOILET USAGE @ DISCHARGE", "toiletUsageDischarge", "SET_OF_CODES", "0", "54", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("54", "TRANSFERRING @ DISCHARGE", "transferringDischarge", "SET_OF_CODES", "0", "55", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("55", "EATING @ DISCHARGE", "eatingDischarge", "SET_OF_CODES", "1", "1", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("56", "WALKING @ DISCHARGE", "walkingDischarge", "SET_OF_CODES", "1", "2", "", List.of("1:No Help  (1)", "2:Receives Help  (2)", "3:Not Done or Done Without Patient Participation  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("57", "BOWEL CONTINENCE @ DISCHARGE", "bowelContinenceDischarge", "SET_OF_CODES", "1", "3", "", List.of("1:Continent or Ostomy/Catheter Self Care  (1)", "2:Incontinent Occasionally  (2)", "3:Incontinent or Ostomy/Catheter Not Self Care  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("58", "BLADDER CONTINENCE @ DISCHARGE", "bladderContinenceDischarge", "SET_OF_CODES", "1", "4", "", List.of("1:Continent or Ostomy/Catheter Self Care  (1)", "2:Incontinent Occasionally  (2)", "3:Incontinent or Ostomy/Catheter Not Self Care  (3)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("59", "MOBILITY @ DISCHARGE", "mobilityDischarge", "SET_OF_CODES", "1", "5", "", List.of("1:Goes Outdoors Without Help  (1)", "2:Goes Outdoors With Help  (2)", "3:Confined Indoors, Not Bed Disabled  (3)", "4:Bed Disabled  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("60", "ADAPTIVE TASKS @ DISCHARGE", "adaptiveTasksDischarge", "SET_OF_CODES", "1", "6", "", List.of("1:No Help  (1)", "2:Requires Help  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("61", "BEHAVIOR PROBLEMS @ DISCHARGE", "behaviorProblemsDischarge", "SET_OF_CODES", "1", "7", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("62", "DISORIENTATION @ DISCHARGE", "disorientationDischarge", "SET_OF_CODES", "1", "8", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("63", "MOOD DISTURBANCE @ DISCHARGE", "moodDisturbanceDischarge", "SET_OF_CODES", "1", "9", "", List.of("1:Does Not Exhibit This Characteristic  (1)", "2:Exhibits This Characteristic  (2)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("64", "CAREGIVER LIMITATIONS @ D/C", "caregiverLimitationsDC", "SET_OF_CODES", "1", "10", "", List.of("1:Minimal or None  (1)", "2:Moderate  (2)", "3:Moderately Severe  (3)", "4:No Caregiver  (4)", "9:Not Determined  (9)"), false));
    list.add(new FileManDD.FieldSpec("65", "PERSON COMPLETING D/C FORM", "personCompletingDCForm", "POINTER", "1", "11", "631.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "DATE DISCHARGE FORM COMPLETED", "dateDischargeFormCompleted", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CASE MANAGER", "caseManager", "POINTER", "1", "13", "631.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "SECONDARY DIAGNOSES @ ADM", "secondaryDiagnosesAdm", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "CAUSE OF DEATH", "causeOfDeath", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SECONDARY DIAGNOSES @ D/C", "secondaryDiagnosesDC", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "FORM 3 TRANSMIT STATUS", "form3TransmitStatus", "SET_OF_CODES", "1", "17", "", List.of("F:Record in Transmit File", "N:Record Needs Transmitting", "T:Record Transmitted", "O:Record Omitted, Pre-dates 10/1/96 PCE Usage"), false));
    list.add(new FileManDD.FieldSpec("72", "FORM 5 TRANSMIT STATUS", "form5TransmitStatus", "SET_OF_CODES", "1", "18", "", List.of("F:Record in Transmit File", "N:Record Needs Transmitting", "T:Record Transmitted", "O:Record Omitted, Pre-dates 10/1/96 PCE Usage"), false));
    list.add(new FileManDD.FieldSpec("73", "FORM 3 FILED IN HBHC(634) DATE", "form3FiledInHbhc634Date", "DATE_FM", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "FORM 3 BATCH INITIAL MM MSG #", "form3BatchInitialMmMsg", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "FORM 3 MAIL MESSAGE DATE", "form3MailMessageDate", "DATE_FM", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "FORM 5 FILED IN HBHC(634) DATE", "form5FiledInHbhc634Date", "DATE_FM", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "FORM 5 BATCH INITIAL MM MSG #", "form5BatchInitialMmMsg", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "FORM 5 MAIL MESSAGE DATE", "form5MailMessageDate", "DATE_FM", "1", "24", "", List.of(), false));
  }

  private static void addFields_631_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79", "FORM 3 TRANSMIT FLAG EDIT DATE", "form3TransmitFlagEditDate", "DATE_FM", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "FORM 3 TRANSMIT FLAG EDIT DUZ", "form3TransmitFlagEditDuz", "POINTER", "1", "26", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "FORM 5 TRANSMIT FLAG EDIT DATE", "form5TransmitFlagEditDate", "DATE_FM", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "FORM 5 TRANSMIT FLAG EDIT DUZ", "form5TransmitFlagEditDuz", "POINTER", "1", "28", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "FORM 3 RE-TRANS BATCH MM MSG #", "form3ReTransBatchMmMsg", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "FORM 3 RE-TRANSMIT DATE", "form3ReTransmitDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "FORM 5 RE-TRANS BATCH MM MSG #", "form5ReTransBatchMmMsg", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "FORM 5 RE-TRANSMIT DATE", "form5ReTransmitDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "REFERRED WHILE INPATIENT", "referredWhileInpatient", "SET_OF_CODES", "1", "29", "", List.of("1:Yes", "2:No"), false));
    list.add(new FileManDD.FieldSpec("88", "MEDICAL FOSTER HOME PATIENT", "medicalFosterHomePatient", "SET_OF_CODES", "3", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("89", "MEDICAL FOSTER HOME NAME", "medicalFosterHomeName", "POINTER", "3", "2", "633.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "RATE PAID", "ratePaid", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PARENT SITE", "parentSite", "POINTER", "5", "1", "40.8", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_631() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(93);
    addFields_631_0(list);
    addFields_631_1(list);
    return new FileManDD.FileSchema("631", "HBHC PATIENT", "^HBHC(631,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(631) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String evaluationDate,
      String stateCode,
      Double countyCode,
      String zipCode,
      String eligibilityEvaluation,
      String periodOfService,
      String maritalStatusEvaluation,
      String livingArrangementsEval,
      String lastAgencyProvidingCare,
      String typeOfLastCareAgency,
      String admitRejectAction,
      String rejectWithdrawReason,
      String rejectWithdrawDisposition,
      String date,
      String primaryDiagnosisAdmission,
      String visionAdmission,
      String hearingAdmission,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "631",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "21"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (evaluationDate != null && !evaluationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, evaluationDate);
      if (stateCode != null && !stateCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, stateCode);
      if (countyCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(countyCode));
      if (zipCode != null && !zipCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, zipCode);
      if (eligibilityEvaluation != null && !eligibilityEvaluation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, eligibilityEvaluation);
      if (periodOfService != null && !periodOfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, periodOfService);
      if (maritalStatusEvaluation != null && !maritalStatusEvaluation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, maritalStatusEvaluation);
      if (livingArrangementsEval != null && !livingArrangementsEval.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, livingArrangementsEval);
      if (lastAgencyProvidingCare != null && !lastAgencyProvidingCare.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, lastAgencyProvidingCare);
      if (typeOfLastCareAgency != null && !typeOfLastCareAgency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, typeOfLastCareAgency);
      if (admitRejectAction != null && !admitRejectAction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, admitRejectAction);
      if (rejectWithdrawReason != null && !rejectWithdrawReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, rejectWithdrawReason);
      if (rejectWithdrawDisposition != null && !rejectWithdrawDisposition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, rejectWithdrawDisposition);
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, date);
      if (primaryDiagnosisAdmission != null && !primaryDiagnosisAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, primaryDiagnosisAdmission);
      if (visionAdmission != null && !visionAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, visionAdmission);
      if (hearingAdmission != null && !hearingAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(21, hearingAdmission);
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
      return new State(id, "HBHY", 338, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("hbhy-338-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("hbhy-338-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("hbhy-338-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public HBHY338Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: IBQL | Name: UTILIZATION MGMT ROLLUP LOCAL | ^DIC(9.4) IEN: 456 | Wave: 3
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 105 total ^DD fields) | Primary File: #356 (^IBT(356,)
 *   Mapped RPCs: 0 | MUMPS Routines: 37
 */
@Component(id = "vista-ibql-456")
public class IBQL456Entity extends EventSourcedEntity<IBQL456Entity.State, IBQL456Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("356:^IBT(356,", "356.1:^IBT(356.1,", "538:^IBQ(538,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "356";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 105;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("356", buildSchema_356());
    map.put("356.1", buildSchema_356_1());
    map.put("538", buildSchema_538());
    return Map.copyOf(map);
  }

  private static void addFields_356_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY ID", "entryId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VISIT", "visit", "POINTER", "0", "3", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "4", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ADMISSION", "admission", "POINTER", "0", "5", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EPISODE DATE", "episodeDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADMISSION TYPE", "admissionType", "SET_OF_CODES", "0", "7", "", List.of("1:SCHEDULED", "2:URGENT", "3:EMERGENT", "4:UNSCHEDULED", "5:COURT ORDERED"), false));
    list.add(new FileManDD.FieldSpec(".08", "PRESCRIPTION", "prescription", "POINTER", "0", "8", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROSTHETIC ITEM", "prostheticItem", "POINTER", "0", "9", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "REFILL DATE", "refillDate", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INITIAL BILL NUMBER", "initialBillNumber", "POINTER", "0", "11", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "OTHER TYPE OF BILL", "otherTypeOfBill", "SET_OF_CODES", "0", "12", "", List.of("1:TORT FEASOR", "2:FEDERAL OWCP", "3:WORKMAN'S COMP", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".14", "SECOND OPINION REQUIRED", "secondOpinionRequired", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "SECOND OPINION OBTAINED", "secondOpinionObtained", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "EARLIEST AUTO BILL DATE", "earliestAutoBillDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "EVENT TYPE", "eventType", "POINTER", "0", "18", "356.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "REASON NOT BILLABLE", "reasonNotBillable", "POINTER", "0", "19", "356.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "20", "", List.of("0:INACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".21", "ESTIMATED INS. PAYMENT (PRI)", "estimatedInsPaymentPri", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "ESTIMATED INS. PAYMENT (SEC)", "estimatedInsPaymentSec", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ESTIMATED INS. PAYMENT (TER)", "estimatedInsPaymentTer", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "TRACKED AS INSURANCE CLAIM?", "trackedAsInsuranceClaim", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "TRACKED AS RANDOM SAMPLE?", "trackedAsRandomSample", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "TRACKED AS SPECIAL CONDITION", "trackedAsSpecialCondition", "SET_OF_CODES", "0", "26", "", List.of("1:TURP", "2:COPD", "3:CVD", "0:NONE"), false));
    list.add(new FileManDD.FieldSpec(".27", "TRACKED AS A LOCAL ADDITION?", "trackedAsALocalAddition", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".28", "ESTIMATED MT CHARGES", "estimatedMtCharges", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "ESTIMATED TOTAL CHARGES", "estimatedTotalCharges", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "ADMITTING REASON (ICD)", "admittingReasonIcd", "POINTER", "0", "30", "356.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "SPECIAL CONSENT ROI", "specialConsentRoi", "SET_OF_CODES", "0", "31", "", List.of("1:NOT REQUIRED", "2:OBTAINED", "3:REQUIRED", "4:REFUSED"), false));
    list.add(new FileManDD.FieldSpec(".32", "SCHEDULED ADMISSION", "scheduledAdmission", "POINTER", "0", "32", "41.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "HOSPITAL REVIEWS ASSIGNED TO", "hospitalReviewsAssignedTo", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "INS. REVIEWS ASSIGNED TO", "insReviewsAssignedTo", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "FOLLOW-UP TYPE", "followUpType", "SET_OF_CODES", "1", "7", "", List.of("1:NONE", "2:ADMISSION NOTIFICATION", "3:ADMISSION AND DISCHARGE NOTIFICATION", "4:PRE-CERTIFICATION", "5:PRE-CERT AND CONT. STAY", "6:PRE-CERT AND DISCH.", "7:PRE-CERT, CONT. STAY AND DISCH."), false));
    list.add(new FileManDD.FieldSpec("1.08", "*ADDITIONAL COMMENT", "additionalComment", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ECME NUMBER", "ecmeNumber", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "ECME REJECT", "ecmeReject", "SET_OF_CODES", "1", "11", "", List.of("0:NO", "1:REJECTED", "2:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("2.01", "NON BILLABLE CODER", "nonBillableCoder", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "LAST REVIEWED BY", "lastReviewedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "BILLABLE CODER", "billableCoder", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "CODE VALID BILLABLE DATE", "codeValidBillableDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "CODE VALID NON BILLABLE DATE", "codeValidNonBillableDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BILLABLE FINDINGS TYPE", "billableFindingsType", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADDITIONAL COMMENTS", "additionalComments", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_356_0(list);
    return new FileManDD.FileSchema("356", "CLAIMS TRACKING", "^IBT(356,", List.copyOf(list));
  }

  private static void addFields_356_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACKING ID", "trackingId", "POINTER", "0", "2", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DAY FOR REVIEW", "dayForReview", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SEVERITY OF ILLNESS", "severityOfIllness", "POINTER", "0", "4", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INTENSITY OF SERVICE", "intensityOfService", "POINTER", "0", "5", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CRITERIA MET IN 24 HOURS", "criteriaMetIn24Hours", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "SPECIALTY FOR REVIEW", "specialtyForReview", "POINTER", "0", "7", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SPECIALIZED UNIT SI", "specializedUnitSi", "POINTER", "0", "8", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SPECIALIZED UNIT IS", "specializedUnitIs", "POINTER", "0", "9", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROVIDER INTERVIEWED?", "providerInterviewed", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "ADMISSION DECISION INFLUENCED", "admissionDecisionInfluenced", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "D/C SCREENS MET", "dCScreensMet", "POINTER", "0", "12", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPECIAL CARE D/C SCREENS MET", "specialCareDCScreensMet", "POINTER", "0", "13", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SI/IS APPLY ALL DAYS", "siIsApplyAllDays", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "ACTIVE", "active", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "NEXT REVIEW DATE", "nextReviewDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "21", "", List.of("0:INACTIVE", "1:ENTERED", "2:PENDING", "10:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".22", "TYPE OF REVIEW", "typeOfReview", "POINTER", "0", "22", "356.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "REVIEW METHODOLOGY", "reviewMethodology", "SET_OF_CODES", "0", "23", "", List.of("1:INTERQUAL", "2:MILLIMAN & ROBERTSON", "999:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".24", "REVIEW COPIED FROM", "reviewCopiedFrom", "POINTER", "0", "24", "356.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "LAST EDIT ON", "lastEditOn", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE COMPLETED", "dateCompleted", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "COMPLETED BY", "completedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "ADD NEXT REVIEW", "addNextReview", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.14", "NEXT REVIEW EXACTLY THE SAME", "nextReviewExactlyTheSame", "SET_OF_CODES", "1", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.15", "ADDITIONAL REVIEWS REQUIRED", "additionalReviewsRequired", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.17", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "UTILIZATION REVIEW COMMENTS", "utilizationReviewComments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REASON FOR NON-ACUTE ADMISSION", "reasonForNonAcuteAdmission", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REASON FOR NON-ACUTE DAYS", "reasonForNonAcuteDays", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PATIENT", "patient", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_356_1_0(list);
    return new FileManDD.FileSchema("356.1", "HOSPITAL REVIEW", "^IBT(356.1,", List.copyOf(list));
  }

  private static void addFields_538_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY ID", "entryId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SITE", "site", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SSN", "ssn", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ENROLLEMENT CODE", "enrollementCode", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ADMITTING PHYSICIAN CODE", "admittingPhysicianCode", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ATTENDING PHYSICIAN CODE", "attendingPhysicianCode", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RESIDENT PHYSICIAN CODE", "residentPhysicianCode", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACUTE CARE ADMISSION DATE", "acuteCareAdmissionDate", "DATE_FM", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "WARD", "ward", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "TREATING SPECIALTY", "treatingSpecialty", "STRING", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ACUTE ADMISSION (Y/N)?", "acuteAdmissionYN", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1.01", "SEVERITY OF ILLNESS", "severityOfIllness", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "INTENSITY OF SERVICE", "intensityOfService", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "REASON FOR NON-ACUTE ADMISSION", "reasonForNonAcuteAdmission", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "PROVIDER INTERVIEWED (Y/N)?", "providerInterviewedYN", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1.05", "ADMISSION INFLUENCED (Y/N)?", "admissionInfluencedYN", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1.06", "LOCAL, NATIONAL, OR BOTH", "localNationalOrBoth", "SET_OF_CODES", "1", "6", "", List.of("L:LOCAL", "N:NATIONAL", "B:BOTH"), true));
    list.add(new FileManDD.FieldSpec("1.07", "SERVICE", "service", "SET_OF_CODES", "1", "7", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "RE:RESPITE CARE"), true));
    list.add(new FileManDD.FieldSpec("1.08", "ROLLUP DATE", "rollupDate", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ARCHIVED?", "archived", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "DAY", "day", "MULTIPLE", "13", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_538() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_538_0(list);
    return new FileManDD.FileSchema("538", "UTILIZATION MANAGEMENT ROLLUP", "^IBQ(538,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(356) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double entryId,
      String patient,
      String visit,
      String outpatientEncounter,
      String admission,
      String episodeDate,
      String admissionType,
      String prescription,
      String prostheticItem,
      Double refillDate,
      String initialBillNumber,
      String otherTypeOfBill,
      String secondOpinionRequired,
      String secondOpinionObtained,
      String earliestAutoBillDate,
      String eventType,
      String reasonNotBillable,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "356",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (entryId != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(entryId));
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (visit != null && !visit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, visit);
      if (outpatientEncounter != null && !outpatientEncounter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, outpatientEncounter);
      if (admission != null && !admission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, admission);
      if (episodeDate != null && !episodeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, episodeDate);
      if (admissionType != null && !admissionType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, admissionType);
      if (prescription != null && !prescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, prescription);
      if (prostheticItem != null && !prostheticItem.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, prostheticItem);
      if (refillDate != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(refillDate));
      if (initialBillNumber != null && !initialBillNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, initialBillNumber);
      if (otherTypeOfBill != null && !otherTypeOfBill.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, otherTypeOfBill);
      if (secondOpinionRequired != null && !secondOpinionRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, secondOpinionRequired);
      if (secondOpinionObtained != null && !secondOpinionObtained.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, secondOpinionObtained);
      if (earliestAutoBillDate != null && !earliestAutoBillDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, earliestAutoBillDate);
      if (eventType != null && !eventType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, eventType);
      if (reasonNotBillable != null && !reasonNotBillable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, reasonNotBillable);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, inactive);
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
      return new State(id, "IBQL", 456, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibql-456-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibql-456-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibql-456-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBQL456Entity(EventSourcedEntityContext context) {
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

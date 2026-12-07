package io.vistaakka.estate.wave1;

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
 *   Prefix: RAAE | Name: RADIOLOGY PATCH 23 | ^DIC(9.4) IEN: 348 | Wave: 1
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 90 total ^DD fields) | Primary File: #75.1 (^RAO(75.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-raae-348")
public class RAAE348Entity extends EventSourcedEntity<RAAE348Entity.State, RAAE348Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("70:^RADPT(", "75.1:^RAO(75.1,", "79:^RA(79,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "75.1";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 90;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("70", buildSchema_70());
    map.put("75.1", buildSchema_75_1());
    map.put("79", buildSchema_79());
    return Map.copyOf(map);
  }

  private static void addFields_70_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".033", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "USUAL CATEGORY", "usualCategory", "SET_OF_CODES", "0", "4", "", List.of("O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "R:RESEARCH", "E:EMPLOYEE"), true));
    list.add(new FileManDD.FieldSpec(".06", "USER WHO ENTERED PATIENT", "userWhoEnteredPatient", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".361", "ELIGIBILITY CODE", "eligibilityCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REGISTERED EXAMS", "registeredExams", "MULTIPLE", "DT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OUTSIDE FILMS REGISTRY", "outsideFilmsRegistry", "MULTIPLE", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "IS PATIENT A VETERAN?", "isPatientAVeteran", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "IS PATIENT DIABETIC?", "isPatientDiabetic", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_70() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_70_0(list);
    return new FileManDD.FileSchema("70", "RAD/NUC MED PATIENT", "^RADPT(", List.copyOf(list));
  }

  private static void addFields_75_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "REASON FOR STUDY", "reasonForStudy", "STRING", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "2", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "3", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CATEGORY OF EXAM", "categoryOfExam", "SET_OF_CODES", "0", "4", "", List.of("I:INPATIENT", "O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "E:EMPLOYEE", "R:RESEARCH"), false));
    list.add(new FileManDD.FieldSpec("5", "REQUEST STATUS", "requestStatus", "SET_OF_CODES", "0", "5", "", List.of("1:DISCONTINUED", "2:COMPLETE", "3:HOLD", "5:PENDING", "6:ACTIVE", "8:SCHEDULED", "11:UNRELEASED", "13:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEST URGENCY", "requestUrgency", "SET_OF_CODES", "0", "6", "", List.of("1:STAT", "2:URGENT", "9:ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("7", "ORDER", "order", "POINTER", "0", "7", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "APPROVING RAD/NUC MED PHYS", "approvingRadNucMedPhys", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CONTRACT/SHARING SOURCE", "contractSharingSource", "POINTER", "0", "9", "34", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "RESEARCH SOURCE", "researchSource", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REASON", "reason", "POINTER", "0", "10", "75.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ORIGINAL REQUEST CHANGED", "originalRequestChanged", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PRE-OP SCHEDULED DATE/TIME", "preOpScheduledDateTime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PREGNANT", "pregnant", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "n:NO", "u:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec("14", "REQUESTING PHYSICIAN", "requestingPhysician", "POINTER", "0", "14", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "USER ENTERING REQUEST", "userEnteringRequest", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REQUEST ENTERED DATE/TIME", "requestEnteredDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PAST VISIT DATE/TIME", "pastVisitDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LAST ACTIVITY DATE/TIME", "lastActivityDateTime", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MODE OF TRANSPORT", "modeOfTransport", "SET_OF_CODES", "0", "19", "", List.of("a:AMBULATORY", "p:PORTABLE", "s:STRETCHER", "w:WHEEL CHAIR"), false));
    list.add(new FileManDD.FieldSpec("20", "IMAGING LOCATION", "imagingLocation", "POINTER", "0", "20", "79.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE DESIRED (Not guaranteed)", "dateDesiredNotGuaranteed", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REQUESTING LOCATION", "requestingLocation", "POINTER", "0", "22", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCHEDULED DATE (TIME optional)", "scheduledDateTimeOptional", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ISOLATION PROCEDURES", "isolationProcedures", "SET_OF_CODES", "0", "24", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "HOLD DESCRIPTION", "holdDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "NATURE OF (NEW) ORDER ACTIVITY", "natureOfNewOrderActivity", "SET_OF_CODES", "0", "26", "", List.of("w:WRITTEN", "v:VERBAL", "p:TELEPHONED", "s:SERVICE CORRECTION", "i:POLICY", "e:PHYSICIAN ENTERED"), false));
    list.add(new FileManDD.FieldSpec("27", "CANCEL DESCRIPTION", "cancelDescription", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "REQUEST STATUS TIMES", "requestStatusTimes", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "0", "28", "375", List.of(), true));
    list.add(new FileManDD.FieldSpec("91", "PRIMARY ORDERING ICD DIAGNOSIS", "primaryOrderingIcdDiagnosis", "POINTER", "BA", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "PRIMARY DX RELATED TO SC", "primaryDxRelatedToSc", "SET_OF_CODES", "BA", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("93", "PRIMARY DX RELATED TO AO", "primaryDxRelatedToAo", "SET_OF_CODES", "BA", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("94", "PRIMARY DX RELATED TO IR", "primaryDxRelatedToIr", "SET_OF_CODES", "BA", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("95", "PRIMARY DX RELATED TO SWAC", "primaryDxRelatedToSwac", "SET_OF_CODES", "BA", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("96", "PRIMARY DX RELATED TO MST", "primaryDxRelatedToMst", "SET_OF_CODES", "BA", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("97", "PRIMARY DX RELATED TO HNC", "primaryDxRelatedToHnc", "SET_OF_CODES", "BA", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("98", "SECONDARY ORDERING ICD DIAG.", "secondaryOrderingIcdDiag", "MULTIPLE", "BAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "PRIMARY DX RELATED TO CV", "primaryDxRelatedToCv", "SET_OF_CODES", "BA", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "PRIMARY DX RELATED TO SHAD", "primaryDxRelatedToShad", "SET_OF_CODES", "BA", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("125", "PROCEDURE MODIFIERS", "procedureModifiers", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "REFERRED TO COMMUNITY CARE?", "referredToCommunityCare", "SET_OF_CODES", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "COMMUNITY CARE CONSULT ID", "communityCareConsultId", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "COMMUNITY CARE REFERRAL DATE", "communityCareReferralDate", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "CLINICAL HISTORY FOR EXAM", "clinicalHistoryForExam", "WORD_PROCESSING", "H", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_75_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(46);
    addFields_75_1_0(list);
    return new FileManDD.FileSchema("75.1", "RAD/NUC MED ORDERS", "^RAO(75.1,", List.copyOf(list));
  }

  private static void addFields_79_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "TRACK EXAM STATUS CHANGES", "trackExamStatusChanges", "SET_OF_CODES", ".1", "10", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".111", "ASK EXAM STATUS TIME", "askExamStatusTime", "SET_OF_CODES", ".1", "11", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".112", "ALLOW STANDARD REPORTS", "allowStandardReports", "SET_OF_CODES", ".1", "12", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".113", "ALLOW BATCHING OF REPORTS", "allowBatchingOfReports", "SET_OF_CODES", ".1", "13", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".114", "ALLOW COPYING OF REPORTS", "allowCopyingOfReports", "SET_OF_CODES", ".1", "14", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".116", "IMPRESSION REQUIRED ON REPORTS", "impressionRequiredOnReports", "SET_OF_CODES", ".1", "16", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".117", "ASK 'REQUESTED DATE'", "askRequestedDate", "SET_OF_CODES", ".1", "17", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".118", "ALLOW VERIFYING BY RESIDENTS", "allowVerifyingByResidents", "SET_OF_CODES", ".1", "18", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".119", "TRACK REQUEST STATUS CHANGES", "trackRequestStatusChanges", "SET_OF_CODES", ".1", "19", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "PRINT FLASH CARD FOR EACH EXAM", "printFlashCardForEachExam", "SET_OF_CODES", ".1", "2", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".121", "ASK 'IMAGING LOCATION'", "askImagingLocation", "SET_OF_CODES", ".1", "21", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".122", "ALLOW RPTS ON CANCELLED CASES?", "allowRptsOnCancelledCases", "SET_OF_CODES", ".1", "22", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".124", "TIME LIMIT FOR FUTURE EXAMS", "timeLimitForFutureExams", "NUMBER", ".1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "WARNING ON RPTS NOT YET VERIF?", "warningOnRptsNotYetVerif", "SET_OF_CODES", ".1", "25", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".126", "AUTO E-MAIL TO REQ. PHYS?", "autoEMailToReqPhys", "SET_OF_CODES", ".1", "26", "", List.of("1:yes"), false));
    list.add(new FileManDD.FieldSpec(".127", "ALLOW E-SIG ON COTS HL7 RPTS", "allowESigOnCotsHl7Rpts", "SET_OF_CODES", ".1", "27", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".128", "INTERPRETING STAFF REQ'D?", "interpretingStaffReqD", "SET_OF_CODES", ".1", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".129", "HL7 RECEIVING APPLICATIONS", "hl7ReceivingApplications", "MULTIPLE", "HL7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "USE SITE ACCESSION NUMBER?", "useSiteAccessionNumber", "SET_OF_CODES", ".1", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO USER CODE FILING", "autoUserCodeFiling", "SET_OF_CODES", ".1", "6", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".17", "DETAILED PROCEDURE REQUIRED", "detailedProcedureRequired", "SET_OF_CODES", ".1", "7", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".18", "PRINT JACKET LBLS W/EACH VISIT", "printJacketLblsWEachVisit", "SET_OF_CODES", ".1", "8", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".19", "ASK 'CAMERA/EQUIP/RM'", "askCameraEquipRm", "SET_OF_CODES", ".1", "9", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("25", "CONTRAST REACTION MESSAGE", "contrastReactionMessage", "STRING", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "IMAGING LOCATIONS", "imagingLocations", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "CLINICAL HISTORY MESSAGE", "clinicalHistoryMessage", "STRING", "HIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RESOURCE DEVICE", "resourceDevice", "POINTER", "RDEV", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "RPHARM DOSE WARNING MESSAGE", "rpharmDoseWarningMessage", "WORD_PROCESSING", "RWARN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "USER PREFERS LONG DISPLAY", "userPrefersLongDisplay", "MULTIPLE", "LDIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "PERF INDIC SMTP E-MAIL ADDRESS", "perfIndicSmtpEMailAddress", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FACILITY PHONE NUMBER", "facilityPhoneNumber", "STRING", "PHO", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_79() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_79_0(list);
    return new FileManDD.FileSchema("79", "RAD/NUC MED DIVISION", "^RA(79,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(75.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String procedure,
      String typeOfImaging,
      String categoryOfExam,
      String requestStatus,
      String requestUrgency,
      String order,
      String approvingRadNucMedPhys,
      String contractSharingSource,
      String reason,
      String originalRequestChanged,
      String preOpScheduledDateTime,
      String pregnant,
      String requestingPhysician,
      String userEnteringRequest,
      String requestEnteredDateTime,
      String pastVisitDateTime,
      String lastActivityDateTime,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "75.1",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (procedure != null && !procedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, procedure);
      if (typeOfImaging != null && !typeOfImaging.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, typeOfImaging);
      if (categoryOfExam != null && !categoryOfExam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, categoryOfExam);
      if (requestStatus != null && !requestStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, requestStatus);
      if (requestUrgency != null && !requestUrgency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, requestUrgency);
      if (order != null && !order.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, order);
      if (approvingRadNucMedPhys != null && !approvingRadNucMedPhys.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, approvingRadNucMedPhys);
      if (contractSharingSource != null && !contractSharingSource.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, contractSharingSource);
      if (reason != null && !reason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, reason);
      if (originalRequestChanged != null && !originalRequestChanged.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, originalRequestChanged);
      if (preOpScheduledDateTime != null && !preOpScheduledDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, preOpScheduledDateTime);
      if (pregnant != null && !pregnant.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, pregnant);
      if (requestingPhysician != null && !requestingPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, requestingPhysician);
      if (userEnteringRequest != null && !userEnteringRequest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, userEnteringRequest);
      if (requestEnteredDateTime != null && !requestEnteredDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, requestEnteredDateTime);
      if (pastVisitDateTime != null && !pastVisitDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, pastVisitDateTime);
      if (lastActivityDateTime != null && !lastActivityDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, lastActivityDateTime);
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
      return new State(id, "RAAE", 348, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("raae-348-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("raae-348-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("raae-348-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RAAE348Entity(EventSourcedEntityContext context) {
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

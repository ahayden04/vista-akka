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
 *   Prefix: DGJ | Name: INCOMPLETE RECORDS TRACKING | ^DIC(9.4) IEN: 554 | Wave: 2
 *   Owned FileMan Files: 8 (8 with live ^DD schemas, 320 total ^DD fields) | Primary File: #405 (^DGPM()
 *   Mapped RPCs: 0 | MUMPS Routines: 78
 */
@Component(id = "vista-dgj-554")
public class DGJ554Entity extends EventSourcedEntity<DGJ554Entity.State, DGJ554Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("393:^VAS(393,", "393.1:^DG(393.1,", "393.2:^DG(393.2,", "393.3:^VAS(393.3,", "393.41:^VAS(393.41,", "40.8:^DG(40.8,", "405:^DGPM(", "43:^DG(43,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "405";
  public static final int DD_FILES_TYPED = 8;
  public static final int DD_FIELDS_TYPED = 320;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("393", buildSchema_393());
    map.put("393.1", buildSchema_393_1());
    map.put("393.2", buildSchema_393_2());
    map.put("393.3", buildSchema_393_3());
    map.put("393.41", buildSchema_393_41());
    map.put("40.8", buildSchema_40_8());
    map.put("405", buildSchema_405());
    map.put("43", buildSchema_43());
    return Map.copyOf(map);
  }

  private static void addFields_393_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF DEFICIENCY", "typeOfDeficiency", "POINTER", "0", "2", "393.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT DATE", "eventDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ADMISSION", "admission", "POINTER", "0", "4", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LOCATION", "location", "POINTER", "0", "5", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DIVISION", "division", "POINTER", "0", "6", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "SPECIALTY", "specialty", "POINTER", "0", "7", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "SERVICE", "service", "POINTER", "0", "8", "393.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PRIMARY PHYSICIAN", "primaryPhysician", "POINTER", "0", "9", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "STATUS", "status", "POINTER", "0", "11", "393.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "PHYSICIAN RESPONSIBLE", "physicianResponsible", "POINTER", "0", "12", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "INPATIENT REPORT?", "inpatientReport", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".14", "PHYSICIAN FOR DEFICIENCY", "physicianForDeficiency", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "DATE DICTATED", "dateDictated", "DATE_FM", "DT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "DICTATED BY", "dictatedBy", "POINTER", "DT", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "DATE TRANSCRIBED", "dateTranscribed", "DATE_FM", "DT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "TRANSCRIBED BY", "transcribedBy", "POINTER", "DT", "4", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "DATE SIGNED", "dateSigned", "DATE_FM", "DT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "SIGNED BY", "signedBy", "POINTER", "DT", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "DATE REVIEWED", "dateReviewed", "DATE_FM", "DT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "REVIEWED BY", "reviewedBy", "POINTER", "DT", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "COMMENTS", "comments", "STRING", "MSG", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_393_0(list);
    return new FileManDD.FileSchema("393", "INCOMPLETE RECORDS", "^VAS(393,", List.copyOf(list));
  }

  private static void addFields_393_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_393_1_0(list);
    return new FileManDD.FileSchema("393.1", "MAS SERVICE", "^DG(393.1,", List.copyOf(list));
  }

  private static void addFields_393_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_393_2_0(list);
    return new FileManDD.FileSchema("393.2", "IRT STATUS", "^DG(393.2,", List.copyOf(list));
  }

  private static void addFields_393_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DAYS FOR DICTATION", "daysForDictation", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DAYS FOR SIGNATURE", "daysForSignature", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DAYS FOR REVIEW", "daysForReview", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CATEGORY", "category", "POINTER", "0", "6", "393.41", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TRACK DEFICIENCY", "trackDeficiency", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".08", "STANDARD DEFICIENCY?", "standardDeficiency", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "UNEDITABLE DEFICIENCY", "uneditableDeficiency", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_393_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_393_3_0(list);
    return new FileManDD.FileSchema("393.3", "IRT TYPE OF DEFICIENCY", "^VAS(393.3,", List.copyOf(list));
  }

  private static void addFields_393_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY ORDER", "displayOrder", "NUMBER", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_393_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_393_41_0(list);
    return new FileManDD.FileSchema("393.41", "TYPE OF CATEGORY", "^VAS(393.41,", List.copyOf(list));
  }

  private static void addFields_40_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUM", "num", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "INSTITUTION FILE POINTER", "institutionFilePointer", "POINTER", "0", "7", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PRINT WRISTBANDS", "printWristbands", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EMPLOYEE HEALTH COUNTS", "employeeHealthCounts", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OUTPATIENT ONLY", "outpatientOnly", "SET_OF_CODES", "0", "3", "", List.of("1:OUTPATIENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT 'AA'<96' ON G&L", "printAa96OnGL", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT 'AA' ON G&L", "printAaOnGL", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "NHCU/DOM/HOSP G&L", "nhcuDomHospGL", "SET_OF_CODES", "0", "6", "", List.of("0:COMBINED", "1:SEPARATE"), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT 1010 PRINTER", "default1010Printer", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DEFAULT DRUG PROFILE PRINTER", "defaultDrugProfilePrinter", "STRING", "DEV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT ROUTING SLIP PRINTER", "defaultRoutingSlipPrinter", "STRING", "DEV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "DIVISION PTF PRINTER", "divisionPtfPrinter", "STRING", "DEV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CENSUS DATE", "censusDate", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.01", "PRF ASSIGNMENT OWNERSHIP", "prfAssignmentOwnership", "SET_OF_CODES", "PRF", "1", "", List.of("1:ENABLED", "0:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("26.02", "PRF OWNERSHIP EDITED", "prfOwnershipEdited", "DATE_FM", "PRF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.03", "PRF OWNERSHIP EDITED BY", "prfOwnershipEditedBy", "POINTER", "PRF", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "ADDRESS LOCATION ON LETTERS", "addressLocationOnLetters", "SET_OF_CODES", "LTR", "1", "", List.of("1:BOTTOM", "0:TOP"), false));
    list.add(new FileManDD.FieldSpec("30.02", "OP LAB TEST START TIME", "opLabTestStartTime", "STRING", "LTR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "OP EKG START TIME", "opEkgStartTime", "STRING", "LTR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.04", "OP X-RAY START TIME", "opXRayStartTime", "STRING", "LTR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.01", "DISPLAY MEANS TEST REQUIRED", "displayMeansTestRequired", "SET_OF_CODES", "MT", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35.02", "MEANS TEST TEXT", "meansTestText", "STRING", "MT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.03", "DISPLAY MEANS TEST REQ IF GUI", "displayMeansTestReqIfGui", "SET_OF_CODES", "MT", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "OP VISIT DATE", "opVisitDate", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "TREATING SPECIALTY", "treatingSpecialty", "MULTIPLE", "TS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "TRACK INCOMPLETE SUMMARIES?", "trackIncompleteSummaries", "SET_OF_CODES", "DT", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.02", "DEFAULT PRIMARY PHYSICIAN", "defaultPrimaryPhysician", "SET_OF_CODES", "DT", "2", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.03", "ARE REPORTS REVIEWED?", "areReportsReviewed", "SET_OF_CODES", "DT", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.04", "DEFAULT REVIEWING PHYSICIAN", "defaultReviewingPhysician", "SET_OF_CODES", "DT", "4", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.05", "TRACK OUTPATIENT OP REPORTS?", "trackOutpatientOpReports", "SET_OF_CODES", "DT", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.06", "DAYS FOR DICTATION", "daysForDictation", "NUMBER", "DT", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.07", "DAYS FOR SIGNATURE", "daysForSignature", "NUMBER", "DT", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.08", "DAYS FOR REVIEW", "daysForReview", "NUMBER", "DT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.09", "INCOMPLETE SUMMARIES MESSAGE", "incompleteSummariesMessage", "STRING", "DT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "DEFAULT PHYS. FOR SIGNATURE", "defaultPhysForSignature", "SET_OF_CODES", "DT", "10", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.2", "STD. DEFIC. FOR SHORT FORMS?", "stdDeficForShortForms", "SET_OF_CODES", "DT", "11", "", List.of("1:YES", "0:N"), true));
    list.add(new FileManDD.FieldSpec("100.3", "DEFAULT MEDICAL RECORD TYPE", "defaultMedicalRecordType", "POINTER", "DT", "12", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("900.01", "RAI SUBSCRIPTION NUMBER", "raiSubscriptionNumber", "POINTER", "RAI", "1", "774", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_40_8_0(list);
    return new FileManDD.FileSchema("40.8", "MEDICAL CENTER DIVISION", "^DG(40.8,", List.copyOf(list));
  }

  private static void addFields_405_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION", "transaction", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "0", "4", "405.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TRANSFER FACILITY", "transferFacility", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WARD LOCATION", "wardLocation", "POINTER", "0", "6", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ROOM-BED", "roomBed", "POINTER", "0", "7", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRIMARY PHYSICIAN", "primaryPhysician", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FACILITY TREATING SPECIALTY", "facilityTreatingSpecialty", "POINTER", "0", "9", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DIAGNOSIS [SHORT]", "diagnosisShort", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "ADMITTED FOR SC CONDITION?", "admittedForScCondition", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "ADMITTING REGULATION", "admittingRegulation", "POINTER", "0", "12", "43.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ABSENCE RETURN DATE", "absenceReturnDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ADMISSION/CHECK-IN MOVEMENT", "admissionCheckInMovement", "POINTER", "0", "14", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "ASIH ADMISSION", "asihAdmission", "POINTER", "0", "15", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "PTF ENTRY", "ptfEntry", "POINTER", "0", "16", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DISCHARGE/CHECK-OUT MOVEMENT", "dischargeCheckOutMovement", "POINTER", "0", "17", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "MAS MOVEMENT TYPE", "masMovementType", "POINTER", "0", "18", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".19", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "19", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "0", "20", "8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".21", "ASIH TRANSFER", "asihTransfer", "POINTER", "0", "21", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".22", "ASIH SEQUENCE", "asihSequence", "NUMBER", "0", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "DMMS EPISODE NUMBER", "dmmsEpisodeNumber", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "RELATED PHYSICAL MOVEMENT", "relatedPhysicalMovement", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "SCHEDULED ADMISSION?", "scheduledAdmission", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "PTF PURGE STATUS", "ptfPurgeStatus", "SET_OF_CODES", "0", "26", "", List.of("1:PURGED", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".27", "VISIT FILE ENTRY", "visitFileEntry", "POINTER", "0", "27", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "REASON FOR LODGING", "reasonForLodging", "POINTER", "LD", "1", "406.41", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "LODGING COMMENTS", "lodgingComments", "STRING", "LD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "DISPOSITION", "disposition", "SET_OF_CODES", "LD", "3", "", List.of("a:ADMITTED", "d:DISMISSED"), true));
    list.add(new FileManDD.FieldSpec("40", "EXCLUDE FROM FACILITY DIR", "excludeFromFacilityDir", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FACILITY DIRECTORY EXCLUSION", "facilityDirectoryExclusion", "SET_OF_CODES", "DIR", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "FACILITY DIRECTORY TIME STAMP", "facilityDirectoryTimeStamp", "DATE_FM", "DIR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FACILITY DIRECTORY USER", "facilityDirectoryUser", "POINTER", "DIR", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SOURCE OF ADMISSION", "sourceOfAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PTF MOVEMENT NUMBER", "ptfMovementNumber", "NUMBER", "PTF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NEXT PTF MOVEMENT", "nextPtfMovement", "NUMBER", "PTF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ADMITTING CATEGORY", "admittingCategory", "POINTER", "PTF", "4", "35.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ELIGIBILITY", "eligibility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "IRT BACKGROUND JOB RUN", "irtBackgroundJobRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DIAGNOSIS", "diagnosis", "WORD_PROCESSING", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ENTERED BY", "enteredBy", "POINTER", "USR", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "ENTERED ON", "enteredOn", "DATE_FM", "USR", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "LAST EDITED BY", "lastEditedBy", "POINTER", "USR", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST EDITED ON", "lastEditedOn", "DATE_FM", "USR", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("200", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "LENGTH OF STAY", "lengthOfStay", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "PASS DAYS", "passDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "DAYS ABSENT", "daysAbsent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "ASIH DAYS", "asihDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ORIGINAL ADMISSION DATE", "originalAdmissionDate", "DATE_FM", "ORG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.01", "ODS AT ADMISSION", "odsAtAdmission", "SET_OF_CODES", "ODS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.02", "NON-VA FACILITY?", "nonVaFacility", "SET_OF_CODES", "ODS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.03", "AT VA EXPENSE?", "atVaExpense", "SET_OF_CODES", "ODS", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.04", "ODS ADMISSION ENTRY", "odsAdmissionEntry", "POINTER", "ODS", "4", "11500.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.05", "DISPLACED FOR ODS PATIENT?", "displacedForOdsPatient", "SET_OF_CODES", "ODS", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.06", "VA COST TO TRAVEL", "vaCostToTravel", "NUMBER", "ODS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.07", "DISPLACED PATIENT", "displacedPatient", "POINTER", "ODS", "7", "11500.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_405() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_405_0(list);
    return new FileManDD.FileSchema("405", "PATIENT MOVEMENT", "^DGPM(", List.copyOf(list));
  }

  private static void addFields_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEMODIALYSIS WARD", "hemodialysisWard", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM TIMEOUT", "systemTimeout", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS TO MAINTAIN G&L CORR", "daysToMaintainGLCorr", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FOR LATE DISPOSITION", "timeForLateDisposition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPPLEMENTAL 10/10", "supplemental1010", "SET_OF_CODES", "0", "8", "", List.of("1:DO NOT PRINT WITH 10 10", "0:PRINT WITH 10 10"), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT DRUG PROFILES WITH 10-10", "printDrugProfilesWith1010", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT PTF MESSAGE PRINTER", "defaultPtfMessagePrinter", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "PRINT PTF MESSAGES?", "printPtfMessages", "SET_OF_CODES", "0", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.6", "AUTOMATIC PTF MESSAGES?", "automaticPtfMessages", "SET_OF_CODES", "0", "40", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLIEST DATE FOR G&L", "earliestDateForGL", "DATE_FM", "GL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIDIVISION MED CENTER?", "multidivisionMedCenter", "SET_OF_CODES", "GL", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL CENTER NAME", "medicalCenterName", "POINTER", "GL", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "AFFILIATED", "affiliated", "SET_OF_CODES", "GL", "4", "", List.of("0:NO", "1:YES", "2:INTERMEDIATE"), true));
    list.add(new FileManDD.FieldSpec("14", "*HONEYWELL SITE", "honeywellSite", "SET_OF_CODES", "H", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "NURSING HOME WARDS?", "nursingHomeWards", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DOMICILIARY WARDS?", "domiciliaryWards", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "USE HINQ INQUIRY?", "useHinqInquiry", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "EMBOSSERS ON-LINE", "embossersOnLine", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "USE CLOSEST PRINTER", "useClosestPrinter", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT CODE SHEET PRINTER", "defaultCodeSheetPrinter", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "VIEW CHECK OUT INFO DEFAULT", "viewCheckOutInfoDefault", "SET_OF_CODES", "0", "32", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("33", "DAYS TO MAINTAIN SENSITIVITY", "daysToMaintainSensitivity", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SHOW STATUS SCREEN", "showStatusScreen", "SET_OF_CODES", "0", "34", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("37", "CONSISTENCY CHECKER ON?", "consistencyCheckerOn", "SET_OF_CODES", "0", "37", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ABBREVIATED PATIENT INQUIRY?", "abbreviatedPatientInquiry", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "ASK DEVICE IN REGISTRATION", "askDeviceInRegistration", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "RUN CO-PAY SOFTWARE?", "runCoPaySoftware", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT HEALTH SUMMARY?", "printHealthSummary", "SET_OF_CODES", "0", "42", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "DEFAULT HEALTH SUMMARY", "defaultHealthSummary", "POINTER", "0", "43", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "CHOICE OF DRUG PROFILE TYPE?", "choiceOfDrugProfileType", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT TYPE OF DRUG PROFILE", "defaultTypeOfDrugProfile", "SET_OF_CODES", "0", "45", "", List.of("A:ACTION", "I:INFORMATIONAL"), false));
    list.add(new FileManDD.FieldSpec("46", "DAYS TO UPDATE MEDICAID", "daysToUpdateMedicaid", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRINT ENCOUNTER FORM AT REG.", "printEncounterFormAtReg", "SET_OF_CODES", "0", "47", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "DEFAULT EF PRINTER", "defaultEfPrinter", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "G&L STARTED", "gLStarted", "DATE_FM", "GLS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECALC STARTED", "recalcStarted", "DATE_FM", "GLS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RECALC UP TO", "recalcUpTo", "DATE_FM", "GLS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ZTSK(RECALC)", "ztskRecalc", "NUMBER", "GLS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SCHEDULED(RECALC)", "scheduledRecalc", "DATE_FM", "GLS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CPU(RECALC)", "cpuRecalc", "STRING", "GLS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTO RECALC LAST STARTED", "autoRecalcLastStarted", "DATE_FM", "GLS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CPU(AUTO RECALC)", "cpuAutoRecalc", "STRING", "GLS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTO RECALC FINISHED", "autoRecalcFinished", "DATE_FM", "GLS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTO RECALC BACK TO", "autoRecalcBackTo", "DATE_FM", "GLS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "G&L LAST RUN", "gLLastRun", "DATE_FM", "GLS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REGISTRATION TEMPLATE (LOCAL)", "registrationTemplateLocal", "POINTER", "0", "35", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "USE HIGH INTENSITY ON SCREENS?", "useHighIntensityOnScreens", "SET_OF_CODES", "0", "36", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "EXCLUDE WHICH TERMINAL TYPES?", "excludeWhichTerminalTypes", "MULTIPLE", "TERM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONSISTENCY PURGE STARTED", "consistencyPurgeStarted", "DATE_FM", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONSISTENCY PURGE LAST RAN", "consistencyPurgeLastRan", "DATE_FM", "CON", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONSISTENCY REBUILD STARTED", "consistencyRebuildStarted", "DATE_FM", "CON", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONSISTENCY REBUILD LAST RAN", "consistencyRebuildLastRan", "DATE_FM", "CON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONSISTENCY UPDATE STARTED", "consistencyUpdateStarted", "DATE_FM", "CON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CONSISTENCY UPDATE LAST RAN", "consistencyUpdateLastRan", "DATE_FM", "CON", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OVERDUE ABSENCE SEARCH DATE", "overdueAbsenceSearchDate", "DATE_FM", "CON", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "PROVIDER CONVERSION", "providerConversion", "MULTIPLE", "PCON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PROVIDER CONVERSION LOG", "providerConversionLog", "WORD_PROCESSING", "PCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SUSPENSE FILE PENDING", "suspenseFilePending", "SET_OF_CODES", "HQ", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "AUTO-REQUEUE OF PROCESSING", "autoRequeueOfProcessing", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("108", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*TARGET ROUTING SYMBOL", "targetRoutingSymbol", "SET_OF_CODES", "HQ", "10", "", List.of("TGE:TGE (Philly)", "TGC:TGC (Hines)", "TGW:TGW (Austin)"), false));
    list.add(new FileManDD.FieldSpec("111", "MAILMAN INTERFACE", "mailmanInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "14", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("140", "VADATS CODE", "vadatsCode", "MULTIPLE", "HQVD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "HINQ NOMAIL GROUP", "hinqNomailGroup", "POINTER", "HQNMG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "SCLR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "SCHEDULING ARCHIVE DATE", "schedulingArchiveDate", "MULTIPLE", "SDAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "APPT SEARCH THRESHOLD", "apptSearchThreshold", "NUMBER", "SCLR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "PATIENT OR CLINIC", "patientOrClinic", "POINTER", "SCLR", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "APPT. UPDATE MAIL GROUP", "apptUpdateMailGroup", "POINTER", "SCLR", "15", "3.8", List.of(), false));
  }

  private static void addFields_43_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("216", "NPCDB MAIL GROUP", "npcdbMailGroup", "POINTER", "SCLR", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "LATE ACTIVITY MAIL GROUP", "lateActivityMailGroup", "POINTER", "SCLR", "17", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE CHECK OUT REQUIRED", "dateCheckOutRequired", "DATE_FM", "SCLR", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("224", "ALLOW UP-ARROW OUT OF CLASS.", "allowUpArrowOutOfClass", "SET_OF_CODES", "SCLR", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("226", "API ERRORS MAIL GROUP", "apiErrorsMailGroup", "POINTER", "SCLR", "26", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "API NOTIFICATIONS TO PROCESS", "apiNotificationsToProcess", "SET_OF_CODES", "SCLR", "27", "", List.of("E:ERRORS ONLY", "WE:WARNINGS & ERRORS", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("250", "MEANS TEST DATA", "meansTestData", "MULTIPLE", "MT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "*CARE COSTS", "careCosts", "MULTIPLE", "MT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.701", "CURRENT PIVOT ENTRY", "currentPivotEntry", "NUMBER", "HL7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("391.7012", "SEND PIMS HL7 V2.2 MESSAGES", "sendPimsHl7V22Messages", "SET_OF_CODES", "HL7", "2", "", List.of("1:SEND", "0:STOP"), false));
    list.add(new FileManDD.FieldSpec("391.7013", "SEND PIMS HL7 V2.3 MESSAGES", "sendPimsHl7V23Messages", "SET_OF_CODES", "HL7", "3", "", List.of("1:SEND", "0:STOP", "2:SUSPEND"), false));
    list.add(new FileManDD.FieldSpec("391.7014", "CREATE MFU FOR RAI MDS", "createMfuForRaiMds", "SET_OF_CODES", "HL7", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("391.702", "PIVOT FILE DAYS TO RETAIN", "pivotFileDaysToRetain", "NUMBER", "HL7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.705", "RAI INTEGRATED SITE", "raiIntegratedSite", "SET_OF_CODES", "HL7", "5", "", List.of("0:NOT INTEGRATED", "1:INTEGRATED, SINGLE DB", "2:INTEGRATED, MULTIPLE DB"), false));
    list.add(new FileManDD.FieldSpec("401", "IRT BACKGROUND JOB LAST RUN", "irtBackgroundJobLastRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "DEATH GROUP", "deathGroup", "POINTER", "NOT", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "NEW PATIENT GROUP", "newPatientGroup", "POINTER", "NOT", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "NAME CHANGE GROUP", "nameChangeGroup", "POINTER", "NOT", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SSN CHANGE GROUP", "ssnChangeGroup", "POINTER", "NOT", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "UNVERIFIED ADMIT GROUP", "unverifiedAdmitGroup", "POINTER", "NOT", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "INCONSISTENCY EDIT GROUP", "inconsistencyEditGroup", "POINTER", "NOT", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "NON-VETERAN ADMIT GROUP", "nonVeteranAdmitGroup", "POINTER", "NOT", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "OVERDUE ABSENCES GROUP", "overdueAbsencesGroup", "POINTER", "NOT", "8", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "PATIENT DELETED GROUP", "patientDeletedGroup", "POINTER", "NOT", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "SENSITIVE REC ACCESSED GROUP", "sensitiveRecAccessedGroup", "POINTER", "NOT", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "SENSITIVITY REMOVED GROUP", "sensitivityRemovedGroup", "POINTER", "NOT", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "AUTO RECALC GROUP", "autoRecalcGroup", "POINTER", "NOT", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "MEANS TEST REQUIRED GROUP", "meansTestRequiredGroup", "POINTER", "NOT", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "IRT SHORT FORM LIST GROUP", "irtShortFormListGroup", "POINTER", "NOT", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "AMIS 420 STARTED", "amis420Started", "DATE_FM", "AMIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "AMIS 420 LAST COMPLETED", "amis420LastCompleted", "DATE_FM", "AMIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "AMIS 420 TASK NUMBER", "amis420TaskNumber", "NUMBER", "AMIS", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("603", "AMIS 420 STARTED BY", "amis420StartedBy", "POINTER", "AMIS", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("604", "AMIS 420 RUNNING", "amis420Running", "SET_OF_CODES", "AMIS", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("605", "PERIOD CHECKED", "periodChecked", "STRING", "AMIS", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "RUG BACKGROUND JOB LAST RUN", "rugBackgroundJobLastRun", "DATE_FM", "RUG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "RUG17 CONVERSION DATE", "rug17ConversionDate", "DATE_FM", "RUG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "BT CERTIFYING OFFICIAL", "btCertifyingOfficial", "POINTER", "BT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "BT OTHER EXPENSES ASKED", "btOtherExpensesAsked", "SET_OF_CODES", "BT", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("722", "USE TEMPORARY ADDRESS", "useTemporaryAddress", "SET_OF_CODES", "BT", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("723", "COREFLS ACTIVE", "coreflsActive", "SET_OF_CODES", "BT", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "ROUTINE", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*NAME OF UB82 SIGNER", "nameOfUb82Signer", "STRING", "UB82", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "*TITLE OF UB82 SIGNER", "titleOfUb82Signer", "STRING", "UB82", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "UB82", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("903", "*REMARK TO APPEAR ON EACH UB82", "remarkToAppearOnEachUb82", "STRING", "UB82", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "*FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "UB82", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("905", "*BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "UB82", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("906", "*UB82 CANCELLATION MAILGROUP", "ub82CancellationMailgroup", "POINTER", "UB82", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "*BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "UB82", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("908", "*UB82 DISAPPROVED MAILGROUP", "ub82DisapprovedMailgroup", "POINTER", "UB82", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "*PRINT '001' FOR TOTAL CHARGES", "print001ForTotalCharges", "SET_OF_CODES", "UB82", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("910", "*CAN INITIATOR REVIEW?", "canInitiatorReview", "SET_OF_CODES", "UB82", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("911", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "UB82-1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("912", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "UB82-1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "UB82-1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "UB82-1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("915", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "UB82-1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "UB82-1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("917", "*UB-82 INITIALIZATION NUMBER", "ub82InitializationNumber", "STRING", "UB82", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("918", "*UB-82 BILL NUMBER ASSIGNMENT", "ub82BillNumberAssignment", "STRING", "UB82", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "*MAS SERVICE POINTER", "masServicePointer", "POINTER", "UB82", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("920", "*CANCELLATION REMARK FOR FISCA", "cancellationRemarkForFisca", "STRING", "UB82-1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("921", "*CAN CLERK ENTER NON-PTF CODES", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "UB82", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("922", "*ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "UB82", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("923", "*USE OP CPT SCREEN", "useOpCptScreen", "SET_OF_CODES", "UB82", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("926", "*LAST MEANS TEST CONVERTED", "lastMeansTestConverted", "NUMBER", "MTC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("927", "*DATE MT CONVERSION STARTED", "dateMtConversionStarted", "DATE_FM", "MTC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("928", "*DATE MT CONVERSION COMPLETED", "dateMtConversionCompleted", "DATE_FM", "MTC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "VERSION", "version", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.01", "G&L INITIALIZATION DATE", "gLInitializationDate", "DATE_FM", "G", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.02", "SSN FORMAT", "ssnFormat", "SET_OF_CODES", "G", "2", "", List.of("1:WHOLE SSN", "6:LAST FOUR"), true));
    list.add(new FileManDD.FieldSpec("1000.03", "MEANS TEST DISPLAY", "meansTestDisplay", "SET_OF_CODES", "G", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.04", "PATIENT'S TREATING SPECIALTY", "patientSTreatingSpecialty", "SET_OF_CODES", "G", "4", "", List.of("1:SHOW", "0:DON'T SHOW"), true));
    list.add(new FileManDD.FieldSpec("1000.05", "TWO/THREE COLUMN DISPLAY", "twoThreeColumnDisplay", "SET_OF_CODES", "G", "5", "", List.of("2:TWO", "3:THREE"), true));
    list.add(new FileManDD.FieldSpec("1000.06", "SHOW NON-MOVEMENTS ON G&L", "showNonMovementsOnGL", "SET_OF_CODES", "G", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.07", "RECALCULATE FROM", "recalculateFrom", "DATE_FM", "G", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.08", "COUNT VIETNAM VETS REMAINING", "countVietnamVetsRemaining", "SET_OF_CODES", "G", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.09", "COUNT OVER 65'S REMAINING", "countOver65SRemaining", "SET_OF_CODES", "G", "9", "", List.of("1:YES", "0:NO"), true));
  }

  private static void addFields_43_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1000.1", "DEFAULT TREATING SPECIALTY", "defaultTreatingSpecialty", "POINTER", "G", "10", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.11", "TSR INITIALIZATION DATE", "tsrInitializationDate", "DATE_FM", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "PRE-REGISTRATION SORT", "preRegistrationSort", "SET_OF_CODES", "DGPRE", "1", "", List.of("P:PATIENT NAME", "S:MEDICAL SERVICE"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "DAYS BETWEEN CALLS", "daysBetweenCalls", "NUMBER", "DGPRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "BACKGROUND JOB FUNCTION", "backgroundJobFunction", "SET_OF_CODES", "DGPRE", "3", "", List.of("D:DELETE ALL ENTRIES", "P:DELETE CALLED PATIENTS", "DA:DELETE ENTRIES AND ADD NEW", "PA:DELETE CALLED PATIENTS AND ADD NEW", "AO:ADD NEW ENTRIES ONLY", "N:NOTHING"), false));
    list.add(new FileManDD.FieldSpec("1100.04", "DAYS TO MAINTAIN LOG", "daysToMaintainLog", "NUMBER", "DGPRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "DAYS TO PULL APPOINTMENT", "daysToPullAppointment", "NUMBER", "DGPRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.06", "RUN FOR WEEKEND", "runForWeekend", "SET_OF_CODES", "DGPRE", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1100.07", "Enable My HealtheVet Prompts?", "enableMyHealthevetPrompts", "SET_OF_CODES", "DGPRE", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1110", "CLINIC EXCLUSION", "clinicExclusion", "MULTIPLE", "DGPREC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1120", "ELIGIBILITY EXCLUSION", "eligibilityExclusion", "MULTIPLE", "DGPREE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "INTEGRATED NAME", "integratedName", "STRING", "INTEG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RESTRICT PATIENT RECORD ACCESS", "restrictPatientRecordAccess", "SET_OF_CODES", "REC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1202", "PURPLE HEART SORT", "purpleHeartSort", "SET_OF_CODES", "PH", "1", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("1203", "NET WORTH CALCULATION", "netWorthCalculation", "SET_OF_CODES", "GMT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1205", "VFA START DATE", "vfaStartDate", "DATE_FM", "VFA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "AO STA EXP DATE", "aoStaExpDate", "DATE_FM", "ENR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "SWAC STA EXP DATE", "swacStaExpDate", "DATE_FM", "ENR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PROCESS MVI DOD UPDATE?", "processMviDodUpdate", "SET_OF_CODES", "MVI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1402", "BWN ACTIVE DATE", "bwnActiveDate", "DATE_FM", "BWN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "ENABLE REALTIME ADDRESS UPDATE", "enableRealtimeAddressUpdate", "SET_OF_CODES", "RTAU", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(181);
    addFields_43_0(list);
    addFields_43_1(list);
    addFields_43_2(list);
    return new FileManDD.FileSchema("43", "MAS PARAMETERS", "^DG(43,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(405) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String transaction,
      String patient,
      String typeOfMovement,
      String transferFacility,
      String wardLocation,
      String roomBed,
      String primaryPhysician,
      String facilityTreatingSpecialty,
      String diagnosisShort,
      String admittedForScCondition,
      String admittingRegulation,
      String absenceReturnDate,
      String admissionCheckInMovement,
      String asihAdmission,
      String ptfEntry,
      String dischargeCheckOutMovement,
      String masMovementType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "405",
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
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (transaction != null && !transaction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, transaction);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patient);
      if (typeOfMovement != null && !typeOfMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, typeOfMovement);
      if (transferFacility != null && !transferFacility.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, transferFacility);
      if (wardLocation != null && !wardLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, wardLocation);
      if (roomBed != null && !roomBed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, roomBed);
      if (primaryPhysician != null && !primaryPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, primaryPhysician);
      if (facilityTreatingSpecialty != null && !facilityTreatingSpecialty.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, facilityTreatingSpecialty);
      if (diagnosisShort != null && !diagnosisShort.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, diagnosisShort);
      if (admittedForScCondition != null && !admittedForScCondition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, admittedForScCondition);
      if (admittingRegulation != null && !admittingRegulation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, admittingRegulation);
      if (absenceReturnDate != null && !absenceReturnDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, absenceReturnDate);
      if (admissionCheckInMovement != null && !admissionCheckInMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, admissionCheckInMovement);
      if (asihAdmission != null && !asihAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, asihAdmission);
      if (ptfEntry != null && !ptfEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, ptfEntry);
      if (dischargeCheckOutMovement != null && !dischargeCheckOutMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, dischargeCheckOutMovement);
      if (masMovementType != null && !masMovementType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, masMovementType);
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
      return new State(id, "DGJ", 554, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgj-554-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgj-554-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgj-554-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGJ554Entity(EventSourcedEntityContext context) {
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

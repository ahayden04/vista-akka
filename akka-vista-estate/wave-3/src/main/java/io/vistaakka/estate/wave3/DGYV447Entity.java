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
 *   Prefix: DGYV | Name: TREATING SPECIALTY INACT | ^DIC(9.4) IEN: 447 | Wave: 3
 *   Owned FileMan Files: 8 (8 with live ^DD schemas, 269 total ^DD fields) | Primary File: #405 (^DGPM()
 *   Mapped RPCs: 0 | MUMPS Routines: 4
 */
@Component(id = "vista-dgyv-447")
public class DGYV447Entity extends EventSourcedEntity<DGYV447Entity.State, DGYV447Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("393:^VAS(393,", "405:^DGPM(", "41.1:^DGS(41.1,", "42:^DIC(42,", "42.4:^DIC(42.4,", "42.5:^DGWAIT(", "45:^DGPT(", "45.7:^DIC(45.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "405";
  public static final int DD_FILES_TYPED = 8;
  public static final int DD_FIELDS_TYPED = 269;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("393", buildSchema_393());
    map.put("405", buildSchema_405());
    map.put("41.1", buildSchema_41_1());
    map.put("42", buildSchema_42());
    map.put("42.4", buildSchema_42_4());
    map.put("42.5", buildSchema_42_5());
    map.put("45", buildSchema_45());
    map.put("45.7", buildSchema_45_7());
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

  private static void addFields_41_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RESERVATION DATE/TIME", "reservationDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LENGTH OF STAY EXPECTED", "lengthOfStayExpected", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SURGERY", "surgery", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "OPT/NSC STATUS", "optNscStatus", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "WARD", "ward", "POINTER", "0", "8", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "9", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "WARD OR TREATING SPECIALTY", "wardOrTreatingSpecialty", "SET_OF_CODES", "0", "10", "", List.of("W:WARD", "T:TREATING SPECIALTY"), true));
    list.add(new FileManDD.FieldSpec("11", "PERSON SCHEDULING ADMIT", "personSchedulingAdmit", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DIVISION", "division", "POINTER", "0", "12", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE/TIME CANCELLED", "dateTimeCancelled", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CANCELLED BY", "cancelledBy", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REASON CANCELLED", "reasonCancelled", "SET_OF_CODES", "0", "15", "", List.of("1:EXPIRED", "2:OVERDUE", "3:REFUSED ADMISSION", "4:NO AVAILABLE BEDS", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec("16", "WAS PATIENT NOTIFIED", "wasPatientNotified", "SET_OF_CODES", "0", "16", "", List.of("0:YES", "1:NO", "2:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17", "ADMITTED", "admitted", "POINTER", "0", "17", "405", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_41_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_41_1_0(list);
    return new FileManDD.FileSchema("41.1", "SCHEDULED ADMISSION", "^DGS(41.1,", List.copyOf(list));
  }

  private static void addFields_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "DIVISION", "division", "POINTER", "0", "11", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".017", "SPECIALTY", "specialty", "POINTER", "0", "12", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BEDSECTION", "bedsection", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "NC:NON-COUNT"), true));
    list.add(new FileManDD.FieldSpec(".035", "RAI/MDS WARD", "raiMdsWard", "SET_OF_CODES", "0", "16", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".04", "PRINT WARD ON WRISTBAND", "printWardOnWristband", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "FY TARGET", "fyTarget", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SERIOUSLY ILL", "seriouslyIll", "SET_OF_CODES", "0", "14", "", List.of("1:INCLUDE ON SERIOUSLY ILL LIST"), false));
    list.add(new FileManDD.FieldSpec(".1", "TERMINAL", "terminal", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIMARY LOCATION", "primaryLocation", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "INTERMEDIATE MEDICINE - LTC", "intermediateMedicineLtc", "SET_OF_CODES", "0", "17", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".2", "CURRENTLY OUT-OF-SERVICE?", "currentlyOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "BEDS OUT-OF-SERVICE", "bedsOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "AUTHORIZED BEDS", "authorizedBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "OPERATING BEDS", "operatingBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "HOSPITAL LOCATION FILE POINTER", "hospitalLocationFilePointer", "POINTER", "44", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "AUTHORIZED BEDS DATE", "authorizedBedsDate", "MULTIPLE", "AUTH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "OUT-OF-SERVICE DATE", "outOfServiceDate", "MULTIPLE", "OOS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "G&L ORDER", "gLOrder", "NUMBER", "ORDER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "TOTALS", "totals", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("804", "G&L HEADER", "gLHeader", "STRING", "HEADER", "E1,89", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1490", "*ACUITY CLASS", "acuityClass", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1491", "*NSERV", "nserv", "SET_OF_CODES", "0", "7", "", List.of("1:MED", "2:SUR", "3:ICU", "4:PSY"), true));
  }

  private static FileManDD.FileSchema buildSchema_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_42_0(list);
    return new FileManDD.FileSchema("42", "WARD LOCATION", "^DIC(42,", List.copyOf(list));
  }

  private static void addFields_42_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "RE:RESPITE CARE"), true));
    list.add(new FileManDD.FieldSpec("4", "ASK PSYCHIATRIC QUESTIONS?", "askPsychiatricQuestions", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "BILLING RATE BEDSECTION", "billingRateBedsection", "POINTER", "0", "5", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MPCR ACCOUNT", "mpcrAccount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PTF CODE", "ptfCode", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_42_4_0(list);
    return new FileManDD.FileSchema("42.4", "SPECIALTY", "^DIC(42.4,", List.copyOf(list));
  }

  private static void addFields_42_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PATIENT", "patient", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_42_5_0(list);
    return new FileManDD.FileSchema("42.5", "WAIT LIST", "^DGWAIT(", List.copyOf(list));
  }

  private static void addFields_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "INTERNAL ADMISSION #", "internalAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FEE BASIS", "feeBasis", "SET_OF_CODES", "0", "4", "", List.of("1:FEE BASIS"), false));
    list.add(new FileManDD.FieldSpec("5", "SUFFIX", "suffix", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("0:Open", "1:Closed", "2:Released", "3:Transmitted"), false));
    list.add(new FileManDD.FieldSpec("7", "CLOSED OUT BY", "closedOutBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "CLOSE OUT FILE", "closeOutFile", "POINTER", "0", "9", "45.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CLOSE OUT DATE", "closeOutDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "RELEASE DATE", "releaseDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "TRANSMISSION DATE", "transmissionDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FIRST CLOSED OUT AT", "firstClosedOutAt", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DRG", "drg", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MEANS TEST INDICATOR", "meansTestIndicator", "SET_OF_CODES", "0", "10", "", List.of("AS:SERVICE CONNECTED", "AN:NSC MT COPAY EXEMPT", "B:CAT B", "C:MT COPAY REQUIRED", "N:NON VET", "X:NOT APPLICABLE", "U:NOT DONE/COMPLETED", "G:GMT COPAY REQUIRED"), true));
    list.add(new FileManDD.FieldSpec("11", "TYPE OF RECORD", "typeOfRecord", "SET_OF_CODES", "0", "11", "", List.of("1:PTF", "2:CENSUS"), true));
    list.add(new FileManDD.FieldSpec("12", "CORRESPONDING PTF RECORD", "correspondingPtfRecord", "POINTER", "0", "12", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CENSUS DATE", "censusDate", "POINTER", "0", "13", "45.86", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INITIAL DATE OF SERVICE", "initialDateOfService", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SOURCE OF ADMISSION", "sourceOfAdmission", "POINTER", "101", "1", "45.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "101", "8", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*TRANSFERING FACILITY", "transferingFacility", "POINTER", "101", "2", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "TRANSFERRING FACILITY", "transferringFacility", "NUMBER", "101", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.2", "TRANSFERRING SUFFIX", "transferringSuffix", "STRING", "101", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SOURCE OF PAYMENT", "sourceOfPayment", "SET_OF_CODES", "101", "3", "", List.of("1:CONTRACT-PUBLIC&PRIV", "2:SHARING", "3:CONTRACT-MILT&FED AGENCY", "4:PAID UNAUTH"), false));
    list.add(new FileManDD.FieldSpec("23", "CATEGORY OF BENEFICIARY", "categoryOfBeneficiary", "POINTER", "101", "4", "45.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CPT RECORD DATE/TIME", "cptRecordDateTime", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "401", "f40_401", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.01", "PROCEDURE 1", "procedure1", "POINTER", "401P", "1", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.02", "PROCEDURE 2", "procedure2", "POINTER", "401P", "2", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.03", "PROCEDURE 3", "procedure3", "POINTER", "401P", "3", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.04", "PROCEDURE 4", "procedure4", "POINTER", "401P", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.05", "PROCEDURE 5", "procedure5", "POINTER", "401P", "5", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "501", "f50_501", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "601", "f60_601", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DISCHARGE SPECIALTY", "dischargeSpecialty", "POINTER", "70", "2", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "TYPE OF DISPOSITION", "typeOfDisposition", "SET_OF_CODES", "70", "3", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), false));
    list.add(new FileManDD.FieldSpec("72.1", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "70", "14", "", List.of("1:BED OCCUPANT", "2:ON PASS", "3:ON LEAVE", "4:ASIH"), false));
    list.add(new FileManDD.FieldSpec("73", "OUTPATIENT TREATMENT", "outpatientTreatment", "SET_OF_CODES", "70", "4", "", List.of("1:YES", "3:NO"), false));
    list.add(new FileManDD.FieldSpec("74", "VA AUSPICES", "vaAuspices", "SET_OF_CODES", "70", "5", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("75", "PLACE OF DISPOSITION", "placeOfDisposition", "POINTER", "70", "6", "45.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "*RECEIVING FACILITY", "receivingFacility", "POINTER", "70", "7", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.1", "RECEIVING FACILITY", "receivingFacility2", "NUMBER", "70", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.2", "RECEIVING SUFFIX", "receivingSuffix", "STRING", "70", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ASIH DAYS", "asihDays", "NUMBER", "70", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "C&P STATUS", "cPStatus", "SET_OF_CODES", "70", "9", "", List.of("1:COMP/SC COND >10%", "2:NON-COMP/SC COND<10%", "3:COMP/SC (+10%) NO MED CARE", "4:NON-COMP(-10%) SC NO MED CARE-VA PENSION", "5:VA PENSION-NO SC COND", "6:NON-COMP(-10%) SC NO MED CARE NO PENSION", "7:NO PENSION-NO SC", "8:NON-VET"), false));
    list.add(new FileManDD.FieldSpec("79", "PRINCIPAL DIAGNOSIS", "principalDiagnosis", "POINTER", "70", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.1", "PROVIDER", "provider", "POINTER", "70", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.16", "SECONDARY DIAGNOSIS 1", "secondaryDiagnosis1", "POINTER", "70", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.17", "SECONDARY DIAGNOSIS 2", "secondaryDiagnosis2", "POINTER", "70", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.18", "SECONDARY DIAGNOSIS 3", "secondaryDiagnosis3", "POINTER", "70", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.19", "SECONDARY DIAGNOSIS 4", "secondaryDiagnosis4", "POINTER", "70", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2", "PROVIDER SSN", "providerSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.201", "SECONDARY DIAGNOSIS 5", "secondaryDiagnosis5", "POINTER", "70", "20", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.21", "SECONDARY DIAGNOSIS 6", "secondaryDiagnosis6", "POINTER", "70", "21", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.22", "SECONDARY DIAGNOSIS 7", "secondaryDiagnosis7", "POINTER", "70", "22", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.23", "SECONDARY DIAGNOSIS 8", "secondaryDiagnosis8", "POINTER", "70", "23", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24", "SECONDARY DIAGNOSIS 9", "secondaryDiagnosis9", "POINTER", "70", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.241", "SECONDARY DIAGNOSIS 10", "secondaryDiagnosis10", "POINTER", "71", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.242", "SECONDARY DIAGNOSIS 11", "secondaryDiagnosis11", "POINTER", "71", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.243", "SECONDARY DIAGNOSIS 12", "secondaryDiagnosis12", "POINTER", "71", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.244", "SECONDARY DIAGNOSIS 13", "secondaryDiagnosis13", "POINTER", "71", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.245", "SECONDARY DIAGNOSIS 14", "secondaryDiagnosis14", "POINTER", "71", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.246", "SECONDARY DIAGNOSIS 15", "secondaryDiagnosis15", "POINTER", "71", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.247", "SECONDARY DIAGNOSIS 16", "secondaryDiagnosis16", "POINTER", "71", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.248", "SECONDARY DIAGNOSIS 17", "secondaryDiagnosis17", "POINTER", "71", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.249", "SECONDARY DIAGNOSIS 18", "secondaryDiagnosis18", "POINTER", "71", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2491", "SECONDARY DIAGNOSIS 19", "secondaryDiagnosis19", "POINTER", "71", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24911", "SECONDARY DIAGNOSIS 20", "secondaryDiagnosis20", "POINTER", "71", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24912", "SECONDARY DIAGNOSIS 21", "secondaryDiagnosis21", "POINTER", "71", "12", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24913", "SECONDARY DIAGNOSIS 22", "secondaryDiagnosis22", "POINTER", "71", "13", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24914", "SECONDARY DIAGNOSIS 23", "secondaryDiagnosis23", "POINTER", "71", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24915", "SECONDARY DIAGNOSIS 24", "secondaryDiagnosis24", "POINTER", "71", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.25", "TREATED FOR SC CONDITION", "treatedForScCondition", "SET_OF_CODES", "70", "25", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("79.26", "TREATED FOR AO CONDITION", "treatedForAoCondition", "SET_OF_CODES", "70", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.27", "TREATED FOR IR CONDITION", "treatedForIrCondition", "SET_OF_CODES", "70", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.28", "EXPOSED TO SW ASIA CONDITIONS", "exposedToSwAsiaConditions", "SET_OF_CODES", "70", "28", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_45_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79.29", "TREATMENT FOR MST", "treatmentForMst", "SET_OF_CODES", "70", "29", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.3", "TREATMENT FOR HEAD/NECK CA", "treatmentForHeadNeckCa", "SET_OF_CODES", "70", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.31", "POTENTIALLY RELATED TO COMBAT", "potentiallyRelatedToCombat", "SET_OF_CODES", "70", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.32", "TREATMENT FOR SHAD", "treatmentForShad", "SET_OF_CODES", "70", "32", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.33", "TRT FOR ACUTE SUICIDAL CRISIS", "trtForAcuteSuicidalCrisis", "SET_OF_CODES", "70", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "PRINCIPAL DIAGNOSIS pre 1986", "principalDiagnosisPre1986", "POINTER", "70", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LOS", "los", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82.01", "POA PRINCIPAL DIAGNOSIS", "poaPrincipalDiagnosis", "SET_OF_CODES", "82", "1", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.02", "POA SECONDARY DIAGNOSIS 1", "poaSecondaryDiagnosis1", "SET_OF_CODES", "82", "2", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.03", "POA SECONDARY DIAGNOSIS 2", "poaSecondaryDiagnosis2", "SET_OF_CODES", "82", "3", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.04", "POA SECONDARY DIAGNOSIS 3", "poaSecondaryDiagnosis3", "SET_OF_CODES", "82", "4", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.05", "POA SECONDARY DIAGNOSIS 4", "poaSecondaryDiagnosis4", "SET_OF_CODES", "82", "5", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.06", "POA SECONDARY DIAGNOSIS 5", "poaSecondaryDiagnosis5", "SET_OF_CODES", "82", "6", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.07", "POA SECONDARY DIAGNOSIS 6", "poaSecondaryDiagnosis6", "SET_OF_CODES", "82", "7", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.08", "POA SECONDARY DIAGNOSIS 7", "poaSecondaryDiagnosis7", "SET_OF_CODES", "82", "8", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.09", "POA SECONDARY DIAGNOSIS 8", "poaSecondaryDiagnosis8", "SET_OF_CODES", "82", "9", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.1", "POA SECONDARY DIAGNOSIS 9", "poaSecondaryDiagnosis9", "SET_OF_CODES", "82", "10", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.11", "POA SECONDARY DIAGNOSIS 10", "poaSecondaryDiagnosis10", "SET_OF_CODES", "82", "11", "", List.of("Y:Present on  Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.12", "POA SECONDARY DIAGNOSIS 11", "poaSecondaryDiagnosis11", "SET_OF_CODES", "82", "12", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.13", "POA SECONDARY DIAGNOSIS 12", "poaSecondaryDiagnosis12", "SET_OF_CODES", "82", "13", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.14", "POA SECONDARY DIAGNOSIS 13", "poaSecondaryDiagnosis13", "SET_OF_CODES", "82", "14", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.15", "POA SECONDARY DIAGNOSIS 14", "poaSecondaryDiagnosis14", "SET_OF_CODES", "82", "15", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.16", "POA SECONDARY DIAGNOSIS 15", "poaSecondaryDiagnosis15", "SET_OF_CODES", "82", "16", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.17", "POA SECONDARY DIAGNOSIS 16", "poaSecondaryDiagnosis16", "SET_OF_CODES", "82", "17", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.18", "POA SECONDARY DIAGNOSIS 17", "poaSecondaryDiagnosis17", "SET_OF_CODES", "82", "18", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.19", "POA SECONDARY DIAGNOSIS 18", "poaSecondaryDiagnosis18", "SET_OF_CODES", "82", "19", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.2", "POA SECONDARY DIAGNOSIS 19", "poaSecondaryDiagnosis19", "SET_OF_CODES", "82", "20", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.21", "POA SECONDARY DIAGNOSIS 20", "poaSecondaryDiagnosis20", "SET_OF_CODES", "82", "21", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.22", "POA SECONDARY DIAGNOSIS 21", "poaSecondaryDiagnosis21", "SET_OF_CODES", "82", "22", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.23", "POA SECONDARY DIAGNOSIS 22", "poaSecondaryDiagnosis22", "SET_OF_CODES", "82", "23", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.24", "POA SECONDARY DIAGNOSIS 23", "poaSecondaryDiagnosis23", "SET_OF_CODES", "82", "24", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.25", "POA SECONDARY DIAGNOSIS 24", "poaSecondaryDiagnosis24", "SET_OF_CODES", "82", "25", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("99", "TERMINAL DIGIT", "terminalDigit", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CODING CLERK", "codingClerk", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.07", "INCOME", "income", "NUMBER", "101", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CENSUS YEAR", "censusYear", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.01", "KIDNEY SOURCE", "kidneySource", "SET_OF_CODES", "300", "1", "", List.of("1:Live Donor", "2:Cadaver"), false));
    list.add(new FileManDD.FieldSpec("300.02", "SUICIDE/SELF INFLICT INDICATOR", "suicideSelfInflictIndicator", "SET_OF_CODES", "300", "2", "", List.of("1:Attempted Suicide", "2:Accomplished Suicide", "3:Self Inflicted Injury"), false));
    list.add(new FileManDD.FieldSpec("300.03", "LEGIONNAIRE'S DISEASE", "legionnaireSDisease", "SET_OF_CODES", "300", "3", "", List.of("1:Yes", "2:No"), false));
    list.add(new FileManDD.FieldSpec("300.04", "SUBSTANCE ABUSE", "substanceAbuse", "POINTER", "300", "4", "45.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.05", "PSYCHIATRY CLASS. SEVERITY", "psychiatryClassSeverity", "SET_OF_CODES", "300", "5", "", List.of("0:INADEQUATE INFORMATION OR NO CHANGE IN CONDITION", "1:NONE", "2:MILD", "3:MODERATE", "4:SEVERE", "5:EXTREME", "6:CATASTROPHIC"), false));
    list.add(new FileManDD.FieldSpec("300.06", "CURRENT FUNCTIONAL ASSESSMENT", "currentFunctionalAssessment", "NUMBER", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.07", "HIGH LEVEL PSYCH CLASS", "highLevelPsychClass", "NUMBER", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("535", "535", "f535_535", "MULTIPLE", "535", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460000", "CENSUS RECORD", "censusRecord", "SET_OF_CODES", "460", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("460001", "AUSTIN ACCEPTANCE", "austinAcceptance", "DATE_FM", "460", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460002", "AUSTIN EAL ERROR", "austinEalError", "DATE_FM", "460", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460003", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "460", "5", "6", List.of(), false));
    list.add(new FileManDD.FieldSpec("460004", "ATTENDING RESIDENT", "attendingResident", "POINTER", "460", "6", "6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(129);
    addFields_45_0(list);
    addFields_45_1(list);
    return new FileManDD.FileSchema("45", "PTF", "^DGPT(", List.copyOf(list));
  }

  private static void addFields_45_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPECIALTY", "specialty", "POINTER", "0", "2", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROVIDERS", "providers", "MULTIPLE", "PRO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_7_0(list);
    return new FileManDD.FileSchema("45.7", "FACILITY TREATING SPECIALTY", "^DIC(45.7,", List.copyOf(list));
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
      return new State(id, "DGYV", 447, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyv-447-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyv-447-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyv-447-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYV447Entity(EventSourcedEntityContext context) {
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

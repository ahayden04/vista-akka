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
 *   Prefix: A1A3 | Name: MAS UPDATES | ^DIC(9.4) IEN: 155 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 185 total ^DD fields) | Primary File: #45 (^DGPT()
 *   Mapped RPCs: 0 | MUMPS Routines: 3
 */
@Component(id = "vista-a1a3-155")
public class A1A3155Entity extends EventSourcedEntity<A1A3155Entity.State, A1A3155Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("409.3:^SDWL(409.3,", "45:^DGPT(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "45";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 185;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("409.3", buildSchema_409_3());
    map.put("45", buildSchema_45());
    return Map.copyOf(map);
  }

  private static void addFields_409_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORIGINATING DATE", "originatingDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INSTITUTION", "institution", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TRANMISSION STATUS TO ACC", "tranmissionStatusToAcc", "SET_OF_CODES", "0", "4", "", List.of("0:NOT TRANSMITTED", "1:TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("3.1", "DATE OF TRANSMISSION", "dateOfTransmission", "MULTIPLE", "ACCDATE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WAIT LIST TYPE", "waitListType", "SET_OF_CODES", "0", "5", "", List.of("1:PCMM TEAM ASSIGNMENT", "2:PCMM POSITION ASSIGNMENT", "3:SERVICE/SPECIALITY", "4:SPECIFIC CLINIC"), true));
    list.add(new FileManDD.FieldSpec("5", "WL SPECIFIC TEAM", "wlSpecificTeam", "POINTER", "0", "6", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WL SPECIFIC POSITION", "wlSpecificPosition", "POINTER", "0", "7", "404.57", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WL SERVICE/SPECIALTY", "wlServiceSpecialty", "POINTER", "0", "8", "409.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WL SPECIFIC CLINIC", "wlSpecificClinic", "POINTER", "0", "9", "409.32", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.5", "WL SPECIFIC HOSPITAL LOCATION", "wlSpecificHospitalLocation", "POINTER", "0", "24", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "WL APPOINTMENT TYPE", "wlAppointmentType", "POINTER", "0", "26", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORIGINATING USER", "originatingUser", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRIORITY", "priority", "SET_OF_CODES", "0", "11", "", List.of("A:ASAP", "F:FUTURE"), true));
    list.add(new FileManDD.FieldSpec("10.5", "ENROLLMENT PRIORITY", "enrollmentPriority", "SET_OF_CODES", "0", "25", "", List.of("1:GROUP 1", "2:GROUP 2", "3:GROUP 3", "4:GROUP 4", "5:GROUP 5", "6:GROUP 6", "7:GROUP 7", "8:GROUP 8"), false));
    list.add(new FileManDD.FieldSpec("11", "REQUEST BY", "requestBy", "SET_OF_CODES", "0", "12", "", List.of("1:PROVIDER", "2:PATIENT"), true));
    list.add(new FileManDD.FieldSpec("12", "PROVIDER", "provider", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SCHEDULED DATE OF APPT", "scheduledDateOfAppt", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "DATE APPT. MADE", "dateApptMade", "DATE_FM", "SDAPT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "APPT CLINIC", "apptClinic", "POINTER", "SDAPT", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "APPT INSTITUTION", "apptInstitution", "POINTER", "SDAPT", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "APPT STOP CODE", "apptStopCode", "POINTER", "SDAPT", "4", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "APPT CREDIT STOP CODE", "apptCreditStopCode", "POINTER", "SDAPT", "5", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.6", "APPT STATION NUMBER", "apptStationNumber", "STRING", "SDAPT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "APPT CLERK", "apptClerk", "POINTER", "SDAPT", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.8", "APPT STATUS", "apptStatus", "SET_OF_CODES", "SDAPT", "8", "", List.of("R:Scheduled/Kept", "I:Inpatient", "NS:No-Show", "NSR:No_Show, Rescheduled", "CP:Canceled by Patient", "CPR:Canceled by Patient, Rescheduled", "CC:Canceled by Clinic", "CCR:Canceled by Clinic, Rescheduled", "NT:No Action Taken"), false));
    list.add(new FileManDD.FieldSpec("14", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", "SC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SERVICE CONNECTED PRIORITY", "serviceConnectedPriority", "SET_OF_CODES", "SC", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DO NOT REMOVE DATE", "doNotRemoveDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "USER ENTERING NO REMOVE", "userEnteringNoRemove", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DO NOT REMOVE REASON", "doNotRemoveReason", "SET_OF_CODES", "DNR", "1", "", List.of("A:Appointment Criteria Not Met", "P:Patient wants another appointment", "PR:Provider wants another appointment", "O:Other"), false));
    list.add(new FileManDD.FieldSpec("18.1", "DO NOT REMOVE COMMENT", "doNotRemoveComment", "STRING", "DNR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE DISPOSITIONED", "dateDispositioned", "DATE_FM", "DIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DISPOSITIONED BY", "dispositionedBy", "POINTER", "DIS", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DISPOSITION", "disposition", "SET_OF_CODES", "DIS", "3", "", List.of("D:DEATH", "NC:REMOVED/NON-VA CARE", "SA:REMOVED/SCHEDULED-ASSIGNED", "CC:REMOVED/VA CONTRACT CARE", "NN:REMOVED/NO LONGER NECESSARY", "ER:ENTERED IN ERROR", "TR:TRANSFERRED", "CL:CHANGED CLINIC", "EA:REMOVED/EXTERNAL APP"), false));
    list.add(new FileManDD.FieldSpec("22", "DESIRED DATE OF APPOINTMENT", "desiredDateOfAppointment", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "CURRENT STATUS", "currentStatus", "SET_OF_CODES", "0", "17", "", List.of("O:OPEN", "C:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("24", "AUDIT POINTER", "auditPointer", "MULTIPLE", "AU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COMMENTS", "comments", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PACKAGE ORIGINATING", "packageOriginating", "SET_OF_CODES", "0", "19", "", List.of("SD:SCHEDULING", "PCMM:PCMM"), false));
    list.add(new FileManDD.FieldSpec("27", "EWL ENROLLEE STATUS", "ewlEnrolleeStatus", "SET_OF_CODES", "0", "20", "", List.of("N:NEW", "E:ESTABLISHED", "P:PRIOR", "U:UNDETERMINED"), false));
    list.add(new FileManDD.FieldSpec("27.1", "EWL ENROLLEE DATE USED", "ewlEnrolleeDateUsed", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.2", "EWL ENROLLEE DATABASE FILE", "ewlEnrolleeDatabaseFile", "SET_OF_CODES", "1", "4", "", List.of("0:NONE", "1:TREATING FACILITY", "2:PATIENT ENROLLMENT", "3:OUTPATIENT ENCOUNTER", "4:KLF DOWNLOAD"), false));
    list.add(new FileManDD.FieldSpec("28", "EDITING USER", "editingUser", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "REOPEN REASON", "reopenReason", "SET_OF_CODES", "1", "1", "", List.of("CC:INACTIVATED CLINIC", "CA:CANCELED APPOINTMENT", "DE:DATE OF DEATH ERROR", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("30", "REOPEN COMMENT", "reopenComment", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "REJECTION FLAG", "rejectionFlag", "SET_OF_CODES", "FLAGS", "2", "", List.of("1:REJECTED"), false));
    list.add(new FileManDD.FieldSpec("33", "SCHEDULING REMINDER FLAG", "schedulingReminderFlag", "SET_OF_CODES", "FLAGS", "3", "", List.of("Y:TICKLER FLAG"), false));
    list.add(new FileManDD.FieldSpec("34", "INTRA TRANSFER FLAG", "intraTransferFlag", "SET_OF_CODES", "FLAGS", "4", "", List.of("1:INTRA TRANSFER FLAG"), false));
    list.add(new FileManDD.FieldSpec("36", "120 DAYS FIELD", "f36_120DaysField", "SET_OF_CODES", "FLAGS", "6", "", List.of("1:NO APPOINTMENT", "2:WITH APPOINTMENT"), false));
    list.add(new FileManDD.FieldSpec("37", "CHANGED CLINIC PARENT POINTER", "changedClinicParentPointer", "POINTER", "0", "22", "409.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "MULTI TEAM FLAG", "multiTeamFlag", "SET_OF_CODES", "FLAGS", "5", "", List.of("1:MULTI TEAM LOCATION", "0:SINGL TEAM LOCATION"), false));
    list.add(new FileManDD.FieldSpec("39", "120 DAY APPT CREATED", "f39_120DayApptCreated", "SET_OF_CODES", "FLAGS", "1", "", List.of("1:APPT CREATED"), false));
    list.add(new FileManDD.FieldSpec("44", "PATIENT CONTACT", "patientContact", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "VS AUDIT", "vsAudit", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(56);
    addFields_409_3_0(list);
    return new FileManDD.FileSchema("409.3", "SD WAIT LIST", "^SDWL(409.3,", List.copyOf(list));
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(45) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      String admissionDate,
      Double facility,
      String feeBasis,
      String suffix,
      String status,
      String closedOutBy,
      String firstClosedOutAt,
      String closeOutFile,
      String meansTestIndicator,
      String typeOfRecord,
      String correspondingPtfRecord,
      String censusDate,
      String initialDateOfService,
      Double number,
      String sourceOfAdmission,
      String admittingEligibility,
      String transferingFacility,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "45",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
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
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("101", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
      if (admissionDate != null && !admissionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, admissionDate);
      if (facility != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(facility));
      if (feeBasis != null && !feeBasis.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, feeBasis);
      if (suffix != null && !suffix.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, suffix);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, status);
      if (closedOutBy != null && !closedOutBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, closedOutBy);
      if (firstClosedOutAt != null && !firstClosedOutAt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, firstClosedOutAt);
      if (closeOutFile != null && !closeOutFile.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, closeOutFile);
      if (meansTestIndicator != null && !meansTestIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, meansTestIndicator);
      if (typeOfRecord != null && !typeOfRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, typeOfRecord);
      if (correspondingPtfRecord != null && !correspondingPtfRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, correspondingPtfRecord);
      if (censusDate != null && !censusDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, censusDate);
      if (initialDateOfService != null && !initialDateOfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, initialDateOfService);
      if (sourceOfAdmission != null && !sourceOfAdmission.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(1, sourceOfAdmission);
      if (admittingEligibility != null && !admittingEligibility.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(8, admittingEligibility);
      if (transferingFacility != null && !transferingFacility.isEmpty()) byNode.computeIfAbsent("101", k -> new LinkedHashMap<>()).put(2, transferingFacility);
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
      return new State(id, "A1A3", 155, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("a1a3-155-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("a1a3-155-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("a1a3-155-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public A1A3155Entity(EventSourcedEntityContext context) {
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

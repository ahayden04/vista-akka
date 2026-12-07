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
 *   Prefix: ROR | Name: CLINICAL CASE REGISTRIES | ^DIC(9.4) IEN: 540 | Wave: 2
 *   Owned FileMan Files: 20 (20 with live ^DD schemas, 273 total ^DD fields) | Primary File: #798 (^RORDATA(798,)
 *   Mapped RPCs: 58 | MUMPS Routines: 247
 */
@Component(id = "vista-ror-540")
public class ROR540Entity extends EventSourcedEntity<ROR540Entity.State, ROR540Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("798:^RORDATA(798,", "798.1:^ROR(798.1,", "798.2:^ROR(798.2,", "798.3:^RORDATA(798.3,", "798.4:^RORDATA(798.4,", "798.5:^ROR(798.5,", "798.6:^ROR(798.6,", "798.7:^RORDATA(798.7,", "798.8:^RORDATA(798.8,", "798.9:^ROR(798.9,", "799.1:^ROR(799.1,", "799.2:^ROR(799.2,", "799.31:^ROR(799.31,", "799.33:^ROR(799.33,", "799.34:^ROR(799.34,", "799.4:^RORDATA(799.4,");
  public static final List<String> MAPPED_RPCS = List.of("ROR GET M VERSION", "ROR LOG MESSAGE DETAILS", "ROR REPORT RETRIEVE", "ROR REPORT SCHEDULE", "ROR TASK INFO", "ROR TASK LIST", "ROR GUI ACCESS", "ROR TASK DELETE", "ROR LOG GET LIST", "ROR LOG GET MESSAGES", "ROR GUI PARAMETER GET", "ROR GUI PARAMETER SET", "ROR LOG GET ACCESS VIOLATIONS", "ROR LIST REGISTRY USERS", "ROR GET REGISTRY INFO", "ROR REPORTS AVAILABLE");
  public static final String PRIMARY_FILE_NUM = "798";
  public static final int DD_FILES_TYPED = 20;
  public static final int DD_FIELDS_TYPED = 273;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("798", buildSchema_798());
    map.put("798.1", buildSchema_798_1());
    map.put("798.2", buildSchema_798_2());
    map.put("798.3", buildSchema_798_3());
    map.put("798.4", buildSchema_798_4());
    map.put("798.5", buildSchema_798_5());
    map.put("798.6", buildSchema_798_6());
    map.put("798.7", buildSchema_798_7());
    map.put("798.8", buildSchema_798_8());
    map.put("798.9", buildSchema_798_9());
    map.put("799.1", buildSchema_799_1());
    map.put("799.2", buildSchema_799_2());
    map.put("799.31", buildSchema_799_31());
    map.put("799.33", buildSchema_799_33());
    map.put("799.34", buildSchema_799_34());
    map.put("799.4", buildSchema_799_4());
    map.put("799.49", buildSchema_799_49());
    map.put("799.51", buildSchema_799_51());
    map.put("799.53", buildSchema_799_53());
    map.put("799.6", buildSchema_799_6());
    return Map.copyOf(map);
  }

  private static void addFields_798_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "798.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REGISTRY", "registry", "POINTER", "0", "2", "798.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE CONFIRMED", "dateConfirmed", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "CONFIRMED BY", "confirmedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("0:Confirmed", "4:Pending", "5:Deleted"), false));
    list.add(new FileManDD.FieldSpec("3.1", "SELECTION RULE", "selectionRule", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "DATE SELECTED", "dateSelected", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "LOCATION SELECTED", "locationSelected", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UPDATE DEMOGRAPHICS", "updateDemographics", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.1", "DEMOGRAPHICS UPDATED", "demographicsUpdated", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "UPDATE LOCAL REGISTRY DATA", "updateLocalRegistryData", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.1", "LOCAL DATA UPDATED", "localDataUpdated", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE DELETED", "dateDeleted", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "DELETED BY", "deletedBy", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE", "active", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "DATA ACKNOWLEDGED UNTIL", "dataAcknowledgedUntil", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "DATA EXTRACTED UNTIL", "dataExtractedUntil", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE ID", "messageId", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DON'T SEND", "donTSend", "SET_OF_CODES", "2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "PENDING PATIENT COMMENT", "pendingPatientComment", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LOCAL FIELD", "localField", "MULTIPLE", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_798_0(list);
    return new FileManDD.FileSchema("798", "ROR REGISTRY RECORD", "^RORDATA(798,", List.copyOf(list));
  }

  private static void addFields_798_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REGISTRY NAME", "registryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REGISTRY UPDATED UNTIL", "registryUpdatedUntil", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA EXTRACTED UNTIL", "dataExtractedUntil", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SELECTION RULE", "selectionRule", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "BEFORE UPDATE", "beforeUpdate", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "AFTER UPDATE", "afterUpdate", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EXTRACT PERIOD FOR NEW PATIENT", "extractPeriodForNewPatient", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ENABLE LOG", "enableLog", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.1", "LOG EVENT", "logEvent", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE BUILDER", "messageBuilder", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REGISTRY STATUS", "registryStatus", "SET_OF_CODES", "0", "7", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("12", "EXTRACTED RESULT", "extractedResult", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PROTOCOL", "protocol", "POINTER", "9", "1", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "MAXIMUM MESSAGE SIZE", "maximumMessageSize", "NUMBER", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "ALERT FREQUENCY", "alertFrequency", "NUMBER", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "NATIONAL NOTIFICATION E-MAIL", "nationalNotificationEMail", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NOTIFICATION", "notification", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.1", "LAG DAYS", "lagDays", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SECURITY KEY", "securityKey", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "NUMBER OF PATIENTS", "numberOfPatients", "NUMBER", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "NUMBER OF PENDING PATIENTS", "numberOfPendingPatients", "NUMBER", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.3", "HL7 ATTEMPT COUNTER", "hl7AttemptCounter", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.01", "AUTOMATIC BACKPULL", "automaticBackpull", "POINTER", "21", "1", "799.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.04", "LOCAL DATA RESENT", "localDataResent", "DATE_FM", "21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.05", "HDT DATE/TIME", "hdtDateTime", "DATE_FM", "21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LAST BATCH CONTROL ID", "lastBatchControlId", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ENABLE PROTOCOLS", "enableProtocols", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("26", "EXCLUDE EMPLOYEES", "excludeEmployees", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("27", "AVAILABLE REPORTS", "availableReports", "STRING", "27", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "LOCAL TEST NAME", "localTestName", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LOCAL DRUG NAME", "localDrugName", "MULTIPLE", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "REPORT STATS", "reportStats", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "AUTO-CONFIRM", "autoConfirm", "SET_OF_CODES", "6", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_798_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_798_1_0(list);
    return new FileManDD.FileSchema("798.1", "ROR REGISTRY PARAMETERS", "^ROR(798.1,", List.copyOf(list));
  }

  private static void addFields_798_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE NAME", "ruleName", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "EXPRESSION", "expression", "STRING", "1", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FILE", "file", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATA ELEMENT", "dataElement", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CODING SYSTEM", "codingSystem", "POINTER", "5", "1", "80.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_798_2_0(list);
    return new FileManDD.FileSchema("798.2", "ROR SELECTION RULE", "^ROR(798.2,", List.copyOf(list));
  }

  private static void addFields_798_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ERROR", "error", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EVENT", "event", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_798_3_0(list);
    return new FileManDD.FileSchema("798.3", "ROR PATIENT EVENTS", "^RORDATA(798.3,", List.copyOf(list));
  }

  private static void addFields_798_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "1", "3", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1112", "ZIP+4", "zip4", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".301", "SERVICE CONNECTED?", "serviceConnected", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".302", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".323", "PERIOD OF SERVICE", "periodOfService", "POINTER", "1", "5", "21", List.of(), false));
    list.add(new FileManDD.FieldSpec(".351", "DATE OF DEATH", "dateOfDeath", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3721", "RATED DISABILITIES DATA", "ratedDisabilitiesData", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RACE AND ETHNICITY DATA", "raceAndEthnicityData", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "OLD SSN", "oldSsn", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "OLD ICN", "oldIcn", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991", "INTEGRATION CONTROL NUMBER", "integrationControlNumber", "STRING", "1", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_798_4_0(list);
    return new FileManDD.FileSchema("798.4", "ROR PATIENT", "^RORDATA(798.4,", List.copyOf(list));
  }

  private static void addFields_798_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REGISTRY", "registry", "POINTER", "0", "1", "798.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ICD CODE", "icdCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ICD PROCEDURE CODE", "icdProcedureCode", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INPATIENT CPT CODE", "inpatientCptCode", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_798_5_0(list);
    return new FileManDD.FileSchema("798.5", "ROR ICD SEARCH", "^ROR(798.5,", List.copyOf(list));
  }

  private static void addFields_798_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DRUG CLASS", "drugClass", "POINTER", "0", "1", "50.605", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REGISTRY", "registry", "POINTER", "0", "2", "798.1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_798_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_798_6_0(list);
    return new FileManDD.FileSchema("798.6", "ROR PHARMACY CODE", "^ROR(798.6,", List.copyOf(list));
  }

  private static void addFields_798_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY", "activity", "SET_OF_CODES", "0", "3", "", List.of("0:Other", "1:Registry Update", "2:Data Extraction", "3:Acknowledgement", "4:Hist. Extraction", "5:Report", "6:Access Violation", "7:ROR TASK", "8:Registry Setup"), false));
    list.add(new FileManDD.FieldSpec("2", "JOB NUMBER", "jobNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REGISTRY", "registry", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MESSAGE", "message", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "END DATE/TIME", "endDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "PROCESSED PATIENTS", "processedPatients", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "PATIENTS WITH ERRORS", "patientsWithErrors", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "RATE", "rate", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER", "user", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TASK NUMBER", "taskNumber", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_798_7_0(list);
    return new FileManDD.FileSchema("798.7", "ROR LOG", "^RORDATA(798.7,", List.copyOf(list));
  }

  private static void addFields_798_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TASK NUMBER", "taskNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:Generic", "2:Report"), true));
    list.add(new FileManDD.FieldSpec(".03", "REGISTRY", "registry", "POINTER", "0", "3", "798.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "REPORT", "report", "POINTER", "0", "4", "799.34", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DESCRIPTION", "description", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CREATION TIME", "creationTime", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "USER", "user", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "USER COMMENT", "userComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "STATUS", "status", "SET_OF_CODES", "2", "1", "", List.of("3:Inactive> Finished", "5:Inactive> Interrupted", "100:Inactive> Crashed", "101:Inactive> Errors", "102:Active> Suspended", "103:Active> Stopping"), false));
    list.add(new FileManDD.FieldSpec("2.02", "COMPLETION TIME", "completionTime", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "LOG", "log", "POINTER", "2", "3", "798.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "JOB NUMBER", "jobNumber", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBTASK", "subtask", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROGRESS", "progress", "NUMBER", "P", "E1,255", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACTION", "action", "SET_OF_CODES", "A", "E1,255", "", List.of("1:Suspend", "2:Stop"), false));
    list.add(new FileManDD.FieldSpec("7", "REPORT ELEMENT", "reportElement", "MULTIPLE", "RI", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_798_8_0(list);
    return new FileManDD.FileSchema("798.8", "ROR TASK", "^RORDATA(798.8,", List.copyOf(list));
  }

  private static void addFields_798_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "LAB TEST", "labTest", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_798_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_798_9_0(list);
    return new FileManDD.FileSchema("798.9", "ROR LAB SEARCH", "^ROR(798.9,", List.copyOf(list));
  }

  private static void addFields_799_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("3:Lab Group", "4:Drug Group", "5:BMI Group", "6:MELD Group", "7:Renal Group"), true));
    list.add(new FileManDD.FieldSpec(".03", "REGISTRY", "registry", "POINTER", "0", "3", "798.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE OF INACTIVATION", "dateOfInactivation", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_799_1_0(list);
    return new FileManDD.FileSchema("799.1", "ROR LIST ITEM", "^ROR(799.1,", List.copyOf(list));
  }

  private static void addFields_799_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE", "file", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PARENT", "parent", "POINTER", "0", "2", "799.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA ELEMENT", "dataElement", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "API", "api", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_799_2_0(list);
    return new FileManDD.FileSchema("799.2", "ROR METADATA", "^ROR(799.2,", List.copyOf(list));
  }

  private static void addFields_799_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_799_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_799_31_0(list);
    return new FileManDD.FileSchema("799.31", "ROR XML ITEM", "^ROR(799.31,", List.copyOf(list));
  }

  private static void addFields_799_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_799_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_799_33_0(list);
    return new FileManDD.FileSchema("799.33", "ROR DATA AREA", "^ROR(799.33,", List.copyOf(list));
  }

  private static void addFields_799_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BACKGROUND PROCESSING?", "backgroundProcessing", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SHARED TEMPLATES", "sharedTemplates", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE OF INACTIVATION", "dateOfInactivation", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETER PANELS", "parameterPanels", "STRING", "1", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "REPORT BUILDER", "reportBuilder", "STRING", "10.01", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DEFAULT PARAMETERS", "defaultParameters", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DEFAULT SORTING", "defaultSorting", "WORD_PROCESSING", "12", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_799_34_0(list);
    return new FileManDD.FileSchema("799.34", "ROR REPORT PARAMETERS", "^ROR(799.34,", List.copyOf(list));
  }

  private static void addFields_799_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REGISTRY RECORD", "registryRecord", "POINTER", "0", "1", "798", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLINICAL AIDS", "clinicalAids", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".03", "CLINICAL AIDS DATE", "clinicalAidsDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATION", "station", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "DATE CDC FORM COMPLETED", "dateCdcFormCompleted", "DATE_FM", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "STATUS AT REPORT", "statusAtReport", "SET_OF_CODES", "9", "2", "", List.of("1:HIV (NOT AIDS)", "2:AIDS"), false));
    list.add(new FileManDD.FieldSpec("9.03", "AGE AT HIV DIAGNOSIS", "ageAtHivDiagnosis", "NUMBER", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.04", "AGE AT AIDS DIAGNOSIS", "ageAtAidsDiagnosis", "NUMBER", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.05", "CDC FORM COMPLETED BY", "cdcFormCompletedBy", "POINTER", "9", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.06", "STATE/TERRITORY OF DEATH", "stateTerritoryOfDeath", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.07", "COUNTRY OF BIRTH", "countryOfBirth", "SET_OF_CODES", "9", "7", "", List.of("1:U.S.", "7:U.S. DEPENDENCIES AND POSSESSIONS (INCLUDING PUERTO RICO)", "8:OTHER", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("9.08", "DEPENDENCY OR POSSESSION NAME", "dependencyOrPossessionName", "STRING", "9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.09", "OTHER COUNTRY DESCRIPTION", "otherCountryDescription", "STRING", "9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "ONSET OF ILLNESS/AIDS- CITY", "onsetOfIllnessAidsCity", "STRING", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.11", "ONSET OF ILLNESS/AIDS- COUNTY", "onsetOfIllnessAidsCounty", "STRING", "9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.12", "ONSET OF ILLNESS/AIDS- STATE", "onsetOfIllnessAidsState", "POINTER", "9", "12", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.13", "ONSET OF ILLNESS/AIDS- COUNTRY", "onsetOfIllnessAidsCountry", "STRING", "9", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.14", "ONSET OF ILLNESS/AIDS- ZIP", "onsetOfIllnessAidsZip", "STRING", "9", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.9", "PATIENT STATUS", "patientStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AIDS INDICATOR DISEASE", "aidsIndicatorDisease", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "RECORD REVIEWED", "recordReviewed", "SET_OF_CODES", "11", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11.02", "DATE ASYMPTOMATIC", "dateAsymptomatic", "DATE_FM", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.03", "DATE SYMPTOMATIC", "dateSymptomatic", "DATE_FM", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "IMMUNODEF THAT DISQUALIFIES", "immunodefThatDisqualifies", "SET_OF_CODES", "11", "4", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("11.05", "RVCT CASE NO.", "rvctCaseNo", "NUMBER", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "AIDS DX - HOSPITAL", "aidsDxHospital", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "AIDS DX - CITY", "aidsDxCity", "STRING", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.03", "AIDS DX - STATE", "aidsDxState", "POINTER", "12", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "AIDS DX - COUNTRY", "aidsDxCountry", "STRING", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "AIDS DX - FACILITY SETTING", "aidsDxFacilitySetting", "SET_OF_CODES", "12", "5", "", List.of("1:PUBLIC", "2:PRIVATE", "3:FEDERAL", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("12.06", "AIDS DX - FACILITY TYPE", "aidsDxFacilityType", "SET_OF_CODES", "12", "6", "", List.of("01:PHYSICIAN,HMO", "31:HOSPITAL,INPATIENT", "88:OTHER"), false));
    list.add(new FileManDD.FieldSpec("12.07", "AIDS DX - OTHER FACILITY TYPE", "aidsDxOtherFacilityType", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.08", "HIV DX - FIRST DIAGNOSED HERE", "hivDxFirstDiagnosedHere", "SET_OF_CODES", "12", "8", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.01", "SEX RELATIONS W/MALE PARTNER", "sexRelationsWMalePartner", "SET_OF_CODES", "14", "1", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.02", "SEX RELATIONS W/FEMALE PARTNER", "sexRelationsWFemalePartner", "SET_OF_CODES", "14", "2", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.03", "IV DRUGS AFTER 77 AND PRE HIV", "ivDrugsAfter77AndPreHiv", "SET_OF_CODES", "14", "3", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.04", "REC'D CLOTTING FACTORS", "recDClottingFactors", "SET_OF_CODES", "14", "4", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.05", "TYPE OF HEMOPHILIA", "typeOfHemophilia", "SET_OF_CODES", "14", "5", "", List.of("1:HEMOPHILIA A (FACTOR VIII)", "2:HEMOPHILIA B (FACTOR IX)", "8:OTHER"), false));
    list.add(new FileManDD.FieldSpec("14.06", "OTHER HEMOPHILIA DESCRIPTION", "otherHemophiliaDescription", "STRING", "14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.07", "SR WITH IV DRUG USER", "srWithIvDrugUser", "SET_OF_CODES", "14", "7", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.08", "SR WITH BISEXUAL MAN", "srWithBisexualMan", "SET_OF_CODES", "14", "8", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.09", "SR W HEMOPHILIA/COAG DISORDER", "srWHemophiliaCoagDisorder", "SET_OF_CODES", "14", "9", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.1", "SR W TRANS RECIPIENT WITH AIDS", "srWTransRecipientWithAids", "SET_OF_CODES", "14", "10", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.11", "TRANSPLANT RECIP-DOCUMNTD HIV", "transplantRecipDocumntdHiv", "SET_OF_CODES", "14", "11", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.12", "SR W AIDS/HIV INFECTION", "srWAidsHivInfection", "SET_OF_CODES", "14", "12", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.13", "TRANS AFTER 77 AND BEFORE HIV", "transAfter77AndBeforeHiv", "SET_OF_CODES", "14", "13", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.14", "DATE OF FIRST TRANSFUSION", "dateOfFirstTransfusion", "DATE_FM", "14", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.15", "DATE OF LAST TRANSFUSION", "dateOfLastTransfusion", "DATE_FM", "14", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.16", "TRANSPLANT OR ARTIF INSEMIN", "transplantOrArtifInsemin", "SET_OF_CODES", "14", "16", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.17", "WORK IN HEALTH CARE OR LAB", "workInHealthCareOrLab", "SET_OF_CODES", "14", "17", "", List.of("0:NO", "1:YES", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("14.18", "OCCUPATION", "occupation", "STRING", "14", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.01", "HIV-1 EIA", "hiv1Eia", "SET_OF_CODES", "16", "1", "", List.of("1:POSITIVE", "0:NEGATIVE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.02", "HIV-1 EIA DATE", "hiv1EiaDate", "DATE_FM", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.03", "HIV-1/HIV-2 EIA", "hiv1Hiv2Eia", "SET_OF_CODES", "16", "3", "", List.of("1:POSITIVE", "0:NEGATIVE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.04", "HIV-1/HIV-2 EIA DATE", "hiv1Hiv2EiaDate", "DATE_FM", "16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.05", "HIV-1 WESTERN BLOT/IFA", "hiv1WesternBlotIfa", "SET_OF_CODES", "16", "5", "", List.of("1:POSITIVE", "0:NEGATIVE", "8:INDETERMINATE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.06", "HIV-1 WESTERN BLOT/IFA DATE", "hiv1WesternBlotIfaDate", "DATE_FM", "16", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.07", "OTHER HIV ANTIBODY TEST", "otherHivAntibodyTest", "SET_OF_CODES", "16", "7", "", List.of("1:POSITIVE", "0:NEGATIVE", "8:INDETERMINATE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.08", "OTHER HIV ANTIBODY TEST DATE", "otherHivAntibodyTestDate", "DATE_FM", "16", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.09", "OTHER HIV ANTIBODY TEST DESC", "otherHivAntibodyTestDesc", "STRING", "16", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.11", "* HIV-2 SERUM EIA", "hiv2SerumEia", "SET_OF_CODES", "16", "11", "", List.of("1:POSITIVE", "0:NEGATIVE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.12", "* HIV-2 SERUM EIA DATE", "hiv2SerumEiaDate", "DATE_FM", "16", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.13", "* HIV-2 WESTERN BLOT", "hiv2WesternBlot", "SET_OF_CODES", "16", "13", "", List.of("1:POSITIVE", "0:NEGATIVE", "8:INDETERMINATE", "9:NOT DONE"), false));
    list.add(new FileManDD.FieldSpec("16.14", "* HIV-2 WESTERN BLOT DATE", "hiv2WesternBlotDate", "DATE_FM", "16", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "HIV CULTURE DETECTION TEST", "hivCultureDetectionTest", "DATE_FM", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.02", "HIV ANTIGEN DETECTION TEST", "hivAntigenDetectionTest", "DATE_FM", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.03", "HIV PCR, DNA, OR RNA PROBE", "hivPcrDnaOrRnaProbe", "DATE_FM", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.04", "TYPE OF OTHER POSITIVE TEST", "typeOfOtherPositiveTest", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.05", "DATE OTHER POS DETECTION TEST", "dateOtherPosDetectionTest", "DATE_FM", "18", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.06", "LAST DOCUMNTD NEG HIV TEST", "lastDocumntdNegHivTest", "DATE_FM", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.07", "TYPE FOR LAST NEG TEST", "typeForLastNegTest", "STRING", "18", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.08", "PHYS DOCUMNTD DIAGNOSIS?", "physDocumntdDiagnosis", "SET_OF_CODES", "18", "8", "", List.of("1:YES", "0:NO", "9:UNKNONW"), false));
    list.add(new FileManDD.FieldSpec("18.09", "DATE PHYS DOCUMNTD DIAG", "datePhysDocumntdDiag", "DATE_FM", "18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.1", "DETECTABLE VIRAL LOAD TEST", "detectableViralLoadTest", "SET_OF_CODES", "18", "10", "", List.of("11:NASBA (Organon)", "12:RT-PCR (Roche)", "13:bDNA (Chiron)", "18:Other"), false));
    list.add(new FileManDD.FieldSpec("18.11", "DETECTABLE VIRAL LOAD RESULT", "detectableViralLoadResult", "NUMBER", "18", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.12", "DETECTABLE VIRAL LOAD DATE", "detectableViralLoadDate", "DATE_FM", "18", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.13", "POSITIVE HIV DETECTION TEST", "positiveHivDetectionTest", "SET_OF_CODES", "18", "13", "", List.of("1:CULTURE", "2:ANTIGEN", "3:PCR, DNA OR RNA PROBE"), false));
    list.add(new FileManDD.FieldSpec("20.01", "CD4+ COUNT FOR CDC", "cd4CountForCdc", "NUMBER", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "CD4+ COUNT FOR CDC DATE", "cd4CountForCdcDate", "DATE_FM", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "CD4+ PERCENT FOR CDC", "cd4PercentForCdc", "NUMBER", "20", "3", "", List.of(), false));
  }

  private static void addFields_799_4_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("20.04", "CD4+ PERCENT FOR CDC DATE", "cd4PercentForCdcDate", "DATE_FM", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.05", "CD4 COUNT FIRST <200", "cd4CountFirst200", "NUMBER", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.06", "CD4 COUNT FIRST <200 DATE", "cd4CountFirst200Date", "DATE_FM", "20", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.07", "CD4 PERCENT FIRST <14%", "cd4PercentFirst14", "NUMBER", "20", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.08", "CD4 PERCENT FIRST <14% DATE", "cd4PercentFirst14Date", "DATE_FM", "20", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.01", "PATIENT BEEN INFORMED OF HIV", "patientBeenInformedOfHiv", "SET_OF_CODES", "22", "1", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.02", "PARTNERS NOTIFIED BY", "partnersNotifiedBy", "SET_OF_CODES", "22", "2", "", List.of("1:Health Dept.", "2:Physician/Provider", "3:Patient", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("22.03", "HIV RELATED MED SERVICES", "hivRelatedMedServices", "SET_OF_CODES", "22", "3", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.04", "RCVD ANTI-RETROVIRAL THERAPY", "rcvdAntiRetroviralTherapy", "SET_OF_CODES", "22", "4", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.05", "RECEIVED PCP PROPHYLAXIS", "receivedPcpProphylaxis", "SET_OF_CODES", "22", "5", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.06", "ENROLLED AT CLINCAL TRIAL", "enrolledAtClincalTrial", "SET_OF_CODES", "22", "6", "", List.of("1:NIH SPONSORED", "2:OTHER", "3:NONE", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.07", "ENROLLED AT CLINIC", "enrolledAtClinic", "SET_OF_CODES", "22", "7", "", List.of("1:HRSA SPONSORED", "2:OTHER", "3:NONE", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.08", "PRIMARY REIMBURSER FOR MED RX", "primaryReimburserForMedRx", "SET_OF_CODES", "22", "8", "", List.of("1:MEDICAID", "2:PRIMARY INS/HMO", "3:NO COVERAGE", "4:OTHER PUBLIC FUNDS", "7:CLINICAL TRIAL/GOVMNT PROGRAM", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22.09", "SUBSTANCE ABUSE TREATMENT", "substanceAbuseTreatment", "SET_OF_CODES", "22", "9", "", List.of("1:YES", "0:NO", "8:N/A", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23.01", "GYNECOLOGY OR OBSTETRIC CARE", "gynecologyOrObstetricCare", "SET_OF_CODES", "23", "1", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23.02", "CURRENTLY PREGNANT", "currentlyPregnant", "SET_OF_CODES", "23", "2", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23.03", "DELIVERED LIVE BORN INFANT", "deliveredLiveBornInfant", "SET_OF_CODES", "23", "3", "", List.of("1:YES", "0:NO", "3:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23.04", "CHILD'S DATE OF BIRTH", "childSDateOfBirth", "DATE_FM", "23", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.05", "CHILD'S HOSPITAL OF BIRTH", "childSHospitalOfBirth", "STRING", "23", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.06", "CHILD'S HOSPITAL - CITY", "childSHospitalCity", "STRING", "23", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.07", "CHILD'S HOSPITAL - STATE", "childSHospitalState", "STRING", "23", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "CDC COMMENTS", "cdcComments", "WORD_PROCESSING", "25", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(102);
    addFields_799_4_0(list);
    addFields_799_4_1(list);
    return new FileManDD.FileSchema("799.4", "ROR HIV RECORD", "^RORDATA(799.4,", List.copyOf(list));
  }

  private static void addFields_799_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISEASE NAME", "diseaseName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INITIAL DIAGNOSIS VALUES", "initialDiagnosisValues", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SEQUENTIAL NUMBER", "sequentialNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "METHOD DESCRIPTION", "methodDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_799_49_0(list);
    return new FileManDD.FileSchema("799.49", "ROR AIDS INDICATOR DISEASE", "^ROR(799.49,", List.copyOf(list));
  }

  private static void addFields_799_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REGISTRY", "registry", "POINTER", "0", "2", "798.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DRUG GROUP", "drugGroup", "POINTER", "0", "3", "799.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "VA GENERIC", "vaGeneric", "POINTER", "0", "4", "50.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_799_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_799_51_0(list);
    return new FileManDD.FileSchema("799.51", "ROR GENERIC DRUG", "^ROR(799.51,", List.copyOf(list));
  }

  private static void addFields_799_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE OF INACTIVATION", "dateOfInactivation", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REGISTRY", "registry", "POINTER", "0", "3", "798.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "1", "E1,200", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_799_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_799_53_0(list);
    return new FileManDD.FileSchema("799.53", "ROR LOCAL FIELD", "^ROR(799.53,", List.copyOf(list));
  }

  private static void addFields_799_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:Auto (HL7 messages)", "2:Manual (host files)"), true));
    list.add(new FileManDD.FieldSpec(".03", "START DATE", "startDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "END DATE", "endDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENTS PER BATCH", "patientsPerBatch", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAXIMUM MESSAGE SIZE", "maximumMessageSize", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ACTIVATION DATE", "activationDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BASE FILE NAME", "baseFileName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NATIONAL", "national", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DATA AREA", "dataArea", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OUTPUT DIRECTORY", "outputDirectory", "STRING", "2", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REGISTRY NAME", "registryName", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TASK", "task", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_799_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_799_6_0(list);
    return new FileManDD.FileSchema("799.6", "ROR HISTORICAL DATA EXTRACTION", "^RORDATA(799.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(798) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patientName,
      String registry,
      String dateEntered,
      String dateConfirmed,
      String status,
      String updateDemographics,
      String updateLocalRegistryData,
      String demographicsUpdated,
      String localDataUpdated,
      String confirmedBy,
      String dateDeleted,
      String deletedBy,
      String dataAcknowledgedUntil,
      String dataExtractedUntil,
      String messageId,
      String donTSend,
      String pendingPatientComment,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "798",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patientName);
      if (registry != null && !registry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, registry);
      if (dateEntered != null && !dateEntered.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, dateEntered);
      if (dateConfirmed != null && !dateConfirmed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dateConfirmed);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, status);
      if (updateDemographics != null && !updateDemographics.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, updateDemographics);
      if (updateLocalRegistryData != null && !updateLocalRegistryData.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, updateLocalRegistryData);
      if (demographicsUpdated != null && !demographicsUpdated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, demographicsUpdated);
      if (localDataUpdated != null && !localDataUpdated.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, localDataUpdated);
      if (confirmedBy != null && !confirmedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, confirmedBy);
      if (dateDeleted != null && !dateDeleted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dateDeleted);
      if (deletedBy != null && !deletedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, deletedBy);
      if (dataAcknowledgedUntil != null && !dataAcknowledgedUntil.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, dataAcknowledgedUntil);
      if (dataExtractedUntil != null && !dataExtractedUntil.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, dataExtractedUntil);
      if (messageId != null && !messageId.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, messageId);
      if (donTSend != null && !donTSend.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, donTSend);
      if (pendingPatientComment != null && !pendingPatientComment.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(1, pendingPatientComment);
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
      return new State(id, "ROR", 540, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ror-540-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ror-540-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ror-540-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ROR540Entity(EventSourcedEntityContext context) {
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

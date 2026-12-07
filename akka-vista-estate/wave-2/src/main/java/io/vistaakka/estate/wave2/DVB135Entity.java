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
 *   Prefix: DVB | Name: HINQ | ^DIC(9.4) IEN: 135 | Wave: 2
 *   Owned FileMan Files: 23 (23 with live ^DD schemas, 185 total ^DD fields) | Primary File: #31 (^DIC(31,)
 *   Mapped RPCs: 1 | MUMPS Routines: 884
 */
@Component(id = "vista-dvb-135")
public class DVB135Entity extends EventSourcedEntity<DVB135Entity.State, DVB135Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("31:^DIC(31,", "395:^DVB(395,", "395.1:^DVB(395.1,", "395.2:^DVB(395.2,", "395.3:^DVB(395.3,", "395.4:^DVB(395.4,", "395.5:^DVB(395.5,", "395.7:^DVB(395.7,", "396.15:^DVB(396.15,", "396.17:^DVB(396.17,", "396.18:^DVB(396.18,", "396.195:^DVB(396.195,", "396.21:^DVB(396.21,", "396.25:^DVB(396.25,", "396.27:^DVB(396.27,", "396.33:^DVB(396.33,");
  public static final List<String> MAPPED_RPCS = List.of("MPI GETCORRESPONDINGIDS");
  public static final String PRIMARY_FILE_NUM = "31";
  public static final int DD_FILES_TYPED = 23;
  public static final int DD_FIELDS_TYPED = 185;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("31", buildSchema_31());
    map.put("395", buildSchema_395());
    map.put("395.1", buildSchema_395_1());
    map.put("395.2", buildSchema_395_2());
    map.put("395.3", buildSchema_395_3());
    map.put("395.4", buildSchema_395_4());
    map.put("395.5", buildSchema_395_5());
    map.put("395.7", buildSchema_395_7());
    map.put("396.15", buildSchema_396_15());
    map.put("396.17", buildSchema_396_17());
    map.put("396.18", buildSchema_396_18());
    map.put("396.195", buildSchema_396_195());
    map.put("396.21", buildSchema_396_21());
    map.put("396.25", buildSchema_396_25());
    map.put("396.27", buildSchema_396_27());
    map.put("396.33", buildSchema_396_33());
    map.put("396.45", buildSchema_396_45());
    map.put("396.55", buildSchema_396_55());
    map.put("396.9", buildSchema_396_9());
    map.put("396.918", buildSchema_396_918());
    map.put("396.999", buildSchema_396_999());
    map.put("396.9991", buildSchema_396_9991());
    map.put("396.9992", buildSchema_396_9992());
    return Map.copyOf(map);
  }

  private static void addFields_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DX CODE", "dxCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SENSITIVE CONDITION PRINT NAME", "sensitiveConditionPrintName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LONG DESCRIPTION", "longDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RELATED ICD CODES", "relatedIcdCodes", "MULTIPLE", "ICD", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_31_0(list);
    return new FileManDD.FileSchema("31", "DISABILITY CONDITION", "^DIC(31,", List.copyOf(list));
  }

  private static void addFields_395_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "USE HINQ SCREENS?", "useHinqScreens", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "USE HIGH INTENSITY?", "useHighIntensity", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "AUTO-REQUEUE OF IDCU ERRORS", "autoRequeueOfIdcuErrors", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("8", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HINQ MAIL MESSAGES", "hinqMailMessages", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "NEW IDCU INTERFACE", "newIdcuInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("12", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "IDCU ADDRESS", "idcuAddress", "SET_OF_CODES", "HQVD", "1", "", List.of("DMS.BDNE:Philadelphia", "DMS.BDNC:Hines", "DMS.BDNW:Austin", "DMS.BDNM:Midwest", "DMS.BDNS:Philadelphia"), false));
    list.add(new FileManDD.FieldSpec("17", "IDCU USERNAME-PASSWORD", "idcuUsernamePassword", "STRING", "HQVD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "*HINQ device name", "hinqDeviceName", "STRING", "HQVD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "*BATCH DEVICE NAME", "batchDeviceName", "STRING", "HQVD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INSTITUTION/STATION NUMBER", "institutionStationNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "RDPC IP ADDRESS", "rdpcIpAddress", "STRING", "HQIP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "AAC PORT DESIGNATOR", "aacPortDesignator", "NUMBER", "HQIP", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_395_0(list);
    return new FileManDD.FileSchema("395", "DVB PARAMETERS", "^DVB(395,", List.copyOf(list));
  }

  private static void addFields_395_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_395_1_0(list);
    return new FileManDD.FileSchema("395.1", "ENTITLEMENT CODES", "^DVB(395.1,", List.copyOf(list));
  }

  private static void addFields_395_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_395_2_0(list);
    return new FileManDD.FileSchema("395.2", "ANATOMICAL-LOSS CODES", "^DVB(395.2,", List.copyOf(list));
  }

  private static void addFields_395_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_395_3_0(list);
    return new FileManDD.FileSchema("395.3", "MONTHLY COMPENSATION", "^DVB(395.3,", List.copyOf(list));
  }

  private static void addFields_395_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_395_4_0(list);
    return new FileManDD.FileSchema("395.4", "DIARY DEFINITIONS", "^DVB(395.4,", List.copyOf(list));
  }

  private static void addFields_395_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT", "recipient", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIME OF STATUS CHANGE", "timeOfStatusChange", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ABBREVIATED", "P:PENDING", "E:ERROR", "N:NEW MAIL", "V:IDCU ERROR"), false));
    list.add(new FileManDD.FieldSpec("5", "UPDATED?", "updated", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO", "I:IGNORED"), false));
    list.add(new FileManDD.FieldSpec("6", "ALERT SET", "alertSet", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "Message-ID", "messageId", "POINTER", "0", "7", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MESSAGE IN TIME", "messageInTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "9", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REQUESTOR", "requestor", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATA STRING OUT", "dataStringOut", "STRING", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATA STRING IN", "dataStringIn", "MULTIPLE", "RS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_395_5_0(list);
    return new FileManDD.FileSchema("395.5", "HINQ SUSPENSE", "^DVB(395.5,", List.copyOf(list));
  }

  private static void addFields_395_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER NAME", "userName", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME", "dateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ALERT ACTION", "alertAction", "SET_OF_CODES", "0", "4", "", List.of("c:CORRECTED ALERT", "a:ACKNOWLEDGED ALERT"), false));
    list.add(new FileManDD.FieldSpec("5", "USER THAT PROCESSED ALERT", "userThatProcessedAlert", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME ALERT WAS PROCESSED", "dateTimeAlertWasProcessed", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_395_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_395_7_0(list);
    return new FileManDD.FileSchema("395.7", "HINQ AUDIT", "^DVB(395.7,", List.copyOf(list));
  }

  private static void addFields_396_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CUSTOM EXAM LISTS", "customExamLists", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMENT FOR GUI", "commentForGui", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISABLE 2507 ROUTING LOCATION", "disable2507RoutingLocation", "SET_OF_CODES", "3", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("5", "DISABLE 7131 ROUTING LOCATION", "disable7131RoutingLocation", "SET_OF_CODES", "3", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("6", "DISABLE 2507 REQUESTS", "disable2507Requests", "SET_OF_CODES", "3", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("7", "DISABLE 7131 REQUESTS", "disable7131Requests", "SET_OF_CODES", "3", "4", "", List.of("Y:YES", "N:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_396_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_15_0(list);
    return new FileManDD.FileSchema("396.15", "CAPRI DIVISION EXAM LIST", "^DVB(396.15,", List.copyOf(list));
  }

  private static void addFields_396_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACCEPTABLE CLINICAL EVIDENCE", "acceptableClinicalEvidence", "SET_OF_CODES", "13", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "DOCUMENT MANAGER", "documentManager", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME UPDATED", "dateTimeUpdated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE/TIME LOCKED", "dateTimeLocked", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TEMPLATES UTILIZED", "templatesUtilized", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TIU DOCUMENT NUMBER", "tiuDocumentNumber", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FORM DATA", "formData", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "FORM SAVE BUFFER", "formSaveBuffer", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FORM TITLE", "formTitle", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TRANSCRIBER", "transcriber", "POINTER", "5", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "5", "2", "", List.of("P:REVIEW PENDING", "N:NOT REQUIRED", "S:SENT BACK", "C:COMPLETE", "D:DRAFT/NOT READY", "A:AWAITING SIGNATURE", "U:UNCOSIGNED", "L:DELETED", "O:OUTDATED TEMPLATE", "F:PERMANENT FAILURE", "E:TRANSMISSION ERROR", "G:SIGNED"), false));
    list.add(new FileManDD.FieldSpec("12", "IEPD VERSION", "iepdVersion", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "WORKSHEET ORIGINATOR", "worksheetOriginator", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "REVIEW DATE/TIME", "reviewDateTime", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FORM SAVED DATA", "formSavedData", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "LOCKED?", "locked", "SET_OF_CODES", "8", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "IN USE", "inUse", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "AMIE EXAMS", "amieExams", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FLAG NEW", "flagNew", "SET_OF_CODES", "11", "1", "", List.of("0:N", "1:Y"), false));
    list.add(new FileManDD.FieldSpec("20", "FLAG GREEN FLAG", "flagGreenFlag", "SET_OF_CODES", "11", "2", "", List.of("0:N", "1:Y"), false));
    list.add(new FileManDD.FieldSpec("21", "FLAG EXCLAMATION", "flagExclamation", "SET_OF_CODES", "11", "3", "", List.of("0:N", "1:Y"), false));
    list.add(new FileManDD.FieldSpec("22", "PERFORMANCE USE DATA", "performanceUseData", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TIU DOCUMENT", "tiuDocument", "POINTER", "13", "1", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "2507 EXAM?", "f24_2507Exam", "SET_OF_CODES", "13", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "VHA Internal DBQ Referral", "vhaInternalDbqReferral", "SET_OF_CODES", "13", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("26", "CMT TRANSMISSION DATA", "cmtTransmissionData", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CMT PDF TEMPLATE DATA", "cmtPdfTemplateData", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "SIGNER", "signer", "POINTER", "16", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "COSIGNER REQUIRED", "cosignerRequired", "SET_OF_CODES", "16", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "COSIGNER", "cosigner", "POINTER", "16", "3", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_396_17_0(list);
    return new FileManDD.FileSchema("396.17", "CAPRI TEMPLATES", "^DVB(396.17,", List.copyOf(list));
  }

  private static void addFields_396_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVATION DATE", "activationDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DE-ACTIVATION DATE", "deActivationDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FORM DEFINITION", "formDefinition", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAST UPDATE", "lastUpdate", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SELECTABLE BY USER?", "selectableByUser", "SET_OF_CODES", "6", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "OBJECT COUNT", "objectCount", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RELEASED?", "released", "SET_OF_CODES", "4", "1", "", List.of("0:NO", "1:YES", "9:TEST"), false));
    list.add(new FileManDD.FieldSpec("10", "CRC", "crc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SCRIPT STYLE", "scriptStyle", "SET_OF_CODES", "4", "3", "", List.of("1:PASCAL SCRIPT", "2:CPWM SCRIPT"), false));
  }

  private static FileManDD.FileSchema buildSchema_396_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_396_18_0(list);
    return new FileManDD.FileSchema("396.18", "CAPRI TEMPLATE DEFINITIONS", "^DVB(396.18,", List.copyOf(list));
  }

  private static void addFields_396_195_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "State", "state", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DOMAIN", "domain", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_195() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_396_195_0(list);
    return new FileManDD.FileSchema("396.195", "CAPRI REROUTE SITE", "^DVB(396.195,", List.copyOf(list));
  }

  private static void addFields_396_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTHORIZED SENDER", "authorizedSender", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSMISSION PATH", "transmissionPath", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "5", "", List.of("0:UNSUCCESSFUL", "1:SUCCESSFUL"), true));
    list.add(new FileManDD.FieldSpec("1.2", "ERROR CODE", "errorCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT DETAILS", "reportDetails", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_21_0(list);
    return new FileManDD.FileSchema("396.21", "CAPRI CLINICAL EFOLDER TRANSMISSIONS", "^DVB(396.21,", List.copyOf(list));
  }

  private static void addFields_396_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
  }

  private static FileManDD.FileSchema buildSchema_396_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_396_25_0(list);
    return new FileManDD.FileSchema("396.25", "2507 SPECIAL CONSIDERATIONS", "^DVB(396.25,", List.copyOf(list));
  }

  private static void addFields_396_27_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_396_27() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_396_27_0(list);
    return new FileManDD.FileSchema("396.27", "2507 CLAIM TYPE", "^DVB(396.27,", List.copyOf(list));
  }

  private static void addFields_396_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_396_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_396_33_0(list);
    return new FileManDD.FileSchema("396.33", "2507 STATUS", "^DVB(396.33,", List.copyOf(list));
  }

  private static void addFields_396_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "EMAIL ADDRESS", "emailAddress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REMOTE CONTRACTOR", "remoteContractor", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "USERNAME", "username", "STRING", "VNDRSFTP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PASSWORD", "password", "STRING", "VNDRSFTP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "ADDRESS", "address", "STRING", "VNDRSFTP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "PORT", "port", "NUMBER", "VNDRSFTP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "DEFAULT PATH", "defaultPath", "STRING", "VNDRSFTP1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "VLER ENABLED", "vlerEnabled", "SET_OF_CODES", "VNDRSFTP1", "2", "", List.of("Y:YES", "N:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_396_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_396_45_0(list);
    return new FileManDD.FileSchema("396.45", "2507 EXAM CONTRACTORS", "^DVB(396.45,", List.copyOf(list));
  }

  private static void addFields_396_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REROUTE CODE", "rerouteCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:Active", "I:Inactive"), true));
  }

  private static FileManDD.FileSchema buildSchema_396_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_396_55_0(list);
    return new FileManDD.FileSchema("396.55", "2507 REROUTE CODE", "^DVB(396.55,", List.copyOf(list));
  }

  private static void addFields_396_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST DATE", "requestDate", "DATE_FM", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ROUTING LOCATION", "routingLocation", "POINTER", "0", "2", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COMPLETION DATE", "completionDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REGIONAL OFFICE", "regionalOffice", "POINTER", "0", "4", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PATIENT", "patient", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REHAB OBJECTIVE OF VETERAN", "rehabObjectiveOfVeteran", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "REASON FOR REFERRAL", "reasonForReferral", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "ANTICIPATED DATE OF REHAB", "anticipatedDateOfRehab", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "MEDICAL SERVICES REQUESTED", "medicalServicesRequested", "POINTER", "2", "2", "396.918", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "OTHER REASON", "otherReason", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PREFERRED SCHEDULE DATE", "preferredScheduleDate", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PREFERRED SCHED DATE REASON", "preferredSchedDateReason", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "POINT OF CONTACT", "pointOfContact", "POINTER", "2", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COMMENTS/NOTES", "commentsNotes", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REQUEST STATUS", "requestStatus", "SET_OF_CODES", "4", "1", "", List.of("N:NEW", "P:PENDING", "X:CANCELLED", "C:COMPLETE", "A:ALL"), true));
    list.add(new FileManDD.FieldSpec("14", "CONSULTS", "consults", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CANCELLATION REASON", "cancellationReason", "SET_OF_CODES", "4", "3", "", List.of("DUP:DUPLICATE MEDICAL REQUEST", "VET:VETERAN WITHDREW MEDICAL REQUEST FOR SERVICES", "ADQ:ADEQUATE MEDICAL EVIDENCE RECEIVED", "DIED:VETERAN DIED", "OTH:OTHER"), false));
    list.add(new FileManDD.FieldSpec("17", "ADDITIONAL REMARKS", "additionalRemarks", "STRING", "4", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_396_9_0(list);
    return new FileManDD.FileSchema("396.9", "FORM 28-8861", "^DVB(396.9,", List.copyOf(list));
  }

  private static void addFields_396_918_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_396_918() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_396_918_0(list);
    return new FileManDD.FileSchema("396.918", "MEDICAL SERVICES REQUESTED", "^DVB(396.918,", List.copyOf(list));
  }

  private static void addFields_396_999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "E-DATE/TIME", "eDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "E-OPTION ACCESSED", "eOptionAccessed", "POINTER", "0", "2", "19", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "E-AUDITED USER", "eAuditedUser", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "E-TASKED AUDIT?", "eTaskedAudit", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "E-TASK JOB NUMBER", "eTaskJobNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "E-TASK END DATE/TIME", "eTaskEndDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "E-PURGE FLAG?", "ePurgeFlag", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_396_999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_999_0(list);
    return new FileManDD.FileSchema("396.999", "AMIE OPTION AUDIT EVENT", "^DVB(396.999,", List.copyOf(list));
  }

  private static void addFields_396_9991_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OP-NAME", "opName", "POINTER", "0", "1", "19", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "OP-AUDIT BEGIN DATE", "opAuditBeginDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OP-EARLIEST AUDIT DATE/TIME", "opEarliestAuditDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "OP-LATEST AUDIT DATE/TIME", "opLatestAuditDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "OP-LAST USED BY", "opLastUsedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "OP-USAGE COUNT", "opUsageCount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OP-AUDIT TURNED-ON BY", "opAuditTurnedOnBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ZTSK-LATEST BEGIN DATE/TIME", "ztskLatestBeginDateTime", "DATE_FM", "ZTSK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ZTSK-LATEST END DATE/TIME", "ztskLatestEndDateTime", "DATE_FM", "ZTSK", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ZTSK-LATEST USE TASKED BY", "ztskLatestUseTaskedBy", "POINTER", "ZTSK", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "OCCURRENCES", "occurrences", "MULTIPLE", "OCCUR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "OP-DAYS AUDITED", "opDaysAudited", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "OP-ACTIVE?", "opActive", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "OP-OUT OF ORDER MESSAGE", "opOutOfOrderMessage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "OP-TYPE", "opType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("908", "OP-AUDIT TURNED-ON-BY TITLE", "opAuditTurnedOnByTitle", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("920", "OP-AUDIT CURRENTLY-TURNED ON?", "opAuditCurrentlyTurnedOn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("929", "OP-AUDIT TURNED-ON-BY SERVICE", "opAuditTurnedOnByService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("930", "OP-LAST AUDIT DAYS AGO", "opLastAuditDaysAgo", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_9991() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_396_9991_0(list);
    return new FileManDD.FileSchema("396.9991", "AMIE AUDIT SUMMARY BY OPTION", "^DVB(396.9991,", List.copyOf(list));
  }

  private static void addFields_396_9992_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "U-NAME", "uName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "VISTA BUTTON", "vistaButton", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "OPTION", "option", "MULTIPLE", "OPTION", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("908", "U-TITLE", "uTitle", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("929", "U-SERVICE/SECTION", "uServiceSection", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_9992() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_396_9992_0(list);
    return new FileManDD.FileSchema("396.9992", "AMIE AUDIT SUMMARY BY USER", "^DVB(396.9992,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(31) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbreviation,
      Double dxCode,
      String sensitiveConditionPrintName,
      Double number,
      String longDescription,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "31",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (dxCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(dxCode));
      if (sensitiveConditionPrintName != null && !sensitiveConditionPrintName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, sensitiveConditionPrintName);
      if (longDescription != null && !longDescription.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, longDescription);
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
      return new State(id, "DVB", 135, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvb-135-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvb-135-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvb-135-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVB135Entity(EventSourcedEntityContext context) {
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

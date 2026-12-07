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
 *   Prefix: MD | Name: CLINICAL PROCEDURES | ^DIC(9.4) IEN: 557 | Wave: 2
 *   Owned FileMan Files: 43 (43 with live ^DD schemas, 392 total ^DD fields) | Primary File: #704.103 (^MDC(704.103,)
 *   Mapped RPCs: 24 | MUMPS Routines: 142
 */
@Component(id = "vista-md-557")
public class MD557Entity extends EventSourcedEntity<MD557Entity.State, MD557Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("702:^MDD(702,", "702.001:^MDD(702.001,", "702.01:^MDS(702.01,", "702.09:^MDS(702.09,", "703.1:^MDD(703.1,", "703.9:^MDD(703.9,", "704.001:^MDC(704.001,", "704.002:^MDC(704.002,", "704.004:^MDC(704.004,", "704.005:^MDC(704.005,", "704.006:^MDC(704.006,", "704.007:^MDC(704.007,", "704.008:^MDC(704.008,", "704.101:^MDC(704.101,", "704.102:^MDC(704.102,", "704.103:^MDC(704.103,");
  public static final List<String> MAPPED_RPCS = List.of("MD TMDUSER", "MD TMDPARAMETER", "MD TMDRECORDID", "MD TMDOUTPUT", "MD TMDPROCEDURE", "MD TMDPATIENT", "MD TMDTRANSACTION", "MD UTILITIES", "MD GATEWAY", "MDK GET VISTA DATA", "MD TMDWIDGET", "MDK UTILITY", "MDK GET/SET RENAL DATA", "MD TMDNOTE", "MD TMDCIDC", "MD TMDLEX");
  public static final String PRIMARY_FILE_NUM = "704.103";
  public static final int DD_FILES_TYPED = 43;
  public static final int DD_FIELDS_TYPED = 392;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("702", buildSchema_702());
    map.put("702.001", buildSchema_702_001());
    map.put("702.01", buildSchema_702_01());
    map.put("702.09", buildSchema_702_09());
    map.put("703.1", buildSchema_703_1());
    map.put("703.9", buildSchema_703_9());
    map.put("704.001", buildSchema_704_001());
    map.put("704.002", buildSchema_704_002());
    map.put("704.004", buildSchema_704_004());
    map.put("704.005", buildSchema_704_005());
    map.put("704.006", buildSchema_704_006());
    map.put("704.007", buildSchema_704_007());
    map.put("704.008", buildSchema_704_008());
    map.put("704.101", buildSchema_704_101());
    map.put("704.102", buildSchema_704_102());
    map.put("704.103", buildSchema_704_103());
    map.put("704.104", buildSchema_704_104());
    map.put("704.105", buildSchema_704_105());
    map.put("704.106", buildSchema_704_106());
    map.put("704.107", buildSchema_704_107());
    map.put("704.108", buildSchema_704_108());
    map.put("704.109", buildSchema_704_109());
    map.put("704.111", buildSchema_704_111());
    map.put("704.1111", buildSchema_704_1111());
    map.put("704.1112", buildSchema_704_1112());
    map.put("704.112", buildSchema_704_112());
    map.put("704.1121", buildSchema_704_1121());
    map.put("704.1122", buildSchema_704_1122());
    map.put("704.1123", buildSchema_704_1123());
    map.put("704.113", buildSchema_704_113());
    map.put("704.1131", buildSchema_704_1131());
    map.put("704.115", buildSchema_704_115());
    map.put("704.116", buildSchema_704_116());
    map.put("704.1161", buildSchema_704_1161());
    map.put("704.117", buildSchema_704_117());
    map.put("704.118", buildSchema_704_118());
    map.put("704.119", buildSchema_704_119());
    map.put("704.121", buildSchema_704_121());
    map.put("704.1211", buildSchema_704_1211());
    map.put("704.1212", buildSchema_704_1212());
    map.put("704.201", buildSchema_704_201());
    map.put("704.202", buildSchema_704_202());
    map.put("704.209", buildSchema_704_209());
    return Map.copyOf(map);
  }

  private static void addFields_702_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "SSN (C)", "ssnC", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".012", "DOB (C)", "dobC", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CREATED BY", "createdBy", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CP DEFINITION", "cpDefinition", "POINTER", "0", "4", "702.01", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "CONSULT NUMBER", "consultNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TIU NOTE", "tiuNote", "POINTER", "0", "6", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VSTRING", "vstring", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TRANSACTION MESSAGE", "transactionMessage", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TRANSACTION STATUS", "transactionStatus", "SET_OF_CODES", "0", "9", "", List.of("0:New", "1:Submitted", "2:Error", "3:Complete", "4:Ready to Complete", "5:Pending Instrument Data", "6:Cancelled"), false));
    list.add(new FileManDD.FieldSpec(".091", "ERROR MESSAGES", "errorMessages", "MULTIPLE", ".091", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "IMAGE", "image", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SUBMITTED TO INSTRUMENT", "submittedToInstrument", "POINTER", "0", "11", "702.09", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "INSTRUMENT ORDER NUMBER", "instrumentOrderNumber", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "VISIT", "visit", "POINTER", "1", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SCHEDULED DATE/TIME", "scheduledDateTime", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "CONVERSION ID REFERENCE", "conversionIdReference", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".991", "IMAGE COUNT", "imageCount", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_702() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_702_0(list);
    return new FileManDD.FileSchema("702", "CP TRANSACTION", "^MDD(702,", List.copyOf(list));
  }

  private static void addFields_702_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STUDY_ID", "studyId", "POINTER", "0", "1", "702", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TIU_NOTE_ID", "tiuNoteId", "POINTER", "0", "2", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE_ASSIGNED", "dateAssigned", "DATE_FM", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_702_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_702_001_0(list);
    return new FileManDD.FileSchema("702.001", "CP_TRANSACTION_TIU_HISTORY", "^MDD(702.001,", List.copyOf(list));
  }

  private static void addFields_702_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "2", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REQUIRE EXTERNAL DATA", "requireExternalData", "SET_OF_CODES", "0", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT TIU NOTE", "defaultTiuNote", "POINTER", "0", "4", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROCESSING APPLICATION", "processingApplication", "SET_OF_CODES", "0", "6", "", List.of("1:DEFAULT", "2:HEMODIALYSIS"), false));
    list.add(new FileManDD.FieldSpec(".07", "AUTO SUBMIT", "autoSubmit", "SET_OF_CODES", "0", "7", "", List.of("0:No, manually complete", "1:Yes, Submit to VistA Imaging"), false));
    list.add(new FileManDD.FieldSpec(".08", "EXTERNAL DATA DIRECTORY", "externalDataDirectory", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".1", "INSTRUMENT", "instrument", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "HIGH VOLUME", "highVolume", "SET_OF_CODES", "0", "10", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".12", "PROCESSED RESULT", "processedResult", "SET_OF_CODES", "0", "11", "", List.of("0:Final Result", "1:Multiple Results", "2:Cumulative Result"), false));
    list.add(new FileManDD.FieldSpec(".13", "ID", "id", "STRING", "ID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".9", "DESCRIPTION", "description", "STRING", ".9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_702_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_702_01_0(list);
    return new FileManDD.FileSchema("702.01", "CP DEFINITION", "^MDS(702.01,", List.copyOf(list));
  }

  private static void addFields_702_09_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NOTIFICATION MAILGROUP", "notificationMailgroup", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DELETE WHEN SUBMITTED", "deleteWhenSubmitted", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".06", "PRINTABLE NAME", "printableName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEFAULT FILE EXT", "defaultFileExt", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SERIAL NUMBER", "serialNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".1", "ID", "id", "STRING", "ID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "PROCESSING ROUTINE", "processingRoutine", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PROCESSING CODE", "processingCode", "SET_OF_CODES", ".1", "2", "", List.of("M:Medicine", "C:CP V1.0", "O:CliO"), false));
    list.add(new FileManDD.FieldSpec(".13", "BI-DIRECTIONAL", "biDirectional", "SET_OF_CODES", ".1", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".14", "IP ADDRESS", "ipAddress", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PORT", "port", "NUMBER", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "HL7 INSTRUMENT ID", "hl7InstrumentId", "STRING", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "HL7 UNIVERSAL SERVICE ID", "hl7UniversalServiceId", "STRING", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "HL7 LOGICAL LINK", "hl7LogicalLink", "POINTER", ".1", "8", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "CP - DICOM INTEROPERABILITY", "cpDicomInteroperability", "SET_OF_CODES", ".1", "9", "", List.of("0:No special action", "1:Use VistA Imaging accession number sss-GMR-nnnnnnnn", "2:Use VistA Imaging HL7 instead of CP's HL7"), false));
    list.add(new FileManDD.FieldSpec(".21", "SERVER NAME", "serverName", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "SERVER SHARE", "serverShare", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "SERVER PATH", "serverPath", "STRING", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "SERVER EXECUTABLE", "serverExecutable", "STRING", ".2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".301", "PROCESS UNC", "processUnc", "SET_OF_CODES", ".3", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".302", "PROCESS TEXT", "processText", "SET_OF_CODES", ".3", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".303", "PROCESS URL", "processUrl", "SET_OF_CODES", ".3", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".304", "PROCESS DLL", "processDll", "SET_OF_CODES", ".3", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".305", "PROCESS UUENCODE", "processUuencode", "SET_OF_CODES", ".3", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".306", "PROCESS XML", "processXml", "SET_OF_CODES", ".3", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".307", "PROCESS XMS", "processXms", "SET_OF_CODES", ".3", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".401", "CONSULT KEEP OPEN", "consultKeepOpen", "SET_OF_CODES", "CS", "1", "", List.of("0:No", "1:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_702_09() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_702_09_0(list);
    return new FileManDD.FileSchema("702.09", "CP INSTRUMENT", "^MDS(702.09,", List.copyOf(list));
  }

  private static void addFields_703_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UPLOAD ID", "uploadId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME PERFORMED", "dateTimePerformed", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INSTRUMENT", "instrument", "POINTER", "0", "4", "702.09", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STUDY REFERENCE NUMBER", "studyReferenceNumber", "POINTER", "0", "5", "702", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "HL7 REFERENCE NUMBER", "hl7ReferenceNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("U:Unmatched", "M:Matched", "P:Pending Gateway Action"), true));
    list.add(new FileManDD.FieldSpec(".1", "UPLOAD ITEM", "uploadItem", "MULTIPLE", ".1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_703_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_703_1_0(list);
    return new FileManDD.FileSchema("703.1", "CP RESULT REPORT", "^MDD(703.1,", List.copyOf(list));
  }

  private static void addFields_703_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MODE", "mode", "SET_OF_CODES", "0", "2", "", List.of("0:TEST", "1:REAL"), false));
    list.add(new FileManDD.FieldSpec(".03", "ADMINISTRATIVE CLOSURE USER", "administrativeClosureUser", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SCRATCH HFS DIRECTORY", "scratchHfsDirectory", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICINE FILE PARAMETERS", "medicineFileParameters", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONVERSION LOG", "conversionLog", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_703_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_703_9_0(list);
    return new FileManDD.FileSchema("703.9", "CP CONVERSION", "^MDD(703.9,", List.copyOf(list));
  }

  private static void addFields_704_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM_ID", "itemId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER_ID", "userId", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ACCESS_LEVEL", "accessLevel", "SET_OF_CODES", "0", "3", "", List.of("0:Read Only", "1:Read+Write", "2:Read+Write+Delete", "3:Full Control"), true));
  }

  private static FileManDD.FileSchema buildSchema_704_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_704_001_0(list);
    return new FileManDD.FileSchema("704.001", "CP_CONSOLE_ACL", "^MDC(704.001,", List.copyOf(list));
  }

  private static void addFields_704_002_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE_ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("1:ENTERED", "2:AWAITING PROCESSING", "3:ERROR", "4:PROCESSED"), false));
    list.add(new FileManDD.FieldSpec(".03", "MAPPING_TABLE", "mappingTable", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "HL7_MESSAGE_ADMINISTRATION", "hl7MessageAdministration", "POINTER", "0", "4", "773", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "HL7_MESSAGE_TEXT", "hl7MessageText", "POINTER", "0", "5", "772", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT", "patient", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STUDY_REFERENCE_NBR", "studyReferenceNbr", "POINTER", "0", "7", "702", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MESSAGE_DATE_TIME", "messageDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROCESSED_TIMESTAMP", "processedTimestamp", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "REPORTED_LOCATION", "reportedLocation", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "REPORTED_PATIENT", "reportedPatient", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "REPORTED_INSTRUMENT", "reportedInstrument", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_002() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_704_002_0(list);
    return new FileManDD.FileSchema("704.002", "CP_HL7_LOG", "^MDC(704.002,", List.copyOf(list));
  }

  private static void addFields_704_004_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLIO_HL7_LOG", "clioHl7Log", "POINTER", "0", "1", "704.002", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE_TIME_ENTERED", "dateTimeEntered", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "REASON", "reason", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_004() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_704_004_0(list);
    return new FileManDD.FileSchema("704.004", "CP_HL7_LOG_REASON", "^MDC(704.004,", List.copyOf(list));
  }

  private static void addFields_704_005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE_TIME_OF_EVENT", "dateTimeOfEvent", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DIVISION", "division", "POINTER", "0", "3", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "WARD", "ward", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BED", "bed", "POINTER", "0", "5", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MESSAGE_TYPE", "messageType", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EVENT_TYPE", "eventType", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PIMS_EVENT_ID", "pimsEventId", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACCEPTED_BY_QUEUE", "acceptedByQueue", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "QUEUE_ERROR_MSG", "queueErrorMsg", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "A08_TARGET", "a08Target", "POINTER", "1.1", "1", "704.006", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_704_005_0(list);
    return new FileManDD.FileSchema("704.005", "CP_MOVEMENT_AUDIT", "^MDC(704.005,", List.copyOf(list));
  }

  private static void addFields_704_006_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBSCRIBER", "subscriber", "POINTER", "0", "1", "101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIVISION", "division", "POINTER", "0", "2", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "WARD", "ward", "POINTER", "0", "3", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MESSAGE_TYPE", "messageType", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EVENT_TYPE", "eventType", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ID", "id", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NAME", "name", "STRING", "0", "7", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_006() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_704_006_0(list);
    return new FileManDD.FileSchema("704.006", "CP_PROTOCOL_LOCATION", "^MDC(704.006,", List.copyOf(list));
  }

  private static void addFields_704_007_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "START_TIME", "startTime", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STOP_TIME", "stopTime", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "MULTI_DAY", "multiDay", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY_NAME", "displayName", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_007() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_704_007_0(list);
    return new FileManDD.FileSchema("704.007", "CP_SHIFT", "^MDC(704.007,", List.copyOf(list));
  }

  private static void addFields_704_008_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SCHEDULE_TYPE", "scheduleType", "SET_OF_CODES", "0", "3", "", List.of("0:Continuous", "1:PRN", "2:One-Time", "3:Stat"), true));
    list.add(new FileManDD.FieldSpec(".04", "INTERVAL", "interval", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY_NAME", "displayName", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CUSTOM_SCHEDULE", "customSchedule", "STRING", ".2", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_008() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_704_008_0(list);
    return new FileManDD.FileSchema("704.008", "CP_SCHEDULE", "^MDC(704.008,", List.copyOf(list));
  }

  private static void addFields_704_101_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TERM", "term", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY_NAME", "displayName", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TERM_TYPE", "termType", "POINTER", "0", "5", "704.102", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DATA_TYPE", "dataType", "SET_OF_CODES", "0", "6", "", List.of("0:Qualifier", "1:Complex", "2:Numeric", "3:PickList", "4:Boolean", "5:String", "6:Range"), true));
    list.add(new FileManDD.FieldSpec(".07", "VALUE_TYPE", "valueType", "SET_OF_CODES", "0", "7", "", List.of("0:Unspecified", "1:Temperature", "2:Length", "3:Volume", "4:Rate", "5:Time", "6:Mass", "7:Scale"), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".1", "DESCRIPTION", "description", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "HELP_TEXT", "helpText", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "BOOLEAN_VALUE_TRUE", "booleanValueTrue", "STRING", ".3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "BOOLEAN_VALUE_FALSE", "booleanValueFalse", "STRING", ".3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33", "MULTI_SELECT_PICKLIST", "multiSelectPicklist", "SET_OF_CODES", ".3", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".34", "SCHEDULE", "schedule", "NUMBER", ".3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".35", "SCHEDULE_TYPE", "scheduleType", "SET_OF_CODES", ".3", "5", "", List.of("0:Continuous", "1:PRN", "2:Stat", "3:One-Time"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_101() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_704_101_0(list);
    return new FileManDD.FileSchema("704.101", "TERM", "^MDC(704.101,", List.copyOf(list));
  }

  private static void addFields_704_102_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ID", "id", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "XML_TAG", "xmlTag", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VUID", "vuid", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_102() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_704_102_0(list);
    return new FileManDD.FileSchema("704.102", "TERM_TYPE", "^MDC(704.102,", List.copyOf(list));
  }

  private static void addFields_704_103_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM_ID", "termId", "POINTER", "0", "1", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "QUALIFIER_ORDER", "qualifierOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "QUALIFIER_ID", "qualifierId", "POINTER", "0", "3", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "RANKING", "ranking", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_103() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_704_103_0(list);
    return new FileManDD.FileSchema("704.103", "TERM_QUALIFIER_PAIR", "^MDC(704.103,", List.copyOf(list));
  }

  private static void addFields_704_104_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNIT_ID_PRE", "unitIdPre", "POINTER", "0", "1", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "UNIT_ID_POST", "unitIdPost", "POINTER", "0", "2", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CONVERSION_OFFSET_PRE", "conversionOffsetPre", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CONVERSION_OFFSET_POST", "conversionOffsetPost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CONVERSION_FACTOR", "conversionFactor", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DECIMAL_PRECISION", "decimalPrecision", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DESCRIPTION", "description", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_104() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_704_104_0(list);
    return new FileManDD.FileSchema("704.104", "TERM_UNIT_CONVERSION", "^MDC(704.104,", List.copyOf(list));
  }

  private static void addFields_704_105_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM_ID", "termId", "POINTER", "0", "1", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "UNIT_ID", "unitId", "POINTER", "0", "2", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MIN_VALUE", "minValue", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MAX_VALUE", "maxValue", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DEC_PRECISION", "decPrecision", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "REFERENCE_LOW", "referenceLow", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REFERENCE_HIGH", "referenceHigh", "NUMBER", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_105() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_704_105_0(list);
    return new FileManDD.FileSchema("704.105", "TERM_UNIT_PAIR", "^MDC(704.105,", List.copyOf(list));
  }

  private static void addFields_704_106_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM_ID", "termId", "POINTER", "0", "1", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CHILD_ORDER", "childOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CHILD_ID", "childId", "POINTER", "0", "3", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CHILD_UNIT_ID", "childUnitId", "POINTER", "0", "4", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VALUE_TYPE", "valueType", "SET_OF_CODES", "0", "5", "", List.of("0:Extract", "1:Delimited"), true));
    list.add(new FileManDD.FieldSpec(".06", "VALUE_DELIMITER", "valueDelimiter", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VALUE_START_POSITION", "valueStartPosition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "VALUE_STOP_POSITION", "valueStopPosition", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "DESCRIPTION", "description", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_106() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_704_106_0(list);
    return new FileManDD.FileSchema("704.106", "TERM_CHILD_PAIR", "^MDC(704.106,", List.copyOf(list));
  }

  private static void addFields_704_107_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM_ID", "termId", "POINTER", "0", "1", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "UNIT_ID", "unitId", "POINTER", "0", "2", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SEX", "sex", "SET_OF_CODES", "0", "3", "", List.of("M:Male", "F:Female", "N:Non-Specific"), false));
    list.add(new FileManDD.FieldSpec(".04", "AGE_MINIMUM", "ageMinimum", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AGE_MAXIMUM", "ageMaximum", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PATIENT_ID", "patientId", "POINTER", "0", "8", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DESCRIPTION", "description", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CRITICAL_LOW", "criticalLow", "NUMBER", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "ABNORMAL_LOW", "abnormalLow", "NUMBER", ".1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "NORMAL_LOW", "normalLow", "NUMBER", ".1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "NORMAL_HIGH", "normalHigh", "NUMBER", ".1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "ABNORMAL_HIGH", "abnormalHigh", "NUMBER", ".1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "CRITICAL_HIGH", "criticalHigh", "NUMBER", ".1", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_107() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_704_107_0(list);
    return new FileManDD.FileSchema("704.107", "TERM_RANGE_CHECK", "^MDC(704.107,", List.copyOf(list));
  }

  private static void addFields_704_108_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "HL7_SENDING_APPLICATION", "hl7SendingApplication", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "SOURCE_ID", "sourceId", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "SOURCE_APPLICATION", "sourceApplication", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "SOURCE_VERSION", "sourceVersion", "STRING", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "SOURCE_TRUSTED", "sourceTrusted", "SET_OF_CODES", ".2", "4", "", List.of("0:No", "1:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_704_108() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_704_108_0(list);
    return new FileManDD.FileSchema("704.108", "TERM_MAPPING_TABLE", "^MDC(704.108,", List.copyOf(list));
  }

  private static void addFields_704_109_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAPPING_TABLE_ID", "mappingTableId", "POINTER", "0", "1", "704.108", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TERM_TYPE", "termType", "POINTER", "0", "3", "704.102", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TERM", "term", "POINTER", "0", "4", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "VENDOR_KEY", "vendorKey", "STRING", ".1", "E1,250", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_109() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_704_109_0(list);
    return new FileManDD.FileSchema("704.109", "TERM_MAPPING_PAIR", "^MDC(704.109,", List.copyOf(list));
  }

  private static void addFields_704_111_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VIEW_ID", "viewId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TIME_INTERVAL", "timeInterval", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "X_AXIS", "xAxis", "SET_OF_CODES", "0", "4", "", List.of("0:Terminology", "1:Date/Time"), true));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY_NAME", "displayName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW_PIVOT", "allowPivot", "SET_OF_CODES", "0", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".08", "NATIONAL_TITLE", "nationalTitle", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_111() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_704_111_0(list);
    return new FileManDD.FileSchema("704.111", "OBS_VIEW", "^MDC(704.111,", List.copyOf(list));
  }

  private static void addFields_704_1111_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VIEW_ID", "viewId", "POINTER", "0", "1", "704.111", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TERM_ORDER", "termOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TERM_ID", "termId", "POINTER", "0", "3", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY_NAME", "displayName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY_WIDTH", "displayWidth", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY_TOTAL", "displayTotal", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "DISPLAY_COUNT", "displayCount", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "DISPLAY_AVERAGE", "displayAverage", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "DISPLAY_ONLY", "displayOnly", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".1", "DISPLAY_COLUMNS", "displayColumns", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DISPLAY_IN_CELL_TOTAL", "displayInCellTotal", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "DISPLAY_MINIMUM", "displayMinimum", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "DISPLAY_MAXIMUM", "displayMaximum", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "REQUIRED_TERM", "requiredTerm", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "USE_DROPDOWN", "useDropdown", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_704_1111() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_704_1111_0(list);
    return new FileManDD.FileSchema("704.1111", "OBS_VIEW_TERMINOLOGY", "^MDC(704.1111,", List.copyOf(list));
  }

  private static void addFields_704_1112_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VIEW_ID", "viewId", "POINTER", "0", "1", "704.111", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TERM_ORDER", "termOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FILTER_TYPE", "filterType", "POINTER", "0", "3", "704.102", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "FILTER_TERM", "filterTerm", "POINTER", "0", "4", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FILTER_USAGE", "filterUsage", "SET_OF_CODES", "0", "5", "", List.of("0:DEFAULT VALUE", "1:MANDATORY VALUE"), true));
  }

  private static FileManDD.FileSchema buildSchema_704_1112() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_704_1112_0(list);
    return new FileManDD.FileSchema("704.1112", "OBS_VIEW_FILTER", "^MDC(704.1112,", List.copyOf(list));
  }

  private static void addFields_704_112_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FLOWSHEET_ID", "flowsheetId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DISPLAY_NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COMMENT", "comment", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACTIVE", "active", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT_TIU_NOTE", "defaultTiuNote", "POINTER", "0", "6", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DISPLAY_KARDEX", "displayKardex", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_704_112() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_704_112_0(list);
    return new FileManDD.FileSchema("704.112", "OBS_FLOWSHEET", "^MDC(704.112,", List.copyOf(list));
  }

  private static void addFields_704_1121_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FLOWSHEET_ID", "flowsheetId", "POINTER", "0", "1", "704.112", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PAGE_ORDER", "pageOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VIEW_ID", "viewId", "POINTER", "0", "3", "704.111", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PAGE_TYPE", "pageType", "SET_OF_CODES", "0", "4", "", List.of("0:Mandatory", "1:Optional", "2:Supplemental"), true));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY_NAME", "displayName", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "SPECIAL_INSTRUCTIONS", "specialInstructions", "STRING", ".1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_1121() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_704_1121_0(list);
    return new FileManDD.FileSchema("704.1121", "OBS_FLOWSHEET_PAGE", "^MDC(704.1121,", List.copyOf(list));
  }

  private static void addFields_704_1122_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VIEW_ID", "viewId", "POINTER", "0", "2", "704.111", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT_ID", "patientId", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT_METHOD_ID", "defaultMethodId", "POINTER", "0", "4", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DEFAULT_POSITION_ID", "defaultPositionId", "POINTER", "0", "5", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT_LOCATION_ID", "defaultLocationId", "POINTER", "0", "6", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEFAULT_PRODUCT_ID", "defaultProductId", "POINTER", "0", "7", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DISPLAY_NAME", "displayName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".1", "SET_ID", "setId", "POINTER", "0", "10", "704.116", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ACTIVATED_DATE_TIME", "activatedDateTime", "DATE_FM", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "ACTIVATED_BY_ID", "activatedById", "POINTER", ".1", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ACTIVATED_COMMENT", "activatedComment", "STRING", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ACTIVATED_AS_TYPE", "activatedAsType", "SET_OF_CODES", ".1", "4", "", List.of("0:Mandatory", "1:Optional", "2:Supplemental"), false));
    list.add(new FileManDD.FieldSpec(".21", "DEACTIVATED_DATE_TIME", "deactivatedDateTime", "DATE_FM", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "DEACTIVATED_BY_ID", "deactivatedById", "POINTER", ".2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "DEACTIVATED_COMMENT", "deactivatedComment", "STRING", ".2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_1122() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_704_1122_0(list);
    return new FileManDD.FileSchema("704.1122", "OBS_FLOWSHEET_SUPP_PAGE", "^MDC(704.1122,", List.copyOf(list));
  }

  private static void addFields_704_1123_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FLOWSHEET_ID", "flowsheetId", "POINTER", "0", "1", "704.112", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TOTAL_ID", "totalId", "POINTER", "0", "2", "704.113", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TOTAL_ORDER", "totalOrder", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_1123() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_704_1123_0(list);
    return new FileManDD.FileSchema("704.1123", "OBS_FLOWSHEET_TOTAL", "^MDC(704.1123,", List.copyOf(list));
  }

  private static void addFields_704_113_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DISPLAY_NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT_UNIT", "defaultUnit", "POINTER", "0", "4", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DECIMAL_PRECISION", "decimalPrecision", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".201", "DISPLAY_TOTAL", "displayTotal", "SET_OF_CODES", ".2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".202", "DISPLAY_COUNT", "displayCount", "SET_OF_CODES", ".2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".203", "DISPLAY_AVERAGE", "displayAverage", "SET_OF_CODES", ".2", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".204", "DISPLAY_DIFFERENCE", "displayDifference", "SET_OF_CODES", ".2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".205", "DISPLAY_RATIO", "displayRatio", "SET_OF_CODES", ".2", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".206", "DISPLAY_MINIMUM", "displayMinimum", "SET_OF_CODES", ".2", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".207", "DISPLAY_MAXIMUM", "displayMaximum", "SET_OF_CODES", ".2", "7", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_704_113() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_704_113_0(list);
    return new FileManDD.FileSchema("704.113", "OBS_TOTAL", "^MDC(704.113,", List.copyOf(list));
  }

  private static void addFields_704_1131_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TOTAL_ID", "totalId", "POINTER", "0", "1", "704.113", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TERM_ID", "termId", "POINTER", "0", "2", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TERM_ORDER", "termOrder", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TERM_DISPLAY_NAME", "termDisplayName", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_1131() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_704_1131_0(list);
    return new FileManDD.FileSchema("704.1131", "OBS_TOTAL_TERMINOLOGY", "^MDC(704.1131,", List.copyOf(list));
  }

  private static void addFields_704_115_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT_ID", "patientId", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TERM_ID", "termId", "POINTER", "0", "3", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "UNIT_ID", "unitId", "POINTER", "0", "4", "704.101", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ALARM_TYPE", "alarmType", "SET_OF_CODES", "0", "5", "", List.of("0:Value in range", "1:Value not in range", "2:Value greater than", "3:Value less than", "4:Value in Picklist", "5:Value is True", "6:Value is False"), true));
    list.add(new FileManDD.FieldSpec(".06", "MIN_VALUE", "minValue", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "MAX_VALUE", "maxValue", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ALARM_SET", "alarmSet", "SET_OF_CODES", "0", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".09", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".11", "ACTIVATED_DATE_TIME", "activatedDateTime", "DATE_FM", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "ACTIVATED_BY_ID", "activatedById", "POINTER", ".1", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "DEACTIVATED_DATE_TIME", "deactivatedDateTime", "DATE_FM", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DEACTIVATED_BY_ID", "deactivatedById", "POINTER", ".1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "ACTIVATED_COMMENT", "activatedComment", "STRING", ".2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "DEACTIVATED_COMMENT", "deactivatedComment", "STRING", ".3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".4", "PICKLIST_IDS", "picklistIds", "STRING", ".4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_115() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_704_115_0(list);
    return new FileManDD.FileSchema("704.115", "OBS_ALARM", "^MDC(704.115,", List.copyOf(list));
  }

  private static void addFields_704_116_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SET_ID", "setId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTERED_DATE_TIME", "enteredDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED_BY_ID", "enteredById", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PUBLIC", "publicVal", "SET_OF_CODES", "0", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".911", "COUNT", "count", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_116() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_704_116_0(list);
    return new FileManDD.FileSchema("704.116", "OBS_SET", "^MDC(704.116,", List.copyOf(list));
  }

  private static void addFields_704_1161_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SET_ID", "setId", "POINTER", "0", "1", "704.116", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OBS_ID", "obsId", "POINTER", "0", "2", "704.117", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_1161() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_704_1161_0(list);
    return new FileManDD.FileSchema("704.1161", "OBS_SET_OBS_PAIR", "^MDC(704.1161,", List.copyOf(list));
  }

  private static void addFields_704_117_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OBS_ID", "obsId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT_ID", "parentId", "POINTER", "0", "2", "704.117", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FACILITY_ID", "facilityId", "POINTER", "0", "3", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "HOSPITAL_LOCATION_ID", "hospitalLocationId", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OBSERVED_DATE_TIME", "observedDateTime", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "OBSERVED_BY_ID", "observedById", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TERM_ID", "termId", "POINTER", "0", "7", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PATIENT_ID", "patientId", "POINTER", "0", "8", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:Unverified", "1:Verified", "2:Archived", "3:Purged", "4:Corrected", "5:Removed"), true));
    list.add(new FileManDD.FieldSpec(".1", "SVALUE", "svalue", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "SOURCE", "source", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "SOURCE_COMMENTS", "sourceComments", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "SOURCE_DATA_ITEM_ID", "sourceDataItemId", "STRING", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "SOURCE_VERSION", "sourceVersion", "STRING", ".2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "ENTERED_DATE_TIME", "enteredDateTime", "DATE_FM", ".2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".26", "ENTERED_BY_ID", "enteredById", "POINTER", ".2", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "CHILD_ORDER", "childOrder", "NUMBER", ".2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "RANGE", "range", "SET_OF_CODES", ".2", "8", "", List.of("0:Unknown", "1:Normal", "2:Out Of Bounds Low", "3:Out Of Bounds High", "4:Low", "5:High"), false));
    list.add(new FileManDD.FieldSpec(".4", "COMMENT", "comment", "STRING", ".4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".911", "AUDIT_EXISTS", "auditExists", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".912", "CORRECTION_FOR_ID", "correctionForId", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_117() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_704_117_0(list);
    return new FileManDD.FileSchema("704.117", "OBS", "^MDC(704.117,", List.copyOf(list));
  }

  private static void addFields_704_118_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OBS_ID", "obsId", "POINTER", "0", "1", "704.117", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "QUALIFIER_ID", "qualifierId", "POINTER", "0", "2", "704.101", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_118() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_704_118_0(list);
    return new FileManDD.FileSchema("704.118", "OBS_QUALIFIER", "^MDC(704.118,", List.copyOf(list));
  }

  private static void addFields_704_119_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUDIT_ID", "auditId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUDIT_TYPE", "auditType", "SET_OF_CODES", "0", "2", "", List.of("0:Record Status Update", "1:Record Verified", "2:Record Marked For Purging", "3:Record Marked For Archiving", "4:Record Corrected", "5:Record Rescinded"), true));
    list.add(new FileManDD.FieldSpec(".03", "AUDIT_OBSERVATION", "auditObservation", "POINTER", "0", "3", "704.117", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AUDIT_DATE_TIME", "auditDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "AUDIT_AUTHOR", "auditAuthor", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "STATUS_ORIGINAL", "statusOriginal", "SET_OF_CODES", "0", "6", "", List.of("0:Unverified", "1:Verified", "2:Archived", "3:Purged", "4:Corrected", "5:Rescinded"), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS_NEW", "statusNew", "SET_OF_CODES", "0", "7", "", List.of("0:Unverified", "1:Verified", "2:Archived", "3:Purged", "4:Corrected", "5:Rescinded"), false));
    list.add(new FileManDD.FieldSpec(".08", "REPLACEMENT_OBSERVATION", "replacementObservation", "POINTER", "0", "8", "704.117", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_119() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_704_119_0(list);
    return new FileManDD.FileSchema("704.119", "OBS_AUDIT", "^MDC(704.119,", List.copyOf(list));
  }

  private static void addFields_704_121_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TASK_ID", "taskId", "POINTER", "0", "2", "704.101", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SCHEDULE_ID", "scheduleId", "POINTER", "0", "3", "704.008", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT_ID", "patientId", "POINTER", "0", "4", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "START_DATE_TIME", "startDateTime", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "STOP_DATE_TIME", "stopDateTime", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "SCHEDULE_TYPE", "scheduleType", "SET_OF_CODES", "0", "7", "", List.of("0:Continuous", "1:PRN", "2:One-Time", "3:Stat", "4:Now"), true));
    list.add(new FileManDD.FieldSpec(".08", "PRN_TYPE", "prnType", "SET_OF_CODES", "0", "8", "", List.of("0:No PRN", "1:PRN-And", "2:PRN-AndNTE", "3:PRN-Or"), true));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:Active", "1:Expired", "2:Discontinued", "3:Held"), true));
    list.add(new FileManDD.FieldSpec(".1", "SPECIAL_INSTRUCTIONS", "specialInstructions", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "PRN_NTE_AMOUNT", "prnNteAmount", "NUMBER", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "FIRST_SCHEDULED_TIME", "firstScheduledTime", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "CUSTOM_SCHEDULED_TIMES", "customScheduledTimes", "STRING", ".3", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_121() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_704_121_0(list);
    return new FileManDD.FileSchema("704.121", "CP_KARDEX_ACTION", "^MDC(704.121,", List.copyOf(list));
  }

  private static void addFields_704_1211_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT_ID", "eventId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CARE_ACTION_ID", "careActionId", "POINTER", "0", "2", "704.121", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DUE_DATE_TIME", "dueDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COMPLETED_DATE_TIME", "completedDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COMPLETED_BY_ID", "completedById", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:PENDING", "1:COMPLETED", "2:HELD", "3:REFUSED"), true));
    list.add(new FileManDD.FieldSpec(".1", "COMMENT", "comment", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".991", "AUDIT_COUNT", "auditCount", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_1211() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_704_1211_0(list);
    return new FileManDD.FileSchema("704.1211", "CP_KARDEX_EVENTS", "^MDC(704.1211,", List.copyOf(list));
  }

  private static void addFields_704_1212_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACTION_ID", "actionId", "POINTER", "0", "1", "704.121", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT_ID", "eventId", "POINTER", "0", "2", "704.1211", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AUDIT_DATE_TIME", "auditDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AUDIT_BY_ID", "auditById", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "AUDIT_DESCRIPTION", "auditDescription", "STRING", ".1", "E1,250", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "AUDIT_COMMENT", "auditComment", "STRING", ".2", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_704_1212() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_704_1212_0(list);
    return new FileManDD.FileSchema("704.1212", "CP_KARDEX_AUDIT", "^MDC(704.1212,", List.copyOf(list));
  }

  private static void addFields_704_201_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT_ID", "patientId", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ACCESS POINTS", "accessPoints", "WORD_PROCESSING", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "ACCESS HISTORY", "accessHistory", "WORD_PROCESSING", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "INFECTION HISTORY", "infectionHistory", "WORD_PROCESSING", ".3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_201() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_704_201_0(list);
    return new FileManDD.FileSchema("704.201", "HEMODIALYSIS ACCESS POINTS", "^MDK(704.201,", List.copyOf(list));
  }

  private static void addFields_704_202_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "POINTER", "0", "1", "702", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STUDY_DATETIME", "studyDatetime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STUDY_LOCATION", "studyLocation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME ACCESSED", "dateTimeAccessed", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "WORKSTATION", "workstation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:CLOSED", "1:ACTIVE", "2:DISABLED"), false));
    list.add(new FileManDD.FieldSpec(".1", "STUDY DATA", "studyData", "WORD_PROCESSING", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "SUMMARY", "summary", "WORD_PROCESSING", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "FLOWSHEET", "flowsheet", "WORD_PROCESSING", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".4", "MED LOG", "medLog", "WORD_PROCESSING", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "NOTE LIST", "noteList", "WORD_PROCESSING", ".5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "EVENT LOG", "eventLog", "WORD_PROCESSING", ".6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_202() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_704_202_0(list);
    return new FileManDD.FileSchema("704.202", "HEMODIALYSIS STUDY", "^MDK(704.202,", List.copyOf(list));
  }

  private static void addFields_704_209_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SETTING NAME", "settingName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OWNER", "owner", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME OF LOCK", "dateTimeOfLock", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROCESS ID", "processId", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "XML DOCUMENT", "xmlDocument", "WORD_PROCESSING", ".1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_704_209() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_704_209_0(list);
    return new FileManDD.FileSchema("704.209", "HEMODIALYSIS SETTINGS", "^MDK(704.209,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(704.103) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String termId,
      Double qualifierOrder,
      String qualifierId,
      Double ranking,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "704.103",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (termId != null && !termId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, termId);
      if (qualifierOrder != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(qualifierOrder));
      if (qualifierId != null && !qualifierId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, qualifierId);
      if (ranking != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(ranking));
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
      return new State(id, "MD", 557, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("md-557-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("md-557-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("md-557-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MD557Entity(EventSourcedEntityContext context) {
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

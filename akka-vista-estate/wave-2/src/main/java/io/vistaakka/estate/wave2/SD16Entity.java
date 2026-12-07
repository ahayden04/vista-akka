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
 *   Prefix: SD | Name: SCHEDULING | ^DIC(9.4) IEN: 16 | Wave: 2
 *   Owned FileMan Files: 100 (99 with live ^DD schemas, 991 total ^DD fields) | Primary File: #409.68 (^SCE()
 *   Mapped RPCs: 680 | MUMPS Routines: 1822
 */
@Component(id = "vista-sd-16")
public class SD16Entity extends EventSourcedEntity<SD16Entity.State, SD16Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("31:^DIC(31,", "31:^DIC(31,", "40.1:^SDASF(", "40.15:^SDASE(", "40.6:^SD(40.6,", "40.7:^DIC(40.7,", "40.9:^DIC(40.9,", "403.35:^SCRS(403.35,", "403.43:^SD(403.43,", "403.44:^SD(403.44,", "403.46:^SD(403.46,", "403.47:^SD(403.47,", "403.5:^SD(403.5,", "403.51:^SD(403.51,", "403.52:^SD(403.52,", "403.53:^SD(403.53,");
  public static final List<String> MAPPED_RPCS = List.of("SC LISTER", "SC FILER", "SC DELETE ENTRY", "SC FIND", "SC FILE NUMBER", "SC GLOBAL NODE", "SC GETS ENTRY DATA", "SC LOCK/UNLOCK NODE", "SC VALIDATOR", "SC GLOBAL NODE COUNT", "SC PRTP", "SC MAILMAN", "SC NEW HISTORY OK", "SC CHANGE HISTORY OK", "SC INACTIVATE ENTRY", "SC DELETE HISTORY");
  public static final String PRIMARY_FILE_NUM = "409.68";
  public static final int DD_FILES_TYPED = 99;
  public static final int DD_FIELDS_TYPED = 991;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("31", buildSchema_31());
    map.put("40.1", buildSchema_40_1());
    map.put("40.15", buildSchema_40_15());
    map.put("40.6", buildSchema_40_6());
    map.put("40.7", buildSchema_40_7());
    map.put("40.9", buildSchema_40_9());
    map.put("403.35", buildSchema_403_35());
    map.put("403.43", buildSchema_403_43());
    map.put("403.44", buildSchema_403_44());
    map.put("403.46", buildSchema_403_46());
    map.put("403.47", buildSchema_403_47());
    map.put("403.5", buildSchema_403_5());
    map.put("403.51", buildSchema_403_51());
    map.put("403.52", buildSchema_403_52());
    map.put("403.53", buildSchema_403_53());
    map.put("403.54", buildSchema_403_54());
    map.put("403.55", buildSchema_403_55());
    map.put("403.56", buildSchema_403_56());
    map.put("404.41", buildSchema_404_41());
    map.put("404.42", buildSchema_404_42());
    map.put("404.43", buildSchema_404_43());
    map.put("404.44", buildSchema_404_44());
    map.put("404.45", buildSchema_404_45());
    map.put("404.46", buildSchema_404_46());
    map.put("404.471", buildSchema_404_471());
    map.put("404.472", buildSchema_404_472());
    map.put("404.48", buildSchema_404_48());
    map.put("404.49", buildSchema_404_49());
    map.put("404.52", buildSchema_404_52());
    map.put("404.53", buildSchema_404_53());
    map.put("404.54", buildSchema_404_54());
    map.put("404.56", buildSchema_404_56());
    map.put("404.57", buildSchema_404_57());
    map.put("404.58", buildSchema_404_58());
    map.put("404.59", buildSchema_404_59());
    map.put("404.61", buildSchema_404_61());
    map.put("404.91", buildSchema_404_91());
    map.put("404.92", buildSchema_404_92());
    map.put("404.93", buildSchema_404_93());
    map.put("404.94", buildSchema_404_94());
    map.put("404.95", buildSchema_404_95());
    map.put("404.98", buildSchema_404_98());
    map.put("407.5", buildSchema_407_5());
    map.put("407.6", buildSchema_407_6());
    map.put("409.1", buildSchema_409_1());
    map.put("409.2", buildSchema_409_2());
    map.put("409.3", buildSchema_409_3());
    map.put("409.31", buildSchema_409_31());
    map.put("409.32", buildSchema_409_32());
    map.put("409.35", buildSchema_409_35());
    map.put("409.36", buildSchema_409_36());
    map.put("409.39", buildSchema_409_39());
    map.put("409.41", buildSchema_409_41());
    map.put("409.42", buildSchema_409_42());
    map.put("409.43", buildSchema_409_43());
    map.put("409.44", buildSchema_409_44());
    map.put("409.45", buildSchema_409_45());
    map.put("409.48", buildSchema_409_48());
    map.put("409.5", buildSchema_409_5());
    map.put("409.55", buildSchema_409_55());
    map.put("409.6", buildSchema_409_6());
    map.put("409.62", buildSchema_409_62());
    map.put("409.63", buildSchema_409_63());
    map.put("409.64", buildSchema_409_64());
    map.put("409.65", buildSchema_409_65());
    map.put("409.66", buildSchema_409_66());
    map.put("409.67", buildSchema_409_67());
    map.put("409.68", buildSchema_409_68());
    map.put("409.73", buildSchema_409_73());
    map.put("409.74", buildSchema_409_74());
    map.put("409.75", buildSchema_409_75());
    map.put("409.76", buildSchema_409_76());
    map.put("409.77", buildSchema_409_77());
    map.put("409.81", buildSchema_409_81());
    map.put("409.822", buildSchema_409_822());
    map.put("409.823", buildSchema_409_823());
    map.put("409.824", buildSchema_409_824());
    map.put("409.831", buildSchema_409_831());
    map.put("409.832", buildSchema_409_832());
    map.put("409.833", buildSchema_409_833());
    map.put("409.834", buildSchema_409_834());
    map.put("409.84", buildSchema_409_84());
    map.put("409.842", buildSchema_409_842());
    map.put("409.845", buildSchema_409_845());
    map.put("409.85", buildSchema_409_85());
    map.put("409.853", buildSchema_409_853());
    map.put("409.86", buildSchema_409_86());
    map.put("409.87", buildSchema_409_87());
    map.put("409.88", buildSchema_409_88());
    map.put("409.89", buildSchema_409_89());
    map.put("409.91", buildSchema_409_91());
    map.put("409.92", buildSchema_409_92());
    map.put("409.93", buildSchema_409_93());
    map.put("409.94", buildSchema_409_94());
    map.put("409.97", buildSchema_409_97());
    map.put("409.98", buildSchema_409_98());
    map.put("44", buildSchema_44());
    map.put("44.3", buildSchema_44_3());
    map.put("44.9", buildSchema_44_9());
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

  private static void addFields_40_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VISIT DATE", "visitDate", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_40_1_0(list);
    return new FileManDD.FileSchema("40.1", "OPC", "^SDASF(", List.copyOf(list));
  }

  private static void addFields_40_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FACILITY", "facility", "POINTER", "0", "2", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FIELD NAME", "fieldName", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VISIT DATE MESSAGE", "visitDateMessage", "MULTIPLE", "MSG", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_40_15_0(list);
    return new FileManDD.FileSchema("40.15", "OPC ERRORS", "^SDASE(", List.copyOf(list));
  }

  private static void addFields_40_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STOP CODE NUMBER", "stopCodeNumber", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_40_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_40_6_0(list);
    return new FileManDD.FileSchema("40.6", "SD TELE HEALTH STOP CODE FILE", "^SD(40.6,", List.copyOf(list));
  }

  private static void addFields_40_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AMIS REPORTING STOP CODE", "amisReportingStopCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONVERT TO STOP CODE", "convertToStopCode", "POINTER", "0", "4", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COST DISTRIBUTION CENTER", "costDistributionCenter", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RESTRICTION TYPE", "restrictionType", "SET_OF_CODES", "0", "6", "", List.of("P:Primary", "S:Secondary", "E:Either"), false));
    list.add(new FileManDD.FieldSpec("6", "RESTRICTION DATE", "restrictionDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PROVIDERS NOT REQUIRED", "providersNotRequired", "SET_OF_CODES", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_40_7_0(list);
    return new FileManDD.FileSchema("40.7", "CLINIC STOP", "^DIC(40.7,", List.copyOf(list));
  }

  private static void addFields_40_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESIGNATION", "designation", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_40_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_40_9_0(list);
    return new FileManDD.FileSchema("40.9", "LOCATION TYPE", "^DIC(40.9,", List.copyOf(list));
  }

  private static void addFields_403_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCHEDULING USER", "schedulingUser", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.15", "DEFAULT PCMM REPORT QUERY", "defaultPcmmReportQuery", "POINTER", "PCMM", "15", "404.95", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_403_35_0(list);
    return new FileManDD.FileSchema("403.35", "SCHEDULING USER PREFERENCE", "^SCRS(403.35,", List.copyOf(list));
  }

  private static void addFields_403_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT CODE", "eventCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT NAME", "eventName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT TYPE", "eventType", "SET_OF_CODES", "0", "3", "", List.of("1:REQUEST", "2:ENROLLMENT", "3:ENCOUNTER", "4:TEAM", "5:TEAM POSITION", "6:PRACTITIONER POSITION", "7:PATIENT TEAM", "8:PATIENT POSITION", "9:RESOURCE", "10:VISIT TYPE", "11:CLINICAL RESOURCE", "12:SCHEDULE"), false));
    list.add(new FileManDD.FieldSpec(".04", "HL7 EVENT CODE", "hl7EventCode", "POINTER", "0", "4", "779.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_403_43_0(list);
    return new FileManDD.FileSchema("403.43", "SCHEDULING EVENT", "^SD(403.43,", List.copyOf(list));
  }

  private static void addFields_403_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT CODE", "eventCode", "POINTER", "0", "2", "403.43", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("0:INACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_403_44_0(list);
    return new FileManDD.FileSchema("403.44", "SCHEDULING REASON", "^SD(403.44,", List.copyOf(list));
  }

  private static void addFields_403_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STANDARD POSITION", "standardPosition", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER CLASSIFICATION", "userClassification", "POINTER", "0", "2", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ALLOWED TO BE PRIMARY CARE", "allowedToBePrimaryCare", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO", "2:CAN BE PRIMARY AS PRECEPTED", "3:NP CAN BE PRIMARY"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PERSON CLASS", "personClass", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_403_46_0(list);
    return new FileManDD.FileSchema("403.46", "STANDARD POSITION", "^SD(403.46,", List.copyOf(list));
  }

  private static void addFields_403_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM PURPOSE", "teamPurpose", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_403_47_0(list);
    return new FileManDD.FileSchema("403.47", "TEAM PURPOSE", "^SD(403.47,", List.copyOf(list));
  }

  private static void addFields_403_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCESSION#", "accession", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "COMMENT", "comment", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "FAST/NON-FASTING", "fastNonFasting", "SET_OF_CODES", "0", "8", "", List.of("f:FASTING", "n:NON-FASTING"), false));
    list.add(new FileManDD.FieldSpec("2.7", "COMMENT AUDIT", "commentAudit", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEST/APP.", "testApp", "POINTER", "0", "4", "403.51", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "5", "403.54", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "CLINIC", "clinic", "POINTER", "0", "2", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.7", "LENGTH OF APPT.", "lengthOfAppt", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RECALL DATE", "recallDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.5", "RECALL DATE (PER PATIENT)", "recallDatePerPatient", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE REMINDER SENT", "dateReminderSent", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER WHO ENTERED RECALL", "userWhoEnteredRecall", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "DATE/TIME RECALL ADDED", "dateTimeRecallAdded", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SECOND PRINT", "secondPrint", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "1", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_403_5_0(list);
    return new FileManDD.FileSchema("403.5", "RECALL REMINDERS", "^SD(403.5,", List.copyOf(list));
  }

  private static void addFields_403_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_403_51_0(list);
    return new FileManDD.FileSchema("403.51", "RECALL REMINDERS APPT TYPE", "^SD(403.51,", List.copyOf(list));
  }

  private static void addFields_403_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LETTER TEXT", "letterText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_403_52_0(list);
    return new FileManDD.FileSchema("403.52", "RECALL REMINDERS LETTERS", "^SD(403.52,", List.copyOf(list));
  }

  private static void addFields_403_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION NAME", "divisionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF NOTIFICATION", "typeOfNotification", "SET_OF_CODES", "0", "2", "", List.of("L:LETTERS", "C:CARDS"), false));
    list.add(new FileManDD.FieldSpec("3", "AUTO PRINT DAYS", "autoPrintDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CLEAN UP DAY SETTING", "cleanUpDaySetting", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_403_53_0(list);
    return new FileManDD.FileSchema("403.53", "RECALL REMINDERS PARAMETERS", "^SD(403.53,", List.copyOf(list));
  }

  private static void addFields_403_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROVIDER", "provider", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEAM", "team", "POINTER", "0", "2", "403.55", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "POINTER", "0", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DIRECT PHONE", "directPhone", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXT.", "ext", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("6", "KEY", "key", "POINTER", "0", "7", "19.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_403_54_0(list);
    return new FileManDD.FileSchema("403.54", "RECALL REMINDERS PROVIDERS", "^SD(403.54,", List.copyOf(list));
  }

  private static void addFields_403_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE/INACTIVE", "activeInactive", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "PRINTER ASSIGN", "printerAssign", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CLINIC RECALL PARAM", "clinicRecallParam", "POINTER", "0", "4", "403.53", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_403_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_403_55_0(list);
    return new FileManDD.FileSchema("403.55", "RECALL REMINDERS TEAM", "^SD(403.55,", List.copyOf(list));
  }

  private static void addFields_403_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCESSION #", "accession", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "COMMENT", "comment", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "FAST / NON-FASTING", "fastNonFasting", "SET_OF_CODES", "0", "8", "", List.of("f:FASTING", "n:NON-FASTING"), false));
    list.add(new FileManDD.FieldSpec("2.7", "COMMENT AUDIT", "commentAudit", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEST/APP", "testApp", "POINTER", "0", "4", "403.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "5", "403.54", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "CLINIC", "clinic", "POINTER", "0", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "LENGTH OF APPT.", "lengthOfAppt", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RECALL DATE", "recallDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE REMINDER SENT", "dateReminderSent", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER WHO ENTERED RECALL", "userWhoEnteredRecall", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "DATE/TIME RECALL ADDED", "dateTimeRecallAdded", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "EAS RPC", "easRpc", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "EAS APPID", "easAppid", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "APPT DATE", "apptDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "APPT CLINIC", "apptClinic", "POINTER", "1", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "DELETE DATE", "deleteDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "DELETE CLERK", "deleteClerk", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "DELETE REASON", "deleteReason", "SET_OF_CODES", "2", "3", "", List.of("1:FAILURE TO RESPOND", "2:MOVED", "3:DECEASED", "4:DOESN'T WANT VA SERVICES", "5:RECEIVED CARE AT ANOTHER VA", "6:OTHER", "7:APPT SCHEDULED", "8:VET SELF-CANCEL"), false));
  }

  private static FileManDD.FileSchema buildSchema_403_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_403_56_0(list);
    return new FileManDD.FileSchema("403.56", "RECALL REMINDERS REMOVED", "^SD(403.56,", List.copyOf(list));
  }

  private static void addFields_404_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEND APPOINTMENT LETTERS?", "sendAppointmentLetters", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "CONTRACT NURSING HOME PATIENT", "contractNursingHomePatient", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "PRIMARY CARE?", "primaryCare", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "CPRS HEADER TEXT", "cprsHeaderText", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CPRS PC WINDOW CACHE", "cprsPcWindowCache", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COMMENT", "comment", "WORD_PROCESSING", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "CURRENT PC PRACTITIONER ", "currentPcPractitioner", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "CURRENT PC ATTENDING", "currentPcAttending", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "CURRENT PC TEAM", "currentPcTeam", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "CURRENT PC PRACTITIONER POS", "currentPcPractitionerPos", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "*CURRENT PC ATTENDING POSITION", "currentPcAttendingPosition", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "CURRENT ASSOCIATE PC PROVIDER", "currentAssociatePcProvider", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_404_41_0(list);
    return new FileManDD.FileSchema("404.41", "OUTPATIENT PROFILE", "^SCPT(404.41,", List.copyOf(list));
  }

  private static void addFields_404_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TEAM ASSIGNED DATE", "teamAssignedDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TEAM ASSIGNMENT", "teamAssignment", "POINTER", "0", "3", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ASSIGNMENT TYPE", "assignmentType", "SET_OF_CODES", "0", "8", "", List.of("1:PRIMARY CARE", "98:PENDING PRIMARY CARE", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".09", "TEAM DISCHARGE DATE", "teamDischargeDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "RESTRICT CONSULTS", "restrictConsults", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "USER ENTERING", "userEntering", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "STATUS", "status", "SET_OF_CODES", "0", "15", "", List.of("DU:DOD UNASSIGN", "IU:INACTIVE UNASSIGN", "DD:REASSIGN-DOD REMOVED", "PR:PAT RELOCATED", "RP:REQ BY PAT", "NN:NOT NEEDED", "PC:PROV CHANGE", "PI:MVI MOVE/MERGE", "FT:INTRA FAC TRANS", "MU:MISSING/UNK", "MD:M-PACT DENIAL/WDRAW", "DC:DISCHARGE FROM CARE"), false));
    list.add(new FileManDD.FieldSpec(".16", "MULTIPLE PCP", "multiplePcp", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "PURPOSE", "purpose", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_404_42_0(list);
    return new FileManDD.FileSchema("404.42", "PATIENT TEAM ASSIGNMENT", "^SCPT(404.42,", List.copyOf(list));
  }

  private static void addFields_404_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT TEAM ASSIGNMENT", "patientTeamAssignment", "POINTER", "0", "1", "404.42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TEAM POSITION", "teamPosition", "POINTER", "0", "2", "404.57", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "POSITION ASSIGNED DATE", "positionAssignedDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "POSITION UNASSIGNED DATE", "positionUnassignedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PC ROLE", "pcRole", "SET_OF_CODES", "0", "5", "", List.of("0:NON PC ASSIGNMENT", "1:PC ASSIGNMENT", "2:PC ATTENDING"), false));
    list.add(new FileManDD.FieldSpec(".06", "USER ENTERING", "userEntering", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "STATUS", "status", "SET_OF_CODES", "0", "12", "", List.of("DU:DOD UNASSIGN", "IU:INACTIVE UNASSIGN", "DD:REASSIGN-DOD REMOVED", "PR:PAT RELOCATION", "RP:REQ BY PAT", "NN:NOT NEEDED", "PC:PROV CHANGE", "PI:MVI MOVE/MERGE", "FT:INTRA FAC TRANS", "MU:MISSING/UNK", "MD:M-PACT DENIAL/WDRAW", "DC:DISCHARGE FROM CARE"), false));
    list.add(new FileManDD.FieldSpec(".13", "EXTEND AUTOMATIC INACTIVATION", "extendAutomaticInactivation", "SET_OF_CODES", "0", "13", "", List.of("0:DO NOT EXTEND", "1:PATIENT HAS FUTURE PC APPOINTMENT", "2:PROVIDER REQUEST-WILL CONTACT PATIENT", "3:PATIENT CONTACTED SITE FOR APPOINTMENT", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".14", "EXTENSION COMMENT", "extensionComment", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE FLAGGED FOR INACTIVATION", "dateFlaggedForInactivation", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".159", "SCHEDULED INACTIVATION DATE", "scheduledInactivationDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "EXTENDED BY", "extendedBy", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DATE DISINACTIVATED", "dateDisinactivated", "DATE_FM", "0", "17", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_404_43_0(list);
    return new FileManDD.FileSchema("404.43", "PATIENT TEAM POSITION ASSIGNMENT", "^SCPT(404.43,", List.copyOf(list));
  }

  private static void addFields_404_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "DISABLE ALL CLIENTS", "disableAllClients", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "DISABLE CLIENT AUTO-UPDATE", "disableClientAutoUpdate", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "RPC TIME LIMIT", "rpcTimeLimit", "NUMBER", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "HL7 TRANSMIT LIMIT", "hl7TransmitLimit", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "HL7 AUTO RETRANSMIT PERIOD", "hl7AutoRetransmitPeriod", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "BASELINE RUN DATE", "baselineRunDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SHORT INTERVAL EXPIRATION DATE", "shortIntervalExpirationDate", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PC STAFF AUTO INACTIVATE DATE", "pcStaffAutoInactivateDate", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TEAM AUTO INACTIVATE", "teamAutoInactivate", "SET_OF_CODES", "1", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "PC STAFF INACTIVATION RUN DATE", "pcStaffInactivationRunDate", "DATE_FM", "1", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_404_44_0(list);
    return new FileManDD.FileSchema("404.44", "PCMM PARAMETER", "^SCTM(404.44,", List.copyOf(list));
  }

  private static void addFields_404_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVER PATCH NUMBER", "serverPatchNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ASSOCIATED CLIENT", "associatedClient", "POINTER", "0", "2", "404.46", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ACTIVE SERVER VERSION", "activeServerVersion", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_404_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_404_45_0(list);
    return new FileManDD.FileSchema("404.45", "PCMM SERVER PATCH", "^SCTM(404.45,", List.copyOf(list));
  }

  private static void addFields_404_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLIENT VERSION NUMBER", "clientVersionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLIENT VERSION ENABLED", "clientVersionEnabled", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED RPCVERSION", "associatedRpcversion", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_404_46_0(list);
    return new FileManDD.FileSchema("404.46", "PCMM CLIENT PATCH", "^SCTM(404.46,", List.copyOf(list));
  }

  private static void addFields_404_471_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("T:TRANSMITTED", "A:ACCEPTED", "RJ:REJECTED", "M:MARKED FOR RE-TRANSMIT", "RT:RE-TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec(".05", "ACK RECEIVED DATE/TIME", "ackReceivedDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INCLUDED IN REJECT BULLETIN?", "includedInRejectBulletin", "SET_OF_CODES", "0", "6", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "WORKLOAD EVENT POINTER", "workloadEventPointer", "POINTER", "0", "7", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRACTITIONER", "practitioner", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ZPC SEGMENTS", "zpcSegments", "MULTIPLE", "ZPC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ERROR CODE", "errorCode", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_471() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_404_471_0(list);
    return new FileManDD.FileSchema("404.471", "PCMM HL7 TRANSMISSION LOG", "^SCPT(404.471,", List.copyOf(list));
  }

  private static void addFields_404_472_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE", "errorCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEGMENT", "segment", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FIELD", "field", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_472() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_404_472_0(list);
    return new FileManDD.FileSchema("404.472", "PCMM HL7 ERROR CODE", "^SCPT(404.472,", List.copyOf(list));
  }

  private static void addFields_404_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF EVENT", "dateTimeOfEvent", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION REQUIRED", "transmissionRequired", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "TEAM POSITION", "teamPosition", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER", "user", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EVENT POINTER", "eventPointer", "POINTER", "0", "7", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "WORKLOAD", "workload", "SET_OF_CODES", "0", "8", "", List.of("1:WORKLOAD"), false));
  }

  private static FileManDD.FileSchema buildSchema_404_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_404_48_0(list);
    return new FileManDD.FileSchema("404.48", "PCMM HL7 EVENT", "^SCPT(404.48,", List.copyOf(list));
  }

  private static void addFields_404_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INTEGRATION ID", "integrationId", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_404_49_0(list);
    return new FileManDD.FileSchema("404.49", "PCMM HL7 ID", "^SCPT(404.49,", List.copyOf(list));
  }

  private static void addFields_404_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM POSITION", "teamPosition", "POINTER", "0", "1", "404.57", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PRACTITIONER", "practitioner", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "STATUS REASON", "statusReason", "POINTER", "0", "5", "403.44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "USER ENTERING", "userEntering", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FTEE EQUIVALENT", "fteeEquivalent", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".091", "DATE FLAGGED FOR INACTIVATION", "dateFlaggedForInactivation", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".096", "AVAILABLE POSITIONS", "availablePositions", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".097", "MAX NUMBER OF PATIENTS", "maxNumberOfPatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".098", "CURRENT ACTIVE PATIENTS", "currentActivePatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".099", "ADJUSTED PANEL SIZE", "adjustedPanelSize", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INACTIVATED AUTOMATICALLY", "inactivatedAutomatically", "SET_OF_CODES", "0", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "TEAMLET POSITION", "teamletPosition", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "FTEE HISTORY", "fteeHistory", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_404_52_0(list);
    return new FileManDD.FileSchema("404.52", "POSITION ASSIGNMENT HISTORY", "^SCTM(404.52,", List.copyOf(list));
  }

  private static void addFields_404_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM POSITION", "teamPosition", "POINTER", "0", "1", "404.57", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "STATUS REASON", "statusReason", "POINTER", "0", "5", "403.44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PRECEPTOR TEAM POSITION", "preceptorTeamPosition", "POINTER", "0", "6", "404.57", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "USER ENTERING", "userEntering", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "PRECEPTOR NAME", "preceptorName", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_404_53_0(list);
    return new FileManDD.FileSchema("404.53", "PRECEPTOR ASSIGNMENT HISTORY", "^SCTM(404.53,", List.copyOf(list));
  }

  private static void addFields_404_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT CODE", "eventCode", "SET_OF_CODES", "0", "3", "", List.of("AD:DATE OF DEATH SET", "AR:DATE OF DEATH UNSET"), true));
    list.add(new FileManDD.FieldSpec(".04", "EVENT DATA", "eventData", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_404_54_0(list);
    return new FileManDD.FileSchema("404.54", "PCMM PATIENT EVENTS", "^SCPT(404.54,", List.copyOf(list));
  }

  private static void addFields_404_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM", "team", "POINTER", "0", "1", "404.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTOLINK", "autolink", "POINTER", "0", "2", "VARIABLE", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_404_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_404_56_0(list);
    return new FileManDD.FileSchema("404.56", "TEAM AUTOLINK", "^SCTM(404.56,", List.copyOf(list));
  }

  private static void addFields_404_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "POSITION", "position", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TEAM", "team", "POINTER", "0", "2", "404.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STANDARD ROLE NAME", "standardRoleName", "POINTER", "0", "3", "403.46", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "POSSIBLE PRIMARY PRACTITIONER?", "possiblePrimaryPractitioner", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "MAX NUMBER OF PATIENTS", "maxNumberOfPatients", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ASSOCIATED CLINIC", "associatedClinic", "POINTER", "0", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "*PRECEPTOR POSITION", "preceptorPosition", "POINTER", "0", "10", "404.57", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BEEPER NUMBER", "beeperNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CAN ACT AS PRECEPTOR?", "canActAsPreceptor", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "USER CLASS", "userClass", "POINTER", "0", "13", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "POSITION DESCRIPTION", "positionDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DEATH MESSAGE", "deathMessage", "SET_OF_CODES", "2", "1", "", List.of("T:TEAM'S PATIENTS", "P:POSITION'S PATIENTS", "N:DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec("2.02", "INPATIENT MESSAGE", "inpatientMessage", "SET_OF_CODES", "2", "2", "", List.of("T:TEAM'S PATIENTS", "P:POSITION'S PATIENTS", "N:DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec("2.03", "TEAM MESSAGE", "teamMessage", "SET_OF_CODES", "2", "3", "", List.of("T:TEAM'S PATIENTS", "P:POSITION'S PATIENTS", "N:DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec("2.04", "CONSULT MESSAGE", "consultMessage", "SET_OF_CODES", "2", "4", "", List.of("T:TEAM'S PATIENTS", "P:POSITION'S PATIENTS", "N:DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec("2.05", "PRECEPTOR DEATH MESSAGE", "preceptorDeathMessage", "SET_OF_CODES", "2", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.06", "PRECEPTOR INPATIENT MESSAGE", "preceptorInpatientMessage", "SET_OF_CODES", "2", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.07", "PRECEPTOR TEAM MESSAGE", "preceptorTeamMessage", "SET_OF_CODES", "2", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.08", "PRECEPTOR CONSULT MESSAGE", "preceptorConsultMessage", "SET_OF_CODES", "2", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.09", "AUTOMATIC INACTIVATION MESSAGE", "automaticInactivationMessage", "SET_OF_CODES", "2", "9", "", List.of("T:TEAM'S PATIENTS", "P:POSITION'S PATIENTS", "N:DO NOT SEND"), false));
    list.add(new FileManDD.FieldSpec("2.1", "PRECEPTOR INACTIVATION MESSAGE", "preceptorInactivationMessage", "SET_OF_CODES", "2", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "ASSOCIATED CLINICS", "associatedClinics", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CURRENT # OF PC PATIENTS", "currentOfPcPatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "CURRENT # OF PATIENTS", "currentOfPatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "FUTURE # OF PC PATIENTS", "futureOfPcPatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "FUTURE # OF PATIENTS", "futureOfPatients", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "CURRENT STATUS", "currentStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "CURRENT EFFECTIVE DATE", "currentEffectiveDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "CURRENT ACTIVATION DATE", "currentActivationDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "CURRENT INACTIVATION DATE", "currentInactivationDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "CURRENT PRACTITIONER", "currentPractitioner", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "CURRENT PRECEPTOR POSITION", "currentPreceptorPosition", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "CURRENT PRECEPTOR", "currentPreceptor", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "ACTIVE PRECEPTS", "activePrecepts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "ALLOW PRECEPTED CHANGE", "allowPreceptedChange", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "ALLOW PRECEPTOR CHANGE", "allowPreceptorChange", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "STAFF/POS INCONSISTENT REASON", "staffPosInconsistentReason", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(37);
    addFields_404_57_0(list);
    return new FileManDD.FileSchema("404.57", "TEAM POSITION", "^SCTM(404.57,", List.copyOf(list));
  }

  private static void addFields_404_58_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM", "team", "POINTER", "0", "1", "404.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS REASON", "statusReason", "POINTER", "0", "4", "403.44", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_404_58() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_404_58_0(list);
    return new FileManDD.FileSchema("404.58", "TEAM HISTORY", "^SCTM(404.58,", List.copyOf(list));
  }

  private static void addFields_404_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEAM POSITION", "teamPosition", "POINTER", "0", "1", "404.57", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS REASON", "statusReason", "POINTER", "0", "4", "403.44", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_404_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_404_59_0(list);
    return new FileManDD.FileSchema("404.59", "TEAM POSITION HISTORY", "^SCTM(404.59,", List.copyOf(list));
  }

  private static void addFields_404_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC STOP NAME", "clinicStopName", "POINTER", "0", "1", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXCLUDE CODE", "excludeCode", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_404_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_404_61_0(list);
    return new FileManDD.FileSchema("404.61", "MH PCMM STOP CODES", "^SCTM(404.61,", List.copyOf(list));
  }

  private static void addFields_404_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "ENABLE BLANK LINE?", "enableBlankLine", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.2", "EXCLUDE ADMIN CLINICS?", "excludeAdminClinics", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.3", "ADDITIONAL HEADER TEXT", "additionalHeaderText", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.01", "SD70 INSTALL DATE", "sd70InstallDate", "DATE_FM", "PATCH70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.02", "SD70 LAST DATE", "sd70LastDate", "DATE_FM", "PATCH70", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.1", "CWT EXTRACT 1 RUN DAY", "cwtExtract1RunDay", "NUMBER", "PATCH192", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.2", "CWT EXTRACT 1 LENGTH", "cwtExtract1Length", "NUMBER", "PATCH192", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.3", "CWT EXTRACT 2 RUN DAY", "cwtExtract2RunDay", "NUMBER", "PATCH192", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.4", "CWT EXTRACT 2 LENGTH", "cwtExtract2Length", "NUMBER", "PATCH192", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.5", "CWT EXTRACT INTERVAL", "cwtExtractInterval", "SET_OF_CODES", "PATCH192", "5", "", List.of("M:MONTHLY", "Q:QUARTERLY", "S:SEMI-ANNUAL", "A:ANNUAL"), false));
    list.add(new FileManDD.FieldSpec("192.6", "CWT DEFAULT RUN TIME", "cwtDefaultRunTime", "NUMBER", "PATCH192", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("192.7", "CWT EXTRACT 1 DESTINATION", "cwtExtract1Destination", "STRING", "PATCH192", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("192.8", "CWT EXTRACT 2 DESTINATION", "cwtExtract2Destination", "STRING", "PATCH192", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "LAST XMIT OUTPAT ENC NUMBER", "lastXmitOutpatEncNumber", "NUMBER", "AMB", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("702", "AMB CARE HL7 DATE", "ambCareHl7Date", "DATE_FM", "AMB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("703", "AMB CARE CLOSE OUT", "ambCareCloseOut", "DATE_FM", "AMB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("704", "AMB CARE LAG FOR ACK", "ambCareLagForAck", "NUMBER", "AMB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("705", "CLINIC UPDATE QUEUED FOR", "clinicUpdateQueuedFor", "DATE_FM", "AMB", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("706", "CLINIC UPDATE TASK #", "clinicUpdateTask", "NUMBER", "AMB", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("707", "CLINIC UPDATE COMPLETED ON", "clinicUpdateCompletedOn", "DATE_FM", "AMB", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("708", "AMBCARE MESSAGE LINES", "ambcareMessageLines", "NUMBER", "AMB", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("709", "ENCOUNTER DAY", "encounterDay", "MULTIPLE", "AMBCLN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("710", "NPCD ENCOUNTER MONTH", "npcdEncounterMonth", "MULTIPLE", "710", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("801", "USE USR CLASS FUNCTIONALITY?", "useUsrClassFunctionality", "SET_OF_CODES", "PCMM", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("802", "CHECK PC TEAM AT DISCHARGE?", "checkPcTeamAtDischarge", "SET_OF_CODES", "PCMM", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("803", "ENABLE AUTOLINK FUNCTIONALITY?", "enableAutolinkFunctionality", "SET_OF_CODES", "PCMM", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("804", "REASSIGNMENT MAIL GROUP", "reassignmentMailGroup", "POINTER", "PCMM", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "EARLIEST ENCOUNTER DATE", "earliestEncounterDate", "DATE_FM", "CNV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "CONVERSION DEFAULT DISP CLINIC", "conversionDefaultDispClinic", "POINTER", "CNV", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "DT SCHED FILE DELETE COMPLETED", "dtSchedFileDeleteCompleted", "DATE_FM", "CNV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "DATE CONVERSION COMPLETED", "dateConversionCompleted", "DATE_FM", "CNV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "LIMIT CONV RANGE TO 1 YEAR", "limitConvRangeTo1Year", "SET_OF_CODES", "CNV", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("906", "RE-CONVERSION ALLOWED", "reConversionAllowed", "SET_OF_CODES", "CNV", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("907", "MAXIMUM ERRORS ALLOWED", "maximumErrorsAllowed", "NUMBER", "CNV", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("908", "DATA TRANSFER COMPLETED", "dataTransferCompleted", "DATE_FM", "CNV", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "DISPLAY CANCELLED TEMPLATES", "displayCancelledTemplates", "SET_OF_CODES", "CNV", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1000", "FILE DELETION LOG", "fileDeletionLog", "MULTIPLE", "DELETED", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_404_91_0(list);
    return new FileManDD.FileSchema("404.91", "SCHEDULING PARAMETER", "^SD(404.91,", List.copyOf(list));
  }

  private static void addFields_404_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT GROUP", "reportGroup", "POINTER", "0", "2", "404.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SORTS", "sorts", "MULTIPLE", "SORTS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FIELDS", "fields", "MULTIPLE", "FIELDS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "FILES", "files", "MULTIPLE", "FILES", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_404_92_0(list);
    return new FileManDD.FileSchema("404.92", "SCHEDULING REPORT DEFINITION", "^SD(404.92,", List.copyOf(list));
  }

  private static void addFields_404_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIELD", "field", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COMPONENT NAME", "componentName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_404_93_0(list);
    return new FileManDD.FileSchema("404.93", "SCHEDULING REPORT FIELDS DEFINITION", "^SD(404.93,", List.copyOf(list));
  }

  private static void addFields_404_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT CLASS", "reportClass", "SET_OF_CODES", "0", "2", "", List.of("1:PCMM"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_404_94_0(list);
    return new FileManDD.FileSchema("404.94", "SCHEDULING REPORT GROUP", "^SD(404.94,", List.copyOf(list));
  }

  private static void addFields_404_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CREATOR", "creator", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACCESS LEVEL", "accessLevel", "SET_OF_CODES", "0", "3", "", List.of("1:PRIVATE", "2:PUBLIC"), false));
    list.add(new FileManDD.FieldSpec(".04", "REPORT", "report", "POINTER", "0", "4", "404.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LAST SAVED DATE/TIME", "lastSavedDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FIELDS", "fields", "MULTIPLE", "FIELDS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "SELECTIONS", "selections", "MULTIPLE", "FILES", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_404_95_0(list);
    return new FileManDD.FileSchema("404.95", "SCHEDULING REPORT QUERY TEMPLATE", "^SD(404.95,", List.copyOf(list));
  }

  private static void addFields_404_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:ENCOUNTER"), true));
    list.add(new FileManDD.FieldSpec(".03", "START DATE", "startDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "END DATE", "endDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "LAST LOG EVENT", "lastLogEvent", "SET_OF_CODES", "0", "5", "", List.of("0:ESTIMATE", "1:CONVERT", "2:RE-CONVERT", "3:CANCEL"), false));
    list.add(new FileManDD.FieldSpec(".06", "BULLETIN UPON COMPLETION", "bulletinUponCompletion", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "LAST LOG EVENT STATUS", "lastLogEventStatus", "SET_OF_CODES", "0", "7", "", List.of("1:PENDING", "2:STARTED", "3:STOPPED", "4:RE-STARTED", "5:COMPLETED", "6:QUEUED", "7:CANCELED"), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST LOG REQUEST ACTION", "lastLogRequestAction", "SET_OF_CODES", "0", "8", "", List.of("1:SCHEDULE", "2:STOP", "3:RE-START"), false));
    list.add(new FileManDD.FieldSpec(".09", "CONVERSION CANCELED", "conversionCanceled", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "LAST ENTRY PROCESSED", "lastEntryProcessed", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "NUMBER OF ENTRIES", "numberOfEntries", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "TASK #", "task", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "VOLUME SET", "volumeSet", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "TOTAL ERRORS LOGGED", "totalErrorsLogged", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NUMBER OF ADD/EDITS FOUND", "numberOfAddEditsFound", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "NUMBER OF ANCILLARIES FOUND", "numberOfAncillariesFound", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "NUMBER OF APPOINTMENTS FOUND", "numberOfAppointmentsFound", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "NUMBER OF CREDIT STOPS FOUND", "numberOfCreditStopsFound", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "NUMBER OF DISPOSITIONS FOUND", "numberOfDispositionsFound", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "RECORDS NOT CONVERTED", "recordsNotConverted", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "NUMBER OF ENCOUNTERS", "numberOfEncounters", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "NUMBER OF VISITS", "numberOfVisits", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "NUMBER OF V PROVIDERs", "numberOfVProviders", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "NUMBER OF V POVs", "numberOfVPovs", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "NUMBER OF V CPTs", "numberOfVCpts", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REQUEST LOG", "requestLog", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ERROR LOG", "errorLog", "WORD_PROCESSING", "ERROR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "EVENT LOG", "eventLog", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "SCE GLOBAL ESTIMATE", "sceGlobalEstimate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "AUPNVSIT GLOBAL ESTIMATE", "aupnvsitGlobalEstimate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "AUPNVPRV GLOBAL ESTIMATE", "aupnvprvGlobalEstimate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "AUPNVPOV GLOBAL ESTIMATE", "aupnvpovGlobalEstimate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "AUPNVCPT GLOBAL ESTIMATE", "aupnvcptGlobalEstimate", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_404_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_404_98_0(list);
    return new FileManDD.FileSchema("404.98", "SCHEDULING CONVERSION SPECIFICATION TEMPLATE", "^SD(404.98,", List.copyOf(list));
  }

  private static void addFields_407_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INITIAL SECTION OF LETTER", "initialSectionOfLetter", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FINAL SECTION OF LETTER", "finalSectionOfLetter", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT DEFAULT PROVIDER?", "printDefaultProvider", "SET_OF_CODES", "3", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT CLINIC LOCATION?", "printClinicLocation", "SET_OF_CODES", "3", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_407_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_407_5_0(list);
    return new FileManDD.FileSchema("407.5", "LETTER", "^VA(407.5,", List.copyOf(list));
  }

  private static void addFields_407_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE NAME", "codeName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_407_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_407_6_0(list);
    return new FileManDD.FileSchema("407.6", "LETTER TYPE", "^VA(407.6,", List.copyOf(list));
  }

  private static void addFields_409_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IGNORE MEANS TEST BILLING", "ignoreMeansTestBilling", "SET_OF_CODES", "0", "2", "", List.of("1:IGNORE"), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("4", "SYNONYM", "synonym", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DUAL ELIGIBILITY ALLOWED", "dualEligibilityAllowed", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "DEFAULT ELIGIBILITY", "defaultEligibility", "POINTER", "0", "6", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_1_0(list);
    return new FileManDD.FileSchema("409.1", "APPOINTMENT TYPE", "^SD(409.1,", List.copyOf(list));
  }

  private static void addFields_409_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("P:PATIENT", "C:CLINIC", "B:BOTH"), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "REOPEN REQUEST UPON CANCEL", "reopenRequestUponCancel", "SET_OF_CODES", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SYSTEM USE ONLY", "systemUseOnly", "SET_OF_CODES", "0", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_409_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_409_2_0(list);
    return new FileManDD.FileSchema("409.2", "CANCELLATION REASONS", "^SD(409.2,", List.copyOf(list));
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

  private static void addFields_409_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE/SPECIALTY", "serviceSpecialty", "POINTER", "0", "1", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTITUTION", "institution", "MULTIPLE", "I", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_31_0(list);
    return new FileManDD.FileSchema("409.31", "SD WL SERVICE/SPECIALTY", "^SDWL(409.31,", List.copyOf(list));
  }

  private static void addFields_409_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "6", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE ACTIVATED", "dateActivated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVATION DATE ENTERED BY", "activationDateEnteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVATION DATE ENTERED BY", "inactivationDateEnteredBy", "POINTER", "0", "5", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_409_32_0(list);
    return new FileManDD.FileSchema("409.32", "SD WL CLINIC LOCATION", "^SDWL(409.32,", List.copyOf(list));
  }

  private static void addFields_409_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WAIT LIST ENTRY", "waitListEntry", "POINTER", "0", "1", "409.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("P:PENDING XMIT", "T:TRANSMITTED", "R:RECEIVED", "X:REFUSED", "A:RESOLVED", "C:CANCELLED", "E:ON EWL"), true));
    list.add(new FileManDD.FieldSpec("4", "REQUESTOR", "requestor", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMMENT", "comment", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RECEIVING FACILITY TRANSFER ID", "receivingFacilityTransferId", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ACCEPTING PERSON", "acceptingPerson", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_35_0(list);
    return new FileManDD.FileSchema("409.35", "SDWL TRANSFER REQUEST", "^SDWL(409.35,", List.copyOf(list));
  }

  private static void addFields_409_36_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "1", "1", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "REQUESTING STATION NUMBER", "requestingStationNumber", "NUMBER", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", "ADDR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", "ADDR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", "ADDR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", "ADDR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", "ADDR", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "NUMBER", "ADDR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "COUNTY", "county", "POINTER", "ADDR", "7", "5.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "TEMPORARY ADDRESS START DATE", "temporaryAddressStartDate", "DATE_FM", "ADDR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1218", "TEMPORARY ADDRESS END DATE", "temporaryAddressEndDate", "DATE_FM", "ADDR", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE NUMBER", "phoneNumber", "STRING", "ADDR", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "COVERSHEET REQUESTED", "coversheetRequested", "SET_OF_CODES", ".1", "3", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".301", "SERVICE CONNECTED?", "serviceConnected", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".302", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".361", "PRIMARY ELIGIBILITY CODE", "primaryEligibilityCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".4", "COMMENTS", "comments", "WORD_PROCESSING", "COMM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "SENDING FACILITY TRANSFER ID", "sendingFacilityTransferId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "2", "4", "", List.of("P:PENDING", "E:EWL", "C:CLOSED", "R:REMOVED", "T:TRANSFERRED"), false));
    list.add(new FileManDD.FieldSpec("2", "FACILITY TRANSFERRED TO", "facilityTransferredTo", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WAIT LIST TYPE", "waitListType", "SET_OF_CODES", "WL", "1", "", List.of("1:PCMM TEAM ASSIGNMENT", "2:PCMM POSITION ASSIGNMENT", "3:SERVICE/SPECIALTY", "4:SPECIFIC CLINIC"), false));
    list.add(new FileManDD.FieldSpec("5", "WAIT LIST TYPE EXTENSION", "waitListTypeExtension", "STRING", "WL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DESIRED DATE OF APPOINTMENT", "desiredDateOfAppointment", "DATE_FM", "WL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("409.3", "SD WAIT LIST ENTRY", "sdWaitListEntry", "POINTER", "2", "5", "409.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.01", "INTEGRATION CONTROL NUMBER", "integrationControlNumber", "NUMBER", "1", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_36() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_409_36_0(list);
    return new FileManDD.FileSchema("409.36", "SDWL TRANSFER ACCEPT", "^SDWL(409.36,", List.copyOf(list));
  }

  private static void addFields_409_39_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TREATING FACILITY CAL", "treatingFacilityCal", "SET_OF_CODES", "0", "2", "", List.of("N:NEW", "E:ESTABLISHED", "P:PRIOR", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("2", "ENROLL API CAL", "enrollApiCal", "SET_OF_CODES", "0", "3", "", List.of("N:NEW", "E:EST", "P:PRIOR", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("3", "VSSC DATA CAL", "vsscDataCal", "SET_OF_CODES", "0", "4", "", List.of("N:NEW", "E:EST", "P:PRIOR", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("4", "CURRENT CAL EWL FILE", "currentCalEwlFile", "SET_OF_CODES", "0", "5", "", List.of("N:NEW", "E:EST", "P:PRIOR", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("5", "TF DATE USED", "tfDateUsed", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ENROLLEE API DATE USED", "enrolleeApiDateUsed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VSSC DATE USED", "vsscDateUsed", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EWL ORIG DATE", "ewlOrigDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "NEW CAL STATUS", "newCalStatus", "SET_OF_CODES", "0", "11", "", List.of("N:NEW", "U:UNDETERMINED", "P:PRIOR", "E:ESTABLISHED"), false));
    list.add(new FileManDD.FieldSpec("9", "EWL IEN", "ewlIen", "NUMBER", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_39() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_409_39_0(list);
    return new FileManDD.FileSchema("409.39", "EWL CLEAN-UP", "^SDWL(409.39,", List.copyOf(list));
  }

  private static void addFields_409_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROMPT", "prompt", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INPUT TYPE", "inputType", "SET_OF_CODES", "0", "3", "", List.of("F:FREE-TEXT", "N:NUMERIC", "S:SET", "Y:YES/NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT", "defaultVal", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "REQUIRED", "required", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY NAME", "displayName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ABBREVATION", "abbrevation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INPUT PARAMETERS", "inputParameters", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_409_41_0(list);
    return new FileManDD.FileSchema("409.41", "OUTPATIENT CLASSIFICATION TYPE", "^SD(409.41,", List.copyOf(list));
  }

  private static void addFields_409_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "POINTER", "0", "1", "409.41", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "2", "409.68", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VALUE", "value", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_42_0(list);
    return new FileManDD.FileSchema("409.42", "OUTPATIENT CLASSIFICATION", "^SDD(409.42,", List.copyOf(list));
  }

  private static void addFields_409_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "2", "409.68", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DIAGNOSIS RANKING", "diagnosisRanking", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_43_0(list);
    return new FileManDD.FileSchema("409.43", "OUTPATIENT DIAGNOSIS", "^SDD(409.43,", List.copyOf(list));
  }

  private static void addFields_409_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROVIDER", "provider", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "2", "409.68", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER TYPE CODE", "providerTypeCode", "POINTER", "0", "3", "8932.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_44_0(list);
    return new FileManDD.FileSchema("409.44", "OUTPATIENT PROVIDER", "^SDD(409.44,", List.copyOf(list));
  }

  private static void addFields_409_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STOP CODE NUMBER", "stopCodeNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("75", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_45_0(list);
    return new FileManDD.FileSchema("409.45", "OUTPATIENT CLASSIFICATION STOP CODE EXCEPTION", "^SD(409.45,", List.copyOf(list));
  }

  private static void addFields_409_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "1", "409.68", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE CREATED", "dateCreated", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("N:NEW", "R:REVIEW", "C:COMPLETED"), true));
    list.add(new FileManDD.FieldSpec(".06", "SERV. CONNECT (OK BY USER?)", "servConnectOkByUser", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE OF ENCOUNTER", "dateOfEncounter", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SERV. CONNECT (OK BY VBA/ICD?)", "servConnectOkByVbaIcd", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "CLAIMS TRACKING ENTRY", "claimsTrackingEntry", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PATIENT", "patient", "POINTER", "0", "11", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "DIVISION", "division", "POINTER", "0", "12", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SERV. CONNECT (ORIGINAL VALUE)", "servConnectOriginalValue", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "TRACK EDITS", "trackEdits", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_409_48_0(list);
    return new FileManDD.FileSchema("409.48", "SDSC SERVICE CONNECTED CHANGES", "^SDSC(409.48,", List.copyOf(list));
  }

  private static void addFields_409_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "3", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CLINIC STOP CODE", "clinicStopCode", "MULTIPLE", "CS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "# OF AMBULATORY PROCEDURES", "ofAmbulatoryProcedures", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "PROCEDURE REIMBURSEMENT", "procedureReimbursement", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "TOTAL LOCAL COST", "totalLocalCost", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_409_5_0(list);
    return new FileManDD.FileSchema("409.5", "SCHEDULING VISITS", "^SDV(", List.copyOf(list));
  }

  private static void addFields_409_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "APPOINTMENT ENTRY", "appointmentEntry", "NUMBER", " ", "", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".01", "APPOINTMENT DATE/TIME", "appointmentDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CLINIC", "clinic", "POINTER", "0", "3", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "0", "4", "375", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_409_55_0(list);
    return new FileManDD.FileSchema("409.55", "APPOINTMENT PFSS ACCOUNT REFERENCE", "^SD(409.55,", List.copyOf(list));
  }

  private static void addFields_409_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RUN DATE", "runDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TASK ID", "taskId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "LAST BATCH # OF THIS RUN", "lastBatchOfThisRun", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "LAST SCANNED DATE", "lastScannedDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.3", "# OF APPOINTMENTS", "ofAppointments", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "# OF BATCHES", "ofBatches", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "TRANSMISSION FINISHED", "transmissionFinished", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BATCH TRACKING", "batchTracking", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_409_6_0(list);
    return new FileManDD.FileSchema("409.6", "PATIENT APPOINTMENT INFO LOG", "^SDWL(409.6,", List.copyOf(list));
  }

  private static void addFields_409_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TITLE", "title", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_62_0(list);
    return new FileManDD.FileSchema("409.62", "APPOINTMENT GROUP", "^SD(409.62,", List.copyOf(list));
  }

  private static void addFields_409_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CHECK IN ALLOWED?", "checkInAllowed", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "CANCEL ALLOWED?", "cancelAllowed", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "NO-SHOW ALLOWED?", "noShowAllowed", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "CHECK OUT ALLOWED?", "checkOutAllowed", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "ASSOCIATED STATUS GROUPS", "associatedStatusGroups", "MULTIPLE", "CAT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_63_0(list);
    return new FileManDD.FileSchema("409.63", "APPOINTMENT STATUS", "^SD(409.63,", List.copyOf(list));
  }

  private static void addFields_409_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE", "file", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUBSCRIPTS IN GLOBAL ROOT", "subscriptsInGlobalRoot", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "$STORAGE LIMIT", "storageLimit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "OK TO TRANSPORT?", "okToTransport", "SET_OF_CODES", "0", "7", "", List.of("0:NOT OK", "1:OK"), false));
    list.add(new FileManDD.FieldSpec("101", "OPEN METHOD", "openMethod", "STRING", "OPEN", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "CLOSE METHOD", "closeMethod", "STRING", "CLOSE", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "SCAN METHOD", "scanMethod", "STRING", "SCAN", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "ZERO NODE METHOD", "zeroNodeMethod", "STRING", "ZERO", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "SUPPORTED INDEXES", "supportedIndexes", "MULTIPLE", "INDEX", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_409_64_0(list);
    return new FileManDD.FileSchema("409.64", "QUERY OBJECT", "^SD(409.64,", List.copyOf(list));
  }

  private static void addFields_409_65_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPOINTMENT DATE", "appointmentDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE LAST UPDATE STARTED", "dateLastUpdateStarted", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "UPDATE METHOD", "updateMethod", "SET_OF_CODES", "0", "3", "", List.of("1:DAILY BACKGROUND JOB", "2:MANUALLY QUEUED"), false));
    list.add(new FileManDD.FieldSpec(".04", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE LAST UPDATE COMPLETED", "dateLastUpdateCompleted", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_65() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_409_65_0(list);
    return new FileManDD.FileSchema("409.65", "APPOINTMENT STATUS UPDATE LOG", "^SDD(409.65,", List.copyOf(list));
  }

  private static void addFields_409_66_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("A:APPOINTMENT", "S:STOP CODE", "D:DISPOSITION"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_66() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_66_0(list);
    return new FileManDD.FileSchema("409.66", "APPOINTMENT TRANSACTION TYPE", "^SD(409.66,", List.copyOf(list));
  }

  private static void addFields_409_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_67_0(list);
    return new FileManDD.FileSchema("409.67", "CLINIC GROUP", "^SD(409.67,", List.copyOf(list));
  }

  private static void addFields_409_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CLINIC STOP CODE", "clinicStopCode", "POINTER", "0", "3", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LOCATION", "location", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VISIT FILE ENTRY", "visitFileEntry", "POINTER", "0", "5", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PARENT ENCOUNTER", "parentEncounter", "POINTER", "0", "6", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CHECK OUT PROCESS COMPLETION", "checkOutProcessCompletion", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ORIGINATING PROCESS TYPE", "originatingProcessType", "SET_OF_CODES", "0", "8", "", List.of("1:APPOINTMENT", "2:STOP CODE ADDITION", "3:DISPOSITION", "4:CREDIT STOP CODE"), true));
    list.add(new FileManDD.FieldSpec(".09", "EXTENDED REFERENCE", "extendedReference", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "APPOINTMENT TYPE", "appointmentType", "POINTER", "0", "10", "409.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "11", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "STATUS", "status", "POINTER", "0", "12", "409.63", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "ELIGIBILITY OF ENCOUNTER", "eligibilityOfEncounter", "POINTER", "0", "13", "8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "UNIQUE VISIT NUMBER", "uniqueVisitNumber", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EDITED LAST BY", "editedLastBy", "POINTER", "USER", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "USER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "CREATED BY", "createdBy", "POINTER", "USER", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "USER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "COMPUTER GENERATED?", "computerGenerated", "SET_OF_CODES", "CG", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("202", "UNRESOLVED APPT TYPE REASON", "unresolvedApptTypeReason", "SET_OF_CODES", "CG", "2", "", List.of("1:DUAL ELIGIBILITY", "2:POSSIBLE COMP & PEN"), false));
    list.add(new FileManDD.FieldSpec("901", "CREATED BY CONVERSION", "createdByConversion", "SET_OF_CODES", "CNV", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("902", "ORIGINAL CREATE DT FROM 'SDV'", "originalCreateDtFromSdv", "DATE_FM", "CNV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "NON-HISTORICAL STOP CODE USED", "nonHistoricalStopCodeUsed", "SET_OF_CODES", "CNV", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("904", "CONVERSION COMPLETED", "conversionCompleted", "SET_OF_CODES", "CNV", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("905", "DATE OF LAST CONVERSION", "dateOfLastConversion", "DATE_FM", "CNV", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_409_68_0(list);
    return new FileManDD.FileSchema("409.68", "OUTPATIENT ENCOUNTER", "^SCE(", List.copyOf(list));
  }

  private static void addFields_409_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "2", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DELETED OUTPATIENT ENCOUNTER", "deletedOutpatientEncounter", "POINTER", "0", "3", "409.74", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMISSION REQUIRED", "transmissionRequired", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMISSION EVENT", "transmissionEvent", "SET_OF_CODES", "0", "5", "", List.of("0:RETRANSMIT", "1:ADD", "2:EDIT", "3:DELETE"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME OF EVENT", "dateTimeOfEvent", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USER CAUSING EVENT", "userCausingEvent", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE/TIME OF XMIT TO NPCDB", "dateTimeOfXmitToNpcdb", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MESSAGE ID OF XMIT TO NPCDB", "messageIdOfXmitToNpcdb", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "BATCH ID OF XMIT TO NPCDB", "batchIdOfXmitToNpcdb", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE/TIME OF ACK FROM NPCDB", "dateTimeOfAckFromNpcdb", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ACK CODE FOR ACK FROM NPCDB", "ackCodeForAckFromNpcdb", "SET_OF_CODES", "1", "5", "", List.of("A:ACCEPTED", "R:REJECTED", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("20.01", "PATIENT", "patient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "ENCOUNTER DATE", "encounterDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "HOSPITAL LOCATION", "hospitalLocation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "PATIENT SSN", "patientSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.05", "ENCOUNTER DIVISION", "encounterDivision", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.06", "ENCOUNTER DIVISION (INTERNAL)", "encounterDivisionInternal", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_409_73_0(list);
    return new FileManDD.FileSchema("409.73", "TRANSMITTED OUTPATIENT ENCOUNTER", "^SD(409.73,", List.copyOf(list));
  }

  private static void addFields_409_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENCOUNTER DATE/TIME", "encounterDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DELETION DATE/TIME", "deletionDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "OLD ENCOUNTER ZERO NODE", "oldEncounterZeroNode", "STRING", "1", "E1,245", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_409_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_409_74_0(list);
    return new FileManDD.FileSchema("409.74", "DELETED OUTPATIENT ENCOUNTER", "^SD(409.74,", List.copyOf(list));
  }

  private static void addFields_409_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMITTED ENCOUNTER", "transmittedEncounter", "POINTER", "0", "1", "409.73", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR CODE", "errorCode", "POINTER", "0", "2", "409.76", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "DATE/TIME OF X-MIT TO NPCDB", "dateTimeOfXMitToNpcdb", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_75_0(list);
    return new FileManDD.FileSchema("409.75", "TRANSMITTED OUTPATIENT ENCOUNTER ERROR", "^SD(409.75,", List.copyOf(list));
  }

  private static void addFields_409_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE", "errorCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE OF ERROR", "sourceOfError", "SET_OF_CODES", "0", "2", "", List.of("N:NPCD", "V:VISTA", "T:HL7 TRANSMISSION"), true));
    list.add(new FileManDD.FieldSpec("11", "ERROR CODE DESCRIPTION", "errorCodeDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CORRECTIVE ACTION DESCRIPTION", "correctiveActionDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "VALIDATION LOGIC", "validationLogic", "STRING", "CHK", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CORRECTION LOGIC", "correctionLogic", "STRING", "COR", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_409_76_0(list);
    return new FileManDD.FileSchema("409.76", "TRANSMITTED OUTPATIENT ENCOUNTER ERROR CODE", "^SD(409.76,", List.copyOf(list));
  }

  private static void addFields_409_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSMITTED OUTPAT ENCOUNTER", "transmittedOutpatEncounter", "POINTER", "0", "1", "409.73", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME OF ENCOUNTER", "dateTimeOfEncounter", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LOCATION", "location", "POINTER", "0", "4", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "5", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "UNIQUE VISIT ID", "uniqueVisitId", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DATE/TIME OF TRANSMISSION", "dateTimeOfTransmission", "DATE_FM", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "MESSAGE ID OF TRANSMISSION", "messageIdOfTransmission", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "BATCH ID OF TRANSMISSION", "batchIdOfTransmission", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE/TIME OF ACKNOWLEDGEMENT", "dateTimeOfAcknowledgement", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ACKNOWLEDGEMENT CODE RECEIVED", "acknowledgementCodeReceived", "SET_OF_CODES", "2", "2", "", List.of("A:ACCEPTED", "R:REJECTED", "E:ERROR"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_409_77_0(list);
    return new FileManDD.FileSchema("409.77", "ACRP TRANSMISSION HISTORY", "^SD(409.77,", List.copyOf(list));
  }

  private static void addFields_409_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAJOR VERSION", "majorVersion", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MINOR VERSION", "minorVersion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BUILD", "build", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_81_0(list);
    return new FileManDD.FileSchema("409.81", "SDEC APPLICATION", "^SDEC(409.81,", List.copyOf(list));
  }

  private static void addFields_409_822_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESS GROUP", "accessGroup", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_409_822() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_409_822_0(list);
    return new FileManDD.FileSchema("409.822", "SDEC ACCESS GROUP", "^SDEC(409.822,", List.copyOf(list));
  }

  private static void addFields_409_823_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESS TYPE NAME", "accessTypeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "DEPARTMENT NAME", "departmentName", "POINTER", "0", "3", "409.832", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY COLOR", "displayColor", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RED", "red", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "GREEN", "green", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "BLUE", "blue", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PREVENT ACCESS", "preventAccess", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_823() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_823_0(list);
    return new FileManDD.FileSchema("409.823", "SDEC ACCESS TYPE", "^SDEC(409.823,", List.copyOf(list));
  }

  private static void addFields_409_824_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESS GROUP", "accessGroup", "POINTER", "0", "1", "409.822", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACCESS TYPE", "accessType", "POINTER", "0", "2", "409.823", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_824() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_824_0(list);
    return new FileManDD.FileSchema("409.824", "SDEC ACCESS GROUP TYPE", "^SDEC(409.824,", List.copyOf(list));
  }

  private static void addFields_409_831_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESOURCE", "resource", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".012", "RESOURCE TYPE", "resourceType", "POINTER", "0", "11", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".015", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".016", "ENTERED BY USER", "enteredByUser", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".021", "INACTIVATED DATE/TIME", "inactivatedDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".022", "INACTIVATED BY USER", "inactivatedByUser", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".025", "REACTIVATED DATE/TIME", "reactivatedDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".026", "REACTIVATED BY USER", "reactivatedByUser", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TIME SCALE", "timeScale", "SET_OF_CODES", "0", "3", "", List.of("5:5", "10:10", "15:15", "20:20", "30:30", "60:60"), false));
    list.add(new FileManDD.FieldSpec(".04", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LETTER TEXT", "letterText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "NO SHOW LETTER", "noShowLetter", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "CLINIC CANCELLATION LETTER", "clinicCancellationLetter", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "ASSOCIATED VISTA CLINICS", "associatedVistaClinics", "MULTIPLE", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_831() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_409_831_0(list);
    return new FileManDD.FileSchema("409.831", "SDEC RESOURCE", "^SDEC(409.831,", List.copyOf(list));
  }

  private static void addFields_409_832_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESOURCE", "resource", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_832() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_409_832_0(list);
    return new FileManDD.FileSchema("409.832", "SDEC RESOURCE GROUP", "^SDEC(409.832,", List.copyOf(list));
  }

  private static void addFields_409_833_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESOURCENAME", "resourcename", "POINTER", "0", "1", "409.831", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USERNAME", "username", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OVERBOOK", "overbook", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "MODIFY SCHEDULE", "modifySchedule", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "MODIFY APPOINTMENTS", "modifyAppointments", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "MASTEROVERBOOK", "masteroverbook", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_833() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_409_833_0(list);
    return new FileManDD.FileSchema("409.833", "SDEC RESOURCE USER", "^SDEC(409.833,", List.copyOf(list));
  }

  private static void addFields_409_834_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_834() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_834_0(list);
    return new FileManDD.FileSchema("409.834", "SDEC ADDITIONAL RESOURCE", "^SDEC(409.834,", List.copyOf(list));
  }

  private static void addFields_409_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STARTTIME", "starttime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENDTIME", "endtime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CHECKIN", "checkin", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CHECK IN TIME ENTERED", "checkInTimeEntered", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT", "patient", "POINTER", "0", "5", "9000001", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "APPOINTMENT TYPE", "appointmentType", "POINTER", "0", "6", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESOURCE", "resource", "POINTER", "0", "7", "409.831", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATA ENTRY CLERK", "dataEntryClerk", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE APPT MADE", "dateApptMade", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "NOSHOW", "noshow", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".101", "NOSHOW DATETIME", "noshowDatetime", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".102", "NOSHOW BY USER", "noshowByUser", "POINTER", "0", "24", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "REBOOK DATETIME", "rebookDatetime", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CANCEL DATETIME", "cancelDatetime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".121", "CANCELLED BY USER", "cancelledByUser", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "CANCELLATION REASON", "cancellationReason", "POINTER", "0", "22", "409.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "WALKIN", "walkin", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "CHECKOUT", "checkout", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "V PROVIDER IEN", "vProviderIen", "POINTER", "0", "15", "9000010.06", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PROVIDER", "provider", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "STATUS", "status", "SET_OF_CODES", "0", "17", "", List.of("N:NO-SHOW", "C:CANCELLED BY CLINIC", "NA:NO-SHOW & AUTO RE-BOOK", "CA:CANCELLED BY CLINIC & AUTO RE-BOOK", "I:INPATIENT APPOINTMENT", "PC:CANCELLED BY PATIENT", "PCA:CANCELLED BY PATIENT & AUTO-REBOOK", "NT:NO ACTION TAKEN", "CNV:CONVERTED TO CERNER"), false));
    list.add(new FileManDD.FieldSpec(".18", "LENGTH OF APPT", "lengthOfAppt", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "PREV APPT STATUS", "prevApptStatus", "POINTER", "0", "19", "409.63", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "DESIRED DATE OF APPOINTMENT", "desiredDateOfAppointment", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "EXTERNAL ID", "externalId", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "APPT REQUEST TYPE", "apptRequestType", "POINTER", "2", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "PATIENT STATUS", "patientStatus", "SET_OF_CODES", "2", "2", "", List.of("N:NEW", "E:ESTABLISHED"), false));
    list.add(new FileManDD.FieldSpec(".24", "APPLICATION", "application", "SET_OF_CODES", "2", "3", "", List.of("C:CPRS", "VG:VSE GUI", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".25", "VERSION NUMBER", "versionNumber", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NOTE", "note", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "NOTE AUDITING", "noteAuditing", "MULTIPLE", "NOTEAUD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VVS APPOINTMENT", "vvsAppointment", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "MISSION ACT ELIGIBLE", "missionActEligible", "SET_OF_CODES", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CHECK-IN STEP STATUS", "checkInStepStatus", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT COMMENTS", "patientComments", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "RECALL REMINDER REMOVED", "recallReminderRemoved", "POINTER", "5", "1", "403.56", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_409_84_0(list);
    return new FileManDD.FileSchema("409.84", "SDEC APPOINTMENT", "^SDEC(409.84,", List.copyOf(list));
  }

  private static void addFields_409_842_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHECK-IN STEP STATUS", "checkInStepStatus", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_842() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_409_842_0(list);
    return new FileManDD.FileSchema("409.842", "SDEC CHECK-IN STEP STATUS", "^SDEC(409.842,", List.copyOf(list));
  }

  private static void addFields_409_845_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREFERENCES", "preferences", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_845() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_409_845_0(list);
    return new FileManDD.FileSchema("409.845", "SDEC PREFERENCES AND SPECIAL NEEDS", "^SDEC(409.845,", List.copyOf(list));
  }

  private static void addFields_409_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT STATUS", "patientStatus", "SET_OF_CODES", "0", "7", "", List.of("N:NEW", "E:ESTABLISHED"), false));
    list.add(new FileManDD.FieldSpec("1", "CREATE DATE", "createDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INSTITUTION", "institution", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "5", "", List.of("APPT:APPOINTMENT", "MOBILE:MOBILE", "W2VA:WELCOME TO VA", "RTC:RETURN TO CLINIC", "VETERAN:VETERAN"), true));
    list.add(new FileManDD.FieldSpec("5", "VAOS GUID", "vaosGuid", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MODALITY", "modality", "SET_OF_CODES", "SDMOD", "1", "", List.of("FACE2FACE:FACE TO FACE", "TELEPHONE:TELEPHONE", "VIDEO:VIDEO"), false));
    list.add(new FileManDD.FieldSpec("8", "REQ SPECIFIC CLINIC", "reqSpecificClinic", "POINTER", "0", "9", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.5", "REQ SERVICE/SPECIALTY", "reqServiceSpecialty", "POINTER", "0", "4", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "REQ SECONDARY STOP CODE", "reqSecondaryStopCode", "POINTER", "SDREQ", "1", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "REQ APPOINTMENT TYPE", "reqAppointmentType", "POINTER", "0", "6", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORIGINATING USER", "originatingUser", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRIORITY", "priority", "SET_OF_CODES", "0", "11", "", List.of("A:ASAP", "F:FUTURE"), true));
    list.add(new FileManDD.FieldSpec("10.5", "ENROLLMENT PRIORITY", "enrollmentPriority", "SET_OF_CODES", "0", "25", "", List.of("1:GROUP 1", "2:GROUP 2", "3:GROUP 3", "4:GROUP 4", "5:GROUP 5", "6:GROUP 6", "7:GROUP 7", "8:GROUP 8"), false));
    list.add(new FileManDD.FieldSpec("11", "REQUESTED BY", "requestedBy", "SET_OF_CODES", "0", "12", "", List.of("1:PROVIDER", "2:PATIENT"), true));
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
    list.add(new FileManDD.FieldSpec("19", "DATE DISPOSITIONED", "dateDispositioned", "DATE_FM", "DIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DISPOSITIONED BY", "dispositionedBy", "POINTER", "DIS", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DISPOSITION", "disposition", "POINTER", "DIS", "3", "409.853", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "DISPOSITION CLOSED BY CLEANUP", "dispositionClosedByCleanup", "SET_OF_CODES", "DIS", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "CID/PREFERRED DATE OF APPT", "cidPreferredDateOfAppt", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "CURRENT STATUS", "currentStatus", "SET_OF_CODES", "0", "17", "", List.of("O:OPEN", "C:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("25", "COMMENTS", "comments", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "COMMENTS AUDIT", "commentsAudit", "MULTIPLE", "COMAUD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "MULTIPLE APPOINTMENT RTC", "multipleAppointmentRtc", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "MULT APPT RTC INTERVAL", "multApptRtcInterval", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "MULT APPT NUMBER", "multApptNumber", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.1", "MULT CHILD SEQUENCE NUMBER", "multChildSequenceNumber", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.3", "MULT APPTS MADE", "multApptsMade", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.5", "MRTC CALC PREF DATES", "mrtcCalcPrefDates", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.8", "PARENT REQUEST", "parentRequest", "POINTER", "3", "5", "409.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PATIENT CONTACT", "patientContact", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "VS AUDIT", "vsAudit", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ORDER ID", "orderId", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TIME SENSITIVE", "timeSensitive", "SET_OF_CODES", "7", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "PREREQUISITE", "prerequisite", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PID CHANGE ALLOWED", "pidChangeAllowed", "SET_OF_CODES", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PID HISTORY", "pidHistory", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DUPLICATE REASON", "duplicateReason", "STRING", "51", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PATIENT COMMENTS", "patientComments", "WORD_PROCESSING", "PATCOM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "EAS RPC", "easRpc", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EAS APPID", "easAppid", "STRING", "9", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(55);
    addFields_409_85_0(list);
    return new FileManDD.FileSchema("409.85", "SDEC APPT REQUEST", "^SDEC(409.85,", List.copyOf(list));
  }

  private static void addFields_409_853_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPOSITION REASON", "dispositionReason", "STRING", "0", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_853() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_409_853_0(list);
    return new FileManDD.FileSchema("409.853", "SDEC DISPOSITION REASON", "^SDEC(409.853,", List.copyOf(list));
  }

  private static void addFields_409_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLINIC", "clinic", "POINTER", "0", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SERVICE", "service", "POINTER", "0", "6", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PREFERRED DATE", "preferredDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "4", "", List.of("A:APPOINTMENT", "C:CONSULT", "R:RECALL", "V:VETERAN", "M:MOBILE", "P:PROCEDURE", "E:EWL", "W:W2VA", "RTC:RETURN TO CLINIC"), true));
    list.add(new FileManDD.FieldSpec("2.2", "MAIN SEQUENCE", "mainSequence", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "SDEC REQUEST POINTER", "sdecRequestPointer", "POINTER", "0", "7", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME of CONTACT", "dateTimeOfContact", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_86_0(list);
    return new FileManDD.FileSchema("409.86", "SDEC CONTACT", "^SDEC(409.86,", List.copyOf(list));
  }

  private static void addFields_409_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONSULT IEN", "consultIen", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PID", "pid", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_87_0(list);
    return new FileManDD.FileSchema("409.87", "SDEC CONSULT PID HISTORY", "^SDEC(409.87,", List.copyOf(list));
  }

  private static void addFields_409_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HASH TAG", "hashTag", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMMENT TEXT", "commentText", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NATIONAL NOTE?", "nationalNote", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_409_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_88_0(list);
    return new FileManDD.FileSchema("409.88", "SDEC CANCELLATION COMMENT", "^SDEC(409.88,", List.copyOf(list));
  }

  private static void addFields_409_89_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STOP CODE", "stopCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("P:PRIMARY", "M:MENTAL HEALTH", "S:SPECIAL CARE"), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_409_89() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_409_89_0(list);
    return new FileManDD.FileSchema("409.89", "SDEC STOP CODE", "^SDEC(409.89,", List.copyOf(list));
  }

  private static void addFields_409_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CREATED BY", "createdBy", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REPORT PARAMETERS", "reportParameters", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ADDITIONAL PRINT FIELDS", "additionalPrintFields", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_91_0(list);
    return new FileManDD.FileSchema("409.91", "ACRP REPORT TEMPLATE", "^SDD(409.91,", List.copyOf(list));
  }

  private static void addFields_409_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER NUMBER", "orderNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAJOR CATEGORY (INTERNAL)", "majorCategoryInternal", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAJOR CATEGORY (EXTERNAL)", "majorCategoryExternal", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MINOR CATEGORY (INTERNAL)", "minorCategoryInternal", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MINOR CATEGORY (EXTERNAL)", "minorCategoryExternal", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("D:DATE", "P:POINTER", "F:FIELD", "N:NUMBER", "T:TEXT", "C:COMPUTED", "PP:POINTER/POINTER", "S:SET OF CODES"), false));
    list.add(new FileManDD.FieldSpec("6", "TYPE WHERE", "typeWhere", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE SCREEN", "typeScreen", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CHOICE METHOD", "choiceMethod", "SET_OF_CODES", "0", "9", "", List.of("L:LIST", "R:RANGE", "LR:LIST OR RANGE"), false));
    list.add(new FileManDD.FieldSpec("9", "NUMBER OF CHOICES", "numberOfChoices", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CODE TO SET 'SDX'", "codeToSetSdx", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "OUTPUT TRANSFORM", "outputTransform", "STRING", "12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CODE TO SET 'SDIRQ'", "codeToSetSdirq", "STRING", "13", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ADDITIONAL LIMITATIONS", "additionalLimitations", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRINT FIELD LEVEL", "printFieldLevel", "SET_OF_CODES", "0", "15", "", List.of("0:EXCLUDE", "1:ENCOUNTER DETAIL ONLY", "2:ALL DETAIL TYPES"), false));
    list.add(new FileManDD.FieldSpec("15", "MULTIPLE VALUED", "multipleValued", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "ACRONYM", "acronym", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_409_92_0(list);
    return new FileManDD.FileSchema("409.92", "ACRP REPORT TEMPLATE PARAMETER", "^SD(409.92,", List.copyOf(list));
  }

  private static void addFields_409_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE/NUMBER", "errorCodeNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR CATEGORY", "errorCategory", "SET_OF_CODES", "0", "2", "", List.of("AP:APPOINTMENT", "AR:APPOINTMENT REQUEST", "PR:PROVIDER", "CR:CLINIC/RESOURCE", "PT:PATIENT", "DT:DATE/TIME", "O:OTHER"), true));
    list.add(new FileManDD.FieldSpec("1", "ERROR TEXT", "errorText", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_409_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_409_93_0(list);
    return new FileManDD.FileSchema("409.93", "SDES ERROR CODES", "^SDEC(409.93,", List.copyOf(list));
  }

  private static void addFields_409_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBSPECIALTY ID", "subspecialtyId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUBSPECIALTY NAME", "subspecialtyName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUBSPECIALTY TIER", "subspecialtyTier", "SET_OF_CODES", "0", "3", "", List.of("S:SECONDARY", "T:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT RECORD", "parentRecord", "POINTER", "0", "4", "409.94", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_409_94_0(list);
    return new FileManDD.FileSchema("409.94", "SDEC SUBSPECIALTY", "^SDEC(409.94,", List.copyOf(list));
  }

  private static void addFields_409_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCHEDULER", "scheduler", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT CONTACTS", "patientContacts", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPT REQUESTS", "apptRequests", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPT APPOINTMENTS MADE", "apptAppointmentsMade", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "APPT CLOSED", "apptClosed", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MRTC OPENED", "mrtcOpened", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MRTC CLOSED", "mrtcClosed", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EWL ENTRIES", "ewlEntries", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EWL APPOINTMENTS MADE", "ewlAppointmentsMade", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EWL CLOSED", "ewlClosed", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PtCSch ENTRIES", "ptcschEntries", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PtCSch APPOINTMENTS MADE", "ptcschAppointmentsMade", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CONSULT APPOINTMENTS MADE", "consultAppointmentsMade", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "APPOINTMENTS CANCELLED", "appointmentsCancelled", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TOTAL ACTIONS", "totalActions", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_409_97_0(list);
    return new FileManDD.FileSchema("409.97", "SD Audit Statistics", "^SDAUDIT(", List.copyOf(list));
  }

  private static void addFields_409_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HELP LINK TEXT", "helpLinkText", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CURRENT GUI VERSION", "currentGuiVersion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GUI VERSION EFFECTIVE DATE", "guiVersionEffectiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPT REQUEST COMMENT LENGTH", "apptRequestCommentLength", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MAX RECS ACCUMULATED", "maxRecsAccumulated", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VVC APP URL", "vvcAppUrl", "STRING", "2", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VVC STOP CODE", "vvcStopCode", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_409_98_0(list);
    return new FileManDD.FileSchema("409.98", "SDEC SETTINGS", "^SDEC(409.98,", List.copyOf(list));
  }

  private static void addFields_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("C:CLINIC", "M:MODULE", "W:WARD", "Z:OTHER LOCATION", "N:NON-CLINIC STOP", "F:FILE AREA", "I:IMAGING", "OR:OPERATING ROOM"), true));
    list.add(new FileManDD.FieldSpec("2.1", "TYPE EXTENSION", "typeExtension", "POINTER", "0", "22", "40.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DIVISION", "division", "POINTER", "0", "15", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MODULE", "module", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT DEVICE", "defaultDevice", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DISPOSITION ACTION", "dispositionAction", "SET_OF_CODES", "0", "10", "", List.of("0:NONE", "1:APPOINTMENT REC REQ", "2:SCHEDULING"), false));
    list.add(new FileManDD.FieldSpec("7", "VISIT LOCATION", "visitLocation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STOP CODE NUMBER", "stopCodeNumber", "POINTER", "0", "7", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "PRV. YEAR STOP CODE", "prvYearStopCode", "POINTER", "OC", "1", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERVICE", "service", "SET_OF_CODES", "0", "8", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "R:REHAB MEDICINE", "N:NEUROLOGY", "0:NONE", "D:DENTAL"), true));
    list.add(new FileManDD.FieldSpec("9.1", "IS THIS A PBSP CLINIC?", "isThisAPbspClinic", "SET_OF_CODES", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "20", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PHYSICAL LOCATION", "physicalLocation", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*OKC A", "okcA", "STRING", ".901", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*OKC B", "okcB", "STRING", ".901", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SPECIAL AMIS STOP", "specialAmisStop", "SET_OF_CODES", "0", "12", "", List.of("10:MENTAL HYGEINE", "11:DAY TREATMENT", "12:DAY HOSPITAL", "13:DRUG DEPENDANCE", "14:ALCOHOL TREATMENT", "15:EMERGENCY UNIT", "16:EMPLOYEE HEALTH"), false));
    list.add(new FileManDD.FieldSpec("15", "CATEGORY OF VISIT", "categoryOfVisit", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DEFAULT PROVIDER", "defaultProvider", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROHIBITED TERMINAL", "prohibitedTerminal", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "E-CHECKIN ALLOWED", "eCheckinAllowed", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("21", "PRE-CHECKIN ALLOWED", "preCheckinAllowed", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("23", "AGENCY", "agency", "POINTER", "0", "23", "4.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ASK FOR CHECK IN/OUT TIME", "askForCheckInOutTime", "SET_OF_CODES", "0", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("29", "*CLINIC SERVICES RESOURCE", "clinicServicesResource", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "WORKLOAD VALIDATION AT CHK OUT", "workloadValidationAtChkOut", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "CLINIC GROUP (REPORTS)", "clinicGroupReports", "POINTER", "0", "31", "409.67", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "WARD LOCATION FILE POINTER", "wardLocationFilePointer", "POINTER", "42", "1", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "OCCASION OF SERVICE CLINIC?", "occasionOfServiceClinic", "SET_OF_CODES", "OOS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.02", "OOS CALLING PACKAGE", "oosCallingPackage", "POINTER", "OOS", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PATIENT FRIENDLY NAME", "patientFriendlyName", "STRING", "PA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DIRECT PATIENT SCHEDULING?", "directPatientScheduling", "SET_OF_CODES", "PA", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("62", "DISPLAY CLIN APPT TO PATIENTS?", "displayClinApptToPatients", "SET_OF_CODES", "PA", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("63", "VETERAN SELF-CANCEL?", "veteranSelfCancel", "SET_OF_CODES", "PA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TELEPHONE", "telephone", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TELEPHONE EXTENSION", "telephoneExtension", "STRING", "99.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ASSOCIATED LOCATION TYPES", "associatedLocationTypes", "MULTIPLE", "LOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "PBSP ID", "pbspId", "STRING", "PBSP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "SECONDARY SUBSPECIALTY", "secondarySubspecialty", "MULTIPLE", "301", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "TERTIARY SUBSPECIALTY", "tertiarySubspecialty", "MULTIPLE", "302", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1900", "APPOINTMENT", "appointment", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "CANCEL DATE/TIME BEGIN", "cancelDateTimeBegin", "MULTIPLE", "SDCAN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1902", "FULL DAY CANCEL", "fullDayCancel", "MULTIPLE", "FULL DAY CANCEL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1906", "CHART CHECK", "chartCheck", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1910", "SPECIAL INSTRUCTIONS", "specialInstructions", "MULTIPLE", "SI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1912", "LENGTH OF APP'T", "lengthOfAppT", "NUMBER", "SL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1913", "VARIABLE APP'NTMENT LENGTH", "variableAppNtmentLength", "SET_OF_CODES", "SL", "2", "", List.of("V:YES, VARIABLE LENGTH"), false));
    list.add(new FileManDD.FieldSpec("1914", "HOUR CLINIC DISPLAY BEGINS", "hourClinicDisplayBegins", "NUMBER", "SL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1915", "HOLD SC SLOTS UNTIL # OF DAYS", "holdScSlotsUntilOfDays", "NUMBER", "SL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1916", "PRINCIPAL CLINIC", "principalClinic", "POINTER", "SL", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1917", "DISPLAY INCREMENTS PER HOUR", "displayIncrementsPerHour", "SET_OF_CODES", "SL", "6", "", List.of("1:60-MIN", "2:30-MIN", "4:15-MIN", "3:20-MIN", "6:10-MIN"), true));
    list.add(new FileManDD.FieldSpec("1918", "OVERBOOKS/DAY MAXIMUM", "overbooksDayMaximum", "NUMBER", "SL", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1918.5", "SCHEDULE ON HOLIDAYS?", "scheduleOnHolidays", "SET_OF_CODES", "SL", "8", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("1919", "COPIES", "copies", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920", "AVAILABILITY", "availability", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920.9", "AVAILABILITY FLAG", "availabilityFlag", "DATE_FM", "STT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921", "PATTERN", "pattern", "MULTIPLE", "ST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921.5", "SPECIAL PATTERN", "specialPattern", "MULTIPLE", "OST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1922", "SUNDAY TEMPLATE", "sundayTemplate", "MULTIPLE", "T0", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1923", "MONDAY TEMPLATE", "mondayTemplate", "MULTIPLE", "T1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1924", "TUESDAY TEMPLATE", "tuesdayTemplate", "MULTIPLE", "T2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1925", "WEDNESDAY TEMPLATE", "wednesdayTemplate", "MULTIPLE", "T3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1926", "THURSDAY TEMPLATE", "thursdayTemplate", "MULTIPLE", "T4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1927", "FRIDAY TEMPLATE", "fridayTemplate", "MULTIPLE", "T5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1928", "SATURDAY TEMPLATE", "saturdayTemplate", "MULTIPLE", "T6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2000", "REQUIRE X-RAY FILMS?", "requireXRayFilms", "SET_OF_CODES", "RAD", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2000.5", "REQUIRE ACTION PROFILES?", "requireActionProfiles", "SET_OF_CODES", "PS", "1", "", List.of("0:YES", "1:NO"), true));
    list.add(new FileManDD.FieldSpec("2001", "ALLOWABLE CONSECUTIVE NO-SHOWS", "allowableConsecutiveNoShows", "NUMBER", "SDP", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "MAX # DAYS FOR FUTURE BOOKING", "maxDaysForFutureBooking", "NUMBER", "SDP", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "START TIME FOR AUTO REBOOK", "startTimeForAutoRebook", "NUMBER", "SDP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2004", "COLLATERAL VISITS? (Y OR N)", "collateralVisitsYOrN", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2005", "MAX # DAYS FOR AUTO-REBOOK", "maxDaysForAutoRebook", "NUMBER", "SDP", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2006", "*RECORD TRACKING COMMUNICATION", "recordTrackingCommunication", "SET_OF_CODES", "R", "1", "", List.of("M:MESSAGE", "N:NOTICE"), false));
    list.add(new FileManDD.FieldSpec("2007", "*COMMUNICATION FORMAT", "communicationFormat", "STRING", "R", "2", "", List.of(), false));
  }

  private static void addFields_44_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2008", "*RECORD REQUEST DEVICE", "recordRequestDevice", "STRING", "R", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "*RT AT HOME RETREIVER", "rtAtHomeRetreiver", "POINTER", "R", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2010", "*RT NOT AT HOME RETREIVER", "rtNotAtHomeRetreiver", "POINTER", "R", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2011", "*RECORD REQUEST PRIORITY", "recordRequestPriority", "NUMBER", "DT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2012", "*RECORD APPOINTMENT STATUS", "recordAppointmentStatus", "SET_OF_CODES", "DT", "2", "", List.of("1:ASK APPOINTMENT DATE", "0:DON'T ASK APPOINTMENT DATE"), false));
    list.add(new FileManDD.FieldSpec("2500", "PROHIBIT ACCESS TO CLINIC?", "prohibitAccessToClinic", "SET_OF_CODES", "SDPROT", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2501", "PRIVILEGED USER", "privilegedUser", "MULTIPLE", "SDPRIV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2502", "NON-COUNT CLINIC? (Y OR N)", "nonCountClinicYOrN", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2502.5", "INCLUDE ON FILE ROOM LISTS?", "includeOnFileRoomLists", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2503", "CREDIT STOP CODE", "creditStopCode", "POINTER", "0", "18", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2503.1", "PRV. YEAR CREDIT STOP CODE", "prvYearCreditStopCode", "POINTER", "OC", "2", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2504", "CLINIC MEETS AT THIS FACILITY?", "clinicMeetsAtThisFacility", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2505", "INACTIVATE DATE", "inactivateDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2506", "REACTIVATE DATE", "reactivateDate", "DATE_FM", "I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2507", "DEFAULT APPOINTMENT TYPE", "defaultAppointmentType", "POINTER", "AT", "1", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2508", "NO SHOW LETTER", "noShowLetter", "POINTER", "LTR", "1", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2509", "PRE-APPOINTMENT LETTER", "preAppointmentLetter", "POINTER", "LTR", "2", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2510", "CLINIC CANCELLATION LETTER", "clinicCancellationLetter", "POINTER", "LTR", "3", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2511", "APPT. CANCELLATION LETTER", "apptCancellationLetter", "POINTER", "LTR", "4", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2600", "PROVIDER", "provider", "MULTIPLE", "PR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2700", "DIAGNOSIS", "diagnosis", "MULTIPLE", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2800", "TEAM POSITIONS", "teamPositions", "MULTIPLE", "PCMM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2801", "DEFAULT TO PC PRACTITIONER?", "defaultToPcPractitioner", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2802", "ADMINISTER INPATIENT MEDS?", "administerInpatientMeds", "SET_OF_CODES", "0", "25", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2900", "CLINIC HASH", "clinicHash", "STRING", "HASH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2901", "CLINIC HASH DATE/TIME", "clinicHashDateTime", "DATE_FM", "HASH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22900", "AUTOFINISH RX SITE", "autofinishRxSite", "POINTER", "AFRXSITE", "1", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("22901", "AUTOFINISH CLINIC PRINTER", "autofinishClinicPrinter", "POINTER", "AFRXCLINPRNT", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("648009", "EXCLUDE ON INELIGIBLE SCREEN?", "excludeOnIneligibleScreen", "SET_OF_CODES", "648009", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("999999", "ON MUMPS TALK SYSTEM?", "onMumpsTalkSystem", "SET_OF_CODES", "0", "30", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(110);
    addFields_44_0(list);
    addFields_44_1(list);
    return new FileManDD.FileSchema("44", "HOSPITAL LOCATION", "^SC(", List.copyOf(list));
  }

  private static void addFields_44_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VISTA CODE", "vistaCode", "STRING", "1", "E1,245", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_44_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_44_3_0(list);
    return new FileManDD.FileSchema("44.3", "SDAM DATA MAP", "^SDAM(44.3,", List.copyOf(list));
  }

  private static void addFields_44_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY IDENTIFIER", "entryIdentifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ARCHIVE ROUTINE VERSION", "archiveRoutineVersion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA TYPE", "dataType", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADDITIONAL IDENTIFIER", "additionalIdentifier", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_44_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_44_9_0(list);
    return new FileManDD.FileSchema("44.9", "SCHEDULING ARCHIVE", "^SD(44.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(409.68) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String date,
      String patient,
      String clinicStopCode,
      String location,
      String visitFileEntry,
      String parentEncounter,
      String checkOutProcessCompletion,
      String originatingProcessType,
      String extendedReference,
      String appointmentType,
      String medicalCenterDivision,
      String status,
      String eligibilityOfEncounter,
      String uniqueVisitNumber,
      String editedLastBy,
      String dateTimeLastEdited,
      String createdBy,
      String dateTimeCreated,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "409.68",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20"),
          FileManDD.extractPiece(rawNodes.getOrDefault("USER", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("USER", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("USER", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("USER", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, date);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (clinicStopCode != null && !clinicStopCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, clinicStopCode);
      if (location != null && !location.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, location);
      if (visitFileEntry != null && !visitFileEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, visitFileEntry);
      if (parentEncounter != null && !parentEncounter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, parentEncounter);
      if (checkOutProcessCompletion != null && !checkOutProcessCompletion.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, checkOutProcessCompletion);
      if (originatingProcessType != null && !originatingProcessType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, originatingProcessType);
      if (extendedReference != null && !extendedReference.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, extendedReference);
      if (appointmentType != null && !appointmentType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, appointmentType);
      if (medicalCenterDivision != null && !medicalCenterDivision.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, medicalCenterDivision);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, status);
      if (eligibilityOfEncounter != null && !eligibilityOfEncounter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, eligibilityOfEncounter);
      if (uniqueVisitNumber != null && !uniqueVisitNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, uniqueVisitNumber);
      if (editedLastBy != null && !editedLastBy.isEmpty()) byNode.computeIfAbsent("USER", k -> new LinkedHashMap<>()).put(1, editedLastBy);
      if (dateTimeLastEdited != null && !dateTimeLastEdited.isEmpty()) byNode.computeIfAbsent("USER", k -> new LinkedHashMap<>()).put(2, dateTimeLastEdited);
      if (createdBy != null && !createdBy.isEmpty()) byNode.computeIfAbsent("USER", k -> new LinkedHashMap<>()).put(3, createdBy);
      if (dateTimeCreated != null && !dateTimeCreated.isEmpty()) byNode.computeIfAbsent("USER", k -> new LinkedHashMap<>()).put(4, dateTimeCreated);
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
      return new State(id, "SD", 16, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("sd-16-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("sd-16-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("sd-16-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public SD16Entity(EventSourcedEntityContext context) {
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

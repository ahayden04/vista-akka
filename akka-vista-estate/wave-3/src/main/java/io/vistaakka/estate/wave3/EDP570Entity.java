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
 *   Prefix: EDP | Name: EMERGENCY DEPARTMENT | ^DIC(9.4) IEN: 570 | Wave: 3
 *   Owned FileMan Files: 20 (20 with live ^DD schemas, 206 total ^DD fields) | Primary File: #233.1 (^EDPB(233.1,)
 *   Mapped RPCs: 3 | MUMPS Routines: 81
 */
@Component(id = "vista-edp-570")
public class EDP570Entity extends EventSourcedEntity<EDP570Entity.State, EDP570Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("230:^EDP(230,", "230.1:^EDP(230.1,", "231.6:^EDPB(231.6,", "231.7:^EDPB(231.7,", "231.8:^EDPB(231.8,", "231.9:^EDPB(231.9,", "232.1:^EDPB(232.1,", "232.11:^EDPB(232.11,", "232.5:^EDPB(232.5,", "232.6:^EDPB(232.6,", "232.71:^EDPB(232.71,", "232.72:^EDPB(232.72,", "232.73:^EDPB(232.73,", "232.74:^EDPB(232.74,", "233.1:^EDPB(233.1,", "233.2:^EDPB(233.2,");
  public static final List<String> MAPPED_RPCS = List.of("EDPCTRL RPC", "EDPCBRD RPC", "EDPGLOB RPC");
  public static final String PRIMARY_FILE_NUM = "233.1";
  public static final int DD_FILES_TYPED = 20;
  public static final int DD_FIELDS_TYPED = 206;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("230", buildSchema_230());
    map.put("230.1", buildSchema_230_1());
    map.put("231.6", buildSchema_231_6());
    map.put("231.7", buildSchema_231_7());
    map.put("231.8", buildSchema_231_8());
    map.put("231.9", buildSchema_231_9());
    map.put("232.1", buildSchema_232_1());
    map.put("232.11", buildSchema_232_11());
    map.put("232.5", buildSchema_232_5());
    map.put("232.6", buildSchema_232_6());
    map.put("232.71", buildSchema_232_71());
    map.put("232.72", buildSchema_232_72());
    map.put("232.73", buildSchema_232_73());
    map.put("232.74", buildSchema_232_74());
    map.put("233.1", buildSchema_233_1());
    map.put("233.2", buildSchema_233_2());
    map.put("233.8", buildSchema_233_8());
    map.put("233.81", buildSchema_233_81());
    map.put("233.82", buildSchema_233_82());
    map.put("234", buildSchema_234());
    return Map.copyOf(map);
  }

  private static void addFields_230_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOG ENTRY TIME", "logEntryTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "AREA", "area", "POINTER", "0", "3", "231.9", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT NAME", "patientName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT SSN*", "patientSsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT ID", "patientId", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CLOSED", "closed", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".071", "CLOSED DATE/TIME", "closedDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".072", "CLOSED BY", "closedBy", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".073", "REMOVED IN ERROR", "removedInError", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".074", "RESTORED BY", "restoredBy", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".075", "RESTORED DATE/TIME", "restoredDateTime", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TIME IN", "timeIn", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TIME OUT", "timeOut", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ARRIVAL MODE", "arrivalMode", "POINTER", "0", "10", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PATIENT BRIEF ID", "patientBriefId", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "VISIT", "visit", "POINTER", "0", "12", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CREATION SOURCE", "creationSource", "SET_OF_CODES", "0", "13", "", List.of("0:EDIS", "1:SCHEDULING", "2:CPRS"), false));
    list.add(new FileManDD.FieldSpec(".14", "CLINIC", "clinic", "POINTER", "0", "14", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "COMPLAINT", "complaint", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "DISPOSITION", "disposition", "POINTER", "1", "2", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "DISPOSITION TIME", "dispositionTime", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "DIAGNOSIS TIME", "diagnosisTime", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "DELAY REASON", "delayReason", "POINTER", "1", "5", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.51", "DELAY REASON START TIME", "delayReasonStartTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.52", "DELAY REASON END TIME", "delayReasonEndTime", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPLAINT (LONG)", "complaintLong", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "STATUS", "status", "POINTER", "3", "2", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "ACUITY", "acuity", "POINTER", "3", "3", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "LOC", "loc", "POINTER", "3", "4", "231.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "MD ASSIGNED", "mdAssigned", "POINTER", "3", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.6", "NURSE ASSIGNED", "nurseAssigned", "POINTER", "3", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "RESIDENT ASSIGNED", "residentAssigned", "POINTER", "3", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.8", "COMMENT", "comment", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.9", "HELD LOC", "heldLoc", "POINTER", "3", "9", "231.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISCHARGE DIAGNOSIS", "dischargeDiagnosis", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "FREQUENCY", "frequency", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "TIMER ON", "timerOn", "SET_OF_CODES", "7", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "ORDERS", "orders", "MULTIPLE", "8", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_230() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_230_0(list);
    return new FileManDD.FileSchema("230", "ED LOG", "^EDP(230,", List.copyOf(list));
  }

  private static void addFields_230_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOG ENTRY", "logEntry", "POINTER", "0", "1", "230", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TIME", "time", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT NAME", "patientName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT SSN*", "patientSsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT ID", "patientId", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COMPLAINT", "complaint", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0701", "CLOSED", "closed", "SET_OF_CODES", "3", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".071", "CLOSED DATE/TIME", "closedDateTime", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".072", "CLOSED BY", "closedBy", "POINTER", "3", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".073", "REMOVED IN ERROR", "removedInError", "SET_OF_CODES", "3", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".074", "RESTORED BY", "restoredBy", "POINTER", "3", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".075", "RESTORED DATE/TIME", "restoredDateTime", "DATE_FM", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TIME IN", "timeIn", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TIME OUT", "timeOut", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ARRIVAL MODE", "arrivalMode", "POINTER", "0", "10", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DISPOSITION", "disposition", "POINTER", "0", "11", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DELAY", "delay", "POINTER", "0", "12", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CLINIC", "clinic", "POINTER", "0", "14", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPLAINT (LONG)", "complaintLong", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "STATUS", "status", "POINTER", "3", "2", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "ACUITY", "acuity", "POINTER", "3", "3", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "LOC", "loc", "POINTER", "3", "4", "231.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "MD ASSIGNED", "mdAssigned", "POINTER", "3", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.6", "NURSE ASSIGNED", "nurseAssigned", "POINTER", "3", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "RESIDENT ASSIGNED", "residentAssigned", "POINTER", "3", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.8", "COMMENT", "comment", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "MODIFIED FIELDS", "modifiedFields", "STRING", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_230_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_230_1_0(list);
    return new FileManDD.FileSchema("230.1", "ED LOG HISTORY", "^EDP(230.1,", List.copyOf(list));
  }

  private static void addFields_231_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA", "area", "POINTER", "0", "3", "231.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("1:PUBLIC DISPLAY", "2:SIGNED-IN"), false));
    list.add(new FileManDD.FieldSpec("1", "XML SPEC", "xmlSpec", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROOM CONSTRAINTS", "roomConstraints", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_231_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_231_6_0(list);
    return new FileManDD.FileSchema("231.6", "TRACKING BOARD", "^EDPB(231.6,", List.copyOf(list));
  }

  private static void addFields_231_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PERSON", "person", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "AREA", "area", "POINTER", "0", "3", "231.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "LOCAL ID*", "localId", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ROLE", "role", "SET_OF_CODES", "0", "6", "", List.of("P:Provider", "R:Resident", "N:Nurse"), false));
    list.add(new FileManDD.FieldSpec(".07", "INITIALS*", "initials", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "COLOR", "color", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_231_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_231_7_0(list);
    return new FileManDD.FileSchema("231.7", "TRACKING STAFF", "^EDPB(231.7,", List.copyOf(list));
  }

  private static void addFields_231_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA", "area", "POINTER", "0", "3", "231.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "SEQUENCE", "sequence", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY NAME", "displayName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DISPLAY WHEN", "displayWhen", "SET_OF_CODES", "0", "7", "", List.of("0:OCCUPIED", "1:ALWAYS", "2:NEVER"), false));
    list.add(new FileManDD.FieldSpec(".08", "DEFAULT STATUS", "defaultStatus", "POINTER", "0", "8", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "MULTIPLE ASSIGN", "multipleAssign", "SET_OF_CODES", "0", "9", "", List.of("0:Single", "1:Multiple", "2:Waiting", "3:Single Non-ED", "4:Multiple Non-ED"), false));
    list.add(new FileManDD.FieldSpec(".1", "SHARED NAME", "sharedName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BOARD", "board", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "COLOR", "color", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PRIMARY", "primary", "SET_OF_CODES", "0", "13", "", List.of("1:Primary", "2:Secondary"), false));
  }

  private static FileManDD.FileSchema buildSchema_231_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_231_8_0(list);
    return new FileManDD.FileSchema("231.8", "TRACKING ROOM-BED", "^EDPB(231.8,", List.copyOf(list));
  }

  private static void addFields_231_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DIAGNOSIS REQUIRED", "diagnosisRequired", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.11", "AMBULANCE", "ambulance", "POINTER", "1", "11", "231.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "INITIAL ROOM", "initialRoom", "POINTER", "1", "12", "231.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "CODED DIAGNOSIS", "codedDiagnosis", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.3", "DISPOSITION REQUIRED", "dispositionRequired", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.4", "DELAY REQUIRED", "delayRequired", "SET_OF_CODES", "1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.5", "DELAY MINUTES", "delayMinutes", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "FIRST SHIFT START", "firstShiftStart", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "SHIFT DURATION", "shiftDuration", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "PROMPT RESIDENTS", "promptResidents", "SET_OF_CODES", "1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.9", "PROMPT CLINICS", "promptClinics", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "WAITING TEXT ONE", "waitingTextOne", "STRING", "232", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COLOR SPEC", "colorSpec", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISPLAY BOARD CONFIG", "displayBoardConfig", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WAITING TEXT TWO", "waitingTextTwo", "STRING", "233", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WAITING TEXT UPDATES", "waitingTextUpdates", "STRING", "234", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230.1", "TRACKING UPDATED", "trackingUpdated", "STRING", "230", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231.1", "CHOICES UPDATED", "choicesUpdated", "STRING", "231", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_231_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_231_9_0(list);
    return new FileManDD.FileSchema("231.9", "TRACKING AREA", "^EDPB(231.9,", List.copyOf(list));
  }

  private static void addFields_232_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:true", "0:false"), false));
    list.add(new FileManDD.FieldSpec(".03", "EDITABLE", "editable", "SET_OF_CODES", "0", "3", "", List.of("1:true", "0:false"), false));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY ELEMENTS", "displayElements", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROLES", "roles", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_232_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_232_1_0(list);
    return new FileManDD.FileSchema("232.1", "EDP REPORT TEMPLATE", "^EDPB(232.1,", List.copyOf(list));
  }

  private static void addFields_232_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE #", "file", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FIELD #", "field", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "HISTORY FIELD #", "historyField", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "HEADER", "header", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FORMAT LOGIC", "formatLogic", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXECUTABLE LOOKUP", "executableLookup", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_232_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_232_11_0(list);
    return new FileManDD.FileSchema("232.11", "EDP REPORT ELEMENTS", "^EDPB(232.11,", List.copyOf(list));
  }

  private static void addFields_232_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROLE", "role", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "XML ABBREVIATION", "xmlAbbreviation", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT WORKSHEET", "defaultWorksheet", "POINTER", "0", "4", "232.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DEFAULT BOARD", "defaultBoard", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW ACUITY EDIT", "allowAcuityEdit", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "XML STAFF NAME", "xmlStaffName", "STRING", "0", "7", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_232_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_232_5_0(list);
    return new FileManDD.FileSchema("232.5", "CPE ROLE", "^EDPB(232.5,", List.copyOf(list));
  }

  private static void addFields_232_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "AREA", "area", "POINTER", "0", "3", "231.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("V:Visit", "A:Assess", "P:Plan", "E:Edit Closed"), false));
    list.add(new FileManDD.FieldSpec(".05", "ROLE", "role", "POINTER", "0", "5", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISABLED", "disabled", "SET_OF_CODES", "0", "6", "", List.of("0:False", "1:True"), false));
    list.add(new FileManDD.FieldSpec(".07", "EDITABLE", "editable", "SET_OF_CODES", "0", "7", "", List.of("1:true", "0:false"), false));
    list.add(new FileManDD.FieldSpec("1", "SPEC", "spec", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SECTIONS", "sections", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ROLES", "roles", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_232_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_232_6_0(list);
    return new FileManDD.FileSchema("232.6", "EDP WORKSHEET SPECIFICATION", "^EDPB(232.6,", List.copyOf(list));
  }

  private static void addFields_232_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE", "packageVal", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY PLUGIN", "summaryPlugin", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT DISPLAY NAME", "defaultDisplayName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TASK TYPE", "taskType", "SET_OF_CODES", "0", "5", "", List.of("0:None", "1:Checkbox", "2:Timed"), false));
    list.add(new FileManDD.FieldSpec(".06", "INITIALLY OPEN", "initiallyOpen", "SET_OF_CODES", "0", "6", "", List.of("0:False", "1:True"), false));
    list.add(new FileManDD.FieldSpec("1", "COMPONENTS", "components", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROLES", "roles", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_232_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_232_71_0(list);
    return new FileManDD.FileSchema("232.71", "EDP WORKSHEET SECTION", "^EDPB(232.71,", List.copyOf(list));
  }

  private static void addFields_232_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LABEL", "label", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATA PROVIDER", "dataProvider", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("R:REFERENCE", "V:VISIT"), false));
    list.add(new FileManDD.FieldSpec(".05", "MONIKER", "moniker", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "WIDGET NAME", "widgetName", "POINTER", "0", "6", "232.73", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PACKAGE LINK", "packageLink", "POINTER", "0", "7", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "VALUE", "value", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUMMARY LABEL", "summaryLabel", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SUMMARY ORDER", "summaryOrder", "NUMBER", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "AVAILABLE", "available", "SET_OF_CODES", "10", "4", "", List.of("1:true", "0:false"), false));
    list.add(new FileManDD.FieldSpec(".12", "VISIBILITY TRIGGER", "visibilityTrigger", "STRING", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ASSOCIATED FILE", "associatedFile", "POINTER", "1", "1", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "ASSOCIATED FIELD", "associatedField", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "LOAD EVENT", "loadEvent", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "LOAD API", "loadApi", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "SAVE API", "saveApi", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ALTERNATE LOAD LOGIC", "alternateLoadLogic", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "PREVIEW TAG", "previewTag", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "PREVIEW ROUTINE", "previewRoutine", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ALTERNATE SAVE LOGIC", "alternateSaveLogic", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PARAMETERS", "parameters", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEFAULT VALUE", "defaultValue", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRED COMPONENTS", "requiredComponents", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ROLES", "roles", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VALIDATOR", "validator", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_232_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_232_72_0(list);
    return new FileManDD.FileSchema("232.72", "EDP WORKSHEET COMPONENT", "^EDPB(232.72,", List.copyOf(list));
  }

  private static void addFields_232_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_232_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_232_73_0(list);
    return new FileManDD.FileSchema("232.73", "EDP WORKSHEET COMPONENT TYPE", "^EDPB(232.73,", List.copyOf(list));
  }

  private static void addFields_232_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_232_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_232_74_0(list);
    return new FileManDD.FileSchema("232.74", "EDP COMPONENT VALIDATORS", "^EDPB(232.74,", List.copyOf(list));
  }

  private static void addFields_233_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NATIONAL CODE", "nationalCode", "POINTER", "0", "4", "233.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FLAGS", "flags", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_233_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_233_1_0(list);
    return new FileManDD.FileSchema("233.1", "TRACKING CODE", "^EDPB(233.1,", List.copyOf(list));
  }

  private static void addFields_233_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODES", "codes", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_233_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_233_2_0(list);
    return new FileManDD.FileSchema("233.2", "TRACKING CODE SET", "^EDPB(233.2,", List.copyOf(list));
  }

  private static void addFields_233_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PARENT CODE", "parentCode", "POINTER", "0", "3", "233.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_233_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_233_8_0(list);
    return new FileManDD.FileSchema("233.8", "NHAMCS REASON FOR VISIT", "^EDPB(233.8,", List.copyOf(list));
  }

  private static void addFields_233_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NHAMCS CODE", "nhamcsCode", "POINTER", "0", "2", "233.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_233_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_233_81_0(list);
    return new FileManDD.FileSchema("233.81", "NHAMCS REASON FOR VISIT DISPLAY", "^EDPB(233.81,", List.copyOf(list));
  }

  private static void addFields_233_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NHAMCS CODE", "nhamcsCode", "POINTER", "0", "2", "233.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ATTRIBUTE", "attribute", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ASSOCIATED SYMPTOM", "associatedSymptom", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_233_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_233_82_0(list);
    return new FileManDD.FileSchema("233.82", "ED COMPLAINT", "^EDPB(233.82,", List.copyOf(list));
  }

  private static void addFields_234_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TITLE", "title", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TREATMENT", "treatment", "POINTER", "0", "4", "101.43", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAB TEST", "labTest", "POINTER", "0", "5", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VITAL SIGN", "vitalSign", "SET_OF_CODES", "0", "6", "", List.of("BP:BLOOD PRESSURE"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_234() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_234_0(list);
    return new FileManDD.FileSchema("234", "CLINICAL EVENTS", "^EDP(234,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(233.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String displayName,
      String abbreviation,
      String nationalCode,
      String flags,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "233.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (displayName != null && !displayName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, displayName);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, abbreviation);
      if (nationalCode != null && !nationalCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, nationalCode);
      if (flags != null && !flags.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, flags);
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
      return new State(id, "EDP", 570, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("edp-570-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("edp-570-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("edp-570-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EDP570Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: %Z | Name: UTILITIES | ^DIC(9.4) IEN: 17 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 135 total ^DD fields) | Primary File: #14.4 (^%ZTSK()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-z-17")
public class Z17Entity extends EventSourcedEntity<Z17Entity.State, Z17Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("14.4:^%ZTSK(", "14.71:^%ZIS(14.71,", "14.72:^%ZIS(14.72,", "14.8:^%ZISL(14.8,", "3.077:^%ZTER(3.077,", "3.23:^%ZIS(3.23,", "3.52:^%ZIS(3.52,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "14.4";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 135;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("14.4", buildSchema_14_4());
    map.put("14.71", buildSchema_14_71());
    map.put("14.72", buildSchema_14_72());
    map.put("14.8", buildSchema_14_8());
    map.put("3.077", buildSchema_3_077());
    map.put("3.23", buildSchema_3_23());
    map.put("3.52", buildSchema_3_52());
    return Map.copyOf(map);
  }

  private static void addFields_14_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "Entry Point", "entryPoint", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "Routine Name", "routineName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "User", "user", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "Requested UCI", "requestedUci", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Creation Time ($H)", "creationTimeH", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "Scheduled Run Time ($H)", "scheduledRunTimeH", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "Type of Task", "typeOfTask", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "Option Number", "optionNumber", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "Option Name", "optionName", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Creator Name", "creatorName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Creation UCI", "creationUci", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "Creation Volume Set", "creationVolumeSet", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RESERVED", "reserved", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "Requested Volume Set", "requestedVolumeSet", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "Priority", "priority", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "Original Create date ($H)", "originalCreateDateH", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "Original Destination UCI", "originalDestinationUci", "STRING", ".01", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "Original Destination Volume", "originalDestinationVolume", "STRING", ".01", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "Current Destination UCI", "currentDestinationUci", "STRING", ".02", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "Current Destination Volume Set", "currentDestinationVolumeSet", "STRING", ".02", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "Hop Count", "hopCount", "NUMBER", ".02", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "Task Description", "taskDescription", "STRING", ".03", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "Schedule Time Seconds", "scheduleTimeSeconds", "NUMBER", ".04", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "Status Code", "statusCode", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "Last Update $H", "lastUpdateH", "STRING", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "Status Notes", "statusNotes", "STRING", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "Job", "job", "NUMBER", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.1", "Stop Flag", "stopFlag", "STRING", ".1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.8", "Remember Untill", "rememberUntill", "STRING", ".1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "Message to User", "messageToUser", "STRING", ".11", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "Error Count", "errorCount", "NUMBER", ".12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "Error $H", "errorH", "STRING", ".12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "Error Message", "errorMessage", "STRING", ".12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "Device IOP value", "deviceIopValue", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "$IO value", "ioValue", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "Device Type", "deviceType", "STRING", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "Device Sub-Type", "deviceSubType", "STRING", ".2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "Device %IS modifier", "deviceIsModifier", "STRING", ".2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "Host File Address", "hostFileAddress", "STRING", ".2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "Sync Flag", "syncFlag", "STRING", ".2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "IO Reschedule Count", "ioRescheduleCount", "NUMBER", ".2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "Device file entry", "deviceFileEntry", "POINTER", ".21", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "Device parameters", "deviceParameters", "STRING", ".25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "Hunt Group Name", "huntGroupName", "STRING", ".26", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ROUTINE", "routine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "Creation DT", "creationDt", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "Scheduled Run DT", "scheduledRunDt", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "Status DT", "statusDt", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_14_4_0(list);
    return new FileManDD.FileSchema("14.4", "TASKS", "^%ZTSK(", List.copyOf(list));
  }

  private static void addFields_14_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BOX-VOLUME PAIR", "boxVolumePair", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Task Count 0", "taskCount0", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Task Count 1", "taskCount1", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Task Count 2", "taskCount2", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "Task Count 3", "taskCount3", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "Task Count 4", "taskCount4", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "Task Count 5", "taskCount5", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "Task Count 6", "taskCount6", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Task Count 7", "taskCount7", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Task Count 8", "taskCount8", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "Task Count 9", "taskCount9", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "Task Count 10", "taskCount10", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "Task Count 11", "taskCount11", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "Task Count 12", "taskCount12", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "Task Count 13", "taskCount13", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "Task Count 14", "taskCount14", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "Task Count 15", "taskCount15", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "Task Count 16", "taskCount16", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Task Count 17", "taskCount17", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "Task Count 18", "taskCount18", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "Task Count 19", "taskCount19", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "Task Count 20", "taskCount20", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "Task Count 21", "taskCount21", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "Task Count 22", "taskCount22", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "Task Count 23", "taskCount23", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "Daily Total", "dailyTotal", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_14_71_0(list);
    return new FileManDD.FileSchema("14.71", "TASKMAN MONITOR", "^%ZIS(14.71,", List.copyOf(list));
  }

  private static void addFields_14_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TASKMAN CURRENT", "taskmanCurrent", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("3", "TASKMAN COUNT", "taskmanCount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TASKMAN BALANCE", "taskmanBalance", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BALANCE WEIGHT", "balanceWeight", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SCHEDULE COUNT", "scheduleCount", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SCH LATE BY", "schLateBy", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SCH LATE CNT", "schLateCnt", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "IO DEVICE CNT", "ioDeviceCnt", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IO TASK COUNT", "ioTaskCount", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "IO LATE", "ioLate", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "JOBQ", "jobq", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "JOBQ LATE", "jobqLate", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SUBMANAGER COUNT", "submanagerCount", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RUNNING TASKS", "runningTasks", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TOTAL JOBS", "totalJobs", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MANAGERS", "managers", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "SUBMANAGERS", "submanagers", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_14_72_0(list);
    return new FileManDD.FileSchema("14.72", "TASKMAN SNAPSHOT", "^%ZIS(14.72,", List.copyOf(list));
  }

  private static void addFields_14_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_14_8_0(list);
    return new FileManDD.FileSchema("14.8", "TASK SYNC FLAG", "^%ZISL(14.8,", List.copyOf(list));
  }

  private static void addFields_3_077_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR TEXT", "errorText", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST DATE/TIME", "firstDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MOST RECENT DATE/TIME", "mostRecentDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ROUTINE NAME", "routineName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "APPLICATION", "application", "POINTER", "0", "5", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FREQUENCY", "frequency", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FREQUENCY DISTRIBUTION", "frequencyDistribution", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST GLOBAL", "lastGlobal", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STACK LIST", "stackList", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "UPLOADED DATE/TIME", "uploadedDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ERROR EVENTS", "errorEvents", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LINE OF CODE", "lineOfCode", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DISCUSSION", "discussion", "WORD_PROCESSING", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SUPPORT PERSONNEL", "supportPersonnel", "MULTIPLE", "31", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_077() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_3_077_0(list);
    return new FileManDD.FileSchema("3.077", "ERROR TRAP SUMMARY", "^%ZTER(3.077,", List.copyOf(list));
  }

  private static void addFields_3_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DEVICE", "device", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBTYPE", "subtype", "POINTER", "0", "4", "3.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_3_23_0(list);
    return new FileManDD.FileSchema("3.23", "LINE/PORT ADDRESS", "^%ZIS(3.23,", List.copyOf(list));
  }

  private static void addFields_3_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DEVICE", "device", "POINTER", "0", "1", "3.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DT/TM HOST FILE CREATED", "dtTmHostFileCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DT/TM PASSED TO PRINT SERVER", "dtTmPassedToPrintServer", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "OWNER", "owner", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "OS PRINT QUEUE", "osPrintQueue", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "HOST FILE", "hostFile", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("O:FILE OPENED", "OE:ERROR OPENING FILE", "AE:APPLICATION ERROR BEFORE CLOSING FILE", "Q:PRINT JOB QUEUED", "QE:ERROR SUBMITTING JOB TO QUEUE", "P:FILE PRINTED, DELETED", "D:FILE DELETED, NOT PRINTED"), true));
    list.add(new FileManDD.FieldSpec(".08", "OS JOB ID", "osJobId", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HFS DIRECTORY", "hfsDirectory", "SET_OF_CODES", "0", "9", "", List.of("1:PRIMARY", "2:SECONDARY"), false));
    list.add(new FileManDD.FieldSpec("1", "OLD DEVICE NAME", "oldDeviceName", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HOST SYSTEM?", "hostSystem", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("2.1", "MULTIPLE %ZIS GLOBALS?", "multipleZisGlobals", "SET_OF_CODES", "2", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2.2", "AUTO CHANGE NAMES?", "autoChangeNames", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2.3", "AUTO CHANGE DOTS?", "autoChangeDots", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2.4", "CONVERSION COMPLETED?", "conversionCompleted", "SET_OF_CODES", "2", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "DEVICE CONVERSION ORDER", "deviceConversionOrder", "NUMBER", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "LAST COMPLETED STAGE", "lastCompletedStage", "SET_OF_CODES", "2", "3", "", List.of("1:ONE", "2:TWO", "3:THREE", "4:FOUR", "5:FIVE", "6:SIX"), false));
    list.add(new FileManDD.FieldSpec("5", "LAST INTERNAL # COMPLETED", "lastInternalCompleted", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IN PROCESS", "inProcess", "SET_OF_CODES", "2", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "STAGE IN PROCESS", "stageInProcess", "SET_OF_CODES", "2", "6", "", List.of("1:ONE", "2:TWO", "3:THREE", "4:FOUR", "5:FIVE", "6:SIX"), false));
    list.add(new FileManDD.FieldSpec("8", "INTERNAL # IN PROCESS", "internalInProcess", "NUMBER", "2", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_3_52_0(list);
    return new FileManDD.FileSchema("3.52", "PRINT QUEUE JOB", "^%ZIS(3.52,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(14.4) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String entryPoint,
      String routineName,
      String user,
      String requestedUci,
      String creationTimeH,
      String scheduledRunTimeH,
      String typeOfTask,
      Double optionNumber,
      String optionName,
      String creatorName,
      String creationUci,
      String creationVolumeSet,
      String reserved,
      String requestedVolumeSet,
      Double priority,
      String originalCreateDateH,
      Double number,
      String originalDestinationUci,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "14.4",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault(".01", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (entryPoint != null && !entryPoint.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, entryPoint);
      if (routineName != null && !routineName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, routineName);
      if (user != null && !user.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, user);
      if (requestedUci != null && !requestedUci.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, requestedUci);
      if (creationTimeH != null && !creationTimeH.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, creationTimeH);
      if (scheduledRunTimeH != null && !scheduledRunTimeH.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, scheduledRunTimeH);
      if (typeOfTask != null && !typeOfTask.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, typeOfTask);
      if (optionNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(optionNumber));
      if (optionName != null && !optionName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, optionName);
      if (creatorName != null && !creatorName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, creatorName);
      if (creationUci != null && !creationUci.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, creationUci);
      if (creationVolumeSet != null && !creationVolumeSet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, creationVolumeSet);
      if (reserved != null && !reserved.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, reserved);
      if (requestedVolumeSet != null && !requestedVolumeSet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, requestedVolumeSet);
      if (priority != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(priority));
      if (originalCreateDateH != null && !originalCreateDateH.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, originalCreateDateH);
      if (originalDestinationUci != null && !originalDestinationUci.isEmpty()) byNode.computeIfAbsent(".01", k -> new LinkedHashMap<>()).put(1, originalDestinationUci);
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
      return new State(id, "%Z", 17, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("z-17-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("z-17-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("z-17-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public Z17Entity(EventSourcedEntityContext context) {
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

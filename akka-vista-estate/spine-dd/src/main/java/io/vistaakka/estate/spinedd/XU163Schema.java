package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XU | Name: KERNEL | ^DIC(9.4) IEN: 163 | Tier: retire
 *   Owned FileMan Files: 49 (49 with live ^DD schemas, 1041 total ^DD fields)
 */
public final class XU163Schema {
  private XU163Schema() {}

  public static final String PRIMARY_FILE_NUM = "9.8";
  public static final int DD_FILES_TYPED = 49;
  public static final int DD_FIELDS_TYPED = 1041;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("105", buildSchema_105());
    map.put("106", buildSchema_106());
    map.put("107", buildSchema_107());
    map.put("107.1", buildSchema_107_1());
    map.put("107.2", buildSchema_107_2());
    map.put("107.3", buildSchema_107_3());
    map.put("108", buildSchema_108());
    map.put("14.5", buildSchema_14_5());
    map.put("14.6", buildSchema_14_6());
    map.put("14.7", buildSchema_14_7());
    map.put("15", buildSchema_15());
    map.put("15.1", buildSchema_15_1());
    map.put("19", buildSchema_19());
    map.put("19.081", buildSchema_19_081());
    map.put("19.1", buildSchema_19_1());
    map.put("200", buildSchema_200());
    map.put("3.05", buildSchema_3_05());
    map.put("3.07", buildSchema_3_07());
    map.put("3.075", buildSchema_3_075());
    map.put("3.076", buildSchema_3_076());
    map.put("3.081", buildSchema_3_081());
    map.put("3.083", buildSchema_3_083());
    map.put("3.084", buildSchema_3_084());
    map.put("3.1", buildSchema_3_1());
    map.put("3.2", buildSchema_3_2());
    map.put("3.22", buildSchema_3_22());
    map.put("3.5", buildSchema_3_5());
    map.put("3.51", buildSchema_3_51());
    map.put("3.519", buildSchema_3_519());
    map.put("3.54", buildSchema_3_54());
    map.put("4", buildSchema_4());
    map.put("4.1", buildSchema_4_1());
    map.put("4.11", buildSchema_4_11());
    map.put("4.3", buildSchema_4_3());
    map.put("40.5", buildSchema_40_5());
    map.put("6.666", buildSchema_6_666());
    map.put("8932.1", buildSchema_8932_1());
    map.put("8932.2", buildSchema_8932_2());
    map.put("8980", buildSchema_8980());
    map.put("8980.2", buildSchema_8980_2());
    map.put("8980.22", buildSchema_8980_22());
    map.put("8991", buildSchema_8991());
    map.put("8991.19", buildSchema_8991_19());
    map.put("8991.2", buildSchema_8991_2());
    map.put("9.2", buildSchema_9_2());
    map.put("9.4", buildSchema_9_4());
    map.put("9.8", buildSchema_9_8());
    map.put("9.9", buildSchema_9_9());
    map.put("9.95", buildSchema_9_95());
    return Map.copyOf(map);
  }

  private static void addFields_105_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Configuration", "configuration", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Command", "command", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Welcome Message text", "welcomeMessageText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Fixed class or Message number", "fixedClassOrMessageNumber", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_105() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_105_0(list);
    return new FileManDD.FileSchema("105", "MICOM LOADER", "^%ZIS(\"Z\",105,", List.copyOf(list));
  }

  private static void addFields_106_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Device", "device", "POINTER", "0", "1", "3.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Micom port or shelf/channel", "micomPortOrShelfChannel", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "Micom line or shelf/channel", "micomLineOrShelfChannel", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Enable Auto Disconnect", "enableAutoDisconnect", "SET_OF_CODES", "0", "3", "", List.of("1:Enable", "0:Disable"), true));
  }

  private static FileManDD.FileSchema buildSchema_106() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_106_0(list);
    return new FileManDD.FileSchema("106", "MICOM CONTENTION DEVICES", "^%ZIS(\"Z\",106,", List.copyOf(list));
  }

  private static void addFields_107_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Entry Number", "entryNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Type", "type", "POINTER", "0", "2", "107.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Initiating line or port", "initiatingLineOrPort", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Destination line or port", "destinationLineOrPort", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Class", "classVal", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Day of Year", "dayOfYear", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "Time", "time", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_107() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_107_0(list);
    return new FileManDD.FileSchema("107", "MICOM STATISTICS", "^%ZISL(107,", List.copyOf(list));
  }

  private static void addFields_107_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Type Abbreviation", "typeAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Action Description", "actionDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_107_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_107_1_0(list);
    return new FileManDD.FileSchema("107.1", "MICOM ACTION TYPES", "^%ZISL(107.1,", List.copyOf(list));
  }

  private static void addFields_107_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Line Number (Lxxxx)", "lineNumberLxxxx", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Location", "location", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Log Period", "logPeriod", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_107_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_107_2_0(list);
    return new FileManDD.FileSchema("107.2", "MICOM LINE ASSIGNMENTS", "^%ZISL(107.2,", List.copyOf(list));
  }

  private static void addFields_107_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Micom port or shelf/channel", "micomPortOrShelfChannel", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Device", "device", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "System", "system", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "In Use", "inUse", "SET_OF_CODES", "0", "4", "", List.of("1:Yes", "0:No"), false));
  }

  private static FileManDD.FileSchema buildSchema_107_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_107_3_0(list);
    return new FileManDD.FileSchema("107.3", "MICOM PORT ASSIGNMENTS", "^%ZISL(107.3,", List.copyOf(list));
  }

  private static void addFields_108_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPU Volume Set", "cpuVolumeSet", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Default Device to Command Port", "defaultDeviceToCommandPort", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Default Device to Stats Port", "defaultDeviceToStatsPort", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Print Action Definitions", "printActionDefinitions", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3.1", "Print Line Assignments", "printLineAssignments", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3.2", "Cumulative Statistics Stored", "cumulativeStatisticsStored", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3.3", "Print Daily Statistics", "printDailyStatistics", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3.4", "Print Time vs Activity", "printTimeVsActivity", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "System Startup Configuration", "systemStartupConfiguration", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "Load Configurations at Startup", "loadConfigurationsAtStartup", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_108() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_108_0(list);
    return new FileManDD.FileSchema("108", "MICOM SITE PARAMETERS", "^%ZIS(\"Z\",108,", List.copyOf(list));
  }

  private static void addFields_14_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VOLUME SET", "volumeSet", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "TYPE", "type", "SET_OF_CODES", "0", "10", "", List.of("G:GENERAL PURPOSE VOLUME SET", "P:PRINT SERVER", "C:COMPUTE SERVER", "O:OTHER NON-TASKMAN VOLUME SET"), true));
    list.add(new FileManDD.FieldSpec("1", "INHIBIT LOGONS?", "inhibitLogons", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO", "S:SYSTEM SHUTDOWN"), false));
    list.add(new FileManDD.FieldSpec("2", "LINK ACCESS?", "linkAccess", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "OUT OF SERVICE?", "outOfService", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "REQUIRED VOLUME SET?", "requiredVolumeSet", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "TASKMAN FILES UCI", "taskmanFilesUci", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TASKMAN FILES VOLUME SET", "taskmanFilesVolumeSet", "POINTER", "0", "7", "14.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REPLACEMENT VOLUME SET", "replacementVolumeSet", "POINTER", "0", "8", "14.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DAYS TO KEEP OLD TASKS", "daysToKeepOldTasks", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SIGNON/PRODUCTION VOLUME SET", "signonProductionVolumeSet", "SET_OF_CODES", "0", "11", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("10", "RE-QUEUES BEFORE UN-SCHEDULE", "reQueuesBeforeUnSchedule", "NUMBER", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_14_5_0(list);
    return new FileManDD.FileSchema("14.5", "VOLUME SET", "^%ZIS(14.5,", List.copyOf(list));
  }

  private static void addFields_14_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FROM UCI", "fromUci", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FROM VOLUME SET", "fromVolumeSet", "POINTER", "0", "5", "14.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "FROM VOLUME SET (FREE TEXT)", "fromVolumeSetFreeText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TO VOLUME SET", "toVolumeSet", "POINTER", "0", "6", "14.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "TO VOLUME SET (FREE TEXT)", "toVolumeSetFreeText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TO UCI", "toUci", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_14_6_0(list);
    return new FileManDD.FileSchema("14.6", "UCI ASSOCIATION", "^%ZIS(14.6,", List.copyOf(list));
  }

  private static void addFields_14_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BOX-VOLUME PAIR", "boxVolumePair", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RESERVED", "reserved", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "LOG TASKS?", "logTasks", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT TASK PRIORITY", "defaultTaskPriority", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TASK PARTITION SIZE", "taskPartitionSize", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SUBMANAGER RETENTION TIME", "submanagerRetentionTime", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TASKMAN JOB LIMIT", "taskmanJobLimit", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TASKMAN HANG BETWEEN NEW JOBS", "taskmanHangBetweenNewJobs", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MODE OF TASKMAN", "modeOfTaskman", "SET_OF_CODES", "0", "9", "", List.of("G:GENERAL PROCESSOR", "P:PRINT SERVER", "C:COMPUTE SERVER", "O:OTHER NON-TASKMAN"), true));
    list.add(new FileManDD.FieldSpec("9", "VAX ENVIROMENT FOR DCL", "vaxEnviromentForDcl", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OUT OF SERVICE", "outOfService", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("11", "MIN SUBMANAGER CNT", "minSubmanagerCnt", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TM MASTER", "tmMaster", "POINTER", "0", "13", "14.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "Balance Interval", "balanceInterval", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LOAD BALANCE ROUTINE", "loadBalanceRoutine", "STRING", "2", "E1,75", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "Auto Delete Tasks", "autoDeleteTasks", "SET_OF_CODES", "3", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("32", "Manager Startup Delay", "managerStartupDelay", "NUMBER", "3", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_14_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_14_7_0(list);
    return new FileManDD.FileSchema("14.7", "TASKMAN SITE PARAMETERS", "^%ZIS(14.7,", List.copyOf(list));
  }

  private static void addFields_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD1", "record1", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RECORD2", "record2", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("P:POTENTIAL DUPLICATE, UNVERIFIED", "N:VERIFIED, NOT A DUPLICATE", "V:VERIFIED DUPLICATE", "X:VERIFICATION IN PROCESS", "R:REQUIRES RESOLUTION"), true));
    list.add(new FileManDD.FieldSpec(".04", "MERGE DIRECTION", "mergeDirection", "SET_OF_CODES", "0", "4", "", List.of("1:RECORD1 to RECORD2", "2:RECORD2 to RECORD1"), true));
    list.add(new FileManDD.FieldSpec(".05", "MERGE STATUS", "mergeStatus", "SET_OF_CODES", "0", "5", "", List.of("0:NOT READY", "1:READY", "2:MERGED", "3:IN PROGRESS"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE FOUND", "dateFound", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "DATE VERIFIED", "dateVerified", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE RESOLVED", "dateResolved", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "WHO CREATED", "whoCreated", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "VERIF STARTED DATE", "verifStartedDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "WHO VERIFIED", "whoVerified", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "WHO CHANGED", "whoChanged", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "APPROVED FOR BACK UP", "approvedForBackUp", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "BACKUP INDICATED BY", "backupIndicatedBy", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DC TOTAL POSSIBLE SCORE", "dcTotalPossibleScore", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DC VERIFIED DUPE THRESHOLD %", "dcVerifiedDupeThreshold", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DC POTENTIAL DUPE THRESHOLD %", "dcPotentialDupeThreshold", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DC DUPE MATCH SCORE", "dcDupeMatchScore", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "DC DUPE MATCH PERCENTILE", "dcDupeMatchPercentile", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "MERGE PROCESS", "mergeProcess", "POINTER", "0", "20", "15.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REMARKS", "remarks", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "IDENTIFYING SERVICE", "identifyingService", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OVERWRITE IN FILE", "overwriteInFile", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1101", "MERGE PACKAGES", "mergePackages", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1300", "CHECK POINTS", "checkPoints", "MULTIPLE", "CP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2101", "DUPLICATE TESTS/SCORES", "duplicateTestsScores", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99991", "LOOKUP1", "lookup1", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99992", "LOOKUP2", "lookup2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99993", "LOOKUP3", "lookup3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999999901", "MFI CONTROLLED", "mfiControlled", "SET_OF_CODES", "9999999", "1", "", List.of("1:MERGE", "2:INSTALL"), false));
    list.add(new FileManDD.FieldSpec("999999902", "MFI RESOLVED", "mfiResolved", "SET_OF_CODES", "9999999", "2", "", List.of("0:UNRESOLVED", "1:RESOLVED"), false));
    list.add(new FileManDD.FieldSpec("999999903", "MFI PATIENT", "mfiPatient", "POINTER", "9999999", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("999999904", "MFI FROM SITE", "mfiFromSite", "STRING", "9999999", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_15_0(list);
    return new FileManDD.FileSchema("15", "DUPLICATE RECORD", "^VA(15,", List.copyOf(list));
  }

  private static void addFields_15_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE TO BE CHECKED", "fileToBeChecked", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DUPLICATE SEARCH STATUS", "duplicateSearchStatus", "SET_OF_CODES", "0", "2", "", List.of("c:COMPLETED", "h:HALTED", "r:RUNNING", "e:ERROR(STOP)"), true));
    list.add(new FileManDD.FieldSpec(".03", "SEARCH BEGINNING DATE", "searchBeginningDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SEARCH COMPLETION DATE", "searchCompletionDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TYPE OF SEARCH", "typeOfSearch", "SET_OF_CODES", "0", "5", "", List.of("b:BASIC", "n:NEW"), false));
    list.add(new FileManDD.FieldSpec(".06", "CROSS-REF FOR NEW SEARCH", "crossRefForNewSearch", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF RECORDS PROCESSED", "numberOfRecordsProcessed", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST RECORD PROCESSED", "lastRecordProcessed", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CANDIDATE COLLECTION ROUTINE", "candidateCollectionRoutine", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "SECONDS SEARCHED", "secondsSearched", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DUPLICATE MANAGER MAIL GROUP", "duplicateManagerMailGroup", "POINTER", "0", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "NUMBER SELECTED", "numberSelected", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DAYS BEFORE FINAL VERIFY", "daysBeforeFinalVerify", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DAYS BETWEEN VERIFY AND MERGE", "daysBetweenVerifyAndMerge", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "POTENTIAL DUPLICATE THRESHOLD%", "potentialDuplicateThreshold", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "VERIFIED DUPLICATE MAIL GROUP", "verifiedDuplicateMailGroup", "POINTER", "0", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "VERIFIED DUPLICATE MSG ROUTINE", "verifiedDuplicateMsgRoutine", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "VERIFIED DUPLICATE THRESHOLD%", "verifiedDuplicateThreshold", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "MERGE STYLE", "mergeStyle", "SET_OF_CODES", "0", "25", "", List.of("0:INTERACTIVE", "1:NON-INTERACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".26", "DELETE FROM ENTRY", "deleteFromEntry", "SET_OF_CODES", "0", "26", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".27", "PRE-MERGE ROUTINE", "preMergeRoutine", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "POST-MERGE ROUTINE", "postMergeRoutine", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "MERGE MAIL GROUP", "mergeMailGroup", "POINTER", "0", "29", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "MERGE MSG ROUTINE", "mergeMsgRoutine", "STRING", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "AUTO MERGE STATUS", "autoMergeStatus", "SET_OF_CODES", "0", "32", "", List.of("0:RUN", "1:STOP"), false));
    list.add(new FileManDD.FieldSpec(".33", "MERGE DIRECTION INP TRANSFORM", "mergeDirectionInpTransform", "STRING", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "NUMBER OF THREADS", "numberOfThreads", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "THREAD FILES", "threadFiles", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "SECONDS TO WAIT FOR STOP CHECK", "secondsToWaitForStopCheck", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ANCILLARY SERVICE", "ancillaryService", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "LAST TIME NOTED", "lastTimeNoted", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "SUPPRESS NEW DUP EMAIL", "suppressNewDupEmail", "SET_OF_CODES", "99", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("1100", "DUPLICATE TESTS", "duplicateTests", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "DINUM FILES FOR MERGE", "dinumFilesForMerge", "MULTIPLE", "12", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_15_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_15_1_0(list);
    return new FileManDD.FileSchema("15.1", "DUPLICATE RESOLUTION", "^VA(15.1,", List.copyOf(list));
  }

  private static void addFields_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "X ACTION PRESENT", "xActionPresent", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "REV KEY PRESENT", "revKeyPresent", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".26", "HEADER PRESENT?", "headerPresent", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "MENU TEXT", "menuText", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "UPPERCASE MENU TEXT", "uppercaseMenuText", "STRING", "U", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OUT OF ORDER MESSAGE", "outOfOrderMessage", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCK", "lock", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "REVERSE/NEGATIVE LOCK", "reverseNegativeLock", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.6", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "HELP FRAME", "helpFrame", "POINTER", "0", "7", "9.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.8", "PRIORITY", "priority", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.9", "PROHIBITED TIMES", "prohibitedTimes", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.91", "TIMES/DAYS PROHIBITED", "timesDaysProhibited", "MULTIPLE", "3.91", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.92", "QUEUING REQUIRED", "queuingRequired", "MULTIPLE", "3.92", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.93", "OUTPUT RESTRICTED?", "outputRestricted", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3.95", "RESTRICT DEVICES?", "restrictDevices", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("3.96", "PERMITTED DEVICE", "permittedDevice", "MULTIPLE", "3.96", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("A:action", "E:edit", "I:inquire", "M:menu", "P:print", "R:run routine", "O:protocol", "Q:protocol menu", "X:extended action", "S:server", "L:limited", "C:ScreenMan"), true));
    list.add(new FileManDD.FieldSpec("10", "MENU", "menu", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "Short Menu Text", "shortMenuText", "STRING", "10.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISPLAY OPTION?", "displayOption", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PACKAGE", "packageVal", "POINTER", "0", "12", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DELEGABLE", "delegable", "SET_OF_CODES", "0", "13", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "E ACTION PRESENT", "eActionPresent", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "EXIT ACTION", "exitAction", "STRING", "15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "XQUIT MESSAGE", "xquitMessage", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "XQUIT EXECUTABLE", "xquitExecutable", "STRING", "22", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ROUTINE", "routine", "STRING", "25", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HEADER", "header", "STRING", "26", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DIC {DIC}", "dicDic", "STRING", "30", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DIC(0)", "dic0", "STRING", "31", "E1,9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DIC(A)", "dicA", "STRING", "32", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DIC(B)", "dicB", "STRING", "33", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DIC(S)", "dicS", "STRING", "34", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "DIC(W)", "dicW", "STRING", "35", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "D.", "d", "STRING", "36", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DR{DDS}", "drDds", "STRING", "40", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "DDSFILE", "ddsfile", "STRING", "41", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DDSFILE(1)", "ddsfile1", "STRING", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "DDSPAGE", "ddspage", "NUMBER", "43", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DDSPARM", "ddsparm", "STRING", "43", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIE", "die", "STRING", "50", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DR {DIE}", "drDie", "STRING", "51", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "*DR()", "dr", "STRING", "52", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NO UP-ARROW", "noUpArrow", "SET_OF_CODES", "53", "1", "", List.of("N:NO UP-ARROWING ALLOWED", "OUTOK:UP-ARROW OUT OK, NO BRANCHING", "BACK:BACK JUMPING OK, NO EXIT", "BACKOUTOK:EXIT AND BACK JUMPING OK"), false));
    list.add(new FileManDD.FieldSpec("54", "*DIE(W)", "dieW", "STRING", "54", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DIC {DIP}", "dicDip", "STRING", "60", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PG", "pg", "NUMBER", "61", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "L.", "l", "STRING", "62", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "FLDS", "flds", "STRING", "63", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "BY", "by", "STRING", "64", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FR", "fr", "STRING", "65", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "TO", "to", "STRING", "66", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "DHD", "dhd", "STRING", "67", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DCOPIES", "dcopies", "NUMBER", "68", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "DIS(0)", "dis0", "STRING", "69", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.1", "DIS(1)", "dis1", "STRING", "69.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.2", "DIS(2)", "dis2", "STRING", "69.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.3", "DIS(3)", "dis3", "STRING", "69.3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "IOP", "iop", "STRING", "70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DHIT", "dhit", "STRING", "71", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "DIOBEG", "diobeg", "STRING", "72", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DIOEND", "dioend", "STRING", "73", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "BY(0)", "by0", "STRING", "76", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.1", "L(0)", "l0", "NUMBER", "79", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.2", "FR(0,N)", "fr0N", "MULTIPLE", "FROM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.3", "TO(0,N)", "to0N", "MULTIPLE", "TO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.4", "DISPAR(0,N)", "dispar0N", "MULTIPLE", "SUB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "DISUPNO", "disupno", "SET_OF_CODES", "79", "2", "", List.of("1:SUPPRESS HEADER IF NO RECORDS"), false));
    list.add(new FileManDD.FieldSpec("78", "DIPCRIT", "dipcrit", "SET_OF_CODES", "79", "3", "", List.of("1:PRINT SEARCH/SORT CRITERIA"), false));
    list.add(new FileManDD.FieldSpec("79", "DIASKHD", "diaskhd", "SET_OF_CODES", "79", "1", "", List.of("0:Do not ask user for a header", "1:Ask user for a header"), false));
    list.add(new FileManDD.FieldSpec("79.5", "DISTEMP", "distemp", "STRING", "79", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "DIC {DIQ}", "dicDiq", "STRING", "80", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DR {DIQ}", "drDiq", "STRING", "81", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "DIQ(0)", "diq0", "SET_OF_CODES", "82", "E1,245", "", List.of("C:Computed Fields", "R:Record Number (IEN)", "B:Both Computed Fields and Record Number (IEN)"), false));
    list.add(new FileManDD.FieldSpec("83", "SUPRESS DEVICE PROMPT", "supressDevicePrompt", "SET_OF_CODES", "83", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
  }

  private static void addFields_19_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("99.1", "TIMESTAMP OF PRIMARY MENU", "timestampOfPrimaryMenu", "STRING", "99.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "*ORDER PRINT ACTION", "orderPrintAction", "STRING", "100", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "*ORDER CANCEL ACTION", "orderCancelAction", "STRING", "100.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "*ORDER PURGE ACTION", "orderPurgeAction", "STRING", "100.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "INDEPENDENTLY INVOCABLE", "independentlyInvocable", "SET_OF_CODES", "2", "1", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "*QUEUED TO RUN AT WHAT TIME", "queuedToRunAtWhatTime", "DATE_FM", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "*DEVICE FOR QUEUED JOB OUTPUT", "deviceForQueuedJobOutput", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "*RESCHEDULING FREQUENCY", "reschedulingFrequency", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "*QUEUED TO RUN ON VOLUME SET", "queuedToRunOnVolumeSet", "STRING", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "SCHEDULING RECOMMENDED", "schedulingRecommended", "SET_OF_CODES", "200.9", "1", "", List.of("y:YES", "n:NO", "s:STARTUP"), false));
    list.add(new FileManDD.FieldSpec("209.2", "KEEP FROM DELETING", "keepFromDeleting", "SET_OF_CODES", "200.9", "2", "", List.of("y:Yes"), false));
    list.add(new FileManDD.FieldSpec("220", "SERVER BULLETIN", "serverBulletin", "POINTER", "220", "1", "3.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "SERVER ACTION", "serverAction", "SET_OF_CODES", "220", "2", "", List.of("R:RUN IMMEDIATELY", "Q:QUEUE SERVER ROUTINE", "N:NOTIFY MAIL GROUP (DO NOT RUN)", "I:IGNORE REQUESTS"), false));
    list.add(new FileManDD.FieldSpec("222", "SERVER MAIL GROUP", "serverMailGroup", "POINTER", "220", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "SERVER AUDIT", "serverAudit", "SET_OF_CODES", "220", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("224", "SUPRESS BULLETIN", "supressBulletin", "SET_OF_CODES", "220", "5", "", List.of("Y:YES, SUPRESS IT", "N:NO (DEFAULT) SEND A BULLETIN"), false));
    list.add(new FileManDD.FieldSpec("225", "SERVER REPLY", "serverReply", "SET_OF_CODES", "220", "6", "", List.of("N:NO REPLY (DEFAULT)", "E:REPLY ON ERROR ONLY", "R:SEND REPLY IN ALL CASES"), false));
    list.add(new FileManDD.FieldSpec("226", "SAVE REQUEST", "saveRequest", "SET_OF_CODES", "220", "7", "", List.of("0:Do not save request", "1:Save request in Postmaster basket"), false));
    list.add(new FileManDD.FieldSpec("227", "SERVER DEVICE", "serverDevice", "POINTER", "220", "8", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("228", "ZTSK RETENTION DAYS", "ztskRetentionDays", "NUMBER", "220", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ICON", "icon", "STRING", "W", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "TITLE", "title", "STRING", "W", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320", "RPC", "rpc", "MULTIPLE", "RPC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1613", "PRIMARY MENU", "primaryMenu", "STRING", "1613", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1840", "PROTECTED VARIABLES", "protectedVariables", "STRING", "NOKILL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1916", "*SPECIAL QUEUEING", "specialQueueing", "SET_OF_CODES", "1916", "1", "", List.of("S:STARTUP"), false));
  }

  private static FileManDD.FileSchema buildSchema_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(106);
    addFields_19_0(list);
    addFields_19_1(list);
    return new FileManDD.FileSchema("19", "OPTION", "^DIC(19,", List.copyOf(list));
  }

  private static void addFields_19_081_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "DATE/TIME", "dateTime", "DATE_FM", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "OPTION", "option", "POINTER", "0", "1", "19", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DEVICE", "device", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "JOB", "job", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME OF EXIT FROM OPTION", "dateTimeOfExitFromOption", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CPU", "cpu", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE NUMBER", "messageNumber", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SENDER", "sender", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUBJECT", "subject", "STRING", "2", "E1,65", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACTION", "action", "STRING", "3", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19_081() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_19_081_0(list);
    return new FileManDD.FileSchema("19.081", "AUDIT LOG FOR OPTIONS", "^XUSEC(19,", List.copyOf(list));
  }

  private static void addFields_19_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTIVE NAME", "descriptiveName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PERSON LOOKUP", "personLookup", "SET_OF_CODES", "0", "3", "", List.of("l:LOOKUP"), false));
    list.add(new FileManDD.FieldSpec(".04", "KEEP AT TERMINATE", "keepAtTerminate", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "SEND TO J2EE", "sendToJ2ee", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBORDINATE KEY", "subordinateKey", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "GRANTING CONDITION", "grantingCondition", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MUTUALLY EXCLUSIVE KEYS", "mutuallyExclusiveKeys", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_19_1_0(list);
    return new FileManDD.FileSchema("19.1", "SECURITY KEY", "^DIC(19.1,", List.copyOf(list));
  }

  private static void addFields_200_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS 1", "streetAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1211", "TEMPORARY ADDRESS 1", "temporaryAddress1", "STRING", ".121", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1212", "TEMPORARY ADDRESS 2", "temporaryAddress2", "STRING", ".121", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1213", "TEMPORARY ADDRESS 3", "temporaryAddress3", "STRING", ".121", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1214", "TEMPORARY CITY", "temporaryCity", "STRING", ".121", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1215", "TEMPORARY STATE", "temporaryState", "POINTER", ".121", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1216", "TEMPORARY ZIP CODE", "temporaryZipCode", "STRING", ".121", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "START DATE OF TEMP ADDRES", "startDateOfTempAddres", "DATE_FM", ".121", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1218", "END DATE OF TEMP ADDRESS", "endDateOfTempAddress", "DATE_FM", ".121", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE (HOME)", "phoneHome", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "OFFICE PHONE", "officePhone", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PHONE #3", "phone3", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE #4", "phone4", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "COMMERCIAL PHONE", "commercialPhone", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "FAX NUMBER", "faxNumber", "STRING", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "VOICE PAGER", "voicePager", "STRING", ".13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".138", "DIGITAL PAGER", "digitalPager", "STRING", ".13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "ROOM", "room", "STRING", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".151", "EMAIL ADDRESS", "emailAddress", "STRING", ".15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INITIAL", "initial", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACCESS CODE", "accessCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "Want to edit ACCESS CODE (Y/N)", "wantToEditAccessCodeYN", "STRING", ".1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DATE ACCESS CODE LAST CHANGED", "dateAccessCodeLastChanged", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FILE MANAGER ACCESS CODE", "fileManagerAccessCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEX", "sex", "SET_OF_CODES", "1", "2", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("5", "DOB", "dob", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISUSER", "disuser", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.2", "VERIFY CODE never expires", "verifyCodeNeverExpires", "SET_OF_CODES", "0", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("8", "TITLE", "title", "POINTER", "0", "9", "3.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSN", "ssn", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "TERMINATION DATE", "terminationDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.21", "DELETE ALL MAIL ACCESS", "deleteAllMailAccess", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.22", "DELETE KEYS AT TERMINATION", "deleteKeysAtTermination", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.3", "TERMINAL TYPE LAST USED", "terminalTypeLastUsed", "POINTER", "1.2", "1", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "Termination Reason", "terminationReason", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "USER CLASS", "userClass", "MULTIPLE", "USC3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ALIAS", "alias", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "NAME COMPONENTS", "nameComponents", "POINTER", "3.1", "1", "20", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.6", "DEGREE", "degree", "STRING", "3.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VERIFY CODE", "verifyCode", "STRING", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "Want to edit VERIFY CODE (Y/N)", "wantToEditVerifyCodeYN", "STRING", ".1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "DATE VERIFY CODE LAST CHANGED", "dateVerifyCodeLastChanged", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "ALLOW ARA ACCESS", "allowAraAccess", "SET_OF_CODES", ".1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11.7", "ARA VALUE", "araValue", "STRING", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "CURRENT DEGREE LEVEL", "currentDegreeLevel", "POINTER", "12", "1", "771.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "PROGRAM OF STUDY", "programOfStudy", "POINTER", "12", "2", "8932.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "LAST TRAINING MONTH & YEAR", "lastTrainingMonthYear", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "VHA TRAINING FACILITY", "vhaTrainingFacility", "POINTER", "12", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "DATE HL7 TRAINEE RECORD BUILT", "dateHl7TraineeRecordBuilt", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.6", "CLINICAL CORE TRAINEE", "clinicalCoreTrainee", "SET_OF_CODES", "12", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.7", "DATE NO LONGER TRAINEE", "dateNoLongerTrainee", "DATE_FM", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.8", "START OF TRAINING", "startOfTraining", "DATE_FM", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NICK NAME", "nickName", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PAC", "pac", "STRING", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.9", "HINQ EMPLOYEE NUMBER", "hinqEmployeeNumber", "STRING", ".1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROHIBITED TIMES FOR SIGN-ON", "prohibitedTimesForSignOn", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DIVISION", "division", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DELEGATE OF", "delegateOf", "POINTER", "19", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "DELEGATION DATE", "delegationDate", "DATE_FM", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DELEGATION LEVEL", "delegationLevel", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "ALERT DATE/TIME", "alertDateTime", "MULTIPLE", "XQA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "DELEGATED OPTIONS", "delegatedOptions", "MULTIPLE", "19.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "ALLOWABLE NEW MENU PREFIX", "allowableNewMenuPrefix", "MULTIPLE", "19.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.8", "MENU TEMPLATE", "menuTemplate", "MULTIPLE", "19.8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "UCI", "uci", "MULTIPLE", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "DATE E-SIG LAST CHANGED", "dateESigLastChanged", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "SIGNATURE BLOCK PRINTED NAME", "signatureBlockPrintedName", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "SIGNATURE BLOCK TITLE", "signatureBlockTitle", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "ELECTRONIC SIGNATURE CODE", "electronicSignatureCode", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MAIL CODE", "mailCode", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SERVICE/SECTION", "serviceSection", "POINTER", "5", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATOR", "creator", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "FILE RANGE", "fileRange", "STRING", "1", "1", "", List.of(), false));
  }

  private static void addFields_200_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("31.2", "TEXT TERMINATOR", "textTerminator", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.3", "PREFERRED EDITOR", "preferredEditor", "POINTER", "1", "5", "1.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ACCESSIBLE FILE", "accessibleFile", "MULTIPLE", "FOF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ALLOWED TO USE SPOOLER", "allowedToUseSpooler", "SET_OF_CODES", "SPL", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.1", "MULTI-DEVICE DESPOOLING", "multiDeviceDespooling", "SET_OF_CODES", "SPL", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.2", "CAN MAKE INTO A MAIL MESSAGE", "canMakeIntoAMailMessage", "SET_OF_CODES", "SPL", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.97", "AUTHORIZE RELEASE OF NPI", "authorizeReleaseOfNpi", "SET_OF_CODES", "NPI", "3", "", List.of("1:Yes"), false));
    list.add(new FileManDD.FieldSpec("41.98", "NPI ENTRY STATUS", "npiEntryStatus", "SET_OF_CODES", "NPI", "2", "", List.of("N:NEEDS ENTRY", "E:EXEMPT", "D:DONE"), false));
    list.add(new FileManDD.FieldSpec("41.99", "NPI", "npi", "STRING", "NPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "NPISTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "KEY DELEGATION LEVEL", "keyDelegationLevel", "NUMBER", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "KEYS", "keys", "MULTIPLE", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DELEGATED KEYS", "delegatedKeys", "MULTIPLE", "52", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.1", "AUTHORIZED TO WRITE MED ORDERS", "authorizedToWriteMedOrders", "SET_OF_CODES", "PS", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.11", "DETOX/MAINTENANCE ID NUMBER", "detoxMaintenanceIdNumber", "STRING", "PS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.2", "DEA#", "dea", "STRING", "PS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.21", "NEW DEA #'S", "newDeaS", "MULTIPLE", "PS4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.3", "VA#", "va", "STRING", "PS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "PS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.5", "PROVIDER CLASS", "providerClass", "POINTER", "PS", "5", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.6", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "PS", "6", "", List.of("1:FULL TIME", "2:PART TIME", "3:C & A", "4:FEE BASIS", "5:HOUSE STAFF"), false));
    list.add(new FileManDD.FieldSpec("53.7", "REQUIRES COSIGNER", "requiresCosigner", "SET_OF_CODES", "PS", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.8", "USUAL COSIGNER", "usualCosigner", "POINTER", "PS", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.9", "REMARKS", "remarks", "STRING", "PS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.91", "NON-VA PRESCRIBER", "nonVaPrescriber", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.92", "TAX ID", "taxId", "STRING", "TPB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.93", "EXCLUSIONARY CHECK PERFORMED", "exclusionaryCheckPerformed", "SET_OF_CODES", "TPB", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.94", "DATE EXCLUSIONARY LIST CHECKED", "dateExclusionaryListChecked", "DATE_FM", "TPB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.95", "ON EXCLUSIONARY LIST", "onExclusionaryList", "SET_OF_CODES", "TPB", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.96", "EXCLUSIONARY CHECKED BY", "exclusionaryCheckedBy", "POINTER", "TPB", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.1", "LICENSING STATE", "licensingState", "MULTIPLE", "PS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.2", "STATE ISSUING DEA NUMBER", "stateIssuingDeaNumber", "MULTIPLE", "PS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.1", "SCHEDULE II NARCOTIC", "scheduleIiNarcotic", "SET_OF_CODES", "PS3", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.2", "SCHEDULE II NON-NARCOTIC", "scheduleIiNonNarcotic", "SET_OF_CODES", "PS3", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.3", "SCHEDULE III NARCOTIC", "scheduleIiiNarcotic", "SET_OF_CODES", "PS3", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.4", "SCHEDULE III NON-NARCOTIC", "scheduleIiiNonNarcotic", "SET_OF_CODES", "PS3", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.5", "SCHEDULE IV", "scheduleIv", "SET_OF_CODES", "PS3", "5", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.6", "SCHEDULE V", "scheduleV", "SET_OF_CODES", "PS3", "6", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("70", "STAFF REVIEW REQUIRED", "staffReviewRequired", "SET_OF_CODES", "RA", "1", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("71", "ALLOW VERIFYING OF OTHERS", "allowVerifyingOfOthers", "SET_OF_CODES", "RA", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "RAD/NUC MED CLASSIFICATION", "radNucMedClassification", "MULTIPLE", "RAC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "RAD/NUC MED INACTIVE DATE", "radNucMedInactiveDate", "DATE_FM", "RA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "RAD/NUC MED LOCATION ACCESS", "radNucMedLocationAccess", "MULTIPLE", "RAL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "RESTRICT PATIENT SELECTION", "restrictPatientSelection", "SET_OF_CODES", "101", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("101.02", "PATIENT SELECTION LIST", "patientSelectionList", "POINTER", "101", "2", "100.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.13", "CPRS TAB", "cprsTab", "MULTIPLE", "ORD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PROBLEM LIST PRIMARY VIEW", "problemListPrimaryView", "STRING", "125", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125.1", "PROBLEM SELECTION LIST", "problemSelectionList", "POINTER", "125", "2", "125", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "MULTIPLE SIGN-ON", "multipleSignOn", "SET_OF_CODES", "200", "4", "", List.of("0:NOT ALLOWED", "1:ALLOWED", "2:Only one IP"), false));
    list.add(new FileManDD.FieldSpec("200.05", "ASK DEVICE TYPE AT SIGN-ON", "askDeviceTypeAtSignOn", "SET_OF_CODES", "200", "5", "", List.of("1:ASK", "0:DON'T ASK"), false));
    list.add(new FileManDD.FieldSpec("200.06", "AUTO MENU", "autoMenu", "SET_OF_CODES", "200", "6", "", List.of("0:NO MENUS GENERATED", "1:YES, MENUS GENERATED"), false));
    list.add(new FileManDD.FieldSpec("200.07", "LANGUAGE", "language", "POINTER", "200", "7", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.08", "RESERVED", "reserved", "STRING", "XUS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.09", "TYPE-AHEAD", "typeAhead", "SET_OF_CODES", "200", "9", "", List.of("Y:ALLOWED", "N:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("200.1", "TIMED READ (# OF SECONDS)", "timedReadOfSeconds", "NUMBER", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.11", "ALWAYS SHOW SECONDARIES", "alwaysShowSecondaries", "SET_OF_CODES", "200", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("200.18", "AUTO SIGN-ON", "autoSignOn", "SET_OF_CODES", "200", "18", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("200.19", "MULTIPLE SIGN-ON LIMIT", "multipleSignOnLimit", "NUMBER", "200", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PRIMARY MENU OPTION", "primaryMenuOption", "POINTER", "201", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.1", "PRIMARY WINDOW", "primaryWindow", "POINTER", "201", "2", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.2", "STARTUP DEFAULT", "startupDefault", "SET_OF_CODES", "201", "3", "", List.of("M:Primary Menu Option", "W:Primary Window"), false));
    list.add(new FileManDD.FieldSpec("202", "LAST SIGN-ON DATE/TIME", "lastSignOnDateTime", "DATE_FM", "1.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.02", "XUS Logon Attempt Count", "xusLogonAttemptCount", "NUMBER", "1.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.03", "XUS Active User", "xusActiveUser", "SET_OF_CODES", "1.1", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("202.04", "Entry Last Edit Date", "entryLastEditDate", "DATE_FM", "1.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.05", "LOCKOUT USER UNTIL", "lockoutUserUntil", "DATE_FM", "1.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.06", "CREATED BY", "createdBy", "POINTER", "1.1", "6", "8994.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.1", "LAST OPTION ACCESSED", "lastOptionAccessed", "POINTER", "202.1", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.2", "LAST OPTION MAIN MENU", "lastOptionMainMenu", "STRING", "202.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "SECONDARY MENU OPTIONS", "secondaryMenuOptions", "MULTIPLE", "203", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203.1", "TIMESTAMP", "timestamp", "STRING", "203.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.1", "SECID", "secid", "STRING", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.2", "SUBJECT ORGANIZATION", "subjectOrganization", "STRING", "205", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.3", "SUBJECT ORGANIZATION ID", "subjectOrganizationId", "STRING", "205", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.4", "UNIQUE USER ID", "uniqueUserId", "STRING", "205", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.5", "ADUPN", "adupn", "STRING", "205", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("351", "PERSONAL DIAGNOSES LIST", "personalDiagnosesList", "MULTIPLE", "351", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SUPPLY EMPLOYEE", "supplyEmployee", "SET_OF_CODES", "400", "1", "", List.of("1:WAREHOUSE", "2:PPM ACCOUNTABLE OFFICER", "3:PURCHASING AGENT", "4:MANAGER"), false));
    list.add(new FileManDD.FieldSpec("442.1", "SECURITY TRAINING LAST", "securityTrainingLast", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("450", "PAID EMPLOYEE", "paidEmployee", "POINTER", "450", "1", "450", List.of(), false));
  }

  private static void addFields_200_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("500", "NETWORK ADDRESS", "networkAddress", "MULTIPLE", "500", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.1", "NETWORK USERNAME", "networkUsername", "STRING", "501", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.2", "SUBJECT ALTERNATIVE NAME", "subjectAlternativeName", "STRING", "501", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508.1", "DISABILITY USER", "disabilityUser", "SET_OF_CODES", "508", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654", "SOCIAL WORKER ?", "socialWorker", "SET_OF_CODES", "654", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("654.1", "IMMEDIATE SUPERVISOR", "immediateSupervisor", "POINTER", "654", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.15", "POSITION/TITLE", "positionTitle", "SET_OF_CODES", "654", "5", "", List.of("1:SW CHIEF", "2:ASST. CHIEF", "3:SUPERVISOR", "4:SW COORDINATOR", "5:SOCIAL WORKER", "6:SW ASSOCIATE", "7:SECRETARY", "8:SW CLERK/STENO", "9:STUDENT", "10:VOLUNTEER", "11:WOC"), false));
    list.add(new FileManDD.FieldSpec("654.2", "SOCIAL WORKER'S NUMBER", "socialWorkerSNumber", "NUMBER", "654", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.3", "SURROGATE", "surrogate", "POINTER", "654", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "DMMS UNITS", "dmmsUnits", "MULTIPLE", "EC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.11", "APPOINTMENT STATUS", "appointmentStatus", "SET_OF_CODES", "QAR12", "1", "", List.of("1:FULL-TIME", "2:PART-TIME", "3:CONSULTING", "4:CONTRACT", "5:RESIDENT", "6:FEE BASIS, ON STATION", "7:SPECIALTY FELLOW", "8:WOC", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("747.113", "RENEW DATE", "renewDate", "DATE_FM", "QAR8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.44", "DEA EXPIRATION DATE", "deaExpirationDate", "DATE_FM", "QAR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "Enumeration Initiated", "enumerationInitiated", "DATE_FM", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Enumeration Completed", "enumerationCompleted", "DATE_FM", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "Requires Transmission", "requiresTransmission", "SET_OF_CODES", "MPI", "3", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("910.1", "BADGE NUMBER", "badgeNumber", "NUMBER", "ESP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("910.2", "RANK", "rank", "STRING", "ESP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8910", "VISITED FROM", "visitedFrom", "MULTIPLE", "8910", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8911", "MUTUALLY EXCLUSIVE KEYS", "mutuallyExclusiveKeys", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.001", "PROVIDER KEY", "providerKey", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.1", "PERSON CLASS", "personClass", "MULTIPLE", "USC1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.2", "PGYear", "pgyear", "NUMBER", "USC2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.21", "PGY assigned", "pgyAssigned", "DATE_FM", "USC2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.3", "FYear", "fyear", "NUMBER", "USC2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.31", "FY assigned", "fyAssigned", "DATE_FM", "USC2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8980.16", "PERSON FILE POINTER", "personFilePointer", "POINTER", "0", "16", "16", List.of(), true));
    list.add(new FileManDD.FieldSpec("8983.11", "DISPLAY HELP AT ENTRY TO LM", "displayHelpAtEntryToLm", "SET_OF_CODES", "LM", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.12", "ASK TERMINAL TYPE AT LM ENTRY", "askTerminalTypeAtLmEntry", "SET_OF_CODES", "LM", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.13", "DEFAULT TERMINAL TYPE FOR LM", "defaultTerminalTypeForLm", "POINTER", "LM", "3", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.14", "DISPLAY LM COMMANDS", "displayLmCommands", "SET_OF_CODES", "LM", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.15", "BRIGHT CHARS AT EXIT FROM LM", "brightCharsAtExitFromLm", "SET_OF_CODES", "LM", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.16", "DATE LAST ACCESSED LM WP", "dateLastAccessedLmWp", "DATE_FM", "LM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.17", "TOTAL MINUTES USING LM WP", "totalMinutesUsingLmWp", "NUMBER", "LM", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.18", "KEYSTROKES FROM LM WP", "keystrokesFromLmWp", "NUMBER", "LM", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.5", "SPELLING EXCEPTION DICTIONARY", "spellingExceptionDictionary", "MULTIPLE", "LM1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.51", "DEFINED FORMATS FOR LM", "definedFormatsForLm", "MULTIPLE", "LM2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.52", "DEFINED PHRASES FOR LM", "definedPhrasesForLm", "MULTIPLE", "LM3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.6", "LM LIMIT WP FIELDS TO EDIT", "lmLimitWpFieldsToEdit", "MULTIPLE", "LM4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9000", "VPID", "vpid", "STRING", "VPID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9001", "DETOX CALCULATED", "detoxCalculated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776000", "ESS People", "essPeople", "STRING", "776000", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776001", "ESS Customer ID", "essCustomerId", "STRING", "776000", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_200() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(203);
    addFields_200_0(list);
    addFields_200_1(list);
    addFields_200_2(list);
    return new FileManDD.FileSchema("200", "NEW PERSON", "^VA(200,", List.copyOf(list));
  }

  private static void addFields_3_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "DATE/TIME OF ATTEMPT", "dateTimeOfAttempt", "DATE_FM", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DEVICE", "device", "POINTER", "0", "1", "3.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CPU", "cpu", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF FAILED ATTEMPT", "typeOfFailedAttempt", "SET_OF_CODES", "0", "3", "", List.of("D:DEVICE", "V:VERIFY", "A:ACCESS", "S:SSOI", "N:NHIN", "E:SSOE", "B:BSE", "C:CCOW"), false));
    list.add(new FileManDD.FieldSpec("3", "NUMBER OF ATTEMPTS", "numberOfAttempts", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UCI", "uci", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER", "user", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "USER NUMBER", "userNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ZIO (optional)", "zioOptional", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TEXT ENTERED", "textEntered", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_3_05_0(list);
    return new FileManDD.FileSchema("3.05", "FAILED ACCESS ATTEMPTS LOG", "^%ZUA(3.05,", List.copyOf(list));
  }

  private static void addFields_3_07_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "DATE/TIME", "dateTime", "DATE_FM", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UCI", "uci", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CPU", "cpu", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER NUMBER", "userNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USER NAME", "userName", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_07() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_3_07_0(list);
    return new FileManDD.FileSchema("3.07", "PROGRAMMER MODE LOG", "^%ZUA(3.07,", List.copyOf(list));
  }

  private static void addFields_3_075_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "$H DATE", "hDate", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NUMBER OF ERRORS RECORDED", "numberOfErrorsRecorded", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ERROR NUMBER", "errorNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_075() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_3_075_0(list);
    return new FileManDD.FileSchema("3.075", "ERROR LOG", "^%ZTER(1,", List.copyOf(list));
  }

  private static void addFields_3_076_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR TYPE", "errorType", "SET_OF_CODES", "0", "2", "", List.of("F:FATAL", "H:HARDWARE", "I:IO/DEVICE", "P:PROGRAM", "D:DATA", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec(".03", "SCREEN IN XTER", "screenInXter", "SET_OF_CODES", "0", "3", "", List.of("1:Don't show", "2:Don't record"), false));
    list.add(new FileManDD.FieldSpec(".04", "COUNT SCREENED ERRORS", "countScreenedErrors", "SET_OF_CODES", "0", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".05", "National", "national", "SET_OF_CODES", "0", "5", "", List.of("1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1", "OPERATING SYSTEM NUMBER", "operatingSystemNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ALTERNATIVE SCREENING TEXT", "alternativeScreeningText", "STRING", "2", "E1,50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COUNT OF SCREENED ERRORS", "countOfScreenedErrors", "NUMBER", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_076() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_3_076_0(list);
    return new FileManDD.FileSchema("3.076", "ERROR MESSAGES", "^%ZTER(2,", List.copyOf(list));
  }

  private static void addFields_3_081_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "DATE/TIME", "dateTime", "DATE_FM", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEVICE $I", "deviceI", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "JOB", "job", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SIGNOFF TIME", "signoffTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CPU", "cpu", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEVICE", "device", "POINTER", "0", "7", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "UCI", "uci", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TASK?", "task", "SET_OF_CODES", "0", "6", "", List.of("1:TASK"), false));
    list.add(new FileManDD.FieldSpec("9", "$ZIO (optional)", "zioOptional", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "NODE NAME", "nodeName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IPV4 ADDRESS", "ipv4Address", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "WORKSTATION NAME", "workstationName", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AUTO SIGNON HANDLE", "autoSignonHandle", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REMOTE STATION ID", "remoteStationId", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REMOTE USER IEN", "remoteUserIen", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FORCE CLOSE", "forceClose", "SET_OF_CODES", "0", "16", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("17", "DIVISION", "division", "POINTER", "0", "17", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "REMOTE APP", "remoteApp", "POINTER", "0", "18", "8994.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CPU", "cpu2", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "ELAPSED TIME (SECONDS)", "elapsedTimeSeconds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "LOCATION", "location", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "ELAPSED TIME (MINUTES)", "elapsedTimeMinutes", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "IPV6 ADDRESS", "ipv6Address", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "LEVEL OF ASSURANCE", "levelOfAssurance", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "CREDENTIAL TYPE", "credentialType", "SET_OF_CODES", "1", "3", "", List.of("1:AVCODES", "2:SSOI", "3:SSOE", "4:BSETOKEN", "5:CCOWTOKEN", "6:ASHTOKEN", "7:NHIN", "8:NONE", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("103", "CREDENTIAL WARNINGS", "credentialWarnings", "STRING", "1", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_081() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_3_081_0(list);
    return new FileManDD.FileSchema("3.081", "SIGN-ON LOG", "^XUSEC(0,", List.copyOf(list));
  }

  private static void addFields_3_083_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCKED IP/DEVICE", "lockedIpDevice", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LOCKED UNTIL", "lockedUntil", "DATE_FM", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_3_083() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_3_083_0(list);
    return new FileManDD.FileSchema("3.083", "LOCKED IP or DEVICE", "^XUSEC(3,", List.copyOf(list));
  }

  private static void addFields_3_084_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IP or DEVICE", "ipOrDevice", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ATTEMPT COUNT", "attemptCount", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HOROLOG OF LAST UPDATE", "horologOfLastUpdate", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_084() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_3_084_0(list);
    return new FileManDD.FileSchema("3.084", "FAILED SIGNON ATTEMPTS", "^XUSEC(4,", List.copyOf(list));
  }

  private static void addFields_3_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_3_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_3_1_0(list);
    return new FileManDD.FileSchema("3.1", "TITLE", "^DIC(3.1,", List.copyOf(list));
  }

  private static void addFields_3_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SELECTABLE AT SIGN-ON", "selectableAtSignOn", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "RIGHT MARGIN", "rightMargin", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FORM FEED", "formFeed", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PAGE LENGTH", "pageLength", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "BACK SPACE", "backSpace", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "*OLD XY CRT", "oldXyCrt", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "XY CRT", "xyCrt", "STRING", "XY", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "OPEN EXECUTE", "openExecute", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "OPEN EXECUTE DESCRIPTION", "openExecuteDescription", "WORD_PROCESSING", "W6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLOSE EXECUTE", "closeExecute", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ONLINE CHECK", "onlineCheck", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "10 PITCH", "f10_10Pitch", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "12 PITCH", "f12_12Pitch", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "16 PITCH", "f12_1_16Pitch", "STRING", "12.1", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.11", "DEFAULT PITCH", "defaultPitch", "STRING", "12.11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.12", "X PITCH", "xPitch", "STRING", "12.12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.13", "6 LINES PER INCH", "f12_13_6LinesPerInch", "STRING", "12.13", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.14", "8 LINES PER INCH", "f12_14_8LinesPerInch", "STRING", "12.14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.15", "DEFAULT LINES PER INCH", "defaultLinesPerInch", "STRING", "12.15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.16", "X LINES PER INCH", "xLinesPerInch", "STRING", "12.16", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "QUALITY 0", "quality0", "STRING", "12.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "QUALITY 1", "quality1", "STRING", "12.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "QUALITY 2", "quality2", "STRING", "12.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "HOME CURSOR", "homeCursor", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REVERSE VIDEO ON", "reverseVideoOn", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REVERSE VIDEO OFF", "reverseVideoOff", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ERASE TO END OF LINE", "eraseToEndOfLine", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ERASE TO END OF PAGE", "eraseToEndOfPage", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "BLINK ON", "blinkOn", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "BLINK OFF", "blinkOff", "STRING", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RESET", "reset", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "SGR ATTRIBUTES OFF", "sgrAttributesOff", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "HALF UP", "halfUp", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "HALF DOWN", "halfDown", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "UNDERLINE ON", "underlineOn", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "UNDERLINE OFF", "underlineOff", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REVERSE LINE FEED", "reverseLineFeed", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PROPORTIONAL SPACING", "proportionalSpacing", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "HIGH INTENSITY (BOLD)", "highIntensityBold", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "LOW INTENSITY (UNBOLD)", "lowIntensityUnbold", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "NORMAL INTENSITY (RESET)", "normalIntensityReset", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INSERT MODE", "insertMode", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "REPLACE MODE", "replaceMode", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ERASE FROM BEG OF PAGE", "eraseFromBegOfPage", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ERASE ENTIRE PAGE", "eraseEntirePage", "STRING", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ERASE FROM BEG OF LINE", "eraseFromBegOfLine", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ERASE ENTIRE LINE", "eraseEntireLine", "STRING", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ERASE CHARACTER", "eraseCharacter", "STRING", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ERASE FIELD", "eraseField", "STRING", "13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CURSOR UP", "cursorUp", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CURSOR DOWN", "cursorDown", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CURSOR RIGHT", "cursorRight", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CURSOR LEFT", "cursorLeft", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ARROW KEY STRING LENGTH", "arrowKeyStringLength", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DELETE LINE", "deleteLine", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "INSERT LINE", "insertLine", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DELETE CHAR.", "deleteChar", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "INSERT CHAR.", "insertChar", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "CURSOR ON", "cursorOn", "STRING", "8.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.1", "CURSOR OFF", "cursorOff", "STRING", "8.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "MODEM DIAL LOGIC", "modemDialLogic", "STRING", "50", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MODEM HANG UP LOGIC", "modemHangUpLogic", "STRING", "51", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "MODEM STATUS LOGIC", "modemStatusLogic", "STRING", "52", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "CONTROL CODES", "controlCodes", "MULTIPLE", "55", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "BAR CODE ON", "barCodeOn", "STRING", "BAR1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "BAR CODE OFF", "barCodeOff", "STRING", "BAR0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "RESERVED", "reserved", "STRING", "BARX", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "SUBSCRIPT ON", "subscriptOn", "STRING", "SUB1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.1", "SUBSCRIPT OFF", "subscriptOff", "STRING", "SUB0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.2", "SUPERSCRIPT ON", "superscriptOn", "STRING", "SPR1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.3", "SUPERSCRIPT OFF", "superscriptOff", "STRING", "SPR0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "ITALICS ON", "italicsOn", "STRING", "I1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "ITALICS OFF", "italicsOff", "STRING", "I0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67.21", "COLOR ON", "colorOn", "STRING", "CLR1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67.22", "COLOR OFF", "colorOff", "STRING", "CLR0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "GRAPHICS ON", "graphicsOn", "STRING", "G1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "GRAPHICS OFF", "graphicsOff", "STRING", "G0", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.11", "TOP LEFT CORNER", "topLeftCorner", "STRING", "G", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.12", "BOTTOM LEFT CORNER", "bottomLeftCorner", "STRING", "G", "2", "", List.of(), false));
  }

  private static void addFields_3_2_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("69.13", "TOP RIGHT CORNER", "topRightCorner", "STRING", "G", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.14", "BOTTOM RIGHT CORNER", "bottomRightCorner", "STRING", "G", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.2", "MIDDLE T", "middleT", "STRING", "G", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.3", "TOP T", "topT", "STRING", "G", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.4", "BOTTOM T", "bottomT", "STRING", "G", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.5", "LEFT T", "leftT", "STRING", "G", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.6", "RIGHT T", "rightT", "STRING", "G", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.7", "VERTICAL LINE", "verticalLine", "STRING", "G", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.8", "HORIZONTAL LINE", "horizontalLine", "STRING", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "INDEX", "index", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "REVERSE INDEX", "reverseIndex", "STRING", "14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "SAVE CURSOR", "saveCursor", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "RESTORE CURSOR", "restoreCursor", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "NEXT LINE", "nextLine", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "AUTO WRAP ON", "autoWrapOn", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "AUTO WRAP OFF", "autoWrapOff", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "AUTO REPEAT ON", "autoRepeatOn", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "AUTO REPEAT OFF", "autoRepeatOff", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "KEYPAD APPLICATION MODE", "keypadApplicationMode", "STRING", "15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.1", "KEYPAD NUMERIC MODE", "keypadNumericMode", "STRING", "15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "TAB SET", "tabSet", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "TAB CLEAR", "tabClear", "STRING", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CLEAR ALL TABS", "clearAllTabs", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "SET TOP & BOTTOM MARGINS", "setTopBottomMargins", "STRING", "16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "DOUBLE HIGH DOUBLE WIDE TOP", "doubleHighDoubleWideTop", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "DOUBLE HIGH DOUBLE WIDE BOTTOM", "doubleHighDoubleWideBottom", "STRING", "17", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "SINGLE HIGH DOUBLE WIDE", "singleHighDoubleWide", "STRING", "17", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "SINGLE HIGH SINGLE WIDE", "singleHighSingleWide", "STRING", "17", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DESCRIPTION", "description", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "ANSWERBACK LOGIC", "answerbackLogic", "STRING", "102", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "OPEN PRINTER PORT", "openPrinterPort", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.1", "OPEN PRINTER DESCRIPTION", "openPrinterDescription", "WORD_PROCESSING", "W110", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "CLOSE PRINTER PORT", "closePrinterPort", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "PRINT SCREEN", "printScreen", "STRING", "PRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "KP0", "kp0", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "KP1", "kp1", "STRING", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "KP2", "kp2", "STRING", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "KP3", "kp3", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "KP4", "kp4", "STRING", "18", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "KP5", "kp5", "STRING", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "KP6", "kp6", "STRING", "18", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "KP7", "kp7", "STRING", "18", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "KP8", "kp8", "STRING", "18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "KP9", "kp9", "STRING", "18", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "PF1", "pf1", "STRING", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "PF2", "pf2", "STRING", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "PF3", "pf3", "STRING", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "PF4", "pf4", "STRING", "19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "MINUS", "minus", "STRING", "19", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "COMMA", "comma", "STRING", "19", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "ENTER", "enter", "STRING", "19", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "PERIOD", "period", "STRING", "19", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "FIND", "find", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "SELECT", "select", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "INSERT HERE", "insertHere", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "REMOVE", "remove", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "PREV SCREEN", "prevScreen", "STRING", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "NEXT SCREEN", "nextScreen", "STRING", "20", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "HELP", "help", "STRING", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147", "DO", "doVal", "STRING", "21", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DEFAULT FONT TITLE", "defaultFontTitle", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "DEFAULT FONT CODE", "defaultFontCode", "STRING", "201", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "FONT NUMBER 1 TITLE", "fontNumber1Title", "STRING", "202", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "FONT NUMBER 1 CODE", "fontNumber1Code", "STRING", "203", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "FONT NUMBER 2 TITLE", "fontNumber2Title", "STRING", "204", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "FONT NUMBER 2 CODE", "fontNumber2Code", "STRING", "205", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "FONT NUMBER 3 TITLE", "fontNumber3Title", "STRING", "206", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "FONT NUMBER 3 CODE", "fontNumber3Code", "STRING", "207", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "FONT NUMBER 4 TITLE", "fontNumber4Title", "STRING", "208", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "FONT NUMBER 4 CODE", "fontNumber4Code", "STRING", "209", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "FONT NUMBER 5 TITLE", "fontNumber5Title", "STRING", "210", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "FONT NUMBER 5 CODE", "fontNumber5Code", "STRING", "211", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "SIMPLEX", "simplex", "STRING", "1001", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1002", "DUPLEX, LONG EDGE BINDING", "duplexLongEdgeBinding", "STRING", "1001", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1003", "DUPLEX, SHORT EDGE BINDING", "duplexShortEdgeBinding", "STRING", "1001", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1925", "SYNONYM", "synonym", "STRING", "SY", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(156);
    addFields_3_2_0(list);
    addFields_3_2_1(list);
    return new FileManDD.FileSchema("3.2", "TERMINAL TYPE", "^%ZIS(2,", List.copyOf(list));
  }

  private static void addFields_3_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DA Return String", "daReturnString", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "Terminal Type String", "terminalTypeString", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_3_22_0(list);
    return new FileManDD.FileSchema("3.22", "DA RETURN CODES", "^%ZIS(3.22,", List.copyOf(list));
  }

  private static void addFields_3_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LOCATION OF TERMINAL", "locationOfTerminal", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MNEMONIC", "mnemonic", "MULTIPLE", "MN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LOCAL SYNONYM", "localSynonym", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PURGE OLD PRINT QUEUE FILES", "purgeOldPrintQueueFiles", "SET_OF_CODES", "0", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "$I", "i", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.9", "VOLUME SET(CPU)", "volumeSetCpu", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.95", "SIGN-ON/SYSTEM DEVICE", "signOnSystemDevice", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "TYPE", "1", "", List.of("TRM:TERMINAL", "OTH:OTHER", "MT:MAGTAPE", "SDP:SDP", "SPL:SPOOL", "BAR:BARCODE READER", "HFS:HOST FILE SERVER", "VTRM:VIRTUAL TERMINAL", "RES:RESOURCES", "CHAN:NETWORK CHANNEL", "IMPC:IMAGING WORK STATION", "PQ:PRINT QUEUE"), true));
    list.add(new FileManDD.FieldSpec("3", "SUBTYPE", "subtype", "POINTER", "SUBTYPE", "1", "3.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ASK DEVICE", "askDevice", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "ASK PARAMETERS", "askParameters", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.1", "ASK HOST FILE", "askHostFile", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.2", "ASK HFS I/O OPERATION", "askHfsIOOperation", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.5", "QUEUING", "queuing", "SET_OF_CODES", "0", "12", "", List.of("0:ALLOWED", "1:FORCED", "2:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("6", "OUT-OF-SERVICE DATE", "outOfServiceDate", "DATE_FM", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NEAREST PHONE", "nearestPhone", "STRING", "90", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "KEY OPERATOR", "keyOperator", "STRING", "90", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MARGIN WIDTH", "marginWidth", "NUMBER", "91", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PAGE LENGTH", "pageLength", "NUMBER", "91", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "SUPPRESS FORM FEED AT CLOSE", "suppressFormFeedAtClose", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "SECURITY", "security", "STRING", "95", "E1,99", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CLOSEST PRINTER", "closestPrinter", "POINTER", "99", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FORM CURRENTLY MOUNTED", "formCurrentlyMounted", "STRING", "F", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "OPEN PARAMETERS", "openParameters", "STRING", "IOPAR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.3", "CLOSE PARAMETERS", "closeParameters", "STRING", "IOCPAR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "USE PARAMETERS", "useParameters", "STRING", "IOUPAR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.7", "PRE-OPEN EXECUTE", "preOpenExecute", "STRING", "POX", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.8", "POST-CLOSE EXECUTE", "postCloseExecute", "STRING", "PCX", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BAUD RATE", "baudRate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MICOM PRINTER CONTENTION PORT", "micomPrinterContentionPort", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "MODEM", "modem", "POINTER", "0", "6", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PRIORITY AT RUN TIME", "priorityAtRunTime", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TASKMAN PRINT A HEADER PAGE", "taskmanPrintAHeaderPage", "SET_OF_CODES", "0", "7", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "PASSWORD", "password", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "SLAVED FROM DEVICE", "slavedFromDevice", "POINTER", "0", "8", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "AUTO DESPOOL", "autoDespool", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "DESPOOL DEVICES", "despoolDevices", "MULTIPLE", "SPL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "GENERATE SPL DOC NAME", "generateSplDocName", "SET_OF_CODES", "1", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "RESOURCE SLOTS", "resourceSlots", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "GLOBAL LOCK", "globalLock", "SET_OF_CODES", "GBL", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("51", "OPEN COUNT", "openCount", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.1", "TIMED READ (# OF SECONDS)", "timedReadOfSeconds", "NUMBER", "XUS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.12", "*RESERVED", "reserved", "STRING", "XUS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.13", "*RESERVED", "reserved2", "STRING", "XUS", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.14", "*RESERVED", "reserved3", "STRING", "XUS", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.15", "*RESERVED", "reserved4", "STRING", "XUS", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.2", "# OF ATTEMPTS", "ofAttempts", "NUMBER", "XUS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.3", "LOCK-OUT TIME", "lockOutTime", "NUMBER", "XUS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.4", "MULTIPLE SIGN-ON", "multipleSignOn", "SET_OF_CODES", "XUS", "4", "", List.of("0:NOT ALLOWED", "1:ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("51.5", "ASK DEVICE TYPE AT SIGN-ON", "askDeviceTypeAtSignOn", "SET_OF_CODES", "XUS", "5", "", List.of("1:YES, ASK", "0:NO, DON'T ASK"), false));
    list.add(new FileManDD.FieldSpec("51.6", "AUTO MENU", "autoMenu", "SET_OF_CODES", "XUS", "6", "", List.of("0:NO MENUS GENERATED", "1:MENUS GENERATED"), false));
    list.add(new FileManDD.FieldSpec("51.7", "*RESERVED", "reserved5", "STRING", "XUS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.8", "TIED ROUTINE", "tiedRoutine", "STRING", "XUS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.9", "TYPE-AHEAD", "typeAhead", "SET_OF_CODES", "XUS", "9", "", List.of("Y:ALLOWED", "N:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("51.91", "PERFORM DEVICE CHECKING", "performDeviceChecking", "SET_OF_CODES", "XUS", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("52", "SECONDARY $I", "secondaryI", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "LAT SERVER NODE", "latServerNode", "STRING", "VMS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "LAT SERVER PORT", "latServerPort", "STRING", "VMS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "VMS DEVICE TYPE", "vmsDeviceType", "SET_OF_CODES", "VMS", "3", "", List.of("n:NOT SPOOLED", "y:YES SPOOLED", "m:HOSTSYNC/NOWRAP", "l:LAB INSTRUMENT", "w:NOWRAP", "p:PASTHRU/NOWRAP"), false));
    list.add(new FileManDD.FieldSpec("64", "LAT PORT SPEED", "latPortSpeed", "SET_OF_CODES", "VMS", "4", "", List.of("300:3", "1200:12", "2400:24", "4800:48", "9600:96", "19200:192"), false));
    list.add(new FileManDD.FieldSpec("65", "PRINT SERVER NAME OR ADDRESS", "printServerNameOrAddress", "STRING", "VMS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "TELNET PORT", "telnetPort", "NUMBER", "VMS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "REMOTE PRINTER NAME", "remotePrinterName", "STRING", "VMS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "WINDOWS NETWORK PRINTER NAME", "windowsNetworkPrinterName", "STRING", "WIN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "LAB LABEL PRINTER", "labLabelPrinter", "POINTER", "101", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PRIMARY MENU OPTION", "primaryMenuOption", "POINTER", "201", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("646", "BARCODE AVAIL", "barcodeAvail", "SET_OF_CODES", "646", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2007", "CURRENT UNSUCCESSFUL ATTEMPTS", "currentUnsuccessfulAttempts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "LAST SIGN-ON USER", "lastSignOnUser", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "PROHIBITED TIMES FOR SIGN-ON", "prohibitedTimesForSignOn", "STRING", "TIME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009.5", "USE TIMEOUT ON OPENS", "useTimeoutOnOpens", "SET_OF_CODES", "TIME", "3", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("2010", "OPEN TIMEOUT", "openTimeout", "NUMBER", "TIME", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18000", "NVS PASSOVER FLAG", "nvsPassoverFlag", "SET_OF_CODES", "NV", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_3_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(74);
    addFields_3_5_0(list);
    return new FileManDD.FileSchema("3.5", "DEVICE", "^%ZIS(1,", List.copyOf(list));
  }

  private static void addFields_3_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPOOL NUMBER", "spoolNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("a:Active", "o:Open", "r:Ready", "m:Message", "p:Printed"), false));
    list.add(new FileManDD.FieldSpec("3", "DATE INITIATED", "dateInitiated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USER", "user", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STARTED", "started", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRINTED", "printed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PAGE ATTRIBUTES", "pageAttributes", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NUMBER OF LINES", "numberOfLines", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SPOOL DATA", "spoolData", "POINTER", "0", "10", "3.519", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INCOMPLETE REPORT INDICATOR", "incompleteReportIndicator", "SET_OF_CODES", "0", "11", "", List.of("1:YES, REPORT IS INCOMPLETE"), false));
    list.add(new FileManDD.FieldSpec("21", "DEVICE'S", "deviceS", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OTHER AUTHORIZED USERS", "otherAuthorizedUsers", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_3_51_0(list);
    return new FileManDD.FileSchema("3.51", "SPOOL DOCUMENT", "^XMB(3.51,", List.copyOf(list));
  }

  private static void addFields_3_519_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY", "entry", "POINTER", "0", "1", "3.51", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TEXT", "text", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_519() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_3_519_0(list);
    return new FileManDD.FileSchema("3.519", "SPOOL DATA", "^XMBS(3.519,", List.copyOf(list));
  }

  private static void addFields_3_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AVAILABLE SLOTS", "availableSlots", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SLOTS IN USE", "slotsInUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_3_54_0(list);
    return new FileManDD.FileSchema("3.54", "RESOURCE", "^%ZISL(3.54,", List.copyOf(list));
  }

  private static void addFields_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATE", "state", "POINTER", "0", "2", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DISTRICT", "district", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SHORT NAME", "shortName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "VA TYPE CODE", "vaTypeCode", "SET_OF_CODES", "0", "6", "", List.of("MC:HOSP", "DM:DOM", "NH:NH", "RO:RO", "DP:DPC", "OI:OC-IND", "OM:OC-UNDER MMT", "OS:OC-SUB", "PC:PROTH", "PD:PDC", "RP:RPC", "CO:VACO"), false));
    list.add(new FileManDD.FieldSpec(".07", "REGION", "region", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "STREET ADDR. 1", "streetAddr1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "STREET ADDR. 2", "streetAddr2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "CITY", "city", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ZIP", "zip", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CONTACT", "contact", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ST. ADDR. 1 (MAILING)", "stAddr1Mailing", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ST. ADDR. 2 (MAILING)", "stAddr2Mailing", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "CITY (MAILING)", "cityMailing", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "STATE (MAILING)", "stateMailing", "POINTER", "4", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "ZIP (MAILING)", "zipMailing", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MULTI-DIVISION FACILITY", "multiDivisionFacility", "SET_OF_CODES", "DIV", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("N:National", "L:Local"), true));
    list.add(new FileManDD.FieldSpec("13", "FACILITY TYPE", "facilityType", "POINTER", "3", "1", "4.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ASSOCIATIONS", "associations", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.99", "NPI", "npi", "STRING", "NPI", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("42", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "NPISTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "TAXONOMY CODE", "taxonomyCode", "MULTIPLE", "TAXONOMY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ACOS HOSPITAL ID", "acosHospitalId", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "FACILITY DEA NUMBER", "facilityDeaNumber", "STRING", "DEA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "FACILITY DEA EXPIRATION DATE", "facilityDeaExpirationDate", "DATE_FM", "DEA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DOMAIN", "domain", "POINTER", "6", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "AGENCY CODE", "agencyCode", "SET_OF_CODES", "99", "5", "", List.of("V:VA", "AF:AIR FORCE", "I:IHS", "ARMY:ARMY", "N:NAVY", "O:OTHER", "E:EHR", "USCG:COAST GUARD"), false));
    list.add(new FileManDD.FieldSpec("96", "REPORTING STATION", "reportingStation", "POINTER", "99", "6", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "POINTER TO AGENCY", "pointerToAgency", "POINTER", "99", "7", "4.11", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "STATION NUMBER", "stationNumber", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "OFFICIAL VA NAME", "officialVaName", "STRING", "99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "INACTIVE FACILITY FLAG", "inactiveFacilityFlag", "SET_OF_CODES", "99", "4", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("102", "CERNER", "cerner", "SET_OF_CODES", "102", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "BILLING FACILITY NAME", "billingFacilityName", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "CURRENT LOCATION", "currentLocation", "SET_OF_CODES", "EC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "LOCATION TIMEZONE", "locationTimezone", "POINTER", "8", "1", "1.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("801", "COUNTRY", "country", "POINTER", "8", "2", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("802", "TIMEZONE EXCEPTION", "timezoneException", "SET_OF_CODES", "8", "3", "", List.of("0:SST Only"), false));
    list.add(new FileManDD.FieldSpec("999.1", "HISTORY", "history", "MULTIPLE", "999", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2514", "ASSIGNED NAMESPACE", "assignedNamespace", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9999", "IDENTIFIER", "identifier", "MULTIPLE", "9999", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(42);
    addFields_4_0(list);
    return new FileManDD.FileSchema("4", "INSTITUTION", "^DIC(4,", List.copyOf(list));
  }

  private static void addFields_4_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TITLE", "title", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("N:NATIONAL", "L:LOCAL"), false));
  }

  private static FileManDD.FileSchema buildSchema_4_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_4_1_0(list);
    return new FileManDD.FileSchema("4.1", "FACILITY TYPE", "^DIC(4.1,", List.copyOf(list));
  }

  private static void addFields_4_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AGENCY CODE", "agencyCode", "SET_OF_CODES", "0", "2", "", List.of("V:VA", "AF:AIR FORCE", "I:IHS", "ARMY:ARMY", "N:NAVY", "O:OTHER", "E:EHR", "USCG:COAST GUARD"), true));
  }

  private static FileManDD.FileSchema buildSchema_4_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_4_11_0(list);
    return new FileManDD.FileSchema("4.11", "AGENCY", "^DIC(4.11,", List.copyOf(list));
  }

  private static void addFields_4_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TIME ZONE", "timeZone", "POINTER", "0", "2", "4.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUBORDINATE DOMAIN", "subordinateDomain", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT", "parent", "POINTER", "0", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE CHRISTENED", "dateChristened", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.301", "NO-PURGE DAYS BUFFER", "noPurgeDaysBuffer", "NUMBER", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.302", "PURGE AUDIT", "purgeAudit", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.303", "AUTOMATIC INTEGRITY CHECK", "automaticIntegrityCheck", "SET_OF_CODES", ".12", "1", "", List.of("0:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("4.304", "WEEKDAY DAYS TO PURGE", "weekdayDaysToPurge", "NUMBER", "NOTOPURGE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SHOW INSTITUTION IN MAILMAN?", "showInstitutionInMailman", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("5.1", "MESSAGE ACTION DEFAULT", "messageActionDefault", "SET_OF_CODES", "0", "15", "", List.of("I:IGNORE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("5.11", "COPY LIMIT - RECIPIENTS", "copyLimitRecipients", "NUMBER", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.12", "COPY LIMIT - RESPONSES", "copyLimitResponses", "NUMBER", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.13", "COPY LIMIT - LINES", "copyLimitLines", "NUMBER", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRE INTRODUCTIONS?", "requireIntroductions", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("7.01", "FWD TEST MESSAGE TO POSTMASTER", "fwdTestMessageToPostmaster", "SET_OF_CODES", "FORWARD", "1", "", List.of("1:NO", "0:YES"), false));
    list.add(new FileManDD.FieldSpec("7.2", "BIG GROUP SIZE", "bigGroupSize", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "SHOW DUZ WHEN ADDRESS MESSAGE", "showDuzWhenAddressMessage", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.4", "SHOW ADDRESS ON USER LOOKUP", "showAddressOnUserLookup", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.5", "CPU (UCI,VOL) FOR FILER TO RUN", "cpuUciVolForFilerToRun", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.6", "FTP ADDRESS FOR BLOB <GET>", "ftpAddressForBlobGet", "STRING", "FTP-GET", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "FTP RECEIVE DIRECTORY", "ftpReceiveDirectory", "STRING", "DISK/VOL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.71", "FTP RECEIVE NETWORK LOCATION", "ftpReceiveNetworkLocation", "STRING", "FTPNETLOC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.711", "FTP RECEIVE DISK", "ftpReceiveDisk", "STRING", "FTPRCVDISK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.72", "FTP ADDRESS FOR BLOB RECEIVE", "ftpAddressForBlobReceive", "STRING", "FTP-RCV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.73", "FTP USERNAME", "ftpUsername", "STRING", "FTPUSER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.731", "FTP PASSWORD", "ftpPassword", "STRING", "FTPPWD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7999", "FTP NOTES", "ftpNotes", "WORD_PROCESSING", "FTP-NOTES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.11", "LPC CHECKSUM", "lpcChecksum", "STRING", "LPC", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.12", "TCP CHANNEL - MAXIMUM TO USE", "tcpChannelMaximumToUse", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.13", "STATS NORMALIZATION", "statsNormalization", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "LARGE MESSAGE REPORT LINES", "largeMessageReportLines", "NUMBER", "XMUT2-LINES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.15", "TCP/IP POLLER RUN FLAG", "tcpIpPollerRunFlag", "SET_OF_CODES", "0", "18", "", List.of("1:STOP RUNNING", "0:OKAY TO RUN"), false));
    list.add(new FileManDD.FieldSpec("8.2", "RECORD NETMAIL TRANSCRIPT?", "recordNetmailTranscript", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.21", "XMITS TILL ERROR MESSAGE", "xmitsTillErrorMessage", "NUMBER", "NETWORK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.22", "DNS AWARE", "dnsAware", "SET_OF_CODES", "NETWORK", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.23", "TCP/IP COMMUNICATIONS PROTOCOL", "tcpIpCommunicationsProtocol", "POINTER", "NETWORK", "3", "3.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.24", "TCP/IP TRANSMISSION SCRIPT", "tcpIpTransmissionScript", "POINTER", "NETWORK", "4", "4.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.25", "TCP/IP DEVICE", "tcpIpDevice", "STRING", "NETWORK", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "NETWORK - MAX LINES SEND", "networkMaxLinesSend", "NUMBER", "NETWORK-LIMIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.31", "NETWORK - MAX LINES RECEIVE", "networkMaxLinesReceive", "NUMBER", "NETWORK-LIMIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.32", "NETWORK - BLOCK SIZE RECEIVE", "networkBlockSizeReceive", "SET_OF_CODES", "NETWORK-LIMIT", "3", "", List.of("A:255", "B:512"), false));
    list.add(new FileManDD.FieldSpec("8.4", "DIRECTORY REQUEST FLAG", "directoryRequestFlag", "SET_OF_CODES", "8.4", "1", "", List.of("0:Requests will NOT be granted.", "1:Requests will be granted."), false));
    list.add(new FileManDD.FieldSpec("10", "IN-BASKET-PURGE DAYS", "inBasketPurgeDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "IN-BASKET-PURGE TYPE", "inBasketPurgeType", "SET_OF_CODES", ".15", "1", "", List.of("0:IN BASKET ONLY", "1:ALL BASKETS"), false));
    list.add(new FileManDD.FieldSpec("10.03", "DATE PURGE CUTOFF DAYS", "datePurgeCutoffDays", "NUMBER", ".18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "DATE PURGE GRACE PERIOD", "datePurgeGracePeriod", "NUMBER", ".18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "BACKGROUND FILER HANG TIME", "backgroundFilerHangTime", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "BACKGROUND FILER RUN FLAG", "backgroundFilerRunFlag", "SET_OF_CODES", "0", "16", "", List.of("1:STOP RUNNING", "0:OKAY TO RUN"), false));
    list.add(new FileManDD.FieldSpec("10.3", "BACKGROUND FILER RUN PRIORITY", "backgroundFilerRunPriority", "NUMBER", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "P-MESSAGE LINE LIMIT", "pMessageLineLimit", "NUMBER", ".16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "MAX DIGITS FOR MESSAGE NUMBER", "maxDigitsForMessageNumber", "NUMBER", ".17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FORWARD PRIORITY MAIL TO GROUP", "forwardPriorityMailToGroup", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "DROP OUT OF RESTRICTED GROUP", "dropOutOfRestrictedGroup", "SET_OF_CODES", "2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("23", "TITLE SOURCE", "titleSource", "SET_OF_CODES", "0", "11", "", List.of("S:SIGNATURE BLOCK TITLE", "T:TITLE"), false));
    list.add(new FileManDD.FieldSpec("31", "AUTO-FORWARD LIMITED?", "autoForwardLimited", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.1", "AUTO-FORWARD APPROVED SITE", "autoForwardApprovedSite", "MULTIPLE", "3.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.2", "AUTO-FORWARD WAIVER SITE", "autoForwardWaiverSite", "MULTIPLE", "3.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PREVENT MESSAGE RELAY?", "preventMessageRelay", "SET_OF_CODES", "4", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "MY DOMAINS", "myDomains", "MULTIPLE", "4.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LIMITED BROADCAST", "limitedBroadcast", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LIMITED BROADCAST DEFAULT", "limitedBroadcastDefault", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "NO-PURGE DAYS BUFFER (LOCAL)", "noPurgeDaysBufferLocal", "NUMBER", ".14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "FAX ENABLED", "faxEnabled", "SET_OF_CODES", "0", "19", "", List.of("0:no", "1:yes"), false));
    list.add(new FileManDD.FieldSpec("217", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "XUS", "17", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("241", "BACKGROUND MESSAGE DELIVERERS", "backgroundMessageDeliverers", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "BACKGROUND RESPONSE DELIVERERS", "backgroundResponseDeliverers", "STRING", "6", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(68);
    addFields_4_3_0(list);
    return new FileManDD.FileSchema("4.3", "MAILMAN SITE PARAMETERS", "^XMB(1,", List.copyOf(list));
  }

  private static void addFields_40_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_40_5_0(list);
    return new FileManDD.FileSchema("40.5", "HOLIDAY", "^HOLIDAY(", List.copyOf(list));
  }

  private static void addFields_6_666_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME CREATED", "dateTimeCreated", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "USER'S SECID", "userSSecid", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER'S FIRST NAME", "userSFirstName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "USER'S LAST NAME", "userSLastName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SAML TOKEN", "samlToken", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "SAML TOKEN HASH", "samlTokenHash", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ERROR MESSAGE FROM API", "errorMessageFromApi", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ERROR MESSAGE FROM RSA", "errorMessageFromRsa", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "OTHER MESSAGE", "otherMessage", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RPC BROKER CONTEXT", "rpcBrokerContext", "POINTER", "5", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CLIENT IP ADDRESS", "clientIpAddress", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SERVER IP ADDRESS", "serverIpAddress", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "LOGIN METHOD", "loginMethod", "SET_OF_CODES", "5", "4", "", List.of("R:RPC BROKER", "S:SSH (ROLL-N-SCROLL)", "V:VISTALINK", "H:HL7", "B:BROKER SECURITY ENHANCEMENT"), false));
    list.add(new FileManDD.FieldSpec("34", "SAML TOKEN REUSE COUNT", "samlTokenReuseCount", "NUMBER", "5", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6_666() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_6_666_0(list);
    return new FileManDD.FileSchema("6.666", "KERNEL PKI LOGS", "^XULOGS(6.666,", List.copyOf(list));
  }

  private static void addFields_8932_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PROVIDER TYPE", "providerType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "PROVIDER TYPE CODE", "providerTypeCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CLASSIFICATION", "classification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "CLASSIFICATION CODE", "classificationCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AREA OF SPECIALIZATION", "areaOfSpecialization", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "AREA OF SPECIALIZATION CODE", "areaOfSpecializationCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("a:Active", "i:Inactive"), false));
    list.add(new FileManDD.FieldSpec("4", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA CODE", "vaCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "X12 CODE", "x12Code", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "reserved", "reserved", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SPECIALTY CODE", "specialtyCode", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEFINITION", "definition", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90002", "INDIVIDUAL/NON", "individualNon", "SET_OF_CODES", "90002", "2", "", List.of("I:INDIVIDUAL", "N:NON-INDIVIDUAL"), false));
  }

  private static FileManDD.FileSchema buildSchema_8932_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_8932_1_0(list);
    return new FileManDD.FileSchema("8932.1", "PERSON CLASS", "^USC(8932.1,", List.copyOf(list));
  }

  private static void addFields_8932_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8932_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_8932_2_0(list);
    return new FileManDD.FileSchema("8932.2", "PROGRAM OF STUDY", "^USC(8932.2,", List.copyOf(list));
  }

  private static void addFields_8980_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME LAST ACCESSED", "dateTimeLastAccessed", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Replace File Name", "replaceFileName", "SET_OF_CODES", "0", "3", "", List.of("n:NO", "y:YES"), true));
    list.add(new FileManDD.FieldSpec("3", "KERMIT transfer mode", "kermitTransferMode", "SET_OF_CODES", "0", "4", "", List.of("0:IMAGE", "1:DATA", "2:TEXT"), true));
    list.add(new FileManDD.FieldSpec("4", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "Want to edit the data?", "wantToEditTheData", "SET_OF_CODES", "0", "6", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "ACCESS ALLOWED TO USER", "accessAllowedToUser", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATA", "data", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8980() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_8980_0(list);
    return new FileManDD.FileSchema("8980", "KERMIT HOLDING", "^DIZ(8980,", List.copyOf(list));
  }

  private static void addFields_8980_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIZE OF SIG.", "sizeOfSig", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USER", "user", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATA FILE", "dataFile", "POINTER", "0", "4", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "FILEDATE", "filedate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SIGNATURE", "signature", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8980_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8980_2_0(list);
    return new FileManDD.FileSchema("8980.2", "PKI Digital Signatures", "^XUSSPKI(8980.2,", List.copyOf(list));
  }

  private static void addFields_8980_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEEN BY CLIENT", "seenByClient", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DT LAST SENT TO SERVER", "dtLastSentToServer", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8980_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8980_22_0(list);
    return new FileManDD.FileSchema("8980.22", "PKI CRL URLS", "^XUSSPKI(8980.22,", List.copyOf(list));
  }

  private static void addFields_8991_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VERSION DATE/TIME", "versionDateTime", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8991_0(list);
    return new FileManDD.FileSchema("8991", "XTV ROUTINE CHANGES", "^XTV(8991,", List.copyOf(list));
  }

  private static void addFields_8991_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE INCLUDED IN PACKAGE", "fileIncludedInPackage", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NAMESPACE INCLUDED IN PACKAGE", "namespaceIncludedInPackage", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8991_19_0(list);
    return new FileManDD.FileSchema("8991.19", "XTV VERIFICATION PACKAGE", "^XTV(8991.19,", List.copyOf(list));
  }

  private static void addFields_8991_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "8991.19", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE RECORDED", "dateRecorded", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8991_2_0(list);
    return new FileManDD.FileSchema("8991.2", "XTV GLOBAL CHANGES", "^XTV(8991.2,", List.copyOf(list));
  }

  private static void addFields_9_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HEADER", "header", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RELATED FRAME", "relatedFrame", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "Want to LOAD KEYWORDS (Y/N)?", "wantToLoadKeywordsYN", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INVOKED BY ROUTINE", "invokedByRoutine", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "AUTHOR", "author", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EDITOR", "editor", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DATE LAST UPDATED", "dateLastUpdated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "ENTRY EXECUTE STATEMENT", "entryExecuteStatement", "STRING", "10.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "EXIT EXECUTE STATEMENT", "exitExecuteStatement", "STRING", "10.2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_9_2_0(list);
    return new FileManDD.FileSchema("9.2", "HELP FRAME", "^DIC(9.2,", List.copyOf(list));
  }

  private static void addFields_9_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREFIX", "prefix", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FILE", "file", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRINT TEMPLATE", "printTemplate", "MULTIPLE", "DIPT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INPUT TEMPLATE", "inputTemplate", "MULTIPLE", "DIE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SORT TEMPLATE", "sortTemplate", "MULTIPLE", "DIBT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "SCREEN TEMPLATE (FORM)", "screenTemplateForm", "MULTIPLE", "DIST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "*MENU", "menu", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEVELOPER (PERSON/SITE)", "developerPersonSite", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.6", "*LOWEST FILE NUMBER", "lowestFileNumber", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*HIGHEST FILE NUMBER", "highestFileNumber", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "DEVELOPMENT ISC", "developmentIsc", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.3", "CLASS", "classVal", "SET_OF_CODES", "7", "3", "", List.of("I:National", "II:Inactive", "III:Local"), false));
    list.add(new FileManDD.FieldSpec("13", "CURRENT VERSION", "currentVersion", "STRING", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADDITIONAL PREFIXES", "additionalPrefixes", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AFFECTS RECORD MERGE", "affectsRecordMerge", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "VERSION", "version", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "ENVIRONMENT CHECK ROUTINE", "environmentCheckRoutine", "STRING", "PRE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913.5", "ENVIRONMENT CHECK DONE DATE", "environmentCheckDoneDate", "DATE_FM", "PRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "POST-INITIALIZATION ROUTINE", "postInitializationRoutine", "STRING", "INIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914.5", "POST-INIT COMPLETION DATE", "postInitCompletionDate", "DATE_FM", "INIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "PRE-INIT AFTER USER COMMIT", "preInitAfterUserCommit", "STRING", "INI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916.5", "PRE-INIT COMPLETION DATE", "preInitCompletionDate", "DATE_FM", "INI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "EXCLUDED NAME SPACE", "excludedNameSpace", "MULTIPLE", "EX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1938", "MAIL GROUP", "mailGroup", "POINTER", "MG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1944", "*BULLETINS", "bulletins", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1945", "*SECURITY KEYS", "securityKeys", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1946", "*OPTIONS", "options", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15007", "SYNONYM", "synonym", "MULTIPLE", "15007", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_9_4_0(list);
    return new FileManDD.FileSchema("9.4", "PACKAGE", "^DIC(9.4,", List.copyOf(list));
  }

  private static void addFields_9_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("PK:PACKAGE", "R:ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("1.2", "SIZE (BYTES)", "sizeBytes", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "DATE OF %INDEX RUN", "dateOfIndexRun", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "RSUM VALUE", "rsumValue", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "RSUM DATE", "rsumDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "BRIEF DESCRIPTION", "briefDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PARAMETERS (IN/OUT)", "parametersInOut", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TAG", "tag", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CHECKSUM REPORT", "checksumReport", "SET_OF_CODES", "6", "1", "", List.of("0:Local - don't report", "1:Local - report", "2:National - report", "3:National - Deleted or NOT tracked"), false));
    list.add(new FileManDD.FieldSpec("6.1", "LOCALLY MODIFIED", "locallyModified", "SET_OF_CODES", "6", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.2", "DELETED BY PATCH", "deletedByPatch", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "CHECKSUM DATE", "checksumDate", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CHECKSUM VALUE", "checksumValue", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "PATCH LIST AT CHECKSUM TIME", "patchListAtChecksumTime", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "KIDS INSTALL DATE", "kidsInstallDate", "DATE_FM", "4.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PATCH", "patch", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEV PATCH", "devPatch", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ROUTINE INVOKED", "routineInvoked", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "INVOKED BY", "invokedBy", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VARIABLES", "variables", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "GLOBALS", "globals", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "EDIT HISTORY", "editHistory", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6000", "SIZE (BYTES)", "sizeBytes2", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_9_8_0(list);
    return new FileManDD.FileSchema("9.8", "ROUTINE", "^DIC(9.8,", List.copyOf(list));
  }

  private static void addFields_9_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATCH NAME", "patchName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE OF RECEIPT", "dateOfReceipt", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY", "priority", "SET_OF_CODES", "0", "3", "", List.of("m:MANDATORY", "e:EMERGENCY"), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT PACKAGE", "parentPackage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PACKAGE VERSION", "packageVersion", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PATCH SUBJECT", "patchSubject", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INSTALL NAME", "installName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COMPLIANCE DATE", "complianceDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE INSTALLED", "dateInstalled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INSTALLED BY", "installedBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NON-KIDS PATCH?", "nonKidsPatch", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "NON-KIDS INSTALL DATE", "nonKidsInstallDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NON-KIDS PATCH COMPLETED BY", "nonKidsPatchCompletedBy", "POINTER", "0", "12", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_9_9_0(list);
    return new FileManDD.FileSchema("9.9", "PATCH MONITOR", "^XPD(9.9,", List.copyOf(list));
  }

  private static void addFields_9_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAIL GROUPS", "mailGroups", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NUMBER OF DAYS TO KEEP DATA", "numberOfDaysToKeepData", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DELETE INSTALLED PATCHES?", "deleteInstalledPatches", "SET_OF_CODES", "0", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("4", "REPORTING GROUP", "reportingGroup", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_9_95_0(list);
    return new FileManDD.FileSchema("9.95", "PATCH MONITOR PARAMETER", "^XPD(9.95,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String type,
      Double sizeBytes,
      String dateOfIndexRun,
      Double rsumValue,
      String rsumDate,
      String checksumReport,
      String locallyModified,
      String deletedByPatch,
      String checksumDate,
      String checksumValue,
      String patchListAtChecksumTime,
      String kidsInstallDate,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "9.8",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4.1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, type);
      if (sizeBytes != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(sizeBytes));
      if (dateOfIndexRun != null && !dateOfIndexRun.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dateOfIndexRun);
      if (rsumValue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(rsumValue));
      if (rsumDate != null && !rsumDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, rsumDate);
      if (checksumReport != null && !checksumReport.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(1, checksumReport);
      if (locallyModified != null && !locallyModified.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(2, locallyModified);
      if (deletedByPatch != null && !deletedByPatch.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(3, deletedByPatch);
      if (checksumDate != null && !checksumDate.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(1, checksumDate);
      if (checksumValue != null && !checksumValue.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(2, checksumValue);
      if (patchListAtChecksumTime != null && !patchListAtChecksumTime.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(3, patchListAtChecksumTime);
      if (kidsInstallDate != null && !kidsInstallDate.isEmpty()) byNode.computeIfAbsent("4.1", k -> new LinkedHashMap<>()).put(1, kidsInstallDate);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

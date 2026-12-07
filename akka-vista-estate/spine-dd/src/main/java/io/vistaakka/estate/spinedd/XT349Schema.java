package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XT | Name: TOOLKIT | ^DIC(9.4) IEN: 349 | Tier: retire
 *   Owned FileMan Files: 32 (32 with live ^DD schemas, 346 total ^DD fields)
 */
public final class XT349Schema {
  private XT349Schema() {}

  public static final String PRIMARY_FILE_NUM = "8989.5";
  public static final int DD_FILES_TYPED = 32;
  public static final int DD_FIELDS_TYPED = 346;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("15", buildSchema_15());
    map.put("15.1", buildSchema_15_1());
    map.put("15.4", buildSchema_15_4());
    map.put("390.1", buildSchema_390_1());
    map.put("390.2", buildSchema_390_2());
    map.put("8933.1", buildSchema_8933_1());
    map.put("8980", buildSchema_8980());
    map.put("8984.1", buildSchema_8984_1());
    map.put("8984.2", buildSchema_8984_2());
    map.put("8984.3", buildSchema_8984_3());
    map.put("8984.4", buildSchema_8984_4());
    map.put("8985.1", buildSchema_8985_1());
    map.put("8989.2", buildSchema_8989_2());
    map.put("8989.3", buildSchema_8989_3());
    map.put("8989.5", buildSchema_8989_5());
    map.put("8989.51", buildSchema_8989_51());
    map.put("8989.518", buildSchema_8989_518());
    map.put("8989.52", buildSchema_8989_52());
    map.put("8991", buildSchema_8991());
    map.put("8991.19", buildSchema_8991_19());
    map.put("8991.2", buildSchema_8991_2());
    map.put("8991.5", buildSchema_8991_5());
    map.put("8991.6", buildSchema_8991_6());
    map.put("8991.7", buildSchema_8991_7());
    map.put("8991.8", buildSchema_8991_8());
    map.put("8991.9", buildSchema_8991_9());
    map.put("8992", buildSchema_8992());
    map.put("8992.1", buildSchema_8992_1());
    map.put("8992.2", buildSchema_8992_2());
    map.put("8992.3", buildSchema_8992_3());
    map.put("8992.7", buildSchema_8992_7());
    map.put("8992.8", buildSchema_8992_8());
    return Map.copyOf(map);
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

  private static void addFields_15_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MERGED FROM", "mergedFrom", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MERGED TO", "mergedTo", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE MERGED", "dateMerged", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FROM FILE#", "fromFile", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TO FILE#", "toFile", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POINTERS CHANGED", "pointersChanged", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_15_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_15_4_0(list);
    return new FileManDD.FileSchema("15.4", "MERGE IMAGES", "^XDRM(", List.copyOf(list));
  }

  private static void addFields_390_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TASK NUMBER", "taskNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE", "file", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FIELD", "field", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "GLOBAL ROOT", "globalRoot", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NODE", "node", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PIECE", "piece", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("11:MARITAL", "13:RELIGION"), true));
    list.add(new FileManDD.FieldSpec(".08", "LAST ENTRY PROCESSED", "lastEntryProcessed", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE/TIME FINISHED", "dateTimeFinished", "DATE_FM", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_390_1_0(list);
    return new FileManDD.FileSchema("390.1", "MARITAL/RELIGION CONVERSION", "^XTMP(\"DGTMP\",390.1,", List.copyOf(list));
  }

  private static void addFields_390_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("11:MARITAL STATUS", "13:RELIGION"), true));
    list.add(new FileManDD.FieldSpec(".03", "STANDARD?", "standard", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".04", "RELIGION", "religion", "POINTER", "0", "4", "13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MARITAL STATUS", "maritalStatus", "POINTER", "0", "5", "11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "STANDARD RELIGION", "standardReligion", "POINTER", "0", "6", "13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STANDARD MARITAL STATUS", "standardMaritalStatus", "POINTER", "0", "7", "11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NEW STANDARD ENTRY?", "newStandardEntry", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "COUNT", "count", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ENTRY", "entry", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CONVERT", "convert", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_390_2_0(list);
    return new FileManDD.FileSchema("390.2", "MARITAL/RELIGION MAPPING", "^XTMP(\"DGTMP\",390.2,", List.copyOf(list));
  }

  private static void addFields_8933_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODIFICATION DATE", "modificationDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REQUIRES TRANSMISSION", "requiresTransmission", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "LAST TRANSMITTED DATE/TIME", "lastTransmittedDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FIELD(S) MODIFIED", "fieldSModified", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8933_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8933_1_0(list);
    return new FileManDD.FileSchema("8933.1", "NEW PERSON FIELD MONITOR", "^XTV(8933.1,", List.copyOf(list));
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

  private static void addFields_8984_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY", "entry", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED FILE", "associatedFile", "POINTER", "0", "4", "1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8984_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8984_1_0(list);
    return new FileManDD.FileSchema("8984.1", "LOCAL KEYWORD", "^XT(8984.1,", List.copyOf(list));
  }

  private static void addFields_8984_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FREQUENTLY USED NARRATIVE", "frequentlyUsedNarrative", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY", "entry", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8984_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8984_2_0(list);
    return new FileManDD.FileSchema("8984.2", "LOCAL SHORTCUT", "^XT(8984.2,", List.copyOf(list));
  }

  private static void addFields_8984_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERM", "term", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ASSOCIATED FILE", "associatedFile", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8984_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8984_3_0(list);
    return new FileManDD.FileSchema("8984.3", "LOCAL SYNONYM", "^XT(8984.3,", List.copyOf(list));
  }

  private static void addFields_8984_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY PROTOCOL", "displayProtocol", "STRING", "1", "E1,20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INDEX", "index", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8984_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8984_4_0(list);
    return new FileManDD.FileSchema("8984.4", "LOCAL LOOKUP", "^XT(8984.4,", List.copyOf(list));
  }

  private static void addFields_8985_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NUMBER", "fileNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FIELD NUMBER", "fieldNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INTERNAL REFERENCE", "internalReference", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8985_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8985_1_0(list);
    return new FileManDD.FileSchema("8985.1", "XTID VUID FOR SET OF CODES", "^XTID(8985.1,", List.copyOf(list));
  }

  private static void addFields_8989_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT", "defaultVal", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REPLACEMENT", "replacement", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8989_2_0(list);
    return new FileManDD.FileSchema("8989.2", "KERNEL PARAMETERS", "^XTV(8989.2,", List.copyOf(list));
  }

  private static void addFields_8989_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IRM MAIL GROUP", "irmMailGroup", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "AFTER HOURS MAIL GROUP", "afterHoursMailGroup", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MIXED OS", "mixedOs", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:VMS/Linux"), false));
    list.add(new FileManDD.FieldSpec(".07", "LOCAL TMP", "localTmp", "SET_OF_CODES", "0", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("9", "AGENCY CODE", "agencyCode", "SET_OF_CODES", "0", "8", "", List.of("V:VA", "AF:AIR FORCE", "I:IHS", "ARMY:ARMY", "N:NAVY", "O:OTHER", "E:EHR", "USCG:COAST GUARD"), false));
    list.add(new FileManDD.FieldSpec("9.8", "ROUTINE MONITORING", "routineMonitoring", "SET_OF_CODES", "RM", "1", "", List.of("n:No", "a:All", "s:Selected"), false));
    list.add(new FileManDD.FieldSpec("9.81", "ROUTINE N-SPACE TO MONITOR", "routineNSpaceToMonitor", "MULTIPLE", "RM1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTO-GENERATE ACCESS CODES", "autoGenerateAccessCodes", "SET_OF_CODES", "3", "1", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("11.2", "AUTO-GENERATE VERIFY CODES", "autoGenerateVerifyCodes", "SET_OF_CODES", "3", "3", "", List.of("n:No", "y:Yes"), false));
    list.add(new FileManDD.FieldSpec("12", "USER CHARACTERISTICS TEMPLATE", "userCharacteristicsTemplate", "POINTER", "3", "2", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACADEMIC AFFILIATION WAIVER", "academicAffiliationWaiver", "SET_OF_CODES", "3", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("19", "OPTION AUDIT", "optionAudit", "SET_OF_CODES", "19", "1", "", List.of("n:NO AUDIT", "a:ALL OPTIONS AUDITED", "s:SPECIFIC OPTIONS AUDITED", "u:USERS AUDITED"), false));
    list.add(new FileManDD.FieldSpec("19.1", "OPTION TO AUDIT", "optionToAudit", "MULTIPLE", "19.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "NAMESPACE TO AUDIT", "namespaceToAudit", "MULTIPLE", "19.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.3", "USER TO AUDIT", "userToAudit", "MULTIPLE", "19.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "INITIATE AUDIT", "initiateAudit", "DATE_FM", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "TERMINATE AUDIT", "terminateAudit", "DATE_FM", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "NEW PERSON IDENTIFIERS", "newPersonIdentifiers", "STRING", "NPI", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "CCOW TOKEN TIMEOUT", "ccowTokenTimeout", "NUMBER", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "MAX SPOOL LINES PER USER", "maxSpoolLinesPerUser", "NUMBER", "SPL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.2", "MAX SPOOL DOCUMENTS PER USER", "maxSpoolDocumentsPerUser", "NUMBER", "SPL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.3", "MAX SPOOL DOCUMENT LIFE-SPAN", "maxSpoolDocumentLifeSpan", "NUMBER", "SPL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ALPHA/BETA TEST PACKAGE", "alphaBetaTestPackage", "MULTIPLE", "ABPKG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ALPHA,BETA TEST OPTION", "alphaBetaTestOption", "MULTIPLE", "ABOPT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "VOLUME SET", "volumeSet", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DNS IP", "dnsIp", "STRING", "DNS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.1", "PKI Server", "pkiServer", "STRING", "IP1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PATH TO MWAPI BITMAPS", "pathToMwapiBitmaps", "STRING", "101", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.1", "SECURITY TOKEN SERVICE", "securityTokenService", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.2", "ORGANIZATION", "organization", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.3", "ORGANIZATION ID", "organizationId", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "DEFAULT # OF ATTEMPTS", "defaultOfAttempts", "NUMBER", "XUS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "DEFAULT LOCK-OUT TIME", "defaultLockOutTime", "NUMBER", "XUS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "DEFAULT MULTIPLE SIGN-ON", "defaultMultipleSignOn", "SET_OF_CODES", "XUS", "4", "", List.of("0:NO", "1:YES", "2:Only one IP"), false));
    list.add(new FileManDD.FieldSpec("205", "ASK DEVICE TYPE AT SIGN-ON", "askDeviceTypeAtSignOn", "SET_OF_CODES", "XUS", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("206", "DEFAULT AUTO-MENU", "defaultAutoMenu", "SET_OF_CODES", "XUS", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("207", "DEFAULT LANGUAGE", "defaultLanguage", "POINTER", "XUS", "7", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "DEFAULT TYPE-AHEAD", "defaultTypeAhead", "SET_OF_CODES", "XUS", "9", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("210", "DEFAULT TIMED-READ (SECONDS)", "defaultTimedReadSeconds", "NUMBER", "XUS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "BYPASS DEVICE LOCK-OUT", "bypassDeviceLockOut", "SET_OF_CODES", "XUS", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("212", "RESERVED", "reserved", "SET_OF_CODES", "XUS", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("212.1", "DEVICE TO AUDIT", "deviceToAudit", "MULTIPLE", "8989.33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.5", "FAILED ACCESS ATTEMPT AUDIT", "failedAccessAttemptAudit", "SET_OF_CODES", "XUS", "14", "", List.of("A:ALL DEVICES/NO TEXT RECORDED", "D:SPECIFIED DEVICES/NO TEXT RECORDED", "AR:ALL DEVICES/TEXT RECORDED", "DR:SPECIFIED DEVICES/TEXT RECORDED", "N:NO AUDIT"), false));
    list.add(new FileManDD.FieldSpec("213", "RESERVED", "reserved2", "SET_OF_CODES", "XUS", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("214", "LIFETIME OF VERIFY CODE", "lifetimeOfVerifyCode", "NUMBER", "XUS", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("216", "INTERACTIVE USER'S PRIORITY", "interactiveUserSPriority", "NUMBER", "XUS", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "XUS", "17", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("218", "DEFAULT AUTO SIGN-ON", "defaultAutoSignOn", "SET_OF_CODES", "XUS", "18", "", List.of("0:No", "1:Yes", "d:Disabled"), false));
    list.add(new FileManDD.FieldSpec("219", "DEFAULT MULTIPLE SIGN-ON LIMIT", "defaultMultipleSignOnLimit", "NUMBER", "XUS", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "STRICT TOKEN VALIDATION", "strictTokenValidation", "SET_OF_CODES", "XUS", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "SIGN-ON LOG RETENTION", "signOnLogRetention", "NUMBER", "XUS", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "SERVER URL", "serverUrl", "MULTIPLE", "URL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "BROKER ACTIVITY TIMEOUT", "brokerActivityTimeout", "NUMBER", "XWB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "GUI POST SIGN-ON", "guiPostSignOn", "SET_OF_CODES", "XWB", "2", "", List.of("0:Don't Send/Show", "1:Send/Show"), false));
    list.add(new FileManDD.FieldSpec("240", "INTRO MESSAGE", "introMessage", "WORD_PROCESSING", "INTRO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "POST SIGN-IN MESSAGE", "postSignInMessage", "WORD_PROCESSING", "POST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "PEER SYSTEMS", "peerSystems", "STRING", "PEER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "LOG RESOURCE USAGE?", "logResourceUsage", "SET_OF_CODES", "XUCP", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("320", "PRIMARY HFS DIRECTORY", "primaryHfsDirectory", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320.2", "SECONDARY HFS DIRECTORY", "secondaryHfsDirectory", "STRING", "DEV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321.01", "FACILITY ISO", "facilityIso", "POINTER", "321", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("321.02", "FACILITY CIO", "facilityCio", "POINTER", "321", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.1", "IP SECURITY ON", "ipSecurityOn", "SET_OF_CODES", "405", "1", "", List.of("n:No", "y:Yes"), false));
    list.add(new FileManDD.FieldSpec("405.12", "FAILED ATTEMPTS LIMIT - IRM", "failedAttemptsLimitIrm", "NUMBER", "405", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.13", "FAILED ATTEMPTS LIMIT - AOD", "failedAttemptsLimitAod", "NUMBER", "405", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.14", "USER LOCKING", "userLocking", "SET_OF_CODES", "405", "4", "", List.of("n:No", "y:Yes"), false));
    list.add(new FileManDD.FieldSpec("405.15", "LAST RUN FAILED ATTEMPTS CHECK", "lastRunFailedAttemptsCheck", "DATE_FM", "405", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.16", "DEFAULT TS SLACK", "defaultTsSlack", "NUMBER", "405", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.17", "KEEP THRESHOLD", "keepThreshold", "NUMBER", "405", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.18", "TOTAL COUNT INCREASE", "totalCountIncrease", "NUMBER", "405", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405.2", "TERMINAL SERVER IP", "terminalServerIp", "MULTIPLE", "405.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "PRODUCTION", "production", "SET_OF_CODES", "SID", "1", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("502", "System ID", "systemId", "STRING", "SID", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SID LAST CHECKED", "sidLastChecked", "DATE_FM", "SID", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "LOGICAL DISK NAME", "logicalDiskName", "STRING", "SID", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "PHYSICAL DISK", "physicalDisk", "STRING", "SID", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520.1", "ERROR LIMIT", "errorLimit", "NUMBER", "ZTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520.2", "SEND ERROR SUMMARY", "sendErrorSummary", "SET_OF_CODES", "ZTER", "2", "", List.of("0:No", "1:Yes"), false));
  }

  private static void addFields_8989_3_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("520.3", "KEEP ERROR TRAP", "keepErrorTrap", "NUMBER", "ZTER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520.4", "KEEP ERROR SUMMARY", "keepErrorSummary", "NUMBER", "ZTER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("666", "LOG MODIFIED SAML TOKENS", "logModifiedSamlTokens", "SET_OF_CODES", "PKI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("667", "DEFAULT TLS SERVER CONFIG.", "defaultTlsServerConfig", "STRING", "667", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("875", "NEW PERSON FIELD MONITOR PURGE", "newPersonFieldMonitorPurge", "NUMBER", "875", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "New Person Enumeration Started", "newPersonEnumerationStarted", "DATE_FM", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "PAID Enumeration Started", "paidEnumerationStarted", "DATE_FM", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "New Person Enumeration Finish", "newPersonEnumerationFinish", "DATE_FM", "MPI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "PAID Enumeration Finish", "paidEnumerationFinish", "DATE_FM", "MPI", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(89);
    addFields_8989_3_0(list);
    addFields_8989_3_1(list);
    return new FileManDD.FileSchema("8989.3", "KERNEL SYSTEM PARAMETERS", "^XTV(8989.3,", List.copyOf(list));
  }

  private static void addFields_8989_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTITY", "entity", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARAMETER", "parameter", "POINTER", "0", "2", "8989.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INSTANCE", "instance", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VALUE", "value", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "WORD PROCESSING TEXT", "wordProcessingText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "M CODE", "mCode", "STRING", "3", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8989_5_0(list);
    return new FileManDD.FileSchema("8989.5", "PARAMETERS", "^XTV(8989.5,", List.copyOf(list));
  }

  private static void addFields_8989_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MULTIPLE VALUED", "multipleValued", "SET_OF_CODES", "0", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".04", "INSTANCE TERM", "instanceTerm", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VALUE TERM", "valueTerm", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROHIBIT EDITING", "prohibitEditing", "SET_OF_CODES", "0", "6", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("1.1", "VALUE DATA TYPE", "valueDataType", "SET_OF_CODES", "1", "1", "", List.of("D:date/time", "F:free text", "N:numeric", "S:set of codes", "Y:yes/no", "P:pointer", "W:word processing", "M:M code", "C:constant"), false));
    list.add(new FileManDD.FieldSpec("1.2", "VALUE DOMAIN", "valueDomain", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "VALUE HELP", "valueHelp", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VALUE VALIDATION CODE", "valueValidationCode", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VALUE SCREEN CODE", "valueScreenCode", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "KEYWORD", "keyword", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "INSTANCE DATA TYPE", "instanceDataType", "SET_OF_CODES", "6", "1", "", List.of("D:date/time", "F:free text", "N:numeric", "S:set of codes", "Y:yes/no", "P:pointer"), false));
    list.add(new FileManDD.FieldSpec("6.2", "INSTANCE DOMAIN", "instanceDomain", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "INSTANCE HELP", "instanceHelp", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INSTANCE VALIDATION CODE", "instanceValidationCode", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INSTANCE SCREEN CODE", "instanceScreenCode", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DESCRIPTION", "description", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ALLOWABLE ENTITIES", "allowableEntities", "MULTIPLE", "30", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_8989_51_0(list);
    return new FileManDD.FileSchema("8989.51", "PARAMETER DEFINITION", "^XTV(8989.51,", List.copyOf(list));
  }

  private static void addFields_8989_518_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "FILE NUMBER", "fileNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PREFIX", "prefix", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MIXED CASE NAME", "mixedCaseName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_518() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8989_518_0(list);
    return new FileManDD.FileSchema("8989.518", "PARAMETER ENTITY", "^XTV(8989.518,", List.copyOf(list));
  }

  private static void addFields_8989_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USE ENTITY FROM", "useEntityFrom", "POINTER", "0", "3", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "USE INSTANCE FROM", "useInstanceFrom", "POINTER", "0", "4", "8989.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PARAMETERS", "parameters", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8989_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8989_52_0(list);
    return new FileManDD.FileSchema("8989.52", "PARAMETER TEMPLATE", "^XTV(8989.52,", List.copyOf(list));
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

  private static void addFields_8991_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ROUTINE", "routine", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ERROR TEXT", "errorText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "OPTION IN USE", "optionInUse", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATE OF ERROR", "dateOfError", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8991_5_0(list);
    return new FileManDD.FileSchema("8991.5", "XQAB ERRORS LOGGED", "^XTV(8991.5,", List.copyOf(list));
  }

  private static void addFields_8991_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EDITED BY", "editedBy", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FIELD EDITED", "fieldEdited", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ORIGINAL DATA", "originalData", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "EDITED DATA", "editedData", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME EDITED", "dateTimeEdited", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "FILE EDITED", "fileEdited", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DEA NUMBER", "deaNumber", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_8991_6_0(list);
    return new FileManDD.FileSchema("8991.6", "XUEPCS DATA", "^XTV(8991.6,", List.copyOf(list));
  }

  private static void addFields_8991_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EDITED BY", "editedBy", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ALLOCATION STATUS", "allocationStatus", "SET_OF_CODES", "0", "3", "", List.of("0:DE-ALLOCATED", "1:ALLOCATED"), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME EDITED", "dateTimeEdited", "DATE_FM", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8991_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8991_7_0(list);
    return new FileManDD.FileSchema("8991.7", "XUEPCS PSDRPH AUDIT", "^XTV(8991.7,", List.copyOf(list));
  }

  private static void addFields_8991_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FULL BUSINESS ACTIVITY CODE", "fullBusinessActivityCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BUSINESS ACTIVITY", "businessActivity", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BUSINESS ACTIVITY SUB-CODE", "businessActivitySubCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BUSINESS ACTIVITY DESCRIPTION", "businessActivityDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MANUAL ENTRY DATE/TIME", "manualEntryDateTime", "DATE_FM", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8991_8_0(list);
    return new FileManDD.FileSchema("8991.8", "DEA BUSINESS ACTIVITY CODES", "^XTV(8991.8,", List.copyOf(list));
  }

  private static void addFields_8991_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DEA NUMBER", "deaNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BUSINESS ACTIVITY CODE", "businessActivityCode", "POINTER", "0", "2", "8991.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DETOX NUMBER", "detoxNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "USE FOR INPATIENT ORDERS?", "useForInpatientOrders", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("1:INSTITUTIONAL", "2:INDIVIDUAL"), false));
    list.add(new FileManDD.FieldSpec("1.1", "NAME (PROVIDER OR INSTITUTION)", "nameProviderOrInstitution", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "ADDITIONAL COMPANY INFO", "additionalCompanyInfo", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "STREET ADDRESS 1", "streetAddress1", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "STREET ADDRESS 2", "streetAddress2", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "CITY", "city", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "STATE", "state", "POINTER", "1", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "ZIP CODE", "zipCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "SCHEDULE II NARCOTIC", "scheduleIiNarcotic", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.2", "SCHEDULE II NON-NARCOTIC", "scheduleIiNonNarcotic", "SET_OF_CODES", "2", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.3", "SCHEDULE III NARCOTIC", "scheduleIiiNarcotic", "SET_OF_CODES", "2", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.4", "SCHEDULE III NON-NARCOTIC", "scheduleIiiNonNarcotic", "SET_OF_CODES", "2", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.5", "SCHEDULE IV", "scheduleIv", "SET_OF_CODES", "2", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.6", "SCHEDULE V", "scheduleV", "SET_OF_CODES", "2", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10.1", "LAST UPDATED BY", "lastUpdatedBy", "POINTER", "10", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "LAST UPDATED DATE/TIME", "lastUpdatedDateTime", "DATE_FM", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "LAST DOJ UPDATE DATE/TIME", "lastDojUpdateDateTime", "DATE_FM", "10", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8991_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_8991_9_0(list);
    return new FileManDD.FileSchema("8991.9", "DEA NUMBERS", "^XTV(8991.9,", List.copyOf(list));
  }

  private static void addFields_8992_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECIPIENT", "recipient", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SURROGATE FOR ALERTS", "surrogateForAlerts", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SURROGATE START DATE/TIME", "surrogateStartDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SURROGATE END DATE/TIME", "surrogateEndDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ALERT DATE/TIME", "alertDateTime", "MULTIPLE", "XQA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SURROGATE", "surrogate", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8992() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8992_0(list);
    return new FileManDD.FileSchema("8992", "ALERT", "^XTV(8992,", List.copyOf(list));
  }

  private static void addFields_8992_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PKG ID", "pkgId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "GENERATED BY", "generatedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "GENERATED WHILE QUEUED", "generatedWhileQueued", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("U:UNREAD-REMOVED BY DATE", "C:COMPLETELY READ", "P:PARTIALLY READ - REMOVED"), false));
    list.add(new FileManDD.FieldSpec(".08", "RETENTION DATE", "retentionDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DISPLAY TEXT", "displayText", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "OPTION FOR PROCESSING", "optionForProcessing", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "ROUTINE TAG", "routineTag", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ROUTINE FOR PROCESSING", "routineForProcessing", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA FOR PROCESSING", "dataForProcessing", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "GUID FOR GUI", "guidForGui", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LONG INFO TEXT", "longInfoText", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RECIPIENT", "recipient", "MULTIPLE", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8992_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_8992_1_0(list);
    return new FileManDD.FileSchema("8992.1", "ALERT TRACKING", "^XTV(8992.1,", List.copyOf(list));
  }

  private static void addFields_8992_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8992_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_8992_2_0(list);
    return new FileManDD.FileSchema("8992.2", "ALERT RECIPIENT TYPE", "^XTV(8992.2,", List.copyOf(list));
  }

  private static void addFields_8992_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CRITICAL TEXT", "criticalText", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE-ID", "packageId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CREATING PACKAGE", "creatingPackage", "POINTER", "0", "3", "9.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8992_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8992_3_0(list);
    return new FileManDD.FileSchema("8992.3", "ALERT CRITICAL TEXT", "^XTV(8992.3,", List.copyOf(list));
  }

  private static void addFields_8992_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("N:NO", "E:YES, EASY CONFIG", "D:YES, DETAILED CONFIG"), true));
    list.add(new FileManDD.FieldSpec(".03", "EZ ENTRY", "ezEntry", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EZ LEVEL", "ezLevel", "SET_OF_CODES", "0", "4", "", List.of("F:FATAL", "E:ERROR", "W:WARN", "I:INFO", "D:DEBUG"), false));
    list.add(new FileManDD.FieldSpec(".05", "ROUTINE FILTER", "routineFilter", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "USER FILTER", "userFilter", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "OUTPUT ON CLOSE", "outputOnClose", "SET_OF_CODES", "0", "7", "", List.of("N:NONE", "P:PRINTER", "M:MAIL MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".08", "OUTPUT SPECS", "outputSpecs", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DETAILED CONFIG", "detailedConfig", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PRINT LAYOUT", "printLayout", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "OUTPUT ON CLOSE", "outputOnClose2", "SET_OF_CODES", "3", "1", "", List.of("N:NONE", "P:PRINTER", "M:MAIL MESSAGE"), false));
    list.add(new FileManDD.FieldSpec("3.02", "MAIL OUTPUT SPECS", "mailOutputSpecs", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PRINTER OUTPUT SPECS", "printerOutputSpecs", "STRING", "3", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8992_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_8992_7_0(list);
    return new FileManDD.FileSchema("8992.7", "LOG4M CONFIG", "^XTV(8992.7,", List.copyOf(list));
  }

  private static void addFields_8992_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEST ROUTINE", "testRoutine", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8992_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8992_8_0(list);
    return new FileManDD.FileSchema("8992.8", "MUNIT TEST GROUP", "^XTV(8992.8,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String entity,
      String parameter,
      String instance,
      String value,
      String mCode,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8989.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "E1,245"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (entity != null && !entity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, entity);
      if (parameter != null && !parameter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, parameter);
      if (instance != null && !instance.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, instance);
      if (value != null && !value.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, value);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

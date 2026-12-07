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
 *   Prefix: PXRM | Name: CLINICAL REMINDERS | ^DIC(9.4) IEN: 534 | Wave: 2
 *   Owned FileMan Files: 29 (29 with live ^DD schemas, 301 total ^DD fields) | Primary File: #801.41 (^PXRMD(801.41,)
 *   Mapped RPCs: 26 | MUMPS Routines: 523
 */
@Component(id = "vista-pxrm-534")
public class PXRM534Entity extends EventSourcedEntity<PXRM534Entity.State, PXRM534Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("800:^PXRM(800,", "801.41:^PXRMD(801.41,", "801.42:^PXRMD(801.42,", "801.43:^PXRMD(801.43,", "801.45:^PXRMD(801.45,", "801.46:^PXRMD(801.46,", "801.47:^PXRMD(801.47,", "801.48:^PXRMD(801.48,", "801.5:^PXRMD(801.5,", "801.55:^PXRMD(801.55,", "801.9:^PXRMD(801.9,", "801.95:^PXRMD(801.95,", "802.1:^PXRM(802.1,", "802.2:^PXRM(802.2,", "802.3:^PXRM(802.3,", "802.4:^PXRMD(802.4,");
  public static final List<String> MAPPED_RPCS = List.of("PXRM REMINDER DIALOG (TIU)", "PXRM REMINDER CATEGORY", "PXRM REMINDERS AND CATEGORIES", "ORQQPX GET NOT PURPOSE", "ORQQPXRM GET WH PROC RESULT", "PXRM EDUCATION SUBTOPICS", "PXRM EDUCATION SUMMARY", "PXRM EDUCATION TOPIC", "PXRM REMINDER CATEGORIES", "PXRM REMINDER DIALOG", "PXRM REMINDER DIALOG PROMPTS", "PXRM REMINDER EVALUATION", "PXRM REMINDER INQUIRY", "PXRM REMINDER WEB", "PXRM REMINDERS (UNEVALUATED)", "PXRM REMINDER DETAIL");
  public static final String PRIMARY_FILE_NUM = "801.41";
  public static final int DD_FILES_TYPED = 29;
  public static final int DD_FIELDS_TYPED = 301;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("800", buildSchema_800());
    map.put("801.41", buildSchema_801_41());
    map.put("801.42", buildSchema_801_42());
    map.put("801.43", buildSchema_801_43());
    map.put("801.45", buildSchema_801_45());
    map.put("801.46", buildSchema_801_46());
    map.put("801.47", buildSchema_801_47());
    map.put("801.48", buildSchema_801_48());
    map.put("801.5", buildSchema_801_5());
    map.put("801.55", buildSchema_801_55());
    map.put("801.9", buildSchema_801_9());
    map.put("801.95", buildSchema_801_95());
    map.put("802.1", buildSchema_802_1());
    map.put("802.2", buildSchema_802_2());
    map.put("802.3", buildSchema_802_3());
    map.put("802.4", buildSchema_802_4());
    map.put("809", buildSchema_809());
    map.put("810.1", buildSchema_810_1());
    map.put("810.2", buildSchema_810_2());
    map.put("810.3", buildSchema_810_3());
    map.put("810.4", buildSchema_810_4());
    map.put("810.5", buildSchema_810_5());
    map.put("810.7", buildSchema_810_7());
    map.put("810.8", buildSchema_810_8());
    map.put("810.9", buildSchema_810_9());
    map.put("811.4", buildSchema_811_4());
    map.put("811.5", buildSchema_811_5());
    map.put("811.6", buildSchema_811_6());
    map.put("811.7", buildSchema_811_7());
    return Map.copyOf(map);
  }

  private static void addFields_800_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE PARAMETERS", "siteParameters", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFAULT REMINDER DISCLAIMER", "defaultReminderDisclaimer", "WORD_PROCESSING", "DISC1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SITE REMINDER DISCLAIMER", "siteReminderDisclaimer", "WORD_PROCESSING", "DISC2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REMINDER MANAGEMENT MAILGROUP", "reminderManagementMailgroup", "POINTER", "MGFE", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEB SITES", "webSites", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VERSION", "version", "STRING", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FULL SSN", "fullSsn", "SET_OF_CODES", "FULL SSN", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "INITIAL MST SYNCH COMP DATE", "initialMstSynchCompDate", "DATE_FM", "MST", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INITIAL MST SYNCH UPDATE COUNT", "initialMstSynchUpdateCount", "NUMBER", "MST", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DAILY MST SYNC COMP DATE", "dailyMstSyncCompDate", "DATE_FM", "MST", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DAILY MST SYNCH UPDATE COUNT", "dailyMstSynchUpdateCount", "NUMBER", "MST", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INITIAL MST SYNCH START DATE", "initialMstSynchStartDate", "DATE_FM", "MST", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DAILY MST SYNCH START DATE", "dailyMstSynchStartDate", "DATE_FM", "MST", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TRUNCATE EMPLOYEE SSN", "truncateEmployeeSsn", "SET_OF_CODES", "TRUNCATE EMPLOYEE SSN", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "EDIT HISTORY COUNT", "editHistoryCount", "NUMBER", "EDIT HISTORY COUNT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "MAXIMUM NUMBER OF INDEX ERRORS", "maximumNumberOfIndexErrors", "NUMBER", "MIERR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FORMATTED DISCLAIMER", "formattedDisclaimer", "WORD_PROCESSING", "DISCF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "MAXIMUM NUMBER OF MH QUESTIONS", "maximumNumberOfMhQuestions", "NUMBER", "MH", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_800() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_800_0(list);
    return new FileManDD.FileSchema("800", "CLINICAL REMINDER PARAMETERS", "^PXRM(800,", List.copyOf(list));
  }

  private static void addFields_801_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOURCE REMINDER", "sourceReminder", "POINTER", "0", "2", "811.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLE", "disable", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:DISABLE AND SEND MESSAGE", "2:DISABLE AND DO NOT SEND MESSAGE"), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("P:prompt", "E:dialog element", "R:reminder dialog", "F:forced value", "G:dialog group", "S:result group", "T:result element"), true));
    list.add(new FileManDD.FieldSpec("5", "CAPTION", "caption", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BOX", "box", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "NUMBER OF INDENTS", "numberOfIndents", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SHARE COMMON PROMPTS", "shareCommonPrompts", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "GROUP ENTRY", "groupEntry", "SET_OF_CODES", "0", "9", "", List.of("1:ONE SELECTION ONLY", "2:ONE OR MORE SELECTIONS", "3:NONE OR ONE SELECTION", "4:ALL SELECTIONS ARE REQUIRED", "0:NO SELECTION REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("10", "COMPONENTS", "components", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RESOLUTION TYPE", "resolutionType", "POINTER", "1", "3", "801.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FINDING TYPE", "findingType", "POINTER", "1", "4", "801.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FINDING ITEM", "findingItem", "POINTER", "1", "5", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ORDERABLE ITEM", "orderableItem", "POINTER", "1", "7", "101.43", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ADDITIONAL FINDINGS", "additionalFindings", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DEFAULT VALUE", "defaultValue", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FORCED VALUE", "forcedValue", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "EXCLUDE FROM PROGRESS NOTE", "excludeFromProgressNote", "SET_OF_CODES", "2", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "PROMPT CAPTION", "promptCaption", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DIALOG/PROGRESS NOTE TEXT", "dialogProgressNoteText", "WORD_PROCESSING", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALTERNATE PROGRESS NOTE TEXT", "alternateProgressNoteText", "WORD_PROCESSING", "35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "CHECKBOX SEQUENCE", "checkboxSequence", "MULTIPLE", "45", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "GUI PROCESS ID", "guiProcessId", "POINTER", "46", "1", "801.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "HIDE/SHOW GROUP", "hideShowGroup", "SET_OF_CODES", "0", "10", "", List.of("1:HIDE", "0:SHOW"), false));
    list.add(new FileManDD.FieldSpec("51", "SUPPRESS CHECKBOX", "suppressCheckbox", "SET_OF_CODES", "0", "11", "", List.of("1:SUPPRESS"), false));
    list.add(new FileManDD.FieldSpec("52", "INDENT PROGRESS NOTE TEXT", "indentProgressNoteText", "SET_OF_CODES", "0", "12", "", List.of("1:INDENT", "0:NO INDENT"), false));
    list.add(new FileManDD.FieldSpec("53", "RESULT CONDITION", "resultCondition", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "EXCLUDE MH TEST FROM PN TEXT", "excludeMhTestFromPnText", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "IDENTIFY", "identify", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "PATIENT SPECIFIC", "patientSpecific", "SET_OF_CODES", "0", "17", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("113", "MH TEST REQUIRED", "mhTestRequired", "SET_OF_CODES", "0", "18", "", List.of("0:Optional open and optional complete (partial complete possible)", "1:Required open and required complete before finish", "2:Optional open and required complete or cancel before finish"), false));
    list.add(new FileManDD.FieldSpec("114", "LOCK", "lock", "SET_OF_CODES", "100", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "MH TEST", "mhTest", "POINTER", "50", "1", "601.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "MH SCALE", "mhScale", "NUMBER", "50", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "RESULT GROUP LIST", "resultGroupList", "MULTIPLE", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "TAXONOMY PICK LIST", "taxonomyPickList", "SET_OF_CODES", "TAX", "1", "", List.of("A:ALL", "D:DIAGNOSIS ONLY", "P:PROCEDURE ONLY", "S:STANDARD CODES ONLY", "N:NO PICK LIST"), false));
    list.add(new FileManDD.FieldSpec("141", "POV HEADER", "povHeader", "STRING", "POV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "CPT HEADER", "cptHeader", "STRING", "CPT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "BRANCHING LOGIC", "branchingLogic", "MULTIPLE", "BL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DATA GROUP", "dataGroup", "STRING", "DATA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "NEW DATA", "newData", "SET_OF_CODES", "DATA", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("152", "PRINT PROMPT OPTIONS", "printPromptOptions", "SET_OF_CODES", "DATA", "3", "", List.of("D:DO NOT SHOW", "S:SHOW ONLY", "V:SHOW OPTION TO PRINT TO A VISTA PRINTER", "W:SHOW OPTION TO PRINT TO A WINDOWS PRINTER"), false));
    list.add(new FileManDD.FieldSpec("153", "STANDARD CODES HEADER", "standardCodesHeader", "STRING", "SC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "COMPLETE DATA", "completeData", "SET_OF_CODES", "DATA", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_801_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_801_41_0(list);
    return new FileManDD.FileSchema("801.41", "REMINDER DIALOG", "^PXRMD(801.41,", List.copyOf(list));
  }

  private static void addFields_801_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATED OUTPUT ID", "relatedOutputId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RELATED SOURCE FILE", "relatedSourceFile", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RELATED REMINDER DIALOG", "relatedReminderDialog", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_801_42_0(list);
    return new FileManDD.FileSchema("801.42", "REMINDER GUI PROCESS", "^PXRMD(801.42,", List.copyOf(list));
  }

  private static void addFields_801_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FINDING ITEM", "findingItem", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DISABLE", "disable", "SET_OF_CODES", "0", "3", "", List.of("1:DISABLED"), false));
    list.add(new FileManDD.FieldSpec(".04", "DIALOG ELEMENT/GROUP", "dialogElementGroup", "POINTER", "0", "4", "801.41", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_801_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_801_43_0(list);
    return new FileManDD.FileSchema("801.43", "REMINDER FINDING ITEM PARAMETER", "^PXRMD(801.43,", List.copyOf(list));
  }

  private static void addFields_801_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE ID", "fileId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATED GUI PROCESS", "relatedGuiProcess", "POINTER", "0", "2", "801.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESOLUTION STATUS DEFAULTS", "resolutionStatusDefaults", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_801_45_0(list);
    return new FileManDD.FileSchema("801.45", "REMINDER FINDING TYPE PARAMETER", "^PXRMD(801.45,", List.copyOf(list));
  }

  private static void addFields_801_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FINDING TEXT", "findingText", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PACKAGE", "packageVal", "POINTER", "0", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FILE NUMBER", "fileNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VALUE", "value", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VALUE SUBSCRIPT", "valueSubscript", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VALUE FIEVAL SUBSCRIPT", "valueFievalSubscript", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROMPT TYPE", "promptType", "POINTER", "2", "1", "801.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROMPT TYPE SUBSCIPT", "promptTypeSubscipt", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PROMPT TYPE FIEVAL SUBSCRIPT", "promptTypeFievalSubscript", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FIEVAL SUBSCRIPT TYPE", "fievalSubscriptType", "SET_OF_CODES", "3", "1", "", List.of("S:SINGLE VALUE", "M:MULTIPLE VALUES"), false));
    list.add(new FileManDD.FieldSpec("22", "CONTAINS RECORD ID", "containsRecordId", "SET_OF_CODES", "3", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_801_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_801_46_0(list);
    return new FileManDD.FileSchema("801.46", "REMINDER GENERAL FINDINGS", "^PXRMD(801.46,", List.copyOf(list));
  }

  private static void addFields_801_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TAG", "tag", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADDITIONAL ARGUMENTS", "additionalArguments", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_801_47_0(list);
    return new FileManDD.FileSchema("801.47", "REMINDER DIALOG FUNCTION FILE", "^PXRMD(801.47,", List.copyOf(list));
  }

  private static void addFields_801_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LINK NAME", "linkName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "POINTER", "0", "2", "801.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROMPT", "prompt", "POINTER", "0", "3", "801.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FUNCTION", "function", "POINTER", "0", "4", "801.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACTION", "action", "SET_OF_CODES", "0", "5", "", List.of("C:CHECKED", "UC:UNCHECKED", "S:SUPPRESS", "US:UNSUPPRESS", "V:VALUE", "R:REQUIRED", "UR:UNREQUIRED", "H:HIDE", "D:DISABLE", "E:ENABLE"), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FUNCTION ARGUMENTS", "functionArguments", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DIALOG SEQUENCES", "dialogSequences", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_801_48_0(list);
    return new FileManDD.FileSchema("801.48", "REMINDER DIALOG LINK TYPE", "^PXRMD(801.48,", List.copyOf(list));
  }

  private static void addFields_801_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME", "dateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "IDENTIFY", "identify", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NOTEIEN", "noteien", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "GEC USER", "gecUser", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY DATE", "entryDate", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_801_5_0(list);
    return new FileManDD.FileSchema("801.5", "REMINDER DIALOG PATIENT ASSOCIATION", "^PXRMD(801.5,", List.copyOf(list));
  }

  private static void addFields_801_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME", "dateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "IDENTIFY", "identify", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NOTIEN", "notien", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER", "user", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY DATE", "entryDate", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_801_55_0(list);
    return new FileManDD.FileSchema("801.55", "REMINDER GEC DIALOG ASSOCIATION HISTORY", "^PXRMD(801.55,", List.copyOf(list));
  }

  private static void addFields_801_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATED NAME", "abbreviatedName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORT COLUMN HEADING", "reportColumnHeading", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RESTRICTED EDITING", "restrictedEditing", "SET_OF_CODES", "0", "6", "", List.of("1:RESTRICTED"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUB-STATUS", "subStatus", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_801_9_0(list);
    return new FileManDD.FileSchema("801.9", "REMINDER RESOLUTION STATUS", "^PXRMD(801.9,", List.copyOf(list));
  }

  private static void addFields_801_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "9999999.64", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RESOLUTION STATUS", "resolutionStatus", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_801_95_0(list);
    return new FileManDD.FileSchema("801.95", "HEALTH FACTOR RESOLUTION", "^PXRMD(801.95,", List.copyOf(list));
  }

  private static void addFields_802_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OID", "oid", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VERSION", "version", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LEXICON SAB", "lexiconSab", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_802_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_802_1_0(list);
    return new FileManDD.FileSchema("802.1", "NLM VALUE SET CODING SYSTEMS", "^PXRM(802.1,", List.copyOf(list));
  }

  private static void addFields_802_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OID", "oid", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT ID", "shortId", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VERSION DATE", "versionDate", "DATE_FM", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CODE LIST", "codeList", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MEASURE LIST", "measureList", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_802_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_802_2_0(list);
    return new FileManDD.FileSchema("802.2", "NLM VALUE SETS", "^PXRM(802.2,", List.copyOf(list));
  }

  private static void addFields_802_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEASURE TITLE", "measureTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CMS ID", "cmsId", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VERSION NUMBER", "versionNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GUID", "guid", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NQF NUMBER", "nqfNumber", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CATEGORY", "category", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IDENTIFIER", "identifier", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATUS", "status", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TYPE", "type", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MEASURE SET", "measureSet", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SHEETNAME", "sheetname", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEVELOPER", "developer", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STEWARD", "steward", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COPYRIGHT", "copyright", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "VALUE SETS", "valueSets", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_802_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_802_3_0(list);
    return new FileManDD.FileSchema("802.3", "NLM QUALITY MEASURE GROUPS", "^PXRM(802.3,", List.copyOf(list));
  }

  private static void addFields_802_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY", "entry", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PRINT NAME", "printName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ARGUMENT PATTERN", "argumentPattern", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ARGUMENT PATTERNS", "argumentPatterns", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_802_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_802_4_0(list);
    return new FileManDD.FileSchema("802.4", "REMINDER FUNCTION FINDING FUNCTIONS", "^PXRMD(802.4,", List.copyOf(list));
  }

  private static void addFields_809_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EPISODE NAME", "episodeName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("O:OPEN", "C:CLOSED"), true));
    list.add(new FileManDD.FieldSpec("4", "ITEMS", "items", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_809() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_809_0(list);
    return new FileManDD.FileSchema("809", "REMINDERS EPISODE OF CARE", "^PXRM(809,", List.copyOf(list));
  }

  private static void addFields_810_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "TEMPLATE TYPE", "templateType", "SET_OF_CODES", "0", "3", "", List.of("Y:Reminders Satisfied PXRMY", "X:Reminders Due PXRMX"), true));
    list.add(new FileManDD.FieldSpec("1.2", "PATIENT SAMPLE", "patientSample", "SET_OF_CODES", "0", "4", "", List.of("L:Location", "O:OE/RR team", "P:Provider", "T:PCMM team", "I:Individual Patient", "R:Reminder Patient List"), true));
    list.add(new FileManDD.FieldSpec("1.3", "PRIMARY CARE ONLY OR ALL", "primaryCareOnlyOrAll", "SET_OF_CODES", "0", "5", "", List.of("P:Primary care patients only", "A:All patients"), false));
    list.add(new FileManDD.FieldSpec("1.4", "REPORT TYPE", "reportType", "SET_OF_CODES", "0", "6", "", List.of("D:Detailed Report", "S:Summary Report"), true));
    list.add(new FileManDD.FieldSpec("1.5", "LOCATION TYPE", "locationType", "SET_OF_CODES", "0", "7", "", List.of("HA:All Outpatient Locations", "HAI:All Inpatient Locations", "HS:Selected Hospital Locations", "CA:All Clinic Stops", "CS:Selected Clinic Stops", "GS:Selected Clinic Groups"), false));
    list.add(new FileManDD.FieldSpec("1.6", "TYPE OF ENCOUNTER", "typeOfEncounter", "SET_OF_CODES", "0", "8", "", List.of("F:Future Appointments", "P:Prior Visits", "A:Admissions", "C:Current Inpatients"), false));
    list.add(new FileManDD.FieldSpec("1.7", "LOCATIONS WITHOUT PATIENTS", "locationsWithoutPatients", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.8", "DISPLAY PERCENTAGES", "displayPercentages", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.9", "REPORT TITLE", "reportTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REMINDER", "reminder", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RUN", "run", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PATIENT", "patient", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OERR TEAM", "oerrTeam", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PCMM TEAM", "pcmmTeam", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERVICE CATEGORY LIST", "serviceCategoryList", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LOCATION", "location", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STOP CODE", "stopCode", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CLINIC GROUP", "clinicGroup", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REMINDER CATEGORY", "reminderCategory", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PATIENT LIST", "patientList", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OWNER", "owner", "POINTER", "0", "11", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_810_1_0(list);
    return new FileManDD.FileSchema("810.1", "REMINDER REPORT TEMPLATE", "^PXRMPT(810.1,", List.copyOf(list));
  }

  private static void addFields_810_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF TOTALS", "typeOfTotals", "SET_OF_CODES", "0", "2", "", List.of("CT:COMPLIANCE TOTALS ONLY", "CF:COMPLIANCE AND FINDING TOTALS"), true));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT FREQUENCY", "reportFrequency", "SET_OF_CODES", "0", "3", "", List.of("Q:QUARTERLY", "M:MONTHLY", "Y:YEARLY"), true));
    list.add(new FileManDD.FieldSpec("2", "LAST REPORTING PERIOD/YEAR", "lastReportingPeriodYear", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST RUN DATE", "lastRunDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NEXT REPORTING PERIOD/YEAR", "nextReportingPeriodYear", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NEXT RUN DATE", "nextRunDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EXTRACT RULES", "extractRules", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_810_2_0(list);
    return new FileManDD.FileSchema("810.2", "REMINDER EXTRACT DEFINITION", "^PXRM(810.2,", List.copyOf(list));
  }

  private static void addFields_810_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BEGINNING DATE", "beginningDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENDING DATE", "endingDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TASK #", "task", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EXTRACT OWNER", "extractOwner", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EXTRACT DATE", "extractDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PATIENTS EVALUATED", "patientsEvaluated", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PATIENTS WITH FINDINGS", "patientsWithFindings", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXTRACT DEFINITION", "extractDefinition", "POINTER", "4", "1", "810.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF TOTALS", "typeOfTotals", "SET_OF_CODES", "4", "2", "", List.of("CT:COMPLIANCE TOTALS ONLY", "CF:COMPLIANCE AND FINDING TOTALS"), false));
    list.add(new FileManDD.FieldSpec("3", "REPORTING PERIOD", "reportingPeriod", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REPORTING YEAR", "reportingYear", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MANUAL/AUTOSCHEDULED FLAG", "manualAutoscheduledFlag", "SET_OF_CODES", "4", "5", "", List.of("M:MANUAL", "A:AUTOSCHEDULED"), false));
    list.add(new FileManDD.FieldSpec("6", "HL7 MESSAGE ID", "hl7MessageId", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REPORT FREQUENCY", "reportFrequency", "SET_OF_CODES", "4", "6", "", List.of("M:MONTHLY", "Q:QUARTERLY", "Y:YEARLY"), false));
    list.add(new FileManDD.FieldSpec("10", "EXTRACT FINDINGS", "extractFindings", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LREPI FINDING TOTALS", "lrepiFindingTotals", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COMPLIANCE TOTALS", "complianceTotals", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AUTOMATICALLY PURGE", "automaticallyPurge", "SET_OF_CODES", "50", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), false));
  }

  private static FileManDD.FileSchema buildSchema_810_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_810_3_0(list);
    return new FileManDD.FileSchema("810.3", "REMINDER EXTRACT SUMMARY", "^PXRMXT(810.3,", List.copyOf(list));
  }

  private static void addFields_810_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:FINDING RULE", "3:RULE SET", "5:PATIENT LIST", "2:REMINDER RULE"), true));
    list.add(new FileManDD.FieldSpec("1", "REMINDER TERM", "reminderTerm", "POINTER", "0", "7", "811.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LIST RULE BEGINNING DATE/TIME", "listRuleBeginningDateTime", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LIST RULE ENDING DATE/TIME", "listRuleEndingDateTime", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USE EXISTING PT LIST", "useExistingPtList", "POINTER", "0", "8", "810.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USE EXTRACT PT LIST NAMED", "useExtractPtListNamed", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REMINDER DEFINITION", "reminderDefinition", "POINTER", "0", "10", "811.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SEQUENCE", "sequence", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_810_4_0(list);
    return new FileManDD.FileSchema("810.4", "REMINDER LIST RULE", "^PXRM(810.4,", List.copyOf(list));
  }

  private static void addFields_810_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT YEAR", "reportYear", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORT PERIOD", "reportPeriod", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ORIGINAL DATE CREATED", "originalDateCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EXTRACT DEFINITION", "extractDefinition", "POINTER", "0", "5", "810.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LIST RULE", "listRule", "POINTER", "0", "6", "810.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CREATOR", "creator", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TYPE", "type", "SET_OF_CODES", "0", "8", "", List.of("PUB:PUBLIC", "PVT:PRIVATE"), false));
    list.add(new FileManDD.FieldSpec(".09", "CREATED BY REMINDER DUE REPORT", "createdByReminderDueReport", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "INCLUDE PCMM INSTITUTION", "includePcmmInstitution", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "INCLUDE DECEASED PATIENTS", "includeDeceasedPatients", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "INCLUDE TEST PATIENTS", "includeTestPatients", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30", "PATIENTS", "patients", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "DATA TYPE LIST", "dataTypeList", "MULTIPLE", "35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "USERS", "users", "MULTIPLE", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "REMINDER LIST", "reminderList", "MULTIPLE", "45", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AUTOMATICALLY PURGE", "automaticallyPurge", "SET_OF_CODES", "50", "1", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("200", "CREATION DOCUMENTATION", "creationDocumentation", "WORD_PROCESSING", "200", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_810_5_0(list);
    return new FileManDD.FileSchema("810.5", "REMINDER PATIENT LIST", "^PXRMXP(810.5,", List.copyOf(list));
  }

  private static void addFields_810_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EXTRACT COUNTING GROUPS", "extractCountingGroups", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_810_7_0(list);
    return new FileManDD.FileSchema("810.7", "REMINDER EXTRACT COUNTING RULE", "^PXRM(810.7,", List.copyOf(list));
  }

  private static void addFields_810_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COUNT TYPE", "countType", "SET_OF_CODES", "0", "3", "", List.of("MRF:MOST RECENT FINDING COUNT", "MRFP:MOST RECENT FINDING PATIENT COUNT", "UR:UTILIZATION IN REPORTING PERIOD FINDING COUNT"), false));
    list.add(new FileManDD.FieldSpec("10", "GROUP FINDINGS", "groupFindings", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_810_8_0(list);
    return new FileManDD.FileSchema("810.8", "REMINDER COUNTING GROUP", "^PXRM(810.8,", List.copyOf(list));
  }

  private static void addFields_810_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.7", "CLINIC STOP LIST", "clinicStopList", "MULTIPLE", "40.7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "HOSPITAL LOCATION LIST", "hospitalLocationList", "MULTIPLE", "44", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("L:LOCAL", "N:NATIONAL", "V:VISN"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_810_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_810_9_0(list);
    return new FileManDD.FileSchema("810.9", "REMINDER LOCATION LIST", "^PXRMD(810.9,", List.copyOf(list));
  }

  private static void addFields_811_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ROUTINE", "routine", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTRY POINT", "entryPoint", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PRINT NAME", "printName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("M:MULTIPLE", "L:LIST", "S:SINGLE"), false));
    list.add(new FileManDD.FieldSpec("6", "CF PARAMETER REQUIRED", "cfParameterRequired", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_811_4_0(list);
    return new FileManDD.FileSchema("811.4", "REMINDER COMPUTED FINDINGS", "^PXRMD(811.4,", List.copyOf(list));
  }

  private static void addFields_811_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE CREATED", "dateCreated", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FINDINGS", "findings", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "USAGE", "usage", "STRING", "100", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_811_5_0(list);
    return new FileManDD.FileSchema("811.5", "REMINDER TERM", "^PXRMD(811.5,", List.copyOf(list));
  }

  private static void addFields_811_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONTACT INFORMATION", "contactInformation", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ASSOCIATED SPONSORS", "associatedSponsors", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("L:LOCAL", "N:NATIONAL", "V:VISN"), true));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_811_6_0(list);
    return new FileManDD.FileSchema("811.6", "REMINDER SPONSOR", "^PXRMD(811.6,", List.copyOf(list));
  }

  private static void addFields_811_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INDIVIDUAL REMINDERS", "individualReminders", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUB-CATEGORY", "subCategory", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_811_7_0(list);
    return new FileManDD.FileSchema("811.7", "REMINDER CATEGORY", "^PXRMD(811.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(801.41) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String sourceReminder,
      String disable,
      String type,
      String caption,
      String box,
      Double numberOfIndents,
      String shareCommonPrompts,
      String groupEntry,
      String hideShowGroup,
      String suppressCheckbox,
      String indentProgressNoteText,
      String resultCondition,
      String excludeMhTestFromPnText,
      String identify,
      String patientSpecific,
      String mhTestRequired,
      String resolutionType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "801.41",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (sourceReminder != null && !sourceReminder.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, sourceReminder);
      if (disable != null && !disable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, disable);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, type);
      if (caption != null && !caption.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, caption);
      if (box != null && !box.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, box);
      if (numberOfIndents != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(numberOfIndents));
      if (shareCommonPrompts != null && !shareCommonPrompts.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, shareCommonPrompts);
      if (groupEntry != null && !groupEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, groupEntry);
      if (hideShowGroup != null && !hideShowGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, hideShowGroup);
      if (suppressCheckbox != null && !suppressCheckbox.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, suppressCheckbox);
      if (indentProgressNoteText != null && !indentProgressNoteText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, indentProgressNoteText);
      if (resultCondition != null && !resultCondition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, resultCondition);
      if (excludeMhTestFromPnText != null && !excludeMhTestFromPnText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, excludeMhTestFromPnText);
      if (identify != null && !identify.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, identify);
      if (patientSpecific != null && !patientSpecific.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, patientSpecific);
      if (mhTestRequired != null && !mhTestRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, mhTestRequired);
      if (resolutionType != null && !resolutionType.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, resolutionType);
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
      return new State(id, "PXRM", 534, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("pxrm-534-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("pxrm-534-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("pxrm-534-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PXRM534Entity(EventSourcedEntityContext context) {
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

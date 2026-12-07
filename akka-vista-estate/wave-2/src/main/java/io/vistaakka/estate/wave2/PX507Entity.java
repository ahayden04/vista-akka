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
 *   Prefix: PX | Name: PCE PATIENT CARE ENCOUNTER | ^DIC(9.4) IEN: 507 | Wave: 2
 *   Owned FileMan Files: 23 (23 with live ^DD schemas, 252 total ^DD fields) | Primary File: #811.9 (^PXD(811.9,)
 *   Mapped RPCs: 23 | MUMPS Routines: 451
 */
@Component(id = "vista-px-507")
public class PX507Entity extends EventSourcedEntity<PX507Entity.State, PX507Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("801:^PXD(801,", "801.1:^PXD(801.1,", "811.1:^PXD(811.1,", "811.2:^PXD(811.2,", "811.8:^PXD(811.8,", "811.9:^PXD(811.9,", "812:^PXD(812,", "815:^PX(815,", "818:^PXCOMP(818,", "820:^PXIND(820,", "839.01:^PX(839.01,", "839.7:^PX(839.7,", "920.05:^PXV(920.05,", "920.1:^PXV(920.1,", "920.2:^PXV(920.2,", "920.3:^PXV(920.3,");
  public static final List<String> MAPPED_RPCS = List.of("PX SAVE DATA", "PXVIMM INFO SOURCE", "PXVIMM ADMIN ROUTE", "PXVIMM ADMIN SITE", "PXVIMM IMM LOT", "PXVIMM IMM MAN", "PXVIMM VIS", "PXVIMM IMMDATA", "PXVIMM ICR LIST", "PXVIMM VICR EVENTS", "PXVIMM IMM SHORT LIST", "PXVIMM IMM DETAILED", "PXVIMM ADMIN CODES", "PXVIMM IMM FORMAT", "PXVIMM VIMM DATA", "PXVSK SKIN SHORT LIST");
  public static final String PRIMARY_FILE_NUM = "811.9";
  public static final int DD_FILES_TYPED = 23;
  public static final int DD_FIELDS_TYPED = 252;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("801", buildSchema_801());
    map.put("801.1", buildSchema_801_1());
    map.put("811.1", buildSchema_811_1());
    map.put("811.2", buildSchema_811_2());
    map.put("811.8", buildSchema_811_8());
    map.put("811.9", buildSchema_811_9());
    map.put("812", buildSchema_812());
    map.put("815", buildSchema_815());
    map.put("818", buildSchema_818());
    map.put("820", buildSchema_820());
    map.put("839.01", buildSchema_839_01());
    map.put("839.7", buildSchema_839_7());
    map.put("920.05", buildSchema_920_05());
    map.put("920.1", buildSchema_920_1());
    map.put("920.2", buildSchema_920_2());
    map.put("920.3", buildSchema_920_3());
    map.put("920.4", buildSchema_920_4());
    map.put("920.5", buildSchema_920_5());
    map.put("920.6", buildSchema_920_6());
    map.put("920.71", buildSchema_920_71());
    map.put("920.75", buildSchema_920_75());
    map.put("920.76", buildSchema_920_76());
    map.put("920.77", buildSchema_920_77());
    return Map.copyOf(map);
  }

  private static void addFields_801_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GROUP NAME", "groupName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ORDER CHECK ITEMS", "orderCheckItems", "MULTIPLE", "1.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RULE LIST", "ruleList", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("L:LOCAL", "V:VISN", "N:NATIONAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_801_0(list);
    return new FileManDD.FileSchema("801", "REMINDER ORDER CHECK ITEMS GROUP", "^PXD(801,", List.copyOf(list));
  }

  private static void addFields_801_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE NAME", "ruleName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("I:INACTIVE", "P:PRODUCTION", "T:TESTING"), true));
    list.add(new FileManDD.FieldSpec("4", "SEVERITY", "severity", "SET_OF_CODES", "0", "5", "", List.of("3:LOW", "2:MEDIUM", "1:HIGH"), true));
    list.add(new FileManDD.FieldSpec("10", "RULE DESCRIPTION", "ruleDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "REMINDER TERM", "reminderTerm", "POINTER", "2", "1", "811.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TERM EVALUATION STATUS", "termEvaluationStatus", "SET_OF_CODES", "2", "2", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("30", "REMINDER DEFINITION", "reminderDefinition", "POINTER", "3", "1", "811.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DEFINITION EVALUATION STATUS", "definitionEvaluationStatus", "SET_OF_CODES", "3", "2", "", List.of("D:DUE", "A:APPLICABLE", "N:N/A"), false));
    list.add(new FileManDD.FieldSpec("32", "OUTPUT TEXT", "outputText", "SET_OF_CODES", "3", "3", "", List.of("O:ORDER CHECK TEXT ONLY", "D:DEFINITION TEXT ONLY", "B:BOTH ORDER CHECK AND DEFINITION TEXT"), false));
    list.add(new FileManDD.FieldSpec("40", "ORDER CHECK TEXT", "orderCheckText", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "NO. OF ORDER CHECK TEXT LINES", "noOfOrderCheckTextLines", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "NO. OF FORMATTED LINES", "noOfFormattedLines", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "FORMATTED ORDER CHECK TEXT", "formattedOrderCheckText", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("L:LOCAL", "V:VISN", "N:NATIONAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_801_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_801_1_0(list);
    return new FileManDD.FileSchema("801.1", "REMINDER ORDER CHECK RULES", "^PXD(801.1,", List.copyOf(list));
  }

  private static void addFields_811_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE ENTRY", "fileEntry", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATED SUPPORTING FILE ENTRY", "relatedSupportingFileEntry", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FROM", "from", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TO", "to", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ON/OFF FLAG", "onOffFlag", "SET_OF_CODES", "0", "5", "", List.of("1:ON", "0:OFF"), true));
  }

  private static FileManDD.FileSchema buildSchema_811_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_811_1_0(list);
    return new FileManDD.FileSchema("811.1", "PCE CODE MAPPING", "^PXD(811.1,", List.copyOf(list));
  }

  private static void addFields_811_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "6", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT DATA SOURCE", "patientDataSource", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USE INACTIVE PROBLEMS", "useInactiveProblems", "SET_OF_CODES", "0", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "PRIORITY LIST", "priorityList", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SELECTED CODES", "selectedCodes", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "USE IN DIALOG CODES", "useInDialogCodes", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "VALUE SET OID", "valueSetOid", "STRING", "40", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "VALUE SET VERSION DATE", "valueSetVersionDate", "DATE_FM", "40", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "CHANGE LOG", "changeLog", "MULTIPLE", "110", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "MINIMUM VALUE", "minimumValue", "NUMBER", "220", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "MAXIMUM VALUE", "maximumValue", "NUMBER", "220", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "MAXIMUM DECIMALS", "maximumDecimals", "NUMBER", "220", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "UCUM CODE", "ucumCode", "POINTER", "220", "4", "757.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "PROMPT CAPTION", "promptCaption", "STRING", "220", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "UCUM DISPLAY", "ucumDisplay", "SET_OF_CODES", "220", "6", "", List.of("C:CODE", "D:DESCRIPTION", "N:NO DESCRIPTION"), false));
  }

  private static FileManDD.FileSchema buildSchema_811_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_811_2_0(list);
    return new FileManDD.FileSchema("811.2", "REMINDER TAXONOMY", "^PXD(811.2,", List.copyOf(list));
  }

  private static void addFields_811_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE", "source", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE PACKED", "datePacked", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PACKED REMINDER", "packedReminder", "WORD_PROCESSING", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "DESCRIPTION", "description", "WORD_PROCESSING", "110", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "NUMBER OF UNIQUE COMPONENTS", "numberOfUniqueComponents", "NUMBER", "119", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "COMPONENT LIST", "componentList", "MULTIPLE", "120", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "INSTALLATION HISTORY", "installationHistory", "MULTIPLE", "130", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PACKING ATTRIBUTES", "packingAttributes", "MULTIPLE", "140", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_811_8_0(list);
    return new FileManDD.FileSchema("811.8", "REMINDER EXCHANGE", "^PXD(811.8,", List.copyOf(list));
  }

  private static void addFields_811_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "DO IN ADVANCE TIME FRAME", "doInAdvanceTimeFrame", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "RELATED REMINDER GUIDELINE", "relatedReminderGuideline", "POINTER", "0", "5", "811.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "6", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("1.7", "INACTIVE CHANGE DATE", "inactiveChangeDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "IGNORE ON N/A", "ignoreOnNA", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "SEX SPECIFIC", "sexSpecific", "SET_OF_CODES", "0", "9", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("1.91", "PRIORITY", "priority", "SET_OF_CODES", "0", "10", "", List.of("1:HIGH", "2:MEDIUM", "3:LOW"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TECHNICAL DESCRIPTION", "technicalDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "BASELINE AGE FINDINGS", "baselineAgeFindings", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FINDINGS", "findings", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FUNCTION FINDINGS", "functionFindings", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CUSTOMIZED COHORT LOGIC", "customizedCohortLogic", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "INTERNAL PATIENT COHORT LOGIC", "internalPatientCohortLogic", "STRING", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PATIENT COHORT FINDINGS COUNT", "patientCohortFindingsCount", "NUMBER", "32", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PATIENT COHORT FINDINGS LIST", "patientCohortFindingsList", "STRING", "32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "CUSTOMIZED RESOLUTION LOGIC", "customizedResolutionLogic", "STRING", "34", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "INTERNAL RESOLUTION LOGIC", "internalResolutionLogic", "STRING", "35", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "RESOLUTION FINDINGS COUNT", "resolutionFindingsCount", "NUMBER", "36", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "RESOLUTION FINDINGS LIST", "resolutionFindingsList", "STRING", "36", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "AGE FINDINGS COUNT", "ageFindingsCount", "NUMBER", "40", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "AGE FINDINGS LIST", "ageFindingsList", "STRING", "40", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "INFORMATION FINDINGS COUNT", "informationFindingsCount", "NUMBER", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "INFORMATION FINDINGS LIST", "informationFindingsList", "STRING", "42", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "CUSTOM DATE DUE", "customDateDue", "STRING", "45", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "CUSTOM DATE DUE FUNCTION", "customDateDueFunction", "STRING", "46", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "NUMBER OF ARGUMENTS", "numberOfArguments", "NUMBER", "46", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "CUSTOM DATE DUE ARG LIST", "customDateDueArgList", "MULTIPLE", "47", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "WEB SITES", "webSites", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LINKED REMINDER DIALOG", "linkedReminderDialog", "POINTER", "51", "1", "801.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "GENERAL COHORT FOUND TEXT", "generalCohortFoundText", "WORD_PROCESSING", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "GENERAL COHORT NOT FOUND TEXT", "generalCohortNotFoundText", "WORD_PROCESSING", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "# OF GEN. COHORT FOUND LINES", "ofGenCohortFoundLines", "STRING", "62", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "# GEN. COHORT NOT FOUND LINES", "genCohortNotFoundLines", "STRING", "62", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "GENERAL RES. FOUND TEXT", "generalResFoundText", "WORD_PROCESSING", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "GENERAL RES. NOT FOUND TEXT", "generalResNotFoundText", "WORD_PROCESSING", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "# GEN. RES. FOUND LINES", "genResFoundLines", "STRING", "67", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "# GEN. RES. NOT FOUND LINES", "genResNotFoundLines", "STRING", "67", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "RESCISSION DATE", "rescissionDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SUMMARY COHORT FOUND TEXT", "summaryCohortFoundText", "WORD_PROCESSING", "70", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "SUMMARY COHORT NOT FOUND TEXT", "summaryCohortNotFoundText", "WORD_PROCESSING", "71", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "# SUM. COHORT FOUND LINES", "sumCohortFoundLines", "STRING", "72", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "# SUM. COHORT NOT FOUND LINES", "sumCohortNotFoundLines", "STRING", "72", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "SUMMARY RES. FOUND TEXT", "summaryResFoundText", "WORD_PROCESSING", "75", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "SUMMARY RES. NOT FOUND TEXT", "summaryResNotFoundText", "WORD_PROCESSING", "76", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "# SUM. RES. FOUND LINES", "sumResFoundLines", "STRING", "77", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "# SUM. RES. NOT FOUND LINES", "sumResNotFoundLines", "STRING", "77", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONTRAINDICATED LOGIC", "contraindicatedLogic", "STRING", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONTRAINDICATED FINDINGS COUNT", "contraindicatedFindingsCount", "NUMBER", "81", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONTRAINDICATED FINDINGS LIST", "contraindicatedFindingsList", "STRING", "81", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONTRAINDICATED TRUE TEXT", "contraindicatedTrueText", "WORD_PROCESSING", "83", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONTRAINDICATED FALSE TEXT", "contraindicatedFalseText", "WORD_PROCESSING", "84", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "# OF CONTRA TRUE LINES", "ofContraTrueLines", "STRING", "85", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "# OF CONTRA FALSE LINES", "ofContraFalseLines", "STRING", "85", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "REFUSED LOGIC", "refusedLogic", "STRING", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "REFUSED FINDINGS COUNT", "refusedFindingsCount", "NUMBER", "91", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "REFUSED FINDINGS LIST", "refusedFindingsList", "STRING", "91", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "REFUSED TRUE TEXT", "refusedTrueText", "WORD_PROCESSING", "93", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "REFUSED FALSE TEXT", "refusedFalseText", "WORD_PROCESSING", "94", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "# OF REFUSED TRUE LINES", "ofRefusedTrueLines", "STRING", "95", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "# OF REFUSED FALSE LINES", "ofRefusedFalseLines", "STRING", "95", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLASS", "classVal", "SET_OF_CODES", "100", "1", "", List.of("N:NATIONAL", "V:VISN", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec("101", "SPONSOR", "sponsor", "POINTER", "100", "2", "811.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEW DATE", "reviewDate", "DATE_FM", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "USAGE", "usage", "STRING", "100", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("110", "EDIT HISTORY", "editHistory", "MULTIPLE", "110", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_811_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(68);
    addFields_811_9_0(list);
    return new FileManDD.FileSchema("811.9", "REMINDER DEFINITION", "^PXD(811.9,", List.copyOf(list));
  }

  private static void addFields_812_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER NAME", "userName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "PRINT FROM FILE/SUBFILE", "printFromFileSubfile", "MULTIPLE", "FILE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_812() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_812_0(list);
    return new FileManDD.FileSchema("812", "PCE CUSTOMIZE REPORT", "^PXD(812,", List.copyOf(list));
  }

  private static void addFields_815_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SD/PCE SWITCH OVER DATE", "sdPceSwitchOverDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "HEALTH SUMMARY START DATE", "healthSummaryStartDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("201", "PATIENT, CLINIC OR WARD", "patientClinicOrWard", "POINTER", "LM", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "STARTUP VIEW", "startupView", "SET_OF_CODES", "LM", "2", "", List.of("V:VISIT/ENCOUNTER", "A:APPOINTMENT"), true));
    list.add(new FileManDD.FieldSpec("203", "BEGINNING PATIENT DATE OFFSET", "beginningPatientDateOffset", "NUMBER", "LM", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("204", "ENDING PATIENT DATE OFFSET", "endingPatientDateOffset", "NUMBER", "LM", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("205", "BEGINNING HOS LOC DATE OFFSET", "beginningHosLocDateOffset", "NUMBER", "LM", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("206", "ENDING HOS LOC DATE OFFSET", "endingHosLocDateOffset", "NUMBER", "LM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "RETURN WARNINGS", "returnWarnings", "SET_OF_CODES", "DI", "1", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("302", "MULTIPLE PRIMARY DIAGNOSES", "multiplePrimaryDiagnoses", "SET_OF_CODES", "DI", "2", "", List.of("0:RETURN WARNING", "1:RETURN ERROR"), false));
    list.add(new FileManDD.FieldSpec("303", "NO PRIMARY DIAGNOSIS", "noPrimaryDiagnosis", "SET_OF_CODES", "DI", "3", "", List.of("0:RETURN WARNING", "1:RETURN ERROR"), false));
    list.add(new FileManDD.FieldSpec("401", "DISPOSITION HOSPITAL LOCATIONS", "dispositionHospitalLocations", "MULTIPLE", "DHL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "PXPT LOCATION", "pxptLocation", "POINTER", "PXPT", "1", "9999999.06", List.of(), true));
    list.add(new FileManDD.FieldSpec("502", "PXPT LAST PATIENT LOADED", "pxptLastPatientLoaded", "STRING", "PXPT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "PATCH 9 LAST VISIT PROCESSED", "patch9LastVisitProcessed", "NUMBER", "PATCH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "PATCH 27 LAST DATE PROCESSED", "patch27LastDateProcessed", "DATE_FM", "PATCH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("650", "MANAGEMENT MAIL GROUP", "managementMailGroup", "POINTER", "650", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "DEFAULT REMINDER DISCLAIMER", "defaultReminderDisclaimer", "WORD_PROCESSING", "HS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("702", "SITE REMINDER DISCLAIMER", "siteReminderDisclaimer", "WORD_PROCESSING", "HS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("801", "REPORT ER CLINIC NAMES", "reportErClinicNames", "MULTIPLE", "RR1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("802", "REPORT GLUCOSE NAMES", "reportGlucoseNames", "MULTIPLE", "RR2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("803", "REPORT CHOLESTEROL NAMES", "reportCholesterolNames", "MULTIPLE", "RR3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("804", "REPORT LDL CHOLESTEROL NAMES", "reportLdlCholesterolNames", "MULTIPLE", "RR4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("805", "REPORT HBA1C NAMES", "reportHba1cNames", "MULTIPLE", "RR5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "SITE SUPPORT CONTACTS", "siteSupportContacts", "MULTIPLE", "900", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_815() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_815_0(list);
    return new FileManDD.FileSchema("815", "PCE PARAMETERS", "^PX(815,", List.copyOf(list));
  }

  private static void addFields_818_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EOC OPEN/CLOSE FLAG", "eocOpenCloseFlag", "SET_OF_CODES", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BENEFIT TYPE", "benefitType", "SET_OF_CODES", "0", "3", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("10", "EPISODES OF CARE", "episodesOfCare", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_818() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_818_0(list);
    return new FileManDD.FileSchema("818", "COMPACT ACT EPISODE OF CARE", "^PXCOMP(818,", List.copyOf(list));
  }

  private static void addFields_820_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISABLED", "disabled", "SET_OF_CODES", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISPLAY NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEQ", "seq", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SCHEDULING SEQUENCE", "schedulingSequence", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT APPLICABILITY", "defaultApplicability", "SET_OF_CODES", "0", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("8", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PACKAGE", "packageVal", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "WHEN VALUES", "whenValues", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_820() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_820_0(list);
    return new FileManDD.FileSchema("820", "SPECIAL AUTHORITIES", "^PXIND(820,", List.copyOf(list));
  }

  private static void addFields_839_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ERROR NUMBER", "errorNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE AND TIME", "dateAndTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "9000001", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VISIT", "visit", "POINTER", "0", "3", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME CORRECTED", "dateTimeCorrected", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME LAST LOOKED AT", "dateTimeLastLookedAt", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATA SOURCE", "dataSource", "POINTER", "0", "6", "839.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "ERROR VARIABLE", "errorVariable", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PXCA VARIABLE", "pxcaVariable", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_839_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_839_01_0(list);
    return new FileManDD.FileSchema("839.01", "PCE DEVICE INTERFACE MODULE ERRORS", "^PX(839.01,", List.copyOf(list));
  }

  private static void addFields_839_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE NAME", "sourceName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INTERFACE DEVICE", "interfaceDevice", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LOCATION", "location", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SEND SCHEDULING BULLETINS", "sendSchedulingBulletins", "SET_OF_CODES", "0", "9", "", List.of("1:SEND", "0:DON'T SEND"), false));
    list.add(new FileManDD.FieldSpec("101", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_839_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_839_7_0(list);
    return new FileManDD.FileSchema("839.7", "PCE DATA SOURCE", "^PX(839.7,", List.copyOf(list));
  }

  private static void addFields_920_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY", "facility", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IMMUNIZATION", "immunization", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTRA/REFUSAL", "contraRefusal", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_920_05_0(list);
    return new FileManDD.FileSchema("920.05", "IMM DEFAULT RESPONSES", "^PXV(920.05,", List.copyOf(list));
  }

  private static void addFields_920_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE", "source", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 CODE", "hl7Code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "3", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "920.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_920_1_0(list);
    return new FileManDD.FileSchema("920.1", "IMMUNIZATION INFO SOURCE", "^PXV(920.1,", List.copyOf(list));
  }

  private static void addFields_920_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROUTE", "route", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 CODE", "hl7Code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FDA NCIT", "fdaNcit", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFINITION", "definition", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "920.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_920_2_0(list);
    return new FileManDD.FileSchema("920.2", "IMM ADMINISTRATION ROUTE", "^PXV(920.2,", List.copyOf(list));
  }

  private static void addFields_920_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 CODE", "hl7Code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "920.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_920_3_0(list);
    return new FileManDD.FileSchema("920.3", "IMM ADMINISTRATION SITE (BODY)", "^PXV(920.3,", List.copyOf(list));
  }

  private static void addFields_920_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "CONCEPT CODE", "conceptCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "NIP004", "nip004", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CONCEPT CODING SYSTEM", "conceptCodingSystem", "STRING", "VUID", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CONTRAINDICATION/PRECAUTION", "contraindicationPrecaution", "SET_OF_CODES", "0", "5", "", List.of("P:PRECAUTION", "C:CONTRAINDICATION"), true));
    list.add(new FileManDD.FieldSpec("1", "CONCEPT NAME", "conceptName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONCEPT DEFINITION", "conceptDefinition", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IMMUNIZATIONS LIMITED TO", "immunizationsLimitedTo", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "920.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_920_4_0(list);
    return new FileManDD.FileSchema("920.4", "IMM CONTRAINDICATION REASONS", "^PXV(920.4,", List.copyOf(list));
  }

  private static void addFields_920_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 CODE", "hl7Code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "920.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_920_5_0(list);
    return new FileManDD.FileSchema("920.5", "IMM REFUSAL REASONS", "^PXV(920.5,", List.copyOf(list));
  }

  private static void addFields_920_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROUTE", "route", "POINTER", "0", "1", "920.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SITES", "sites", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_920_6_0(list);
    return new FileManDD.FileSchema("920.6", "IMM ROUTES TO SITES", "^PXV(920.6,", List.copyOf(list));
  }

  private static void addFields_920_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AGENCY NAME", "agencyName", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_920_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_920_71_0(list);
    return new FileManDD.FileSchema("920.71", "IMM EXTERNAL AGENCY", "^PXV(920.71,", List.copyOf(list));
  }

  private static void addFields_920_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROTOCOL", "protocol", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVER", "server", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PORT", "port", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SERVICE NAME", "serviceName", "STRING", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "VERSION", "version", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SUFFIX", "suffix", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "METHOD", "method", "STRING", "7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "URL", "url", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_920_75_0(list);
    return new FileManDD.FileSchema("920.75", "PX ICE WEB SERVER", "^PXV(920.75,", List.copyOf(list));
  }

  private static void addFields_920_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "SET_OF_CODES", "0", "1", "", List.of("0:DISABLED", "1:ENABLED", "2:ENABLED/UNAVAILABLE"), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY", "activity", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_920_76_0(list);
    return new FileManDD.FileSchema("920.76", "PX ICE SERVER STATUS", "^PXV(920.76,", List.copyOf(list));
  }

  private static void addFields_920_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ELEMENT", "element", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT ELEMENT", "parentElement", "POINTER", "0", "2", "920.77", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SORT ORDER", "sortOrder", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MODIFIER", "modifier", "SET_OF_CODES", "0", "4", "", List.of("O:OPTIONAL", "M:MULTIPLE", "A:ABSTRACT"), false));
    list.add(new FileManDD.FieldSpec("1", "BUILD LOGIC", "buildLogic", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRE-CONTENT", "preContent", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONTENT", "content", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "POST-CONTENT", "postContent", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_920_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_920_77_0(list);
    return new FileManDD.FileSchema("920.77", "PX ICE MESSAGE", "^PXV(920.77,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(811.9) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String printName,
      String doInAdvanceTimeFrame,
      String relatedReminderGuideline,
      String inactiveFlag,
      String inactiveChangeDate,
      String ignoreOnNA,
      String sexSpecific,
      String priority,
      String rescissionDate,
      String customizedCohortLogic,
      String internalPatientCohortLogic,
      Double patientCohortFindingsCount,
      String patientCohortFindingsList,
      String customizedResolutionLogic,
      String internalResolutionLogic,
      Double resolutionFindingsCount,
      String resolutionFindingsList,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "811.9",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("30", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("31", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("32", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("32", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("34", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("35", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("36", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("36", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (printName != null && !printName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, printName);
      if (doInAdvanceTimeFrame != null && !doInAdvanceTimeFrame.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, doInAdvanceTimeFrame);
      if (relatedReminderGuideline != null && !relatedReminderGuideline.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, relatedReminderGuideline);
      if (inactiveFlag != null && !inactiveFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, inactiveFlag);
      if (inactiveChangeDate != null && !inactiveChangeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, inactiveChangeDate);
      if (ignoreOnNA != null && !ignoreOnNA.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, ignoreOnNA);
      if (sexSpecific != null && !sexSpecific.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, sexSpecific);
      if (priority != null && !priority.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, priority);
      if (rescissionDate != null && !rescissionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, rescissionDate);
      if (customizedCohortLogic != null && !customizedCohortLogic.isEmpty()) byNode.computeIfAbsent("30", k -> new LinkedHashMap<>()).put(1, customizedCohortLogic);
      if (internalPatientCohortLogic != null && !internalPatientCohortLogic.isEmpty()) byNode.computeIfAbsent("31", k -> new LinkedHashMap<>()).put(1, internalPatientCohortLogic);
      if (patientCohortFindingsCount != null) byNode.computeIfAbsent("32", k -> new LinkedHashMap<>()).put(1, String.valueOf(patientCohortFindingsCount));
      if (patientCohortFindingsList != null && !patientCohortFindingsList.isEmpty()) byNode.computeIfAbsent("32", k -> new LinkedHashMap<>()).put(2, patientCohortFindingsList);
      if (customizedResolutionLogic != null && !customizedResolutionLogic.isEmpty()) byNode.computeIfAbsent("34", k -> new LinkedHashMap<>()).put(1, customizedResolutionLogic);
      if (internalResolutionLogic != null && !internalResolutionLogic.isEmpty()) byNode.computeIfAbsent("35", k -> new LinkedHashMap<>()).put(1, internalResolutionLogic);
      if (resolutionFindingsCount != null) byNode.computeIfAbsent("36", k -> new LinkedHashMap<>()).put(1, String.valueOf(resolutionFindingsCount));
      if (resolutionFindingsList != null && !resolutionFindingsList.isEmpty()) byNode.computeIfAbsent("36", k -> new LinkedHashMap<>()).put(2, resolutionFindingsList);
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
      return new State(id, "PX", 507, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("px-507-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("px-507-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("px-507-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PX507Entity(EventSourcedEntityContext context) {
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

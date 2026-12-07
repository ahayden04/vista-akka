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
 *   Prefix: YT | Name: PSYCHODIAGNOSTICS | ^DIC(9.4) IEN: 2 | Wave: 2
 *   Owned FileMan Files: 30 (30 with live ^DD schemas, 216 total ^DD fields) | Primary File: #601.751 (^YTT(601.751,)
 *   Mapped RPCs: 98 | MUMPS Routines: 355
 */
@Component(id = "vista-yt-2")
public class YT2Entity extends EventSourcedEntity<YT2Entity.State, YT2Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("601.6:^YTT(601.6,", "601.71:^YTT(601.71,", "601.712:^YTT(601.712,", "601.72:^YTT(601.72,", "601.73:^YTT(601.73,", "601.74:^YTT(601.74,", "601.75:^YTT(601.75,", "601.751:^YTT(601.751,", "601.76:^YTT(601.76,", "601.77:^YTT(601.77,", "601.78:^YTT(601.78,", "601.781:^YTT(601.781,", "601.79:^YTT(601.79,", "601.81:^YTT(601.81,", "601.82:^YTT(601.82,", "601.83:^YTT(601.83,");
  public static final List<String> MAPPED_RPCS = List.of("YTAPI LISTALL", "YTAPI LISTONE", "YTAPI SCOREIT", "YTAPI SAVEIT", "YTAPI SHOWIT", "YTAPI SHOWALL", "YTAPI PREVIEW", "YTAPI OUTNOTE", "YTAPI NEW ASI", "YTRP INSTRUMENT REPORT", "YTAPI QUEST", "YTAPI PRIVLEGE", "YTAPI SAVE INCOMPLETES", "YTAPI GET INCOMPLETE", "YTAPI LIST INCOMPLETES", "YTAPI ASI LISTER");
  public static final String PRIMARY_FILE_NUM = "601.751";
  public static final int DD_FILES_TYPED = 30;
  public static final int DD_FIELDS_TYPED = 216;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("601.6", buildSchema_601_6());
    map.put("601.71", buildSchema_601_71());
    map.put("601.712", buildSchema_601_712());
    map.put("601.72", buildSchema_601_72());
    map.put("601.73", buildSchema_601_73());
    map.put("601.74", buildSchema_601_74());
    map.put("601.75", buildSchema_601_75());
    map.put("601.751", buildSchema_601_751());
    map.put("601.76", buildSchema_601_76());
    map.put("601.77", buildSchema_601_77());
    map.put("601.78", buildSchema_601_78());
    map.put("601.781", buildSchema_601_781());
    map.put("601.79", buildSchema_601_79());
    map.put("601.81", buildSchema_601_81());
    map.put("601.82", buildSchema_601_82());
    map.put("601.83", buildSchema_601_83());
    map.put("601.84", buildSchema_601_84());
    map.put("601.844", buildSchema_601_844());
    map.put("601.85", buildSchema_601_85());
    map.put("601.86", buildSchema_601_86());
    map.put("601.87", buildSchema_601_87());
    map.put("601.88", buildSchema_601_88());
    map.put("601.89", buildSchema_601_89());
    map.put("601.91", buildSchema_601_91());
    map.put("601.92", buildSchema_601_92());
    map.put("601.93", buildSchema_601_93());
    map.put("601.94", buildSchema_601_94());
    map.put("601.95", buildSchema_601_95());
    map.put("601.96", buildSchema_601_96());
    map.put("601.97", buildSchema_601_97());
    return Map.copyOf(map);
  }

  private static void addFields_601_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT NAME", "instrumentName", "POINTER", "0", "1", "601", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ALLOW MULTIPLE SCORING", "allowMultipleScoring", "SET_OF_CODES", "0", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("2", "EXECUTABLE SCORING CODE", "executableScoringCode", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT TYPE", "instrumentType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPROPRIATE FOR GUI INPUT", "appropriateForGuiInput", "SET_OF_CODES", "0", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("5", "OUTCOMES", "outcomes", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RESULTS", "results", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_601_6_0(list);
    return new FileManDD.FileSchema("601.6", "MH MULTIPLE SCORING", "^YTT(601.6,", List.copyOf(list));
  }

  private static void addFields_601_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRINT TITLE", "printTitle", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AUTHOR", "author", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PUBLISHER", "publisher", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PUBLICATION DATE", "publicationDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "REFERENCE", "reference", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "A PRIVILEGE", "aPrivilege", "POINTER", "1", "6", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "R PRIVILEGE", "rPrivilege", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OPERATIONAL", "operational", "SET_OF_CODES", "2", "2", "", List.of("Y:Yes", "N:No", "U:Under Development", "C:Clinical Reminder", "D:Dropped"), false));
    list.add(new FileManDD.FieldSpec("10.5", "HAS BEEN OPERATIONAL", "hasBeenOperational", "SET_OF_CODES", "2", "5", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("11", "REQUIRES LICENSE", "requiresLicense", "SET_OF_CODES", "2", "3", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("12", "PURPOSE", "purpose", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NORM SAMPLE", "normSample", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TARGET POPULATION", "targetPopulation", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ENTERED BY", "enteredBy", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ENTRY DATE", "entryDate", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LAST EDITED BY", "lastEditedBy", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LAST EDIT DATE", "lastEditDate", "DATE_FM", "6", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "IS NATIONAL TEST", "isNationalTest", "SET_OF_CODES", "6", "5", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("20", "LICENSE CURRENT", "licenseCurrent", "SET_OF_CODES", "2", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("21", "COPYRIGHT TEXT", "copyrightText", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REQUIRES SIGNATURE", "requiresSignature", "SET_OF_CODES", "8", "2", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("23", "IS LEGACY", "isLegacy", "SET_OF_CODES", "8", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("24", "SUBMIT TO NATIONAL DB", "submitToNationalDb", "SET_OF_CODES", "8", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("25", "IS COPYRIGHTED", "isCopyrighted", "SET_OF_CODES", "8", "5", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("26", "WRITE FULL TEXT", "writeFullText", "SET_OF_CODES", "8", "6", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("27", "DAYS TO RESTART", "daysToRestart", "NUMBER", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "GENERATE PNOTE", "generatePnote", "SET_OF_CODES", "8", "8", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("29", "TIU TITLE", "tiuTitle", "POINTER", "8", "9", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CONSULT NOTE TITLE", "consultNoteTitle", "POINTER", "8", "10", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "TAG FOR SCORING", "tagForScoring", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "ROUTINE FOR SCORING", "routineForScoring", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "SCORING REVISION", "scoringRevision", "NUMBER", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "STAFF ENTRY ONLY", "staffEntryOnly", "SET_OF_CODES", "9", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("95", "ROUTINE FOR SUICIDE RISK", "routineForSuicideRisk", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "TAG FOR SUICIDE RISK", "tagForSuicideRisk", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "YS_MHA_B.DLL VERSION", "ysMhaBDllVersion", "STRING", "VER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.02", "YS_MHA_B.DLL DATE/TIME", "ysMhaBDllDateTime", "DATE_FM", "VER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.03", "YS_MHA_AUX.DLL VERSION", "ysMhaAuxDllVersion", "STRING", "VER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.04", "YS_MHA_AUX.DLL DATE/TIME", "ysMhaAuxDllDateTime", "DATE_FM", "VER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CATEGORY", "category", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "INTERPRETIVE TEXT", "interpretiveText", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_601_71_0(list);
    return new FileManDD.FileSchema("601.71", "MH TESTS AND SURVEYS", "^YTT(601.71,", List.copyOf(list));
  }

  private static void addFields_601_712_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT", "instrument", "POINTER", "0", "1", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTRY CHECKSUM", "entryChecksum", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ENTRY SPECIFICATION", "entrySpecification", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_712() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_712_0(list);
    return new FileManDD.FileSchema("601.712", "MH TEST/SURVEY SPEC", "^YTT(601.712,", List.copyOf(list));
  }

  private static void addFields_601_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUESTION NUMBER", "questionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTION TEXT", "questionText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INTRODUCTION", "introduction", "POINTER", "2", "1", "601.73", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RESPONSE TYPE", "responseType", "POINTER", "2", "2", "601.74", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CHOICETYPE", "choicetype", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MIN", "min", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MAX", "max", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IS REQUIRED", "isRequired", "SET_OF_CODES", "2", "6", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("8", "HINT", "hint", "STRING", "2", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_601_72_0(list);
    return new FileManDD.FileSchema("601.72", "MH QUESTIONS", "^YTT(601.72,", List.copyOf(list));
  }

  private static void addFields_601_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTRODUCTION NUMBER", "introductionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INTRODUCTION TEXT", "introductionText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_73_0(list);
    return new FileManDD.FileSchema("601.73", "MH INTRODUCTIONS", "^YTT(601.73,", List.copyOf(list));
  }

  private static void addFields_601_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESPONSE TYPE NUMBER", "responseTypeNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RESPONSE TYPE", "responseType", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_74_0(list);
    return new FileManDD.FileSchema("601.74", "MH RESPONSE TYPES", "^YTT(601.74,", List.copyOf(list));
  }

  private static void addFields_601_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHOICES NUMBER", "choicesNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CHOICE TEXT", "choiceText", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LEGACY VALUE", "legacyValue", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_601_75_0(list);
    return new FileManDD.FileSchema("601.75", "MH CHOICES", "^YTT(601.75,", List.copyOf(list));
  }

  private static void addFields_601_751_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHOICETYPE ID", "choicetypeId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEQUENCE", "sequence", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CHOICE ID", "choiceId", "POINTER", "0", "3", "601.75", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CHOICE TEXT", "choiceText", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_751() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_751_0(list);
    return new FileManDD.FileSchema("601.751", "MH CHOICETYPES", "^YTT(601.751,", List.copyOf(list));
  }

  private static void addFields_601_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT CONTENT ID", "instrumentContentId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "POINTER", "0", "2", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUESTION SEQUENCE", "questionSequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QUESTION ID", "questionId", "POINTER", "0", "4", "601.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESIGNATOR", "designator", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUESTION TEXT", "questionText", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CHOICETYPE", "choicetype", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QUESTIONDISPLAYID", "questiondisplayid", "POINTER", "0", "6", "601.88", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INTRODISPLAYID", "introdisplayid", "POINTER", "0", "7", "601.88", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MHCHOICEDISPLAYID", "mhchoicedisplayid", "POINTER", "0", "8", "601.88", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_601_76_0(list);
    return new FileManDD.FileSchema("601.76", "MH INSTRUMENT CONTENT", "^YTT(601.76,", List.copyOf(list));
  }

  private static void addFields_601_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATTERY ID", "batteryId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BATTERY NAME", "batteryName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_601_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_77_0(list);
    return new FileManDD.FileSchema("601.77", "MH BATTERIES", "^YTT(601.77,", List.copyOf(list));
  }

  private static void addFields_601_78_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATTERY CONTENT ID", "batteryContentId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BATTERY ID", "batteryId", "POINTER", "0", "2", "601.77", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEQUENCE", "sequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT", "instrument", "POINTER", "0", "4", "601.71", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_78() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_78_0(list);
    return new FileManDD.FileSchema("601.78", "MH BATTERY CONTENTS", "^YTT(601.78,", List.copyOf(list));
  }

  private static void addFields_601_781_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BAT USERS ID", "batUsersId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BATTERY ID", "batteryId", "POINTER", "0", "3", "601.77", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_781() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_601_781_0(list);
    return new FileManDD.FileSchema("601.781", "MH BATTERY USERS", "^YTT(601.781,", List.copyOf(list));
  }

  private static void addFields_601_79_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "POINTER", "0", "2", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RULE ID", "ruleId", "POINTER", "0", "3", "601.82", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SKIPPED QUESTION ID", "skippedQuestionId", "POINTER", "0", "4", "601.72", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_601_79() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_79_0(list);
    return new FileManDD.FileSchema("601.79", "MH SKIPPED QUESTIONS", "^YTT(601.79,", List.copyOf(list));
  }

  private static void addFields_601_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "POINTER", "0", "2", "601.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIRSTQUESTION", "firstquestion", "POINTER", "0", "3", "601.72", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TABCAPTION", "tabcaption", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SECTIONCAPTION", "sectioncaption", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DISPLAYID", "displayid", "POINTER", "0", "6", "601.88", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_601_81_0(list);
    return new FileManDD.FileSchema("601.81", "MH SECTIONS", "^YTT(601.81,", List.copyOf(list));
  }

  private static void addFields_601_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE ID", "ruleId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IndexQuestion", "indexquestion", "POINTER", "0", "2", "601.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "IndexValue", "indexvalue", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IndexValueDataType", "indexvaluedatatype", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IndexOperator", "indexoperator", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BoolOperator", "booloperator", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TargetQuestion", "targetquestion", "POINTER", "0", "7", "601.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TargetValue", "targetvalue", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TargetValueDataType", "targetvaluedatatype", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TargetOperator", "targetoperator", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MessageText", "messagetext", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IsConsistencyCheck", "isconsistencycheck", "SET_OF_CODES", "2", "2", "", List.of("Y:Yes", "N:No"), false));
  }

  private static FileManDD.FileSchema buildSchema_601_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_601_82_0(list);
    return new FileManDD.FileSchema("601.82", "MH RULES", "^YTT(601.82,", List.copyOf(list));
  }

  private static void addFields_601_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "InstrumentID", "instrumentid", "POINTER", "0", "2", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QuestionID", "questionid", "POINTER", "0", "3", "601.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RuleID", "ruleid", "POINTER", "0", "4", "601.82", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_601_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_83_0(list);
    return new FileManDD.FileSchema("601.83", "MH INSTRUMENTRULES", "^YTT(601.83,", List.copyOf(list));
  }

  private static void addFields_601_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ADMINISTRATION NUMBER", "administrationNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INSTRUMENT NAME", "instrumentName", "POINTER", "0", "3", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE GIVEN", "dateGiven", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE SAVED", "dateSaved", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDERED BY", "orderedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ADMINISTERED BY", "administeredBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SIGNED", "signed", "SET_OF_CODES", "0", "8", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("8", "IS COMPLETE", "isComplete", "SET_OF_CODES", "0", "9", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("9", "NUMBER OF QUESTIONS ANSWERED", "numberOfQuestionsAnswered", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "2", "1", "", List.of("S:Successfully added to db", "T:Transmitted, not yet added", "E:Error"), false));
    list.add(new FileManDD.FieldSpec("12", "TRANSMISSION TIME", "transmissionTime", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOCATION", "location", "POINTER", "0", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SCORING REVISION", "scoringRevision", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ENTRY SOURCE", "entrySource", "POINTER", "0", "13", "601.844", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SUICIDE RISK", "suicideRisk", "SET_OF_CODES", "0", "14", "", List.of("0:NONE", "1:POSITIVE RESPONSE", "2:HIGH RISK", "3:BOTH HIGH RISK & POSITIVE RESPONSE", "9:EXPIRED"), false));
    list.add(new FileManDD.FieldSpec("17", "CONSULT", "consult", "POINTER", "0", "15", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SAVED BY", "savedBy", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "REVIEWED", "reviewed", "SET_OF_CODES", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PROGRESS NOTE GENERATED", "progressNoteGenerated", "SET_OF_CODES", "0", "18", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_601_84_0(list);
    return new FileManDD.FileSchema("601.84", "MH ADMINISTRATIONS", "^YTT(601.84,", List.copyOf(list));
  }

  private static void addFields_601_844_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_601_844() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_601_844_0(list);
    return new FileManDD.FileSchema("601.844", "MH ADMINISTRATION SOURCE", "^YTT(601.844,", List.copyOf(list));
  }

  private static void addFields_601_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ANSWER ID", "answerId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMINISTRATION ID", "administrationId", "POINTER", "0", "2", "601.84", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUESTION ID", "questionId", "POINTER", "0", "3", "601.72", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ANSWERS", "answers", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CHOICE ID", "choiceId", "POINTER", "0", "4", "601.75", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_601_85_0(list);
    return new FileManDD.FileSchema("601.85", "MH ANSWERS", "^YTT(601.85,", List.copyOf(list));
  }

  private static void addFields_601_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCALEGROUP ID", "scalegroupId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT ID", "instrumentId", "POINTER", "0", "2", "601.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SCALEGROUP NAME", "scalegroupName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "GROUP SEQUENCE", "groupSequence", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDINATE TITLE", "ordinateTitle", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORDINATEMIN", "ordinatemin", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ORDINATEINCREMENT", "ordinateincrement", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ORDINATEMAX", "ordinatemax", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "GRID1", "grid1", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "GRID2", "grid2", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "GRID3", "grid3", "NUMBER", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_601_86_0(list);
    return new FileManDD.FileSchema("601.86", "MH SCALEGROUPS", "^YTT(601.86,", List.copyOf(list));
  }

  private static void addFields_601_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCALE ID", "scaleId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCALEGROUP ID", "scalegroupId", "POINTER", "0", "2", "601.86", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCALE SEQUENCE", "scaleSequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SCALE NAME", "scaleName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "XLABEL", "xlabel", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_601_87_0(list);
    return new FileManDD.FileSchema("601.87", "MH SCALES", "^YTT(601.87,", List.copyOf(list));
  }

  private static void addFields_601_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPLAY NUMBER", "displayNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FONTNAME", "fontname", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FONTBOLD", "fontbold", "SET_OF_CODES", "0", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("3", "FONTITALIC", "fontitalic", "SET_OF_CODES", "0", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("4", "FONTUNDERLINED", "fontunderlined", "SET_OF_CODES", "0", "5", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("5", "FONTSIZE", "fontsize", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FONTCOLOR", "fontcolor", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ALIGNMENT", "alignment", "SET_OF_CODES", "0", "8", "", List.of("L:Left", "R:Right", "C:Center"), false));
    list.add(new FileManDD.FieldSpec("8", "LEFT", "left", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MASK", "mask", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COLUMNS", "columns", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMPONENT", "component", "SET_OF_CODES", "0", "12", "", List.of("RA:RadioGroup", "CK:CheckList", "CO:ComboBox", "LI:List", "ED:Edit", "MA:Mask Edit", "SP:Spin Edit", "ME:Memo", "DA:Date Picker", "TR:Track Bar", "OR:ORcombo Box", "NA:Not Applicable"), false));
  }

  private static FileManDD.FileSchema buildSchema_601_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_601_88_0(list);
    return new FileManDD.FileSchema("601.88", "MH DISPLAY", "^YTT(601.88,", List.copyOf(list));
  }

  private static void addFields_601_89_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHOICETYPEID", "choicetypeid", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CHOICEIDENTIFIER", "choiceidentifier", "SET_OF_CODES", "0", "2", "", List.of("N:None", "0:Zero", "1:One"), false));
  }

  private static FileManDD.FileSchema buildSchema_601_89() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_601_89_0(list);
    return new FileManDD.FileSchema("601.89", "MH CHOICEIDENTIFIERS", "^YTT(601.89,", List.copyOf(list));
  }

  private static void addFields_601_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "KEY ID", "keyId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Scale", "scale", "POINTER", "0", "2", "601.87", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "Question", "question", "POINTER", "0", "3", "601.72", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "Target", "target", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Value", "value", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_601_91_0(list);
    return new FileManDD.FileSchema("601.91", "MH SCORING KEYS", "^YTT(601.91,", List.copyOf(list));
  }

  private static void addFields_601_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESULT ID", "resultId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMINISTRATION", "administration", "POINTER", "0", "2", "601.84", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SCALE", "scale", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "RAW SCORE", "rawScore", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSFORMED SCORE 1", "transformedScore1", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSFORMED SCORE 2", "transformedScore2", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSFORMED SCORE 3", "transformedScore3", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INSTRUMENT", "instrument", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REVISION HISTORY", "revisionHistory", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_601_92_0(list);
    return new FileManDD.FileSchema("601.92", "MH RESULTS", "^YTT(601.92,", List.copyOf(list));
  }

  private static void addFields_601_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPORT NUMBER", "reportNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT", "instrument", "POINTER", "0", "2", "601.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RPT", "rpt", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_601_93_0(list);
    return new FileManDD.FileSchema("601.93", "MH REPORT", "^YTT(601.93,", List.copyOf(list));
  }

  private static void addFields_601_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID NUMBER", "idNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RESPONSE DATE", "responseDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT", "instrument", "POINTER", "0", "4", "601.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "QUESTION", "question", "POINTER", "0", "5", "601.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ANSWER", "answer", "POINTER", "0", "6", "601.75", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LEGACY VALUE", "legacyValue", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IS MULTIPLE CHOICE", "isMultipleChoice", "SET_OF_CODES", "0", "8", "", List.of("YES:Yes", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "USER", "user", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ANSWER TEXT", "answerText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HANDLE", "handle", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_601_94_0(list);
    return new FileManDD.FileSchema("601.94", "MH CR SCRATCH", "^YTT(601.94,", List.copyOf(list));
  }

  private static void addFields_601_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE", "source", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SPECIFICATION", "specification", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTALL HISTORY", "installHistory", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADDENDUM", "addendum", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_601_95_0(list);
    return new FileManDD.FileSchema("601.95", "MH INSTRUMENT EXCHANGE", "^YTT(601.95,", List.copyOf(list));
  }

  private static void addFields_601_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REVISION", "revision", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DIGEST", "digest", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CONTENT", "content", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_601_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_601_96_0(list);
    return new FileManDD.FileSchema("601.96", "MH STAGED DOCUMENTS", "^YTT(601.96,", List.copyOf(list));
  }

  private static void addFields_601_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_601_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_601_97_0(list);
    return new FileManDD.FileSchema("601.97", "MH INSTRUMENT CATEGORY", "^YTT(601.97,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(601.751) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double choicetypeId,
      Double sequence,
      String choiceId,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "601.751",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (choicetypeId != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(choicetypeId));
      if (sequence != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(sequence));
      if (choiceId != null && !choiceId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, choiceId);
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
      return new State(id, "YT", 2, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("yt-2-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("yt-2-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("yt-2-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public YT2Entity(EventSourcedEntityContext context) {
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

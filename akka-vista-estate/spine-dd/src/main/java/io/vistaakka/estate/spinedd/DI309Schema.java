package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: DI | Name: VA FILEMAN | ^DIC(9.4) IEN: 309 | Tier: retire
 *   Owned FileMan Files: 69 (69 with live ^DD schemas, 639 total ^DD fields)
 */
public final class DI309Schema {
  private DI309Schema() {}

  public static final String PRIMARY_FILE_NUM = "1.5216";
  public static final int DD_FILES_TYPED = 69;
  public static final int DD_FIELDS_TYPED = 639;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put(".11", buildSchema__11());
    map.put(".2", buildSchema__2());
    map.put(".31", buildSchema__31());
    map.put(".4", buildSchema__4());
    map.put(".401", buildSchema__401());
    map.put(".402", buildSchema__402());
    map.put(".403", buildSchema__403());
    map.put(".404", buildSchema__404());
    map.put(".44", buildSchema__44());
    map.put(".46", buildSchema__46());
    map.put(".5", buildSchema__5());
    map.put(".6", buildSchema__6());
    map.put(".7", buildSchema__7());
    map.put(".81", buildSchema__81());
    map.put(".83", buildSchema__83());
    map.put(".84", buildSchema__84());
    map.put(".85", buildSchema__85());
    map.put(".86", buildSchema__86());
    map.put(".87", buildSchema__87());
    map.put(".9", buildSchema__9());
    map.put("1", buildSchema_1());
    map.put("1.1", buildSchema_1_1());
    map.put("1.11", buildSchema_1_11());
    map.put("1.12", buildSchema_1_12());
    map.put("1.13", buildSchema_1_13());
    map.put("1.2", buildSchema_1_2());
    map.put("1.5", buildSchema_1_5());
    map.put("1.521", buildSchema_1_521());
    map.put("1.52101", buildSchema_1_52101());
    map.put("1.5211", buildSchema_1_5211());
    map.put("1.5212", buildSchema_1_5212());
    map.put("1.5213", buildSchema_1_5213());
    map.put("1.5214", buildSchema_1_5214());
    map.put("1.5215", buildSchema_1_5215());
    map.put("1.5216", buildSchema_1_5216());
    map.put("1.5217", buildSchema_1_5217());
    map.put("1.5218", buildSchema_1_5218());
    map.put("1.5219", buildSchema_1_5219());
    map.put("1.52191", buildSchema_1_52191());
    map.put("1.52192", buildSchema_1_52192());
    map.put("1.6", buildSchema_1_6());
    map.put("1.61", buildSchema_1_61());
    map.put("1.62", buildSchema_1_62());
    map.put("1.71", buildSchema_1_71());
    map.put("1.72", buildSchema_1_72());
    map.put("10.2", buildSchema_10_2());
    map.put("10.3", buildSchema_10_3());
    map.put("12", buildSchema_12());
    map.put("130.4", buildSchema_130_4());
    map.put("150.9", buildSchema_150_9());
    map.put("19.2", buildSchema_19_2());
    map.put("19.8", buildSchema_19_8());
    map.put("20.11", buildSchema_20_11());
    map.put("220.1", buildSchema_220_1());
    map.put("24", buildSchema_24());
    map.put("26", buildSchema_26());
    map.put("4.001", buildSchema_4_001());
    map.put("4.005", buildSchema_4_005());
    map.put("4.009", buildSchema_4_009());
    map.put("4.05", buildSchema_4_05());
    map.put("45.00046", buildSchema_45_00046());
    map.put("580950.1", buildSchema_580950_1());
    map.put("580950.4", buildSchema_580950_4());
    map.put("580950.5", buildSchema_580950_5());
    map.put("580950.6", buildSchema_580950_6());
    map.put("580950.7", buildSchema_580950_7());
    map.put("580950.8", buildSchema_580950_8());
    map.put("7", buildSchema_7());
    map.put("7.1", buildSchema_7_1());
    return Map.copyOf(map);
  }

  private static void addFields__11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE", "file", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DESCRIPTION", "description", "WORD_PROCESSING", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("R:REGULAR", "MU:MUMPS"), true));
    list.add(new FileManDD.FieldSpec(".4", "EXECUTION", "execution", "SET_OF_CODES", "0", "6", "", List.of("F:FIELD", "R:RECORD"), true));
    list.add(new FileManDD.FieldSpec(".41", "ACTIVITY", "activity", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".42", "USE", "use", "SET_OF_CODES", "0", "14", "", List.of("LS:LOOKUP & SORTING", "S:SORTING ONLY", "A:ACTION"), false));
    list.add(new FileManDD.FieldSpec(".5", "ROOT TYPE", "rootType", "SET_OF_CODES", "0", "8", "", List.of("I:INDEX FILE", "W:WHOLE FILE"), false));
    list.add(new FileManDD.FieldSpec(".51", "ROOT FILE", "rootFile", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "SET LOGIC", "setLogic", "STRING", "1", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "OVERFLOW SET LOGIC", "overflowSetLogic", "MULTIPLE", "1.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "SET CONDITION", "setCondition", "STRING", "1.3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SET CONDITION CODE", "setConditionCode", "STRING", "1.4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "KILL LOGIC", "killLogic", "STRING", "2", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.2", "OVERFLOW KILL LOGIC", "overflowKillLogic", "MULTIPLE", "2.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "KILL CONDITION", "killCondition", "STRING", "2.3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "KILL CONDITION CODE", "killConditionCode", "STRING", "2.4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "KILL ENTIRE INDEX CODE", "killEntireIndexCode", "STRING", "2.5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "CROSS-REFERENCE VALUES", "crossReferenceValues", "MULTIPLE", "11.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("666", "RE-INDEXING", "reIndexing", "SET_OF_CODES", "NOREINDEX", "1", "", List.of("1:NO RE-INDEXING ALLOWED", "0:ALLOW REINDEXING"), false));
  }

  private static FileManDD.FileSchema buildSchema__11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields__11_0(list);
    return new FileManDD.FileSchema(".11", "INDEX", "^DD(\"IX\",", List.copyOf(list));
  }

  private static void addFields__2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESTINATION", "destination", "POINTER", "0", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields__2_0(list);
    return new FileManDD.FileSchema(".2", "DESTINATION", "^DIC(.2,", List.copyOf(list));
  }

  private static void addFields__31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE", "file", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRIORITY", "priority", "SET_OF_CODES", "0", "3", "", List.of("P:PRIMARY", "S:SECONDARY"), true));
    list.add(new FileManDD.FieldSpec("2", "FIELD", "field", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIQUENESS INDEX", "uniquenessIndex", "POINTER", "0", "4", ".11", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields__31_0(list);
    return new FileManDD.FileSchema(".31", "KEY", "^DD(\"KEY\",", List.copyOf(list));
  }

  private static void addFields__4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "READ ACCESS", "readAccess", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FILE", "file", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER #", "user", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WRITE ACCESS", "writeAccess", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TEMPLATE TYPE", "templateType", "SET_OF_CODES", "0", "8", "", List.of("1:FILEGRAM", "2:EXTRACT", "3:EXPORT", "7:SELECTED EXPORT FIELDS"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "%D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DESTINATION FILE", "destinationFile", "POINTER", "0", "9", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "FILEGRAM/EXTR FILE", "filegramExtrFile", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EXPORT FIELD", "exportField", "MULTIPLE", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "EXPORT FORMAT", "exportFormat", "POINTER", "105", "1", ".44", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "EXPORT TEMPLATE CREATED?", "exportTemplateCreated", "SET_OF_CODES", "105", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("115", "MULTIPLE PATH", "multiplePath", "STRING", "105", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("704", "HEADER", "header", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("707", "SUB-HEADER SUPPRESSED", "subHeaderSuppressed", "SET_OF_CODES", "SUB", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("709.1", "LANGUAGE OF HEADING", "languageOfHeading", "POINTER", "HLANG", "1", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("1620", "PRINT FIELDS", "printFields", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1815", "ROUTINE INVOKED", "routineInvoked", "STRING", "ROU", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1816", "PREVIOUS ROUTINE INVOKED", "previousRoutineInvoked", "STRING", "ROUOLD", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1819", "COMPILED", "compiled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1819.1", "LANGUAGE IN WHICH COMPILED", "languageInWhichCompiled", "POINTER", "ROULANG", "1", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "BUILD(S)", "buildS", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21409", "CANONIC FOR THIS FILE", "canonicForThisFile", "SET_OF_CODES", "CANONIC", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema__4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields__4_0(list);
    return new FileManDD.FileSchema(".4", "PRINT TEMPLATE", "^DIPT(", List.copyOf(list));
  }

  private static void addFields__401_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "READ ACCESS", "readAccess", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FILE", "file", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER #", "user", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WRITE ACCESS", "writeAccess", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TEMPLATE TYPE", "templateType", "SET_OF_CODES", "0", "8", "", List.of("1:ARCHIVING SEARCH"), false));
    list.add(new FileManDD.FieldSpec("9", "SEARCH COMPLETE DATE", "searchCompleteDate", "DATE_FM", "QR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "%D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TOTAL RECORDS SELECTED", "totalRecordsSelected", "NUMBER", "QR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SEARCH SPECIFICATIONS", "searchSpecifications", "WORD_PROCESSING", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1620", "SORT FIELDS", "sortFields", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1621", "SORT FIELD DATA", "sortFieldData", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1622", "BY(0)", "by0", "STRING", "BY0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1623", "L(0)", "l0", "NUMBER", "BY0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1624", "SORT RANGE DATA FOR BY(0)", "sortRangeDataForBy0", "MULTIPLE", "BY0D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1815", "ROUTINE INVOKED", "routineInvoked", "STRING", "ROU", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1816", "PREVIOUS ROUTINE INVOKED", "previousRoutineInvoked", "STRING", "ROUOLD", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1819", "COMPILED", "compiled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6666", "ENTRIES", "entries", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "BUILD(S)", "buildS", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21409", "CANONIC FOR THIS FILE", "canonicForThisFile", "SET_OF_CODES", "CANONIC", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("491620", "PRINT TEMPLATE", "printTemplate", "STRING", "DIPT", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__401() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields__401_0(list);
    return new FileManDD.FileSchema(".401", "SORT TEMPLATE", "^DIBT(", List.copyOf(list));
  }

  private static void addFields__402_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "READ ACCESS", "readAccess", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FILE", "file", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER #", "user", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WRITE ACCESS", "writeAccess", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "%D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1620", "EDIT FIELDS", "editFields", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1815", "ROUTINE INVOKED", "routineInvoked", "STRING", "ROU", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1816", "PREVIOUS ROUTINE INVOKED", "previousRoutineInvoked", "STRING", "ROUOLD", "E1,13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1819", "COMPILED", "compiled", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "BUILD(S)", "buildS", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21409", "CANONIC FOR THIS FILE", "canonicForThisFile", "SET_OF_CODES", "CANONIC", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema__402() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields__402_0(list);
    return new FileManDD.FileSchema(".402", "INPUT TEMPLATE", "^DIE(", List.copyOf(list));
  }

  private static void addFields__403_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "READ ACCESS", "readAccess", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WRITE ACCESS", "writeAccess", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CREATOR", "creator", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE CREATED", "dateCreated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TITLE", "title", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRIMARY FILE", "primaryFile", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DISPLAY ONLY", "displayOnly", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "FORM ONLY", "formOnly", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "COMPILED", "compiled", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "PRE ACTION", "preAction", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "POST ACTION", "postAction", "STRING", "12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "POST SAVE", "postSave", "STRING", "14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DESCRIPTION", "description", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATA VALIDATION", "dataValidation", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "RECORD SELECTION PAGE", "recordSelectionPage", "NUMBER", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PAGE", "page", "MULTIPLE", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "BUILD(S)", "buildS", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__403() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields__403_0(list);
    return new FileManDD.FileSchema(".403", "FORM", "^DIST(.403,", List.copyOf(list));
  }

  private static void addFields__404_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATA DICTIONARY NUMBER", "dataDictionaryNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISABLE NAVIGATION", "disableNavigation", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES", "2:OUTOK"), false));
    list.add(new FileManDD.FieldSpec("11", "PRE ACTION", "preAction", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "POST ACTION", "postAction", "STRING", "12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DESCRIPTION", "description", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "FIELD", "field", "MULTIPLE", "40", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__404() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields__404_0(list);
    return new FileManDD.FileSchema(".404", "BLOCK", "^DIST(.404,", List.copyOf(list));
  }

  private static void addFields__44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELD DELIMITER", "fieldDelimiter", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECORD DELIMITER", "recordDelimiter", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LINE CONTINUATION CHARACTER", "lineContinuationCharacter", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LINE CONTINUATION LOCATION", "lineContinuationLocation", "SET_OF_CODES", "0", "5", "", List.of("e:END OF LINE", "b:BEGINNING OF LINE"), false));
    list.add(new FileManDD.FieldSpec("5", "RECORD LENGTH FIXED?", "recordLengthFixed", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "NEED FOREIGN FIELD NAMES?", "needForeignFieldNames", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "MAXIMUM OUTPUT LENGTH", "maximumOutputLength", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QUOTE NON-NUMERIC FIELDS?", "quoteNonNumericFields", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "PROMPT FOR DATA TYPE?", "promptForDataType", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "SEND LAST FIELD DELIMITER?", "sendLastFieldDelimiter", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "SUBSTITUTE FOR NULL", "substituteForNull", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FILE HEADER", "fileHeader", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FILE TRAILER", "fileTrailer", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DATE FORMAT", "dateFormat", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "USAGE NOTES", "usageNotes", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "FORMAT USED?", "formatUsed", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("50", "OTHER NAME FOR FORMAT", "otherNameForFormat", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields__44_0(list);
    return new FileManDD.FileSchema(".44", "FOREIGN FORMAT", "^DIST(.44,", List.copyOf(list));
  }

  private static void addFields__46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "READ ACCESS", "readAccess", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIMARY FILE", "primaryFile", "POINTER", "0", "4", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WRITE ACCESS", "writeAccess", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "IMPORT FIELDS", "importFields", "MULTIPLE", "30", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields__46_0(list);
    return new FileManDD.FileSchema(".46", "IMPORT TEMPLATE", "^DIST(.46,", List.copyOf(list));
  }

  private static void addFields__5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MUMPS CODE", "mumpsCode", "STRING", "1", "E1,255", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXPLANATION", "explanation", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE-VALUED", "dateValued", "SET_OF_CODES", "2", "1", "", List.of("D:YES", "X:NO", "O:OPTIONAL (DEPENDS ON VALUE OF ARGUMENT)"), false));
    list.add(new FileManDD.FieldSpec("9", "NUMBER OF ARGUMENTS", "numberOfArguments", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "WORD-PROCESSING", "wordProcessing", "SET_OF_CODES", "10", "1", "", List.of("W:MEANINGFUL ONLY FOR W-P"), false));
  }

  private static FileManDD.FileSchema buildSchema__5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields__5_0(list);
    return new FileManDD.FileSchema(".5", "FUNCTION", "^DD(\"FUNC\",", List.copyOf(list));
  }

  private static void addFields__6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FIELD NUMBER", "fieldNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("E:EDIT", "N:NEW", "D:DELETE"), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE UPDATED", "dateUpdated", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "USER", "user", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ATTRIBUTE NAME", "attributeName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ATTRIBUTE NUMBER", "attributeNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILE NUMBER", "fileNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "OLD VALUE", "oldValue", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "OLD VALUE(S)", "oldValueS", "WORD_PROCESSING", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NEW VALUE", "newValue", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "NEW VALUE(S)", "newValueS", "WORD_PROCESSING", "2.1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields__6_0(list);
    return new FileManDD.FileSchema(".6", "DD AUDIT", "^DDA(", List.copyOf(list));
  }

  private static void addFields__7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BREAK LOGIC", "breakLogic", "STRING", "1", "E1,250", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "GLOBAL LENGTH (MAX)", "globalLengthMax", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ROUTINE SIZE (MAX)", "routineSizeMax", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CLOSING PRINCIPAL DEVICE", "closingPrincipalDevice", "SET_OF_CODES", "0", "5", "", List.of("1:ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("5", "NEW COMMAND", "newCommand", "SET_OF_CODES", "0", "6", "", List.of("1:SUPPORTED"), false));
    list.add(new FileManDD.FieldSpec("7", "INDIVIDUAL SUBSCRIPT LENGTH", "individualSubscriptLength", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SAVE SYMBOL TABLE", "saveSymbolTable", "STRING", "8", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RIGHT MARGIN", "rightMargin", "STRING", "RM", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CHECK EXISTENCE OF UCI", "checkExistenceOfUci", "STRING", "UCICHECK", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ECHO OFF", "echoOff", "STRING", "EOFF", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ECHO ON", "echoOn", "STRING", "EON", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TURN OFF READ TERMINATORS", "turnOffReadTerminators", "STRING", "TRMOFF", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TURN ON READ TERMINATORS", "turnOnReadTerminators", "STRING", "TRMON", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "GET READ TERMINATOR", "getReadTerminator", "STRING", "TRMRD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DISABLE TYPE AHEAD BUFFERING", "disableTypeAheadBuffering", "STRING", "NO-TYPE-AHEAD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ENABLE TYPE AHEAD BUFFERING", "enableTypeAheadBuffering", "STRING", "TYPE-AHEAD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("419", "MINIMUM SAFE $S", "minimumSafeS", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1820", "ROUTINE EXISTENCE TEST", "routineExistenceTest", "STRING", "18", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2425", "SET $X & $Y FROM 'IOX' & 'IOY'", "setXYFromIoxIoy", "STRING", "XY", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2619", "ZSAVE CODE", "zsaveCode", "STRING", "ZS", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2620", "DELETE ROUTINE", "deleteRoutine", "STRING", "DEL", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2621", "LOAD ROUTINE INTO ARRAY", "loadRoutineIntoArray", "STRING", "LOAD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2622", "SELECT ROUTINES", "selectRoutines", "STRING", "RSEL", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "HIGHEST CHARACTER VALUE", "highestCharacterValue", "STRING", "HIGHESTCHAR", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190416", "WRITE FROM SDP", "writeFromSdp", "STRING", "SDP", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190416.1", "FIND SDP END", "findSdpEnd", "STRING", "SDPEND", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields__7_0(list);
    return new FileManDD.FileSchema(".7", "MUMPS OPERATING SYSTEM", "^DD(\"OS\",", List.copyOf(list));
  }

  private static void addFields__81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INTERNAL REPRESENTATION", "internalRepresentation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STANDARD PROMPT", "standardPrompt", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SORT BY EXTERNAL?", "sortByExternal", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "SHORT DESCRIPTION", "shortDescription", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DESCRIPTION", "description", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FIELDS DEFINED BY THIS TYPE", "fieldsDefinedByThisType", "MULTIPLE", "41", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROPERTY", "property", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "METHOD", "method", "MULTIPLE", "201", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields__81_0(list);
    return new FileManDD.FileSchema(".81", "DATA TYPE", "^DI(.81,", List.copyOf(list));
  }

  private static void addFields__83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROUTINE NUMBER", "routineNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IN USE", "inUse", "SET_OF_CODES", "0", "2", "", List.of("y:YES, NUMBER IS IN USE", "n:NOT IN USE"), false));
  }

  private static FileManDD.FileSchema buildSchema__83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields__83_0(list);
    return new FileManDD.FileSchema(".83", "COMPILED ROUTINE", "^DI(.83,", List.copyOf(list));
  }

  private static void addFields__84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIALOG NUMBER", "dialogNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:ERROR", "2:GENERAL MESSAGE", "3:HELP"), true));
    list.add(new FileManDD.FieldSpec("1.2", "PACKAGE", "packageVal", "POINTER", "0", "4", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INTERNAL PARAMETERS NEEDED", "internalParametersNeeded", "SET_OF_CODES", "0", "3", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "TEXT", "text", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PARAMETER", "parameter", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "POST MESSAGE ACTION", "postMessageAction", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TRANSLATION", "translation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CALLED FROM ENTRY POINTS", "calledFromEntryPoints", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields__84_0(list);
    return new FileManDD.FileSchema(".84", "DIALOG", "^DI(.84,", List.copyOf(list));
  }

  private static void addFields__85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ID NUMBER", "idNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TWO LETTER CODE", "twoLetterCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "THREE LETTER CODE", "threeLetterCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FOUR LETTER CODE", "fourLetterCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ALTERNATE THREE LETTER CODE", "alternateThreeLetterCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SCOPE", "scope", "SET_OF_CODES", "0", "6", "", List.of("I:Individual", "M:Macrolanguage", "C:Collective", "S:Special", "L:Local"), false));
    list.add(new FileManDD.FieldSpec(".07", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("L:Living", "C:Constructed", "A:Ancient", "H:Historical", "E:Extinct"), false));
    list.add(new FileManDD.FieldSpec(".08", "LINGUISTIC CATEGORY", "linguisticCategory", "POINTER", "0", "8", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "MEMBER OF LANGUAGE SET", "memberOfLanguageSet", "POINTER", "0", "9", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ALTERNATE NAME", "alternateName", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "ORDINAL NUMBER FORMAT", "ordinalNumberFormat", "STRING", "ORD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "DATE/TIME FORMAT", "dateTimeFormat", "STRING", "DD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.21", "DATE/TIME FORMAT (FMTE)", "dateTimeFormatFmte", "STRING", "FMTE", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.22", "TIME", "time", "STRING", "TIME", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "CARDINAL NUMBER FORMAT", "cardinalNumberFormat", "STRING", "CRD", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "UPPERCASE CONVERSION", "uppercaseConversion", "STRING", "UC", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "LOWERCASE CONVERSION", "lowercaseConversion", "STRING", "LC", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "DATE INPUT", "dateInput", "STRING", "20.2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields__85_0(list);
    return new FileManDD.FileSchema(".85", "LANGUAGE", "^DI(.85,", List.copyOf(list));
  }

  private static void addFields__86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SHORT DESCRIPTION", "shortDescription", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DESCRIPTION", "description", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "DATA TYPE", "dataType", "POINTER", "41", "1", ".81", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DIR(0)", "dir0", "STRING", "42", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields__86_0(list);
    return new FileManDD.FileSchema(".86", "DATA TYPE PROPERTY", "^DI(.86,", List.copyOf(list));
  }

  private static void addFields__87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "SHORT DESCRIPTION", "shortDescription", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DESCRIPTION", "description", "WORD_PROCESSING", "21", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields__87_0(list);
    return new FileManDD.FileSchema(".87", "DATA TYPE METHOD", "^DI(.87,", List.copyOf(list));
  }

  private static void addFields__9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LOOKUP TERM", "lookupTerm", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATA DICTIONARY NUMBER", "dataDictionaryNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FIELD NUMBER", "fieldNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATA", "data", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "OBJECT NAME", "objectName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LAST UPDATED", "lastUpdated", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.6", "BUILD(S)", "buildS", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TYPE", "type", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema__9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields__9_0(list);
    return new FileManDD.FileSchema(".9", "META DATA DICTIONARY", "^DDD(", List.copyOf(list));
  }

  private static void addFields_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GLOBAL NAME", "globalName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.008", "TRANSLATION", "translation", "MULTIPLE", "ALANG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ENTRIES", "entries", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "%D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "APPLICATION GROUP", "applicationGroup", "MULTIPLE", "%", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DEVELOPER", "developer", "POINTER", "%A", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE", "date", "DATE_FM", "%A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.214", "LAST DD MODIFICATION", "lastDdModification", "DATE_FM", "%MSC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DD ACCESS", "ddAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "RD ACCESS", "rdAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "WR ACCESS", "wrAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DEL ACCESS", "delAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "LAYGO ACCESS", "laygoAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "AUDIT ACCESS", "auditAccess", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LOOKUP PROGRAM", "lookupProgram", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "VERSION", "version", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.1", "DISTRIBUTION PACKAGE", "distributionPackage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.2", "PACKAGE REVISION DATA", "packageRevisionData", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ARCHIVE FILE", "archiveFile", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1815", "COMPILED X-REF ROUTINE", "compiledXRefRoutine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1816", "OLD COMPILED X-REF ROUTINE", "oldCompiledXRefRoutine", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1819", "COMPILED CROSS-REFERENCES", "compiledCrossReferences", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21400", "BUILD", "build", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_1_0(list);
    return new FileManDD.FileSchema("1", "FILE", "^DIC(", List.copyOf(list));
  }

  private static void addFields_1_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "INTERNAL ENTRY NUMBER", "internalEntryNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME RECORDED", "dateTimeRecorded", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FIELD NUMBER", "fieldNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "USER", "user", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "RECORD ADDED", "recordAdded", "SET_OF_CODES", "0", "5", "", List.of("A:Added Record"), false));
    list.add(new FileManDD.FieldSpec(".06", "ACCESSED", "accessed", "SET_OF_CODES", "0", "6", "", List.of("i:INQUIRED TO ENTRY"), false));
    list.add(new FileManDD.FieldSpec("1", "ENTRY NAME", "entryName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "FIELD NAME", "fieldName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OLD VALUE", "oldValue", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "OLD INTERNAL VALUE", "oldInternalValue", "STRING", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.14", "OLD W-P TEXT", "oldWPText", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DATATYPE OF OLD VALUE", "datatypeOfOldValue", "SET_OF_CODES", "2.1", "2", "", List.of("S:SET", "P:POINTER", "V:VARIABLE POINTER"), false));
    list.add(new FileManDD.FieldSpec("2.9", "PATIENT", "patient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NEW VALUE", "newValue", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "NEW INTERNAL VALUE", "newInternalValue", "STRING", "3.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "DATATYPE OF NEW VALUE", "datatypeOfNewValue", "SET_OF_CODES", "3.1", "2", "", List.of("S:SET", "P:POINTER", "V:VARIABLE POINTER"), false));
    list.add(new FileManDD.FieldSpec("4.1", "MENU OPTION USED", "menuOptionUsed", "POINTER", "4.1", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "PROTOCOL or OPTION USED", "protocolOrOptionUsed", "POINTER", "4.1", "2", "VARIABLE", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_1_1_0(list);
    return new FileManDD.FileSchema("1.1", "AUDIT", "^DIA(", List.copyOf(list));
  }

  private static void addFields_1_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARCHIVE NUMBER", "archiveNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE", "file", "POINTER", "0", "2", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEARCH TEMPLATE", "searchTemplate", "POINTER", "0", "3", ".401", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PRINT TEMPLATE", "printTemplate", "POINTER", "0", "4", ".4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SELECT DATE", "selectDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ARCHIVER", "archiver", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NUMBER OF ITEMS TO ARCHIVE", "numberOfItemsToArchive", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "ARCHIVAL STATUS", "archivalStatus", "SET_OF_CODES", "0", "8", "", List.of("1:SELECTED", "2:EDITED", "4:ARCHIVED (TEMPORARY)", "5:ARCHIVED (PERMANENT)", "6:UPDATED DESTINATION FILE", "90:PURGED"), false));
    list.add(new FileManDD.FieldSpec("8", "SELECTOR", "selector", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PURGER", "purger", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ARCHIVE DATE", "archiveDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PURGE DATE", "purgeDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE LAST PRINTED", "dateLastPrinted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ARCHIVING ACTION IN PROGRESS", "archivingActionInProgress", "SET_OF_CODES", "0", "14", "", List.of("1:SELECTION", "2:EDITING", "4:ARCHIVING (TEMPORARY)", "5:ARCHIVING (PERMANENT)", "6:UPDATING DESTINATION FILE", "90:PURGING", "99:CANCELLING"), false));
    list.add(new FileManDD.FieldSpec("14", "DATE/TIME ACTIVITY BEGAN", "dateTimeActivityBegan", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "USER PERFORMING ACTION", "userPerformingAction", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TYPE OF ARCHIVE", "typeOfArchive", "SET_OF_CODES", "0", "17", "", List.of("0:ARCHIVING", "1:EXTRACT"), false));
    list.add(new FileManDD.FieldSpec("17", "DESTINATION FILE", "destinationFile", "POINTER", "0", "18", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ARCHIVE DEVICE LABEL", "archiveDeviceLabel", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SUBFILE NUMBER", "subfileNumber", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SUBFILE SUBSCRIPTS", "subfileSubscripts", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUBFILE SCREEN", "subfileScreen", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DATA", "data", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DESTINATION FILE ENTRIES", "destinationFileEntries", "MULTIPLE", "EX", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_1_11_0(list);
    return new FileManDD.FileSchema("1.11", "ARCHIVAL ACTIVITY", "^DIAR(1.11,", List.copyOf(list));
  }

  private static void addFields_1_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SENT/INSTALLED", "sentInstalled", "SET_OF_CODES", "0", "2", "", List.of("s:SENT", "i:INSTALLED", "u:UNSUCCESSFUL"), true));
    list.add(new FileManDD.FieldSpec(".03", "USER", "user", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "FILE", "file", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "MESSAGE", "message", "POINTER", "0", "6", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILEGRAM", "filegram", "POINTER", "0", "7", ".4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_1_12_0(list);
    return new FileManDD.FileSchema("1.12", "FILEGRAM HISTORY", "^DIAR(1.12,", List.copyOf(list));
  }

  private static void addFields_1_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "FILEGRAM NUMBER", "filegramNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "LINE OF ERROR", "lineOfError", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR CODE", "errorCode", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2100", "FILEGRAM", "filegram", "WORD_PROCESSING", "21", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_1_13_0(list);
    return new FileManDD.FileSchema("1.13", "FILEGRAM ERROR LOG", "^DIAR(1.13,", List.copyOf(list));
  }

  private static void addFields_1_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVATION CODE FROM DIWE", "activationCodeFromDiwe", "STRING", "1", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "OK TO RUN TEST", "okToRunTest", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RETURN TO CALLING EDITOR", "returnToCallingEditor", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DESCRIPTION", "description", "WORD_PROCESSING", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1_2_0(list);
    return new FileManDD.FileSchema("1.2", "ALTERNATE EDITOR", "^DIST(1.2,", List.copyOf(list));
  }

  private static void addFields_1_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT FILE NUMBER", "defaultFileNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SORT BY", "sortBy", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FILTER BY", "filterBy", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "READ ONLY", "readOnly", "SET_OF_CODES", "0", "5", "", List.of("1:READONLY"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATA MODEL", "dataModel", "SET_OF_CODES", "0", "6", "", List.of("S:SDA", "F:FHIR"), false));
    list.add(new FileManDD.FieldSpec(".1", "DISPLAY NAME", "displayName", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "KEY ITEM", "keyItem", "STRING", "ID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "KEY FIELD NUMBER", "keyFieldNumber", "NUMBER", "ID", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "KEY CODSYS", "keyCodsys", "STRING", "ID", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "KEY XREF", "keyXref", "STRING", "ID", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GET ENTRY ACTION", "getEntryAction", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GET EXIT ACTION", "getExitAction", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "GET ID ACTION", "getIdAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "GET QUERY ROUTINE", "getQueryRoutine", "STRING", "5", "E1,99", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "SCREEN", "screen", "STRING", "5.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PUT ENTRY ACTION", "putEntryAction", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PUT EXIT ACTION", "putExitAction", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PUT ID ACTION", "putIdAction", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PUT CREATE ACTION", "putCreateAction", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DELETE ENTRY ACTION", "deleteEntryAction", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DELETE EXIT ACTION", "deleteExitAction", "STRING", "12", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DELETE ID ACTION", "deleteIdAction", "STRING", "13", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "POST ENTRY ACTION", "postEntryAction", "STRING", "14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "POST EXIT ACTION", "postExitAction", "STRING", "15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "POST ID ACTION", "postIdAction", "STRING", "16", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "POST CREATE ACTION", "postCreateAction", "STRING", "18", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DESCRIPTION", "description", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "GET POLICY", "getPolicy", "POINTER", "DAC", "1", "1.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "PUT POLICY", "putPolicy", "POINTER", "DAC", "2", "1.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.3", "DELETE POLICY", "deletePolicy", "POINTER", "DAC", "3", "1.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "POST POLICY", "postPolicy", "POINTER", "DAC", "4", "1.61", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_1_5_0(list);
    return new FileManDD.FileSchema("1.5", "ENTITY", "^DDE(", List.copyOf(list));
  }

  private static void addFields_1_521_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "S_NAME", "sName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "S_SECURITY", "sSecurity", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "S_DESCRIPTION", "sDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_521() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_1_521_0(list);
    return new FileManDD.FileSchema("1.521", "SQLI_SCHEMA", "^DMSQ(\"S\",", List.copyOf(list));
  }

  private static void addFields_1_52101_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "KEY_WORD", "keyWord", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_1_52101() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_1_52101_0(list);
    return new FileManDD.FileSchema("1.52101", "SQLI_KEY_WORD", "^DMSQ(\"K\",", List.copyOf(list));
  }

  private static void addFields_1_5211_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "D_NAME", "dName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "D_COMMENT", "dComment", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "D_OUTPUT_STRATEGY", "dOutputStrategy", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "D_OUTPUT_FORMAT", "dOutputFormat", "POINTER", "0", "3", "1.5214", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5211() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_1_5211_0(list);
    return new FileManDD.FileSchema("1.5211", "SQLI_DATA_TYPE", "^DMSQ(\"DT\",", List.copyOf(list));
  }

  private static void addFields_1_5212_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DM_NAME", "dmName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DM_DATA_TYPE", "dmDataType", "POINTER", "0", "2", "1.5211", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DM_COMMENT", "dmComment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DM_TABLE", "dmTable", "POINTER", "0", "4", "1.5215", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DM_WIDTH", "dmWidth", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DM_SCALE", "dmScale", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DM_OUTPUT_FORMAT", "dmOutputFormat", "POINTER", "0", "7", "1.5214", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DM_INT_EXPR", "dmIntExpr", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DM_INT_EXEC", "dmIntExec", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DM_BASE_EXPR", "dmBaseExpr", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DM_BASE_EXEC", "dmBaseExec", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DM_FILEMAN_FIELD_TYPE", "dmFilemanFieldType", "SET_OF_CODES", "0", "8", "", List.of("F:FREE TEXT", "N:NUMERIC", "P:POINTER", "D:DATE", "W:WORD-PROCESSING", "K:MUMPS", "B:BOOLEAN", "S:SET-OF-CODES", "V:VARIABLE POINTER"), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5212() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_1_5212_0(list);
    return new FileManDD.FileSchema("1.5212", "SQLI_DOMAIN", "^DMSQ(\"DM\",", List.copyOf(list));
  }

  private static void addFields_1_5213_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "KF_NAME", "kfName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "KF_DATA_TYPE", "kfDataType", "POINTER", "0", "2", "1.5211", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "KF_COMMENT", "kfComment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "KF_INT_EXPR", "kfIntExpr", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "KF_INT_EXEC", "kfIntExec", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5213() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1_5213_0(list);
    return new FileManDD.FileSchema("1.5213", "SQLI_KEY_FORMAT", "^DMSQ(\"KF\",", List.copyOf(list));
  }

  private static void addFields_1_5214_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OF_NAME", "ofName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OF_DATA_TYPE", "ofDataType", "POINTER", "0", "2", "1.5211", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "OF_COMMENT", "ofComment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OF_EXT_EXPR", "ofExtExpr", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OF_EXT_EXEC", "ofExtExec", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5214() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1_5214_0(list);
    return new FileManDD.FileSchema("1.5214", "SQLI_OUTPUT_FORMAT", "^DMSQ(\"OF\",", List.copyOf(list));
  }

  private static void addFields_1_5215_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "T_NAME", "tName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "T_SCHEMA", "tSchema", "POINTER", "0", "2", "1.521", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "T_COMMENT", "tComment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "T_MASTER_TABLE", "tMasterTable", "POINTER", "0", "4", "1.5215", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "T_VERSION_FM", "tVersionFm", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "T_ROW_COUNT", "tRowCount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "T_FILE", "tFile", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "T_UPDATE", "tUpdate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "T_GLOBAL", "tGlobal", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5215() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_1_5215_0(list);
    return new FileManDD.FileSchema("1.5215", "SQLI_TABLE", "^DMSQ(\"T\",", List.copyOf(list));
  }

  private static void addFields_1_5216_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "E_NAME", "eName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "E_DOMAIN", "eDomain", "POINTER", "0", "2", "1.5212", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "E_TABLE", "eTable", "POINTER", "0", "3", "1.5215", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "E_TYPE", "eType", "SET_OF_CODES", "0", "4", "", List.of("C:Column", "P:Primary key", "F:Foreign key"), true));
    list.add(new FileManDD.FieldSpec("4", "E_COMMENT", "eComment", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5216() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1_5216_0(list);
    return new FileManDD.FileSchema("1.5216", "SQLI_TABLE_ELEMENT", "^DMSQ(\"E\",", List.copyOf(list));
  }

  private static void addFields_1_5217_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "C_TABLE_ELEMENT", "cTableElement", "POINTER", "0", "1", "1.5216", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "C_FILE", "cFile", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "C_WIDTH", "cWidth", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "C_SCALE", "cScale", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "C_FIELD", "cField", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "C_NOT_NULL", "cNotNull", "SET_OF_CODES", "0", "7", "", List.of("0:Not required", "1:Required"), false));
    list.add(new FileManDD.FieldSpec("6", "C_SECURE", "cSecure", "SET_OF_CODES", "0", "8", "", List.of("0:Not secure", "1:Secure"), false));
    list.add(new FileManDD.FieldSpec("7", "C_VIRTUAL", "cVirtual", "SET_OF_CODES", "0", "9", "", List.of("0:Base column", "1:Calculated value column"), false));
    list.add(new FileManDD.FieldSpec("8", "C_PARENT", "cParent", "POINTER", "0", "10", "1.5217", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "C_GLOBAL", "cGlobal", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "C_PIECE", "cPiece", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "C_EXTRACT_FROM", "cExtractFrom", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "C_EXTRACT_THRU", "cExtractThru", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "C_COMPUTE_EXEC", "cComputeExec", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "C_FM_EXEC", "cFmExec", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "C_POINTER", "cPointer", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "C_OUTPUT_FORMAT", "cOutputFormat", "POINTER", "0", "4", "1.5214", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5217() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_1_5217_0(list);
    return new FileManDD.FileSchema("1.5217", "SQLI_COLUMN", "^DMSQ(\"C\",", List.copyOf(list));
  }

  private static void addFields_1_5218_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "P_TBL_ELEMENT", "pTblElement", "POINTER", "0", "1", "1.5216", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "P_COLUMN", "pColumn", "POINTER", "0", "2", "1.5217", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "P_SEQUENCE", "pSequence", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "P_START_AT", "pStartAt", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "P_END_IF", "pEndIf", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "P_ROW_COUNT", "pRowCount", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "P_PRESELECT", "pPreselect", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "P_KEY_FORMAT", "pKeyFormat", "POINTER", "0", "6", "1.5213", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_5218() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_1_5218_0(list);
    return new FileManDD.FileSchema("1.5218", "SQLI_PRIMARY_KEY", "^DMSQ(\"P\",", List.copyOf(list));
  }

  private static void addFields_1_5219_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "F_TBL_ELEMENT", "fTblElement", "POINTER", "0", "1", "1.5216", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "F_PK_ELEMENT", "fPkElement", "POINTER", "0", "2", "1.5218", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "F_CLM_ELEMENT", "fClmElement", "POINTER", "0", "3", "1.5217", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_1_5219() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_1_5219_0(list);
    return new FileManDD.FileSchema("1.5219", "SQLI_FOREIGN_KEY", "^DMSQ(\"F\",", List.copyOf(list));
  }

  private static void addFields_1_52191_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR_TEXT", "errorText", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_1_52191() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_1_52191_0(list);
    return new FileManDD.FileSchema("1.52191", "SQLI_ERROR_TEXT", "^DMSQ(\"ET\",", List.copyOf(list));
  }

  private static void addFields_1_52192_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILEMAN_FILE", "filemanFile", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILEMAN_FIELD", "filemanField", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR", "error", "POINTER", "0", "3", "1.52191", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ERROR_DATE", "errorDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FILEMAN_ERROR", "filemanError", "POINTER", "0", "5", ".84", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_52192() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1_52192_0(list);
    return new FileManDD.FileSchema("1.52192", "SQLI_ERROR_LOG", "^DMSQ(\"EX\",", List.copyOf(list));
  }

  private static void addFields_1_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("R:rule", "P:policy", "S:set"), true));
    list.add(new FileManDD.FieldSpec(".03", "DISABLE", "disable", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "ATTRIBUTE FUNCTION", "attributeFunction", "POINTER", "0", "4", "1.62", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TARGET CONJUNCTION", "targetConjunction", "SET_OF_CODES", "0", "5", "", List.of("&:AND", "!:OR"), false));
    list.add(new FileManDD.FieldSpec(".06", "CONDITION CONJUNCTION", "conditionConjunction", "SET_OF_CODES", "0", "6", "", List.of("&:AND", "!:OR"), false));
    list.add(new FileManDD.FieldSpec(".07", "RESULT FUNCTION", "resultFunction", "POINTER", "0", "7", "1.62", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RESULT", "result", "SET_OF_CODES", "0", "8", "", List.of("P:PERMIT", "D:DENY"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TARGETS", "targets", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONDITIONS", "conditions", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AVAILABLE FIELDS", "availableFields", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ADDITIONAL FIELDS", "additionalFields", "MULTIPLE", "5.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DENY FUNCTION", "denyFunction", "POINTER", "7", "1", "1.62", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "DENY MESSAGE", "denyMessage", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PERMIT FUNCTION", "permitFunction", "POINTER", "8", "1", "1.62", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "PERMIT MESSAGE", "permitMessage", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MEMBERS", "members", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_1_6_0(list);
    return new FileManDD.FileSchema("1.6", "POLICY", "^DIAC(1.6,", List.copyOf(list));
  }

  private static void addFields_1_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE#", "file", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "API NAME", "apiName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("C:CREATE", "R:READ", "U:UPDATE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec(".05", "POLICY", "policy", "POINTER", "0", "5", "1.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SHORT DESCRIPTION", "shortDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AVAILABLE FIELDS", "availableFields", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ADDITIONAL FIELDS", "additionalFields", "MULTIPLE", "5.1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_1_61_0(list);
    return new FileManDD.FileSchema("1.61", "APPLICATION ACTION", "^DIAC(1.61,", List.copyOf(list));
  }

  private static void addFields_1_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY NAME", "displayName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("A:ATTRIBUTE", "C:CONDITION", "R:RESULT", "O:OBLIGATION"), false));
    list.add(new FileManDD.FieldSpec(".04", "NULL VALUE", "nullValue", "SET_OF_CODES", "0", "4", "", List.of("P:PERMIT", "D:DENY"), false));
    list.add(new FileManDD.FieldSpec("1", "EXECUTE CODE", "executeCode", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_1_62_0(list);
    return new FileManDD.FileSchema("1.62", "POLICY FUNCTION", "^DIAC(1.62,", List.copyOf(list));
  }

  private static void addFields_1_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TIMEFRAME", "timeframe", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1_71_0(list);
    return new FileManDD.FileSchema("1.71", "WORLD TIMEZONES", "^DIT(1.71,", List.copyOf(list));
  }

  private static void addFields_1_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COUNTRY", "country", "POINTER", "0", "1", "779.004", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COUNTRY NAME", "countryName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TIME SAME AS", "timeSameAs", "POINTER", "0", "3", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "YEAR", "year", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_1_72_0(list);
    return new FileManDD.FileSchema("1.72", "WORLD DAYLIGHT SAVINGS", "^DIT(1.72,", List.copyOf(list));
  }

  private static void addFields_10_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HL7 VALUE", "hl7Value", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CDC VALUE", "cdcValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PTF VALUE", "ptfValue", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "INACTIVE", "inactive", "SET_OF_CODES", ".02", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("202", "INACTIVATION DATE", "inactivationDate", "DATE_FM", ".02", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_10_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_10_2_0(list);
    return new FileManDD.FileSchema("10.2", "ETHNICITY", "^DIC(10.2,", List.copyOf(list));
  }

  private static void addFields_10_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "HL7 VALUE", "hl7Value", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PTF VALUE", "ptfValue", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_10_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_10_3_0(list);
    return new FileManDD.FileSchema("10.3", "RACE AND ETHNICITY COLLECTION METHOD", "^DIC(10.3,", List.copyOf(list));
  }

  private static void addFields_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_12_0(list);
    return new FileManDD.FileSchema("12", "OCCUPATION", "^DIC(12,", List.copyOf(list));
  }

  private static void addFields_130_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION NAME", "applicationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODING SYSTEM", "codingSystem", "POINTER", "0", "2", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("DIAG:DIAGNOSIS", "PROC:PROCEDURE"), false));
    list.add(new FileManDD.FieldSpec(".05", "OWNER PACKAGE", "ownerPackage", "POINTER", "0", "5", "9.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MUMPS CODE TO EXECUTE", "mumpsCodeToExecute", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_130_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_130_4_0(list);
    return new FileManDD.FileSchema("130.4", "ICD SEARCH API", "^DIC(130.4,", List.copyOf(list));
  }

  private static void addFields_150_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MOBIL CLINIC FLAG", "mobilClinicFlag", "SET_OF_CODES", "0", "2", "", List.of("1:FULL DHCP", "2:MOBILE CLINIC", "12:BOTH '1' & '2'"), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT TYPE", "defaultType", "SET_OF_CODES", "0", "3", "", List.of("I:IHS", "C:CONTRACT", "T:TRIBAL", "O:OTHER", "6:638", "V:VA"), true));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "0", "4", "9999999.06", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PACKAGE", "packageVal", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "LAST USED SEQUENCE OF VISIT ID", "lastUsedSequenceOfVisitId", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "SITE PART OF VISIT ID", "sitePartOfVisitId", "POINTER", "4", "2", "150.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_150_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_150_9_0(list);
    return new FileManDD.FileSchema("150.9", "VISIT TRACKING PARAMETERS", "^DIC(150.9,", List.copyOf(list));
  }

  private static void addFields_19_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "19", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUEUED TO RUN AT WHAT TIME", "queuedToRunAtWhatTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEVICE FOR QUEUED JOB OUTPUT", "deviceForQueuedJobOutput", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OTHER DEVICE PARAMETERS", "otherDeviceParameters", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUEUED TO RUN ON VOLUME SET", "queuedToRunOnVolumeSet", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RESCHEDULING FREQUENCY", "reschedulingFrequency", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SPECIAL QUEUEING", "specialQueueing", "SET_OF_CODES", "0", "9", "", List.of("S:STARTUP", "SP:Startup Persistent", "P:Persistent"), false));
    list.add(new FileManDD.FieldSpec("10", "OTHER PARAMETERS", "otherParameters", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER TO RUN TASK", "userToRunTask", "POINTER", "1.1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TASK ID", "taskId", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TASK PARAMETERS", "taskParameters", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TASK DEFIND", "taskDefind", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_19_2_0(list);
    return new FileManDD.FileSchema("19.2", "OPTION SCHEDULING", "^DIC(19.2,", List.copyOf(list));
  }

  private static void addFields_19_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HELP TEXT", "helpText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19_8_0(list);
    return new FileManDD.FileSchema("19.8", "MENUMAN QUICK HELP", "^DIC(19.8,", List.copyOf(list));
  }

  private static void addFields_20_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_20_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_20_11_0(list);
    return new FileManDD.FileSchema("20.11", "EDUCATION", "^DIC(20.11,", List.copyOf(list));
  }

  private static void addFields_220_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_220_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_220_1_0(list);
    return new FileManDD.FileSchema("220.1", "DENTAL TOOTH STATUS CODE", "^DIC(220.1,", List.copyOf(list));
  }

  private static void addFields_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ELIGIBILITY CODE", "eligibilityCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SECONDARY ACTION", "secondaryAction", "SET_OF_CODES", "0", "4", "", List.of("C:ASK FOR PATIENT MEMBER", "O:ASK FOR AGENCY", "A:ASK FOR COUNTRY", "N:NONE"), false));
  }

  private static FileManDD.FileSchema buildSchema_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_24_0(list);
    return new FileManDD.FileSchema("24", "NON-VETERAN CLASS", "^DIC(24,", List.copyOf(list));
  }

  private static void addFields_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_26_0(list);
    return new FileManDD.FileSchema("26", "SEPARATION REASON", "^DIC(26,", List.copyOf(list));
  }

  private static void addFields_4_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MASTER FILE", "masterFile", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEGMENT NAME", "segmentName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MFI CODE", "mfiCode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PRE-UPDATE ROUTINE", "preUpdateRoutine", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "POST-UPDATE ROUTINE", "postUpdateRoutine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAIL GROUP", "mailGroup", "POINTER", "0", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "MASTER FILE IDENTIFIER", "masterFileIdentifier", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SORT BY", "sortBy", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FILTER BY", "filterBy", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COLUMN", "column", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "POST-PROCESSING LOGIC", "postProcessingLogic", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADD-PROCESSING LOGIC", "addProcessingLogic", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MFE-PROCESSING LOGIC", "mfeProcessingLogic", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "MFE ID FIELD", "mfeIdField", "NUMBER", "MFE", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.11", "MFE ID TYPE", "mfeIdType", "POINTER", "MFE", "11", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.12", "MFE TEXT TYPE", "mfeTextType", "POINTER", "MFE", "12", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.14", "MFE ALT ID TYPE", "mfeAltIdType", "POINTER", "MFE", "14", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.15", "MFE ALT TEXT TYPE", "mfeAltTextType", "POINTER", "MFE", "15", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.16", "MFE PRE-UPDATE ROUTINE", "mfePreUpdateRoutine", "STRING", "MFE", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.17", "MFE POST-UPDATE ROUTINE", "mfePostUpdateRoutine", "STRING", "MFE", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.2", "MFE TEXT FIELD", "mfeTextField", "NUMBER", "MFE", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.3", "MFE CODSYS", "mfeCodsys", "STRING", "MFE", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.4", "MFE ALT ID FIELD", "mfeAltIdField", "NUMBER", "MFE", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "MFE ALT TEXT FIELD", "mfeAltTextField", "NUMBER", "MFE", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.6", "MFE ALT CODSYS", "mfeAltCodsys", "STRING", "MFE", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.7", "MFE PKV TYPE", "mfePkvType", "POINTER", "MFE", "7", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.8", "MFE PKV X-REF", "mfePkvXRef", "STRING", "MFE", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.9", "ASSIGNING AUTHORITY", "assigningAuthority", "STRING", "MFE", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ZRT-PROCESSING LOGIC", "zrtProcessingLogic", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ZRT-DISCOVERY LOGIC", "zrtDiscoveryLogic", "STRING", "6", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_4_001_0(list);
    return new FileManDD.FileSchema("4.001", "MASTER FILE PARAMETERS", "^DIC(4.001,", List.copyOf(list));
  }

  private static void addFields_4_005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MD5 CODE SYSTEM", "md5CodeSystem", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE/SUBFILE NUMBER", "fileSubfileNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Vets Code System Version", "vetsCodeSystemVersion", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Vets MD5 Hash", "vetsMd5Hash", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Date of MD5 verification", "dateOfMd5Verification", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Computed MD5 value", "computedMd5Value", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "Debug Mode", "debugMode", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SORT BY", "sortBy", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILTER BY", "filterBy", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_4_005_0(list);
    return new FileManDD.FileSchema("4.005", "MD5 Signature", "^DIC(4.005,", List.copyOf(list));
  }

  private static void addFields_4_009_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VERSION NAME", "versionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VERSION", "version", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_009() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_4_009_0(list);
    return new FileManDD.FileSchema("4.009", "STANDARD TERMINOLOGY VERSION FILE", "^DIC(4.009,", List.copyOf(list));
  }

  private static void addFields_4_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_4_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_4_05_0(list);
    return new FileManDD.FileSchema("4.05", "INSTITUTION ASSOCIATION TYPES", "^DIC(4.05,", List.copyOf(list));
  }

  private static void addFields_45_00046_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICINE SALARY ADJUSTMENT", "medicineSalaryAdjustment", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SURGERY SALARY ADJUSTMENT", "surgerySalaryAdjustment", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NEUROLOGY SALARY ADJUSTMENT", "neurologySalaryAdjustment", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INTERMEDIATE SALARY ADJUSTMENT", "intermediateSalaryAdjustment", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FUNDING PER WWU", "fundingPerWwu", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_00046() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_00046_0(list);
    return new FileManDD.FileSchema("45.00046", "PTF SITE PARAMETERS", "^DIZ(45.00046,", List.copyOf(list));
  }

  private static void addFields_580950_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FACILITY NAME", "facilityName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLIENT ID", "clientId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VENDOR ID", "vendorId", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "# RECORDS PER MESSAGE", "recordsPerMessage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAXIMUM NUMBER OF XMIT'S", "maximumNumberOfXmitS", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LOOK BACK DAYS", "lookBackDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LAST SEARCH DATE", "lastSearchDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EARLIEST DAY TO EVER SEARCH", "earliestDayToEverSearch", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TRANSMISSION MAILGROUP", "transmissionMailgroup", "POINTER", "0", "9", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "UPDATE MAILGROUP", "updateMailgroup", "POINTER", "0", "10", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "MANAGER KEY", "managerKey", "POINTER", "0", "11", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "#DAYS MESSAGE LATE", "daysMessageLate", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PURGE RECORDS [DAYS]", "purgeRecordsDays", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PURGE LAST RUN DATE", "purgeLastRunDate", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "PURGE RUN THRU DATE", "purgeRunThruDate", "DATE_FM", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "UPDATE DOW", "updateDow", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "AUTO-PROCESSOR ON/OFF", "autoProcessorOnOff", "SET_OF_CODES", "0", "17", "", List.of("1:ON", "0:OFF"), true));
    list.add(new FileManDD.FieldSpec(".18", "PRINCIPLE AMOUNT", "principleAmount", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "MCCR NOTIFICATION DATE (LAST)", "mccrNotificationDateLast", "DATE_FM", "0", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "REPORT MAILGROUP", "reportMailgroup", "POINTER", "0", "20", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "VERSION", "version", "STRING", "VER", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "INSTALLATION TEXT", "installationText", "WORD_PROCESSING", "IT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_580950_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_580950_1_0(list);
    return new FileManDD.FileSchema("580950.1", "*AJK1UB SITE PARAMETERS", "^DIZ(580950.1,", List.copyOf(list));
  }

  private static void addFields_580950_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_580950_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_580950_4_0(list);
    return new FileManDD.FileSchema("580950.4", "*AJK1UB RETRANSMIT", "^DIZ(580950.4,", List.copyOf(list));
  }

  private static void addFields_580950_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_580950_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_580950_5_0(list);
    return new FileManDD.FileSchema("580950.5", "*AJK1UB DATA ELEMENTS", "^DIZ(580950.5,", List.copyOf(list));
  }

  private static void addFields_580950_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAX STRING LENGTH", "maxStringLength", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATA ELEMENT", "dataElement", "MULTIPLE", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_580950_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_580950_6_0(list);
    return new FileManDD.FileSchema("580950.6", "*AJK1UB TRANSMISSION SET", "^DIZ(580950.6,", List.copyOf(list));
  }

  private static void addFields_580950_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE", "message", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "NUMBER OF RECORDS", "numberOfRecords", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "NEW/UPDATE", "newUpdate", "SET_OF_CODES", "0", "4", "", List.of("1:NEW", "0:UPDATE"), true));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMISSION PENDING", "transmissionPending", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_580950_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_580950_7_0(list);
    return new FileManDD.FileSchema("580950.7", "*AJK1UB MESSAGE", "^DIZ(580950.7,", List.copyOf(list));
  }

  private static void addFields_580950_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IGNORE BALANCE", "ignoreBalance", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO, SEND IT"), false));
    list.add(new FileManDD.FieldSpec(".04", "CLOSE RECORD", "closeRecord", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "COMMENT", "comment", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_580950_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_580950_8_0(list);
    return new FileManDD.FileSchema("580950.8", "*AJK1UB STATUS CODE", "^DIZ(580950.8,", List.copyOf(list));
  }

  private static void addFields_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREV. TITLE", "abbrevTitle", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_7_0(list);
    return new FileManDD.FileSchema("7", "PROVIDER CLASS", "^DIC(7,", List.copyOf(list));
  }

  private static void addFields_7_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "R:REHAB MEDICINE", "N:NEUROLOGY", "P:MENTAL HEALTH"), false));
  }

  private static FileManDD.FileSchema buildSchema_7_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_7_1_0(list);
    return new FileManDD.FileSchema("7.1", "SPECIALITY", "^DIC(7.1,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String eName,
      String eDomain,
      String eTable,
      String eType,
      String eComment,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "1.5216",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (eName != null && !eName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, eName);
      if (eDomain != null && !eDomain.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, eDomain);
      if (eTable != null && !eTable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, eTable);
      if (eType != null && !eType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, eType);
      if (eComment != null && !eComment.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, eComment);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

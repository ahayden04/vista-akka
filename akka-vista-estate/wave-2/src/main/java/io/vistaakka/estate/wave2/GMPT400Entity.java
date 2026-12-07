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
 *   Prefix: GMPT | Name: CLINICAL LEXICON UTILITY | ^DIC(9.4) IEN: 400 | Wave: 2
 *   Owned FileMan Files: 15 (15 with live ^DD schemas, 98 total ^DD fields) | Primary File: #757.01 (^LEX(757.01,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-gmpt-400")
public class GMPT400Entity extends EventSourcedEntity<GMPT400Entity.State, GMPT400Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("757:^LEX(757,", "757.01:^LEX(757.01,", "757.014:^LEX(757.014,", "757.02:^LEX(757.02,", "757.03:^LEX(757.03,", "757.04:^LEX(757.04,", "757.041:^GMP(757.041,", "757.05:^LEX(757.05,", "757.06:^LEX(757.06,", "757.1:^LEX(757.1,", "757.11:^LEX(757.11,", "757.12:^LEX(757.12,", "757.2:^LEXT(757.2,", "757.21:^LEX(757.21,", "757.3:^LEX(757.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "757.01";
  public static final int DD_FILES_TYPED = 15;
  public static final int DD_FIELDS_TYPED = 98;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("757", buildSchema_757());
    map.put("757.01", buildSchema_757_01());
    map.put("757.014", buildSchema_757_014());
    map.put("757.02", buildSchema_757_02());
    map.put("757.03", buildSchema_757_03());
    map.put("757.04", buildSchema_757_04());
    map.put("757.041", buildSchema_757_041());
    map.put("757.05", buildSchema_757_05());
    map.put("757.06", buildSchema_757_06());
    map.put("757.1", buildSchema_757_1());
    map.put("757.11", buildSchema_757_11());
    map.put("757.12", buildSchema_757_12());
    map.put("757.2", buildSchema_757_2());
    map.put("757.21", buildSchema_757_21());
    map.put("757.3", buildSchema_757_3());
    return Map.copyOf(map);
  }

  private static void addFields_757_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXPRESSION", "expression", "POINTER", "0", "1", "757.01", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GROUP", "group", "POINTER", "0", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GROUP", "group2", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_757_0(list);
    return new FileManDD.FileSchema("757", "MAJOR CONCEPT MAP", "^LEX(757,", List.copyOf(list));
  }

  private static void addFields_757_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPLAYABLE TEXT", "displayableText", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAJOR CONCEPT", "majorConcept", "POINTER", "1", "1", "757", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "POINTER", "1", "2", "757.011", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SCOPE", "scope", "SET_OF_CODES", "1", "3", "", List.of("D:DIRECTLY LINKED", "I:INDIRECTLY LINKED", "B:BROADER VIEW", "N:NARROWER VIEW", "O:OTHER", "R:RELATED VIEW", "C:CONTROLLED VIEW"), true));
    list.add(new FileManDD.FieldSpec("4", "FORM", "form", "POINTER", "1", "4", "757.014", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "DEFINITION", "definition", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NEGATION", "negation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUPPLEMENTAL", "supplemental", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEACTIVATION FLAG", "deactivationFlag", "SET_OF_CODES", "1", "5", "", List.of("1:DEACTIVATED", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("15", "SOURCE CATEGORY", "sourceCategory", "POINTER", "1", "11", "757.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SOURCE", "source", "POINTER", "1", "12", "757.14", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DESIGNATION CODE", "designationCode", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_757_01_0(list);
    return new FileManDD.FileSchema("757.01", "EXPRESSIONS", "^LEX(757.01,", List.copyOf(list));
  }

  private static void addFields_757_014_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MNEMONIC", "mnemonic", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FORM", "form", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_014() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_014_0(list);
    return new FileManDD.FileSchema("757.014", "EXPRESSION FORM", "^LEX(757.014,", List.copyOf(list));
  }

  private static void addFields_757_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXPRESSION", "expression", "POINTER", "0", "1", "757.01", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CLASSIFICATION SOURCE", "classificationSource", "POINTER", "0", "3", "757.03", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MAJOR CONCEPT", "majorConcept", "POINTER", "0", "4", "757", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PREFERENCE FLAG", "preferenceFlag", "SET_OF_CODES", "0", "5", "", List.of("1:PREFERRED TERM", "0:OTHER THAN PREFERRED TERM"), false));
    list.add(new FileManDD.FieldSpec("6", "PRIMARY FLAG", "primaryFlag", "SET_OF_CODES", "0", "7", "", List.of("0:SUPPLEMENTAL CODE", "1:PRIMARY CODE"), true));
    list.add(new FileManDD.FieldSpec("8", "ACTIVATION STATUS", "activationStatus", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LEGACY CODE", "legacyCode", "STRING", "6", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_757_02_0(list);
    return new FileManDD.FileSchema("757.02", "CODES", "^LEX(757.02,", List.copyOf(list));
  }

  private static void addFields_757_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE ABBREVIATION", "sourceAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NOMENCLATURE", "nomenclature", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOURCE TITLE", "sourceTitle", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE", "source", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACTIVE CODES", "activeCodes", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODES", "codes", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE VERSION", "inactiveVersion", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HL7 CODING SYSTEM", "hl7CodingSystem", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SDO VERSION", "sdoVersion", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IMPLEMENTATION DATE", "implementationDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SEARCH THRESHOLD", "searchThreshold", "NUMBER", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_757_03_0(list);
    return new FileManDD.FileSchema("757.03", "CODING SYSTEMS", "^LEX(757.03,", List.copyOf(list));
  }

  private static void addFields_757_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORD", "word", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXCLUDE FROM", "excludeFrom", "SET_OF_CODES", "0", "2", "", List.of("I:EXCLUDE FROM INDEXING ONLY", "L:EXCLUDE FROM LOOKUP ONLY", "B:EXCLUDE FROM BOTH INDEXING AND LOOKUP"), true));
  }

  private static FileManDD.FileSchema buildSchema_757_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_04_0(list);
    return new FileManDD.FileSchema("757.04", "EXCLUDED WORDS", "^LEX(757.04,", List.copyOf(list));
  }

  private static void addFields_757_041_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STRING", "string", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FREQUENCY OF USE", "frequencyOfUse", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_041() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_041_0(list);
    return new FileManDD.FileSchema("757.041", "EXCLUDED STRINGS", "^GMP(757.041,", List.copyOf(list));
  }

  private static void addFields_757_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORD", "word", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPLACEMENT TERM", "replacementTerm", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTION", "action", "SET_OF_CODES", "0", "3", "", List.of("R:REPLACEABLE WORD", "L:LINKED WORD", "N:NO ACTION TAKEN"), true));
    list.add(new FileManDD.FieldSpec("3", "LINKAGES", "linkages", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_05_0(list);
    return new FileManDD.FileSchema("757.05", "REPLACEMENT WORDS", "^LEX(757.05,", List.copyOf(list));
  }

  private static void addFields_757_06_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NARRATIVE", "narrative", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE-TIME", "dateTime", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEARCH STRING", "searchString", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MATCHES", "matches", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPLICATION", "application", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERVICE", "service", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCATION", "location", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FILE", "file", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INDEX", "index", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SHORTCUTS", "shortcuts", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SCREEN", "screen", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EXPRESSION", "expression", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COMMENT", "comment", "STRING", "4", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_06() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_757_06_0(list);
    return new FileManDD.FileSchema("757.06", "UNRESOLVED NARRATIVES", "^LEX(757.06,", List.copyOf(list));
  }

  private static void addFields_757_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MAJOR CONCEPT", "majorConcept", "POINTER", "0", "1", "757", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEMANTIC CLASS", "semanticClass", "POINTER", "0", "2", "757.11", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEMANTIC TYPE", "semanticType", "POINTER", "0", "3", "757.12", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_757_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_757_1_0(list);
    return new FileManDD.FileSchema("757.1", "SEMANTIC MAP", "^LEX(757.1,", List.copyOf(list));
  }

  private static void addFields_757_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEMANTIC CLASS", "semanticClass", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTIVE TITLE", "descriptiveTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CLASS CONTENTS", "classContents", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ASSOCIATED CODING SYSTEMS", "associatedCodingSystems", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_11_0(list);
    return new FileManDD.FileSchema("757.11", "SEMANTIC CLASS", "^LEX(757.11,", List.copyOf(list));
  }

  private static void addFields_757_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNIQUE IDENTIFIER", "uniqueIdentifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTIVE TITLE", "descriptiveTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CLASS", "classVal", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ASSOCIATED CODING SYSTEMS", "associatedCodingSystems", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_757_12_0(list);
    return new FileManDD.FileSchema("757.12", "SEMANTIC TYPE", "^LEX(757.12,", List.copyOf(list));
  }

  private static void addFields_757_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT TITLE", "shortTitle", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GLOBAL REFERENCE", "globalReference", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HELP ROUTINE ENTRY POINT", "helpRoutineEntryPoint", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "HELP ROUTINE", "helpRoutine", "STRING", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY ROUTINE ENTRY POINT", "displayRoutineEntryPoint", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "DISPLAY ROUTINE", "displayRoutine", "STRING", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DISPLAY CODES", "displayCodes", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "APPLICATION MNEMONIC", "applicationMnemonic", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "APPLICATION INDEX", "applicationIndex", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "APPLICATION FILTER", "applicationFilter", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "APPLICATION DISPLAY CODES", "applicationDisplayCodes", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "APPLICATION USER DEFAULTS", "applicationUserDefaults", "SET_OF_CODES", "5", "3", "", List.of("1:USER DEFAULTS ALLOWED", "0:USER DEFAULTS ARE NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("13", "APPLICATION FILE NUMBER", "applicationFileNumber", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "APPLICATION NAMESPACE", "applicationNamespace", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "UNRESOLVED NARRATIVES", "unresolvedNarratives", "SET_OF_CODES", "5", "6", "", List.of("1:Use Unresolved Narratives", "0:Do not use Unresolved Narratives"), false));
    list.add(new FileManDD.FieldSpec("16", "OVERRIDE USER DEFAULTS", "overrideUserDefaults", "SET_OF_CODES", "5", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "SHORTCUT CONTEXT", "shortcutContext", "POINTER", "5", "8", "757.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "USER MODIFIERS", "userModifiers", "SET_OF_CODES", "5", "9", "", List.of("1:USE MODIFIERS", "0:DO NOT USE MODIFIERS"), false));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTION", "description", "WORD_PROCESSING", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DEFAULTS BY USER", "defaultsByUser", "MULTIPLE", "200", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_757_2_0(list);
    return new FileManDD.FileSchema("757.2", "SUBSET DEFINITIONS", "^LEXT(757.2,", List.copyOf(list));
  }

  private static void addFields_757_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXPRESSION", "expression", "POINTER", "0", "1", "757.01", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUBSET", "subset", "POINTER", "0", "2", "757.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_757_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_757_21_0(list);
    return new FileManDD.FileSchema("757.21", "SUBSETS", "^LEX(757.21,", List.copyOf(list));
  }

  private static void addFields_757_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTIVE TITLE", "descriptiveTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "1", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF SCREEN", "typeOfScreen", "SET_OF_CODES", "0", "2", "", List.of("U:USER PREFERENCE SCREEN", "A:APPLICATION DEFINED SCREEN"), true));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION IDENTIFICATION", "applicationIdentification", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPLICATION FILE NUMBER", "applicationFileNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACCEPTABLE VOCABULARIES", "acceptableVocabularies", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_757_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_757_3_0(list);
    return new FileManDD.FileSchema("757.3", "LOOK-UP SCREENS", "^LEX(757.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(757.01) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String displayableText,
      String majorConcept,
      String type,
      String scope,
      String form,
      String deactivationFlag,
      String sourceCategory,
      String source,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "757.01",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "12"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (displayableText != null && !displayableText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, displayableText);
      if (majorConcept != null && !majorConcept.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, majorConcept);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, type);
      if (scope != null && !scope.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, scope);
      if (form != null && !form.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, form);
      if (deactivationFlag != null && !deactivationFlag.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, deactivationFlag);
      if (sourceCategory != null && !sourceCategory.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(11, sourceCategory);
      if (source != null && !source.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(12, source);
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
      return new State(id, "GMPT", 400, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmpt-400-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmpt-400-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmpt-400-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMPT400Entity(EventSourcedEntityContext context) {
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

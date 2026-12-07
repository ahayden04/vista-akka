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
 *   Prefix: IBDE | Name: IB ENCOUNTER FORM IMP/EXP | ^DIC(9.4) IEN: 358 | Wave: 2
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 211 total ^DD fields) | Primary File: #358.6 (^IBE(358.6,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2743
 */
@Component(id = "vista-ibde-358")
public class IBDE358Entity extends EventSourcedEntity<IBDE358Entity.State, IBDE358Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("358:^IBE(358,", "358.1:^IBE(358.1,", "358.2:^IBE(358.2,", "358.3:^IBE(358.3,", "358.4:^IBE(358.4,", "358.5:^IBE(358.5,", "358.6:^IBE(358.6,", "358.7:^IBE(358.7,", "358.8:^IBE(358.8,", "358.91:^IBE(358.91,", "358.93:^IBE(358.93,", "358.94:^IBE(358.94,", "358.98:^IBD(358.98,", "358.99:^IBE(358.99,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "358.6";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 211;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("358", buildSchema_358());
    map.put("358.1", buildSchema_358_1());
    map.put("358.2", buildSchema_358_2());
    map.put("358.3", buildSchema_358_3());
    map.put("358.4", buildSchema_358_4());
    map.put("358.5", buildSchema_358_5());
    map.put("358.6", buildSchema_358_6());
    map.put("358.7", buildSchema_358_7());
    map.put("358.8", buildSchema_358_8());
    map.put("358.91", buildSchema_358_91());
    map.put("358.93", buildSchema_358_93());
    map.put("358.94", buildSchema_358_94());
    map.put("358.98", buildSchema_358_98());
    map.put("358.99", buildSchema_358_99());
    return Map.copyOf(map);
  }

  private static void addFields_358_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIMPLEX/DUPLEX", "simplexDuplex", "SET_OF_CODES", "0", "2", "", List.of("0:SIMPLEX", "1:DUPLEX,LONG-EDGE BINDING", "2:DUPLEX,SHORT-EDGE BINDING"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF USE", "typeOfUse", "SET_OF_CODES", "0", "4", "", List.of("0:RESERVED FOR UTILITY", "1:OUTPATIENT ENCOUNTER FORM"), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPILED?", "compiled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES", "F:COMPILATION FAILED"), false));
    list.add(new FileManDD.FieldSpec(".06", "USE ICR?", "useIcr", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TOOL KIT", "toolKit", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNABLE?", "scannable", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:132 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPORT NOTES", "exportNotes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_358_0(list);
    return new FileManDD.FileSchema("358", "IMP/EXP ENCOUNTER FORM", "^IBE(358,", List.copyOf(list));
  }

  private static void addFields_358_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FORM", "form", "POINTER", "0", "2", "358", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BLOCK'S STARTING ROW", "blockSStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BLOCK'S STARTING COLUMN", "blockSStartingColumn", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WIDTH IN CHARACTERS", "widthInCharacters", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "HEIGHT IN LINES", "heightInLines", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "OUTLINE TYPE", "outlineType", "SET_OF_CODES", "0", "10", "", List.of("1:SOLID LINE", "2:INVISIBLE"), true));
    list.add(new FileManDD.FieldSpec(".11", "BLOCK HEADER", "blockHeader", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HEADER APPEARANCE", "headerAppearance", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "TOOL KIT ORDER", "toolKitOrder", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPORT NOTES", "exportNotes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_358_1_0(list);
    return new FileManDD.FileSchema("358.1", "IMP/EXP ENCOUNTER FORM BLOCK", "^IBE(358.1,", List.copyOf(list));
  }

  private static void addFields_358_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SUBCOLUMN HEADER APPEARANCE", "subcolumnHeaderAppearance", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COLUMN HEADER", "columnHeader", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COLUMN HEADER APPEARANCE", "columnHeaderAppearance", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBCOLUMNS SEPARATED WITH?", "subcolumnsSeparatedWith", "SET_OF_CODES", "0", "7", "", List.of("1:ONE SPACE", "2:TWO SPACES", "3:LINE", "4:SPACE/LINE/SPACE"), true));
    list.add(new FileManDD.FieldSpec(".08", "EXTRA LINES FOR SELECTIONS", "extraLinesForSelections", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GROUP HEADER APPEARANCE", "groupHeaderAppearance", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SELECTION ROUTINE", "selectionRoutine", "POINTER", "0", "11", "358.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "UNDERLINE SELECTIONS?", "underlineSelections", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".13", "NUMBER OF COLUMNS", "numberOfColumns", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "NUMBER OF OTHER", "numberOfOther", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "WHAT TO ALLOCATE SPACE FOR", "whatToAllocateSpaceFor", "SET_OF_CODES", "0", "17", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".18", "WHAT TO SEND TO PCE", "whatToSendToPce", "SET_OF_CODES", "0", "18", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".19", "CLINICAL REMINDER DISPLAY TYPE", "clinicalReminderDisplayType", "SET_OF_CODES", "0", "19", "", List.of("1:DUE NOW ONLY", "2:ALL REMINDERS"), false));
    list.add(new FileManDD.FieldSpec("1", "LIST COLUMN", "listColumn", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBCOLUMN NUMBER", "subcolumnNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_358_2_0(list);
    return new FileManDD.FileSchema("358.2", "IMP/EXP SELECTION LIST", "^IBE(358.2,", List.copyOf(list));
  }

  private static void addFields_358_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SELECTION ID", "selectionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLACE HOLDER ONLY", "placeHolderOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "358.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SELECTION GROUP", "selectionGroup", "POINTER", "0", "4", "358.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ORDER WITHIN GROUP", "printOrderWithinGroup", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PLACE HOLDER TEXT", "placeHolderText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USE AS PLACE HOLDER", "useAsPlaceHolder", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "END USE AS SUBHEADER?", "endUseAsSubheader", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "QUANTITY", "quantity", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCOLUMN VALUE", "subcolumnValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NARRATIVE TO SEND TO PCE", "narrativeToSendToPce", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLINICAL LEXICON ENTRY", "clinicalLexiconEntry", "POINTER", "2", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SECOND CODE", "secondCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "THIRD CODE", "thirdCode", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT MODIFIER", "cptModifier", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_358_3_0(list);
    return new FileManDD.FileSchema("358.3", "IMP/EXP SELECTION", "^IBE(358.3,", List.copyOf(list));
  }

  private static void addFields_358_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "358.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVISIBLE", "invisible", "SET_OF_CODES", "0", "4", "", List.of("I:INVISIBLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_358_4_0(list);
    return new FileManDD.FileSchema("358.4", "IMP/EXP SELECTION GROUP", "^IBE(358.4,", List.copyOf(list));
  }

  private static void addFields_358_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF DATA", "typeOfData", "POINTER", "0", "3", "358.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LAST ITEM INDICATOR", "lastItemIndicator", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "NUMBER ON LIST", "numberOnList", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TEXT LABEL", "textLabel", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TEXT LABEL APPEARANCE", "textLabelAppearance", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TEXT STARTING COLUMN", "textStartingColumn", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "TEXT STARTING ROW", "textStartingRow", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "NUMBER OF FORM LINES FOR TEXT", "numberOfFormLinesForText", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPACING OF TEXT LINES", "spacingOfTextLines", "SET_OF_CODES", "0", "13", "", List.of("1:SINGLE SPACED", "2:DOUBLE SPACED", "3:SINGLE, BUT DOUBLE IF BLANK"), false));
    list.add(new FileManDD.FieldSpec(".14", "WIDTH OF TEXT LINES", "widthOfTextLines", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBFIELD", "subfield", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_358_5_0(list);
    return new FileManDD.FileSchema("358.5", "IMP/EXP DATA FIELD", "^IBE(358.5,", List.copyOf(list));
  }

  private static void addFields_358_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY POINT", "entryPoint", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CUSTODIAL PACKAGE", "custodialPackage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VARIABLE DATA?", "variableData", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ACTION TYPE", "actionType", "SET_OF_CODES", "0", "6", "", List.of("1:INPUT", "2:DISPLAY", "3:SELECTION", "4:PRINT REPORT"), true));
    list.add(new FileManDD.FieldSpec(".07", "DATA TYPE", "dataType", "SET_OF_CODES", "0", "7", "", List.of("1:SINGLE VALUE", "2:RECORD", "3:LIST OF SINGLE VALUES", "4:LIST OF RECORDS", "5:WORD PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".08", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AVAILABLE? (Y/N)", "availableYN", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "HEALTH SUMMARY?", "healthSummary", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "TYPE OF HEALTH SUMMARY", "typeOfHealthSummary", "POINTER", "0", "11", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TOOLKIT MEMBER?", "toolkitMember", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "PACKAGE INTERFACE FOR INPUT", "packageInterfaceForInput", "POINTER", "0", "13", "358.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "DO NOT USE DFN AS A SUBSCRIPT", "doNotUseDfnAsASubscript", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "ALLOWED OBJECT USE", "allowedObjectUse", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ASK FOR ADDITIONAL NARRATIVE", "askForAdditionalNarrative", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "ASK FOR CLINICAL LEXICON", "askForClinicalLexicon", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "DQ REQUIRED", "dqRequired", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "ASK FOR CLINICAL REMINDERS", "askForClinicalReminders", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "ASK FOR CPT MODIFIERS?", "askForCptModifiers", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PIECE 1 DESCRIPTIVE NAME", "piece1DescriptiveName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PIECE 1 MAXIMUM LENGTH", "piece1MaximumLength", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "PIECE 2 DESCRIPTIVE NAME", "piece2DescriptiveName", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "WHAT IS ITS MAXIMUM LENGTH?", "whatIsItsMaximumLength", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "PIECE 3 DESCRIPTIVE NAME", "piece3DescriptiveName", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "PIECE 3 MAXIMUM LENGTH", "piece3MaximumLength", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "PIECE 4 DESCRIPTIVE NAME", "piece4DescriptiveName", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PIECE 4 MAXIMUM LENGTH", "piece4MaximumLength", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "PIECE 5 DESCRIPTIVE NAME", "piece5DescriptiveName", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PIECE 5 MAXIMUM LENGTH", "piece5MaximumLength", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "PIECE 6 DESCRIPTIVE NAME", "piece6DescriptiveName", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "PIECE 6 MAXIMUM LENGTH", "piece6MaximumLength", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "PIECE 7 DESCRIPTIVE NAME", "piece7DescriptiveName", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.14", "PIECE 7 MAXIMUM LENGTH", "piece7MaximumLength", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "PIECE 1 RECOMMENDED HEADER", "piece1RecommendedHeader", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "IS PIECE 1 DISPLAYABLE?", "isPiece1Displayable", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.18", "EXPORT SELECTIONS/CHOICES?", "exportSelectionsChoices", "SET_OF_CODES", "2", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "USER LOOKUP", "userLookup", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ENTRY ACTION", "entryAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "EXIT ACTION", "exitAction", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROTECTED LOCAL VARIABLES", "protectedLocalVariables", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRED LOCAL VARIABLES", "requiredLocalVariables", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "PIECE 1 NODE", "piece1Node", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "PIECE 2 NODE", "piece2Node", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "PIECE 3 NODE", "piece3Node", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "PIECE 4 NODE", "piece4Node", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "PIECE 5 NODE", "piece5Node", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "PIECE 6 NODE", "piece6Node", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "PIECE 7 NODE", "piece7Node", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PCE DIM INPUT TRANSFORM", "pceDimInputTransform", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HELP TEXT", "helpText", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VALIDATOR", "validator", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "PCE DIM NODE", "pceDimNode", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "PCE DIM PIECE, VALUE", "pceDimPieceValue", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.03", "PCE DIM PIECE, NARRATIVE", "pceDimPieceNarrative", "NUMBER", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "PCE DIM PIECE, HEADER", "pceDimPieceHeader", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "PCE DIM PIECE, DATA QUALIFIER", "pceDimPieceDataQualifier", "NUMBER", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.06", "PCE DIM PIECE, QUANTITY", "pceDimPieceQuantity", "NUMBER", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ALLOWABLE QUALIFIERS", "allowableQualifiers", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PCE DIM OUTPUT TRANSFORM", "pceDimOutputTransform", "STRING", "14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATA DESCRIPTION", "dataDescription", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "ALLOW INPUT OF NARRATIVE?", "allowInputOfNarrative", "SET_OF_CODES", "16", "1", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.2", "NARRATIVE DATA TYPE", "narrativeDataType", "POINTER", "16", "2", "358.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "NARRATIVE HEADER", "narrativeHeader", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "ALLOW INPUT OF PRIMARY VALUE?", "allowInputOfPrimaryValue", "SET_OF_CODES", "16", "5", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.6", "PRIMARY VALUE DATA TYPE", "primaryValueDataType", "POINTER", "16", "6", "358.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "PRIMARY VALUE HEADER", "primaryValueHeader", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ALLOW MULTIPLIERS", "allowMultipliers", "SET_OF_CODES", "16", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16.9", "ALLOW INPUT OF MULTIPLE CODES?", "allowInputOfMultipleCodes", "SET_OF_CODES", "16", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "SELECTOR", "selector", "STRING", "17", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MANUAL DATA ENTRY ROUTINE", "manualDataEntryRoutine", "STRING", "18", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXTERNAL DISPLAY VALUES", "externalDisplayValues", "STRING", "19", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PASS DQ AS VALUE", "passDqAsValue", "SET_OF_CODES", "20", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "PCE DIM PIECE, VARIABLE VALUE", "pceDimPieceVariableValue", "STRING", "21", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(76);
    addFields_358_6_0(list);
    return new FileManDD.FileSchema("358.6", "IMP/EXP PACKAGE INTERFACE", "^IBE(358.6,", List.copyOf(list));
  }

  private static void addFields_358_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINE STARTING COLUMN", "lineStartingColumn", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LINE STARTING ROW", "lineStartingRow", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "4", "", List.of("H:HORIZONTAL", "V:VERTICAL"), true));
    list.add(new FileManDD.FieldSpec(".05", "LENGTH", "length", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "BLOCK", "block", "POINTER", "0", "6", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF LINES", "numberOfLines", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LINE SPACING", "lineSpacing", "SET_OF_CODES", "0", "8", "", List.of("s:SINGLE", "d:DOUBLE", "t:TRIPLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_358_7_0(list);
    return new FileManDD.FileSchema("358.7", "IMP/EXP FORM LINE", "^IBE(358.7,", List.copyOf(list));
  }

  private static void addFields_358_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TEXT AREA STARTING COLUMN", "textAreaStartingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TEXT AREA STARTING ROW", "textAreaStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TEXT WIDTH", "textWidth", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TEXT HEIGHT", "textHeight", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_358_8_0(list);
    return new FileManDD.FileSchema("358.8", "IMP/EXP TEXT AREA", "^IBE(358.8,", List.copyOf(list));
  }

  private static void addFields_358_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY STRING", "displayString", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOOL KIT MEMBER?", "toolKitMember", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "REQUIRES SPECIAL PROCEDURE?", "requiresSpecialProcedure", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_358_91_0(list);
    return new FileManDD.FileSchema("358.91", "IMP/EXP MARKING AREA", "^IBE(358.91,", List.copyOf(list));
  }

  private static void addFields_358_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "QUESTION OR EXPLANATION ", "questionOrExplanation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STARTING COLUMN FOR TEXT", "startingColumnForText", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ROW FOR TEXT", "startingRowForText", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE OF DATA", "typeOfData", "POINTER", "0", "6", "358.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TEXT APPEARANCE", "textAppearance", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BLOCK", "block", "POINTER", "0", "8", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SELECTION RULE", "selectionRule", "SET_OF_CODES", "0", "9", "", List.of("0:ANY NUMBER", "1:EXACTLY ONE", "2:AT MOST ONE (0 or 1)", "3:AT LEAST ONE (1 or more)"), false));
    list.add(new FileManDD.FieldSpec("1", "CHOICE", "choice", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_358_93_0(list);
    return new FileManDD.FileSchema("358.93", "IMP/EXP MULTIPLE CHOICE FIELD", "^IBE(358.93,", List.copyOf(list));
  }

  private static void addFields_358_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LABEL", "label", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STARTING COLUMN", "startingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ROW", "startingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "LABEL APPEARANCE", "labelAppearance", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE OF DATA", "typeOfData", "POINTER", "0", "6", "357.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "BLOCK", "block", "POINTER", "0", "8", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DHCP DATA ELEMENT", "dhcpDataElement", "POINTER", "0", "10", "359.1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_358_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_358_94_0(list);
    return new FileManDD.FileSchema("358.94", "IMP/EXP HAND PRINT FIELD", "^IBE(358.94,", List.copyOf(list));
  }

  private static void addFields_358_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RECOMMENDED HEADER", "recommendedHeader", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_358_98_0(list);
    return new FileManDD.FileSchema("358.98", "IMP/EXP AICS DATA QUALIFIERS", "^IBD(358.98,", List.copyOf(list));
  }

  private static void addFields_358_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DHCP DATA TYPE", "dhcpDataType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXIMUM LENGTH FOR INPUT", "maximumLengthForInput", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT FORMAT", "printFormat", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SPACE ALLOCATION", "spaceAllocation", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "REQUIRED CONFIDENCE", "requiredConfidence", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "RECOMMENDED LABEL", "recommendedLabel", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LABEL FOR UNIT OF MEASUREMENT", "labelForUnitOfMeasurement", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PCE GDI VITALS TYPE", "pceGdiVitalsType", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PCE GDI VITALS UNITS", "pceGdiVitalsUnits", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PCE GDI INPUT TRANSFORM", "pceGdiInputTransform", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HELP FOR INPUT TRANSFORM", "helpForInputTransform", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "PAPER KEYBOARD DATA TYPE", "paperKeyboardDataType", "SET_OF_CODES", "10", "1", "", List.of("a:ALPHA (any ASCII)", "d:DATE (MM/DD/YY)", "f:FLOATING POINT NUMBER", "i:INTEGER", "t:TIME(HHMM, VA FileMan format)"), false));
    list.add(new FileManDD.FieldSpec("10.02", "PAPER KEYBOARD PICTURE", "paperKeyboardPicture", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "DICTIONARY", "dictionary", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "PK PICTURES FOR SUBFIELDS", "pkPicturesForSubfields", "STRING", "10", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_358_99_0(list);
    return new FileManDD.FileSchema("358.99", "IMP/EXP AICS DATA ELEMENTS", "^IBE(358.99,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(358.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String entryPoint,
      String routine,
      String custodialPackage,
      String variableData,
      String actionType,
      String dataType,
      String printComplete,
      String availableYN,
      String healthSummary,
      String typeOfHealthSummary,
      String toolkitMember,
      String packageInterfaceForInput,
      String dynamicSelections,
      String doNotUseDfnAsASubscript,
      String allowedObjectUse,
      String askForAdditionalNarrative,
      String askForClinicalLexicon,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "358.6",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (entryPoint != null && !entryPoint.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, entryPoint);
      if (routine != null && !routine.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, routine);
      if (custodialPackage != null && !custodialPackage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, custodialPackage);
      if (variableData != null && !variableData.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, variableData);
      if (actionType != null && !actionType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, actionType);
      if (dataType != null && !dataType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dataType);
      if (printComplete != null && !printComplete.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, printComplete);
      if (availableYN != null && !availableYN.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, availableYN);
      if (healthSummary != null && !healthSummary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, healthSummary);
      if (typeOfHealthSummary != null && !typeOfHealthSummary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, typeOfHealthSummary);
      if (toolkitMember != null && !toolkitMember.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, toolkitMember);
      if (packageInterfaceForInput != null && !packageInterfaceForInput.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, packageInterfaceForInput);
      if (dynamicSelections != null && !dynamicSelections.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, dynamicSelections);
      if (doNotUseDfnAsASubscript != null && !doNotUseDfnAsASubscript.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, doNotUseDfnAsASubscript);
      if (allowedObjectUse != null && !allowedObjectUse.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, allowedObjectUse);
      if (askForAdditionalNarrative != null && !askForAdditionalNarrative.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, askForAdditionalNarrative);
      if (askForClinicalLexicon != null && !askForClinicalLexicon.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, askForClinicalLexicon);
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
      return new State(id, "IBDE", 358, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibde-358-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibde-358-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibde-358-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBDE358Entity(EventSourcedEntityContext context) {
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

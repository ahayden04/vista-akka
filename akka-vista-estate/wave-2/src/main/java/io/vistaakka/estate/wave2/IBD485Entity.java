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
 *   Prefix: IBD | Name: AUTOMATED INFO COLLECTION SYS | ^DIC(9.4) IEN: 485 | Wave: 2
 *   Owned FileMan Files: 43 (43 with live ^DD schemas, 724 total ^DD fields) | Primary File: #357.3 (^IBE(357.3,)
 *   Mapped RPCs: 16 | MUMPS Routines: 404
 */
@Component(id = "vista-ibd-485")
public class IBD485Entity extends EventSourcedEntity<IBD485Entity.State, IBD485Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("357:^IBE(357,", "357.08:^IBD(357.08,", "357.09:^IBD(357.09,", "357.1:^IBE(357.1,", "357.2:^IBE(357.2,", "357.3:^IBE(357.3,", "357.4:^IBE(357.4,", "357.5:^IBE(357.5,", "357.6:^IBE(357.6,", "357.69:^IBE(357.69,", "357.7:^IBE(357.7,", "357.8:^IBE(357.8,", "357.91:^IBE(357.91,", "357.92:^IBE(357.92,", "357.93:^IBE(357.93,", "357.94:^IBE(357.94,");
  public static final List<String> MAPPED_RPCS = List.of("IBD EXPAND FORMID", "IBD GET FORMSPEC", "IBD GET INPUT OBJECT BY CLINIC", "IBD GET INPUT OBJECT BY FORM", "IBD GET ONE INPUT OBJECT", "IBD RECEIVE FORM DATA", "IBD VALIDATE USER", "IBD RECEIVE DATA", "IBD RETURN IMAGE ID", "IBD ELAPSED TIME", "IBD STORE WORKSTATION ERROR", "IBD STORE IMAGE NAME", "IBD GET ALL PCE DATA", "IBD GET PAST APPT LIST", "IBD GET FORMSPEC GLOBAL", "IBD GET SCAN PAGE INFO");
  public static final String PRIMARY_FILE_NUM = "357.3";
  public static final int DD_FILES_TYPED = 43;
  public static final int DD_FIELDS_TYPED = 724;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("357", buildSchema_357());
    map.put("357.08", buildSchema_357_08());
    map.put("357.09", buildSchema_357_09());
    map.put("357.1", buildSchema_357_1());
    map.put("357.2", buildSchema_357_2());
    map.put("357.3", buildSchema_357_3());
    map.put("357.4", buildSchema_357_4());
    map.put("357.5", buildSchema_357_5());
    map.put("357.6", buildSchema_357_6());
    map.put("357.69", buildSchema_357_69());
    map.put("357.7", buildSchema_357_7());
    map.put("357.8", buildSchema_357_8());
    map.put("357.91", buildSchema_357_91());
    map.put("357.92", buildSchema_357_92());
    map.put("357.93", buildSchema_357_93());
    map.put("357.94", buildSchema_357_94());
    map.put("357.95", buildSchema_357_95());
    map.put("357.96", buildSchema_357_96());
    map.put("357.97", buildSchema_357_97());
    map.put("357.98", buildSchema_357_98());
    map.put("357.99", buildSchema_357_99());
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
    map.put("359", buildSchema_359());
    map.put("359.1", buildSchema_359_1());
    map.put("359.2", buildSchema_359_2());
    map.put("359.3", buildSchema_359_3());
    map.put("359.94", buildSchema_359_94());
    map.put("409.95", buildSchema_409_95());
    map.put("409.96", buildSchema_409_96());
    map.put("43", buildSchema_43());
    return Map.copyOf(map);
  }

  private static void addFields_357_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIMPLEX/DUPLEX", "simplexDuplex", "SET_OF_CODES", "0", "2", "", List.of("0:SIMPLEX", "1:DUPLEX,LONG-EDGE BINDING", "2:DUPLEX,SHORT-EDGE BINDING"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF USE", "typeOfUse", "SET_OF_CODES", "0", "4", "", List.of("0:RESERVED FOR UTILITY", "1:OUTPATIENT ENCOUNTER FORM"), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPILED?", "compiled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES", "F:COMPILATION FAILED"), false));
    list.add(new FileManDD.FieldSpec(".06", "USE ICR?", "useIcr", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TOOLKIT", "toolkit", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNED/MANUAL DATA ENTRY", "scannedManualDataEntry", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:133 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODING SYSTEM UPDATES", "codingSystemUpdates", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_357_0(list);
    return new FileManDD.FileSchema("357", "ENCOUNTER FORM", "^IBE(357,", List.copyOf(list));
  }

  private static void addFields_357_08_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RUN DATE/TIME", "runDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RECORDS TO PURGE THIS RUN", "recordsToPurgeThisRun", "SET_OF_CODES", "0", "2", "", List.of("0:NONE", "1:COMPLETE", "2:ALL"), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTRIES PURGE UP TO", "entriesPurgeUpTo", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM TRACKING ENTRIES DELETED", "formTrackingEntriesDeleted", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORM DEFINIT. ENTRIES DELETED", "formDefinitEntriesDeleted", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FORM SPEC ENTRIES DELETED", "formSpecEntriesDeleted", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ERROR LOG ENTRIES DELETED", "errorLogEntriesDeleted", "NUMBER", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_08() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_08_0(list);
    return new FileManDD.FileSchema("357.08", "AICS PURGE LOG", "^IBD(357.08,", List.copyOf(list));
  }

  private static void addFields_357_09_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RECORDS TO PURGE", "recordsToPurge", "SET_OF_CODES", "0", "2", "", List.of("0:NONE", "1:COMPLETED", "2:ALL"), false));
    list.add(new FileManDD.FieldSpec(".03", "FORM TRACKING RETENTION DAYS", "formTrackingRetentionDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEFAULT DATA ENTRY FORM", "defaultDataEntryForm", "POINTER", "0", "4", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PRINT FORMS FOR INPATIENTS", "printFormsForInpatients", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "MAKE APPOINTMENT IN DATA ENTRY", "makeAppointmentInDataEntry", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "PASS DATA TO PCE", "passDataToPce", "SET_OF_CODES", "0", "7", "", List.of("0:BACKGROUND", "1:BACKGROUND/W VALIDATION", "2:FOREGROUND/NO DISPLAY", "3:FOREGROUND/WITH DISPLAY"), false));
    list.add(new FileManDD.FieldSpec(".08", "FILL % FOR BUBBLES", "fillForBubbles", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BACKGROUND % FOR BUBBLES", "backgroundForBubbles", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DAYS TO PRINT 1010F", "daysToPrint1010f", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DAYS TO RETAIN PENDING PAGES", "daysToRetainPendingPages", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "REDUCE HANDPRINT RECOGNITION SIZE", "reduceHandprintRecognitionSize", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DARKNESS OF DOTS", "darknessOfDots", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CLOSENESS OF DOTS", "closenessOfDots", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PURGE NOTIFICATION MAIL GROUP", "purgeNotificationMailGroup", "POINTER", "1", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "STOP DEFAULTING C/O DATE/TIME", "stopDefaultingCODateTime", "SET_OF_CODES", "1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "PRINT MGR'S QUEUING PARAM NAME", "printMgrSQueuingParamName", "MULTIPLE", "Q", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_09() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_357_09_0(list);
    return new FileManDD.FileSchema("357.09", "ENCOUNTER FORM PARAMETERS", "^IBD(357.09,", List.copyOf(list));
  }

  private static void addFields_357_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FORM", "form", "POINTER", "0", "2", "357", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BLOCK'S STARTING ROW", "blockSStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BLOCK'S STARTING COLUMN", "blockSStartingColumn", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WIDTH IN CHARACTERS", "widthInCharacters", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "HEIGHT IN LINES", "heightInLines", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "OUTLINE TYPE", "outlineType", "SET_OF_CODES", "0", "10", "", List.of("1:SOLID LINE", "2:INVISIBLE"), true));
    list.add(new FileManDD.FieldSpec(".11", "BLOCK HEADER", "blockHeader", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HEADER APPEARANCE", "headerAppearance", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "TOOLKIT ORDER", "toolkitOrder", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMPILED STRINGS", "compiledStrings", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPILED VERTICAL LINES", "compiledVerticalLines", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPILED BUBBLES", "compiledBubbles", "MULTIPLE", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMPILED HAND PRINT FIELDS", "compiledHandPrintFields", "MULTIPLE", "H", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_357_1_0(list);
    return new FileManDD.FileSchema("357.1", "ENCOUNTER FORM BLOCK", "^IBE(357.1,", List.copyOf(list));
  }

  private static void addFields_357_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SUBCOLUMN HEADER APPEARANCE", "subcolumnHeaderAppearance", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COLUMN HEADER", "columnHeader", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COLUMN HEADER APPEARANCE", "columnHeaderAppearance", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBCOLUMNS SEPARATED WITH?", "subcolumnsSeparatedWith", "SET_OF_CODES", "0", "7", "", List.of("1:ONE SPACE", "2:TWO SPACES", "3:LINE", "4:SPACE/LINE/SPACE"), true));
    list.add(new FileManDD.FieldSpec(".08", "EXTRA LINES FOR SELECTIONS", "extraLinesForSelections", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GROUP HEADER APPEARANCE", "groupHeaderAppearance", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SELECTION INTERFACE", "selectionInterface", "POINTER", "0", "11", "357.6", List.of(), true));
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

  private static FileManDD.FileSchema buildSchema_357_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_357_2_0(list);
    return new FileManDD.FileSchema("357.2", "SELECTION LIST", "^IBE(357.2,", List.copyOf(list));
  }

  private static void addFields_357_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SELECTION ID", "selectionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLACE HOLDER ONLY", "placeHolderOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SELECTION GROUP", "selectionGroup", "POINTER", "0", "4", "357.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ORDER WITHIN GROUP", "printOrderWithinGroup", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PLACE HOLDER TEXT", "placeHolderText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USE AS SUBHEADER?", "useAsSubheader", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "STOP USING SUBHEADER?", "stopUsingSubheader", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "QUANTITY", "quantity", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCOLUMN VALUE", "subcolumnValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NARRATIVE TO SEND TO PCE", "narrativeToSendToPce", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLINICAL LEXICON ENTRY", "clinicalLexiconEntry", "POINTER", "2", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SECOND CODE", "secondCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "THIRD CODE", "thirdCode", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT MODIFIER", "cptModifier", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ICD CODE EDIT DATE/TIME", "icdCodeEditDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ICD CHANGES MADE BY", "icdChangesMadeBy", "POINTER", "4", "2", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_357_3_0(list);
    return new FileManDD.FileSchema("357.3", "SELECTION", "^IBE(357.3,", List.copyOf(list));
  }

  private static void addFields_357_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVISIBLE", "invisible", "SET_OF_CODES", "0", "4", "", List.of("I:INVISIBLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_357_4_0(list);
    return new FileManDD.FileSchema("357.4", "SELECTION GROUP", "^IBE(357.4,", List.copyOf(list));
  }

  private static void addFields_357_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF DATA", "typeOfData", "POINTER", "0", "3", "357.6", List.of(), false));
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

  private static FileManDD.FileSchema buildSchema_357_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_357_5_0(list);
    return new FileManDD.FileSchema("357.5", "DATA FIELD", "^IBE(357.5,", List.copyOf(list));
  }

  private static void addFields_357_6_0(List<FileManDD.FieldSpec> list) {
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
    list.add(new FileManDD.FieldSpec(".13", "PACKAGE INTERFACE FOR INPUT", "packageInterfaceForInput", "POINTER", "0", "13", "357.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "DO NOT USE DFN AS A SUBSCRIPT", "doNotUseDfnAsASubscript", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "ALLOWED OBJECT USE", "allowedObjectUse", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ASK FOR ADDITIONAL NARRATIVE", "askForAdditionalNarrative", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "ASK FOR CLINICAL LEXICON", "askForClinicalLexicon", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "DQ REQUIRED", "dqRequired", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "ASK FOR CLINICAL REMINDERS", "askForClinicalReminders", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "ASK FOR CPT MODIFIERS?", "askForCptModifiers", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "ICD CODING SYSTEM", "icdCodingSystem", "POINTER", "0", "22", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PIECE 1 DESCRIPTIVE NAME", "piece1DescriptiveName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PIECE 1 MAXIMUM LENGTH", "piece1MaximumLength", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "PIECE 1 RECOMMENDED HEADER", "piece1RecommendedHeader", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "IS PIECE 1 DISPLAYABLE?", "isPiece1Displayable", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.18", "EXPORT SELECTIONS/CHOICES?", "exportSelectionsChoices", "SET_OF_CODES", "2", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "USER LOOKUP", "userLookup", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ENTRY ACTION", "entryAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "EXIT ACTION", "exitAction", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROTECTED LOCAL VARIABLES", "protectedLocalVariables", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRED LOCAL VARIABLES", "requiredLocalVariables", "MULTIPLE", "7", "0", "", List.of(), false));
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
    list.add(new FileManDD.FieldSpec("16.2", "NARRATIVE DATA TYPE", "narrativeDataType", "POINTER", "16", "2", "359.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "NARRATIVE HEADER", "narrativeHeader", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "ALLOW INPUT OF PRIMARY VALUE?", "allowInputOfPrimaryValue", "SET_OF_CODES", "16", "5", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.6", "PRIMARY VALUE DATA TYPE", "primaryValueDataType", "POINTER", "16", "6", "359.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "PRIMARY VALUE HEADER", "primaryValueHeader", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ALLOW MULTIPLIERS", "allowMultipliers", "SET_OF_CODES", "16", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16.9", "ALLOW INPUT OF MULTIPLE CODES?", "allowInputOfMultipleCodes", "SET_OF_CODES", "16", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "SELECTOR", "selector", "STRING", "17", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MANUAL DATA ENTRY ROUTINE", "manualDataEntryRoutine", "STRING", "18", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXTERNAL DISPLAY VALUES", "externalDisplayValues", "STRING", "19", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PASS DQ AS VALUE", "passDqAsValue", "SET_OF_CODES", "20", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "PCE DIM PIECE, VARIABLE VALUE", "pceDimPieceVariableValue", "STRING", "21", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_357_6_0(list);
    return new FileManDD.FileSchema("357.6", "PACKAGE INTERFACE", "^IBE(357.6,", List.copyOf(list));
  }

  private static void addFields_357_69_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "SHORT NAME", "shortName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "RECOMMENDED HEADER", "recommendedHeader", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RECOMMENDED TEXT", "recommendedText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "NEW,ESTABLISHED,CONSULT", "newEstablishedConsult", "SET_OF_CODES", "0", "5", "", List.of("1:NEW", "2:ESTABLISHED", "3:CONSULT", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW QUANTITY GREATER THAN 1", "allowQuantityGreaterThan1", "SET_OF_CODES", "0", "6", "", List.of("N:NO", "Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_69() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_69_0(list);
    return new FileManDD.FileSchema("357.69", "TYPE OF VISIT", "^IBE(357.69,", List.copyOf(list));
  }

  private static void addFields_357_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINE STARTING COLUMN", "lineStartingColumn", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LINE STARTING ROW", "lineStartingRow", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "4", "", List.of("H:HORIZONTAL", "V:VERTICAL"), true));
    list.add(new FileManDD.FieldSpec(".05", "LENGTH", "length", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "BLOCK", "block", "POINTER", "0", "6", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF LINES", "numberOfLines", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LINE SPACING", "lineSpacing", "SET_OF_CODES", "0", "8", "", List.of("s:SINGLE", "d:DOUBLE", "t:TRIPLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_357_7_0(list);
    return new FileManDD.FileSchema("357.7", "FORM LINE", "^IBE(357.7,", List.copyOf(list));
  }

  private static void addFields_357_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TEXT AREA STARTING COLUMN", "textAreaStartingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TEXT AREA STARTING ROW", "textAreaStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TEXT WIDTH", "textWidth", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TEXT HEIGHT", "textHeight", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_8_0(list);
    return new FileManDD.FileSchema("357.8", "TEXT AREA", "^IBE(357.8,", List.copyOf(list));
  }

  private static void addFields_357_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY STRING", "displayString", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOOL KIT MEMBER?", "toolKitMember", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "REQUIRES SPECIAL PROCEDURE?", "requiresSpecialProcedure", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_357_91_0(list);
    return new FileManDD.FileSchema("357.91", "MARKING AREA TYPE", "^IBE(357.91,", List.copyOf(list));
  }

  private static void addFields_357_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT CONDITION", "printCondition", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_357_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_357_92_0(list);
    return new FileManDD.FileSchema("357.92", "PRINT CONDITIONS", "^IBE(357.92,", List.copyOf(list));
  }

  private static void addFields_357_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "QUESTION OR EXPLANATION ", "questionOrExplanation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STARTING COLUMN FOR TEXT", "startingColumnForText", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ROW FOR TEXT", "startingRowForText", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE OF DATA", "typeOfData", "POINTER", "0", "6", "357.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TEXT APPEARANCE", "textAppearance", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BLOCK", "block", "POINTER", "0", "8", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SELECTION RULE", "selectionRule", "SET_OF_CODES", "0", "9", "", List.of("0:ANY NUMBER", "1:EXACTLY ONE", "2:AT MOST ONE (0 or 1)", "3:AT LEAST ONE (1 or more)"), false));
    list.add(new FileManDD.FieldSpec("1", "CHOICE", "choice", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_357_93_0(list);
    return new FileManDD.FileSchema("357.93", "MULTIPLE CHOICE FIELD", "^IBE(357.93,", List.copyOf(list));
  }

  private static void addFields_357_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERMINAL TYPE", "terminalType", "POINTER", "0", "1", "3.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINTER LANGUAGE TYPE", "printerLanguageType", "SET_OF_CODES", "0", "2", "", List.of("1:PCL5"), false));
    list.add(new FileManDD.FieldSpec(".03", "SIMPLEX", "simplex", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DUPLEX, LONG-EDGE BINDING", "duplexLongEdgeBinding", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DUPLEX, SHORT-EDGE BINDING", "duplexShortEdgeBinding", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TCP PRINTER", "tcpPrinter", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "RESET EXECUTE CODE", "resetExecuteCode", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_94_0(list);
    return new FileManDD.FileSchema("357.94", "ENCOUNTER FORM PRINTERS", "^IBE(357.94,", List.copyOf(list));
  }

  private static void addFields_357_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE MARKED FOR DELETION", "dateMarkedForDeletion", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE", "source", "SET_OF_CODES", "0", "3", "", List.of("1:AICS", "2:PANDAS", "3:TELEFORM", "4:PEN", "99:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNABLE?", "scannable", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId2", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:133 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "DATE CREATED", "dateCreated", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "FORM NAME", "formName", "POINTER", "0", "21", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BUBBLES", "bubbles", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HAND PRINT FIELDS", "handPrintFields", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CLINICS USING THIS FORM", "clinicsUsingThisForm", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PANDAS HEADERS", "pandasHeaders", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "PANDAS TIMESTAMP", "pandasTimestamp", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PANDAS FORMID", "pandasFormid", "NUMBER", "12", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_357_95_0(list);
    return new FileManDD.FileSchema("357.95", "FORM DEFINITION", "^IBD(357.95,", List.copyOf(list));
  }

  private static void addFields_357_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINTED FORM ID", "printedFormId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "APPOINTMENT", "appointment", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM TYPE", "formType", "POINTER", "0", "4", "357.95", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME PRINTED", "dateTimePrinted", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME RECEIVED IN DHCP", "dateTimeReceivedInDhcp", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SOURCE OF FORM ID", "sourceOfFormId", "SET_OF_CODES", "0", "7", "", List.of("1:IB", "2:PANDAS", "3:TELEFORM", "4:PEN", "5:WORKSTATION", "99:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".08", "FORM TYPE ID (EXTERNAL SOURCE)", "formTypeIdExternalSource", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EXTERNAL PRINTED FORM ID", "externalPrintedFormId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CLINIC", "clinic", "POINTER", "0", "10", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PROCESSING STATUS", "processingStatus", "SET_OF_CODES", "0", "11", "", List.of("1:PRINTED", "2:SCANNED", "3:SCANNED TO PCE", "4:SCANNED W/PCE ERROR", "5:DATA ENTRY", "6:DATA ENTRY TO PCE", "7:DATA ENTRY W/PCE ERROR", "11:PENDING PAGES", "12:ERROR DETECTED,NOT TRANSMITTED", "20:AVAILABLE FOR DATA ENTRY"), false));
    list.add(new FileManDD.FieldSpec(".12", "ERROR", "error", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "EDITING DETECTED", "editingDetected", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "NO APPOINTMENT ENTRY", "noAppointmentEntry", "SET_OF_CODES", "0", "14", "", List.of("0:APPOINTMENT EXISTS", "1:NO APPOINTMENT ENTRY"), false));
    list.add(new FileManDD.FieldSpec(".15", "TOTAL SECONDS TO INPUT", "totalSecondsToInput", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "USER INPUTTING DATA", "userInputtingData", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DYNAMIC LIST ITEMS", "dynamicListItems", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OVERFLOW DATA", "overflowData", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STORED IMAGES", "storedImages", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SCANNED PAGES", "scannedPages", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RAW SCANNED DATA", "rawScannedData", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_357_96_0(list);
    return new FileManDD.FileSchema("357.96", "ENCOUNTER FORM TRACKING", "^IBD(357.96,", List.copyOf(list));
  }

  private static void addFields_357_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LAST FIELD LOCATOR TABLE ID", "lastFieldLocatorTableId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST PRINTED FORM ID", "lastPrintedFormId", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LAST UNKNOWN IMAGE ID", "lastUnknownImageId", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_357_97_0(list);
    return new FileManDD.FileSchema("357.97", "ENCOUNTER FORM COUNTERS", "^IBD(357.97,", List.copyOf(list));
  }

  private static void addFields_357_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RECOMMENDED HEADER", "recommendedHeader", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_357_98_0(list);
    return new FileManDD.FileSchema("357.98", "AICS DATA QUALIFIERS", "^IBD(357.98,", List.copyOf(list));
  }

  private static void addFields_357_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "CLINICS", "clinics", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DIVISION", "division", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_357_99_0(list);
    return new FileManDD.FileSchema("357.99", "PRINT MANAGER CLINIC GROUPS", "^IBD(357.99,", List.copyOf(list));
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

  private static void addFields_359_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONVERTED FORM", "convertedForm", "POINTER", "0", "1", "357", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ORIGINAL FORM", "originalForm", "POINTER", "0", "2", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NAME OF ORIGINAL FORM", "nameOfOriginalForm", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE OF CONVERSION", "dateOfConversion", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SUBSTITUTION OCCURRED?", "substitutionOccurred", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "WARNINGS", "warnings", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_359() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_359_0(list);
    return new FileManDD.FileSchema("359", "CONVERTED FORMS", "^IBD(359,", List.copyOf(list));
  }

  private static void addFields_359_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATA TYPE", "dataType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXIMUM LENGTH FOR INPUT", "maximumLengthForInput", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT FORMAT", "printFormat", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SPACE ALLOCATION", "spaceAllocation", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "REQUIRED CONFIDENCE", "requiredConfidence", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "RECOMMENDED LABEL", "recommendedLabel", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LABEL FOR UNIT OF MEASUREMENT", "labelForUnitOfMeasurement", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PCE DIM VITALS TYPE", "pceDimVitalsType", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PCE DIM VITALS UNITS", "pceDimVitalsUnits", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PCE DIM INPUT TRANSFORM", "pceDimInputTransform", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HELP FOR INPUT TRANSFORM", "helpForInputTransform", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "PAPER KEYBOARD DATA TYPE", "paperKeyboardDataType", "SET_OF_CODES", "10", "1", "", List.of("a:ALPHA (any ASCII)", "d:DATE (MM/DD/YY)", "f:FLOATING POINT NUMBER", "i:INTEGER", "t:TIME (HHMM, VA FileMan format)"), false));
    list.add(new FileManDD.FieldSpec("10.02", "PAPER KEYBOARD PICTURE", "paperKeyboardPicture", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "DICTIONARY", "dictionary", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "PK PICTURES FOR SUBFIELDS", "pkPicturesForSubfields", "STRING", "10", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_359_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_359_1_0(list);
    return new FileManDD.FileSchema("359.1", "AICS DATA ELEMENTS", "^IBE(359.1,", List.copyOf(list));
  }

  private static void addFields_359_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE CREATED", "dateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FORM NAME", "formName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FORM SPEC DESCRIPTION", "formSpecDescription", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_359_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_359_2_0(list);
    return new FileManDD.FileSchema("359.2", "FORM SPECS", "^IBD(359.2,", List.copyOf(list));
  }

  private static void addFields_359_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR DATE/TIME", "errorDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENCOUNTER DATE/TIME", "encounterDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM DEFINITION", "formDefinition", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORM TRACKING NUMBER", "formTrackingNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATA INTERNAL NUMBER", "dataInternalNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATA VALUE", "dataValue", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ERROR SOURCE", "errorSource", "SET_OF_CODES", "0", "8", "", List.of("1:AICS", "2:PANDAS", "99:PCE"), false));
    list.add(new FileManDD.FieldSpec(".09", "FORM NAME", "formName", "POINTER", "0", "9", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PACKAGE INTERFACE", "packageInterface", "POINTER", "0", "10", "357.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "QUALIFIER", "qualifier", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATA TEXT", "dataText", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "USER", "user", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DIALOG NUMBER", "dialogNumber", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PAGE", "page", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "WORKSTATION ID", "workstationId", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "OPTION", "option", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE ERROR CORRECTED", "dateErrorCorrected", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "USER CORRECTING DATA", "userCorrectingData", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ERROR REVIEWED OR CORRECTED", "errorReviewedOrCorrected", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "CLINIC", "clinic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ERROR MESSAGE", "errorMessage", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_359_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_359_3_0(list);
    return new FileManDD.FileSchema("359.3", "AICS ERROR AND WARNING LOG", "^IBD(359.3,", List.copyOf(list));
  }

  private static void addFields_359_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LABEL", "label", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STARTING COLUMN", "startingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ROW", "startingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "LABEL APPEARANCE", "labelAppearance", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TYPE OF DATA", "typeOfData", "POINTER", "0", "6", "357.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "BLOCK", "block", "POINTER", "0", "8", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DHCP DATA ELEMENT", "dhcpDataElement", "POINTER", "0", "10", "359.1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_359_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_359_94_0(list);
    return new FileManDD.FileSchema("359.94", "HAND PRINT FIELD", "^IBE(359.94,", List.copyOf(list));
  }

  private static void addFields_409_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BASIC DEFAULT ENCOUNTER FORM", "basicDefaultEncounterForm", "POINTER", "0", "2", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUPPLMNTL FORM - ESTBLSHED PT.", "supplmntlFormEstblshedPt", "POINTER", "0", "3", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SUPPLMNTL FORM - FIRST VISIT", "supplmntlFormFirstVisit", "POINTER", "0", "4", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORM W/O PATIENT DATA", "formWOPatientData", "POINTER", "0", "5", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SUPPLMNTL FORM #1 ALL PATIENTS", "supplmntlForm1AllPatients", "POINTER", "0", "6", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESERVED FOR FUTURE USE", "reservedForFutureUse", "POINTER", "0", "7", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SUPPLMNTL FORM #2 ALL PATIENTS", "supplmntlForm2AllPatients", "POINTER", "0", "8", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUPPLMNTL FORM #3 ALL PATIENTS", "supplmntlForm3AllPatients", "POINTER", "0", "9", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DON'T USE PCMM PROVIDERS", "donTUsePcmmProviders", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXCLUDED REPORT", "excludedReport", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_409_95_0(list);
    return new FileManDD.FileSchema("409.95", "PRINT MANAGER CLINIC SETUP", "^SD(409.95,", List.copyOf(list));
  }

  private static void addFields_409_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_96_0(list);
    return new FileManDD.FileSchema("409.96", "PRINT MANAGER DIVISION SETUP", "^SD(409.96,", List.copyOf(list));
  }

  private static void addFields_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEMODIALYSIS WARD", "hemodialysisWard", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM TIMEOUT", "systemTimeout", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS TO MAINTAIN G&L CORR", "daysToMaintainGLCorr", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FOR LATE DISPOSITION", "timeForLateDisposition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPPLEMENTAL 10/10", "supplemental1010", "SET_OF_CODES", "0", "8", "", List.of("1:DO NOT PRINT WITH 10 10", "0:PRINT WITH 10 10"), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT DRUG PROFILES WITH 10-10", "printDrugProfilesWith1010", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT PTF MESSAGE PRINTER", "defaultPtfMessagePrinter", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "PRINT PTF MESSAGES?", "printPtfMessages", "SET_OF_CODES", "0", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.6", "AUTOMATIC PTF MESSAGES?", "automaticPtfMessages", "SET_OF_CODES", "0", "40", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLIEST DATE FOR G&L", "earliestDateForGL", "DATE_FM", "GL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIDIVISION MED CENTER?", "multidivisionMedCenter", "SET_OF_CODES", "GL", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL CENTER NAME", "medicalCenterName", "POINTER", "GL", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "AFFILIATED", "affiliated", "SET_OF_CODES", "GL", "4", "", List.of("0:NO", "1:YES", "2:INTERMEDIATE"), true));
    list.add(new FileManDD.FieldSpec("14", "*HONEYWELL SITE", "honeywellSite", "SET_OF_CODES", "H", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "NURSING HOME WARDS?", "nursingHomeWards", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DOMICILIARY WARDS?", "domiciliaryWards", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "USE HINQ INQUIRY?", "useHinqInquiry", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "EMBOSSERS ON-LINE", "embossersOnLine", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "USE CLOSEST PRINTER", "useClosestPrinter", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT CODE SHEET PRINTER", "defaultCodeSheetPrinter", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "VIEW CHECK OUT INFO DEFAULT", "viewCheckOutInfoDefault", "SET_OF_CODES", "0", "32", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("33", "DAYS TO MAINTAIN SENSITIVITY", "daysToMaintainSensitivity", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SHOW STATUS SCREEN", "showStatusScreen", "SET_OF_CODES", "0", "34", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("37", "CONSISTENCY CHECKER ON?", "consistencyCheckerOn", "SET_OF_CODES", "0", "37", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ABBREVIATED PATIENT INQUIRY?", "abbreviatedPatientInquiry", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "ASK DEVICE IN REGISTRATION", "askDeviceInRegistration", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "RUN CO-PAY SOFTWARE?", "runCoPaySoftware", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT HEALTH SUMMARY?", "printHealthSummary", "SET_OF_CODES", "0", "42", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "DEFAULT HEALTH SUMMARY", "defaultHealthSummary", "POINTER", "0", "43", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "CHOICE OF DRUG PROFILE TYPE?", "choiceOfDrugProfileType", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT TYPE OF DRUG PROFILE", "defaultTypeOfDrugProfile", "SET_OF_CODES", "0", "45", "", List.of("A:ACTION", "I:INFORMATIONAL"), false));
    list.add(new FileManDD.FieldSpec("46", "DAYS TO UPDATE MEDICAID", "daysToUpdateMedicaid", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRINT ENCOUNTER FORM AT REG.", "printEncounterFormAtReg", "SET_OF_CODES", "0", "47", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "DEFAULT EF PRINTER", "defaultEfPrinter", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "G&L STARTED", "gLStarted", "DATE_FM", "GLS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECALC STARTED", "recalcStarted", "DATE_FM", "GLS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RECALC UP TO", "recalcUpTo", "DATE_FM", "GLS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ZTSK(RECALC)", "ztskRecalc", "NUMBER", "GLS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SCHEDULED(RECALC)", "scheduledRecalc", "DATE_FM", "GLS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CPU(RECALC)", "cpuRecalc", "STRING", "GLS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTO RECALC LAST STARTED", "autoRecalcLastStarted", "DATE_FM", "GLS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CPU(AUTO RECALC)", "cpuAutoRecalc", "STRING", "GLS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTO RECALC FINISHED", "autoRecalcFinished", "DATE_FM", "GLS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTO RECALC BACK TO", "autoRecalcBackTo", "DATE_FM", "GLS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "G&L LAST RUN", "gLLastRun", "DATE_FM", "GLS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REGISTRATION TEMPLATE (LOCAL)", "registrationTemplateLocal", "POINTER", "0", "35", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "USE HIGH INTENSITY ON SCREENS?", "useHighIntensityOnScreens", "SET_OF_CODES", "0", "36", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "EXCLUDE WHICH TERMINAL TYPES?", "excludeWhichTerminalTypes", "MULTIPLE", "TERM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONSISTENCY PURGE STARTED", "consistencyPurgeStarted", "DATE_FM", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONSISTENCY PURGE LAST RAN", "consistencyPurgeLastRan", "DATE_FM", "CON", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONSISTENCY REBUILD STARTED", "consistencyRebuildStarted", "DATE_FM", "CON", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONSISTENCY REBUILD LAST RAN", "consistencyRebuildLastRan", "DATE_FM", "CON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONSISTENCY UPDATE STARTED", "consistencyUpdateStarted", "DATE_FM", "CON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CONSISTENCY UPDATE LAST RAN", "consistencyUpdateLastRan", "DATE_FM", "CON", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OVERDUE ABSENCE SEARCH DATE", "overdueAbsenceSearchDate", "DATE_FM", "CON", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "PROVIDER CONVERSION", "providerConversion", "MULTIPLE", "PCON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PROVIDER CONVERSION LOG", "providerConversionLog", "WORD_PROCESSING", "PCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SUSPENSE FILE PENDING", "suspenseFilePending", "SET_OF_CODES", "HQ", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "AUTO-REQUEUE OF PROCESSING", "autoRequeueOfProcessing", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("108", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*TARGET ROUTING SYMBOL", "targetRoutingSymbol", "SET_OF_CODES", "HQ", "10", "", List.of("TGE:TGE (Philly)", "TGC:TGC (Hines)", "TGW:TGW (Austin)"), false));
    list.add(new FileManDD.FieldSpec("111", "MAILMAN INTERFACE", "mailmanInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "14", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("140", "VADATS CODE", "vadatsCode", "MULTIPLE", "HQVD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "HINQ NOMAIL GROUP", "hinqNomailGroup", "POINTER", "HQNMG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "SCLR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "SCHEDULING ARCHIVE DATE", "schedulingArchiveDate", "MULTIPLE", "SDAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "APPT SEARCH THRESHOLD", "apptSearchThreshold", "NUMBER", "SCLR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "PATIENT OR CLINIC", "patientOrClinic", "POINTER", "SCLR", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "APPT. UPDATE MAIL GROUP", "apptUpdateMailGroup", "POINTER", "SCLR", "15", "3.8", List.of(), false));
  }

  private static void addFields_43_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("216", "NPCDB MAIL GROUP", "npcdbMailGroup", "POINTER", "SCLR", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "LATE ACTIVITY MAIL GROUP", "lateActivityMailGroup", "POINTER", "SCLR", "17", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE CHECK OUT REQUIRED", "dateCheckOutRequired", "DATE_FM", "SCLR", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("224", "ALLOW UP-ARROW OUT OF CLASS.", "allowUpArrowOutOfClass", "SET_OF_CODES", "SCLR", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("226", "API ERRORS MAIL GROUP", "apiErrorsMailGroup", "POINTER", "SCLR", "26", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "API NOTIFICATIONS TO PROCESS", "apiNotificationsToProcess", "SET_OF_CODES", "SCLR", "27", "", List.of("E:ERRORS ONLY", "WE:WARNINGS & ERRORS", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("250", "MEANS TEST DATA", "meansTestData", "MULTIPLE", "MT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "*CARE COSTS", "careCosts", "MULTIPLE", "MT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.701", "CURRENT PIVOT ENTRY", "currentPivotEntry", "NUMBER", "HL7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("391.7012", "SEND PIMS HL7 V2.2 MESSAGES", "sendPimsHl7V22Messages", "SET_OF_CODES", "HL7", "2", "", List.of("1:SEND", "0:STOP"), false));
    list.add(new FileManDD.FieldSpec("391.7013", "SEND PIMS HL7 V2.3 MESSAGES", "sendPimsHl7V23Messages", "SET_OF_CODES", "HL7", "3", "", List.of("1:SEND", "0:STOP", "2:SUSPEND"), false));
    list.add(new FileManDD.FieldSpec("391.7014", "CREATE MFU FOR RAI MDS", "createMfuForRaiMds", "SET_OF_CODES", "HL7", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("391.702", "PIVOT FILE DAYS TO RETAIN", "pivotFileDaysToRetain", "NUMBER", "HL7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.705", "RAI INTEGRATED SITE", "raiIntegratedSite", "SET_OF_CODES", "HL7", "5", "", List.of("0:NOT INTEGRATED", "1:INTEGRATED, SINGLE DB", "2:INTEGRATED, MULTIPLE DB"), false));
    list.add(new FileManDD.FieldSpec("401", "IRT BACKGROUND JOB LAST RUN", "irtBackgroundJobLastRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "DEATH GROUP", "deathGroup", "POINTER", "NOT", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "NEW PATIENT GROUP", "newPatientGroup", "POINTER", "NOT", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "NAME CHANGE GROUP", "nameChangeGroup", "POINTER", "NOT", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SSN CHANGE GROUP", "ssnChangeGroup", "POINTER", "NOT", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "UNVERIFIED ADMIT GROUP", "unverifiedAdmitGroup", "POINTER", "NOT", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "INCONSISTENCY EDIT GROUP", "inconsistencyEditGroup", "POINTER", "NOT", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "NON-VETERAN ADMIT GROUP", "nonVeteranAdmitGroup", "POINTER", "NOT", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "OVERDUE ABSENCES GROUP", "overdueAbsencesGroup", "POINTER", "NOT", "8", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "PATIENT DELETED GROUP", "patientDeletedGroup", "POINTER", "NOT", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "SENSITIVE REC ACCESSED GROUP", "sensitiveRecAccessedGroup", "POINTER", "NOT", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "SENSITIVITY REMOVED GROUP", "sensitivityRemovedGroup", "POINTER", "NOT", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "AUTO RECALC GROUP", "autoRecalcGroup", "POINTER", "NOT", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "MEANS TEST REQUIRED GROUP", "meansTestRequiredGroup", "POINTER", "NOT", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "IRT SHORT FORM LIST GROUP", "irtShortFormListGroup", "POINTER", "NOT", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "AMIS 420 STARTED", "amis420Started", "DATE_FM", "AMIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "AMIS 420 LAST COMPLETED", "amis420LastCompleted", "DATE_FM", "AMIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "AMIS 420 TASK NUMBER", "amis420TaskNumber", "NUMBER", "AMIS", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("603", "AMIS 420 STARTED BY", "amis420StartedBy", "POINTER", "AMIS", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("604", "AMIS 420 RUNNING", "amis420Running", "SET_OF_CODES", "AMIS", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("605", "PERIOD CHECKED", "periodChecked", "STRING", "AMIS", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "RUG BACKGROUND JOB LAST RUN", "rugBackgroundJobLastRun", "DATE_FM", "RUG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "RUG17 CONVERSION DATE", "rug17ConversionDate", "DATE_FM", "RUG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "BT CERTIFYING OFFICIAL", "btCertifyingOfficial", "POINTER", "BT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "BT OTHER EXPENSES ASKED", "btOtherExpensesAsked", "SET_OF_CODES", "BT", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("722", "USE TEMPORARY ADDRESS", "useTemporaryAddress", "SET_OF_CODES", "BT", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("723", "COREFLS ACTIVE", "coreflsActive", "SET_OF_CODES", "BT", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "ROUTINE", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*NAME OF UB82 SIGNER", "nameOfUb82Signer", "STRING", "UB82", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "*TITLE OF UB82 SIGNER", "titleOfUb82Signer", "STRING", "UB82", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "UB82", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("903", "*REMARK TO APPEAR ON EACH UB82", "remarkToAppearOnEachUb82", "STRING", "UB82", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "*FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "UB82", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("905", "*BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "UB82", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("906", "*UB82 CANCELLATION MAILGROUP", "ub82CancellationMailgroup", "POINTER", "UB82", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "*BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "UB82", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("908", "*UB82 DISAPPROVED MAILGROUP", "ub82DisapprovedMailgroup", "POINTER", "UB82", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "*PRINT '001' FOR TOTAL CHARGES", "print001ForTotalCharges", "SET_OF_CODES", "UB82", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("910", "*CAN INITIATOR REVIEW?", "canInitiatorReview", "SET_OF_CODES", "UB82", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("911", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "UB82-1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("912", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "UB82-1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "UB82-1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "UB82-1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("915", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "UB82-1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "UB82-1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("917", "*UB-82 INITIALIZATION NUMBER", "ub82InitializationNumber", "STRING", "UB82", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("918", "*UB-82 BILL NUMBER ASSIGNMENT", "ub82BillNumberAssignment", "STRING", "UB82", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "*MAS SERVICE POINTER", "masServicePointer", "POINTER", "UB82", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("920", "*CANCELLATION REMARK FOR FISCA", "cancellationRemarkForFisca", "STRING", "UB82-1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("921", "*CAN CLERK ENTER NON-PTF CODES", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "UB82", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("922", "*ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "UB82", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("923", "*USE OP CPT SCREEN", "useOpCptScreen", "SET_OF_CODES", "UB82", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("926", "*LAST MEANS TEST CONVERTED", "lastMeansTestConverted", "NUMBER", "MTC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("927", "*DATE MT CONVERSION STARTED", "dateMtConversionStarted", "DATE_FM", "MTC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("928", "*DATE MT CONVERSION COMPLETED", "dateMtConversionCompleted", "DATE_FM", "MTC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "VERSION", "version", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.01", "G&L INITIALIZATION DATE", "gLInitializationDate", "DATE_FM", "G", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.02", "SSN FORMAT", "ssnFormat", "SET_OF_CODES", "G", "2", "", List.of("1:WHOLE SSN", "6:LAST FOUR"), true));
    list.add(new FileManDD.FieldSpec("1000.03", "MEANS TEST DISPLAY", "meansTestDisplay", "SET_OF_CODES", "G", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.04", "PATIENT'S TREATING SPECIALTY", "patientSTreatingSpecialty", "SET_OF_CODES", "G", "4", "", List.of("1:SHOW", "0:DON'T SHOW"), true));
    list.add(new FileManDD.FieldSpec("1000.05", "TWO/THREE COLUMN DISPLAY", "twoThreeColumnDisplay", "SET_OF_CODES", "G", "5", "", List.of("2:TWO", "3:THREE"), true));
    list.add(new FileManDD.FieldSpec("1000.06", "SHOW NON-MOVEMENTS ON G&L", "showNonMovementsOnGL", "SET_OF_CODES", "G", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.07", "RECALCULATE FROM", "recalculateFrom", "DATE_FM", "G", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.08", "COUNT VIETNAM VETS REMAINING", "countVietnamVetsRemaining", "SET_OF_CODES", "G", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.09", "COUNT OVER 65'S REMAINING", "countOver65SRemaining", "SET_OF_CODES", "G", "9", "", List.of("1:YES", "0:NO"), true));
  }

  private static void addFields_43_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1000.1", "DEFAULT TREATING SPECIALTY", "defaultTreatingSpecialty", "POINTER", "G", "10", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.11", "TSR INITIALIZATION DATE", "tsrInitializationDate", "DATE_FM", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "PRE-REGISTRATION SORT", "preRegistrationSort", "SET_OF_CODES", "DGPRE", "1", "", List.of("P:PATIENT NAME", "S:MEDICAL SERVICE"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "DAYS BETWEEN CALLS", "daysBetweenCalls", "NUMBER", "DGPRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "BACKGROUND JOB FUNCTION", "backgroundJobFunction", "SET_OF_CODES", "DGPRE", "3", "", List.of("D:DELETE ALL ENTRIES", "P:DELETE CALLED PATIENTS", "DA:DELETE ENTRIES AND ADD NEW", "PA:DELETE CALLED PATIENTS AND ADD NEW", "AO:ADD NEW ENTRIES ONLY", "N:NOTHING"), false));
    list.add(new FileManDD.FieldSpec("1100.04", "DAYS TO MAINTAIN LOG", "daysToMaintainLog", "NUMBER", "DGPRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "DAYS TO PULL APPOINTMENT", "daysToPullAppointment", "NUMBER", "DGPRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.06", "RUN FOR WEEKEND", "runForWeekend", "SET_OF_CODES", "DGPRE", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1100.07", "Enable My HealtheVet Prompts?", "enableMyHealthevetPrompts", "SET_OF_CODES", "DGPRE", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1110", "CLINIC EXCLUSION", "clinicExclusion", "MULTIPLE", "DGPREC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1120", "ELIGIBILITY EXCLUSION", "eligibilityExclusion", "MULTIPLE", "DGPREE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "INTEGRATED NAME", "integratedName", "STRING", "INTEG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RESTRICT PATIENT RECORD ACCESS", "restrictPatientRecordAccess", "SET_OF_CODES", "REC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1202", "PURPLE HEART SORT", "purpleHeartSort", "SET_OF_CODES", "PH", "1", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("1203", "NET WORTH CALCULATION", "netWorthCalculation", "SET_OF_CODES", "GMT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1205", "VFA START DATE", "vfaStartDate", "DATE_FM", "VFA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "AO STA EXP DATE", "aoStaExpDate", "DATE_FM", "ENR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "SWAC STA EXP DATE", "swacStaExpDate", "DATE_FM", "ENR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PROCESS MVI DOD UPDATE?", "processMviDodUpdate", "SET_OF_CODES", "MVI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1402", "BWN ACTIVE DATE", "bwnActiveDate", "DATE_FM", "BWN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "ENABLE REALTIME ADDRESS UPDATE", "enableRealtimeAddressUpdate", "SET_OF_CODES", "RTAU", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(181);
    addFields_43_0(list);
    addFields_43_1(list);
    addFields_43_2(list);
    return new FileManDD.FileSchema("43", "MAS PARAMETERS", "^DG(43,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(357.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String selectionId,
      String placeHolderOnly,
      String selectionList,
      String selectionGroup,
      Double printOrderWithinGroup,
      String placeHolderText,
      String useAsSubheader,
      String stopUsingSubheader,
      Double quantity,
      String narrativeToSendToPce,
      String clinicalLexiconEntry,
      String secondCode,
      String thirdCode,
      String icdCodeEditDateTime,
      String icdChangesMadeBy,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "357.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (selectionId != null && !selectionId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, selectionId);
      if (placeHolderOnly != null && !placeHolderOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, placeHolderOnly);
      if (selectionList != null && !selectionList.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, selectionList);
      if (selectionGroup != null && !selectionGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, selectionGroup);
      if (printOrderWithinGroup != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(printOrderWithinGroup));
      if (placeHolderText != null && !placeHolderText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, placeHolderText);
      if (useAsSubheader != null && !useAsSubheader.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, useAsSubheader);
      if (stopUsingSubheader != null && !stopUsingSubheader.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, stopUsingSubheader);
      if (quantity != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(quantity));
      if (narrativeToSendToPce != null && !narrativeToSendToPce.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, narrativeToSendToPce);
      if (clinicalLexiconEntry != null && !clinicalLexiconEntry.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, clinicalLexiconEntry);
      if (secondCode != null && !secondCode.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, secondCode);
      if (thirdCode != null && !thirdCode.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, thirdCode);
      if (icdCodeEditDateTime != null && !icdCodeEditDateTime.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(1, icdCodeEditDateTime);
      if (icdChangesMadeBy != null && !icdChangesMadeBy.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(2, icdChangesMadeBy);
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
      return new State(id, "IBD", 485, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibd-485-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibd-485-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibd-485-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBD485Entity(EventSourcedEntityContext context) {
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

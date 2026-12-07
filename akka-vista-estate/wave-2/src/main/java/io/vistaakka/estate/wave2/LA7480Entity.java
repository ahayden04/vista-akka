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
 *   Prefix: LA7 | Name: LAB MESSAGING | ^DIC(9.4) IEN: 480 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 159 total ^DD fields) | Primary File: #61 (^LAB(61,)
 *   Mapped RPCs: 0 | MUMPS Routines: 146
 */
@Component(id = "vista-la7-480")
public class LA7480Entity extends EventSourcedEntity<LA7480Entity.State, LA7480Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("61:^LAB(61,", "62.05:^LAB(62.05,", "62.4:^LAB(62.4,", "62.48:^LAHM(62.48,", "62.485:^LAHM(62.485,", "62.49:^LAHM(62.49,", "68:^LRO(68,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "61";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 159;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("61", buildSchema_61());
    map.put("62.05", buildSchema_62_05());
    map.put("62.4", buildSchema_62_4());
    map.put("62.48", buildSchema_62_48());
    map.put("62.485", buildSchema_62_485());
    map.put("62.49", buildSchema_62_49());
    map.put("68", buildSchema_68());
    return Map.copyOf(map);
  }

  private static void addFields_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ICDO CODE", "icdoCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HL7 CODE", "hl7Code", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LEDI HL7", "lediHl7", "POINTER", "0", "9", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0961", "TIME ASPECT", "timeAspect", "POINTER", "0", "10", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SEX SPECIFIC", "sexSpecific", "SET_OF_CODES", "0", "3", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGH", "weigh", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.1", "COLLECTION SAMPLE", "collectionSample", "POINTER", "0", "6", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.05", "*NEGATIVE BACTERIOLOGY COMMENT", "negativeBacteriologyComment", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9103", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_61_0(list);
    return new FileManDD.FileSchema("61", "TOPOGRAPHY FIELD", "^LAB(61,", List.copyOf(list));
  }

  private static void addFields_62_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "URGENCY", "urgency", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CAN LAB COLLECT?", "canLabCollect", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "WORKLOAD ONLY", "workloadOnly", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "HL7 CODE", "hl7Code", "SET_OF_CODES", "0", "4", "", List.of("S:Stat (with highest priority)", "A:ASAP (Fill after S orders)", "R:Routine", "P:Preop", "T:Timing critical (do as near as possible to requested time)", "C:Callback", "PRN:As Needed"), false));
    list.add(new FileManDD.FieldSpec("4", "LEDI HL7", "lediHl7", "POINTER", "0", "5", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LABEL PRINT", "labelPrint", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES", "2:YES, REVERSE FIELD"), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_62_05_0(list);
    return new FileManDD.FileSchema("62.05", "URGENCY", "^LAB(62.05,", List.copyOf(list));
  }

  private static void addFields_62_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VENDOR CARD ADDRESS", "vendorCardAddress", "STRING", "9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SHORT ACCESSION # LENGTH", "shortAccessionLength", "NUMBER", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "WKLD METHOD", "wkldMethod", "POINTER", "SUF", "1", "64.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "WKLD CODE METHOD NAME", "wkldCodeMethodName", "STRING", "SUF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "WKLD CODE SUFFIX", "wkldCodeSuffix", "STRING", "SUF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ECHO DEVICE", "echoDevice", "POINTER", "0", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROGRAM", "program", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOAD/WORK LIST", "loadWorkList", "POINTER", "0", "4", "68.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ENTRY for LAGEN ROUTINE", "entryForLagenRoutine", "SET_OF_CODES", "0", "6", "", List.of("LOG:Accession cross-reference", "LLIST:Tray-cup or sequence x-ref", "IDENT:Invoice number cross-reference", "SEQN:Run order"), true));
    list.add(new FileManDD.FieldSpec("6", "CROSS LINKED BY", "crossLinkedBy", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "MESSAGE CONFIGURATION", "messageConfiguration", "POINTER", "0", "8", "62.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*ECHO ALL INPUT", "echoAllInput", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "METHOD", "method", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEFAULT ACCESSION AREA", "defaultAccessionArea", "POINTER", "0", "11", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OVERLAY DATA", "overlayData", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "STORE REMARKS", "storeRemarks", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "NEW DATA", "newData", "STRING", "1", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "RESTART", "restart", "STRING", "2", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HANDSHAKE RESPONSE", "handshakeResponse", "STRING", ".5", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ACK TRIGGER VALUE", "ackTriggerValue", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ACK RESPONSE VALUE", "ackResponseValue", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DIRECT DEVICE", "directDevice", "POINTER", ".75", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "LABORATORY TESTS", "laboratoryTests", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOAD CHEM TESTS", "loadChemTests", "SET_OF_CODES", "0", "5", "", List.of("T:TC ARRAY", "U:TMP GLOBAL", "N:NOTHING DONE"), false));
    list.add(new FileManDD.FieldSpec("40", "ALARM TERMINAL", "alarmTerminal", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "MICRO CARD TYPE", "microCardType", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "INTERFACE NOTES", "interfaceNotes", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "DOWNLOAD ENTRY", "downloadEntry", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "DOWNLOAD PROTOCOL ROUTINE", "downloadProtocolRoutine", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "FILE BUILD ENTRY", "fileBuildEntry", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "FILE BUILD ROUTINE", "fileBuildRoutine", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "SEND TRAY/CUP LOCATION", "sendTrayCupLocation", "SET_OF_CODES", "9", "5", "", List.of("N:no", "Y:yes"), false));
    list.add(new FileManDD.FieldSpec("96", "QUEUE BUILD", "queueBuild", "SET_OF_CODES", "9", "6", "", List.of("N:no", "Y:yes"), false));
    list.add(new FileManDD.FieldSpec("97", "MICRO INTERPRETATION CHECK", "microInterpretationCheck", "SET_OF_CODES", "9", "7", "", List.of("F:CHECK ANTIMICROBIAL FILE INTERPRETATION ONLY", "I:CHECK INSTRUMENT INTERPRETATION ONLY", "B:CHECK BOTH FILE AND INSTRUMENT INTERPRETATION OVERWRITE WITH FILE"), false));
    list.add(new FileManDD.FieldSpec("98", "AUTO DOWNLOAD", "autoDownload", "SET_OF_CODES", "9", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("99", "AUTO RELEASE", "autoRelease", "SET_OF_CODES", "9", "11", "", List.of("0:NO", "1:YES", "2:AUTO VERIFY ONLY", "3:USER RELEASE ONLY"), false));
    list.add(new FileManDD.FieldSpec("100", "METH NAME", "methName", "POINTER", "5", "1", "62.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MEAN DATA VALUE 1", "meanDataValue1", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "MEAN DATA VALUE 2", "meanDataValue2", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "MEAN DATA VALUE 3", "meanDataValue3", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "MICRO AUTO APPROVAL METHOD", "microAutoApprovalMethod", "SET_OF_CODES", "0", "15", "", List.of("RE:Results Entry", "VT:Verification by Tech", "VS:Verification by Supervisor"), false));
    list.add(new FileManDD.FieldSpec("106", "DEFAULT AUTO MICRO TEST", "defaultAutoMicroTest", "POINTER", "0", "16", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SITE NOTES DATE", "siteNotesDate", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(45);
    addFields_62_4_0(list);
    return new FileManDD.FileSchema("62.4", "AUTO INSTRUMENT", "^LAB(62.4,", List.copyOf(list));
  }

  private static void addFields_62_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONFIGURATION", "configuration", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROTOCOL", "protocol", "SET_OF_CODES", "0", "2", "", List.of("HL7:HEALTH LEVEL SEVEN", "X12:ANSI X.12", "1238:ASTM 1238", "1381:ASTM 1381", "1394:ASTM 1394", "LOCAL:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("3", "GRACE PERIOD FOR MESSAGES", "gracePeriodForMessages", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOG ERRORS", "logErrors", "SET_OF_CODES", "0", "4", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("5", "PROCESS IN", "processIn", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROCESS DOWNLOAD", "processDownload", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HL7 NON-DHCP APPLICATION", "hl7NonDhcpApplication", "POINTER", "0", "5", "770", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MULTIPLE ORDERS", "multipleOrders", "SET_OF_CODES", "0", "8", "", List.of("0:MULTIPLE PATIENTS", "1:SINGLE PATIENT", "2:SINGLE ORDER"), false));
    list.add(new FileManDD.FieldSpec("11", "INTERFACE TYPE", "interfaceType", "SET_OF_CODES", "0", "9", "", List.of("1:LAB UI", "10:LEDI", "20:POC", "21:POCA", "30:HDR", "40:OCS", "99:OTHER"), false));
    list.add(new FileManDD.FieldSpec("20", "ALERT CONDITION", "alertCondition", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "NON-VA ORDER SNOMED CODES", "nonVaOrderSnomedCodes", "MULTIPLE", "SCT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "REMOTE SYSTEM ID", "remoteSystemId", "MULTIPLE", "90", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_62_48_0(list);
    return new FileManDD.FileSchema("62.48", "LA7 MESSAGE PARAMETER", "^LAHM(62.48,", List.copyOf(list));
  }

  private static void addFields_62_485_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.3", "SEND ALERT", "sendAlert", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "BUILD LOGIC", "buildLogic", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_485() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_62_485_0(list);
    return new FileManDD.FileSchema("62.485", "LA7 MESSAGE LOG BULLETINS", "^LAHM(62.485,", List.copyOf(list));
  }

  private static void addFields_62_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE NUMBER", "messageNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "CONFIGURATION", "configuration", "POINTER", ".5", "1", "62.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("I:INCOMING", "O:OUTGOING"), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("B:BUILDING", "Q:QUEUED FOR ACTION", "E:ERROR", "X:PURGEABLE", "P:PROCESS", "A:AWAITING ACK"), false));
    list.add(new FileManDD.FieldSpec("3", "PRIORITY", "priority", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INSTRUMENT NAME", "instrumentName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ADDITIONAL MESSAGE IDENTIFIERS", "additionalMessageIdentifiers", "MULTIPLE", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE TEXT", "messageText", "POINTER", "0", "7", "62.49", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MSH", "msh", "STRING", "100", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ENCODING CHARACTERS", "encodingCharacters", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "SENDING APPLICATION", "sendingApplication", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "SENDING FACILITY", "sendingFacility", "STRING", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "RECEIVING APPLICATION", "receivingApplication", "STRING", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "RECEIVING FACILITY", "receivingFacility", "STRING", "100", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "DATE/TIME OF MESSAGE", "dateTimeOfMessage", "STRING", "100", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SECURITY", "security", "STRING", "100", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "MESSAGE TYPE", "messageType", "STRING", "100", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "MESSAGE CONTROL ID", "messageControlId", "STRING", "100", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "PROCESSING ID", "processingId", "SET_OF_CODES", "100", "11", "", List.of("D:DEBUGGING", "P:PRODUCTION", "T:TRAINING"), false));
    list.add(new FileManDD.FieldSpec("111", "VERSION ID", "versionId", "STRING", "100", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HL7 TEXT", "hl7Text", "WORD_PROCESSING", "150", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "HUID", "huid", "STRING", "63", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "REMOTE SYSTEM", "remoteSystem", "STRING", "63", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "RUID", "ruid", "STRING", "63", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "ORDERED TEST", "orderedTest", "STRING", "63", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "NLT", "nlt", "STRING", "63", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "INVERSE DATE", "inverseDate", "STRING", "63", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "SUBSCRIPT", "subscript", "STRING", "63", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "LRDFN", "lrdfn", "STRING", "63", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "ORDERED DATE", "orderedDate", "DATE_FM", "63", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "ERROR CODE", "errorCode", "STRING", "ERR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "ERROR MESSAGE", "errorMessage", "STRING", "ERR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "CH SUBSCRIPT", "chSubscript", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "HL7 ENV", "hl7Env", "STRING", "700", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_62_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_62_49_0(list);
    return new FileManDD.FileSchema("62.49", "LA7 MESSAGE QUEUE", "^LAHM(62.49,", List.copyOf(list));
  }

  private static void addFields_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AREA", "area", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LR SUBSCRIPT", "lrSubscript", "SET_OF_CODES", "0", "2", "", List.of("CH:CHEM, HEM, TOX, RIA, SER, etc.", "MI:MICROBIOLOGY", "EM:ELECTRON MICROSCOPY", "SP:SURGICAL PATHOLOGY", "CY:CYTOLOGY", "AU:AUTOPSY", "BB:BLOOD BANK"), true));
    list.add(new FileManDD.FieldSpec(".03", "CLEAN UP", "cleanUp", "SET_OF_CODES", "0", "3", "", List.of("D:DAILY", "W:WEEKLY", "M:MONTHLY", "Q:QUARTERLY", "Y:YEARLY"), true));
    list.add(new FileManDD.FieldSpec(".04", "COMMON ACCESSION #'S WITH AREA", "commonAccessionSWithArea", "POINTER", "0", "4", "68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACCESSION TRANSFORM", "accessionTransform", "POINTER", "0", "5", "62.07", List.of(), true));
    list.add(new FileManDD.FieldSpec(".051", "ACC CODE", "accCode", "STRING", ".1", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "VERIFICATION CODE", "verificationCode", "POINTER", "0", "6", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".061", "VER CODE", "verCode", "STRING", ".2", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "*IDENTITY CONTROL", "identityControl", "POINTER", "0", "7", "62.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".071", "*IDENT CODE", "identCode", "STRING", ".3", "E1,220", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRINT ORDER", "printOrder", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".085", "BYPASS ROLLOVER", "bypassRollover", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "ABBREVIATION", "abbreviation", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".091", "ASSOCIATED DIVISION", "associatedDivision", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".092", "TYPE OF ACCESSION NUMBER", "typeOfAccessionNumber", "SET_OF_CODES", ".4", "2", "", List.of("S:SHORT", "L:LONG"), false));
    list.add(new FileManDD.FieldSpec(".095", "*LAB SECTION", "labSection", "POINTER", "0", "13", "62.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".097", "NON LAB ACCESSION AREA", "nonLabAccessionArea", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "RESPONSIBLE OFFICIAL", "responsibleOfficial", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INHIBIT AREA LABEL PRINTING", "inhibitAreaLabelPrinting", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "LAB DIVISION", "labDivision", "SET_OF_CODES", "0", "19", "", List.of("AP:ANATOMIC PATHOLOGY", "CP:CLINICAL PATHOLOGY"), true));
    list.add(new FileManDD.FieldSpec(".4", "NUMERIC IDENTIFIER", "numericIdentifier", "STRING", ".4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "Lock for load/work list build", "lockForLoadWorkListBuild", "SET_OF_CODES", ".7", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".8", "LAB OOS LOCATION", "labOosLocation", "POINTER", ".8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "USER ACCESS AUTHORIZATION", "userAccessAuthorization", "POINTER", "0", "14", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENTATION CONTROLS", "instrumentationControls", "MULTIPLE", ".5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE", "date", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPECIMEN HANDLING CODES", "specimenHandlingCodes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BAR CODE PRINT", "barCodePrint", "SET_OF_CODES", "0", "15", "", List.of("0:NONE", "1:YES", "2:CODE39", "3:CODE39 WITH CHECK DIGIT", "4:CODE128"), false));
    list.add(new FileManDD.FieldSpec("5.1", "BAR CODE PAD", "barCodePad", "NUMBER", ".4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "ALTERNATE LABEL ENTRY", "alternateLabelEntry", "STRING", ".4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "ALTERNATE LABEL ROUTINE", "alternateLabelRoutine", "STRING", ".4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "Reserved", "reserved", "SET_OF_CODES", "0", "18", "", List.of("1:2X5 UNEVEN", "2:ORDER # FIRST", "3:MEDLAB", "4:SITE FILE", "5:SITE DEVELOPED VAF 10-1392"), false));
    list.add(new FileManDD.FieldSpec("9", "WORK AREA", "workArea", "SET_OF_CODES", "0", "17", "", List.of("WORK AREA:WORK AREA"), false));
    list.add(new FileManDD.FieldSpec("10", "WORKLOAD ON", "workloadOn", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "COLLECT STD/QC/REPEATS", "collectStdQcRepeats", "SET_OF_CODES", "0", "20", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "EXTERNAL SERVICE AREA", "externalServiceArea", "SET_OF_CODES", "0", "22", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_68_0(list);
    return new FileManDD.FileSchema("68", "ACCESSION", "^LRO(68,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(61) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String snomedCode,
      String sexSpecific,
      String weigh,
      String abbreviation,
      String collectionSample,
      String icdoCode,
      String hl7Code,
      String lediHl7,
      String timeAspect,
      String snomedCtId,
      String sctCodeStatus,
      String sctTopConcept,
      String negativeBacteriologyComment,
      String inactiveDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "61",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("64.91", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (snomedCode != null && !snomedCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, snomedCode);
      if (sexSpecific != null && !sexSpecific.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, sexSpecific);
      if (weigh != null && !weigh.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, weigh);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, abbreviation);
      if (collectionSample != null && !collectionSample.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, collectionSample);
      if (icdoCode != null && !icdoCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, icdoCode);
      if (hl7Code != null && !hl7Code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, hl7Code);
      if (lediHl7 != null && !lediHl7.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, lediHl7);
      if (timeAspect != null && !timeAspect.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, timeAspect);
      if (snomedCtId != null && !snomedCtId.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(1, snomedCtId);
      if (sctCodeStatus != null && !sctCodeStatus.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(2, sctCodeStatus);
      if (sctTopConcept != null && !sctTopConcept.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(3, sctTopConcept);
      if (negativeBacteriologyComment != null && !negativeBacteriologyComment.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, negativeBacteriologyComment);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("64.91", k -> new LinkedHashMap<>()).put(3, inactiveDate);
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
      return new State(id, "LA7", 480, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("la7-480-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("la7-480-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("la7-480-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public LA7480Entity(EventSourcedEntityContext context) {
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

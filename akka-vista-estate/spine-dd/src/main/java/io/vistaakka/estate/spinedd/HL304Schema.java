package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: HL | Name: HEALTH LEVEL SEVEN | ^DIC(9.4) IEN: 304 | Tier: retire
 *   Owned FileMan Files: 40 (40 with live ^DD schemas, 559 total ^DD fields)
 */
public final class HL304Schema {
  private HL304Schema() {}

  public static final String PRIMARY_FILE_NUM = "776.4";
  public static final int DD_FILES_TYPED = 40;
  public static final int DD_FIELDS_TYPED = 559;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("101", buildSchema_101());
    map.put("770", buildSchema_770());
    map.put("771", buildSchema_771());
    map.put("771.1", buildSchema_771_1());
    map.put("771.2", buildSchema_771_2());
    map.put("771.3", buildSchema_771_3());
    map.put("771.4", buildSchema_771_4());
    map.put("771.5", buildSchema_771_5());
    map.put("771.6", buildSchema_771_6());
    map.put("771.7", buildSchema_771_7());
    map.put("771.8", buildSchema_771_8());
    map.put("771.9", buildSchema_771_9());
    map.put("772", buildSchema_772());
    map.put("773", buildSchema_773());
    map.put("774", buildSchema_774());
    map.put("776", buildSchema_776());
    map.put("776.1", buildSchema_776_1());
    map.put("776.2", buildSchema_776_2());
    map.put("776.3", buildSchema_776_3());
    map.put("776.4", buildSchema_776_4());
    map.put("776.5", buildSchema_776_5());
    map.put("776.999", buildSchema_776_999());
    map.put("777", buildSchema_777());
    map.put("778", buildSchema_778());
    map.put("779.001", buildSchema_779_001());
    map.put("779.002", buildSchema_779_002());
    map.put("779.003", buildSchema_779_003());
    map.put("779.004", buildSchema_779_004());
    map.put("779.005", buildSchema_779_005());
    map.put("779.1", buildSchema_779_1());
    map.put("779.11", buildSchema_779_11());
    map.put("779.2", buildSchema_779_2());
    map.put("779.3", buildSchema_779_3());
    map.put("779.4", buildSchema_779_4());
    map.put("779.5", buildSchema_779_5());
    map.put("779.9", buildSchema_779_9());
    map.put("869.1", buildSchema_869_1());
    map.put("869.2", buildSchema_869_2());
    map.put("869.3", buildSchema_869_3());
    map.put("870", buildSchema_870());
    return Map.copyOf(map);
  }

  private static void addFields_101_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM TEXT", "itemText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRINT NAME", "printName", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISABLE", "disable", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCK", "lock", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.9", "PROHIBITED TIMES", "prohibitedTimes", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("A:action", "M:menu", "O:protocol", "Q:protocol menu", "L:limited protocol", "X:extended action", "D:dialog", "T:term", "E:event driver", "S:subscriber"), true));
    list.add(new FileManDD.FieldSpec("5", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "FILE LINK", "fileLink", "POINTER", "5", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COST", "cost", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEM", "item", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PACKAGE", "packageVal", "POINTER", "0", "12", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "EXIT ACTION", "exitAction", "STRING", "15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REQUIRED VARIABLES", "requiredVariables", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "SCREEN", "screen", "STRING", "24", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HEADER", "header", "STRING", "26", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MENU HELP", "menuHelp", "STRING", "27", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MENU PROMPT", "menuPrompt", "STRING", "28", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "MENU DEFAULT", "menuDefault", "STRING", "29", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DIC {DIC}", "dicDic", "STRING", "30", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "COLUMN WIDTH", "columnWidth", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "MNEMONIC WIDTH", "mnemonicWidth", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PATH SWITCH", "pathSwitch", "SET_OF_CODES", "4", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "IDENTIFIER", "identifier", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "*ORDER PRINT ACTION", "orderPrintAction", "STRING", "100", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "*ORDER CANCEL ACTION", "orderCancelAction", "STRING", "100.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "*ORDER PURGE ACTION", "orderPurgeAction", "STRING", "100.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.3", "ACCESS", "access", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "REQUIRES SIGNATURE", "requiresSignature", "SET_OF_CODES", "101.01", "1", "", List.of("0:PHYSICIAN SIGNATURE", "1:NO SIGNATURE REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("101.041", "DOMAIN (DATA TYPE)", "domainDataType", "SET_OF_CODES", "101.04", "1", "", List.of("D:date/time", "F:free text", "L:list or range", "N:numeric", "S:set of codes", "Y:yes/no", "P:pointer", "M:menu", "W:word processing"), false));
    list.add(new FileManDD.FieldSpec("101.042", "DEFAULT PROMPT", "defaultPrompt", "STRING", "101.04", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.043", "DEFAULT ANSWER", "defaultAnswer", "STRING", "101.04", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.0431", "DEFAULT WORD PROCESSING ANSWER", "defaultWordProcessingAnswer", "WORD_PROCESSING", "101.0431", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.044", "DEFAULT HELP", "defaultHelp", "STRING", "101.04", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.045", "DOMAIN PARAMETER", "domainParameter", "STRING", "101.04", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.05", "METHOD", "method", "MULTIPLE", "101.05", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.07", "SET MEMBERSHIP", "setMembership", "MULTIPLE", "101.07", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.1", "SENDING APPLICATION", "sendingApplication", "POINTER", "770", "1", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.11", "RESPONSE MESSAGE TYPE", "responseMessageType", "POINTER", "770", "11", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.14", "BATCH/FILE MESSAGE COMMIT ACK", "batchFileMessageCommitAck", "SET_OF_CODES", "770", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("770.2", "RECEIVING APPLICATION", "receivingApplication", "POINTER", "770", "2", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.3", "TRANSACTION MESSAGE TYPE", "transactionMessageType", "POINTER", "770", "3", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.4", "EVENT TYPE", "eventType", "POINTER", "770", "4", "779.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.5", "MESSAGE STRUCTURE", "messageStructure", "POINTER", "770", "5", "779.005", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.6", "PROCESSING ID", "processingId", "SET_OF_CODES", "770", "6", "", List.of("D:debug"), false));
    list.add(new FileManDD.FieldSpec("770.7", "LOGICAL LINK", "logicalLink", "POINTER", "770", "7", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.8", "ACCEPT ACK CODE", "acceptAckCode", "POINTER", "770", "8", "779.003", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.9", "APPLICATION ACK TYPE", "applicationAckType", "POINTER", "770", "9", "779.003", List.of(), false));
    list.add(new FileManDD.FieldSpec("770.95", "VERSION ID", "versionId", "POINTER", "770", "10", "771.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("771", "PROCESSING ROUTINE", "processingRoutine", "STRING", "771", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("772", "RESPONSE PROCESSING ROUTINE", "responseProcessingRoutine", "STRING", "772", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("773.1", "SENDING FACILITY REQUIRED?", "sendingFacilityRequired", "SET_OF_CODES", "773", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.2", "RECEIVING FACILITY REQUIRED?", "receivingFacilityRequired", "SET_OF_CODES", "773", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.3", "SECURITY REQUIRED?", "securityRequired", "SET_OF_CODES", "773", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.4", "DATE/TIME OF MESSAGE REQUIRED?", "dateTimeOfMessageRequired", "SET_OF_CODES", "773", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("773.5", "ACK MODE SET IN SUBSCRIBER", "ackModeSetInSubscriber", "SET_OF_CODES", "773", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("774", "ROUTING LOGIC", "routingLogic", "STRING", "774", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("775", "SUBSCRIBERS", "subscribers", "MULTIPLE", "775", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_101() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(62);
    addFields_101_0(list);
    return new FileManDD.FileSchema("101", "PROTOCOL", "^ORD(101,", List.copyOf(list));
  }

  private static void addFields_770_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DHCP STATION NUMBER", "dhcpStationNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "NON-DHCP FACILITY NAME", "nonDhcpFacilityName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAXIMUM BLOCK SIZE", "maximumBlockSize", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "NUMBER OF RETRIES", "numberOfRetries", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HL7 DEVICE", "hl7Device", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HL7 VERSION NUMBER", "hl7VersionNumber", "POINTER", "0", "7", "771.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DHCP APPLICATION", "dhcpApplication", "POINTER", "0", "8", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "LOWER LEVEL PROTOCOL TIMEOUT", "lowerLevelProtocolTimeout", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MAIL GROUP", "mailGroup", "POINTER", "0", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSMISSION TIME", "transmissionTime", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RELATED FILE 771 ENTRY", "relatedFile771Entry", "POINTER", "0", "12", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "LAST TRANSMISSION DATE/TIME", "lastTransmissionDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "HL7 PROCESSING ID", "hl7ProcessingId", "SET_OF_CODES", "0", "14", "", List.of("D:DEBUG", "P:PRODUCTION"), false));
    list.add(new FileManDD.FieldSpec("50", "START/STOP TRANSMISSION LOG", "startStopTransmissionLog", "SET_OF_CODES", "LOG", "1", "", List.of("1:START LOG", "0:STOP LOG"), false));
    list.add(new FileManDD.FieldSpec("100", "PURPOSE", "purpose", "WORD_PROCESSING", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_770() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_770_0(list);
    return new FileManDD.FileSchema("770", "HL7 NON-DHCP APPLICATION PARAMETER", "^HL(770,", List.copyOf(list));
  }

  private static void addFields_771_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE/INACTIVE", "activeInactive", "SET_OF_CODES", "0", "2", "", List.of("a:ACTIVE", "i:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY NAME", "facilityName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAIL GROUP", "mailGroup", "POINTER", "0", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "*HL7 SEGMENT", "hl7Segment", "MULTIPLE", "SEG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "*HL7 MESSAGE", "hl7Message", "MULTIPLE", "MSG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COUNTRY CODE", "countryCode", "POINTER", "0", "7", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "HL7 FIELD SEPARATOR", "hl7FieldSeparator", "STRING", "FS", "E1,2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "HL7 ENCODING CHARACTERS", "hl7EncodingCharacters", "STRING", "EC", "E1,4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_771_0(list);
    return new FileManDD.FileSchema("771", "HL7 APPLICATION PARAMETER", "^HL(771,", List.copyOf(list));
  }

  private static void addFields_771_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEGMENT", "segment", "POINTER", "0", "2", "771.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DHCP FILE", "dhcpFile", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SEQUENCE", "sequence", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "MAXIMUM LENGTH", "maximumLength", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DATA TYPE", "dataType", "POINTER", "0", "7", "771.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "REQUIRED?", "required", "SET_OF_CODES", "0", "8", "", List.of("1:REQUIRED", "0:NOT REQUIRED"), true));
    list.add(new FileManDD.FieldSpec("9", "REPETITION", "repetition", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TABLE NUMBER", "tableNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ITEM NUMBER", "itemNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PARENT", "parent", "POINTER", "0", "12", "771.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "APPLICATION", "application", "MULTIPLE", "APPL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "VERSION", "version", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "SAMPLE DHCP VALUE", "sampleDhcpValue", "STRING", "101", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "SAMPLE HL7 VALUE", "sampleHl7Value", "STRING", "102", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_771_1_0(list);
    return new FileManDD.FileSchema("771.1", "HL7 FIELD", "^HL(771.1,", List.copyOf(list));
  }

  private static void addFields_771_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATED NAME", "abbreviatedName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "MULTIPLE", "V", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_771_2_0(list);
    return new FileManDD.FileSchema("771.2", "HL7 MESSAGE TYPE", "^HL(771.2,", List.copyOf(list));
  }

  private static void addFields_771_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATED NAME", "abbreviatedName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROCESSING ROUTINE", "processingRoutine", "STRING", "R", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_771_3_0(list);
    return new FileManDD.FileSchema("771.3", "HL7 SEGMENT TYPE", "^HL(771.3,", List.copyOf(list));
  }

  private static void addFields_771_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSFORM - DHCP TO STANDARD", "transformDhcpToStandard", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSFORM - STANDARD TO DHCP", "transformStandardToDhcp", "STRING", "2", "E1,245", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_771_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_771_4_0(list);
    return new FileManDD.FileSchema("771.4", "HL7 DATA TYPE", "^HL(771.4,", List.copyOf(list));
  }

  private static void addFields_771_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VERSION", "version", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STANDARD", "standard", "POINTER", "0", "2", "771.8", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_771_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_771_5_0(list);
    return new FileManDD.FileSchema("771.5", "HL7 VERSION", "^HL(771.5,", List.copyOf(list));
  }

  private static void addFields_771_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_771_6_0(list);
    return new FileManDD.FileSchema("771.6", "HL7 MESSAGE STATUS", "^HL(771.6,", List.copyOf(list));
  }

  private static void addFields_771_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "SHORT TEXT", "shortText", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_771_7_0(list);
    return new FileManDD.FileSchema("771.7", "HL7 ERROR MESSAGE", "^HL(771.7,", List.copyOf(list));
  }

  private static void addFields_771_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_771_8_0(list);
    return new FileManDD.FileSchema("771.8", "HL7 STANDARD", "^HL(771.8,", List.copyOf(list));
  }

  private static void addFields_771_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "HL7 STANDARD", "hl7Standard", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "USING APPLICATION", "usingApplication", "MULTIPLE", "51", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_771_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_771_9_0(list);
    return new FileManDD.FileSchema("771.9", "HL7 DEGREE", "^HL(771.9,", List.copyOf(list));
  }

  private static void addFields_772_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVER APPLICATION", "serverApplication", "POINTER", "0", "2", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.02", "FAST PURGE DT/TM", "fastPurgeDtTm", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CLIENT APPLICATION", "clientApplication", "POINTER", "0", "3", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSMISSION TYPE", "transmissionType", "SET_OF_CODES", "0", "4", "", List.of("I:INCOMING", "O:OUTGOING"), true));
    list.add(new FileManDD.FieldSpec("5", "RELATED MAILMAN MESSAGE", "relatedMailmanMessage", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE ID", "messageId", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ACKNOWLEDGMENT TO", "acknowledgmentTo", "POINTER", "0", "7", "772", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PARENT MESSAGE", "parentMessage", "POINTER", "0", "8", "772", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRIORITY", "priority", "SET_OF_CODES", "0", "9", "", List.of("I:IMMEDIATE", "D:DEFERRED"), true));
    list.add(new FileManDD.FieldSpec("10", "RELATED EVENT PROTOCOL", "relatedEventProtocol", "POINTER", "0", "10", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LOGICAL LINK", "logicalLink", "POINTER", "0", "11", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SECURITY", "security", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CONTINUATION POINTER", "continuationPointer", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MESSAGE TYPE", "messageType", "SET_OF_CODES", "0", "14", "", List.of("M:SINGLE MESSAGE", "B:BATCH OF MESSAGES", "F:FILE OF BATCHES"), true));
    list.add(new FileManDD.FieldSpec("15", "DON'T PURGE", "donTPurge", "SET_OF_CODES", "2", "1", "", List.of("1:DON'T PURGE", "0:TO PURGE"), false));
    list.add(new FileManDD.FieldSpec("16", "NAMESPACE", "namespace", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATUS", "status", "POINTER", "P", "1", "771.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "DATE/TIME PROCESSED", "dateTimeProcessed", "DATE_FM", "P", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ERROR MESSAGE", "errorMessage", "STRING", "P", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ERROR TYPE", "errorType", "POINTER", "P", "4", "771.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ACK TIMEOUT", "ackTimeout", "NUMBER", "P", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "NO. OF CHARACTERS IN MESSAGE", "noOfCharactersInMessage", "NUMBER", "S", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NO. OF EVENTS IN MESSAGE", "noOfEventsInMessage", "NUMBER", "S", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "TRANSMISSION TIME", "transmissionTime", "NUMBER", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "MESSAGE TEXT", "messageText", "WORD_PROCESSING", "IN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_772() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_772_0(list);
    return new FileManDD.FileSchema("772", "HL7 MESSAGE TEXT", "^HL(772,", List.copyOf(list));
  }

  private static void addFields_773_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ENTERED", "dateTimeEntered", "POINTER", "0", "1", "772", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE ID", "messageId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "FAST PURGE DT/TM", "fastPurgeDtTm", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSMISSION TYPE", "transmissionType", "SET_OF_CODES", "0", "3", "", List.of("I:INCOMING", "O:OUTGOING"), true));
    list.add(new FileManDD.FieldSpec("4", "PRIORITY", "priority", "SET_OF_CODES", "0", "4", "", List.of("I:IMMEDIATE", "D:DEFERRED"), false));
    list.add(new FileManDD.FieldSpec("5", "HEADER TYPE", "headerType", "SET_OF_CODES", "0", "5", "", List.of("M:SINGLE MESSAGE", "B:BATCH OF MESSAGES", "F:FILE OF BATCHES"), false));
    list.add(new FileManDD.FieldSpec("6", "INITIAL MESSAGE", "initialMessage", "POINTER", "0", "6", "773", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LOGICAL LINK", "logicalLink", "POINTER", "0", "7", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUBSCRIBER PROTOCOL", "subscriberProtocol", "POINTER", "0", "8", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SECURITY", "security", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DON'T PURGE", "donTPurge", "SET_OF_CODES", "2", "1", "", List.of("1:DON'T PURGE", "0:TO PURGE"), false));
    list.add(new FileManDD.FieldSpec("11", "CONTINUATION POINTER", "continuationPointer", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACKNOWLEDGEMENT TO", "acknowledgementTo", "POINTER", "0", "10", "773", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SENDING APPLICATION", "sendingApplication", "POINTER", "0", "11", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RECEIVING APPLICATION", "receivingApplication", "POINTER", "0", "12", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "MESSAGE TYPE", "messageType", "POINTER", "0", "13", "771.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "EVENT TYPE", "eventType", "POINTER", "0", "14", "779.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LOGICAL LINK - IN QUEUE", "logicalLinkInQueue", "POINTER", "0", "17", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATUS", "status", "POINTER", "P", "1", "771.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "STATUS UPDATE DATE/TIME", "statusUpdateDateTime", "DATE_FM", "P", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ERROR MESSAGE", "errorMessage", "STRING", "P", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ERROR TYPE", "errorType", "POINTER", "P", "4", "771.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "TRANSMISSION ATTEMPTS", "transmissionAttempts", "NUMBER", "P", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "OPEN ATTEMPTS", "openAttempts", "NUMBER", "P", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ACK TIMEOUT", "ackTimeout", "NUMBER", "P", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "MESSAGE SIZE", "messageSize", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.01", "HLP-SUBSCRIBER PROTOCOL", "hlpSubscriberProtocol", "STRING", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.02", "HLP-SENDING APPLICATION", "hlpSendingApplication", "STRING", "90", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.03", "HLP-SENDING FACILITY", "hlpSendingFacility", "STRING", "90", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.04", "HLP-RECEIVING APPLICATION", "hlpReceivingApplication", "STRING", "90", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.05", "HLP-RECEIVING FACILITY", "hlpReceivingFacility", "STRING", "90", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.06", "HLP-SUBROUTINE", "hlpSubroutine", "STRING", "90", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.07", "HLP-ROUTINE", "hlpRoutine", "STRING", "90", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.08", "HLP-DEBUG", "hlpDebug", "STRING", "90", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.01", "ORIGINAL SND APP", "originalSndApp", "STRING", "91", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.02", "ORIGINAL SND APP-SOURCE", "originalSndAppSource", "SET_OF_CODES", "91", "2", "", List.of("A:ARRAY", "M:M CODE"), false));
    list.add(new FileManDD.FieldSpec("91.03", "ORIGINAL SND FAC", "originalSndFac", "STRING", "91", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.04", "ORIGINAL SND FAC-SOURCE", "originalSndFacSource", "SET_OF_CODES", "91", "4", "", List.of("A:ARRAY", "M:M CODE"), false));
    list.add(new FileManDD.FieldSpec("91.05", "ORIGINAL REC APP", "originalRecApp", "STRING", "91", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.06", "ORIGINAL REC APP-SOURCE", "originalRecAppSource", "SET_OF_CODES", "91", "6", "", List.of("A:ARRAY", "M:M CODE"), false));
    list.add(new FileManDD.FieldSpec("91.07", "ORIGINAL REC FAC", "originalRecFac", "STRING", "91", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.08", "ORIGINAL REC FAC-SOURCE", "originalRecFacSource", "SET_OF_CODES", "91", "8", "", List.of("A:ARRAY", "M:M CODE"), false));
    list.add(new FileManDD.FieldSpec("100", "LAST DATE/TIME UPDATED", "lastDateTimeUpdated", "DATE_FM", "S", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "TIME START TO SEND", "timeStartToSend", "DATE_FM", "S", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TIME SENT", "timeSent", "DATE_FM", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "TIME OF COMMIT/APP ACK", "timeOfCommitAppAck", "DATE_FM", "S", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "TIME OF APPLICATION ACK", "timeOfApplicationAck", "DATE_FM", "S", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "TIME START PROCESSING", "timeStartProcessing", "DATE_FM", "S", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "TIME PROCESSED", "timeProcessed", "DATE_FM", "S", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "MSH", "msh", "WORD_PROCESSING", "MSH", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_773() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(51);
    addFields_773_0(list);
    return new FileManDD.FileSchema("773", "HL7 MESSAGE ADMINISTRATION", "^HLMA(", List.copyOf(list));
  }

  private static void addFields_774_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE", "packageVal", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESTINATION", "destination", "MULTIPLE", "TO", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_774() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_774_0(list);
    return new FileManDD.FileSchema("774", "SUBSCRIPTION CONTROL", "^HLS(774,", List.copyOf(list));
  }

  private static void addFields_776_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START TIME", "startTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COMPLETION TIME", "completionTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MONITOR-PTR", "monitorPtr", "POINTER", "0", "3", "776.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS-RUNTIME", "statusRuntime", "SET_OF_CODES", "0", "4", "", List.of("E:ERROR", "F:FINISHED", "Q:QUEUED", "R:RUNNING"), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS-APPLICATION", "statusApplication", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIMESTAMP", "timestamp", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MAILMAN PTR", "mailmanPtr", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TASK NUMBER", "taskNumber", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MASTER JOB PTR", "masterJobPtr", "POINTER", "0", "9", "776.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUEUE TIME", "queueTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "RUN DIARY", "runDiary", "WORD_PROCESSING", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MESSAGE TEXT", "messageText", "WORD_PROCESSING", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "VARIABLE VALUE", "variableValue", "MULTIPLE", "52", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_776_0(list);
    return new FileManDD.FileSchema("776", "HL7 MONITOR JOB", "^HLEV(776,", List.copyOf(list));
  }

  private static void addFields_776_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("3", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REQUEUE MIN-MONITOR", "requeueMinMonitor", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REMOTE REQUESTABLE", "remoteRequestable", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "M STARTUP", "mStartup", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "M START CHECK", "mStartCheck", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "TECHNICAL DESCRIPTION", "technicalDescription", "WORD_PROCESSING", "41", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "EVENT DESCRIPTION", "eventDescription", "WORD_PROCESSING", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MAIL GROUPS", "mailGroups", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECIPIENTS", "recipients", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "REMOTES", "remotes", "MULTIPLE", "62", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_776_1_0(list);
    return new FileManDD.FileSchema("776.1", "HL7 MONITOR", "^HLEV(776.1,", List.copyOf(list));
  }

  private static void addFields_776_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CREATION TIME", "creationTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COMPLETION TIME", "completionTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIMESTAMP", "timestamp", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("E:ERRORED", "F:FINISHED", "Q:QUEUED", "R:RUNNING", "P:PARAMETER STOP", "S:STOP REQUESTED", "A:ABORTED-NOT RUN"), false));
    list.add(new FileManDD.FieldSpec("5", "TASK NUMBER", "taskNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUEUE TIME", "queueTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QUEUE PERSON", "queuePerson", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "START TIME", "startTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "RUN DIARY", "runDiary", "WORD_PROCESSING", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "EVENTS CHECKED", "eventsChecked", "MULTIPLE", "51", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_776_2_0(list);
    return new FileManDD.FileSchema("776.2", "HL7 MONITOR MASTER JOB", "^HLEV(776.2,", List.copyOf(list));
  }

  private static void addFields_776_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE", "packageVal", "POINTER", "0", "2", "9.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CATEGORY", "category", "SET_OF_CODES", "0", "3", "", List.of("1:HL7 SYSTEM MESSAGE ERROR", "2:APPLICATION MESSAGE ERROR", "3:OPERATIONAL ERROR", "4:EVENT MONITOR NOTIFICATION"), true));
    list.add(new FileManDD.FieldSpec(".04", "URGENT", "urgent", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES", "2:URGENT IF ACTION FAILS"), false));
    list.add(new FileManDD.FieldSpec(".05", "CONGLOMERATE", "conglomerate", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "HOURS COVERED", "hoursCovered", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REVIEW", "review", "SET_OF_CODES", "0", "7", "", List.of("0:NOT REQUIRED", "1:REQUIRED", "2:ONLY IF ACTION FAILS"), false));
    list.add(new FileManDD.FieldSpec(".08", "PACKAGE NAME", "packageName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DAYS TILL PURGE", "daysTillPurge", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "ACTION", "action", "STRING", "1", "E1,20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVER LOCATIONS", "serverLocations", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "BRIEF DESCRIPTION", "briefDescription", "STRING", "4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_776_3_0(list);
    return new FileManDD.FileSchema("776.3", "HL7 MONITOR EVENT TYPE", "^HLEV(776.3,", List.copyOf(list));
  }

  private static void addFields_776_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DT/TM", "dtTm", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "POINTER", "0", "2", "776.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SITE", "site", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ID", "id", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACTION STATUS", "actionStatus", "SET_OF_CODES", "0", "5", "", List.of("0:ACTION NOT REQUIRED", "1:NOT YET INITIATED", "2:IN PROGRESS", "3:SUCCESS", "4:FAILURE"), true));
    list.add(new FileManDD.FieldSpec(".06", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "6", "", List.of("0:NOT REQUIRED", "1:REQUIRED", "2:IF ACTION FAILS", "3:PENDING", "4:COMPLETED"), true));
    list.add(new FileManDD.FieldSpec(".07", "DT/TM REVIEWED", "dtTmReviewed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "REVIEWER", "reviewer", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DT/TM ACTION", "dtTmAction", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HL7 ID", "hl7Id", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "COUNT", "count", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "URGENT", "urgent", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES", "2:URGENT IF ACTION FAILS"), false));
    list.add(new FileManDD.FieldSpec(".13", "MESSAGE TYPE", "messageType", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "HL7 EVENT TYPE", "hl7EventType", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "LINK", "link", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "SENDING APPLICATION", "sendingApplication", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "CREATE DT/TM", "createDtTm", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NOTES", "notes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAIL", "mail", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION DATA", "applicationData", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_776_4_0(list);
    return new FileManDD.FileSchema("776.4", "HL7 MONITOR EVENT", "^HLEV(776.4,", List.copyOf(list));
  }

  private static void addFields_776_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROFILE NAME", "profileName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT?", "defaultVal", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "ALL SITES?", "allSites", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "ALL EVENT TYPES?", "allEventTypes", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ALL SENDING APPLICATIONS?", "allSendingApplications", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "ALL REVIEW STATUSES?", "allReviewStatuses", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "TIME PERIOD", "timePeriod", "SET_OF_CODES", "0", "8", "", List.of("1:PRIOR HOUR", "2:PRIOR 2 HOURS", "3:PRIOR 6 HOURS", "4:TODAY", "5:LAST 24 HOURS", "6:TODAY AND YESTERDAY", "7:LAST 48 HOURS", "8:LAST 72 HOURS", "9:LAST 7 DAYS", "0:ALL"), false));
    list.add(new FileManDD.FieldSpec(".09", "ONLY URGENT?", "onlyUrgent", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "SITES", "sites", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EVENT TYPES", "eventTypes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SENDING APPLICATIONS?", "sendingApplications", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REVEIW STATUS CODES", "reveiwStatusCodes", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_776_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_776_5_0(list);
    return new FileManDD.FileSchema("776.5", "HL7 MONITOR EVENTS PROFILE", "^HLEV(776.5,", List.copyOf(list));
  }

  private static void addFields_776_999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS-MASTER", "statusMaster", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("3", "REQUEUE MIN-MASTER JOB", "requeueMinMasterJob", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PURGE HOURS", "purgeHours", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS-EVENT", "statusEvent", "SET_OF_CODES", "0", "6", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_776_999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_776_999_0(list);
    return new FileManDD.FileSchema("776.999", "HL7 MONITOR PARAMETERS", "^HLEV(776.999,", List.copyOf(list));
  }

  private static void addFields_777_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BATCH", "batch", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE TYPE", "messageType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EVENT", "event", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "HL7 VERSION", "hl7Version", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "HL7 ENCODING CHARACTERS", "hl7EncodingCharacters", "STRING", "0", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEGMENTS (NOT BATCHED)", "segmentsNotBatched", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BATCHED MESSAGES", "batchedMessages", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BTS", "bts", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_777() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_777_0(list);
    return new FileManDD.FileSchema("777", "HLO MESSAGE BODY", "^HLA(", List.copyOf(list));
  }

  private static void addFields_778_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE BODY", "messageBody", "POINTER", "0", "2", "777", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "APPLICATION ACKNOWLEDGMENT TO", "applicationAcknowledgmentTo", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DIRECTION", "direction", "SET_OF_CODES", "0", "4", "", List.of("I:INCOMING", "O:OUTGOING"), true));
    list.add(new FileManDD.FieldSpec(".05", "LINK", "link", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "QUEUE", "queue", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "APPLICATION ACKNOWLEDGMENT BY", "applicationAcknowledgmentBy", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "REMOTE PORT", "remotePort", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SCHEDULED PURGE DATE/TIME", "scheduledPurgeDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "APPLICATION ACK RSPNS TAG", "applicationAckRspnsTag", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "APPLICATION ACK RSPNS RTN", "applicationAckRspnsRtn", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ACCEPT ACK RSPNS TAG", "acceptAckRspnsTag", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "ACCEPT ACK RESPNS RTN", "acceptAckRespnsRtn", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TRANSMISSION FAILURE RSPNS TAG", "transmissionFailureRspnsTag", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "TRANSMISSION FAILURE RSPNS RTN", "transmissionFailureRspnsRtn", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ACCEPT ACK'D", "acceptAckD", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "APPLICATION ACK'D", "applicationAckD", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "APPLICATION HANDOFF", "applicationHandoff", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "COMPLETION STATUS", "completionStatus", "SET_OF_CODES", "0", "20", "", List.of("SU:SUCCESSFUL", "TF:(obsolete) transmission failure", "SE:(obsolete) system error", "AE:(obsolete) application error", "ER:ERROR"), false));
    list.add(new FileManDD.FieldSpec(".21", "ERROR TEXT", "errorText", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "APP-SPECIFIED RETENTION", "appSpecifiedRetention", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "HDR SEGMENT,COMPONENTS 1-6", "hdrSegmentComponents16", "STRING", "1", "E1,250", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HDR SEGMENT,COMPONENTS 7-END", "hdrSegmentComponents7End", "STRING", "2", "E1,250", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MSH SEGMENTS FOR BATCH", "mshSegmentsForBatch", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "DATE/TIME OF ACCEPT ACK", "dateTimeOfAcceptAck", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ACCEPT ACK MESSAGE ID", "acceptAckMessageId", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "ACCEPT ACK MSA SEGMENT", "acceptAckMsaSegment", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANMISSION ATTEMPTS", "tranmissionAttempts", "NUMBER", "TRIES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "SEQUENCE QUEUE", "sequenceQueue", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "MOVED TO OUT QUEUE", "movedToOutQueue", "SET_OF_CODES", "5", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.03", "SEQUENCING EXCEPTION RAISED", "sequencingExceptionRaised", "SET_OF_CODES", "5", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_778() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_778_0(list);
    return new FileManDD.FileSchema("778", "HLO MESSAGES", "^HLB(", List.copyOf(list));
  }

  private static void addFields_779_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "VERSION", "version", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_779_001_0(list);
    return new FileManDD.FileSchema("779.001", "HL7 EVENT TYPE CODE", "^HL(779.001,", List.copyOf(list));
  }

  private static void addFields_779_002_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "VERSION", "version", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_002() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_779_002_0(list);
    return new FileManDD.FileSchema("779.002", "HL7 ACKNOWLEDGEMENT CODE", "^HL(779.002,", List.copyOf(list));
  }

  private static void addFields_779_003_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "VERSION", "version", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_003() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_779_003_0(list);
    return new FileManDD.FileSchema("779.003", "HL7 ACCEPT/APPLICATION ACK CONDITION", "^HL(779.003,", List.copyOf(list));
  }

  private static void addFields_779_004_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "NUMERIC CODE", "numericCode", "STRING", "SDS", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "FIPS CODE", "fipsCode", "STRING", "SDS", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.3", "POSTAL NAME", "postalName", "STRING", "SDS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "VERSION", "version", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_004() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_779_004_0(list);
    return new FileManDD.FileSchema("779.004", "COUNTRY CODE", "^HL(779.004,", List.copyOf(list));
  }

  private static void addFields_779_005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VERSION", "version", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_779_005_0(list);
    return new FileManDD.FileSchema("779.005", "HL7 MESSAGE STRUCTURE CODE", "^HL(779.005,", List.copyOf(list));
  }

  private static void addFields_779_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRODUCTION ID", "productionId", "SET_OF_CODES", "0", "3", "", List.of("P:production", "T:training"), true));
    list.add(new FileManDD.FieldSpec(".04", "MAXIMUM STRING LENGTH", "maximumStringLength", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BUFFER SIZE FOR HL7 (BYTES)", "bufferSizeForHl7Bytes", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BUFFER SIZE FOR USER (BYTES)", "bufferSizeForUserBytes", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NORMAL MSG RETENTION (DAYS)", "normalMsgRetentionDays", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BAD MESSAGE RETENTION (DAYS)", "badMessageRetentionDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HLO ON/OFF SWITCH", "hloOnOffSwitch", "SET_OF_CODES", "0", "9", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec(".1", "HLO STANDARD LISTENER", "hloStandardListener", "POINTER", "0", "10", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "HLO RECOUNT ON/OFF FLAG", "hloRecountOnOffFlag", "SET_OF_CODES", "0", "11", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec(".12", "UNSENT MSG RETENTION (DAYS)", "unsentMsgRetentionDays", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BOX-VOLUME PAIR", "boxVolumePair", "POINTER", "0", "13", "14.7", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_779_1_0(list);
    return new FileManDD.FileSchema("779.1", "HLO SYSTEM PARAMETERS", "^HLD(779.1,", List.copyOf(list));
  }

  private static void addFields_779_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCREEN NAME", "screenName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CREATOR", "creator", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF SCREEN", "typeOfScreen", "SET_OF_CODES", "0", "5", "", List.of("0:EXCLUDE", "1:INCLUDE"), true));
    list.add(new FileManDD.FieldSpec("5", "ERRORS", "errors", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_779_11_0(list);
    return new FileManDD.FileSchema("779.11", "HLO ERROR SCREENS", "^HLD(779.11,", List.copyOf(list));
  }

  private static void addFields_779_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION NAME", "applicationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RESPONSE LINK (OPTIONAL)", "responseLinkOptional", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT PRIVATE IN-QUEUE", "defaultPrivateInQueue", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BATCH ACTION TAG", "batchActionTag", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BATCH ACTION ROUTINE", "batchActionRoutine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT ACTION TAG", "defaultActionTag", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEFAULT ACTION ROUTINE", "defaultActionRoutine", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BATCH PRIVATE IN-QUEUE", "batchPrivateInQueue", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "APPLICATION SPECIFIC LISTENER", "applicationSpecificListener", "POINTER", "0", "9", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SEQUENCE EXCEPTION TAG", "sequenceExceptionTag", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SEQUENCE EXCEPTION ROUTINE", "sequenceExceptionRoutine", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SEQUENCING TIMEOUT", "sequencingTimeout", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "MINIMUM RETENTION TIME", "minimumRetentionTime", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE TYPE ACTIONS", "messageTypeActions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Package File Link", "packageFileLink", "POINTER", "2", "1", "9.4", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_779_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_779_2_0(list);
    return new FileManDD.FileSchema("779.2", "HLO APPLICATION REGISTRY", "^HLD(779.2,", List.copyOf(list));
  }

  private static void addFields_779_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCESS NAME", "processName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "MINIMUM ACTIVE PROCESSES", "minimumActiveProcesses", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MAXIMUM ACTIVE PROCESSES", "maximumActiveProcesses", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SCHEDULING FREQUENCY (minutes)", "schedulingFrequencyMinutes", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DT/TM LAST STARTED OR STOPPED", "dtTmLastStartedOrStopped", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "HANG TIME (seconds)", "hangTimeSeconds", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "GET WORK FUNCTION (TAG)", "getWorkFunctionTag", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "GET WORK FUNCTION (ROUTINE)", "getWorkFunctionRoutine", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DO WORK FUNCTION (TAG)", "doWorkFunctionTag", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DO WORK FUNCTION (ROUTINE)", "doWorkFunctionRoutine", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "MAX TRIES FINDING WORK", "maxTriesFindingWork", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PERSISTENT", "persistent", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "DEDICATED LINK", "dedicatedLink", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "VMS TCP SERVICE", "vmsTcpService", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "BOX-VOLUME PAIR", "boxVolumePair", "POINTER", "0", "16", "14.7", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_779_3_0(list);
    return new FileManDD.FileSchema("779.3", "HLO PROCESS REGISTRY", "^HLD(779.3,", List.copyOf(list));
  }

  private static void addFields_779_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OWNER APPLICATION", "ownerApplication", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "LOOKUP 1", "lookup1", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "LOOKUP 2", "lookup2", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "LOOKUP 3", "lookup3", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "LOOKUP 4", "lookup4", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "LOOKUP 5", "lookup5", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "LOOKUP 6", "lookup6", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RECIPIENTS", "recipients", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_779_4_0(list);
    return new FileManDD.FileSchema("779.4", "HLO SUBSCRIPTION REGISTRY", "^HLD(779.4,", List.copyOf(list));
  }

  private static void addFields_779_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEGMENT TYPE", "segmentType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VERSION", "version", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FIELDS", "fields", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_779_5_0(list);
    return new FileManDD.FileSchema("779.5", "HLO SEGMENT DEFINITIONS", "^HLD(779.5,", List.copyOf(list));
  }

  private static void addFields_779_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUE", "queue", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIRECTION", "direction", "SET_OF_CODES", "0", "2", "", List.of("IN:INCOMING", "OUT:OUTGOING"), true));
    list.add(new FileManDD.FieldSpec(".03", "APPLIES TO ALL LINKS (YES/NO)", "appliesToAllLinksYesNo", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "PRIORITY", "priority", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LINKS", "links", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_779_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_779_9_0(list);
    return new FileManDD.FileSchema("779.9", "HLO PRIORITY QUEUES", "^HLD(779.9,", List.copyOf(list));
  }

  private static void addFields_869_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "BACKGROUND ROUTINE", "backgroundRoutine", "STRING", "100", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "ENVIRONMENT CHECK ROUTINE", "environmentCheckRoutine", "STRING", "200", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_869_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_869_1_0(list);
    return new FileManDD.FileSchema("869.1", "HL LOWER LEVEL PROTOCOL TYPE", "^HLCS(869.1,", List.copyOf(list));
  }

  private static void addFields_869_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LLP TYPE", "llpType", "POINTER", "0", "2", "869.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.01", "MAIL GROUP", "mailGroup", "POINTER", "100", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.01", "HLLP DEVICE", "hllpDevice", "POINTER", "200", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.02", "RE-TRANSMISION ATTEMPTS", "reTransmisionAttempts", "NUMBER", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.03", "BLOCK SIZE", "blockSize", "NUMBER", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "READ TIMEOUT", "readTimeout", "NUMBER", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.05", "ACK TIMEOUT", "ackTimeout", "NUMBER", "200", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.06", "LLP START BLOCK", "llpStartBlock", "SET_OF_CODES", "200", "6", "", List.of("11:VT"), false));
    list.add(new FileManDD.FieldSpec("200.07", "LLP END BLOCK", "llpEndBlock", "SET_OF_CODES", "200", "7", "", List.of("28:FS"), false));
    list.add(new FileManDD.FieldSpec("200.08", "PROTOCOL ID VERSION", "protocolIdVersion", "SET_OF_CODES", "200", "8", "", List.of("21:2.1", "22:2.2"), false));
    list.add(new FileManDD.FieldSpec("200.09", "UNI-DIRECTIONAL WAIT", "uniDirectionalWait", "NUMBER", "200", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.01", "X3.28 DEVICE", "x328Device", "POINTER", "300", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.02", "MAXIMUM MESSAGE SIZE", "maximumMessageSize", "NUMBER", "300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.03", "MAXIMUM BLOCK SIZE", "maximumBlockSize", "NUMBER", "300", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.04", "TIMER A", "timerA", "NUMBER", "300", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.05", "TIMER B", "timerB", "NUMBER", "300", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.06", "TIMER D", "timerD", "NUMBER", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.07", "TIMER E", "timerE", "NUMBER", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.08", "TERM", "term", "SET_OF_CODES", "300", "8", "", List.of("13:CR"), false));
    list.add(new FileManDD.FieldSpec("300.09", "SOH", "soh", "SET_OF_CODES", "300", "9", "", List.of("01:SOH"), false));
    list.add(new FileManDD.FieldSpec("300.1", "STX", "stx", "SET_OF_CODES", "300", "10", "", List.of("02:STX"), false));
    list.add(new FileManDD.FieldSpec("300.11", "ETB", "etb", "SET_OF_CODES", "300", "11", "", List.of("23:ETB"), false));
    list.add(new FileManDD.FieldSpec("300.12", "ETX", "etx", "SET_OF_CODES", "300", "12", "", List.of("03:ETX"), false));
    list.add(new FileManDD.FieldSpec("300.13", "EOT", "eot", "SET_OF_CODES", "300", "13", "", List.of("04:EOT"), false));
    list.add(new FileManDD.FieldSpec("300.14", "ENQ", "enq", "SET_OF_CODES", "300", "14", "", List.of("05:ENQ"), false));
    list.add(new FileManDD.FieldSpec("300.15", "RINT", "rint", "SET_OF_CODES", "300", "15", "", List.of("60:RINT"), false));
    list.add(new FileManDD.FieldSpec("300.16", "DLE", "dle", "SET_OF_CODES", "300", "16", "", List.of("16:DLE"), false));
    list.add(new FileManDD.FieldSpec("300.17", "NAK", "nak", "SET_OF_CODES", "300", "17", "", List.of("21:NAK"), false));
    list.add(new FileManDD.FieldSpec("300.18", "ACK0", "ack0", "SET_OF_CODES", "300", "18", "", List.of("48:ACK0"), false));
    list.add(new FileManDD.FieldSpec("300.19", "ACK1", "ack1", "SET_OF_CODES", "300", "19", "", List.of("49:ACK1"), false));
    list.add(new FileManDD.FieldSpec("300.2", "ACK2", "ack2", "SET_OF_CODES", "300", "20", "", List.of("50:ACK2"), false));
    list.add(new FileManDD.FieldSpec("300.21", "ACK3", "ack3", "SET_OF_CODES", "300", "21", "", List.of("51:ACK3"), false));
    list.add(new FileManDD.FieldSpec("300.22", "ACK4", "ack4", "SET_OF_CODES", "300", "22", "", List.of("52:ACK4"), false));
    list.add(new FileManDD.FieldSpec("300.23", "ACK5", "ack5", "SET_OF_CODES", "300", "23", "", List.of("53:ACK5"), false));
    list.add(new FileManDD.FieldSpec("300.24", "ACK6", "ack6", "SET_OF_CODES", "300", "24", "", List.of("54:ACK5"), false));
    list.add(new FileManDD.FieldSpec("300.25", "ACK7", "ack7", "SET_OF_CODES", "300", "25", "", List.of("55:ACK7"), false));
    list.add(new FileManDD.FieldSpec("400.01", "TCP/IP ADDRESS", "tcpIpAddress", "STRING", "400", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.02", "TCP/IP PORT", "tcpIpPort", "NUMBER", "400", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.03", "TCP/IP SERVICE TYPE", "tcpIpServiceType", "SET_OF_CODES", "400", "3", "", List.of("C:CLIENT (SENDER)", "S:SINGLE LISTENER", "M:MULTI LISTENER"), false));
    list.add(new FileManDD.FieldSpec("400.04", "PERSISTENT", "persistent", "SET_OF_CODES", "400", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("400.05", "RETENTION", "retention", "NUMBER", "400", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.06", "STARTUP NODE", "startupNode", "POINTER", "400", "6", "14.7", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_869_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_869_2_0(list);
    return new FileManDD.FileSchema("869.2", "HL LOWER LEVEL PROTOCOL PARAMETER", "^HLCS(869.2,", List.copyOf(list));
  }

  private static void addFields_869_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOMAIN", "domain", "POINTER", "0", "2", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT PROCESSING ID", "defaultProcessingId", "SET_OF_CODES", "0", "3", "", List.of("P:production", "T:training"), true));
    list.add(new FileManDD.FieldSpec(".04", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL GROUP", "mailGroup", "POINTER", "0", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEFAULT NUMBER INCOMING FILERS", "defaultNumberIncomingFilers", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DEFAULT NUMBER OUTGOING FILERS", "defaultNumberOutgoingFilers", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "INCOMING FILER TASK NUMBER", "incomingFilerTaskNumber", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FILER NOTIFICATION GROUP", "filerNotificationGroup", "POINTER", "21", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OUTGOING FILER TASK NUMBER", "outgoingFilerTaskNumber", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PURGE COMPLETED MESSAGES", "purgeCompletedMessages", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PURGE AWAITING ACK MESSAGES", "purgeAwaitingAckMessages", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PURGE ALL MESSAGES", "purgeAllMessages", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PURGE ERROR STATUS MESSAGES", "purgeErrorStatusMessages", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DEFAULT RETENTION", "defaultRetention", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "LINK MANAGER TASK NUMBER", "linkManagerTaskNumber", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "STOP LINK MANAGER", "stopLinkManager", "SET_OF_CODES", "5", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("54", "LM LAST KNOWN $H", "lmLastKnownH", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "LINK MONITOR VIEWS", "linkMonitorViews", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PING IP", "pingIp", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "PING DOMAIN (PARTIAL)", "pingDomainPartial", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "DON'T PING PORT", "donTPingPort", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "DON'T PING LINK NAME (PARTIAL)", "donTPingLinkNamePartial", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "DON'T PING IP", "donTPingIp", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "DON'T PING DOMAIN (FULL)", "donTPingDomainFull", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("772", "LAST IEN, FILE 772", "lastIenFile772", "NUMBER", "772", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("773", "LAST IEN, FILE 773", "lastIenFile773", "NUMBER", "773", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_869_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_869_3_0(list);
    return new FileManDD.FileSchema("869.3", "HL COMMUNICATION SERVER PARAMETERS", "^HLCS(869.3,", List.copyOf(list));
  }

  private static void addFields_870_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NODE", "node", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAILMAN DOMAIN", "mailmanDomain", "POINTER", "0", "7", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DNS DOMAIN", "dnsDomain", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LLP TYPE", "llpType", "POINTER", "0", "3", "869.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DEVICE TYPE", "deviceType", "SET_OF_CODES", "0", "4", "", List.of("PC:Persistent Client", "NC:Non-Persistent Client", "SS:Single-threaded Server", "MS:Multi-threaded Server", "SH:Serial HLLP", "SX:Serial X3.28", "MM:MailMan"), false));
    list.add(new FileManDD.FieldSpec("4", "STATE", "state", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "AUTOSTART", "autostart", "SET_OF_CODES", "0", "6", "", List.of("0:Disabled", "1:Enabled"), false));
    list.add(new FileManDD.FieldSpec("4.9", "STOP PROCESSING IN-QUEUE", "stopProcessingInQueue", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "IN QUEUE FRONT POINTER", "inQueueFrontPointer", "NUMBER", "IN QUEUE FRONT POINTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IN QUEUE BACK POINTER", "inQueueBackPointer", "NUMBER", "IN QUEUE BACK POINTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OUT QUEUE FRONT POINTER", "outQueueFrontPointer", "NUMBER", "OUT QUEUE FRONT POINTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OUT QUEUE BACK POINTER", "outQueueBackPointer", "NUMBER", "OUT QUEUE BACK POINTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TIME STARTED", "timeStarted", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TIME STOPPED", "timeStopped", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TASK NUMBER", "taskNumber", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SHUTDOWN LLP ?", "shutdownLlp", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "SHUTDOWN OUTGOING HLO MESSAGES", "shutdownOutgoingHloMessages", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "GROSS COMMUNICATIONS ERROR", "grossCommunicationsError", "POINTER", "0", "19", "771.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "IN QUEUE", "inQueue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "OUT QUEUE", "outQueue", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "QUEUE SIZE", "queueSize", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "RETENTION TIME QUEUED STUB RCD", "retentionTimeQueuedStubRcd", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SINGLE THREADED", "singleThreaded", "SET_OF_CODES", "0", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "DO NOT PING", "doNotPing", "SET_OF_CODES", "0", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100.01", "MAIL GROUP", "mailGroup", "POINTER", "100", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.01", "HLLP DEVICE", "hllpDevice", "POINTER", "200", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.02", "RE-TRANSMISSION ATTEMPTS", "reTransmissionAttempts", "NUMBER", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.021", "EXCEED RE-TRANSMIT ACTION", "exceedReTransmitAction", "SET_OF_CODES", "200", "10", "", List.of("I:ignore", "R:restart", "S:shutdown"), false));
    list.add(new FileManDD.FieldSpec("200.022", "CLOSE BEFORE RE-TRANSMISSION", "closeBeforeReTransmission", "SET_OF_CODES", "200", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("200.03", "BLOCK SIZE", "blockSize", "NUMBER", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "READ TIMEOUT", "readTimeout", "NUMBER", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.05", "ACK TIMEOUT", "ackTimeout", "NUMBER", "200", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.06", "LLP START BLOCK", "llpStartBlock", "NUMBER", "200", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.07", "LLP END BLOCK", "llpEndBlock", "NUMBER", "200", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.08", "PROTOCOL ID VERSION", "protocolIdVersion", "SET_OF_CODES", "200", "8", "", List.of("21:2.1", "22:2.2", "23:2.3"), false));
    list.add(new FileManDD.FieldSpec("200.09", "UNI-DIRECTIONAL WAIT", "uniDirectionalWait", "NUMBER", "200", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.01", "X3.28 DEVICE", "x328Device", "POINTER", "300", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.02", "MAXIMUM MESSAGE SIZE", "maximumMessageSize", "NUMBER", "300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.03", "MAXIMUM BLOCK SIZE", "maximumBlockSize", "NUMBER", "300", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.04", "TIMER A", "timerA", "NUMBER", "300", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.05", "TIMER B", "timerB", "NUMBER", "300", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.06", "TIMER D", "timerD", "NUMBER", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.07", "TIMER E", "timerE", "NUMBER", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.01", "TCP/IP ADDRESS", "tcpIpAddress", "STRING", "400", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.02", "TCP/IP PORT", "tcpIpPort", "NUMBER", "400", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.03", "TCP/IP SERVICE TYPE", "tcpIpServiceType", "SET_OF_CODES", "400", "3", "", List.of("C:CLIENT (SENDER)", "S:SINGLE LISTENER", "M:MULTI LISTENER"), false));
    list.add(new FileManDD.FieldSpec("400.04", "PERSISTENT", "persistent", "SET_OF_CODES", "400", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("400.05", "RETENTION", "retention", "NUMBER", "400", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.06", "STARTUP NODE", "startupNode", "POINTER", "400", "6", "14.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.07", "SAY HELO", "sayHelo", "SET_OF_CODES", "400", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("400.08", "TCP/IP PORT (OPTIMIZED)", "tcpIpPortOptimized", "NUMBER", "400", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400.09", "TCP/IP OPENFAIL TIMEOUT", "tcpIpOpenfailTimeout", "NUMBER", "400", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_870() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_870_0(list);
    return new FileManDD.FileSchema("870", "HL LOGICAL LINK", "^HLCS(870,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dtTm,
      String type,
      String fm_03,
      String id,
      String actionStatus,
      String reviewStatus,
      String dtTmReviewed,
      String reviewer,
      String dtTmAction,
      String hl7Id,
      Double count,
      String urgent,
      String messageType,
      String hl7EventType,
      String link,
      String sendingApplication,
      String createDtTm,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "776.4",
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
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dtTm != null && !dtTm.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dtTm);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, type);
      if (fm_03 != null && !fm_03.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, fm_03);
      if (id != null && !id.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, id);
      if (actionStatus != null && !actionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, actionStatus);
      if (reviewStatus != null && !reviewStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, reviewStatus);
      if (dtTmReviewed != null && !dtTmReviewed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dtTmReviewed);
      if (reviewer != null && !reviewer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, reviewer);
      if (dtTmAction != null && !dtTmAction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, dtTmAction);
      if (hl7Id != null && !hl7Id.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, hl7Id);
      if (count != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(count));
      if (urgent != null && !urgent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, urgent);
      if (messageType != null && !messageType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, messageType);
      if (hl7EventType != null && !hl7EventType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, hl7EventType);
      if (link != null && !link.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, link);
      if (sendingApplication != null && !sendingApplication.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, sendingApplication);
      if (createDtTm != null && !createDtTm.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, createDtTm);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

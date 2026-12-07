package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XM | Name: MAILMAN | ^DIC(9.4) IEN: 54 | Tier: retire
 *   Owned FileMan Files: 19 (19 with live ^DD schemas, 337 total ^DD fields)
 */
public final class XM54Schema {
  private XM54Schema() {}

  public static final String PRIMARY_FILE_NUM = "3.7";
  public static final int DD_FILES_TYPED = 19;
  public static final int DD_FIELDS_TYPED = 337;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("3.4", buildSchema_3_4());
    map.put("3.6", buildSchema_3_6());
    map.put("3.7", buildSchema_3_7());
    map.put("3.73", buildSchema_3_73());
    map.put("3.8", buildSchema_3_8());
    map.put("3.816", buildSchema_3_816());
    map.put("3.9", buildSchema_3_9());
    map.put("4.2", buildSchema_4_2());
    map.put("4.281", buildSchema_4_281());
    map.put("4.2995", buildSchema_4_2995());
    map.put("4.2996", buildSchema_4_2996());
    map.put("4.2997", buildSchema_4_2997());
    map.put("4.2998", buildSchema_4_2998());
    map.put("4.2999", buildSchema_4_2999());
    map.put("4.3", buildSchema_4_3());
    map.put("4.4", buildSchema_4_4());
    map.put("4.5", buildSchema_4_5());
    map.put("4.501", buildSchema_4_501());
    map.put("4.6", buildSchema_4_6());
    return Map.copyOf(map);
  }

  private static void addFields_3_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEND", "send", "STRING", "1", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECEIVE", "receive", "STRING", "2", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OPEN", "open", "STRING", "3", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CLOSE", "close", "STRING", "4", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_3_4_0(list);
    return new FileManDD.FileSchema("3.4", "COMMUNICATIONS PROTOCOL", "^DIC(3.4,", List.copyOf(list));
  }

  private static void addFields_3_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUBJECT", "subject", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MAIL GROUP", "mailGroup", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RETENTION DAYS", "retentionDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE", "message", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PARAMETER", "parameter", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PRIORITY?", "priority", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_3_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_3_6_0(list);
    return new FileManDD.FileSchema("3.6", "BULLETIN", "^XMB(3.6,", List.copyOf(list));
  }

  private static void addFields_3_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "MAIL NAME", "mailName", "STRING", ".3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BASKET", "basket", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "# NEW MESSAGES FOR USER", "newMessagesForUser", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "LAST MSG RECEIVED DATE/TIME", "lastMsgReceivedDateTime", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "LAST NEW MSG NOTIFY DATE/TIME", "lastNewMsgNotifyDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "DATE @ REINSTATEMENT", "dateReinstatement", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FORWARDING ADDRESS", "forwardingAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "LOCAL DELIVERY FLAG", "localDeliveryFlag", "SET_OF_CODES", "0", "8", "", List.of("0:NO LOCAL DELIVERY", "1:LOCAL DELIVERY ON"), false));
    list.add(new FileManDD.FieldSpec("2.21", "NETWORK SIGNATURE LINE 1 OF 3", "networkSignatureLine1Of3", "STRING", "NS1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.22", "NETWORK SIGNATURE LINE 2 OF 3", "networkSignatureLine2Of3", "STRING", "NS1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.23", "NETWORK SIGNATURE LINE 3 OF 3", "networkSignatureLine3Of3", "STRING", "NS1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LATEST MAILMAN ACCESS", "latestMailmanAccess", "STRING", "L", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "LATEST MAILMAN ACCESS DATE", "latestMailmanAccessDate", "DATE_FM", "L", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "LAST MAILMAN ACCESS USER ID", "lastMailmanAccessUserId", "POINTER", "L", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BANNER", "banner", "STRING", "B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "INTRODUCTION", "introduction", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MESSAGE BEING EDITED", "messageBeingEdited", "POINTER", "T", "1", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SHOW MESSAGE PREVIEW", "showMessagePreview", "SET_OF_CODES", "0", "4", "", List.of("Y:YES, SHOW MESSAGE PREVIEW", "N:NO, DO NOT SHOW IT"), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE BEING RESPONDED TO", "messageBeingRespondedTo", "POINTER", "T", "3", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "BLOB MESSAGE", "blobMessage", "SET_OF_CODES", "T", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "SURROGATE", "surrogate", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MAILMAN INSTITUTION", "mailmanInstitution", "STRING", "6000", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MESSAGE ACTION DEFAULT", "messageActionDefault", "SET_OF_CODES", "0", "9", "", List.of("I:IGNORE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("12", "ASK BASKET?", "askBasket", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "SHOW TITLES", "showTitles", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "PRIORITY RESPONSES FLAG", "priorityResponsesFlag", "SET_OF_CODES", "0", "11", "", List.of("0:Responses are PRIORITY", "1:Responses are ORDINARY"), false));
    list.add(new FileManDD.FieldSpec("14.1", "PRIORITY RESPONSES PROMPT", "priorityResponsesPrompt", "SET_OF_CODES", "0", "12", "", List.of("0:ASK EACH TIME MESSAGE IS READ", "1:DO NOT ASK EACH TIME MESSAGE IS READ"), false));
    list.add(new FileManDD.FieldSpec("15", "FILTER", "filter", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FILTER MESSAGES?", "filterMessages", "SET_OF_CODES", "16", "1", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("16.2", "ACCEPT DELIVERY BASKET?", "acceptDeliveryBasket", "SET_OF_CODES", "16", "2", "", List.of("Y:YES, ACCEPT IT", "N:NO, DON'T ACCEPT IT", "E:EXISTING BASKETS ONLY", "S:SELECTED BASKETS ONLY"), false));
    list.add(new FileManDD.FieldSpec("16.3", "P-MESSAGE FROM", "pMessageFrom", "SET_OF_CODES", "16", "3", "", List.of("M:ME", "P:POSTMASTER"), false));
    list.add(new FileManDD.FieldSpec("17", "MESSAGE ORDER", "messageOrder", "SET_OF_CODES", "0", "13", "", List.of("N:Newest First", "O:Oldest First"), false));
    list.add(new FileManDD.FieldSpec("18", "MESSAGE READER", "messageReader", "SET_OF_CODES", "0", "16", "", List.of("C:Classic", "D:Detailed Full Screen", "S:Summary Full Screen"), false));
    list.add(new FileManDD.FieldSpec("19", "MESSAGE READER PROMPT", "messageReaderPrompt", "SET_OF_CODES", "0", "17", "", List.of("Y:Yes, ask me", "N:No, don't ask me, just use the default"), false));
    list.add(new FileManDD.FieldSpec("20", "NEW MESSAGES DEFAULT OPTION", "newMessagesDefaultOption", "SET_OF_CODES", "0", "18", "", List.of("LB:LIST BASKETS WITH NEW MAIL", "LN:LIST ALL NEW MESSAGES", "P:PRINT ALL NEW MESSAGES", "R:READ NEW MAIL BY BASKET"), false));
    list.add(new FileManDD.FieldSpec("21", "NEW MESSAGES READ ORDER", "newMessagesReadOrder", "SET_OF_CODES", "0", "19", "", List.of("N:Newest First", "O:Oldest First"), false));
    list.add(new FileManDD.FieldSpec("99", "RETENTION DAYS", "retentionDays", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_3_7_0(list);
    return new FileManDD.FileSchema("3.7", "MAILBOX", "^XMB(3.7,", List.copyOf(list));
  }

  private static void addFields_3_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE MESSAGE WILL BE NEW", "dateMessageWillBeNew", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE", "message", "POINTER", "0", "3", "3.9", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_3_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_3_73_0(list);
    return new FileManDD.FileSchema("3.73", "MESSAGES TO BE NEW AT A LATER DATE", "^XMB(3.73,", List.copyOf(list));
  }

  private static void addFields_3_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MEMBER", "member", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("PU:public", "PR:private"), true));
    list.add(new FileManDD.FieldSpec("5", "ORGANIZER", "organizer", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "COORDINATOR", "coordinator", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "AUTHORIZED SENDER", "authorizedSender", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ALLOW SELF ENROLLMENT?", "allowSelfEnrollment", "SET_OF_CODES", "0", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "REFERENCE COUNT", "referenceCount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST REFERENCED", "lastReferenced", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RESTRICTIONS", "restrictions", "SET_OF_CODES", "0", "6", "", List.of("0:UNRESTRICTED", "1:ORGANIZER ONLY"), false));
    list.add(new FileManDD.FieldSpec("11", "MEMBER GROUPS", "memberGroups", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MEMBERS - REMOTE", "membersRemote", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DISTRIBUTION LIST", "distributionList", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FAX RECIPIENT", "faxRecipient", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FAX GROUP", "faxGroup", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_3_8_0(list);
    return new FileManDD.FileSchema("3.8", "MAIL GROUP", "^XMB(3.8,", List.copyOf(list));
  }

  private static void addFields_3_816_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOMAIN", "domain", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_816() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_3_816_0(list);
    return new FileManDD.FileSchema("3.816", "DISTRIBUTION LIST", "^XMB(3.816,", List.copyOf(list));
  }

  private static void addFields_3_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "SUBJECT", "subject", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FROM", "from", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "SENDER", "sender", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "CONFIRMATION REQUESTED?", "confirmationRequested", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1.35", "ORIGINAL MESSAGE", "originalMessage", "POINTER", "0", "8", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SENT DATE/TIME", "sentDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "PURGE DATE", "purgeDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "MESSAGE TYPE", "messageType", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "SCRAMBLE HINT", "scrambleHint", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.85", "SCRAMBLE KEY", "scrambleKey", "STRING", "K", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.95", "CLOSED MESSAGE?", "closedMessage", "SET_OF_CODES", "0", "9", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1.96", "CONFIDENTIAL?", "confidential", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("1.97", "INFORMATION ONLY?", "informationOnly", "SET_OF_CODES", "0", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT", "recipient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEXT", "text", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RESPONSE", "response", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "INCOMING MESSAGE ID", "incomingMessageId", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "IN REPLY TO REMOTE MESSAGE ID", "inReplyToRemoteMessageId", "STRING", "IN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ADDRESSED TO", "addressedTo", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LATER DELIVERY TO", "laterDeliveryTo", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DELIVERY BASKET", "deliveryBasket", "STRING", ".5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOCAL CREATE DATE", "localCreateDate", "DATE_FM", ".6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ENVELOPE FROM", "envelopeFrom", "STRING", ".7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "OBJECTS - OTHER BODY PARTS", "objectsOtherBodyParts", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_3_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_3_9_0(list);
    return new FileManDD.FileSchema("3.9", "MESSAGE", "^XMB(3.9,", List.copyOf(list));
  }

  private static void addFields_4_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FLAGS", "flags", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "SECURITY KEY", "securityKey", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "VALIDATION NUMBER", "validationNumber", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.61", "NEW VALIDATION NUMBER", "newValidationNumber", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "DISABLE TURN COMMAND", "disableTurnCommand", "SET_OF_CODES", "0", "16", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "RELAY DOMAIN", "relayDomain", "POINTER", "0", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSMISSION SCRIPT", "transmissionScript", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "NOTES", "notes", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "STATION", "station", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MCTS ROUTING INDICATOR", "mctsRoutingIndicator", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "DHCP ROUTING INDICATOR", "dhcpRoutingIndicator", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "MAILMAN HOST", "mailmanHost", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.6", "FTP BLOB IP ADDRESS", "ftpBlobIpAddress", "STRING", "IP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.61", "TCP/IP POLL FLAG", "tcpIpPollFlag", "SET_OF_CODES", "P", "1", "", List.of("0:DO NOT POLL", "1:POLL"), false));
    list.add(new FileManDD.FieldSpec("6.62", "FTP", "ftp", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.7", "FTP BLOB DIRECTORY", "ftpBlobDirectory", "STRING", "FTP-DIR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "POLL LIST", "pollList", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PHYSICAL LINK DEVICE", "physicalLinkDevice", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LEVEL 1 NAME", "level1Name", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LEVEL 2 NAME", "level2Name", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LEVEL 3 NAME", "level3Name", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LEVEL 4 NAME", "level4Name", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIRECTORY REQUESTS FLAG", "directoryRequestsFlag", "NUMBER", "50", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_4_2_0(list);
    return new FileManDD.FileSchema("4.2", "DOMAIN", "^DIC(4.2,", List.copyOf(list));
  }

  private static void addFields_4_281_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FROM DOMAIN", "fromDomain", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TO DOMAIN", "toDomain", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEXT", "text", "WORD_PROCESSING", "T", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_281() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_4_281_0(list);
    return new FileManDD.FileSchema("4.281", "INTER-UCI TRANSFER", "^%ZISL(4.281,", List.copyOf(list));
  }

  private static void addFields_4_2995_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CREATION TIME", "creationTime", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IMAGE", "image", "POINTER", "0", "4", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "GET/PUT A FILE", "getPutAFile", "SET_OF_CODES", "1", "1", "", List.of("1:GET A FILE", "2:PUT A FILE"), true));
    list.add(new FileManDD.FieldSpec("7", "LOGON USERNAME", "logonUsername", "STRING", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "LOGON PASSWORD", "logonPassword", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "IP ADDRESS", "ipAddress", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "FILENAME AT LOCAL HOST", "filenameAtLocalHost", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DIRECTORY AT LOCAL HOST", "directoryAtLocalHost", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FILENAME AT REMOTE HOST", "filenameAtRemoteHost", "STRING", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DIRECTORY AT REMOTE HOST", "directoryAtRemoteHost", "STRING", "1", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2995() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_4_2995_0(list);
    return new FileManDD.FileSchema("4.2995", "MAILMAN OUTSTANDING FTP TRANSACTIONS", "^XMBX(4.2995,", List.copyOf(list));
  }

  private static void addFields_4_2996_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "NOTES", "notes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2996() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_4_2996_0(list);
    return new FileManDD.FileSchema("4.2996", "INTERNET SUFFIX", "^DIC(4.2996,", List.copyOf(list));
  }

  private static void addFields_4_2997_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LAST NAME", "lastName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST NAME", "firstName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REST OF NAME", "restOfName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MAIL CODE", "mailCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EXTENDED MAIL CODE", "extendedMailCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LOCATION", "location", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE LAST USED", "dateLastUsed", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PHONE", "phone", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PHONE EXTENSION", "phoneExtension", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DATE ENTERED", "dateEntered", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "AUTOMATICALLY ENTERED BY", "automaticallyEnteredBy", "STRING", "AUTO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "NETWORK ADDRESS", "networkAddress", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2997() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_4_2997_0(list);
    return new FileManDD.FileSchema("4.2997", "REMOTE USER DIRECTORY", "^XMD(4.2997,", List.copyOf(list));
  }

  private static void addFields_4_2998_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TOTAL QUEUE LENGTH", "totalQueueLength", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MESSAGES", "messages", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RESPONSES", "responses", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LINES OUTPUT", "linesOutput", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "RESPONSE TIME - AVERAGE", "responseTimeAverage", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ACTIVE USERS", "activeUsers", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ACTIVE ZSLOT USERS", "activeZslotUsers", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTIVE NON-ZSLOT USERS", "activeNonZslotUsers", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LOGINS - LAST 24 HOURS", "loginsLast24Hours", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "LOGIN MINUTES - LAST 24 HOURS", "loginMinutesLast24Hours", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "MESSAGE NUMBER LAST ASSIGNED", "messageNumberLastAssigned", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "MESSAGE DELIVERIES MADE", "messageDeliveriesMade", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "RESPONSE DELIVERIES MADE", "responseDeliveriesMade", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "MESSAGE DELIVERIES IN QUEUE", "messageDeliveriesInQueue", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "RESPONSE DELIVERIES IN QUEUE", "responseDeliveriesInQueue", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "AGE OF OLDEST MESSAGE", "ageOfOldestMessage", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "AGE OF OLDEST RESPONSE", "ageOfOldestResponse", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "RESPONSE ANALYSIS PARAMETERS", "responseAnalysisParameters", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "MESSAGE ANALYSIS PARAMETERS", "messageAnalysisParameters", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "RESPONSE AGE GROUP1", "responseAgeGroup1", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "RESPONSE AGE GROUP2", "responseAgeGroup2", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "RESPONSE AGE GROUP3", "responseAgeGroup3", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "RESPONSE AGE GROUP4", "responseAgeGroup4", "NUMBER", "2", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("205", "RESPONSE AGE GROUP5", "responseAgeGroup5", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "RESPONSE AGE GROUP6", "responseAgeGroup6", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "RESPONSE AGE GROUP7", "responseAgeGroup7", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "RESPONSE AGE GROUP8", "responseAgeGroup8", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "RESPONSE AGE GROUP9", "responseAgeGroup9", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "RESPONSE AGE GROUP 10", "responseAgeGroup10", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "RESPONSE NUMBER GROUP1", "responseNumberGroup1", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "RESPONSE NUMBER GROUP2", "responseNumberGroup2", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "RESPONSE NUMBER GROUP3", "responseNumberGroup3", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "RESPONSE NUMBER GROUP4", "responseNumberGroup4", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "RESPONSE NUMBER GROUP5", "responseNumberGroup5", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "RESPONSE NUMBER GROUP6", "responseNumberGroup6", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "RESPONSE NUMBER GROUP7", "responseNumberGroup7", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "RESPONSE NUMBER GROUP8", "responseNumberGroup8", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "RESPONSE NUMBER GROUP9", "responseNumberGroup9", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "RESPONSE NUMBER GROUP 10", "responseNumberGroup10", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "MESSAGE AGE GROUP1", "messageAgeGroup1", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "MESSAGE AGE GROUP2", "messageAgeGroup2", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("403", "MESSAGE AGE GROUP3", "messageAgeGroup3", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "MESSAGE AGE GROUP4", "messageAgeGroup4", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "MESSAGE AGE GROUP5", "messageAgeGroup5", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "MESSAGE AGE GROUP6", "messageAgeGroup6", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("407", "MESSAGE AGE GROUP7", "messageAgeGroup7", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("408", "MESSAGE AGE GROUP8", "messageAgeGroup8", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("409", "MESSAGE AGE GROUP9", "messageAgeGroup9", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "MESSAGE AGE GROUP 10", "messageAgeGroup10", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "MESSAGE NUMBER GROUP1", "messageNumberGroup1", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "MESSAGE NUMBER GROUP2", "messageNumberGroup2", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "MESSAGE NUMBER GROUP3", "messageNumberGroup3", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "MESSAGE NUMBER GROUP4", "messageNumberGroup4", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "MESSAGE NUMBER GROUP5", "messageNumberGroup5", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "MESSAGE NUMBER GROUP6", "messageNumberGroup6", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "MESSAGE NUMBER GROUP7", "messageNumberGroup7", "NUMBER", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "MESSAGE NUMBER GROUP8", "messageNumberGroup8", "NUMBER", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "MESSAGE NUMBER GROUP9", "messageNumberGroup9", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "MESSAGE NUMBER GROUP 10", "messageNumberGroup10", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "QUEUED DELIVERIES RESPONSE G1", "queuedDeliveriesResponseG1", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "QUEUED DELIVERIES RESPONSE G2", "queuedDeliveriesResponseG2", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("603", "QUEUED DELIVERIES RESPONSE G3", "queuedDeliveriesResponseG3", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("604", "QUEUED DELIVERIES RESPONSE G4", "queuedDeliveriesResponseG4", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("605", "QUEUED DELIVERIES RESPONSE G5", "queuedDeliveriesResponseG5", "NUMBER", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("606", "QUEUED DELIVERIES RESPONSE G6", "queuedDeliveriesResponseG6", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("607", "QUEUED DELIVERIES RESPONSE G7", "queuedDeliveriesResponseG7", "NUMBER", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608", "QUEUED DELIVERIES RESPONSE G8", "queuedDeliveriesResponseG8", "NUMBER", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("609", "QUEUED DELIVERIES RESPONSE G9", "queuedDeliveriesResponseG9", "NUMBER", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("610", "QUEUED DELIVERIES RESP G 10", "queuedDeliveriesRespG10", "NUMBER", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "QUEUED DELIVERIES MESSAGE G1", "queuedDeliveriesMessageG1", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("702", "QUEUED DELIVERIES MESSAGE G2", "queuedDeliveriesMessageG2", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("703", "QUEUED DELIVERIES MESSAGE G3", "queuedDeliveriesMessageG3", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("704", "QUEUED DELIVERIES MESSAGE G4", "queuedDeliveriesMessageG4", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("705", "QUEUED DELIVERIES MESSAGE G5", "queuedDeliveriesMessageG5", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("706", "QUEUED DELIVERIES MESSAGE G6", "queuedDeliveriesMessageG6", "NUMBER", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("707", "QUEUED DELIVERIES MESSAGE G7", "queuedDeliveriesMessageG7", "NUMBER", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("708", "QUEUED DELIVERIES MESSAGE G8", "queuedDeliveriesMessageG8", "NUMBER", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("709", "QUEUED DELIVERIES MESSAGE G9", "queuedDeliveriesMessageG9", "NUMBER", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("710", "QUEUED DELIVERIES MESSAGE G 10", "queuedDeliveriesMessageG10", "NUMBER", "7", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2998() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(80);
    addFields_4_2998_0(list);
    return new FileManDD.FileSchema("4.2998", "MESSAGE DELIVERY STATS", "^XMBX(4.2998,", List.copyOf(list));
  }

  private static void addFields_4_2999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROGRESS REPORT", "progressReport", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE IN TRANSIT", "messageInTransit", "POINTER", "3", "2", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LINE LAST TRANSMITTED", "lineLastTransmitted", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ERRORS THIS TRANSMISSION", "errorsThisTransmission", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RATE OF TRANSMISSION", "rateOfTransmission", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NETWORK DEVICE", "networkDevice", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DIRECTION", "direction", "SET_OF_CODES", "3", "8", "", List.of("S:SENDING", "R:RECEIVING"), false));
    list.add(new FileManDD.FieldSpec("25", "TRANSMISSION TASK#", "transmissionTask", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "XMIT START DATE/TIME", "xmitStartDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "XMIT FINISH DATE/TIME", "xmitFinishDateTime", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "XMIT SCRIPT", "xmitScript", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "XMIT TRIES", "xmitTries", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "XMIT LATEST TRY DATE/TIME", "xmitLatestTryDateTime", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "XMIT SCRIPT CYCLE ITERATIONS", "xmitScriptCycleIterations", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "XMIT FIRST SCRIPT", "xmitFirstScript", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "XMIT IP ADDRESSES TRIED", "xmitIpAddressesTried", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "XMIT SCRIPT RECORD", "xmitScriptRecord", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "XMIT AUDIT", "xmitAudit", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MESSAGE STATISTICS MONTH", "messageStatisticsMonth", "MULTIPLE", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_2999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_4_2999_0(list);
    return new FileManDD.FileSchema("4.2999", "MESSAGE STATISTICS", "^XMBS(4.2999,", List.copyOf(list));
  }

  private static void addFields_4_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TIME ZONE", "timeZone", "POINTER", "0", "2", "4.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUBORDINATE DOMAIN", "subordinateDomain", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT", "parent", "POINTER", "0", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE CHRISTENED", "dateChristened", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.301", "NO-PURGE DAYS BUFFER", "noPurgeDaysBuffer", "NUMBER", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.302", "PURGE AUDIT", "purgeAudit", "MULTIPLE", ".1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.303", "AUTOMATIC INTEGRITY CHECK", "automaticIntegrityCheck", "SET_OF_CODES", ".12", "1", "", List.of("0:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("4.304", "WEEKDAY DAYS TO PURGE", "weekdayDaysToPurge", "NUMBER", "NOTOPURGE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SHOW INSTITUTION IN MAILMAN?", "showInstitutionInMailman", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("5.1", "MESSAGE ACTION DEFAULT", "messageActionDefault", "SET_OF_CODES", "0", "15", "", List.of("I:IGNORE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("5.11", "COPY LIMIT - RECIPIENTS", "copyLimitRecipients", "NUMBER", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.12", "COPY LIMIT - RESPONSES", "copyLimitResponses", "NUMBER", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.13", "COPY LIMIT - LINES", "copyLimitLines", "NUMBER", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRE INTRODUCTIONS?", "requireIntroductions", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("7.01", "FWD TEST MESSAGE TO POSTMASTER", "fwdTestMessageToPostmaster", "SET_OF_CODES", "FORWARD", "1", "", List.of("1:NO", "0:YES"), false));
    list.add(new FileManDD.FieldSpec("7.2", "BIG GROUP SIZE", "bigGroupSize", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "SHOW DUZ WHEN ADDRESS MESSAGE", "showDuzWhenAddressMessage", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.4", "SHOW ADDRESS ON USER LOOKUP", "showAddressOnUserLookup", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.5", "CPU (UCI,VOL) FOR FILER TO RUN", "cpuUciVolForFilerToRun", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.6", "FTP ADDRESS FOR BLOB <GET>", "ftpAddressForBlobGet", "STRING", "FTP-GET", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "FTP RECEIVE DIRECTORY", "ftpReceiveDirectory", "STRING", "DISK/VOL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.71", "FTP RECEIVE NETWORK LOCATION", "ftpReceiveNetworkLocation", "STRING", "FTPNETLOC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.711", "FTP RECEIVE DISK", "ftpReceiveDisk", "STRING", "FTPRCVDISK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.72", "FTP ADDRESS FOR BLOB RECEIVE", "ftpAddressForBlobReceive", "STRING", "FTP-RCV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.73", "FTP USERNAME", "ftpUsername", "STRING", "FTPUSER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.731", "FTP PASSWORD", "ftpPassword", "STRING", "FTPPWD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7999", "FTP NOTES", "ftpNotes", "WORD_PROCESSING", "FTP-NOTES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.11", "LPC CHECKSUM", "lpcChecksum", "STRING", "LPC", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.12", "TCP CHANNEL - MAXIMUM TO USE", "tcpChannelMaximumToUse", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.13", "STATS NORMALIZATION", "statsNormalization", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "LARGE MESSAGE REPORT LINES", "largeMessageReportLines", "NUMBER", "XMUT2-LINES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.15", "TCP/IP POLLER RUN FLAG", "tcpIpPollerRunFlag", "SET_OF_CODES", "0", "18", "", List.of("1:STOP RUNNING", "0:OKAY TO RUN"), false));
    list.add(new FileManDD.FieldSpec("8.2", "RECORD NETMAIL TRANSCRIPT?", "recordNetmailTranscript", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.21", "XMITS TILL ERROR MESSAGE", "xmitsTillErrorMessage", "NUMBER", "NETWORK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.22", "DNS AWARE", "dnsAware", "SET_OF_CODES", "NETWORK", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.23", "TCP/IP COMMUNICATIONS PROTOCOL", "tcpIpCommunicationsProtocol", "POINTER", "NETWORK", "3", "3.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.24", "TCP/IP TRANSMISSION SCRIPT", "tcpIpTransmissionScript", "POINTER", "NETWORK", "4", "4.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.25", "TCP/IP DEVICE", "tcpIpDevice", "STRING", "NETWORK", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "NETWORK - MAX LINES SEND", "networkMaxLinesSend", "NUMBER", "NETWORK-LIMIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.31", "NETWORK - MAX LINES RECEIVE", "networkMaxLinesReceive", "NUMBER", "NETWORK-LIMIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.32", "NETWORK - BLOCK SIZE RECEIVE", "networkBlockSizeReceive", "SET_OF_CODES", "NETWORK-LIMIT", "3", "", List.of("A:255", "B:512"), false));
    list.add(new FileManDD.FieldSpec("8.4", "DIRECTORY REQUEST FLAG", "directoryRequestFlag", "SET_OF_CODES", "8.4", "1", "", List.of("0:Requests will NOT be granted.", "1:Requests will be granted."), false));
    list.add(new FileManDD.FieldSpec("10", "IN-BASKET-PURGE DAYS", "inBasketPurgeDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "IN-BASKET-PURGE TYPE", "inBasketPurgeType", "SET_OF_CODES", ".15", "1", "", List.of("0:IN BASKET ONLY", "1:ALL BASKETS"), false));
    list.add(new FileManDD.FieldSpec("10.03", "DATE PURGE CUTOFF DAYS", "datePurgeCutoffDays", "NUMBER", ".18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "DATE PURGE GRACE PERIOD", "datePurgeGracePeriod", "NUMBER", ".18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "BACKGROUND FILER HANG TIME", "backgroundFilerHangTime", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "BACKGROUND FILER RUN FLAG", "backgroundFilerRunFlag", "SET_OF_CODES", "0", "16", "", List.of("1:STOP RUNNING", "0:OKAY TO RUN"), false));
    list.add(new FileManDD.FieldSpec("10.3", "BACKGROUND FILER RUN PRIORITY", "backgroundFilerRunPriority", "NUMBER", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "P-MESSAGE LINE LIMIT", "pMessageLineLimit", "NUMBER", ".16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "MAX DIGITS FOR MESSAGE NUMBER", "maxDigitsForMessageNumber", "NUMBER", ".17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FORWARD PRIORITY MAIL TO GROUP", "forwardPriorityMailToGroup", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "DROP OUT OF RESTRICTED GROUP", "dropOutOfRestrictedGroup", "SET_OF_CODES", "2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("23", "TITLE SOURCE", "titleSource", "SET_OF_CODES", "0", "11", "", List.of("S:SIGNATURE BLOCK TITLE", "T:TITLE"), false));
    list.add(new FileManDD.FieldSpec("31", "AUTO-FORWARD LIMITED?", "autoForwardLimited", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.1", "AUTO-FORWARD APPROVED SITE", "autoForwardApprovedSite", "MULTIPLE", "3.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.2", "AUTO-FORWARD WAIVER SITE", "autoForwardWaiverSite", "MULTIPLE", "3.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PREVENT MESSAGE RELAY?", "preventMessageRelay", "SET_OF_CODES", "4", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "MY DOMAINS", "myDomains", "MULTIPLE", "4.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LIMITED BROADCAST", "limitedBroadcast", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LIMITED BROADCAST DEFAULT", "limitedBroadcastDefault", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "NO-PURGE DAYS BUFFER (LOCAL)", "noPurgeDaysBufferLocal", "NUMBER", ".14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "FAX ENABLED", "faxEnabled", "SET_OF_CODES", "0", "19", "", List.of("0:no", "1:yes"), false));
    list.add(new FileManDD.FieldSpec("217", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "XUS", "17", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("241", "BACKGROUND MESSAGE DELIVERERS", "backgroundMessageDeliverers", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "BACKGROUND RESPONSE DELIVERERS", "backgroundResponseDeliverers", "STRING", "6", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(68);
    addFields_4_3_0(list);
    return new FileManDD.FileSchema("4.3", "MAILMAN SITE PARAMETERS", "^XMB(1,", List.copyOf(list));
  }

  private static void addFields_4_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TIME ZONE NAME", "timeZoneName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIFFERENTIAL", "differential", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_4_4_0(list);
    return new FileManDD.FileSchema("4.4", "MAILMAN TIME ZONE", "^XMB(4.4,", List.copyOf(list));
  }

  private static void addFields_4_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IDENTIFIER", "identifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PREPROCESSING LOGIC", "preprocessingLogic", "STRING", "1", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POSTPROCESSING LOGIC", "postprocessingLogic", "STRING", "2", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RECIPIENT", "recipient", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RECORD TYPE SELECTOR", "recordTypeSelector", "STRING", "4", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RECORD", "recordVal", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_4_5_0(list);
    return new FileManDD.FileSchema("4.5", "NETWORK TRANSACTION", "^XMB(4.5,", List.copyOf(list));
  }

  private static void addFields_4_501_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USE FLAG", "useFlag", "SET_OF_CODES", "0", "2", "", List.of("1:DO NOT USE", "0:USE"), false));
  }

  private static FileManDD.FileSchema buildSchema_4_501() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_4_501_0(list);
    return new FileManDD.FileSchema("4.501", "NETWORK SENDERS REJECTED", "^XMBX(4.501,", List.copyOf(list));
  }

  private static void addFields_4_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_4_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_4_6_0(list);
    return new FileManDD.FileSchema("4.6", "TRANSMISSION SCRIPT", "^XMB(4.6,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String forwardingAddress,
      Double retentionDays,
      String showMessagePreview,
      String askBasket,
      Double newMessagesForUser,
      String dateReinstatement,
      String localDeliveryFlag,
      String messageActionDefault,
      String showTitles,
      String priorityResponsesFlag,
      String priorityResponsesPrompt,
      String messageOrder,
      String lastMsgReceivedDateTime,
      String lastNewMsgNotifyDateTime,
      String messageReader,
      String messageReaderPrompt,
      String newMessagesDefaultOption,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "3.7",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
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
      if (forwardingAddress != null && !forwardingAddress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, forwardingAddress);
      if (retentionDays != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(retentionDays));
      if (showMessagePreview != null && !showMessagePreview.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, showMessagePreview);
      if (askBasket != null && !askBasket.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, askBasket);
      if (newMessagesForUser != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(newMessagesForUser));
      if (dateReinstatement != null && !dateReinstatement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dateReinstatement);
      if (localDeliveryFlag != null && !localDeliveryFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, localDeliveryFlag);
      if (messageActionDefault != null && !messageActionDefault.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, messageActionDefault);
      if (showTitles != null && !showTitles.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, showTitles);
      if (priorityResponsesFlag != null && !priorityResponsesFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, priorityResponsesFlag);
      if (priorityResponsesPrompt != null && !priorityResponsesPrompt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, priorityResponsesPrompt);
      if (messageOrder != null && !messageOrder.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, messageOrder);
      if (lastMsgReceivedDateTime != null && !lastMsgReceivedDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, lastMsgReceivedDateTime);
      if (lastNewMsgNotifyDateTime != null && !lastNewMsgNotifyDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, lastNewMsgNotifyDateTime);
      if (messageReader != null && !messageReader.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, messageReader);
      if (messageReaderPrompt != null && !messageReaderPrompt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, messageReaderPrompt);
      if (newMessagesDefaultOption != null && !newMessagesDefaultOption.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, newMessagesDefaultOption);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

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
 *   Prefix: VAQ | Name: PATIENT DATA EXCHANGE | ^DIC(9.4) IEN: 201 | Wave: 2
 *   Owned FileMan Files: 19 (19 with live ^DD schemas, 145 total ^DD fields) | Primary File: #394.71 (^VAT(394.71,)
 *   Mapped RPCs: 0 | MUMPS Routines: 188
 */
@Component(id = "vista-vaq-201")
public class VAQ201Entity extends EventSourcedEntity<VAQ201Entity.State, VAQ201Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("142.99:^GMT(142.99,", "394:^VAT(394,", "394.1:^VAT(394.1,", "394.2:^VAT(394.2,", "394.3:^VAT(394.3,", "394.4:^VAT(394.4,", "394.61:^VAT(394.61,", "394.62:^VAT(394.62,", "394.71:^VAT(394.71,", "394.72:^VAT(394.72,", "394.73:^VAT(394.73,", "394.81:^VAT(394.81,", "394.82:^VAT(394.82,", "394.83:^VAT(394.83,", "394.84:^VAT(394.84,", "394.85:^VAT(394.85,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "394.71";
  public static final int DD_FILES_TYPED = 19;
  public static final int DD_FIELDS_TYPED = 145;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("142.99", buildSchema_142_99());
    map.put("394", buildSchema_394());
    map.put("394.1", buildSchema_394_1());
    map.put("394.2", buildSchema_394_2());
    map.put("394.3", buildSchema_394_3());
    map.put("394.4", buildSchema_394_4());
    map.put("394.61", buildSchema_394_61());
    map.put("394.62", buildSchema_394_62());
    map.put("394.71", buildSchema_394_71());
    map.put("394.72", buildSchema_394_72());
    map.put("394.73", buildSchema_394_73());
    map.put("394.81", buildSchema_394_81());
    map.put("394.82", buildSchema_394_82());
    map.put("394.83", buildSchema_394_83());
    map.put("394.84", buildSchema_394_84());
    map.put("394.85", buildSchema_394_85());
    map.put("394.86", buildSchema_394_86());
    map.put("394.87", buildSchema_394_87());
    map.put("394.88", buildSchema_394_88());
    return Map.copyOf(map);
  }

  private static void addFields_142_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROMPT FOR ACTION PROFILE", "promptForActionProfile", "SET_OF_CODES", "0", "2", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".03", "INCLUDE COMMENTS FOR LABS", "includeCommentsForLabs", "SET_OF_CODES", "0", "3", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".04", "SPOOL DEVICE", "spoolDevice", "POINTER", "0", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INCLUDE BAR CODES ON ACT PROF", "includeBarCodesOnActProf", "SET_OF_CODES", "0", "5", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".06", "ERROR MESSAGE RECIPIENT", "errorMessageRecipient", "POINTER", "0", "6", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SHORT HS BY LOC COVERS", "shortHsByLocCovers", "SET_OF_CODES", "0", "7", "", List.of("N:No", "Y:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_142_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_142_99_0(list);
    return new FileManDD.FileSchema("142.99", "HEALTH SUMMARY PARAMETERS", "^GMT(142.99,", List.copyOf(list));
  }

  private static void addFields_394_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF REQUEST", "dateTimeOfRequest", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PDX REQUEST #", "pdxRequest", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT PDX #", "parentPdx", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT NAME", "patientName", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SOCIAL SECURITY #", "socialSecurity", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLAIM #", "claim", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PID", "pid", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PATIENT POINTER", "patientPointer", "POINTER", "0", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REQUESTOR DUZ", "requestorDuz", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "REQUESTOR NAME", "requestorName", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.7", "REQUESTOR FACILITY", "requestorFacility", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.9", "NETWORK ADDRESS", "networkAddress", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PDX CODE", "pdxCode", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PDX STATUS", "pdxStatus", "POINTER", "0", "12", "394.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "COMMENTS", "comments", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REMOTE MESSAGE ID", "remoteMessageId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOCAL MESSAGE ID", "localMessageId", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AUTHORIZER DUZ", "authorizerDuz", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "AUTHORIZER NAME", "authorizerName", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "AUTHORIZER FACILITY", "authorizerFacility", "STRING", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "PURGE", "purge", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_394() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_394_0(list);
    return new FileManDD.FileSchema("394", "*PDX TRANSACTION", "^VAT(394,", List.copyOf(list));
  }

  private static void addFields_394_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST #", "request", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTHORIZING FACILITY", "authorizingFacility", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME OF REPLY", "dateTimeOfReply", "POINTER", "0", "3", "394", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PHARMACY", "pharmacy", "WORD_PROCESSING", "PHA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAS", "mas", "WORD_PROCESSING", "MAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LABRATORY", "labratory", "WORD_PROCESSING", "LAB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RADIOLOGY", "radiology", "WORD_PROCESSING", "RAD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SURGERY", "surgery", "WORD_PROCESSING", "SUR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MEDICINE", "medicine", "WORD_PROCESSING", "MED", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MINIMUM", "minimum", "WORD_PROCESSING", "MIN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_394_1_0(list);
    return new FileManDD.FileSchema("394.1", "*PDX DATA", "^VAT(394.1,", List.copyOf(list));
  }

  private static void addFields_394_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LIFETIME OF PDX DATA", "lifetimeOfPdxData", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LIFETIME IN TRANSMIT QUEUE", "lifetimeInTransmitQueue", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PDX DOMAIN", "pdxDomain", "POINTER", "0", "4", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATION NUMBER", "stationNumber", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "STATION NAME", "stationName", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "WORK GROUP", "workGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_394_2_0(list);
    return new FileManDD.FileSchema("394.2", "*PDX PARAMETER", "^VAT(394.2,", List.copyOf(list));
  }

  private static void addFields_394_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_394_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_394_3_0(list);
    return new FileManDD.FileSchema("394.3", "*PDX STATUS", "^VAT(394.3,", List.copyOf(list));
  }

  private static void addFields_394_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCESSING DATE/TIME", "processingDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "POINTER", "0", "2", "394.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LOCAL DUZ", "localDuz", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "REMOTE DOMAIN", "remoteDomain", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT NAME", "patientName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT SSN", "patientSsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT POINTER", "patientPointer", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NAME_SSN", "nameSsn", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_394_4_0(list);
    return new FileManDD.FileSchema("394.4", "*PDX STATISTICS", "^VAT(394.4,", List.copyOf(list));
  }

  private static void addFields_394_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Transaction Number", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Current Status", "currentStatus", "POINTER", "0", "2", "394.85", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Patient Ptr", "patientPtr", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "Sensitive Patient", "sensitivePatient", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "Release Status", "releaseStatus", "POINTER", "0", "5", "394.85", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "Remote Transaction Number", "remoteTransactionNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "Remote Version Number", "remoteVersionNumber", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Patient's Name", "patientSName", "STRING", "QRY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Patient's SSN", "patientSSsn", "STRING", "QRY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "Patient's DOB", "patientSDob", "DATE_FM", "QRY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "Patient ID", "patientId", "STRING", "QRY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Date/Time of Request", "dateTimeOfRequest", "DATE_FM", "RQST1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "Requestor", "requestor", "STRING", "RQST1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Requesting Site", "requestingSite", "STRING", "RQST2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "Requesting Address", "requestingAddress", "STRING", "RQST2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "Encrypted", "encrypted", "SET_OF_CODES", "NCRPT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("41", "Encryption Method", "encryptionMethod", "POINTER", "NCRPT", "2", "394.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "Date/Time of Reply", "dateTimeOfReply", "DATE_FM", "ATHR1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "Authorizer", "authorizer", "STRING", "ATHR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "Authorizing Site", "authorizingSite", "STRING", "ATHR2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "Authorizing Address", "authorizingAddress", "STRING", "ATHR2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "Data in Notification", "dataInNotification", "SET_OF_CODES", "NTFY1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "Notify", "notify", "MULTIPLE", "NTFY2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "Data Segment", "dataSegment", "MULTIPLE", "SEG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "Purge", "purge", "SET_OF_CODES", "PRG", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "Comment", "comment", "WORD_PROCESSING", "CMNT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_394_61_0(list);
    return new FileManDD.FileSchema("394.61", "VAQ - TRANSACTION", "^VAT(394.61,", List.copyOf(list));
  }

  private static void addFields_394_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Data", "data", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Segment", "segment", "POINTER", "0", "2", "394.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "File Number", "fileNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "Field Number", "fieldNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "Display Ready", "displayReady", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "Value", "value", "STRING", "VAL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Identifier", "identifier", "STRING", "IDNT1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Sequence Number", "sequenceNumber", "NUMBER", "SQNCE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "Transaction Number", "transactionNumber", "POINTER", "TRNS", "1", "394.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "Displayable Segment", "displayableSegment", "WORD_PROCESSING", "DSP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_394_62_0(list);
    return new FileManDD.FileSchema("394.62", "VAQ - DATA", "^VAT(394.62,", List.copyOf(list));
  }

  private static void addFields_394_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Data Segment Name", "dataSegmentName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Abbreviation", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Extract Is Display Ready", "extractIsDisplayReady", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "Health Summary Component", "healthSummaryComponent", "POINTER", "0", "4", "142.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "Maximum Time Limit", "maximumTimeLimit", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "Maximum Occurrence Limit", "maximumOccurrenceLimit", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Extraction Method", "extractionMethod", "STRING", "XRTN", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Display Method", "displayMethod", "STRING", "DRTN", "E1,240", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_394_71_0(list);
    return new FileManDD.FileSchema("394.71", "VAQ - DATA SEGMENT", "^VAT(394.71,", List.copyOf(list));
  }

  private static void addFields_394_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Encryption Type", "encryptionType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "Encryption Method", "encryptionMethod", "STRING", "ECR", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Decryption Method", "decryptionMethod", "STRING", "DCR", "E1,240", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_394_72_0(list);
    return new FileManDD.FileSchema("394.72", "VAQ - ENCRYPTION METHOD", "^VAT(394.72,", List.copyOf(list));
  }

  private static void addFields_394_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Encrypt Field", "encryptField", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "File", "file", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Field", "field", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_394_73_0(list);
    return new FileManDD.FileSchema("394.73", "VAQ - ENCRYPTED FIELDS", "^VAT(394.73,", List.copyOf(list));
  }

  private static void addFields_394_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Facility", "facility", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Domain", "domain", "POINTER", "0", "2", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Lifetime of Data", "lifetimeOfData", "NUMBER", "LIFE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Encrypt Fields", "encryptFields", "SET_OF_CODES", "ECR", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "Encryption Method", "encryptionMethod", "POINTER", "ECR", "2", "394.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Default Time Limit", "defaultTimeLimit", "STRING", "LIMITS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "Default Occurrence Limit", "defaultOccurrenceLimit", "NUMBER", "LIMITS", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_394_81_0(list);
    return new FileManDD.FileSchema("394.81", "VAQ - PARAMETER", "^VAT(394.81,", List.copyOf(list));
  }

  private static void addFields_394_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Remote Facility", "remoteFacility", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Remote Domain", "remoteDomain", "POINTER", "0", "2", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Added By", "addedBy", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Date Added", "dateAdded", "DATE_FM", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_394_82_0(list);
    return new FileManDD.FileSchema("394.82", "VAQ - RELEASE GROUP", "^VAT(394.82,", List.copyOf(list));
  }

  private static void addFields_394_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Group Name", "groupName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Created By", "createdBy", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Date Created", "dateCreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Remote Facility", "remoteFacility", "MULTIPLE", "FAC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_394_83_0(list);
    return new FileManDD.FileSchema("394.83", "VAQ - OUTGOING GROUP", "^VAT(394.83,", List.copyOf(list));
  }

  private static void addFields_394_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Group Name", "groupName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Group Type", "groupType", "SET_OF_CODES", "0", "2", "", List.of("1:PUBLIC", "0:PRIVATE"), false));
    list.add(new FileManDD.FieldSpec(".03", "Created By", "createdBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "Date Created", "dateCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Data Segment", "dataSegment", "MULTIPLE", "SEG", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_394_84_0(list);
    return new FileManDD.FileSchema("394.84", "VAQ - SEGMENT GROUP", "^VAT(394.84,", List.copyOf(list));
  }

  private static void addFields_394_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Code", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Status", "status", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_394_85_0(list);
    return new FileManDD.FileSchema("394.85", "VAQ - STATUS", "^VAT(394.85,", List.copyOf(list));
  }

  private static void addFields_394_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Stub", "stub", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "Last Transaction", "lastTransaction", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Last Data", "lastData", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Last Encrypted Field", "lastEncryptedField", "NUMBER", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_394_86_0(list);
    return new FileManDD.FileSchema("394.86", "VAQ - AUTO-NUMBERING", "^VAT(394.86,", List.copyOf(list));
  }

  private static void addFields_394_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Date/Time of Work", "dateTimeOfWork", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Done By", "doneBy", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Work Done", "workDone", "POINTER", "0", "3", "394.88", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Patient Ptr", "patientPtr", "POINTER", "PAT", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "Patient's Name", "patientSName", "STRING", "PAT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "Patient's SSN", "patientSSsn", "STRING", "PAT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "Patient ID", "patientId", "STRING", "PAT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "Remote Facility", "remoteFacility", "STRING", "FAC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "Remote Domain", "remoteDomain", "STRING", "FAC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "Segment in Transaction", "segmentInTransaction", "MULTIPLE", "SGMNT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_394_87_0(list);
    return new FileManDD.FileSchema("394.87", "VAQ - WORKLOAD", "^VAT(394.87,", List.copyOf(list));
  }

  private static void addFields_394_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Work ID", "workId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Work", "work", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "Description", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_394_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_394_88_0(list);
    return new FileManDD.FileSchema("394.88", "VAQ - WORK", "^VAT(394.88,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(394.71) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dataSegmentName,
      String abbreviation,
      String extractIsDisplayReady,
      String healthSummaryComponent,
      String maximumTimeLimit,
      Double maximumOccurrenceLimit,
      String extractionMethod,
      String displayMethod,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "394.71",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("XRTN", ""), "E1,240"),
          FileManDD.extractPiece(rawNodes.getOrDefault("DRTN", ""), "E1,240"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dataSegmentName != null && !dataSegmentName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dataSegmentName);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (extractIsDisplayReady != null && !extractIsDisplayReady.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, extractIsDisplayReady);
      if (healthSummaryComponent != null && !healthSummaryComponent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, healthSummaryComponent);
      if (maximumTimeLimit != null && !maximumTimeLimit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, maximumTimeLimit);
      if (maximumOccurrenceLimit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(maximumOccurrenceLimit));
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
      return new State(id, "VAQ", 201, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("vaq-201-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("vaq-201-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("vaq-201-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public VAQ201Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: RT | Name: RECORD TRACKING | ^DIC(9.4) IEN: 72 | Wave: 2
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 317 total ^DD fields) | Primary File: #190.3 (^RTV(190.3,)
 *   Mapped RPCs: 0 | MUMPS Routines: 151
 */
@Component(id = "vista-rt-72")
public class RT72Entity extends EventSourcedEntity<RT72Entity.State, RT72Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("190:^RT(", "190.1:^RTV(190.1,", "190.2:^RTV(190.2,", "190.3:^RTV(190.3,", "194.2:^RTV(194.2,", "194.4:^DIC(194.4,", "194.5:^DIC(194.5,", "195.1:^DIC(195.1,", "195.2:^DIC(195.2,", "195.3:^DIC(195.3,", "195.4:^DIC(195.4,", "195.6:^DIC(195.6,", "195.9:^RTV(195.9,", "44:^SC(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "190.3";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 317;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("190", buildSchema_190());
    map.put("190.1", buildSchema_190_1());
    map.put("190.2", buildSchema_190_2());
    map.put("190.3", buildSchema_190_3());
    map.put("194.2", buildSchema_194_2());
    map.put("194.4", buildSchema_194_4());
    map.put("194.5", buildSchema_194_5());
    map.put("195.1", buildSchema_195_1());
    map.put("195.2", buildSchema_195_2());
    map.put("195.3", buildSchema_195_3());
    map.put("195.4", buildSchema_195_4());
    map.put("195.6", buildSchema_195_6());
    map.put("195.9", buildSchema_195_9());
    map.put("44", buildSchema_44());
    return Map.copyOf(map);
  }

  private static void addFields_190_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "RECORD NUMBER", "recordNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ASSOCIATED ENTITY OR ITEM", "associatedEntityOrItem", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SITE NUMBER", "siteNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF RECORD", "typeOfRecord", "POINTER", "0", "3", "195.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "APPLICATION", "application", "POINTER", "0", "4", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PARENT RECORD", "parentRecord", "POINTER", "0", "5", "190", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HOME LOCATION", "homeLocation", "POINTER", "0", "6", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "VOLUME NUMBER", "volumeNumber", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "BARCODE LAST PRINTED", "barcodeLastPrinted", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PATIENT FILE POINTER", "patientFilePointer", "POINTER", "0", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REASON NOT TO RETIRE RECORD", "reasonNotToRetireRecord", "SET_OF_CODES", "0", "11", "", List.of("t:TEACHING", "r:TUMOR REGISTRY", "o:OK TO RETIRE"), false));
    list.add(new FileManDD.FieldSpec("12", "CONTENT DESCRIPTOR", "contentDescriptor", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOOSE FILING INDICATOR", "looseFilingIndicator", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TEMPORARY COMMENT", "temporaryComment", "STRING", "COMMENT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ASSOCIATED REQUEST", "associatedRequest", "POINTER", "CL", "1", "190.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "ASSOCIATED MOVEMENT", "associatedMovement", "POINTER", "CL", "2", "190.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "CURRENT BORROWER/FILE ROOM", "currentBorrowerFileRoom", "POINTER", "CL", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("106", "DATE/TIME CHARGED TO BORROWER", "dateTimeChargedToBorrower", "DATE_FM", "CL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "USER THAT CHARGED RECORD", "userThatChargedRecord", "POINTER", "CL", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "CL", "8", "195.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASSOCIATED BORROWER", "associatedBorrower", "POINTER", "CL", "14", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "LAST TIME SELECTED BY BARCODE?", "lastTimeSelectedByBarcode", "SET_OF_CODES", "CL", "15", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("200", "# DAYS CHARGED TO BORROWER", "daysChargedToBorrower", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "DAYS OVERDUE", "daysOverdue", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "NUMBER OF MOVEMENTS ON FILE", "numberOfMovementsOnFile", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "OLD BARCODE", "oldBarcode", "STRING", "OLDBC", "E1,45", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_190() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_190_0(list);
    return new FileManDD.FileSchema("190", "RECORDS", "^RT(", List.copyOf(list));
  }

  private static void addFields_190_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "190", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME REQUESTED", "dateTimeRequested", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER REQUESTING RECORD", "userRequestingRecord", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME RECORD NEEDED", "dateTimeRecordNeeded", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "REQUESTOR", "requestor", "POINTER", "0", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "REQUEST STATUS", "requestStatus", "SET_OF_CODES", "0", "6", "", List.of("c:CHARGED", "x:CANCELLED", "r:REQUESTED", "n:NOT FILLABLE"), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME CURRENT STATUS", "dateTimeCurrentStatus", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "USER RESPONSIBLE FOR STATUS", "userResponsibleForStatus", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CANCEL REASON", "cancelReason", "POINTER", "0", "9", "195.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PULL LIST", "pullList", "POINTER", "0", "10", "194.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PARENT REQUEST", "parentRequest", "POINTER", "0", "11", "190.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "INSTITUTION OF REQUESTOR", "institutionOfRequestor", "POINTER", "0", "12", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DATE REQUEST LAST PRINTED", "dateRequestLastPrinted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ASSOCIATED REQUESTOR", "associatedRequestor", "POINTER", "0", "14", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "COMMENT", "comment", "STRING", "COMMENT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "ELAPSED TIME TO CURRENT STATUS", "elapsedTimeToCurrentStatus", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_190_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_190_1_0(list);
    return new FileManDD.FileSchema("190.1", "REQUESTED RECORDS", "^RTV(190.1,", List.copyOf(list));
  }

  private static void addFields_190_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "190", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME ENTERED AS MISSING", "dateTimeEnteredAsMissing", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("f:FOUND", "m:MISSING", "s:FOUND/SUPERVISOR APPROVAL PENDING"), true));
    list.add(new FileManDD.FieldSpec("5", "WHERE WAS RECORD FOUND?", "whereWasRecordFound", "POINTER", "0", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME RECORD FOUND", "dateTimeRecordFound", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REASON RECORD WAS MISSING", "reasonRecordWasMissing", "POINTER", "0", "7", "195.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "USER WHO ENTERED AS FOUND", "userWhoEnteredAsFound", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "APPROVING SUPERVISOR", "approvingSupervisor", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE FINDING APPROVED", "dateFindingApproved", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SUPERVISOR COMMENTS", "supervisorComments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "USER COMMENTS", "userComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_190_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_190_2_0(list);
    return new FileManDD.FileSchema("190.2", "MISSING RECORDS", "^RTV(190.2,", List.copyOf(list));
  }

  private static void addFields_190_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "190", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME RECORD WAS REQUESTED", "dateTimeRecordWasRequested", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER THAT REQUESTED RECORD", "userThatRequestedRecord", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME RECORD WAS NEEDED", "dateTimeRecordWasNeeded", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BORROWER", "borrower", "POINTER", "0", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CHARGED TO BORROWER", "dateTimeChargedToBorrower", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER THAT CHARGED RECORD", "userThatChargedRecord", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "0", "8", "195.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "DATE/TIME OF NEXT MOVEMENT", "dateTimeOfNextMovement", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USER RESPON FOR NEXT MOVEMENT", "userResponForNextMovement", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ASSOCIATED BORROWER", "associatedBorrower", "POINTER", "0", "14", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SELECTION BY BARCODE?", "selectionByBarcode", "SET_OF_CODES", "0", "15", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("200", "# DAYS CHARGED TO MOVEMENT", "daysChargedToMovement", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_190_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_190_3_0(list);
    return new FileManDD.FileSchema("190.3", "RECORD MOVEMENT HISTORY", "^RTV(190.3,", List.copyOf(list));
  }

  private static void addFields_194_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PULL LIST", "pullList", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE RECORDS NEEDED", "dateRecordsNeeded", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "USER ENTERING REQUEST", "userEnteringRequest", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RECORD TYPE RESTRICTION", "recordTypeRestriction", "POINTER", "0", "4", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BORROWER", "borrower", "POINTER", "0", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PULL LIST STATUS", "pullListStatus", "SET_OF_CODES", "0", "6", "", List.of("c:CHARGED", "x:CANCELLED", "r:REQUESTED"), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME CURRENT STATUS", "dateTimeCurrentStatus", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "USER RESPONSIBLE FOR STATUS", "userResponsibleForStatus", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CANCEL REASON", "cancelReason", "POINTER", "0", "9", "195.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TYPE OF LIST", "typeOfList", "SET_OF_CODES", "0", "10", "", List.of("1:SCHEDULING", "2:ADHOC", "3:RECORD RETIREMENT"), false));
    list.add(new FileManDD.FieldSpec("11", "VOLUMES REQUESTED", "volumesRequested", "SET_OF_CODES", "0", "11", "", List.of("A:ALL VOLUMES", "L:LATEST VOLUME"), false));
    list.add(new FileManDD.FieldSpec("12", "INSTITUTION OF BORROWER", "institutionOfBorrower", "POINTER", "0", "12", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DATE/TIME PULL LIST PRINTED", "dateTimePullListPrinted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE/TIME LAST UPDATED", "dateTimeLastUpdated", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "APPLICATION", "application", "POINTER", "0", "15", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "HOLDING AREA", "holdingArea", "POINTER", "0", "16", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_194_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_194_2_0(list);
    return new FileManDD.FileSchema("194.2", "PULL LIST", "^RTV(194.2,", List.copyOf(list));
  }

  private static void addFields_194_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NUMBER OF ROWS IN FORMAT", "numberOfRowsInFormat", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "3", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF LABEL", "typeOfLabel", "SET_OF_CODES", "0", "4", "", List.of("r:RECORD", "b:BORROWER", "q:REQUEST"), false));
    list.add(new FileManDD.FieldSpec("50", "PRINT FIELDS", "printFields", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "COMPILED LOGIC", "compiledLogic", "WORD_PROCESSING", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_194_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_194_4_0(list);
    return new FileManDD.FileSchema("194.4", "LABEL FORMAT", "^DIC(194.4,", List.copyOf(list));
  }

  private static void addFields_194_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT FIELD", "printField", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF LABEL", "typeOfLabel", "SET_OF_CODES", "0", "2", "", List.of("r:RECORD or REQUEST", "a:ALL", "q:REQUEST", "b:BORROWER"), true));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT TITLE", "defaultTitle", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEST VALUE", "testValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INTERNAL VARIABLE", "internalVariable", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BARCODED FIELD", "barcodedField", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "PARENT FILE", "parentFile", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MUMPS CODE TO SET VARIABLE", "mumpsCodeToSetVariable", "STRING", "E", "E1,240", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_194_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_194_5_0(list);
    return new FileManDD.FileSchema("194.5", "LABEL PRINT FIELD", "^DIC(194.5,", List.copyOf(list));
  }

  private static void addFields_195_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION", "application", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "0", "2", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BORROWER BARCODE FORMAT", "borrowerBarcodeFormat", "POINTER", "0", "3", "194.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FILE ROOM STAFF KEY", "fileRoomStaffKey", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILE ROOM SUPERVISOR KEY", "fileRoomSupervisorKey", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ENTITY DISPLAY HEADER", "entityDisplayHeader", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT RECORD CREATION TYPE", "defaultRecordCreationType", "POINTER", "0", "10", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MISSING RECORD MAIL GROUP", "missingRecordMailGroup", "POINTER", "0", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CLINIC REQUESTS MAIL GROUP", "clinicRequestsMailGroup", "POINTER", "0", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CANCELATION BULLETIN", "cancelationBulletin", "SET_OF_CODES", "2", "1", "", List.of("0:NOTHING", "1:BULLETIN", "2:DEVICE", "3:BOTH"), false));
    list.add(new FileManDD.FieldSpec("22", "CANCELATION MAIL GROUP", "cancelationMailGroup", "POINTER", "2", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TERMINATED BORROWERS", "terminatedBorrowers", "SET_OF_CODES", "2", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "CANCEL REQUESTS", "cancelRequests", "SET_OF_CODES", "2", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "OK TO RETIRE RECORDS?", "okToRetireRecords", "SET_OF_CODES", "2", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "ENTITY SELECT PROMPT", "entitySelectPrompt", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "BORROWER SELECT PROMPT", "borrowerSelectPrompt", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "EXCLUDE INPATIENTS", "excludeInpatients", "SET_OF_CODES", "4", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "DEFAULT SCHEDULED ADMISSIONS", "defaultScheduledAdmissions", "POINTER", "4", "2", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CREATE RECORDS-CLINIC REQUESTS", "createRecordsClinicRequests", "SET_OF_CODES", "4", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "DEFAULT RETIREMENT BORROWER", "defaultRetirementBorrower", "POINTER", "4", "4", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT PERPETUAL RECORD", "defaultPerpetualRecord", "POINTER", "4", "5", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "PROFILE/REPORT HEADER", "profileReportHeader", "STRING", "HD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INSTITUTION", "institution", "MULTIPLE", "INST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "BORROWER FILE PARAMETERS", "borrowerFileParameters", "MULTIPLE", "BOR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "MAS RECORDS NEEDED BY CLINICS", "masRecordsNeededByClinics", "MULTIPLE", "MAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "*EXCLUDE COLLATERAL REQUESTS", "excludeCollateralRequests", "SET_OF_CODES", "CL EX", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("162", "*EXCLUDE C&P REQUESTS", "excludeCPRequests", "SET_OF_CODES", "CL EX", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("165", "EXCLUDE APPOINTMENT TYPES", "excludeAppointmentTypes", "MULTIPLE", "EXCLUDE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "RAD FOLDERS NEEDED BY CLINICS", "radFoldersNeededByClinics", "MULTIPLE", "RAD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ENTITY FILE", "entityFile", "MULTIPLE", "ENTITY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_195_1_0(list);
    return new FileManDD.FileSchema("195.1", "RECORD TRACKING APPLICATION", "^DIC(195.1,", List.copyOf(list));
  }

  private static void addFields_195_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "3", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INQUIRY DISPLAY ORDER", "inquiryDisplayOrder", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "RECORD LABEL FORMAT", "recordLabelFormat", "POINTER", "0", "5", "194.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEST NOTICE FORMAT", "requestNoticeFormat", "POINTER", "0", "6", "194.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CONTROL OF FINDING RECORDS", "controlOfFindingRecords", "SET_OF_CODES", "0", "7", "", List.of("f:FILE ROOM SUPERVISOR ONLY!", "a:ANY USER"), false));
    list.add(new FileManDD.FieldSpec("8", "REQUEST PURGE CUTOFF (days)", "requestPurgeCutoffDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PENDING REQUEST CUTOFF (days)", "pendingRequestCutoffDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PULL LIST PURGE CUTOFF (days)", "pullListPurgeCutoffDays", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "OVERDUE RECORD CUTOFF (days)", "overdueRecordCutoffDays", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "BARCODE RENEWAL CUTOFF (days)", "barcodeRenewalCutoffDays", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "# PREVIOUS MOVEMENTS TO RETAIN", "previousMovementsToRetain", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CURRENT BORR REQUEST TIME MIN.", "currentBorrRequestTimeMin", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CAN RECORD BE REQUESTED?", "canRecordBeRequested", "SET_OF_CODES", "0", "14", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "IS RECORD TEMPORARY?", "isRecordTemporary", "SET_OF_CODES", "0", "15", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "ASK FOR CONTENT DESCRIPTOR?", "askForContentDescriptor", "SET_OF_CODES", "0", "16", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "MULTIPLE VOLUMES ALLOWED?", "multipleVolumesAllowed", "SET_OF_CODES", "0", "17", "", List.of("y:YES", "n:NO"), true));
    list.add(new FileManDD.FieldSpec("18", "OK TO PURGE DATA?", "okToPurgeData", "SET_OF_CODES", "0", "18", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "RETIRE RECORD CUTOFF (days)", "retireRecordCutoffDays", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PENDING CHECK-IN CUTOFF (days)", "pendingCheckInCutoffDays", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "OK TO RETIRE RECORDS?", "okToRetireRecords", "SET_OF_CODES", "1", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "LINKED RECORDS", "linkedRecords", "MULTIPLE", "LINKED", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ALLOWABLE FILE ROOMS", "allowableFileRooms", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_195_2_0(list);
    return new FileManDD.FileSchema("195.2", "RECORD TYPES", "^DIC(195.2,", List.copyOf(list));
  }

  private static void addFields_195_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY MESSAGE", "displayMessage", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "3", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "INCLUDE ON OVERDUE REPORT", "includeOnOverdueReport", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_195_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_195_3_0(list);
    return new FileManDD.FileSchema("195.3", "RECORD MOVEMENT TYPES", "^DIC(195.3,", List.copyOf(list));
  }

  private static void addFields_195_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUEUE THRESHOLD", "queueThreshold", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NULL QUEUING DEVICE", "nullQueuingDevice", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPERATING CONDITIONS", "operatingConditions", "SET_OF_CODES", "0", "4", "", List.of("n:NORMAL", "e:EMERGENCY(NORMAL COMPUTER DOWN)"), true));
    list.add(new FileManDD.FieldSpec("5", "BATCH RECORD,XRAY REQUESTS", "batchRecordXrayRequests", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "BATCH REQUESTS CUTOFF (days)", "batchRequestsCutoffDays", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OK TO PURGE REQUESTS?", "okToPurgeRequests", "SET_OF_CODES", "0", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "OK TO PURGE PULL LISTS?", "okToPurgePullLists", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "OK TO PURGE MOVEMENT LOGS?", "okToPurgeMovementLogs", "SET_OF_CODES", "0", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "LABEL PRINTER COOLER", "labelPrinterCooler", "NUMBER", "COOL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INSTITUTION/STATION NUMBER", "institutionStationNumber", "STRING", "SITE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MAS INTERFACE STATUS", "masInterfaceStatus", "SET_OF_CODES", "UP", "1", "", List.of("0:DOWN", "1:UP"), false));
    list.add(new FileManDD.FieldSpec("101", "MAS TRACKING APPLICATION", "masTrackingApplication", "POINTER", "MAS", "1", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "RECORD TYPE FOR MEDICAL FOLDER", "recordTypeForMedicalFolder", "POINTER", "MAS", "2", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "RADIOLOGY INTERFACE STATUS", "radiologyInterfaceStatus", "SET_OF_CODES", "UP", "2", "", List.of("0:DOWN", "1:UP"), false));
    list.add(new FileManDD.FieldSpec("201", "RADIOLOGY TRACKING APPLICATION", "radiologyTrackingApplication", "POINTER", "RAD", "1", "195.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "RECORD TYPE FOR MASTER JACKET", "recordTypeForMasterJacket", "POINTER", "RAD", "2", "195.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_195_4_0(list);
    return new FileManDD.FileSchema("195.4", "RECORD TRACKING SYSTEM PARAMETERS", "^DIC(195.4,", List.copyOf(list));
  }

  private static void addFields_195_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF REASON", "typeOfReason", "SET_OF_CODES", "0", "2", "", List.of("c:CANCEL REQUEST", "m:MISSING RECORD", "g:GENERAL"), true));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "3", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_195_6_0(list);
    return new FileManDD.FileSchema("195.6", "REASONS", "^DIC(195.6,", List.copyOf(list));
  }

  private static void addFields_195_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HOSPITAL LOCATION FILE POINTER", "hospitalLocationFilePointer", "POINTER", "0", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "3", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "RECORD BARCODE PRINTER", "recordBarcodePrinter", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REQUEST NOTICE PRINTER", "requestNoticePrinter", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MANAGEMENT REPORT PRINTER", "managementReportPrinter", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PHONE/LOCATION COMBO", "phoneLocationCombo", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PHONE #", "phone", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LOCATION/ROOM#", "locationRoom", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "BORROWING PRIVILEGES", "borrowingPrivileges", "SET_OF_CODES", "0", "10", "", List.of("n:NORMAL", "i:INACTIVATED", "r:REVOKED"), false));
    list.add(new FileManDD.FieldSpec("11", "RECORD SORT", "recordSort", "SET_OF_CODES", "0", "11", "", List.of("a:ALPHA", "t:TERMINAL DIGITS"), false));
    list.add(new FileManDD.FieldSpec("12", "REQUESTS FOR WHICH BORROWER?", "requestsForWhichBorrower", "POINTER", "0", "12", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "HOSPITAL LOCATION TYPE", "hospitalLocationType", "SET_OF_CODES", "0", "13", "", List.of("C:CLINIC", "F:FILE AREA", "I:IMAGING", "M:MODULE", "N:NON-CLINIC STOP", "W:WARD", "Z:OTHER"), false));
    list.add(new FileManDD.FieldSpec("14", "ARE RECORDS REQUIRED?", "areRecordsRequired", "SET_OF_CODES", "0", "14", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "ACTION IF HOME IS DIFFERENT", "actionIfHomeIsDifferent", "SET_OF_CODES", "0", "15", "", List.of("n:NO ACTION", "a:AUTOMATICALLY CHANGE", "q:QUESTION USER ABOUT CHANGE", "d:DISPLAY WARNING ONLY"), false));
    list.add(new FileManDD.FieldSpec("21", "DOMAIN FILE POINTER", "domainFilePointer", "POINTER", "1", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REMOTE MAIL GROUP", "remoteMailGroup", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "MAIL ROUTING SYMBOL", "mailRoutingSymbol", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "RECORDS NEEDED BY LOCATION", "recordsNeededByLocation", "MULTIPLE", "RECS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "WHICH SECURITY KEY IS NEEDED?", "whichSecurityKeyIsNeeded", "STRING", "KEY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INPUT DEVICES", "inputDevices", "MULTIPLE", "DEV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "NO. OF RECORDS CHARGED", "noOfRecordsCharged", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "SYNONYMS", "synonyms", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "SCHEDULED ADMISSION BORROWER", "scheduledAdmissionBorrower", "SET_OF_CODES", "ADM", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("172", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "ADM", "2", "45.7", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_195_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_195_9_0(list);
    return new FileManDD.FileSchema("195.9", "BORROWERS/FILE AREAS", "^RTV(195.9,", List.copyOf(list));
  }

  private static void addFields_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("C:CLINIC", "M:MODULE", "W:WARD", "Z:OTHER LOCATION", "N:NON-CLINIC STOP", "F:FILE AREA", "I:IMAGING", "OR:OPERATING ROOM"), true));
    list.add(new FileManDD.FieldSpec("2.1", "TYPE EXTENSION", "typeExtension", "POINTER", "0", "22", "40.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DIVISION", "division", "POINTER", "0", "15", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MODULE", "module", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT DEVICE", "defaultDevice", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DISPOSITION ACTION", "dispositionAction", "SET_OF_CODES", "0", "10", "", List.of("0:NONE", "1:APPOINTMENT REC REQ", "2:SCHEDULING"), false));
    list.add(new FileManDD.FieldSpec("7", "VISIT LOCATION", "visitLocation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STOP CODE NUMBER", "stopCodeNumber", "POINTER", "0", "7", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "PRV. YEAR STOP CODE", "prvYearStopCode", "POINTER", "OC", "1", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERVICE", "service", "SET_OF_CODES", "0", "8", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "R:REHAB MEDICINE", "N:NEUROLOGY", "0:NONE", "D:DENTAL"), true));
    list.add(new FileManDD.FieldSpec("9.1", "IS THIS A PBSP CLINIC?", "isThisAPbspClinic", "SET_OF_CODES", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "20", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PHYSICAL LOCATION", "physicalLocation", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*OKC A", "okcA", "STRING", ".901", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*OKC B", "okcB", "STRING", ".901", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SPECIAL AMIS STOP", "specialAmisStop", "SET_OF_CODES", "0", "12", "", List.of("10:MENTAL HYGEINE", "11:DAY TREATMENT", "12:DAY HOSPITAL", "13:DRUG DEPENDANCE", "14:ALCOHOL TREATMENT", "15:EMERGENCY UNIT", "16:EMPLOYEE HEALTH"), false));
    list.add(new FileManDD.FieldSpec("15", "CATEGORY OF VISIT", "categoryOfVisit", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DEFAULT PROVIDER", "defaultProvider", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROHIBITED TERMINAL", "prohibitedTerminal", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "E-CHECKIN ALLOWED", "eCheckinAllowed", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("21", "PRE-CHECKIN ALLOWED", "preCheckinAllowed", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("23", "AGENCY", "agency", "POINTER", "0", "23", "4.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ASK FOR CHECK IN/OUT TIME", "askForCheckInOutTime", "SET_OF_CODES", "0", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("29", "*CLINIC SERVICES RESOURCE", "clinicServicesResource", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "WORKLOAD VALIDATION AT CHK OUT", "workloadValidationAtChkOut", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "CLINIC GROUP (REPORTS)", "clinicGroupReports", "POINTER", "0", "31", "409.67", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "WARD LOCATION FILE POINTER", "wardLocationFilePointer", "POINTER", "42", "1", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "OCCASION OF SERVICE CLINIC?", "occasionOfServiceClinic", "SET_OF_CODES", "OOS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.02", "OOS CALLING PACKAGE", "oosCallingPackage", "POINTER", "OOS", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PATIENT FRIENDLY NAME", "patientFriendlyName", "STRING", "PA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DIRECT PATIENT SCHEDULING?", "directPatientScheduling", "SET_OF_CODES", "PA", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("62", "DISPLAY CLIN APPT TO PATIENTS?", "displayClinApptToPatients", "SET_OF_CODES", "PA", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("63", "VETERAN SELF-CANCEL?", "veteranSelfCancel", "SET_OF_CODES", "PA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TELEPHONE", "telephone", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TELEPHONE EXTENSION", "telephoneExtension", "STRING", "99.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ASSOCIATED LOCATION TYPES", "associatedLocationTypes", "MULTIPLE", "LOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "PBSP ID", "pbspId", "STRING", "PBSP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "SECONDARY SUBSPECIALTY", "secondarySubspecialty", "MULTIPLE", "301", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "TERTIARY SUBSPECIALTY", "tertiarySubspecialty", "MULTIPLE", "302", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1900", "APPOINTMENT", "appointment", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "CANCEL DATE/TIME BEGIN", "cancelDateTimeBegin", "MULTIPLE", "SDCAN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1902", "FULL DAY CANCEL", "fullDayCancel", "MULTIPLE", "FULL DAY CANCEL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1906", "CHART CHECK", "chartCheck", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1910", "SPECIAL INSTRUCTIONS", "specialInstructions", "MULTIPLE", "SI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1912", "LENGTH OF APP'T", "lengthOfAppT", "NUMBER", "SL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1913", "VARIABLE APP'NTMENT LENGTH", "variableAppNtmentLength", "SET_OF_CODES", "SL", "2", "", List.of("V:YES, VARIABLE LENGTH"), false));
    list.add(new FileManDD.FieldSpec("1914", "HOUR CLINIC DISPLAY BEGINS", "hourClinicDisplayBegins", "NUMBER", "SL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1915", "HOLD SC SLOTS UNTIL # OF DAYS", "holdScSlotsUntilOfDays", "NUMBER", "SL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1916", "PRINCIPAL CLINIC", "principalClinic", "POINTER", "SL", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1917", "DISPLAY INCREMENTS PER HOUR", "displayIncrementsPerHour", "SET_OF_CODES", "SL", "6", "", List.of("1:60-MIN", "2:30-MIN", "4:15-MIN", "3:20-MIN", "6:10-MIN"), true));
    list.add(new FileManDD.FieldSpec("1918", "OVERBOOKS/DAY MAXIMUM", "overbooksDayMaximum", "NUMBER", "SL", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1918.5", "SCHEDULE ON HOLIDAYS?", "scheduleOnHolidays", "SET_OF_CODES", "SL", "8", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("1919", "COPIES", "copies", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920", "AVAILABILITY", "availability", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920.9", "AVAILABILITY FLAG", "availabilityFlag", "DATE_FM", "STT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921", "PATTERN", "pattern", "MULTIPLE", "ST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921.5", "SPECIAL PATTERN", "specialPattern", "MULTIPLE", "OST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1922", "SUNDAY TEMPLATE", "sundayTemplate", "MULTIPLE", "T0", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1923", "MONDAY TEMPLATE", "mondayTemplate", "MULTIPLE", "T1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1924", "TUESDAY TEMPLATE", "tuesdayTemplate", "MULTIPLE", "T2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1925", "WEDNESDAY TEMPLATE", "wednesdayTemplate", "MULTIPLE", "T3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1926", "THURSDAY TEMPLATE", "thursdayTemplate", "MULTIPLE", "T4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1927", "FRIDAY TEMPLATE", "fridayTemplate", "MULTIPLE", "T5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1928", "SATURDAY TEMPLATE", "saturdayTemplate", "MULTIPLE", "T6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2000", "REQUIRE X-RAY FILMS?", "requireXRayFilms", "SET_OF_CODES", "RAD", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2000.5", "REQUIRE ACTION PROFILES?", "requireActionProfiles", "SET_OF_CODES", "PS", "1", "", List.of("0:YES", "1:NO"), true));
    list.add(new FileManDD.FieldSpec("2001", "ALLOWABLE CONSECUTIVE NO-SHOWS", "allowableConsecutiveNoShows", "NUMBER", "SDP", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "MAX # DAYS FOR FUTURE BOOKING", "maxDaysForFutureBooking", "NUMBER", "SDP", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "START TIME FOR AUTO REBOOK", "startTimeForAutoRebook", "NUMBER", "SDP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2004", "COLLATERAL VISITS? (Y OR N)", "collateralVisitsYOrN", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2005", "MAX # DAYS FOR AUTO-REBOOK", "maxDaysForAutoRebook", "NUMBER", "SDP", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2006", "*RECORD TRACKING COMMUNICATION", "recordTrackingCommunication", "SET_OF_CODES", "R", "1", "", List.of("M:MESSAGE", "N:NOTICE"), false));
    list.add(new FileManDD.FieldSpec("2007", "*COMMUNICATION FORMAT", "communicationFormat", "STRING", "R", "2", "", List.of(), false));
  }

  private static void addFields_44_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2008", "*RECORD REQUEST DEVICE", "recordRequestDevice", "STRING", "R", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "*RT AT HOME RETREIVER", "rtAtHomeRetreiver", "POINTER", "R", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2010", "*RT NOT AT HOME RETREIVER", "rtNotAtHomeRetreiver", "POINTER", "R", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2011", "*RECORD REQUEST PRIORITY", "recordRequestPriority", "NUMBER", "DT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2012", "*RECORD APPOINTMENT STATUS", "recordAppointmentStatus", "SET_OF_CODES", "DT", "2", "", List.of("1:ASK APPOINTMENT DATE", "0:DON'T ASK APPOINTMENT DATE"), false));
    list.add(new FileManDD.FieldSpec("2500", "PROHIBIT ACCESS TO CLINIC?", "prohibitAccessToClinic", "SET_OF_CODES", "SDPROT", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2501", "PRIVILEGED USER", "privilegedUser", "MULTIPLE", "SDPRIV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2502", "NON-COUNT CLINIC? (Y OR N)", "nonCountClinicYOrN", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2502.5", "INCLUDE ON FILE ROOM LISTS?", "includeOnFileRoomLists", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2503", "CREDIT STOP CODE", "creditStopCode", "POINTER", "0", "18", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2503.1", "PRV. YEAR CREDIT STOP CODE", "prvYearCreditStopCode", "POINTER", "OC", "2", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2504", "CLINIC MEETS AT THIS FACILITY?", "clinicMeetsAtThisFacility", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2505", "INACTIVATE DATE", "inactivateDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2506", "REACTIVATE DATE", "reactivateDate", "DATE_FM", "I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2507", "DEFAULT APPOINTMENT TYPE", "defaultAppointmentType", "POINTER", "AT", "1", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2508", "NO SHOW LETTER", "noShowLetter", "POINTER", "LTR", "1", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2509", "PRE-APPOINTMENT LETTER", "preAppointmentLetter", "POINTER", "LTR", "2", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2510", "CLINIC CANCELLATION LETTER", "clinicCancellationLetter", "POINTER", "LTR", "3", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2511", "APPT. CANCELLATION LETTER", "apptCancellationLetter", "POINTER", "LTR", "4", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2600", "PROVIDER", "provider", "MULTIPLE", "PR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2700", "DIAGNOSIS", "diagnosis", "MULTIPLE", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2800", "TEAM POSITIONS", "teamPositions", "MULTIPLE", "PCMM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2801", "DEFAULT TO PC PRACTITIONER?", "defaultToPcPractitioner", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2802", "ADMINISTER INPATIENT MEDS?", "administerInpatientMeds", "SET_OF_CODES", "0", "25", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2900", "CLINIC HASH", "clinicHash", "STRING", "HASH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2901", "CLINIC HASH DATE/TIME", "clinicHashDateTime", "DATE_FM", "HASH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22900", "AUTOFINISH RX SITE", "autofinishRxSite", "POINTER", "AFRXSITE", "1", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("22901", "AUTOFINISH CLINIC PRINTER", "autofinishClinicPrinter", "POINTER", "AFRXCLINPRNT", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("648009", "EXCLUDE ON INELIGIBLE SCREEN?", "excludeOnIneligibleScreen", "SET_OF_CODES", "648009", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("999999", "ON MUMPS TALK SYSTEM?", "onMumpsTalkSystem", "SET_OF_CODES", "0", "30", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(110);
    addFields_44_0(list);
    addFields_44_1(list);
    return new FileManDD.FileSchema("44", "HOSPITAL LOCATION", "^SC(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(190.3) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String dateTimeRecordWasRequested,
      String userThatRequestedRecord,
      String dateTimeRecordWasNeeded,
      String borrower,
      String dateTimeChargedToBorrower,
      String userThatChargedRecord,
      String typeOfMovement,
      String dateTimeOfNextMovement,
      String userResponForNextMovement,
      String associatedBorrower,
      String selectionByBarcode,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "190.3",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (dateTimeRecordWasRequested != null && !dateTimeRecordWasRequested.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, dateTimeRecordWasRequested);
      if (userThatRequestedRecord != null && !userThatRequestedRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, userThatRequestedRecord);
      if (dateTimeRecordWasNeeded != null && !dateTimeRecordWasNeeded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dateTimeRecordWasNeeded);
      if (borrower != null && !borrower.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, borrower);
      if (dateTimeChargedToBorrower != null && !dateTimeChargedToBorrower.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, dateTimeChargedToBorrower);
      if (userThatChargedRecord != null && !userThatChargedRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, userThatChargedRecord);
      if (typeOfMovement != null && !typeOfMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, typeOfMovement);
      if (dateTimeOfNextMovement != null && !dateTimeOfNextMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, dateTimeOfNextMovement);
      if (userResponForNextMovement != null && !userResponForNextMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, userResponForNextMovement);
      if (associatedBorrower != null && !associatedBorrower.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, associatedBorrower);
      if (selectionByBarcode != null && !selectionByBarcode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, selectionByBarcode);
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
      return new State(id, "RT", 72, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rt-72-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rt-72-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rt-72-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RT72Entity(EventSourcedEntityContext context) {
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

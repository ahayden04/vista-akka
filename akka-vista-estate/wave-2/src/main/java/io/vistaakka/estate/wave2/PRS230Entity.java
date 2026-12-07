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
 *   Prefix: PRS | Name: PAID | ^DIC(9.4) IEN: 230 | Wave: 2
 *   Owned FileMan Files: 42 (42 with live ^DD schemas, 1474 total ^DD fields) | Primary File: #200 (^VA(200,)
 *   Mapped RPCs: 2 | MUMPS Routines: 433
 */
@Component(id = "vista-prs-230")
public class PRS230Entity extends EventSourcedEntity<PRS230Entity.State, PRS230Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("200:^VA(200,", "450:^PRSPC(", "450.11:^PRSD(450.11,", "450.12:^PRSD(450.12,", "451:^PRSN(451,", "451.1:^PRSN(451.1,", "451.4:^PRSN(451.4,", "451.5:^PRSN(451.5,", "451.6:^PRSN(451.6,", "451.7:^PRSN(451.7,", "452:^PRSE(452,", "452.1:^PRSE(452.1,", "452.2:^PRSE(452.2,", "452.3:^PRSE(452.3,", "452.4:^PRSE(452.4,", "452.5:^PRSE(452.5,");
  public static final List<String> MAPPED_RPCS = List.of("PRSN NURS LOCATION EXTRACTION", "PRSN POC DAILY TIME EXTRACTION");
  public static final String PRIMARY_FILE_NUM = "200";
  public static final int DD_FILES_TYPED = 42;
  public static final int DD_FIELDS_TYPED = 1474;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("200", buildSchema_200());
    map.put("450", buildSchema_450());
    map.put("450.11", buildSchema_450_11());
    map.put("450.12", buildSchema_450_12());
    map.put("451", buildSchema_451());
    map.put("451.1", buildSchema_451_1());
    map.put("451.4", buildSchema_451_4());
    map.put("451.5", buildSchema_451_5());
    map.put("451.6", buildSchema_451_6());
    map.put("451.7", buildSchema_451_7());
    map.put("452", buildSchema_452());
    map.put("452.1", buildSchema_452_1());
    map.put("452.2", buildSchema_452_2());
    map.put("452.3", buildSchema_452_3());
    map.put("452.4", buildSchema_452_4());
    map.put("452.5", buildSchema_452_5());
    map.put("452.51", buildSchema_452_51());
    map.put("452.6", buildSchema_452_6());
    map.put("452.7", buildSchema_452_7());
    map.put("452.8", buildSchema_452_8());
    map.put("452.9", buildSchema_452_9());
    map.put("454", buildSchema_454());
    map.put("454.1", buildSchema_454_1());
    map.put("455.1", buildSchema_455_1());
    map.put("455.5", buildSchema_455_5());
    map.put("456", buildSchema_456());
    map.put("457.1", buildSchema_457_1());
    map.put("457.2", buildSchema_457_2());
    map.put("457.3", buildSchema_457_3());
    map.put("457.4", buildSchema_457_4());
    map.put("457.5", buildSchema_457_5());
    map.put("457.6", buildSchema_457_6());
    map.put("458", buildSchema_458());
    map.put("458.1", buildSchema_458_1());
    map.put("458.2", buildSchema_458_2());
    map.put("458.3", buildSchema_458_3());
    map.put("458.4", buildSchema_458_4());
    map.put("458.5", buildSchema_458_5());
    map.put("458.6", buildSchema_458_6());
    map.put("458.7", buildSchema_458_7());
    map.put("458.8", buildSchema_458_8());
    map.put("459", buildSchema_459());
    return Map.copyOf(map);
  }

  private static void addFields_200_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS 1", "streetAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1211", "TEMPORARY ADDRESS 1", "temporaryAddress1", "STRING", ".121", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1212", "TEMPORARY ADDRESS 2", "temporaryAddress2", "STRING", ".121", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1213", "TEMPORARY ADDRESS 3", "temporaryAddress3", "STRING", ".121", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1214", "TEMPORARY CITY", "temporaryCity", "STRING", ".121", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1215", "TEMPORARY STATE", "temporaryState", "POINTER", ".121", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1216", "TEMPORARY ZIP CODE", "temporaryZipCode", "STRING", ".121", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "START DATE OF TEMP ADDRES", "startDateOfTempAddres", "DATE_FM", ".121", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1218", "END DATE OF TEMP ADDRESS", "endDateOfTempAddress", "DATE_FM", ".121", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE (HOME)", "phoneHome", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "OFFICE PHONE", "officePhone", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PHONE #3", "phone3", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE #4", "phone4", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "COMMERCIAL PHONE", "commercialPhone", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "FAX NUMBER", "faxNumber", "STRING", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "VOICE PAGER", "voicePager", "STRING", ".13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".138", "DIGITAL PAGER", "digitalPager", "STRING", ".13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "ROOM", "room", "STRING", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".151", "EMAIL ADDRESS", "emailAddress", "STRING", ".15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INITIAL", "initial", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACCESS CODE", "accessCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "Want to edit ACCESS CODE (Y/N)", "wantToEditAccessCodeYN", "STRING", ".1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DATE ACCESS CODE LAST CHANGED", "dateAccessCodeLastChanged", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FILE MANAGER ACCESS CODE", "fileManagerAccessCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEX", "sex", "SET_OF_CODES", "1", "2", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("5", "DOB", "dob", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISUSER", "disuser", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.2", "VERIFY CODE never expires", "verifyCodeNeverExpires", "SET_OF_CODES", "0", "8", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("8", "TITLE", "title", "POINTER", "0", "9", "3.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSN", "ssn", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "TERMINATION DATE", "terminationDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.21", "DELETE ALL MAIL ACCESS", "deleteAllMailAccess", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.22", "DELETE KEYS AT TERMINATION", "deleteKeysAtTermination", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.3", "TERMINAL TYPE LAST USED", "terminalTypeLastUsed", "POINTER", "1.2", "1", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "Termination Reason", "terminationReason", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "USER CLASS", "userClass", "MULTIPLE", "USC3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ALIAS", "alias", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "NAME COMPONENTS", "nameComponents", "POINTER", "3.1", "1", "20", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.6", "DEGREE", "degree", "STRING", "3.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VERIFY CODE", "verifyCode", "STRING", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "Want to edit VERIFY CODE (Y/N)", "wantToEditVerifyCodeYN", "STRING", ".1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "DATE VERIFY CODE LAST CHANGED", "dateVerifyCodeLastChanged", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "ALLOW ARA ACCESS", "allowAraAccess", "SET_OF_CODES", ".1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11.7", "ARA VALUE", "araValue", "STRING", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "CURRENT DEGREE LEVEL", "currentDegreeLevel", "POINTER", "12", "1", "771.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "PROGRAM OF STUDY", "programOfStudy", "POINTER", "12", "2", "8932.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "LAST TRAINING MONTH & YEAR", "lastTrainingMonthYear", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "VHA TRAINING FACILITY", "vhaTrainingFacility", "POINTER", "12", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "DATE HL7 TRAINEE RECORD BUILT", "dateHl7TraineeRecordBuilt", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.6", "CLINICAL CORE TRAINEE", "clinicalCoreTrainee", "SET_OF_CODES", "12", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.7", "DATE NO LONGER TRAINEE", "dateNoLongerTrainee", "DATE_FM", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.8", "START OF TRAINING", "startOfTraining", "DATE_FM", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NICK NAME", "nickName", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PAC", "pac", "STRING", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.9", "HINQ EMPLOYEE NUMBER", "hinqEmployeeNumber", "STRING", ".1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROHIBITED TIMES FOR SIGN-ON", "prohibitedTimesForSignOn", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DIVISION", "division", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DELEGATE OF", "delegateOf", "POINTER", "19", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "DELEGATION DATE", "delegationDate", "DATE_FM", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DELEGATION LEVEL", "delegationLevel", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "ALERT DATE/TIME", "alertDateTime", "MULTIPLE", "XQA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "DELEGATED OPTIONS", "delegatedOptions", "MULTIPLE", "19.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "ALLOWABLE NEW MENU PREFIX", "allowableNewMenuPrefix", "MULTIPLE", "19.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.8", "MENU TEMPLATE", "menuTemplate", "MULTIPLE", "19.8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "UCI", "uci", "MULTIPLE", ".2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "DATE E-SIG LAST CHANGED", "dateESigLastChanged", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "SIGNATURE BLOCK PRINTED NAME", "signatureBlockPrintedName", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "SIGNATURE BLOCK TITLE", "signatureBlockTitle", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "ELECTRONIC SIGNATURE CODE", "electronicSignatureCode", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MAIL CODE", "mailCode", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SERVICE/SECTION", "serviceSection", "POINTER", "5", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATOR", "creator", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "FILE RANGE", "fileRange", "STRING", "1", "1", "", List.of(), false));
  }

  private static void addFields_200_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("31.2", "TEXT TERMINATOR", "textTerminator", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.3", "PREFERRED EDITOR", "preferredEditor", "POINTER", "1", "5", "1.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ACCESSIBLE FILE", "accessibleFile", "MULTIPLE", "FOF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ALLOWED TO USE SPOOLER", "allowedToUseSpooler", "SET_OF_CODES", "SPL", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.1", "MULTI-DEVICE DESPOOLING", "multiDeviceDespooling", "SET_OF_CODES", "SPL", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.2", "CAN MAKE INTO A MAIL MESSAGE", "canMakeIntoAMailMessage", "SET_OF_CODES", "SPL", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("41.97", "AUTHORIZE RELEASE OF NPI", "authorizeReleaseOfNpi", "SET_OF_CODES", "NPI", "3", "", List.of("1:Yes"), false));
    list.add(new FileManDD.FieldSpec("41.98", "NPI ENTRY STATUS", "npiEntryStatus", "SET_OF_CODES", "NPI", "2", "", List.of("N:NEEDS ENTRY", "E:EXEMPT", "D:DONE"), false));
    list.add(new FileManDD.FieldSpec("41.99", "NPI", "npi", "STRING", "NPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "NPISTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "KEY DELEGATION LEVEL", "keyDelegationLevel", "NUMBER", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "KEYS", "keys", "MULTIPLE", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "DELEGATED KEYS", "delegatedKeys", "MULTIPLE", "52", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.1", "AUTHORIZED TO WRITE MED ORDERS", "authorizedToWriteMedOrders", "SET_OF_CODES", "PS", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.11", "DETOX/MAINTENANCE ID NUMBER", "detoxMaintenanceIdNumber", "STRING", "PS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.2", "DEA#", "dea", "STRING", "PS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.21", "NEW DEA #'S", "newDeaS", "MULTIPLE", "PS4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.3", "VA#", "va", "STRING", "PS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "PS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.5", "PROVIDER CLASS", "providerClass", "POINTER", "PS", "5", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.6", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "PS", "6", "", List.of("1:FULL TIME", "2:PART TIME", "3:C & A", "4:FEE BASIS", "5:HOUSE STAFF"), false));
    list.add(new FileManDD.FieldSpec("53.7", "REQUIRES COSIGNER", "requiresCosigner", "SET_OF_CODES", "PS", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.8", "USUAL COSIGNER", "usualCosigner", "POINTER", "PS", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.9", "REMARKS", "remarks", "STRING", "PS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.91", "NON-VA PRESCRIBER", "nonVaPrescriber", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.92", "TAX ID", "taxId", "STRING", "TPB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.93", "EXCLUSIONARY CHECK PERFORMED", "exclusionaryCheckPerformed", "SET_OF_CODES", "TPB", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("53.94", "DATE EXCLUSIONARY LIST CHECKED", "dateExclusionaryListChecked", "DATE_FM", "TPB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.95", "ON EXCLUSIONARY LIST", "onExclusionaryList", "SET_OF_CODES", "TPB", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53.96", "EXCLUSIONARY CHECKED BY", "exclusionaryCheckedBy", "POINTER", "TPB", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.1", "LICENSING STATE", "licensingState", "MULTIPLE", "PS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.2", "STATE ISSUING DEA NUMBER", "stateIssuingDeaNumber", "MULTIPLE", "PS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.1", "SCHEDULE II NARCOTIC", "scheduleIiNarcotic", "SET_OF_CODES", "PS3", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.2", "SCHEDULE II NON-NARCOTIC", "scheduleIiNonNarcotic", "SET_OF_CODES", "PS3", "2", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.3", "SCHEDULE III NARCOTIC", "scheduleIiiNarcotic", "SET_OF_CODES", "PS3", "3", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.4", "SCHEDULE III NON-NARCOTIC", "scheduleIiiNonNarcotic", "SET_OF_CODES", "PS3", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.5", "SCHEDULE IV", "scheduleIv", "SET_OF_CODES", "PS3", "5", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("55.6", "SCHEDULE V", "scheduleV", "SET_OF_CODES", "PS3", "6", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("70", "STAFF REVIEW REQUIRED", "staffReviewRequired", "SET_OF_CODES", "RA", "1", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("71", "ALLOW VERIFYING OF OTHERS", "allowVerifyingOfOthers", "SET_OF_CODES", "RA", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "RAD/NUC MED CLASSIFICATION", "radNucMedClassification", "MULTIPLE", "RAC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "RAD/NUC MED INACTIVE DATE", "radNucMedInactiveDate", "DATE_FM", "RA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "RAD/NUC MED LOCATION ACCESS", "radNucMedLocationAccess", "MULTIPLE", "RAL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "RESTRICT PATIENT SELECTION", "restrictPatientSelection", "SET_OF_CODES", "101", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("101.02", "PATIENT SELECTION LIST", "patientSelectionList", "POINTER", "101", "2", "100.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.13", "CPRS TAB", "cprsTab", "MULTIPLE", "ORD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PROBLEM LIST PRIMARY VIEW", "problemListPrimaryView", "STRING", "125", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125.1", "PROBLEM SELECTION LIST", "problemSelectionList", "POINTER", "125", "2", "125", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "MULTIPLE SIGN-ON", "multipleSignOn", "SET_OF_CODES", "200", "4", "", List.of("0:NOT ALLOWED", "1:ALLOWED", "2:Only one IP"), false));
    list.add(new FileManDD.FieldSpec("200.05", "ASK DEVICE TYPE AT SIGN-ON", "askDeviceTypeAtSignOn", "SET_OF_CODES", "200", "5", "", List.of("1:ASK", "0:DON'T ASK"), false));
    list.add(new FileManDD.FieldSpec("200.06", "AUTO MENU", "autoMenu", "SET_OF_CODES", "200", "6", "", List.of("0:NO MENUS GENERATED", "1:YES, MENUS GENERATED"), false));
    list.add(new FileManDD.FieldSpec("200.07", "LANGUAGE", "language", "POINTER", "200", "7", ".85", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.08", "RESERVED", "reserved", "STRING", "XUS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.09", "TYPE-AHEAD", "typeAhead", "SET_OF_CODES", "200", "9", "", List.of("Y:ALLOWED", "N:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("200.1", "TIMED READ (# OF SECONDS)", "timedReadOfSeconds", "NUMBER", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.11", "ALWAYS SHOW SECONDARIES", "alwaysShowSecondaries", "SET_OF_CODES", "200", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("200.18", "AUTO SIGN-ON", "autoSignOn", "SET_OF_CODES", "200", "18", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("200.19", "MULTIPLE SIGN-ON LIMIT", "multipleSignOnLimit", "NUMBER", "200", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PRIMARY MENU OPTION", "primaryMenuOption", "POINTER", "201", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.1", "PRIMARY WINDOW", "primaryWindow", "POINTER", "201", "2", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.2", "STARTUP DEFAULT", "startupDefault", "SET_OF_CODES", "201", "3", "", List.of("M:Primary Menu Option", "W:Primary Window"), false));
    list.add(new FileManDD.FieldSpec("202", "LAST SIGN-ON DATE/TIME", "lastSignOnDateTime", "DATE_FM", "1.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.02", "XUS Logon Attempt Count", "xusLogonAttemptCount", "NUMBER", "1.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.03", "XUS Active User", "xusActiveUser", "SET_OF_CODES", "1.1", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("202.04", "Entry Last Edit Date", "entryLastEditDate", "DATE_FM", "1.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.05", "LOCKOUT USER UNTIL", "lockoutUserUntil", "DATE_FM", "1.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.06", "CREATED BY", "createdBy", "POINTER", "1.1", "6", "8994.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.1", "LAST OPTION ACCESSED", "lastOptionAccessed", "POINTER", "202.1", "1", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.2", "LAST OPTION MAIN MENU", "lastOptionMainMenu", "STRING", "202.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "SECONDARY MENU OPTIONS", "secondaryMenuOptions", "MULTIPLE", "203", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203.1", "TIMESTAMP", "timestamp", "STRING", "203.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.1", "SECID", "secid", "STRING", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.2", "SUBJECT ORGANIZATION", "subjectOrganization", "STRING", "205", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.3", "SUBJECT ORGANIZATION ID", "subjectOrganizationId", "STRING", "205", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.4", "UNIQUE USER ID", "uniqueUserId", "STRING", "205", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.5", "ADUPN", "adupn", "STRING", "205", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("351", "PERSONAL DIAGNOSES LIST", "personalDiagnosesList", "MULTIPLE", "351", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SUPPLY EMPLOYEE", "supplyEmployee", "SET_OF_CODES", "400", "1", "", List.of("1:WAREHOUSE", "2:PPM ACCOUNTABLE OFFICER", "3:PURCHASING AGENT", "4:MANAGER"), false));
    list.add(new FileManDD.FieldSpec("442.1", "SECURITY TRAINING LAST", "securityTrainingLast", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("450", "PAID EMPLOYEE", "paidEmployee", "POINTER", "450", "1", "450", List.of(), false));
  }

  private static void addFields_200_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("500", "NETWORK ADDRESS", "networkAddress", "MULTIPLE", "500", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.1", "NETWORK USERNAME", "networkUsername", "STRING", "501", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501.2", "SUBJECT ALTERNATIVE NAME", "subjectAlternativeName", "STRING", "501", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508.1", "DISABILITY USER", "disabilityUser", "SET_OF_CODES", "508", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654", "SOCIAL WORKER ?", "socialWorker", "SET_OF_CODES", "654", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("654.1", "IMMEDIATE SUPERVISOR", "immediateSupervisor", "POINTER", "654", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.15", "POSITION/TITLE", "positionTitle", "SET_OF_CODES", "654", "5", "", List.of("1:SW CHIEF", "2:ASST. CHIEF", "3:SUPERVISOR", "4:SW COORDINATOR", "5:SOCIAL WORKER", "6:SW ASSOCIATE", "7:SECRETARY", "8:SW CLERK/STENO", "9:STUDENT", "10:VOLUNTEER", "11:WOC"), false));
    list.add(new FileManDD.FieldSpec("654.2", "SOCIAL WORKER'S NUMBER", "socialWorkerSNumber", "NUMBER", "654", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("654.3", "SURROGATE", "surrogate", "POINTER", "654", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "DMMS UNITS", "dmmsUnits", "MULTIPLE", "EC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.11", "APPOINTMENT STATUS", "appointmentStatus", "SET_OF_CODES", "QAR12", "1", "", List.of("1:FULL-TIME", "2:PART-TIME", "3:CONSULTING", "4:CONTRACT", "5:RESIDENT", "6:FEE BASIS, ON STATION", "7:SPECIALTY FELLOW", "8:WOC", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("747.113", "RENEW DATE", "renewDate", "DATE_FM", "QAR8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.44", "DEA EXPIRATION DATE", "deaExpirationDate", "DATE_FM", "QAR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "Enumeration Initiated", "enumerationInitiated", "DATE_FM", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Enumeration Completed", "enumerationCompleted", "DATE_FM", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "Requires Transmission", "requiresTransmission", "SET_OF_CODES", "MPI", "3", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("910.1", "BADGE NUMBER", "badgeNumber", "NUMBER", "ESP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("910.2", "RANK", "rank", "STRING", "ESP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8910", "VISITED FROM", "visitedFrom", "MULTIPLE", "8910", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8911", "MUTUALLY EXCLUSIVE KEYS", "mutuallyExclusiveKeys", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.001", "PROVIDER KEY", "providerKey", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.1", "PERSON CLASS", "personClass", "MULTIPLE", "USC1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.2", "PGYear", "pgyear", "NUMBER", "USC2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.21", "PGY assigned", "pgyAssigned", "DATE_FM", "USC2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.3", "FYear", "fyear", "NUMBER", "USC2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8932.31", "FY assigned", "fyAssigned", "DATE_FM", "USC2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8980.16", "PERSON FILE POINTER", "personFilePointer", "POINTER", "0", "16", "16", List.of(), true));
    list.add(new FileManDD.FieldSpec("8983.11", "DISPLAY HELP AT ENTRY TO LM", "displayHelpAtEntryToLm", "SET_OF_CODES", "LM", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.12", "ASK TERMINAL TYPE AT LM ENTRY", "askTerminalTypeAtLmEntry", "SET_OF_CODES", "LM", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.13", "DEFAULT TERMINAL TYPE FOR LM", "defaultTerminalTypeForLm", "POINTER", "LM", "3", "3.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.14", "DISPLAY LM COMMANDS", "displayLmCommands", "SET_OF_CODES", "LM", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.15", "BRIGHT CHARS AT EXIT FROM LM", "brightCharsAtExitFromLm", "SET_OF_CODES", "LM", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8983.16", "DATE LAST ACCESSED LM WP", "dateLastAccessedLmWp", "DATE_FM", "LM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.17", "TOTAL MINUTES USING LM WP", "totalMinutesUsingLmWp", "NUMBER", "LM", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.18", "KEYSTROKES FROM LM WP", "keystrokesFromLmWp", "NUMBER", "LM", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.5", "SPELLING EXCEPTION DICTIONARY", "spellingExceptionDictionary", "MULTIPLE", "LM1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.51", "DEFINED FORMATS FOR LM", "definedFormatsForLm", "MULTIPLE", "LM2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.52", "DEFINED PHRASES FOR LM", "definedPhrasesForLm", "MULTIPLE", "LM3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8983.6", "LM LIMIT WP FIELDS TO EDIT", "lmLimitWpFieldsToEdit", "MULTIPLE", "LM4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9000", "VPID", "vpid", "STRING", "VPID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9001", "DETOX CALCULATED", "detoxCalculated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776000", "ESS People", "essPeople", "STRING", "776000", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("776001", "ESS Customer ID", "essCustomerId", "STRING", "776000", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_200() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(203);
    addFields_200_0(list);
    addFields_200_1(list);
    addFields_200_2(list);
    return new FileManDD.FileSchema("200", "NEW PERSON", "^VA(200,", List.copyOf(list));
  }

  private static void addFields_450_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EMPLOYEE NAME", "employeeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADDNL LIFE INSURANCE", "addnlLifeInsurance", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION EOD", "stationEod", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ASSIGNMENT", "assignment", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CITIZENSHIP", "citizenship", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INSTRUCTIONAL PROGRAM", "instructionalProgram", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "T & L UNIT", "tLUnit", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "USER PREFERENCES", "userPreferences", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SSN", "ssn", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "DUTY BASIS", "dutyBasis", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EDUCATION", "education", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FLSA", "flsa", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FUNCTIONAL CODE", "functionalCode", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "GRADE", "grade", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LEAVE GROUP", "leaveGroup", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "8B NORMAL HOURS", "f15_8bNormalHours", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "OCCUPATION SERIES CODE", "occupationSeriesCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "OCCUPATION SERIES & TITLE", "occupationSeriesTitle", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LABOR DIST CODE-1 COST CENTER", "laborDistCode1CostCenter", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SUBACCT CODE", "subacctCode", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PAY BASIS", "payBasis", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PAY PLAN", "payPlan", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PAY RATE DETERMINANT", "payRateDeterminant", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PERF/PROFCY RATING CODE", "perfProfcyRatingCode", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "POSITION NUMBER", "positionNumber", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PRIOR PERFORMANCE 1", "priorPerformance1", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PRIOR PERFORMANCE 2", "priorPerformance2", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "RETIREMENT CODE", "retirementCode", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "SALARY DATE", "salaryDate", "DATE_FM", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "SALARY", "salary", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SCHEDULED SALARY RATE", "scheduledSalaryRate", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SERVICE COMPUTATION DATE", "serviceComputationDate", "DATE_FM", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SEX", "sex", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "ACTUAL SSN", "actualSsn", "STRING", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "NEW SSN", "newSsn", "STRING", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SSN SUFFIX", "ssnSuffix", "STRING", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "STATION MAINTAINING OPF", "stationMaintainingOpf", "STRING", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "COMPETITIVE LEVEL", "competitiveLevel", "STRING", "0", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "STEP", "step", "STRING", "0", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SUPERVISORY LEVEL", "supervisoryLevel", "STRING", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "TEMPORARY HEALTH INSURANCE IND", "temporaryHealthInsuranceInd", "STRING", "0", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SUPERVISOR/LEAD IND", "supervisorLeadInd", "STRING", "0", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TYPE OF APPOINTMENT", "typeOfAppointment", "STRING", "0", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "VETERANS PREFERENCE", "veteransPreference", "STRING", "0", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "WGI ELIGIBILITY", "wgiEligibility", "STRING", "0", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "WGI SF50 ISSUED", "wgiSf50Issued", "STRING", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "WGI VA FORM 5-97 ISSUED", "wgiVaForm597Issued", "STRING", "0", "47", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "YEAR OF DEGREE", "yearOfDegree", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "ACCESSION/SEPARATION CODE", "accessionSeparationCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "ACCESSION/SEPARATION EFF DATE", "accessionSeparationEffDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ACCESSION/SEPARATION NOA CODE", "accessionSeparationNoaCode", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "AGENCY TRANSFERRED TO", "agencyTransferredTo", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "BUS CODE", "busCode", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CENTRALIZED POSITION IND", "centralizedPositionInd", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COMPRESSED/FLEXITIME CODE", "compressedFlexitimeCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "CREDITABLE MILITARY SERVICE", "creditableMilitaryService", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CURRENT APPT AUTH 1", "currentApptAuth1", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "CURRENT APPT AUTH 2", "currentApptAuth2", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "DISABILITY RETIREMENT", "disabilityRetirement", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "FIRE FIGHTER", "fireFighter", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "FROZEN SERVICE", "frozenService", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "MONTHLY NON-WORK IND", "monthlyNonWorkInd", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "LEADERSHIP VA", "leadershipVa", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "MEDICAL MOS", "medicalMos", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "RETIRED MILITARY", "retiredMilitary", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "NONPAY HOURS/DAYS CPPD", "nonpayHoursDaysCppd", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "NONPAY IND", "nonpayInd", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "OWCP BENEFICIARY IND", "owcpBeneficiaryInd", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PART TIME VHA IND", "partTimeVhaInd", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PART TIME/INTERMIT HRS TOTAL", "partTimeIntermitHrsTotal", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "PMRS IDENTIFIER", "pmrsIdentifier", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "PROBATIONARY APPOINTMENT IND", "probationaryAppointmentInd", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PROPER GRADE", "properGrade", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PROPER PAY PLAN", "properPayPlan", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "RETIREMENT ANN SURV ELIG CODE", "retirementAnnSurvEligCode", "STRING", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "LIMITATION CODE", "limitationCode", "STRING", "1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "LIMITATION EXP DATE", "limitationExpDate", "DATE_FM", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "HOURS/SALARY LIMITATION", "hoursSalaryLimitation", "NUMBER", "1", "31", "", List.of(), false));
  }

  private static void addFields_450_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79", "LIMITATION HOURS TO DATE", "limitationHoursToDate", "NUMBER", "1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SEPARATION IND", "separationInd", "STRING", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SES APPT PROBATION PERIOD IND", "sesApptProbationPeriodInd", "STRING", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "SPECIAL PAY RATE DIFFERENCE", "specialPayRateDifference", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "GAP/LOCALITY PAY AMT", "gapLocalityPayAmt", "NUMBER", "1", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83.1", "GAP AMT CPPD", "gapAmtCppd", "NUMBER", "MISC", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83.2", "LOCALITY PAY CPPD", "localityPayCppd", "NUMBER", "MISC", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "SUPV APPT PROBATION PERIOD IND", "supvApptProbationPeriodInd", "STRING", "1", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "UPWARD MOBILITY", "upwardMobility", "STRING", "1", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "UPWARD MOBILITY DATE", "upwardMobilityDate", "DATE_FM", "1", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "VA STATION TRANSFERRED FROM", "vaStationTransferredFrom", "STRING", "1", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "VHA REGION NUMBER", "vhaRegionNumber", "STRING", "1", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "ANNUAL LEAVE ACCRUAL RATE", "annualLeaveAccrualRate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "EXPIRATION OF LICENSURE", "expirationOfLicensure", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PLACEMENT FOLLOWUP", "placementFollowup", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "ANNUAL LEAVE RESTRICTION", "annualLeaveRestriction", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "CONVERSION TO CAREER TENURE", "conversionToCareerTenure", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "2-YEAR PROB PERIOD INCEPTION", "f94_2YearProbPeriodInception", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "EXPIRATION OF LIMITED APPT", "expirationOfLimitedAppt", "DATE_FM", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "EXPIRATION OF FORMAL DETAIL", "expirationOfFormalDetail", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "REDETERMINATION OF WGI", "redeterminationOfWgi", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97.1", "FOLLOWUP CODE 08", "followupCode08", "DATE_FM", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "ELIG FOR CONV TO COMP SERVICE", "eligForConvToCompService", "DATE_FM", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98.1", "FOLLOWUP CODE 10", "followupCode10", "DATE_FM", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98.2", "FOLLOWUP CODE 11", "followupCode11", "DATE_FM", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98.3", "FOLLOWUP CODE 12", "followupCode12", "DATE_FM", "2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98.4", "FOLLOWUP CODE 13", "followupCode13", "DATE_FM", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "OBLIGATED SERVICE", "obligatedService", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "FOLLOWUP CODE 15", "followupCode15", "DATE_FM", "2", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EXPIRATION OF GRADE RETENTION", "expirationOfGradeRetention", "DATE_FM", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "SES PROBATIONARY PERIOD", "sesProbationaryPeriod", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "SUPERVISOR/MGR PROB PERIOD", "supervisorMgrProbPeriod", "DATE_FM", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "BEGINNING OF NONPAY STATUS", "beginningOfNonpayStatus", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "1-YEAR PROB PERIOD INCEPTION", "f104_1YearProbPeriodInception", "DATE_FM", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "DATE OF GRADE FOR T38 EMP", "dateOfGradeForT38Emp", "DATE_FM", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "DATE OF ENTRY TO T38 POSITION", "dateOfEntryToT38Position", "DATE_FM", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "DATE GRADUATED FROM PROF SCHL", "dateGraduatedFromProfSchl", "DATE_FM", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "EXPIRATION OF SPEC PAY AGREE", "expirationOfSpecPayAgree", "DATE_FM", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "STEP RATE REVIEW", "stepRateReview", "DATE_FM", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "FEDERAL SERVICE DATE", "federalServiceDate", "DATE_FM", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "CAREER PROMOTION DETERMINATION", "careerPromotionDetermination", "DATE_FM", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "PROFICIENCY DATE", "proficiencyDate", "DATE_FM", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "EXPIRATION OF FERS PERIOD", "expirationOfFersPeriod", "DATE_FM", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "TEMPORARY HEALTH BENEFITS ELIG", "temporaryHealthBenefitsElig", "DATE_FM", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.1", "EXPIRATION OF GEO LOCATION PAY", "expirationOfGeoLocationPay", "DATE_FM", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.2", "EXPIRATION OF RETENTION ALLOW", "expirationOfRetentionAllow", "DATE_FM", "3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.01", "EXPIRATION OF AI BOARD CERT", "expirationOfAiBoardCert", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.02", "EXPIRATION OF DE BOARD CERT", "expirationOfDeBoardCert", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.03", "EXPIRATION OF EM BOARD CERT", "expirationOfEmBoardCert", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.04", "EXPIRATION OF FP BOARD CERT", "expirationOfFpBoardCert", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.05", "EXPIRATION OF NM BOARD CERT", "expirationOfNmBoardCert", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.06", "EXPIRATION OF OG BOARD CERT", "expirationOfOgBoardCert", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.07", "EXPIRATION OF OP BOARD CERT", "expirationOfOpBoardCert", "DATE_FM", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.08", "EXPIRATION OF OS BOARD CERT", "expirationOfOsBoardCert", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.09", "EXPIRATION OF PM BOARD CERT", "expirationOfPmBoardCert", "DATE_FM", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.1", "EXPIRATION OF PS BOARD CERT", "expirationOfPsBoardCert", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.11", "EXPIRATION OF SU BOARD CERT", "expirationOfSuBoardCert", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.12", "EXPIRATION OF TS BOARD CERT", "expirationOfTsBoardCert", "DATE_FM", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.13", "EXPIRATION OF UR BOARD CERT", "expirationOfUrBoardCert", "DATE_FM", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.14", "EXPIRATION OF CS BOARD CERT", "expirationOfCsBoardCert", "DATE_FM", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.15", "RETIREMENT/FICA CODE CHANGE", "retirementFicaCodeChange", "DATE_FM", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.16", "FOLLOWUP CODE S*", "followupCodeS", "DATE_FM", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.17", "ELIGIBLE FOR DRUG TESTING", "eligibleForDrugTesting", "STRING", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.18", "EXPIRATION OF CR BOARD CERT", "expirationOfCrBoardCert", "DATE_FM", "3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.19", "EXPIRATION OF IM BOARD CERT", "expirationOfImBoardCert", "DATE_FM", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.2", "EXPIRATION OF MG BOARD CERT", "expirationOfMgBoardCert", "DATE_FM", "3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.21", "EXPIRATION OF PN BOARD CERT", "expirationOfPnBoardCert", "DATE_FM", "3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.01", "FOLLOWUP CODE 30", "followupCode30", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.02", "FOLLOWUP CODE 31", "followupCode31", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.03", "FOLLOWUP CODE 32", "followupCode32", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.04", "FOLLOWUP CODE 33", "followupCode33", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.05", "FOLLOWUP CODE 34", "followupCode34", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.06", "FOLLOWUP CODE 35", "followupCode35", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.07", "FOLLOWUP CODE 36", "followupCode36", "DATE_FM", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.08", "FOLLOWUP CODE 37", "followupCode37", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.09", "FOLLOWUP CODE 38", "followupCode38", "DATE_FM", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.1", "FOLLOWUP CODE 39", "followupCode39", "DATE_FM", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.11", "FOLLOWUP CODE 40", "followupCode40", "DATE_FM", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.12", "FOLLOWUP CODE 41", "followupCode41", "DATE_FM", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.13", "FOLLOWUP CODE 42", "followupCode42", "DATE_FM", "4", "13", "", List.of(), false));
  }

  private static void addFields_450_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("116.14", "FOLLOWUP CODE 43", "followupCode43", "DATE_FM", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.15", "FOLLOWUP CODE 44", "followupCode44", "DATE_FM", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.16", "FOLLOWUP CODE 45", "followupCode45", "DATE_FM", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.17", "FOLLOWUP CODE 46", "followupCode46", "DATE_FM", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.18", "FOLLOWUP CODE 47", "followupCode47", "DATE_FM", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.19", "FOLLOWUP CODE 48", "followupCode48", "DATE_FM", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.2", "FOLLOWUP CODE 49", "followupCode49", "DATE_FM", "4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "ACADEMIC TITLE", "academicTitle", "STRING", "T38", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "ADDL DIPLOMATE SPECIALTY A", "addlDiplomateSpecialtyA", "STRING", "T38", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "ANNUAL TENURE CHANGE", "annualTenureChange", "STRING", "T38", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "ANNUAL REVIEW IND", "annualReviewInd", "STRING", "T38", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "BOARD ELIGIBLE SPECIALTY A", "boardEligibleSpecialtyA", "STRING", "T38", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "BOARD ELIGIBLE SPECIALTY B", "boardEligibleSpecialtyB", "STRING", "T38", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "CONTINUING EDUC CODE (AT APPT)", "continuingEducCodeAtAppt", "STRING", "T38", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "CONTINUING EDUC CODE (CURRENT)", "continuingEducCodeCurrent", "STRING", "T38", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "COUNTRY OF BIRTH", "countryOfBirth", "STRING", "T38", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "COUNTRY OF MEDICAL SCHOOL", "countryOfMedicalSchool", "STRING", "T38", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "COUNTRY OF POST GR TRAINING", "countryOfPostGrTraining", "STRING", "T38", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "LWOP FOR EDUCATION IND", "lwopForEducationInd", "STRING", "T38", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "FOREIGN MEDICAL GRADUATE IND", "foreignMedicalGraduateInd", "STRING", "T38", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "ADDL DIPLOMATE SPECIALTY B", "addlDiplomateSpecialtyB", "STRING", "T38", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "INTERNSHIP CODE", "internshipCode", "STRING", "T38", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "NO AGREEMENT REASON (AT APPT)", "noAgreementReasonAtAppt", "STRING", "T38", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "NO AGREEMENT REASON (CURRENT)", "noAgreementReasonCurrent", "STRING", "T38", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "NON-PAYABLE ANNUAL LEAVE", "nonPayableAnnualLeave", "NUMBER", "T38", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "PAYABLE ANNUAL LEAVE", "payableAnnualLeave", "NUMBER", "T38", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "PREAPPOINTMENT EXPERIENCE", "preappointmentExperience", "STRING", "T38", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "DIPLOMATE", "diplomate", "STRING", "T38", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PROMOTION ELIGIBILITY IND", "promotionEligibilityInd", "STRING", "T38", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "RET MIL/DUAL COMP WAIVER", "retMilDualCompWaiver", "STRING", "T38", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "SPECIAL PAY ANNUAL AMT", "specialPayAnnualAmt", "NUMBER", "T38", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "SPECIAL PAY AGREEMENT DATE", "specialPayAgreementDate", "DATE_FM", "T38", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "SPECIAL PAY AGREEMENT LENGTH", "specialPayAgreementLength", "STRING", "T38", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "SPECIAL PAY AGREEMENT QUAL APT", "specialPayAgreementQualApt", "STRING", "T38", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "SPECIAL PAY AGREEMENT QUAL CUR", "specialPayAgreementQualCur", "STRING", "T38", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147", "SPECIAL PAY RET DED", "specialPayRetDed", "STRING", "T38", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "SPEC ADVANCEMENT FOR PERF IND", "specAdvancementForPerfInd", "STRING", "T38", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("149", "SPECIAL CALC INDICATOR", "specialCalcIndicator", "STRING", "T38", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "SPECIAL SALARY ADJUSTMENT", "specialSalaryAdjustment", "NUMBER", "T38", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "SPECIALTY TRAINED", "specialtyTrained", "STRING", "T38", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "STATE OF LICENSURE", "stateOfLicensure", "STRING", "T38", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "STATE OF EMPLOYMENT PREAPPT", "stateOfEmploymentPreappt", "STRING", "T38", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "VA SERVICE DATE", "vaServiceDate", "DATE_FM", "T38", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "PRIOR VA EXPERIENCE (S/I/R) 1", "priorVaExperienceSIR1", "STRING", "PVAE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "PRIOR VA EXPERIENCE (S/I/R) 2", "priorVaExperienceSIR2", "STRING", "PVAE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "PRIOR VA EXPERIENCE (S/I/R) 3", "priorVaExperienceSIR3", "STRING", "PVAE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "PRIOR VA EXPERIENCE (S/I/R) 4", "priorVaExperienceSIR4", "STRING", "PVAE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "PRIOR VA EXPERIENCE (S/I/R) 5", "priorVaExperienceSIR5", "STRING", "PVAE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "PRIOR VA EXPERIENCE (OTHER) 1", "priorVaExperienceOther1", "STRING", "PVAE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "PRIOR VA EXPERIENCE (OTHER) 2", "priorVaExperienceOther2", "STRING", "PVAE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "PRIOR VA EXPERIENCE (OTHER) 3", "priorVaExperienceOther3", "STRING", "PVAE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "PRIOR VA EXPERIENCE (OTHER) 4", "priorVaExperienceOther4", "STRING", "PVAE", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "PRIOR VA EXPERIENCE (OTHER) 5", "priorVaExperienceOther5", "STRING", "PVAE", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "PRIOR VA EXPERIENCE (OTHER) 6", "priorVaExperienceOther6", "STRING", "PVAE", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "PRIOR VA EXPERIENCE (OTHER) 7", "priorVaExperienceOther7", "STRING", "PVAE", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "PRIOR VA EXPERIENCE (OTHER) 8", "priorVaExperienceOther8", "STRING", "PVAE", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "CLINICAL EXPERIENCE 1", "clinicalExperience1", "STRING", "PCD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "CLINICAL EXPERIENCE 2", "clinicalExperience2", "STRING", "PCD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "DATE ASSIGNED PRESENT POSITION", "dateAssignedPresentPosition", "DATE_FM", "PCD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "DATE AVAILABLE", "dateAvailable", "DATE_FM", "PCD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172", "FUNCTIONAL EXPERIENCE 1", "functionalExperience1", "STRING", "PCD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "FUNCTIONAL EXPERIENCE 2", "functionalExperience2", "STRING", "PCD", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174", "GEOGRAPHIC PREFERENCE 1", "geographicPreference1", "STRING", "PCD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "GEOGRAPHIC PREFERENCE 2", "geographicPreference2", "STRING", "PCD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176", "POSITION PREFERENCE", "positionPreference", "STRING", "PCD", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177", "SPECIAL PROGRAM", "specialProgram", "STRING", "PCD", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "YEAR COMPLETED", "yearCompleted", "STRING", "PCD", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179", "STATUS CODE", "statusCode", "STRING", "PCD", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "TRAINING PROGRAM", "trainingProgram", "STRING", "PCD", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "CHECK MAILING ADDRESS LINE 1", "checkMailingAddressLine1", "STRING", "ADD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182", "CHECK MAILING ADDRESS LINE 2", "checkMailingAddressLine2", "STRING", "ADD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183", "CHECK MAILING ADDRESS LINE 3", "checkMailingAddressLine3", "STRING", "ADD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184", "CHECK MAILING ADDRESS ZIP CODE", "checkMailingAddressZipCode", "STRING", "ADD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185", "EARNINGS & LEAVE OPTION", "earningsLeaveOption", "STRING", "ADD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186", "RESIDENCE STATE", "residenceState", "STRING", "ADD", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.1", "RESIDENCE ADDRESS LINE 1", "residenceAddressLine1", "STRING", "ADD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.2", "RESIDENCE ADDRESS LINE 2", "residenceAddressLine2", "STRING", "ADD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.3", "RESIDENCE ADDRESS LINE 3", "residenceAddressLine3", "STRING", "ADD", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.4", "RESIDENCE ADDRESS ZIP CODE", "residenceAddressZipCode", "STRING", "ADD", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "CITY TAX-1 ADDNL AMT WITHHELD", "cityTax1AddnlAmtWithheld", "NUMBER", "CITY", "1", "", List.of(), false));
  }

  private static void addFields_450_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("188", "CITY TAX-1 AMT WITHHELD CPPD", "cityTax1AmtWithheldCppd", "NUMBER", "CITY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189", "CITY TAX-1 AMT WITHHELD CTPTD", "cityTax1AmtWithheldCtptd", "NUMBER", "CITY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "CITY TAX-1 AMT WITHHELD YTD", "cityTax1AmtWithheldYtd", "NUMBER", "CITY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191", "CITY TAX-1 EXEMPTION CODE-1", "cityTax1ExemptionCode1", "NUMBER", "CITY", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192", "CITY TAX-1 EXEMPTION CODE-2", "cityTax1ExemptionCode2", "NUMBER", "CITY", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193", "CITY TAX-1 GROSS PAY CPPD", "cityTax1GrossPayCppd", "NUMBER", "CITY", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194", "CITY TAX-1 GROSS PAY YTD", "cityTax1GrossPayYtd", "NUMBER", "CITY", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195", "CITY TAX-1 GSA CODE", "cityTax1GsaCode", "STRING", "CITY", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196", "CITY TAX-1 MARITAL STATUS", "cityTax1MaritalStatus", "STRING", "CITY", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197", "CITY TAX-1 RESIDENCE STATE", "cityTax1ResidenceState", "STRING", "CITY", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198", "CITY TAX-2 ADDNL AMT WITHHELD", "cityTax2AddnlAmtWithheld", "NUMBER", "CITY", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("199", "CITY TAX-2 AMT WITHHELD CTPTD", "cityTax2AmtWithheldCtptd", "NUMBER", "CITY", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CITY TAX-2 AMT WITHHELD YTD", "cityTax2AmtWithheldYtd", "NUMBER", "CITY", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "CITY TAX-2 AMT WITHHELD CPPD", "cityTax2AmtWithheldCppd", "NUMBER", "CITY", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "CITY TAX-2 EXEMPTION CODE-1", "cityTax2ExemptionCode1", "NUMBER", "CITY", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "CITY TAX-2 EXEMPTION CODE-2", "cityTax2ExemptionCode2", "NUMBER", "CITY", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "CITY TAX-2 GROSS PAY CPPD", "cityTax2GrossPayCppd", "NUMBER", "CITY", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "CITY TAX-2 GROSS PAY YTD", "cityTax2GrossPayYtd", "NUMBER", "CITY", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "CITY TAX-2 GSA CODE", "cityTax2GsaCode", "STRING", "CITY", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "CITY TAX-2 MARITAL STATUS", "cityTax2MaritalStatus", "STRING", "CITY", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "CITY TAX-2 RESIDENCE STATE", "cityTax2ResidenceState", "STRING", "CITY", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "CFC BIWEEKLY DEDUCTION", "cfcBiweeklyDeduction", "NUMBER", "CFC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "CFC CODE", "cfcCode", "STRING", "CFC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "CFC DEDUCTION CPPD", "cfcDeductionCppd", "NUMBER", "CFC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "FEDERAL NONTAXABLE WAGES YTD", "federalNontaxableWagesYtd", "NUMBER", "FED", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "FEDERAL TAX ADDNL AMT WITHHELD", "federalTaxAddnlAmtWithheld", "NUMBER", "FED", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "FEDERAL TAX AMT WITHHELD QTD", "federalTaxAmtWithheldQtd", "NUMBER", "FED", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "FEDERAL TAX AMT WITHHELD YTD", "federalTaxAmtWithheldYtd", "NUMBER", "FED", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "FEDERAL TAX AMT WITHHELD CPPD", "federalTaxAmtWithheldCppd", "NUMBER", "FED", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "FEDERAL TAX EXEMPTIONS", "federalTaxExemptions", "NUMBER", "FED", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "FEDERAL TAX GROSS PAY QTD", "federalTaxGrossPayQtd", "NUMBER", "FED", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "FEDERAL TAX GROSS PAY YTD", "federalTaxGrossPayYtd", "NUMBER", "FED", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "FTL DEBT BALANCE", "ftlDebtBalance", "NUMBER", "FED", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "FTL EXEMPTED AMT EPPD", "ftlExemptedAmtEppd", "NUMBER", "FED", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "MARITAL STATUS", "maritalStatus", "STRING", "FED", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "FEGLI ADDNL DEDUCTION CPPD", "fegliAddnlDeductionCppd", "NUMBER", "FEGLI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "FEGLI AGE CODE CPPD", "fegliAgeCodeCppd", "NUMBER", "FEGLI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "FEGLI BASIC DEDUCTION CPPD", "fegliBasicDeductionCppd", "NUMBER", "FEGLI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("226", "FEGLI CODE", "fegliCode", "STRING", "FEGLI", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "FEGLI FAMILY DEDUCTION CPPD", "fegliFamilyDeductionCppd", "NUMBER", "FEGLI", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("228", "FEGLI STANDARD DEDUCTION CPPD", "fegliStandardDeductionCppd", "NUMBER", "FEGLI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("229", "FEGLI VA SHARE CPPD", "fegliVaShareCppd", "NUMBER", "FEGLI", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "HEALTH BENEFITS DEDUCTION CPPD", "healthBenefitsDeductionCppd", "NUMBER", "FEHB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "HEALTH INSURANCE", "healthInsurance", "STRING", "FEHB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "HEALTH BENEFITS NEXT PPD IND", "healthBenefitsNextPpdInd", "STRING", "FEHB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "HEALTH BENEFITS PRORATION IND", "healthBenefitsProrationInd", "STRING", "FEHB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("234", "HEALTH BENEFITS ELIGIBILITY", "healthBenefitsEligibility", "STRING", "FEHB", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "HEALTH BENEFITS VA SHARE CPPD", "healthBenefitsVaShareCppd", "NUMBER", "FEHB", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236", "ACSB ACS AMT CPPD", "acsbAcsAmtCppd", "NUMBER", "ACSB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("237", "ACSB BACK PAY BALANCE-1", "acsbBackPayBalance1", "NUMBER", "ACSB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "ACSB BACK PAY BALANCE-2", "acsbBackPayBalance2", "NUMBER", "ACSB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("239", "ACSB BACK PAY DEDUCTION-1", "acsbBackPayDeduction1", "NUMBER", "ACSB", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "ACSB BACK PAY DEDUCTION-2", "acsbBackPayDeduction2", "NUMBER", "ACSB", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "ACSB BANKRUPTCY AMT CPPD", "acsbBankruptcyAmtCppd", "NUMBER", "ACSB", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "ACSB CODE-1", "acsbCode1", "STRING", "ACSB", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "ACSB CODE-2", "acsbCode2", "STRING", "ACSB", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "ACSB CONTROL NUMBER-1", "acsbControlNumber1", "STRING", "ACSB", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "ACSB CONTROL NUMBER-2", "acsbControlNumber2", "STRING", "ACSB", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "ACSB CURRENT ALLOTMENT-1", "acsbCurrentAllotment1", "NUMBER", "ACSB", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "ACSB CURRENT ALLOTMENT-2", "acsbCurrentAllotment2", "NUMBER", "ACSB", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "ACSB FED/STATE PCT FACTOR-1", "acsbFedStatePctFactor1", "NUMBER", "ACSB", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("249", "ACSB FED/STATE PCT FACTOR-2", "acsbFedStatePctFactor2", "NUMBER", "ACSB", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "MEDICARE AMT WITHHELD CPPD", "medicareAmtWithheldCppd", "NUMBER", "MEDICARE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "MEDICARE AMT WITHHELD QTD", "medicareAmtWithheldQtd", "NUMBER", "MEDICARE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "MEDICARE AMT WITHHELD YTD", "medicareAmtWithheldYtd", "NUMBER", "MEDICARE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "MEDICARE GROSS PAY CPPD", "medicareGrossPayCppd", "NUMBER", "MEDICARE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "GROSS PAY QTD", "grossPayQtd", "NUMBER", "MEDICARE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "GROSS PAY YTD", "grossPayYtd", "NUMBER", "MEDICARE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "MEDICARE STATUS CODE", "medicareStatusCode", "STRING", "MEDICARE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("257", "MEDICARE WAGES PRIOR AGCY YTD", "medicareWagesPriorAgcyYtd", "NUMBER", "MEDICARE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("258", "MSD ACTION CODE-1", "msdActionCode1", "STRING", "MSD1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("259", "MSD ACTION CODE-2", "msdActionCode2", "STRING", "MSD1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "MSD ACTION CODE-3", "msdActionCode3", "STRING", "MSD1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "MSD AMT DUE THIS PERIOD-1", "msdAmtDueThisPeriod1", "NUMBER", "MSD1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "MSD AMT DUE THIS PERIOD-2", "msdAmtDueThisPeriod2", "NUMBER", "MSD1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "MSD AMT DUE THIS PERIOD-3", "msdAmtDueThisPeriod3", "NUMBER", "MSD1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "MSD BRANCH OF SERVICE-1", "msdBranchOfService1", "STRING", "MSD1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "MSD BRANCH OF SERVICE-2", "msdBranchOfService2", "STRING", "MSD1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "MSD BRANCH OF SERVICE-3", "msdBranchOfService3", "STRING", "MSD1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("267", "MSD DATE ENTERED MIL SVC-1", "msdDateEnteredMilSvc1", "DATE_FM", "MSD1", "10", "", List.of(), false));
  }

  private static void addFields_450_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("268", "MSD DATE ENTERED MIL SVC-2", "msdDateEnteredMilSvc2", "DATE_FM", "MSD1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269", "MSD DATE ENTERED MIL SVC-3", "msdDateEnteredMilSvc3", "DATE_FM", "MSD1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "MSD DATE SEPARATED MIL SVC-1", "msdDateSeparatedMilSvc1", "DATE_FM", "MSD1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "MSD DATE SEPARATED MIL SVC-2", "msdDateSeparatedMilSvc2", "DATE_FM", "MSD1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272", "MSD DATE SEPARATED MIL SVC-3", "msdDateSeparatedMilSvc3", "DATE_FM", "MSD1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "MSD LOST TIME-1", "msdLostTime1", "NUMBER", "MSD1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "MSD LOST TIME-2", "msdLostTime2", "NUMBER", "MSD1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "MSD LOST TIME-3", "msdLostTime3", "NUMBER", "MSD1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("276", "MSD AMT FOR INTEREST COMP", "msdAmtForInterestComp", "NUMBER", "MSD2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("277", "MSD AMT PAID YTD", "msdAmtPaidYtd", "NUMBER", "MSD2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "MSD CASH PAYMENT DATE", "msdCashPaymentDate", "DATE_FM", "MSD2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "MSD DEDUCTION CPPD", "msdDeductionCppd", "NUMBER", "MSD2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "MSD DEDUCTION EPPD", "msdDeductionEppd", "NUMBER", "MSD2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "MSD IND", "msdInd", "STRING", "MSD2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("282", "MSD INTEREST AMT CCY", "msdInterestAmtCcy", "NUMBER", "MSD2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("283", "MSD INTEREST AMT PCY", "msdInterestAmtPcy", "NUMBER", "MSD2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284", "MSD INTEREST COMP DATE", "msdInterestCompDate", "DATE_FM", "MSD2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("285", "MSD INTEREST RATE CCY", "msdInterestRateCcy", "NUMBER", "MSD2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("286", "MSD INTEREST RATE PCY", "msdInterestRatePcy", "NUMBER", "MSD2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("287", "MSD TOTAL AMT COLLECTED", "msdTotalAmtCollected", "NUMBER", "MSD2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("288", "MSD TOTAL AMT DUE", "msdTotalAmtDue", "NUMBER", "MSD2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("289", "MSD TOTAL INTEREST AMT", "msdTotalInterestAmt", "NUMBER", "MSD2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "OASDI TAX AMT WITHHELD CPPD", "oasdiTaxAmtWithheldCppd", "NUMBER", "OASDI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "OASDI TAX AMT WITHHELD QTD", "oasdiTaxAmtWithheldQtd", "NUMBER", "OASDI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "OASDI TAX AMT WITHHELD YTD", "oasdiTaxAmtWithheldYtd", "NUMBER", "OASDI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("293", "OASDI TAX GROSS PAY CPPD", "oasdiTaxGrossPayCppd", "NUMBER", "OASDI", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("294", "OASDI TAX GROSS PAY QTD", "oasdiTaxGrossPayQtd", "NUMBER", "OASDI", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("295", "OASDI TAX GROSS PAY YTD", "oasdiTaxGrossPayYtd", "NUMBER", "OASDI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("296", "OASDI TAX VA SHARE CPPD", "oasdiTaxVaShareCppd", "NUMBER", "OASDI", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("297", "OASDI TAX VA SHARE QTD", "oasdiTaxVaShareQtd", "NUMBER", "OASDI", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("298", "OASDI TAX VA SHARE YTD", "oasdiTaxVaShareYtd", "NUMBER", "OASDI", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("299", "OASDI WAGES PRIOR AGCY YTD", "oasdiWagesPriorAgcyYtd", "NUMBER", "OASDI", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "DEBT DEPOSIT ACCT 36F3875 CPPD", "debtDepositAcct36f3875Cppd", "NUMBER", "OTHER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "DEBT DEPOSIT ACCT 36X6875 CPPD", "debtDepositAcct36x6875Cppd", "NUMBER", "OTHER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "DEBT REFUND ACCT 36F3875 CPPD", "debtRefundAcct36f3875Cppd", "NUMBER", "OTHER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "DEBT REFUND ACCT 36X6875 CPPD", "debtRefundAcct36x6875Cppd", "NUMBER", "OTHER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "EMPLOYEE PROVIDED VEHICLE VAL", "employeeProvidedVehicleVal", "NUMBER", "OTHER", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "OCC PRIV TAX DEDUCTION IND", "occPrivTaxDeductionInd", "STRING", "OTHER", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "OTHER DEDUCTION BALANCE-1", "otherDeductionBalance1", "NUMBER", "OTHER", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "OTHER DEDUCTION BALANCE-2", "otherDeductionBalance2", "NUMBER", "OTHER", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "OTHER DEDUCTION BIWEEKLY AMT-1", "otherDeductionBiweeklyAmt1", "NUMBER", "OTHER", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "OTHER DEDUCTION BIWEEKLY AMT-2", "otherDeductionBiweeklyAmt2", "NUMBER", "OTHER", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "OTHER DEDUCTION CODE-1", "otherDeductionCode1", "STRING", "OTHER", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "OTHER DEDUCTION CODE-2", "otherDeductionCode2", "STRING", "OTHER", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "OTHER TAX FROZEN CODE-1", "otherTaxFrozenCode1", "STRING", "OTHER", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313", "OTHER TAX FROZEN CODE-2", "otherTaxFrozenCode2", "STRING", "OTHER", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314", "OTHER TAX GROSS PAY YTD-1", "otherTaxGrossPayYtd1", "NUMBER", "OTHER", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("315", "OTHER TAX GROSS PAY YTD-2", "otherTaxGrossPayYtd2", "NUMBER", "OTHER", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("316", "OTHER TAX GSA CODE-1", "otherTaxGsaCode1", "STRING", "OTHER", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("317", "OTHER TAX GSA CODE-2", "otherTaxGsaCode2", "STRING", "OTHER", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318", "GARAGE DEDUCTION CPPD", "garageDeductionCppd", "NUMBER", "QSGP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319", "GARAGE DEDUCTION EPPD", "garageDeductionEppd", "NUMBER", "QSGP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320", "QUARTERS NON-HSKP DED CPPD", "quartersNonHskpDedCppd", "NUMBER", "QSGP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321", "PARKING DEDUCTION CPPD", "parkingDeductionCppd", "NUMBER", "QSGP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("322", "PARKING DEDUCTION EPPD", "parkingDeductionEppd", "NUMBER", "QSGP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("323", "QUARTERS CODE", "quartersCode", "STRING", "QSGP", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("324", "QUARTERS DEDUCTION EPPD", "quartersDeductionEppd", "NUMBER", "QSGP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("325", "QUARTERS DEDUCTION CPPD", "quartersDeductionCppd", "NUMBER", "QSGP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("326", "QUARTERS STATION", "quartersStation", "STRING", "QSGP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("327", "SUBSISTANCE DEDUCTION CPPD", "subsistanceDeductionCppd", "NUMBER", "QSGP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("328", "SUBSISTANCE DEDUCTION EPPD", "subsistanceDeductionEppd", "NUMBER", "QSGP", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("329", "CSRS DEDUCTION EOPY", "csrsDeductionEopy", "NUMBER", "RETIRE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("330", "CSRS DEDUCTION YTD", "csrsDeductionYtd", "NUMBER", "RETIRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("331", "REEMP ANNUITANT DED EOPY", "reempAnnuitantDedEopy", "NUMBER", "RETIRE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("332", "REEMP ANNUITANT DED YTD", "reempAnnuitantDedYtd", "NUMBER", "RETIRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("333", "FERS DEDUCTION EOPY", "fersDeductionEopy", "NUMBER", "RETIRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("334", "FERS DEDUCTION YTD", "fersDeductionYtd", "NUMBER", "RETIRE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("335", "FERS REDESIGNATED CSRS AMT", "fersRedesignatedCsrsAmt", "NUMBER", "RETIRE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("336", "CSRS REEMP ANNUITANT DED CPPD", "csrsReempAnnuitantDedCppd", "NUMBER", "RETIRE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("337", "RETIREMENT DED CPPD", "retirementDedCppd", "NUMBER", "RETIRE", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("338", "RETIREMENT VA SHARE CPPD", "retirementVaShareCppd", "NUMBER", "RETIRE", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("339", "SAVINGS ALLOTMENT-1 AMT EPPD", "savingsAllotment1AmtEppd", "NUMBER", "SALLOT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("340", "SAVINGS ALLOTMENT-1 AMT CPPD", "savingsAllotment1AmtCppd", "NUMBER", "SALLOT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("341", "SAVINGS ALLOTMENT-2 AMT EPPD", "savingsAllotment2AmtEppd", "NUMBER", "SALLOT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("342", "SAVINGS ALLOTMENT-2 AMT CPPD", "savingsAllotment2AmtCppd", "NUMBER", "SALLOT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("343", "SAVINGS BOND DED SUM CPPD", "savingsBondDedSumCppd", "NUMBER", "BOND1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("344", "SAVINGS BOND-1 ADD LINE-1", "savingsBond1AddLine1", "STRING", "BOND1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("345", "SAVINGS BOND-1 ADD LINE-2", "savingsBond1AddLine2", "STRING", "BOND1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("346", "SAVINGS BOND-1 ADD LINE-3", "savingsBond1AddLine3", "STRING", "BOND1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("347", "SAVINGS BOND-1 BALANCE", "savingsBond1Balance", "NUMBER", "BOND1", "5", "", List.of(), false));
  }

  private static void addFields_450_5(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("348", "SAVINGS BOND-1 BENE CODE", "savingsBond1BeneCode", "STRING", "BOND1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("349", "SAVINGS BOND-1 CO-OWNER", "savingsBond1CoOwner", "STRING", "BOND1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("350", "SAVINGS BOND-1 CO-OWNER SSN", "savingsBond1CoOwnerSsn", "STRING", "BOND1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("351", "SAVINGS BOND-1 DED BALANCE", "savingsBond1DedBalance", "NUMBER", "BOND1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("352", "SAVINGS BOND-1 DED EPPD", "savingsBond1DedEppd", "NUMBER", "BOND1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("353", "SAVINGS BOND-1 DENOMINATION", "savingsBond1Denomination", "STRING", "BOND1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("354", "SAVINGS BOND-1 EFFECTIVE DATE", "savingsBond1EffectiveDate", "DATE_FM", "BOND1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("355", "SAVINGS BOND-1 OWNER", "savingsBond1Owner", "STRING", "BOND1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("356", "SAVINGS BOND-1 OWNER SSN", "savingsBond1OwnerSsn", "STRING", "BOND1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("357", "SAVINGS BOND-1 ZIP CODE", "savingsBond1ZipCode", "STRING", "BOND1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("358", "SAVINGS BOND-2 ADD LINE-1", "savingsBond2AddLine1", "STRING", "BOND2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "SAVINGS BOND-2 ADD LINE-2", "savingsBond2AddLine2", "STRING", "BOND2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "SAVINGS BOND-2 ADD LINE-3", "savingsBond2AddLine3", "STRING", "BOND2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("361", "SAVINGS BOND-2 BALANCE", "savingsBond2Balance", "NUMBER", "BOND2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362", "SAVINGS BOND-2 BENE CODE", "savingsBond2BeneCode", "STRING", "BOND2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("363", "SAVINGS BOND-2 CO-OWNER", "savingsBond2CoOwner", "STRING", "BOND2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("364", "SAVINGS BOND-2 CO-OWNER SSN", "savingsBond2CoOwnerSsn", "STRING", "BOND2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("365", "SAVINGS BOND-2 DED BALANCE", "savingsBond2DedBalance", "NUMBER", "BOND2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("366", "SAVINGS BOND-2 DED EPPD", "savingsBond2DedEppd", "NUMBER", "BOND2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("367", "SAVINGS BOND-2 DENOMINATION", "savingsBond2Denomination", "STRING", "BOND2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("368", "SAVINGS BOND-2 EFFECTIVE DATE", "savingsBond2EffectiveDate", "DATE_FM", "BOND2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("369", "SAVINGS BOND-2 OWNER", "savingsBond2Owner", "STRING", "BOND2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("370", "SAVINGS BOND-2 OWNER SSN", "savingsBond2OwnerSsn", "STRING", "BOND2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("371", "SAVINGS BOND-2 ZIP CODE", "savingsBond2ZipCode", "STRING", "BOND2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("372", "PUERTO RICO STATE TAX EXEMPT", "puertoRicoStateTaxExempt", "NUMBER", "STATE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("373", "STATE TAX-1 ADDNL AMT WITHHELD", "stateTax1AddnlAmtWithheld", "NUMBER", "STATE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("374", "STATE TAX-1 AMT WITHHELD CTPTD", "stateTax1AmtWithheldCtptd", "NUMBER", "STATE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("375", "STATE TAX-1 AMT WITHHELD YTD", "stateTax1AmtWithheldYtd", "NUMBER", "STATE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("376", "STATE TAX-1 AMT WITHHELD CPPD", "stateTax1AmtWithheldCppd", "NUMBER", "STATE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("377", "STATE TAX-1 EXEMPTION CODE-1", "stateTax1ExemptionCode1", "NUMBER", "STATE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("378", "STATE TAX-1 EXEMPTION CODE-2", "stateTax1ExemptionCode2", "NUMBER", "STATE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("379", "STATE TAX-1 GROSS PAY CTPTD", "stateTax1GrossPayCtptd", "NUMBER", "STATE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("380", "STATE TAX-1 GROSS PAY YTD", "stateTax1GrossPayYtd", "NUMBER", "STATE", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("381", "STATE TAX-1 GSA CODE", "stateTax1GsaCode", "STRING", "STATE", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("382", "STATE TAX-1 MARITAL STATUS", "stateTax1MaritalStatus", "STRING", "STATE", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("383", "STATE TAX-1 RESIDENCE STATE", "stateTax1ResidenceState", "STRING", "STATE", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("384", "STATE TAX-2 ADDNL AMT WITHHELD", "stateTax2AddnlAmtWithheld", "NUMBER", "STATE", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("385", "STATE TAX-2 AMT WITHHELD CTPTD", "stateTax2AmtWithheldCtptd", "NUMBER", "STATE", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("386", "STATE TAX-2 AMT WITHHELD YTD", "stateTax2AmtWithheldYtd", "NUMBER", "STATE", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("387", "STATE TAX-2 AMT WITHHELD CPPD", "stateTax2AmtWithheldCppd", "NUMBER", "STATE", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("388", "STATE TAX-2 EXEMPTION CODE-1", "stateTax2ExemptionCode1", "NUMBER", "STATE", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("389", "STATE TAX-2 EXEMPTION CODE-2", "stateTax2ExemptionCode2", "NUMBER", "STATE", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("390", "STATE TAX-2 GROSS PAY CTPTD", "stateTax2GrossPayCtptd", "NUMBER", "STATE", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391", "STATE TAX-2 GROSS PAY YTD", "stateTax2GrossPayYtd", "NUMBER", "STATE", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("392", "STATE TAX-2 GSA CODE", "stateTax2GsaCode", "STRING", "STATE", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("393", "STATE TAX-2 MARITAL STATUS", "stateTax2MaritalStatus", "STRING", "STATE", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("394", "STATE TAX-2 RESIDENCE STATE", "stateTax2ResidenceState", "STRING", "STATE", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("395", "TSP 1-PCT GOV CONTRIB YTD", "tsp1PctGovContribYtd", "NUMBER", "TSP1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("396", "TSP AMT EPPD", "tspAmtEppd", "NUMBER", "TSP1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("397", "TSP BASE PAY AMT YTD", "tspBasePayAmtYtd", "NUMBER", "TSP1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("398", "TSP DED PRIOR APPT YTD", "tspDedPriorApptYtd", "NUMBER", "TSP1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("399", "TSP ELIG", "tspElig", "DATE_FM", "TSP1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "TSP LOAN ACCOUNT NUMBER", "tspLoanAccountNumber", "STRING", "TSP1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "TSP LOAN DED CPPD", "tspLoanDedCppd", "NUMBER", "TSP1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "TSP LOAN DED EPPD", "tspLoanDedEppd", "NUMBER", "TSP1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("403", "TSP MASTER RECORD IND", "tspMasterRecordInd", "STRING", "TSP1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "TSP PCT RATE", "tspPctRate", "NUMBER", "TSP1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "TSP PRIOR TAX YEAR ADJ CODE", "tspPriorTaxYearAdjCode", "STRING", "TSP1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "TSP SERVICE COMPU DATE", "tspServiceCompuDate", "DATE_FM", "TSP1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("407", "TSP SEPARATION CODE", "tspSeparationCode", "STRING", "TSP1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("408", "TSP SEPARATION DATE", "tspSeparationDate", "DATE_FM", "TSP1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("409", "TSP STATUS", "tspStatus", "STRING", "TSP1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "TSP STATUS DATE", "tspStatusDate", "DATE_FM", "TSP1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("411", "TSP VA DEPARTMENT CODE", "tspVaDepartmentCode", "STRING", "TSP1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("412", "TSP VESTING", "tspVesting", "STRING", "TSP1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("413", "TSP CSF EMP DED CPPD", "tspCsfEmpDedCppd", "NUMBER", "TSP2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("414", "TSP CSF DIST PCT", "tspCsfDistPct", "NUMBER", "TSP2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("415", "TSP CSF GOV BASIC CONTRIB", "tspCsfGovBasicContrib", "NUMBER", "TSP2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("416", "TSP CSF GOV CONTRIB DIST PCT", "tspCsfGovContribDistPct", "NUMBER", "TSP2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("417", "TSP CSF GOV MATCH CONTRIB", "tspCsfGovMatchContrib", "NUMBER", "TSP2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("418", "TSP FIF EMP DED CPPD", "tspFifEmpDedCppd", "NUMBER", "TSP2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("419", "TSP FIF DIST PCT", "tspFifDistPct", "NUMBER", "TSP2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "TSP FIF GOV BASIC CONTRIB", "tspFifGovBasicContrib", "NUMBER", "TSP2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("421", "TSP FIF GOV CONTRIB DIST PCT", "tspFifGovContribDistPct", "NUMBER", "TSP2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("422", "TSP FIF GOV MATCH CONTRIB", "tspFifGovMatchContrib", "NUMBER", "TSP2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("423", "TSP GSF EMP DED CPPD", "tspGsfEmpDedCppd", "NUMBER", "TSP2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("424", "TSP GSF DIST PCT", "tspGsfDistPct", "NUMBER", "TSP2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("425", "TSP GSF GOV BASIC CONTRIB", "tspGsfGovBasicContrib", "NUMBER", "TSP2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("426", "TSP GSF GOV CONTRIB DIST PCT", "tspGsfGovContribDistPct", "NUMBER", "TSP2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("427", "TSP GSF GOV MATCH CONTRIB", "tspGsfGovMatchContrib", "NUMBER", "TSP2", "15", "", List.of(), false));
  }

  private static void addFields_450_6(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("428", "UNION CODE-1", "unionCode1", "STRING", "UNION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("429", "UNION CODE-2", "unionCode2", "STRING", "UNION", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("430", "UNION DUES ANNIVERSARY DATE", "unionDuesAnniversaryDate", "DATE_FM", "UNION", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("431", "UNION DUES-1 DEDUCTION CPPD", "unionDues1DeductionCppd", "NUMBER", "UNION", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("432", "UNION DUES-1 DEDUCTION EPPD", "unionDues1DeductionEppd", "NUMBER", "UNION", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("433", "UNION DUES-2 DEDUCTION CPPD", "unionDues2DeductionCppd", "NUMBER", "UNION", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("434", "UNION DUES-2 DEDUCTION EPPD", "unionDues2DeductionEppd", "NUMBER", "UNION", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("435", "VOLUNTARY ALLOTMENT-1 AMT", "voluntaryAllotment1Amt", "NUMBER", "VALLOT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("436", "VOLUNTARY ALLOTMENT AMT CPPD", "voluntaryAllotmentAmtCppd", "NUMBER", "VALLOT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("437", "VOLUNTARY ALLOTMENT-1 CTRL NO", "voluntaryAllotment1CtrlNo", "STRING", "VALLOT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("438", "VOLUNTARY ALLOTMENT-2 AMT", "voluntaryAllotment2Amt", "NUMBER", "VALLOT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439", "VOLUNTARY ALLOTMENT-2 CTRL NO", "voluntaryAllotment2CtrlNo", "STRING", "VALLOT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439.1", "VOLUNTARY ALLOTMENT-3 AMT", "voluntaryAllotment3Amt", "NUMBER", "VALLOT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439.2", "VOLUNTARY ALLOTMENT-3 CTRL NO", "voluntaryAllotment3CtrlNo", "STRING", "VALLOT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439.3", "VOLUNTARY ALLOTMENT-4 AMT", "voluntaryAllotment4Amt", "NUMBER", "VALLOT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439.4", "VOLUNTARY ALLOTMENT-4 CTRL NO", "voluntaryAllotment4CtrlNo", "STRING", "VALLOT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("440", "BANK ACCOUNT NUMBER", "bankAccountNumber", "STRING", "MISC4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "BANK ACCOUNT TYPE", "bankAccountType", "STRING", "MISC4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("442", "BANK EFT ROUTING NUMBER", "bankEftRoutingNumber", "STRING", "MISC4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("443", "BULK CHECK OPTION", "bulkCheckOption", "STRING", "MISC4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("444", "CHECK DISTRIBUTION CODE", "checkDistributionCode", "STRING", "MISC4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445", "EARNED INCOME CREDIT AMT CPPD", "earnedIncomeCreditAmtCppd", "NUMBER", "MISC4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("446", "EARNED INCOME CREDIT AMT EPPD", "earnedIncomeCreditAmtEppd", "NUMBER", "MISC4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("447", "EARNED INCOME CREDIT AMT YTD", "earnedIncomeCreditAmtYtd", "NUMBER", "MISC4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("448", "EARNED INCOME CREDIT CODE", "earnedIncomeCreditCode", "STRING", "MISC4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("449", "FINAL PAY IND", "finalPayInd", "STRING", "MISC4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("450", "FTE EQUIVALENT", "fteEquivalent", "NUMBER", "MISC4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("451", "LABOR DIST CODE-1 FUND CTRL PT", "laborDistCode1FundCtrlPt", "STRING", "MISC4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("452", "INTMT EMP DAYS WORKED PROB PD", "intmtEmpDaysWorkedProbPd", "NUMBER", "MISC4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("453", "INTMT EMP DAYS WORKED STEP", "intmtEmpDaysWorkedStep", "NUMBER", "MISC4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("454", "INTMT EMP DAYS WORKED YTD", "intmtEmpDaysWorkedYtd", "NUMBER", "MISC4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("455", "LAST PPD PROCESSED", "lastPpdProcessed", "STRING", "MISC4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("456", "MONTHLY ANNUITY", "monthlyAnnuity", "NUMBER", "MISC4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("457", "SEVERANCE PAY AMT CPPD", "severancePayAmtCppd", "NUMBER", "MISC4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("458", "LABOR DIST CODE-1 COST CTR/ORG", "laborDistCode1CostCtrOrg", "STRING", "0", "49", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("459", "VERIFIED FICA/MED WAGE DIFF", "verifiedFicaMedWageDiff", "NUMBER", "MISC4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460", "AL NON-ACCRUAL IND", "alNonAccrualInd", "STRING", "ANNUAL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("461", "ANNUAL LEAVE CREDIT HOURS", "annualLeaveCreditHours", "NUMBER", "ANNUAL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("462", "ANNUAL LEAVE CURRENT BALANCE", "annualLeaveCurrentBalance", "NUMBER", "ANNUAL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("463", "ANNUAL LEAVE EARNED LYTD", "annualLeaveEarnedLytd", "NUMBER", "ANNUAL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("464", "ANNUAL LEAVE EOPY BALANCE", "annualLeaveEopyBalance", "NUMBER", "ANNUAL", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("465", "ANNUAL LEAVE USED CPPD", "annualLeaveUsedCppd", "NUMBER", "ANNUAL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("466", "ANNUAL LEAVE USED LYTD", "annualLeaveUsedLytd", "NUMBER", "ANNUAL", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("467", "LEAVE ACCRUAL ELIG IND NPPD", "leaveAccrualEligIndNppd", "STRING", "ANNUAL", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("468", "NONPAY ANNUAL LEAVE USED CPPD", "nonpayAnnualLeaveUsedCppd", "NUMBER", "ANNUAL", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("469", "RESTORED ANNUAL LEAVE BAL-1", "restoredAnnualLeaveBal1", "NUMBER", "ANNUAL", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("470", "RESTORED ANNUAL LEAVE BAL-2", "restoredAnnualLeaveBal2", "NUMBER", "ANNUAL", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("471", "RESTORED ANNUAL LEAVE YEAR-1", "restoredAnnualLeaveYear1", "STRING", "ANNUAL", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("472", "RESTORED ANNUAL LEAVE YEAR-2", "restoredAnnualLeaveYear2", "STRING", "ANNUAL", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("473", "BAYLOR PLAN AL CURRENT BAL", "baylorPlanAlCurrentBal", "NUMBER", "BAYLOR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("474", "BAYLOR PLAN AL EOPY BAL", "baylorPlanAlEopyBal", "NUMBER", "BAYLOR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("475", "BAYLOR PLAN AL USED LYTD", "baylorPlanAlUsedLytd", "NUMBER", "BAYLOR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("476", "BAYLOR PLAN LWOP CCY", "baylorPlanLwopCcy", "NUMBER", "BAYLOR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("477", "BAYLOR PLAN LWOP LYTD", "baylorPlanLwopLytd", "NUMBER", "BAYLOR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("478", "BAYLOR PLAN LWOP PROB PD", "baylorPlanLwopProbPd", "NUMBER", "BAYLOR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("479", "BAYLOR PLAN LWOP SINCE PROM", "baylorPlanLwopSinceProm", "NUMBER", "BAYLOR", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("480", "BAYLOR PLAN LWOP THIS STEP", "baylorPlanLwopThisStep", "NUMBER", "BAYLOR", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("481", "BAYLOR PLAN RESTORED AL BAL-1", "baylorPlanRestoredAlBal1", "NUMBER", "BAYLOR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("482", "BAYLOR PLAN RESTORED AL BAL-2", "baylorPlanRestoredAlBal2", "NUMBER", "BAYLOR", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("483", "BAYLOR PLAN RESTORED AL YEAR-1", "baylorPlanRestoredAlYear1", "STRING", "BAYLOR", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("484", "BAYLOR PLAN RESTORED AL YEAR-2", "baylorPlanRestoredAlYear2", "STRING", "BAYLOR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("485", "BAYLOR PLAN SL CURRENT BAL", "baylorPlanSlCurrentBal", "NUMBER", "BAYLOR", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("486", "BAYLOR PLAN SL EOPY BAL", "baylorPlanSlEopyBal", "NUMBER", "BAYLOR", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("487", "BAYLOR PLAN SL USED LYTD", "baylorPlanSlUsedLytd", "NUMBER", "BAYLOR", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("488", "COMPTIME/CREDIT HRS BAL PPD1", "comptimeCreditHrsBalPpd1", "NUMBER", "COMP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("489", "COMPTIME/CREDIT HRS BAL PPD2", "comptimeCreditHrsBalPpd2", "NUMBER", "COMP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("490", "COMPTIME/CREDIT HRS BAL PPD3", "comptimeCreditHrsBalPpd3", "NUMBER", "COMP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("491", "COMPTIME/CREDIT HRS BAL PPD4", "comptimeCreditHrsBalPpd4", "NUMBER", "COMP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("492", "COMPTIME/CREDIT HRS BAL PPD5", "comptimeCreditHrsBalPpd5", "NUMBER", "COMP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("493", "COMPTIME/CREDIT HRS BAL PPD6", "comptimeCreditHrsBalPpd6", "NUMBER", "COMP", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("494", "COMPTIME/CREDIT HRS BAL PPD7", "comptimeCreditHrsBalPpd7", "NUMBER", "COMP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("495", "COMPTIME/CREDIT HRS BAL PPD8", "comptimeCreditHrsBalPpd8", "NUMBER", "COMP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("496", "COMPTIME/CREDIT HRS BALANCE", "comptimeCreditHrsBalance", "NUMBER", "COMP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("497", "COMPTIME/CREDIT HRS PPD1 NAME", "comptimeCreditHrsPpd1Name", "STRING", "COMP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("498", "COMPTIME/CREDIT HRS PPD2 NAME", "comptimeCreditHrsPpd2Name", "STRING", "COMP", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("499", "COMPTIME/CREDIT HRS PPD3 NAME", "comptimeCreditHrsPpd3Name", "STRING", "COMP", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COMPTIME/CREDIT HRS PPD4 NAME", "comptimeCreditHrsPpd4Name", "STRING", "COMP", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "COMPTIME/CREDIT HRS PPD5 NAME", "comptimeCreditHrsPpd5Name", "STRING", "COMP", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "COMPTIME/CREDIT HRS PPD6 NAME", "comptimeCreditHrsPpd6Name", "STRING", "COMP", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "COMPTIME/CREDIT HRS PPD7 NAME", "comptimeCreditHrsPpd7Name", "STRING", "COMP", "16", "", List.of(), false));
  }

  private static void addFields_450_7(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("504", "COMPTIME/CREDIT HRS PPD8 NAME", "comptimeCreditHrsPpd8Name", "STRING", "COMP", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "COMPTIME/CREDIT HRS USED CPPD", "comptimeCreditHrsUsedCppd", "NUMBER", "COMP", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "MILITARY LEAVE BALANCE", "militaryLeaveBalance", "NUMBER", "MILITARY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "MILITARY LEAVE ELIGIBILITY IND", "militaryLeaveEligibilityInd", "STRING", "MILITARY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507.1", "MILITARY LEAVE TYPE", "militaryLeaveType", "NUMBER", "MILITARY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507.2", "MILITARY LEAVE USED CPPD", "militaryLeaveUsedCppd", "NUMBER", "MILITARY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "FROZEN SICK LEAVE", "frozenSickLeave", "NUMBER", "SICK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "TOTAL SICK LEAVE CREDIT HOURS", "totalSickLeaveCreditHours", "NUMBER", "SICK", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "TOTAL SICK LEAVE BALANCE", "totalSickLeaveBalance", "NUMBER", "SICK", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "TOTAL SICK LEAVE EARNED", "totalSickLeaveEarned", "NUMBER", "SICK", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "TOTAL SICK LEAVE EOPY BALANCE", "totalSickLeaveEopyBalance", "NUMBER", "SICK", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "TOTAL SICK LEAVE USED CPPD", "totalSickLeaveUsedCppd", "NUMBER", "SICK", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("514", "TOTAL SICK LEAVE USED LYTD", "totalSickLeaveUsedLytd", "NUMBER", "SICK", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("515", "EXTENDED LWOP IND", "extendedLwopInd", "STRING", "LWOP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("516", "INTER-AGENCY LWOP IND", "interAgencyLwopInd", "STRING", "LWOP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("517", "LWOP CCY", "lwopCcy", "NUMBER", "LWOP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("518", "LWOP CONTROL UNITS LYTD", "lwopControlUnitsLytd", "NUMBER", "LWOP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("519", "LWOP HOURS/DAYS CPPD", "lwopHoursDaysCppd", "NUMBER", "LWOP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "LWOP LYTD", "lwopLytd", "NUMBER", "LWOP", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521", "LWOP PROB PD", "lwopProbPd", "NUMBER", "LWOP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("522", "LWOP SINCE PROM", "lwopSinceProm", "NUMBER", "LWOP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("523", "LWOP THIS STEP", "lwopThisStep", "NUMBER", "LWOP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("524", "LWOP WG/PW PYTD", "lwopWgPwPytd", "NUMBER", "LWOP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("525", "ANNUAL LEAVE LUMP SUM AMT", "annualLeaveLumpSumAmt", "NUMBER", "LUMPSUM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("526", "ANNUAL LEAVE LUMP SUM HRS/DAYS", "annualLeaveLumpSumHrsDays", "NUMBER", "LUMPSUM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("527", "COLA AMT CPPD", "colaAmtCppd", "NUMBER", "COLA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("528", "COLA AMT YTD", "colaAmtYtd", "NUMBER", "COLA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("529", "COLA", "cola", "NUMBER", "COLA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("530", "UNSCHEDULED HOURS", "unscheduledHours", "NUMBER", "MISC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("531", "FLSA OVERTIME WEEK CODE CPPD", "flsaOvertimeWeekCodeCppd", "STRING", "MISC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("532", "MOVING EXPENSES CPPD", "movingExpensesCppd", "NUMBER", "MISC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("533", "PURCHASE AND HIRE CASH PAYMENT", "purchaseAndHireCashPayment", "NUMBER", "MISC", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("534", "BASE PAY AMT PRIOR TO RET COV", "basePayAmtPriorToRetCov", "NUMBER", "PAY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("535", "BASE PAY CHANGE PPD", "basePayChangePpd", "STRING", "PAY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("536", "BASE PAY CHANGE YEAR", "basePayChangeYear", "STRING", "PAY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537", "BASE PAY CPPD", "basePayCppd", "NUMBER", "PAY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("538", "REEMP ANNUITANT BASE PAY REDUC", "reempAnnuitantBasePayReduc", "NUMBER", "PAY", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("539", "BASE PAY SUBJECT TO CSRS", "basePaySubjectToCsrs", "NUMBER", "PAY", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("540", "GROSS PAY CPPD", "grossPayCppd", "NUMBER", "PAY", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("541", "NET PAY CPPD", "netPayCppd", "NUMBER", "PAY", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("542", "NET PAY OUT-OF-SYSTEM AMT CPPD", "netPayOutOfSystemAmtCppd", "NUMBER", "PAY", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("543", "AUO AMT CPPD", "auoAmtCppd", "NUMBER", "PREMIUM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("544", "AUO PERCENT", "auoPercent", "NUMBER", "PREMIUM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("545", "ENVIRONMENTAL HAZARD HRS CPPD", "environmentalHazardHrsCppd", "NUMBER", "PREMIUM", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("546", "HOLIDAY AMT", "holidayAmt", "NUMBER", "PREMIUM", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("547", "HOLIDAY HOURS", "holidayHours", "NUMBER", "PREMIUM", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("548", "PREMIUM PAY IND", "premiumPayInd", "STRING", "PREMIUM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("549", "NIGHT DIFF AMT CPPD", "nightDiffAmtCppd", "NUMBER", "PREMIUM", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("550", "NIGHT DIFF HRS CPPD", "nightDiffHrsCppd", "NUMBER", "PREMIUM", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("551", "NIGHT DIFF IND", "nightDiffInd", "STRING", "PREMIUM", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("552", "ON CALL AMT CPPD", "onCallAmtCppd", "NUMBER", "PREMIUM", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("553", "ON CALL HRS CPPD", "onCallHrsCppd", "NUMBER", "PREMIUM", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("554", "OVERTIME AMT CPPD", "overtimeAmtCppd", "NUMBER", "PREMIUM", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("555", "OVERTIME HOURS CPPD", "overtimeHoursCppd", "NUMBER", "PREMIUM", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("556", "PREMIUM PAY PCT", "premiumPayPct", "NUMBER", "PREMIUM", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("557", "POST DIFF AMT CPPD", "postDiffAmtCppd", "NUMBER", "PREMIUM", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("558", "SATURDAY AMT CPPD", "saturdayAmtCppd", "NUMBER", "PREMIUM", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("559", "STANDBY AMT CPPD", "standbyAmtCppd", "NUMBER", "PREMIUM", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("560", "SUNDAY AMT CPPD", "sundayAmtCppd", "NUMBER", "PREMIUM", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("561", "SUNDAY HRS CPPD", "sundayHrsCppd", "NUMBER", "PREMIUM", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("562", "REG HOURS AT OT RATE", "regHoursAtOtRate", "NUMBER", "PREMIUM", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("563", "UNIFORM ALLOWANCE AMT CPPD", "uniformAllowanceAmtCppd", "NUMBER", "UNIFORM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("564", "UNIFORM ALLOWANCE EFF DATE", "uniformAllowanceEffDate", "DATE_FM", "UNIFORM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("565", "UNIFORM ALLOWANCE HOURLY RATE", "uniformAllowanceHourlyRate", "NUMBER", "UNIFORM", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("566", "VCS 301 COST ACCOUNT", "vcs301CostAccount", "NUMBER", "VCS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("567", "VCS 302 COST ACCOUNT", "vcs302CostAccount", "NUMBER", "VCS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("568", "VCS 303 COST ACCOUNT", "vcs303CostAccount", "NUMBER", "VCS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("569", "VCS 304 COST ACCOUNT", "vcs304CostAccount", "NUMBER", "VCS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("570", "VCS 601 COST ACCOUNT", "vcs601CostAccount", "NUMBER", "VCS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("571", "VCS 601 COST ACCOUNT SUBCODE", "vcs601CostAccountSubcode", "STRING", "VCS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("572", "VCS 701 COST ACCOUNT", "vcs701CostAccount", "NUMBER", "VCS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("573", "VCS 702 COST ACCOUNT", "vcs702CostAccount", "NUMBER", "VCS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("574", "VCS 703 COST ACCOUNT", "vcs703CostAccount", "NUMBER", "VCS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("575", "VCS 704 COST ACCOUNT", "vcs704CostAccount", "NUMBER", "VCS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("576", "VCS 706 COST ACCOUNT", "vcs706CostAccount", "NUMBER", "VCS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("577", "VCS 709 COST ACCOUNT", "vcs709CostAccount", "NUMBER", "VCS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("578", "VCS ADDNL OPTIONAL LIFE INS", "vcsAddnlOptionalLifeIns", "NUMBER", "VCS", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("579", "VCS AREA", "vcsArea", "STRING", "VCS", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("580", "VCS BASIC LIFE INS UNITS", "vcsBasicLifeInsUnits", "NUMBER", "VCS", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("581", "VCS COMMISSION PERCENT", "vcsCommissionPercent", "NUMBER", "VCS", "16", "", List.of(), false));
  }

  private static void addFields_450_8(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("582", "VCS HRLY RATE FOR LEAVE/HOL", "vcsHrlyRateForLeaveHol", "NUMBER", "VCS", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("583", "VCS LEAVE COST ADJUSTMENT AMT", "vcsLeaveCostAdjustmentAmt", "NUMBER", "VCS", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("584", "VCS LEAVE LIABILITY", "vcsLeaveLiability", "NUMBER", "VCS", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("585", "VCS MINWAGE CD PW CPPD", "vcsMinwageCdPwCppd", "NUMBER", "VCS", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("586", "VCS SALE SUM PW CPPD", "vcsSaleSumPwCppd", "NUMBER", "VCS", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("586.1", "VCS ALLOTMENT AMT", "vcsAllotmentAmt", "NUMBER", "VCS", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("587", "INCENTIVE AWARD", "incentiveAward", "NUMBER", "AWARDS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("587.1", "PERFORMANCE AWARD", "performanceAward", "NUMBER", "AWARDS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("587.2", "TRAVEL SAVINGS AWARD", "travelSavingsAward", "NUMBER", "AWARDS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("588", "PMRS PERFORMANCE AWARD AMT", "pmrsPerformanceAwardAmt", "NUMBER", "AWARDS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("589", "SES PERFORMANCE AWARD AMT CPPD", "sesPerformanceAwardAmtCppd", "NUMBER", "AWARDS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("590", "DUTY STATION", "dutyStation", "STRING", "1", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("591", "NORMAL HOURS", "normalHours", "STRING", "0", "50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("592", "ANNUAL LEAVE USED CPPD (HOURS)", "annualLeaveUsedCppdHours", "NUMBER", "ANNUAL", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("593", "TOTAL SICK LEAVE HRS USED CPPD", "totalSickLeaveHrsUsedCppd", "NUMBER", "SICK", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("594", "GROSS PAY PLUS BENEFITS CPPD", "grossPayPlusBenefitsCppd", "NUMBER", "PAY", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("595", "RELOCATION BONUS", "relocationBonus", "NUMBER", "MISC", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("596", "RECRUITMENT BONUS", "recruitmentBonus", "NUMBER", "MISC", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("597", "HAZARD PAY DIFFERENTIAL", "hazardPayDifferential", "NUMBER", "MISC", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("598", "NONPAY HOURS CPPD", "nonpayHoursCppd", "NUMBER", "1", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("599", "LWOP HOURS CPPD", "lwopHoursCppd", "NUMBER", "LWOP", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "WGI DUE DATE", "wgiDueDate", "DATE_FM", "0", "51", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "SPECIALIZED SKILLS IND", "specializedSkillsInd", "STRING", "MISC", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "ANNUITANT IND", "annuitantInd", "STRING", "MISC", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("603", "VET STATUS", "vetStatus", "STRING", "MISC", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("604", "LEVEL", "level", "STRING", "MISC", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("605", "SCHEDULE NUMBER", "scheduleNumber", "STRING", "MISC", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("606", "STAFFING DIFFERENTIAL PCT", "staffingDifferentialPct", "NUMBER", "MISC", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("606.1", "STAFFING DIFFERENTIAL", "staffingDifferential", "NUMBER", "MISC", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("607", "SUPERVISORY DIFFERENTIAL", "supervisoryDifferential", "NUMBER", "MISC", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("607.1", "SUPERVISORY DIFFERENTIAL CPPD", "supervisoryDifferentialCppd", "NUMBER", "MISC", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608", "RETENTION ALLOWANCE PCT", "retentionAllowancePct", "NUMBER", "MISC", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608.1", "RETENTION ALLOWANCE", "retentionAllowance", "NUMBER", "MISC", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("609", "JOB SHARE", "jobShare", "STRING", "MISC", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("610", "OVERTIME HOURS WK 1", "overtimeHoursWk1", "NUMBER", "PREMIUM1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("611", "OVERTIME HOURS WK 2", "overtimeHoursWk2", "NUMBER", "PREMIUM1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("612", "OVERTIME AMT WK 1", "overtimeAmtWk1", "NUMBER", "PREMIUM1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("613", "OVERTIME AMT WK 2", "overtimeAmtWk2", "NUMBER", "PREMIUM1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("614", "HRS EXCESS 8 DAY WK 1", "hrsExcess8DayWk1", "NUMBER", "PREMIUM1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("615", "HRS EXCESS 8 DAY WK 2", "hrsExcess8DayWk2", "NUMBER", "PREMIUM1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("616", "HRS EXCESS 8 DAY AMT WK 1", "hrsExcess8DayAmtWk1", "NUMBER", "PREMIUM1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("617", "HRS EXCESS 8 DAY AMT WK 2", "hrsExcess8DayAmtWk2", "NUMBER", "PREMIUM1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("618", "REG HOURS AT OT RATE WK 1", "regHoursAtOtRateWk1", "NUMBER", "PREMIUM1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("619", "REG HOURS AT OT RATE WK 2", "regHoursAtOtRateWk2", "NUMBER", "PREMIUM1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("620", "REG HOURS AT OT RATE AMT WK 1", "regHoursAtOtRateAmtWk1", "NUMBER", "PREMIUM1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("621", "REG HOURS AT OT RATE AMT WK 2", "regHoursAtOtRateAmtWk2", "NUMBER", "PREMIUM1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("622", "NON-OVERTIME HOURS", "nonOvertimeHours", "NUMBER", "PREMIUM1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623", "NON-OVERTIME AMT", "nonOvertimeAmt", "NUMBER", "PREMIUM1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("624", "OT ON HOL HOURS", "otOnHolHours", "NUMBER", "PREMIUM1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("625", "OT ON HOL AMT", "otOnHolAmt", "NUMBER", "PREMIUM1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("626", "TRAINING WK 1", "trainingWk1", "NUMBER", "PREMIUM1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("627", "TRAINING WK 2", "trainingWk2", "NUMBER", "PREMIUM1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("628", "TRAVEL HOURS WK 1", "travelHoursWk1", "NUMBER", "PREMIUM1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("629", "TRAVEL HOURS WK 2", "travelHoursWk2", "NUMBER", "PREMIUM1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("630", "TRAVEL OVERTIME WK 1", "travelOvertimeWk1", "NUMBER", "PREMIUM1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("631", "TRAVEL OVERTIME WK 2", "travelOvertimeWk2", "NUMBER", "PREMIUM1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("632", "MI REVIEW GROUP", "miReviewGroup", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("633", "MANDATORY CLASS", "mandatoryClass", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("634", "TELEWORK INDICATOR", "teleworkIndicator", "STRING", "1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "NEW PERSON", "newPerson", "POINTER", "200", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "GEOGRAPHIC LOCATION PAY", "geographicLocationPay", "NUMBER", "T38", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("702", "EXCEPTIONAL QUALIFICATIONS", "exceptionalQualifications", "NUMBER", "T38", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("703", "POSITION RESPONSIBILITY", "positionResponsibility", "NUMBER", "T38", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("704", "SCARCE SPECIALTY PAY", "scarceSpecialtyPay", "NUMBER", "T38", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("705", "PHYSICIAN AND DENTIST PAY CAP", "physicianAndDentistPayCap", "NUMBER", "T38", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("706", "TAX GARNISHMENT-1", "taxGarnishment1", "NUMBER", "ACSB", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("707", "TAX GARNISHMENT-2", "taxGarnishment2", "NUMBER", "ACSB", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("708", "COMMERCIAL GARNISHMENT-1", "commercialGarnishment1", "NUMBER", "ACSB", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("709", "COMMERCIAL GARNISHMENT-2", "commercialGarnishment2", "NUMBER", "ACSB", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("710", "CARE/BEREAVE LEAVE USED CPPD", "careBereaveLeaveUsedCppd", "NUMBER", "SICK", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("711", "CARE/BEREAVE LEAVE USED LYTD", "careBereaveLeaveUsedLytd", "NUMBER", "SICK", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("712", "ADOPTION LEAVE USED CPPD", "adoptionLeaveUsedCppd", "NUMBER", "SICK", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("713", "ADOPTION LEAVE USED LYTD", "adoptionLeaveUsedLytd", "NUMBER", "SICK", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("714", "OTHER SICK LEAVE USED CPPD", "otherSickLeaveUsedCppd", "NUMBER", "SICK", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("715", "OTHER SICK LEAVE USED LYTD", "otherSickLeaveUsedLytd", "NUMBER", "SICK", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("716", "DONOR LEAVE USED CPPD", "donorLeaveUsedCppd", "NUMBER", "SICK", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("717", "DONOR LEAVE USED LYTD", "donorLeaveUsedLytd", "NUMBER", "SICK", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("718", "SAVINGS BOND-1 TYPE", "savingsBond1Type", "STRING", "BOND1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("719", "SAVINGS BOND-2 TYPE", "savingsBond2Type", "STRING", "BOND2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "SAVINGS BOND-3 ADD LINE-1", "savingsBond3AddLine1", "STRING", "BOND3", "1", "", List.of(), false));
  }

  private static void addFields_450_9(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("721", "SAVINGS BOND-3 ADD LINE-2", "savingsBond3AddLine2", "STRING", "BOND3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("722", "SAVINGS BOND-3 ADD LINE-3", "savingsBond3AddLine3", "STRING", "BOND3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("723", "SAVINGS BOND-3 BALANCE", "savingsBond3Balance", "NUMBER", "BOND3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("724", "SAVINGS BOND-3 BENE CODE", "savingsBond3BeneCode", "STRING", "BOND3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("725", "SAVINGS BOND-3 CO-OWNER", "savingsBond3CoOwner", "STRING", "BOND3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("726", "SAVINGS BOND-3 CO-OWNER SSN", "savingsBond3CoOwnerSsn", "STRING", "BOND3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("727", "SAVINGS BOND-3 DED BALANCE", "savingsBond3DedBalance", "NUMBER", "BOND3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("728", "SAVINGS BOND-3 DED EPPD", "savingsBond3DedEppd", "NUMBER", "BOND3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("729", "SAVINGS BOND-3 DENOMINATION", "savingsBond3Denomination", "STRING", "BOND3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("730", "SAVINGS BOND-3 EFFECTIVE DATE", "savingsBond3EffectiveDate", "DATE_FM", "BOND3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("731", "SAVINGS BOND-3 OWNER", "savingsBond3Owner", "STRING", "BOND3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("732", "SAVINGS BOND-3 OWNER SSN", "savingsBond3OwnerSsn", "STRING", "BOND3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("733", "SAVINGS BOND-3 ZIP CODE", "savingsBond3ZipCode", "STRING", "BOND3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("734", "SAVINGS BOND-3 TYPE", "savingsBond3Type", "STRING", "BOND3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("735", "SAVINGS BOND-4 ADD LINE-1", "savingsBond4AddLine1", "STRING", "BOND4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("736", "SAVINGS BOND-4 ADD LINE-2", "savingsBond4AddLine2", "STRING", "BOND4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("737", "SAVINGS BOND-4 ADD LINE-3", "savingsBond4AddLine3", "STRING", "BOND4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("738", "SAVINGS BOND-4 BALANCE", "savingsBond4Balance", "NUMBER", "BOND4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("739", "SAVINGS BOND-4 BENE CODE", "savingsBond4BeneCode", "STRING", "BOND4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("740", "SAVINGS BOND-4 CO-OWNER", "savingsBond4CoOwner", "STRING", "BOND4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741", "SAVINGS BOND-4 CO-OWNER SSN", "savingsBond4CoOwnerSsn", "STRING", "BOND4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("742", "SAVINGS BOND-4 DED BALANCE", "savingsBond4DedBalance", "NUMBER", "BOND4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743", "SAVINGS BOND-4 DED EPPD", "savingsBond4DedEppd", "NUMBER", "BOND4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("744", "SAVINGS BOND-4 DENOMINATION", "savingsBond4Denomination", "STRING", "BOND4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("745", "SAVINGS BOND-4 EFFECTIVE DATE", "savingsBond4EffectiveDate", "DATE_FM", "BOND4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("746", "SAVINGS BOND-4 OWNER", "savingsBond4Owner", "STRING", "BOND4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747", "SAVINGS BOND-4 OWNER SSN", "savingsBond4OwnerSsn", "STRING", "BOND4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("748", "SAVINGS BOND-4 ZIP CODE", "savingsBond4ZipCode", "STRING", "BOND4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("749", "SAVINGS BOND-4 TYPE", "savingsBond4Type", "STRING", "BOND4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("750", "FLTCIP INDICATOR", "fltcipIndicator", "STRING", "FLTCIP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("751", "FLTCIP CPPD", "fltcipCppd", "NUMBER", "FLTCIP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("752", "FED EMP HLTH BENE CRT ORD IND", "fedEmpHlthBeneCrtOrdInd", "STRING", "FED", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("753", "EARNINGS & LEAVE PRT SELECTION", "earningsLeavePrtSelection", "STRING", "ADD", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("754", "FEDERAL TAX LOCK-IN INDICATOR", "federalTaxLockInIndicator", "STRING", "FED", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("755", "LABOR DIST CODE CHANGED BY", "laborDistCodeChangedBy", "POINTER", "LDAUDIT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("755.1", "TYPE OF INTERFACE", "typeOfInterface", "STRING", "LDAUDIT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("756", "LABOR DIST CODE EDIT DATE", "laborDistCodeEditDate", "DATE_FM", "LDAUDIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("757", "LABOR DISTRIBUTION", "laborDistribution", "MULTIPLE", "LD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("758", "HLTH CARE FLEX SPEND ACCT YTD", "hlthCareFlexSpendAcctYtd", "NUMBER", "FSA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("759", "HLTH CARE FLEX SPEND ACCT CPPD", "hlthCareFlexSpendAcctCppd", "NUMBER", "FSA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("760", "DPNT CARE FLEX SPEND ACCT YTD", "dpntCareFlexSpendAcctYtd", "NUMBER", "FSA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("761", "DPNT CARE FLEX SPEND ACCT CPPD", "dpntCareFlexSpendAcctCppd", "NUMBER", "FSA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("762", "TAX GARNISHMENT-3", "taxGarnishment3", "NUMBER", "ACSB", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("763", "TAX GARNISHMENT-4", "taxGarnishment4", "NUMBER", "ACSB", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("764", "COMMERCIAL GARNISHMENT-3", "commercialGarnishment3", "NUMBER", "ACSB", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("765", "COMMERCIAL GARNISHMENT-4", "commercialGarnishment4", "NUMBER", "ACSB", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "Enumeration Initiated", "enumerationInitiated", "DATE_FM", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Enumeration Completed", "enumerationCompleted", "DATE_FM", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "Requires Transmission", "requiresTransmission", "SET_OF_CODES", "MPI", "3", "", List.of("Y:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_450() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(769);
    addFields_450_0(list);
    addFields_450_1(list);
    addFields_450_2(list);
    addFields_450_3(list);
    addFields_450_4(list);
    addFields_450_5(list);
    addFields_450_6(list);
    addFields_450_7(list);
    addFields_450_8(list);
    addFields_450_9(list);
    return new FileManDD.FileSchema("450", "PAID EMPLOYEE", "^PRSPC(", List.copyOf(list));
  }

  private static void addFields_450_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE", "date", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_450_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_450_11_0(list);
    return new FileManDD.FileSchema("450.11", "PAID DOWNLOAD MESSAGE ERROR", "^PRSD(450.11,", List.copyOf(list));
  }

  private static void addFields_450_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("R:RECEIVED", "S:SERVED"), false));
    list.add(new FileManDD.FieldSpec("3", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_450_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_450_12_0(list);
    return new FileManDD.FileSchema("450.12", "PAID DOWNLOAD MESSAGE", "^PRSD(450.12,", List.copyOf(list));
  }

  private static void addFields_451_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAY PERIOD", "payPeriod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "RELEASE HISTORY", "releaseHistory", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VA NURSE", "vaNurse", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_451() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_451_0(list);
    return new FileManDD.FileSchema("451", "POC DAILY TIME RECORDS", "^PRSN(451,", List.copyOf(list));
  }

  private static void addFields_451_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ROLE", "role", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ASSIGNMENT", "assignment", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CATEGORY", "category", "SET_OF_CODES", "0", "4", "", List.of("DC:DIRECT CARE", "HS:HOSPITAL SUPPORT (CONSULTIVE)", "AP:ADVANCED PRACTICE", "AN:ADMINISTRATIVE", "AT:ACADEMIC/TRAINEE"), false));
  }

  private static FileManDD.FileSchema buildSchema_451_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_451_1_0(list);
    return new FileManDD.FileSchema("451.1", "NURSE ROLE", "^PRSN(451.1,", List.copyOf(list));
  }

  private static void addFields_451_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE OF TIME CODE", "typeOfTimeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "ETA TYPE OF TIME", "etaTypeOfTime", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_451_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_451_4_0(list);
    return new FileManDD.FileSchema("451.4", "POC TYPE OF TIME", "^PRSN(451.4,", List.copyOf(list));
  }

  private static void addFields_451_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORK CODE", "workCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WORK DESCRIPTION", "workDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_451_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_451_5_0(list);
    return new FileManDD.FileSchema("451.5", "TYPE OF WORK", "^PRSN(451.5,", List.copyOf(list));
  }

  private static void addFields_451_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OVERTIME CODE", "overtimeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OVERTIME DESCRIPTION", "overtimeDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_451_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_451_6_0(list);
    return new FileManDD.FileSchema("451.6", "REASON FOR OVERTIME", "^PRSN(451.6,", List.copyOf(list));
  }

  private static void addFields_451_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NURSE INSTITUTION", "nurseInstitution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATION NUMBER", "stationNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TIME CARD RELEASE VERSION #", "timeCardReleaseVersion", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NURSE ID", "nurseId", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PAID EMPLOYEE IEN", "paidEmployeeIen", "POINTER", "0", "6", "450", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "POC TIME RECORD DATE", "pocTimeRecordDate", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "START TIME", "startTime", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STOP TIME", "stopTime", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "POC TYPE OF TIME", "pocTypeOfTime", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "POC NURSE LOCATION", "pocNurseLocation", "POINTER", "0", "11", "211.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "OVERTIME MANDATORY", "overtimeMandatory", "SET_OF_CODES", "0", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "OVERTIME REASON", "overtimeReason", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "POC TYPE OF WORK", "pocTypeOfWork", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RELEASE DATE", "releaseDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NURSE T&L UNIT", "nurseTLUnit", "POINTER", "0", "16", "455.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_451_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_451_7_0(list);
    return new FileManDD.FileSchema("451.7", "POC DAILY ACTIVITY EXTRACTION", "^PRSN(451.7,", List.copyOf(list));
  }

  private static void addFields_452_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STUDENT NAME", "studentName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROGRAM/CLASS TITLE", "programClassTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BEGINNING DATE", "beginningDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "PRSE PROGRAM/CLASS LENGTH HRS", "prseProgramClassLengthHrs", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "CLASS HRS DURING ON-DUTY TIME", "classHrsDuringOnDutyTime", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "CLASS HRS DURING OFF-DUTY TIME", "classHrsDuringOffDutyTime", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "PROGRAM/CLASS SUPPLIER", "programClassSupplier", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROGRAM/CLASS CATEGORY", "programClassCategory", "POINTER", "0", "5", "452.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.1", "PURPOSE OF TRAINING", "purposeOfTraining", "POINTER", "2", "1", "452.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF EDUCATION", "typeOfEducation", "SET_OF_CODES", "0", "21", "", List.of("M:MANDATORY INSERVICE", "O:OTHER TRAINING", "C:CONTINUING EDUCATION", "W:WARD INSERVICE"), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE OF TRAINING", "sourceOfTraining", "SET_OF_CODES", "0", "7", "", List.of("1:VA", "2:INTERAGENCY", "3:NON-GOVERNMENT (Designed for VA)", "4:NON-GOVERNMENT (e.g. Institution, Company or University)", "5:STATE OR LOCAL GOVERNMENT"), false));
    list.add(new FileManDD.FieldSpec("7", "STUDENT EXPENSE", "studentExpense", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACCREDITING ORGANIZATION", "accreditingOrganization", "POINTER", "0", "9", "452.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CONTACT HOURS", "contactHours", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "C.E.U.s", "cEUS", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "S.S.N.", "sSN", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "CODE FOR OLDE", "codeForOlde", "SET_OF_CODES", "0", "12", "", List.of("Y:CODED", "N:NOT CODED"), false));
    list.add(new FileManDD.FieldSpec("12", "SPONSORING SERVICE", "sponsoringService", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ENDING DATE", "endingDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "PROGRAM/CLASS LOCATION", "programClassLocation", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LOCAL NON-LOCAL", "localNonLocal", "SET_OF_CODES", "6", "1", "", List.of("L:LOCAL", "N:NON-LOCAL"), true));
    list.add(new FileManDD.FieldSpec("15", "GOVERNMENT FUNDED", "governmentFunded", "SET_OF_CODES", "0", "22", "", List.of("G:GOVERNMENT FUNDED", "E:EMPLOYEE FUNDED"), false));
    list.add(new FileManDD.FieldSpec("16", "HOURS A/A REQUESTED", "hoursAARequested", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HOURS A/A GRANTED", "hoursAAGranted", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DIRECT COST", "directCost", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "INDIRECT COST", "indirectCost", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ROUTINE/NON-ROUTINE", "routineNonRoutine", "SET_OF_CODES", "0", "4", "", List.of("R:ROUTINE", "N:NON-ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("33", "SVC REASON", "svcReason", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "FUNDS REQUESTED", "fundsRequested", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "FUNDS AUTHORIZED", "fundsAuthorized", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "C.E.U. COMMENTS", "cEUComments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_452_0(list);
    return new FileManDD.FileSchema("452", "PRSE STUDENT EDUCATION TRACKING", "^PRSE(452,", List.copyOf(list));
  }

  private static void addFields_452_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROGRAM/CLASS TITLE", "programClassTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRSE PROGRAM/CLASS LENGTH HRS", "prseProgramClassLengthHrs", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REQUIRED FREQUENCY", "requiredFrequency", "SET_OF_CODES", "0", "6", "", List.of("1M:MONTHLY", "3M:QUARTERLY", "6M:TWICE YEARLY", "1Y:ONCE YEARLY", "2Y:EVERY TWO YEARS", "3Y:EVERY THREE YEARS", "1T:ONE TIME ONLY"), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF EDUCATION", "typeOfEducation", "SET_OF_CODES", "0", "7", "", List.of("M:Mandatory Inservice", "C:Continuing Education", "O:Other Training", "W:Ward Inservice"), true));
    list.add(new FileManDD.FieldSpec("6", "SERVICE", "service", "POINTER", "0", "8", "454.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "OPEN/CLOSED", "openClosed", "SET_OF_CODES", "0", "9", "", List.of("1:CLOSED", "0:OPEN"), true));
    list.add(new FileManDD.FieldSpec("8", "OBJECTIVE(S)", "objectiveS", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_452_1_0(list);
    return new FileManDD.FileSchema("452.1", "PRSE PROGRAM/CLASS", "^PRSE(452.1,", List.copyOf(list));
  }

  private static void addFields_452_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRESENTER/SUPPLIER", "presenterSupplier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADDRESS", "address", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "ADDRESS2", "address2", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CITY", "city", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATE", "state", "POINTER", "0", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TELEPHONE", "telephone", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PROGRAM/CLASS", "programClass", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_452_2_0(list);
    return new FileManDD.FileSchema("452.2", "PRSE EDUCATION PROGRAM/CLASS SUPPLIER", "^PRSE(452.2,", List.copyOf(list));
  }

  private static void addFields_452_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "SERVICE", "service", "POINTER", "0", "2", "454.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MANDATORY CLASSES", "mandatoryClasses", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_452_3_0(list);
    return new FileManDD.FileSchema("452.3", "PRSE MANDATORY TRAINING (MI) CLASS GROUP", "^PRSE(452.3,", List.copyOf(list));
  }

  private static void addFields_452_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROGRAM CATEGORY", "programCategory", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PAID CODE", "paidCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PROGRAM/CLASS", "programClass", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "0", "3", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_452_4_0(list);
    return new FileManDD.FileSchema("452.4", "PRSE EDUCATION PROGRAM/CLASS CATEGORY", "^PRSE(452.4,", List.copyOf(list));
  }

  private static void addFields_452_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEDIA SOURCE", "mediaSource", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_452_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_452_5_0(list);
    return new FileManDD.FileSchema("452.5", "PRSE EDUCATION PRESENTATION MEDIA", "^PRSE(452.5,", List.copyOf(list));
  }

  private static void addFields_452_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PURPOSE OF TRAINING", "purposeOfTraining", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PAID CODE", "paidCode", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_452_51_0(list);
    return new FileManDD.FileSchema("452.51", "PRSE EMPLOYEE PURPOSE OF TRAINING", "^PRSE(452.51,", List.copyOf(list));
  }

  private static void addFields_452_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON FOR EMPLOYEE TRAINING", "reasonForEmployeeTraining", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_452_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_452_6_0(list);
    return new FileManDD.FileSchema("452.6", "PRSE SVC REASONS FOR TRAINING", "^PRSE(452.6,", List.copyOf(list));
  }

  private static void addFields_452_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRSE OFFLINE/ON-LINE", "prseOfflineOnLine", "SET_OF_CODES", "OFF", "1", "", List.of("1:OFF-LINE", "0:ON-LINE"), false));
    list.add(new FileManDD.FieldSpec("2", "PRSE INITIALIZATION SWITCH", "prseInitializationSwitch", "NUMBER", "INIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUPPLIER/PRESENTER LAYGO", "supplierPresenterLaygo", "SET_OF_CODES", "0", "4", "", List.of("1:LAYGO ACCESS", "0:NO LAYGO ACCESS"), false));
    list.add(new FileManDD.FieldSpec("4", "STATION NAME", "stationName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NEW PERSON FILE ACCESS", "newPersonFileAccess", "SET_OF_CODES", "0", "3", "", List.of("1:ACCESS TO NEW PERSON FILE", "0:NO ACCESS TO NEW PERSON FILE"), false));
  }

  private static FileManDD.FileSchema buildSchema_452_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_452_7_0(list);
    return new FileManDD.FileSchema("452.7", "PRSE PARAMETERS", "^PRSE(452.7,", List.copyOf(list));
  }

  private static void addFields_452_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLASS NAME", "className", "POINTER", "0", "1", "452.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LOCAL/NON-LOCAL CLASS", "localNonLocalClass", "SET_OF_CODES", "0", "2", "", List.of("L:LOCAL CLASS", "N:NON-LOCAL CLASS"), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF MEDIA", "typeOfMedia", "POINTER", "0", "3", "452.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "SPONSORING SERVICE/SECTION", "sponsoringServiceSection", "POINTER", "0", "21", "454.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "GOVERNMENT FUNDED", "governmentFunded", "SET_OF_CODES", "0", "4", "", List.of("G:GOVERNMENT FUNDED", "E:EMPLOYEE FUNDED"), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF CLASS", "typeOfClass", "SET_OF_CODES", "0", "5", "", List.of("M:MANDATORY", "C:CONTINUING EDUCATION", "O:OTHER TRAINING", "W:WARD INSERVICE"), true));
    list.add(new FileManDD.FieldSpec("5", "ROUTINE/NON-ROUTINE", "routineNonRoutine", "SET_OF_CODES", "0", "6", "", List.of("R:ROUTINE", "N:NON-ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE OF TRAINING", "sourceOfTraining", "SET_OF_CODES", "0", "7", "", List.of("1:V.A.", "2:INTERAGENCY (e.g. Courses given by (OPM)", "3:NON-GOVERNMENT (Designed for V.A.)", "4:N0N-GOVERNMENT (e.g. Institution, Company or Unversity)", "5:STATE OR LOCAL GOVERNMENT"), true));
    list.add(new FileManDD.FieldSpec("7", "ACCREDITING ORGANIZATION", "accreditingOrganization", "POINTER", "0", "8", "452.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "CLASS HRS DURING ON-DUTY TIME", "classHrsDuringOnDutyTime", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CLASS HRS DURING OFF-DUTY TIME", "classHrsDuringOffDutyTime", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "CEUs", "ceus", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.6", "CONTACT HOURS", "contactHours", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CLASS CATEGORY", "classCategory", "POINTER", "0", "10", "452.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PURPOSE OF CLASS", "purposeOfClass", "POINTER", "0", "12", "452.51", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "CODE FOR OLDE", "codeForOlde", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("15", "PRSE PROGRAM/CLASS LENGTH HRS", "prseProgramClassLengthHrs", "NUMBER", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("77", "SERVICE REASON FOR CLASS", "serviceReasonForClass", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "START DATE/TIME OF CLASS", "startDateTimeOfClass", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_452_8_0(list);
    return new FileManDD.FileSchema("452.8", "PRSE EDUCATION REGISTRATION", "^PRSE(452.8,", List.copyOf(list));
  }

  private static void addFields_452_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCREDITATION BOARD", "accreditationBoard", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADDRESS", "address", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ADDRESS2", "address2", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CITY", "city", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATE", "state", "POINTER", "0", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TELEPHONE", "telephone", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_452_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_452_9_0(list);
    return new FileManDD.FileSchema("452.9", "PRSE EDUCATION ACCREDITATION ORGANIZATIONS", "^PRSE(452.9,", List.copyOf(list));
  }

  private static void addFields_454_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OCCUPATION SERIES/TITLE", "occupationSeriesTitle", "MULTIPLE", "OCC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PERFORMANCE/PROFICIENCY RATING", "performanceProficiencyRating", "MULTIPLE", "PPR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PAY BASIS", "payBasis", "MULTIPLE", "PB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VETERANS PREFERENCE", "veteransPreference", "MULTIPLE", "VET", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE OF APPOINTMENT", "typeOfAppointment", "MULTIPLE", "TA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EDUCATION", "education", "MULTIPLE", "EDU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FEGLI", "fegli", "MULTIPLE", "FEG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACADEMIC TITLE", "academicTitle", "MULTIPLE", "ACA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PAY RATE DETERMINANT", "payRateDeterminant", "MULTIPLE", "PRD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "COUNTRY", "country", "MULTIPLE", "CTY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SPECIAL PAY AGREEMENT", "specialPayAgreement", "MULTIPLE", "SPQ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NO AGREEMENT REASON", "noAgreementReason", "MULTIPLE", "SPN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PRIOR VA EXPERIENCE", "priorVaExperience", "MULTIPLE", "PVA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "POSITION PREFERENCE", "positionPreference", "MULTIPLE", "POP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "GEOGRAPHICAL PREFERENCE", "geographicalPreference", "MULTIPLE", "GEP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "FOLLOWUP CODE", "followupCode", "MULTIPLE", "PUC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SEX", "sex", "MULTIPLE", "SEX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CITIZENSHIP", "citizenship", "MULTIPLE", "CIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "FUNCTIONAL CODE", "functionalCode", "MULTIPLE", "FUN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "FLSA CODE", "flsaCode", "MULTIPLE", "FLS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DUTY BASIS", "dutyBasis", "MULTIPLE", "DB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "RETIREMENT", "retirement", "MULTIPLE", "RET", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "LEAVE GROUP", "leaveGroup", "MULTIPLE", "LVG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CENTRALIZED POSITION INDICATOR", "centralizedPositionIndicator", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SES POSITION OCCUPIED", "sesPositionOccupied", "MULTIPLE", "SES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "MEDICAL MOS", "medicalMos", "MULTIPLE", "MOS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PREAPPOINTMENT EXPERIENCE", "preappointmentExperience", "MULTIPLE", "PEX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CLINICAL EXPERIENCE", "clinicalExperience", "MULTIPLE", "ACE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DIPLOMATE", "diplomate", "MULTIPLE", "DIP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "NATURE OF ACTION", "natureOfAction", "MULTIPLE", "NOA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ASSIGNMENT CODE", "assignmentCode", "MULTIPLE", "ASS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "INSTRUCTIONAL PROGRAM", "instructionalProgram", "MULTIPLE", "MAJ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "LEGAL AUTHORITY CODE", "legalAuthorityCode", "MULTIPLE", "CSA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "BRANCH OF SERVICE", "branchOfService", "MULTIPLE", "BOS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "EARNED INCOME TAX", "earnedIncomeTax", "MULTIPLE", "EIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "MEDICARE TAX STATUS", "medicareTaxStatus", "MULTIPLE", "MED", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "BOND DENOMINATION", "bondDenomination", "MULTIPLE", "BOD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "BOND CO-OWNER/BENEFICIARY", "bondCoOwnerBeneficiary", "MULTIPLE", "BOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "TSP STATUS", "tspStatus", "MULTIPLE", "TSS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "FILING STATUS", "filingStatus", "MULTIPLE", "MAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "E & L CODE", "eLCode", "MULTIPLE", "EAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "601 COST ACCOUNT SUBCODE", "f91_601CostAccountSubcode", "MULTIPLE", "CAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "HEALTH INSURANCE CODE", "healthInsuranceCode", "MULTIPLE", "IIC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "BUS CODE", "busCode", "MULTIPLE", "BUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "COST CENTER/ORGANIZATION", "costCenterOrganization", "MULTIPLE", "ORG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "COMPRESSED/FLEXITIME CODE", "compressedFlexitimeCode", "MULTIPLE", "COM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "STATE GSA CODE", "stateGsaCode", "MULTIPLE", "GSA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "COMPETITIVE LEVEL", "competitiveLevel", "MULTIPLE", "CL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "SPECIAL CALC INDICATOR", "specialCalcIndicator", "MULTIPLE", "SPC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "FUNCTIONAL EXPERIENCE", "functionalExperience", "MULTIPLE", "FE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "SPECIAL PROGRAM", "specialProgram", "MULTIPLE", "SP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "TRAINING PROGRAM", "trainingProgram", "MULTIPLE", "TP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "BULK CHECK OPTION", "bulkCheckOption", "MULTIPLE", "BCO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "LIMITATION CODE", "limitationCode", "MULTIPLE", "LIM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "CHECK DISTRIBUTION CODE", "checkDistributionCode", "MULTIPLE", "CDC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "OCC PRIV TAX DEDUCTION IND", "occPrivTaxDeductionInd", "MULTIPLE", "OPT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "BANK ACCOUNT TYPE", "bankAccountType", "MULTIPLE", "BAT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "TSP SEPARATION CODE", "tspSeparationCode", "MULTIPLE", "TSC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "COST CENTER", "costCenter", "MULTIPLE", "CC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "ANNUITANT INDICATOR", "annuitantIndicator", "MULTIPLE", "ANN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "VET STATUS", "vetStatus", "MULTIPLE", "VSI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "DUTY STATION", "dutyStation", "MULTIPLE", "DTY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PAY PLAN", "payPlan", "MULTIPLE", "PP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "TYPE OF INTERFACE", "typeOfInterface", "MULTIPLE", "TOI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "TELEWORK INDICATOR", "teleworkIndicator", "MULTIPLE", "TW", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_454() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(66);
    addFields_454_0(list);
    return new FileManDD.FileSchema("454", "PAID CODE FILES", "^PRSP(454,", List.copyOf(list));
  }

  private static void addFields_454_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MED CARE APPROPRIATED (Y/N?)", "medCareAppropriatedYN", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "COMPILATION DATE", "compilationDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FTE CEILING", "fteCeiling", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FTE MD CEILING", "fteMdCeiling", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FTE RN CEILING", "fteRnCeiling", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FTE LPN CEILING", "fteLpnCeiling", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FTE NA CEILING", "fteNaCeiling", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FULL-TIME PERMANENT COUNT", "fullTimePermanentCount", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FULL-TIME TEMPORARY COUNT", "fullTimeTemporaryCount", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PART-TIME PERMANENT COUNT", "partTimePermanentCount", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PART-TIME PERMANENT FTE", "partTimePermanentFte", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PART-TIME TEMPORARY COUNT", "partTimeTemporaryCount", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PART-TIME TEMPORARY FTE", "partTimeTemporaryFte", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INTERMITTENT COUNT", "intermittentCount", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "INTERMITTENT FTE", "intermittentFte", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TRAINEE/STIPEND/RES COUNT", "traineeStipendResCount", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TRAINEE/STIPEND/RES FTE", "traineeStipendResFte", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SUMMER AID/SIS COUNT", "summerAidSisCount", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TOTAL COUNT", "totalCount", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TOTAL FTE", "totalFte", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VARIANCE", "variance", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FULL-TIME PERMANENT MD COUNT", "fullTimePermanentMdCount", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FULL-TIME TEMPORARY MD COUNT", "fullTimeTemporaryMdCount", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PART-TIME PERMANENT MD COUNT", "partTimePermanentMdCount", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PART-TIME PERMANENT MD FTE", "partTimePermanentMdFte", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PART-TIME TEMPORARY MD COUNT", "partTimeTemporaryMdCount", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PART-TIME TEMPORARY MD FTE", "partTimeTemporaryMdFte", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "INTERMITTENT MD COUNT", "intermittentMdCount", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "INTERMITTENT MD FTE", "intermittentMdFte", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "TRAINEE/STIPEND/RES MD COUNT", "traineeStipendResMdCount", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "TRAINEE/STIPEND/RES MD FTE", "traineeStipendResMdFte", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUMMER AID/SIS MD COUNT", "summerAidSisMdCount", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TOTAL MD COUNT", "totalMdCount", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "TOTAL MD FTE", "totalMdFte", "NUMBER", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MD VARIANCE", "mdVariance", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "FULL-TIME PERMANENT RN COUNT", "fullTimePermanentRnCount", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "FULL-TIME TEMPORARY RN COUNT", "fullTimeTemporaryRnCount", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PART-TIME PERMANENT RN COUNT", "partTimePermanentRnCount", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PART-TIME PERMANENT RN FTE", "partTimePermanentRnFte", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PART-TIME TEMPORARY RN COUNT", "partTimeTemporaryRnCount", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PART-TIME TEMPORARY RN FTE", "partTimeTemporaryRnFte", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "INTERMITTENT RN COUNT", "intermittentRnCount", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "INTERMITTENT RN FTE", "intermittentRnFte", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "TRAINEE/STIPEND/RES RN COUNT", "traineeStipendResRnCount", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "TRAINEE/STIPEND/RES RN FTE", "traineeStipendResRnFte", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "SUMMER AID/SIS RN COUNT", "summerAidSisRnCount", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TOTAL RN COUNT", "totalRnCount", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "TOTAL RN FTE", "totalRnFte", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "RN VARIANCE", "rnVariance", "NUMBER", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "FULL-TIME PERMANENT LPN COUNT", "fullTimePermanentLpnCount", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "FULL-TIME TEMPORARY LPN COUNT", "fullTimeTemporaryLpnCount", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PART-TIME PERMANENT LPN COUNT", "partTimePermanentLpnCount", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PART-TIME PERMANENT LPN FTE", "partTimePermanentLpnFte", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PART-TIME TEMPORARY LPN COUNT", "partTimeTemporaryLpnCount", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "PART-TIME TEMPORARY LPN FTE", "partTimeTemporaryLpnFte", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "INTERMITTENT LPN COUNT", "intermittentLpnCount", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "INTERMITTENT LPN FTE", "intermittentLpnFte", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "TRAINEE/STIPEND/RES LPN COUNT", "traineeStipendResLpnCount", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "TRAINEE/STIPEND/RES LPN FTE", "traineeStipendResLpnFte", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "SUMMER AID/SIS LPN COUNT", "summerAidSisLpnCount", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TOTAL LPN COUNT", "totalLpnCount", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "TOTAL LPN FTE", "totalLpnFte", "NUMBER", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LPN VARIANCE", "lpnVariance", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "FULL-TIME PERMANENT NA COUNT", "fullTimePermanentNaCount", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FULL-TIME TEMPORARY NA COUNT", "fullTimeTemporaryNaCount", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PART-TIME PERMANENT NA COUNT", "partTimePermanentNaCount", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PART-TIME PERMANENT NA FTE", "partTimePermanentNaFte", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "PART-TIME TEMPORARY NA COUNT", "partTimeTemporaryNaCount", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PART-TIME TEMPORARY NA FTE", "partTimeTemporaryNaFte", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "INTERMITTENT NA COUNT", "intermittentNaCount", "NUMBER", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "INTERMITTENT NA FTE", "intermittentNaFte", "NUMBER", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "TRAINEE/STIPEND/RES NA COUNT", "traineeStipendResNaCount", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "TRAINEE/STIPEND/RES NA FTE", "traineeStipendResNaFte", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "SUMMER AID/SIS NA COUNT", "summerAidSisNaCount", "NUMBER", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TOTAL NA COUNT", "totalNaCount", "NUMBER", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "TOTAL NA FTE", "totalNaFte", "NUMBER", "5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "NA VARIANCE", "naVariance", "NUMBER", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "SALARY TOTAL YTD", "salaryTotalYtd", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "SALARY TOTAL PROJECTED", "salaryTotalProjected", "NUMBER", "6", "2", "", List.of(), false));
  }

  private static void addFields_454_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80", "LWOP COUNT", "lwopCount", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LWOP MD COUNT", "lwopMdCount", "NUMBER", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "FEE COUNT", "feeCount", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "FEE MD COUNT", "feeMdCount", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "LWOP RN COUNT", "lwopRnCount", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "FEE RN COUNT", "feeRnCount", "NUMBER", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "LWOP LPN COUNT", "lwopLpnCount", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "FEE LPN COUNT", "feeLpnCount", "NUMBER", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "LWOP NA COUNT", "lwopNaCount", "NUMBER", "5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "FEE NA COUNT", "feeNaCount", "NUMBER", "5", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_454_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_454_1_0(list);
    addFields_454_1_1(list);
    return new FileManDD.FileSchema("454.1", "PAID COST CENTER/ORGANIZATION", "^PRSP(454.1,", List.copyOf(list));
  }

  private static void addFields_455_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR #", "error", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE", "message", "WORD_PROCESSING", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_455_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_455_1_0(list);
    return new FileManDD.FileSchema("455.1", "8B ERROR MESSAGE", "^PRST(455.1,", List.copyOf(list));
  }

  private static void addFields_455_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CURRENT PAY PERIOD STATUS", "currentPayPeriodStatus", "SET_OF_CODES", "0", "3", "", List.of("T:TIMEKEEPER CLOSED", "P:PAYROLL REVIEWED", "X:SENT TO AUSTIN"), false));
    list.add(new FileManDD.FieldSpec("10", "TIMEKEEPER", "timekeeper", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SUPERVISOR", "supervisor", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OT/CT APPROVER", "otCtApprover", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATION #", "station", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.5", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "1", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SERVICE", "service", "POINTER", "0", "5", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SECTION", "section", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ENTITLED TO PREMIUMS?", "entitledToPremiums", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("24", "TIME SLEEP-TIME BEGINS", "timeSleepTimeBegins", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "POC DATA ENTRY PERSONNEL", "pocDataEntryPersonnel", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "POC DATA APPROVAL PERSONNEL", "pocDataApprovalPersonnel", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PENDING CERTIFICATION ACTIONS", "pendingCertificationActions", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PENDING OT/PPA ACTIONS", "pendingOtPpaActions", "NUMBER", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_455_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_455_5_0(list);
    return new FileManDD.FileSchema("455.5", "T&L UNIT", "^PRST(455.5,", List.copyOf(list));
  }

  private static void addFields_456_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SEND AWS BULLETIN", "sendAwsBulletin", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "AWS 9MO BULLETIN COUNT", "aws9moBulletinCount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AWS BULLETIN LIMIT", "awsBulletinLimit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AWS 36-40 BULLETIN COUNT", "aws3640BulletinCount", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACCESS TO NURSES FOR POC DATA", "accessToNursesForPocData", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_456() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_456_0(list);
    return new FileManDD.FileSchema("456", "PAID PARAMETERS", "^PRST(456,", List.copyOf(list));
  }

  private static void addFields_457_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TOUR HOURS", "tourHours", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MEAL TIME", "mealTime", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ASSOCIATED T&L UNIT", "associatedTLUnit", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AVAILABLE TO ALL T&L'S?", "availableToAllTLS", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "TWO-DAY TOUR?", "twoDayTour", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "REGULAR HOURS", "regularHours", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "PREMIUM MEAL TIME?", "premiumMealTime", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "START TIME-1", "startTime1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STOP TIME-1", "stopTime1", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SPECIAL CODE-1", "specialCode1", "POINTER", "1", "3", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "START TIME-2", "startTime2", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STOP TIME-2", "stopTime2", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SPECIAL CODE-2", "specialCode2", "POINTER", "1", "6", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "START TIME-3", "startTime3", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "STOP TIME-3", "stopTime3", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SPECIAL CODE-3", "specialCode3", "POINTER", "1", "9", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "START TIME-4", "startTime4", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "STOP TIME-4", "stopTime4", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SPECIAL CODE-4", "specialCode4", "POINTER", "1", "12", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "START TIME-5", "startTime5", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "STOP TIME-5", "stopTime5", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SPECIAL CODE-5", "specialCode5", "POINTER", "1", "15", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "START TIME-6", "startTime6", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "STOP TIME-6", "stopTime6", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "SPECIAL CODE-6", "specialCode6", "POINTER", "1", "18", "457.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "START TIME-7", "startTime7", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "STOP TIME-7", "stopTime7", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SPECIAL CODE-7", "specialCode7", "STRING", "1", "21", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_457_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_457_1_0(list);
    return new FileManDD.FileSchema("457.1", "TOUR OF DUTY", "^PRST(457.1,", List.copyOf(list));
  }

  private static void addFields_457_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF TIME", "typeOfTime", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LONG DESCRIPTION", "longDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SHORT NAME", "shortName", "STRING", "0", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_457_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_457_2_0(list);
    return new FileManDD.FileSchema("457.2", "SPECIAL TOUR INDICATOR", "^PRST(457.2,", List.copyOf(list));
  }

  private static void addFields_457_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LONG DESCRIPTION", "longDescription", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_457_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_457_3_0(list);
    return new FileManDD.FileSchema("457.3", "TYPE OF TIME", "^PRST(457.3,", List.copyOf(list));
  }

  private static void addFields_457_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "APPLICABLE TYPES OF TIME", "applicableTypesOfTime", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_457_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_457_4_0(list);
    return new FileManDD.FileSchema("457.4", "TIME REMARKS", "^PRST(457.4,", List.copyOf(list));
  }

  private static void addFields_457_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "ENTITLEMENT STRING", "entitlementString", "STRING", "1", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_457_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_457_5_0(list);
    return new FileManDD.FileSchema("457.5", "PAY ENTITLEMENT", "^PRST(457.5,", List.copyOf(list));
  }

  private static void addFields_457_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HAZARD/ENVIR. DIFF.", "hazardEnvirDiff", "SET_OF_CODES", "0", "2", "", List.of("H:HAZARD", "E:ENVIR. DIFF."), true));
    list.add(new FileManDD.FieldSpec("2", "PREMIUM %", "premium", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_457_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_457_6_0(list);
    return new FileManDD.FileSchema("457.6", "ENVIRONMENTAL DIFFERENTIALS", "^PRST(457.6,", List.copyOf(list));
  }

  private static void addFields_458_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAY PERIOD", "payPeriod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TRANSMITTING CLERK", "transmittingClerk", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TRANSMITTING DATE/TIME", "transmittingDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TOTAL # EMPLOYEES TRANSMITTED", "totalEmployeesTransmitted", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TOTAL # RECORDS TRANSMITTED", "totalRecordsTransmitted", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE 1", "date1", "DATE_FM", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DATE 2", "date2", "DATE_FM", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "DATE 3", "date3", "DATE_FM", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "DATE 4", "date4", "DATE_FM", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "DATE 5", "date5", "DATE_FM", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "DATE 6", "date6", "DATE_FM", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "DATE 7", "date7", "DATE_FM", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "DATE 8", "date8", "DATE_FM", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "DATE 9", "date9", "DATE_FM", "1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "DATE 10", "date10", "DATE_FM", "1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DATE 11", "date11", "DATE_FM", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "DATE 12", "date12", "DATE_FM", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "DATE 13", "date13", "DATE_FM", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "DATE 14", "date14", "DATE_FM", "1", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "PRINT DATE 1", "printDate1", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "PRINT DATE 2", "printDate2", "STRING", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "PRINT DATE 3", "printDate3", "STRING", "2", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("33", "PRINT DATE 4", "printDate4", "STRING", "2", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("34", "PRINT DATE 5", "printDate5", "STRING", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("35", "PRINT DATE 6", "printDate6", "STRING", "2", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("36", "PRINT DATE 7", "printDate7", "STRING", "2", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("37", "PRINT DATE 8", "printDate8", "STRING", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("38", "PRINT DATE 9", "printDate9", "STRING", "2", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("39", "PRINT DATE 10", "printDate10", "STRING", "2", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("40", "PRINT DATE 11", "printDate11", "STRING", "2", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("41", "PRINT DATE 12", "printDate12", "STRING", "2", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT DATE 13", "printDate13", "STRING", "2", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("43", "PRINT DATE 14", "printDate14", "STRING", "2", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "MESSAGES TRANSMITTED", "messagesTransmitted", "MULTIPLE", "X", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_458_0(list);
    return new FileManDD.FileSchema("458", "TIME & ATTENDANCE RECORDS", "^PRST(458,", List.copyOf(list));
  }

  private static void addFields_458_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE #", "sequence", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "POINTER", "0", "2", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FROM DATE", "fromDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FROM TIME", "fromTime", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TO DATE", "toDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TO TIME", "toTime", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF LEAVE", "typeOfLeave", "SET_OF_CODES", "0", "7", "", List.of("AL:Annual Leave", "SL:Sick Leave", "WP:Without Pay", "CU:CompTime/CreditHrs", "AA:Authorized Absence", "ML:Military Leave", "RL:Restored Leave", "NL:NP Annual Leave", "CB:Family Care", "AD:Adoption", "DL:Donor Leave"), true));
    list.add(new FileManDD.FieldSpec("7", "REMARKS", "remarks", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("R:Requested", "A:Approved", "D:Disapproved", "X:Cancelled"), false));
    list.add(new FileManDD.FieldSpec("9", "ENTERED BY", "enteredBy", "POINTER", "0", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "SUPERVISOR", "supervisor", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SUPR. ACTION DATE/TIME", "suprActionDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUPR. ES", "suprEs", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SUPR. COMMENT", "suprComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ESTIMATED HOURS/DAYS", "estimatedHoursDays", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "DAYS OR HOURS", "daysOrHours", "SET_OF_CODES", "0", "16", "", List.of("D:DAYS", "H:HOURS"), false));
  }

  private static FileManDD.FileSchema buildSchema_458_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_458_1_0(list);
    return new FileManDD.FileSchema("458.1", "LEAVE REQUESTS", "^PRST(458.1,", List.copyOf(list));
  }

  private static void addFields_458_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE #", "sequence", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "POINTER", "0", "2", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REQUESTED WORK DATE", "requestedWorkDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE SCHEDULED", "dateScheduled", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF TIME", "typeOfTime", "SET_OF_CODES", "0", "5", "", List.of("OT:OVERTIME", "CT:COMP TIME/CREDIT HRS."), true));
    list.add(new FileManDD.FieldSpec("5", "HOURS REQUESTED", "hoursRequested", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "JUSTIFICATION", "justification", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "COST ESTIMATE", "costEstimate", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "STATUS", "status", "SET_OF_CODES", "0", "8", "", List.of("R:Requested", "S:Supr. App.", "A:Approved", "D:Disapproved", "X:Cancelled"), true));
    list.add(new FileManDD.FieldSpec("11", "T&L WORKED", "tLWorked", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ENTRY PERSON", "entryPerson", "POINTER", "0", "11", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "SUPERVISOR", "supervisor", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SUPR. ACTION DATE/TIME", "suprActionDateTime", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SUPR. ES", "suprEs", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SUPR. COMMENT", "suprComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "APPROVER", "approver", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "APPR. DATE/TIME", "apprDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "APPR. ES", "apprEs", "STRING", "0", "18", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_458_2_0(list);
    return new FileManDD.FileSchema("458.2", "OT/CT REQUESTS", "^PRST(458.2,", List.copyOf(list));
  }

  private static void addFields_458_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE #", "sequence", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "POINTER", "0", "2", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FROM DATE", "fromDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FROM TIME", "fromTime", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MEAL TIME", "mealTime", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TO TIME", "toTime", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF EXPOSURE", "typeOfExposure", "POINTER", "0", "7", "457.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "JUSTIFICATION", "justification", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("R:Requested", "A:Approved", "D:Disapproved", "X:Cancelled"), false));
    list.add(new FileManDD.FieldSpec("9", "ENTERED BY", "enteredBy", "POINTER", "0", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "SUPERVISOR", "supervisor", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SUPR. ACTION DATE/TIME", "suprActionDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUPR. ES", "suprEs", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SUPR. COMMENT", "suprComment", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_458_3_0(list);
    return new FileManDD.FileSchema("458.3", "ENVIRONMENTAL DIFF. REQUESTS", "^PRST(458.3,", List.copyOf(list));
  }

  private static void addFields_458_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FROM DATE", "fromDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TO DATE", "toDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EMPLOYEE", "employee", "POINTER", "0", "3", "450", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME UPDATED", "dateTimeUpdated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("A:ACTIVE", "X:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec("6", "REMARKS", "remarks", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_458_4_0(list);
    return new FileManDD.FileSchema("458.4", "PT PHYSICIAN EXTENDED ABSENCE", "^PRST(458.4,", List.copyOf(list));
  }

  private static void addFields_458_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE #", "sequence", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "POINTER", "0", "2", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE", "date", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "START TIME", "startTime", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF EXCEPTION", "typeOfException", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLEARED?", "cleared", "SET_OF_CODES", "0", "6", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("6", "CLEARING CLERK", "clearingClerk", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME CLEARED", "dateTimeCleared", "DATE_FM", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_458_5_0(list);
    return new FileManDD.FileSchema("458.5", "PRIOR PP EXCEPTIONS", "^PRST(458.5,", List.copyOf(list));
  }

  private static void addFields_458_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "POINTER", "0", "2", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PAY PERIOD", "payPeriod", "POINTER", "0", "3", "458", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "WEEK", "week", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("A:ACTIVE", "C:CLEARED"), true));
    list.add(new FileManDD.FieldSpec("5", "LAST UPDATED BY", "lastUpdatedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CLEARED", "dateTimeCleared", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "8B STRING OVERTIME", "f7_8bStringOvertime", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "APPROVED OVERTIME", "approvedOvertime", "NUMBER", "0", "9", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_458_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_458_6_0(list);
    return new FileManDD.FileSchema("458.6", "OVERTIME WARNINGS", "^PRST(458.6,", List.copyOf(list));
  }

  private static void addFields_458_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EMPLOYEE", "employee", "POINTER", "0", "1", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "END DATE", "endDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "AGREED # OF HOURS", "agreedOfHours", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INITIAL COMMENTS", "initialComments", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS OF MEMORANDUM", "statusOfMemorandum", "SET_OF_CODES", "0", "6", "", List.of("1:NOT STARTED", "2:ACTIVE", "3:RECONCILIATION STARTED", "4:RECONCILED"), true));
    list.add(new FileManDD.FieldSpec("6", "ENTERED BY", "enteredBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CARRYOVER HOURS", "carryoverHours", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TOTAL HOURS WORKED", "totalHoursWorked", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TOTAL HOURS PAID", "totalHoursPaid", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NONPAY HOURS", "nonpayHours", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "WITHOUT PAY HOURS", "withoutPayHours", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "% OF MEMORANDUM COMPLETED", "ofMemorandumCompleted", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "% OF HOURS COMPLETED", "ofHoursCompleted", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "AVE HRS/PP TO COMPLETE MEM", "aveHrsPpToCompleteMem", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "% OFF TARGET", "offTarget", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PT PHY'S RECONCILIATION CHOICE", "ptPhySReconciliationChoice", "SET_OF_CODES", "2", "1", "", List.of("1:No reconciliation needed", "2:Transfer negative balance", "3:Pay VA for negative balance", "4:Transfer positive balance", "5:Pay Phy for positive balance"), false));
    list.add(new FileManDD.FieldSpec("18", "PT PHY'S RECONCILIATION NOTES", "ptPhySReconciliationNotes", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "RECONCILED BY", "reconciledBy", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATE/TIME RECONCILED", "dateTimeReconciled", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "HR RECONCILIATION COMMENTS", "hrReconciliationComments", "STRING", "3.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TERMINATION DATE", "terminationDate", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TERMINATED BY", "terminatedBy", "POINTER", "4", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DATE/TIME TERMINATED", "dateTimeTerminated", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TERMINATION COMMENTS", "terminationComments", "STRING", "4.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "PAY PERIOD", "payPeriod", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_458_7_0(list);
    return new FileManDD.FileSchema("458.7", "PT PHYSICIAN MEMORANDUM", "^PRST(458.7,", List.copyOf(list));
  }

  private static void addFields_458_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NURSE", "nurse", "POINTER", "0", "1", "450", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FISCAL YEAR", "fiscalYear", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "AWS START DATE", "awsStartDate", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECESS WEEKS", "recessWeeks", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTER/EDIT DATE/TIME", "enterEditDateTime", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_458_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_458_8_0(list);
    return new FileManDD.FileSchema("458.8", "RECESS TRACKING", "^PRST(458.8,", List.copyOf(list));
  }

  private static void addFields_459_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAY PERIOD", "payPeriod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMPLOYEE", "employee", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAY DATE", "payDate", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_459() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_459_0(list);
    return new FileManDD.FileSchema("459", "PAID PAYRUN DATA", "^PRST(459,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(200) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String initial,
      String accessCode,
      String fileManagerAccessCode,
      String deleteAllMailAccess,
      String deleteKeysAtTermination,
      String disuser,
      String verifyCodeNeverExpires,
      String title,
      String terminationDate,
      String prohibitedTimesForSignOn,
      String terminationReason,
      String personFilePointer,
      String streetAddress1,
      String streetAddress2,
      String streetAddress3,
      String city,
      String state,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "200",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".11", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (initial != null && !initial.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, initial);
      if (accessCode != null && !accessCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, accessCode);
      if (fileManagerAccessCode != null && !fileManagerAccessCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, fileManagerAccessCode);
      if (deleteAllMailAccess != null && !deleteAllMailAccess.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, deleteAllMailAccess);
      if (deleteKeysAtTermination != null && !deleteKeysAtTermination.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, deleteKeysAtTermination);
      if (disuser != null && !disuser.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, disuser);
      if (verifyCodeNeverExpires != null && !verifyCodeNeverExpires.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, verifyCodeNeverExpires);
      if (title != null && !title.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, title);
      if (terminationDate != null && !terminationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, terminationDate);
      if (prohibitedTimesForSignOn != null && !prohibitedTimesForSignOn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, prohibitedTimesForSignOn);
      if (terminationReason != null && !terminationReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, terminationReason);
      if (personFilePointer != null && !personFilePointer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, personFilePointer);
      if (streetAddress1 != null && !streetAddress1.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(1, streetAddress1);
      if (streetAddress2 != null && !streetAddress2.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(2, streetAddress2);
      if (streetAddress3 != null && !streetAddress3.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(3, streetAddress3);
      if (city != null && !city.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(4, city);
      if (state != null && !state.isEmpty()) byNode.computeIfAbsent(".11", k -> new LinkedHashMap<>()).put(5, state);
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
      return new State(id, "PRS", 230, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prs-230-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prs-230-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prs-230-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRS230Entity(EventSourcedEntityContext context) {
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

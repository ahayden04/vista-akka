package io.vistaakka.estate.wave1;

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
 *   Prefix: QAR1 | Name: QAR NEW PERSON PARTIAL | ^DIC(9.4) IEN: 297 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 203 total ^DD fields) | Primary File: #200 (^VA(200,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-qar1-297")
public class QAR1297Entity extends EventSourcedEntity<QAR1297Entity.State, QAR1297Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("200:^VA(200,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "200";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 203;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("200", buildSchema_200());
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
      return new State(id, "QAR1", 297, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("qar1-297-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("qar1-297-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("qar1-297-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public QAR1297Entity(EventSourcedEntityContext context) {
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

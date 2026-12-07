package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: PSO | Name: OUTPATIENT PHARMACY | ^DIC(9.4) IEN: 141 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 34 (34 with live ^DD schemas, 1029 total ^DD fields)
 */
public final class PSO141Schema {
  private PSO141Schema() {}

  public static final String PRIMARY_FILE_NUM = "56";
  public static final int DD_FILES_TYPED = 34;
  public static final int DD_FIELDS_TYPED = 1029;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("200", buildSchema_200());
    map.put("50", buildSchema_50());
    map.put("50.073", buildSchema_50_073());
    map.put("50.0731", buildSchema_50_0731());
    map.put("50.0732", buildSchema_50_0732());
    map.put("50.0733", buildSchema_50_0733());
    map.put("50.416", buildSchema_50_416());
    map.put("50.605", buildSchema_50_605());
    map.put("50.9", buildSchema_50_9());
    map.put("51", buildSchema_51());
    map.put("51.5", buildSchema_51_5());
    map.put("52", buildSchema_52());
    map.put("52.11", buildSchema_52_11());
    map.put("52.4", buildSchema_52_4());
    map.put("52.41", buildSchema_52_41());
    map.put("52.5", buildSchema_52_5());
    map.put("52.52", buildSchema_52_52());
    map.put("52.8", buildSchema_52_8());
    map.put("52.9", buildSchema_52_9());
    map.put("53", buildSchema_53());
    map.put("54", buildSchema_54());
    map.put("55", buildSchema_55());
    map.put("56", buildSchema_56());
    map.put("58.8", buildSchema_58_8());
    map.put("59", buildSchema_59());
    map.put("59.1", buildSchema_59_1());
    map.put("59.12", buildSchema_59_12());
    map.put("59.2", buildSchema_59_2());
    map.put("59.3", buildSchema_59_3());
    map.put("59.7", buildSchema_59_7());
    map.put("59.9", buildSchema_59_9());
    map.put("9009032.3", buildSchema_9009032_3());
    map.put("9009032.4", buildSchema_9009032_4());
    map.put("9009032.5", buildSchema_9009032_5());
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

  private static void addFields_50_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "GENERIC NAME", "genericName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AHFS NUMBER", "ahfsNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VA CLASSIFICATION", "vaClassification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "2", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAXIMUM DOSE PER DAY", "maximumDosePerDay", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STANDARD SIG", "standardSig", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FSN", "fsn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WARNING LABEL", "warningLabel", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "NEW WARNING LABEL LIST", "newWarningLabelList", "STRING", "WARN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "GENDER SPECIFIC LBLS ON ALL RX", "genderSpecificLblsOnAllRx", "SET_OF_CODES", "WARN", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REORDER LEVEL", "reorderLevel", "NUMBER", "660", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ORDER UNIT", "orderUnit", "POINTER", "660", "2", "51.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRICE PER ORDER UNIT", "pricePerOrderUnit", "NUMBER", "660", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NORMAL AMOUNT TO ORDER", "normalAmountToOrder", "NUMBER", "660", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "DISPENSE UNIT", "dispenseUnit", "STRING", "660", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DISPENSE UNITS PER ORDER UNIT", "dispenseUnitsPerOrderUnit", "NUMBER", "660", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "660", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SOURCE OF SUPPLY", "sourceOfSupply", "STRING", "660", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "EXPIRATION DATE", "expirationDate", "DATE_FM", "660", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "LAB TEST MONITOR", "labTestMonitor", "POINTER", "CLOZ", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "MONITOR MAX DAYS", "monitorMaxDays", "NUMBER", "CLOZ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "SPECIMEN TYPE", "specimenType", "POINTER", "CLOZ", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "MONITOR ROUTINE", "monitorRoutine", "STRING", "CLOZ1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "LAB MONITOR MARK", "labMonitorMark", "SET_OF_CODES", "CLOZ1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17.7", "CLOZAPINE LAB TEST", "clozapineLabTest", "MULTIPLE", "CLOZ2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INV ORDER UNITS", "invOrderUnits", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NATIONAL DRUG FILE ENTRY", "nationalDrugFileEntry", "POINTER", "ND", "1", "50.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VA PRODUCT NAME", "vaProductName", "STRING", "ND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PSNDF VA PRODUCT NAME ENTRY", "psndfVaProductNameEntry", "POINTER", "ND", "3", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PACKAGE SIZE", "packageSize", "POINTER", "ND", "4", "50.609", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PACKAGE TYPE", "packageType", "POINTER", "ND", "5", "50.608", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "NATIONAL DRUG CLASS", "nationalDrugClass", "POINTER", "ND", "6", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VA DRUG CLASS CODE", "vaDrugClassCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CMOP ID", "cmopId", "STRING", "ND", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OP EXTERNAL DISPENSE", "opExternalDispense", "SET_OF_CODES", "6", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "NATIONAL FORMULARY INDICATOR", "nationalFormularyIndicator", "SET_OF_CODES", "ND", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "NDC", "ndc", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NDC BY OUTPATIENT SITE", "ndcByOutpatientSite", "MULTIPLE", "NDCOP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "DRUG TEXT ENTRY", "drugTextEntry", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTION PROFILE MESSAGE (OP)", "actionProfileMessageOp", "STRING", "PSO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CURRENT INVENTORY", "currentInventory", "NUMBER", "660.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.095", "DT/TM DISP UNIT PRICE CHANGED", "dtTmDispUnitPriceChanged", "MULTIPLE", "950", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LOCAL NON-FORMULARY", "localNonFormulary", "SET_OF_CODES", "0", "9", "", List.of("1:N/F"), false));
    list.add(new FileManDD.FieldSpec("52", "VISN NON-FORMULARY", "visnNonFormulary", "SET_OF_CODES", "0", "11", "", List.of("1:V-N/F"), false));
    list.add(new FileManDD.FieldSpec("62.01", "DAY (nD) or DOSE (nL) LIMIT", "dayNdOrDoseNlLimit", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UNIT DOSE MED ROUTE", "unitDoseMedRoute", "POINTER", "8", "2", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UNIT DOSE SCHEDULE TYPE", "unitDoseScheduleType", "SET_OF_CODES", "8", "3", "", List.of("OC:ON CALL", "O:ONE TIME", "P:PRN", "R:FILL on REQUEST"), false));
    list.add(new FileManDD.FieldSpec("62.04", "UNIT DOSE SCHEDULE", "unitDoseSchedule", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "CORRESPONDING OUTPATIENT DRUG", "correspondingOutpatientDrug", "POINTER", "8", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "APPLICATION PACKAGES' USE", "applicationPackagesUse", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "*PRIMARY DRUG", "primaryDrug", "POINTER", "2", "6", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FORMULARY ALTERNATIVE", "formularyAlternative", "MULTIPLE", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "MAXIMUM DAYS SUPPLY", "maximumDaysSupply", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "NUMBER", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "NCPDP DISPENSE UNIT", "ncpdpDispenseUnit", "SET_OF_CODES", "EPH", "2", "", List.of("EA:EACH", "GM:GRAMS", "ML:MILLILITERS"), true));
    list.add(new FileManDD.FieldSpec("83", "NCPDP QUANTITY MULTIPLIER", "ncpdpQuantityMultiplier", "NUMBER", "EPH", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("84", "EPHARMACY BILLABLE", "epharmacyBillable", "SET_OF_CODES", "EPH", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("85", "EPHARMACY BILLABLE (TRICARE)", "epharmacyBillableTricare", "SET_OF_CODES", "EPH", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY BILLABLE (CHAMPVA)", "epharmacyBillableChampva", "SET_OF_CODES", "EPH", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("87", "SENSITIVE DIAGNOSIS DRUG", "sensitiveDiagnosisDrug", "SET_OF_CODES", "EPH", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MESSAGE", "message", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "RESTRICTION", "restriction", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "ATC CANISTER", "atcCanister", "MULTIPLE", "212", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.1", "*ATC CANISTER", "atcCanister2", "NUMBER", "8.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.2", "ATC MNEMONIC", "atcMnemonic", "STRING", "8.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "CMOP DISPENSE", "cmopDispense", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("214", "ACTIVITY LOG", "activityLog", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "QUANTITY DISPENSE MESSAGE", "quantityDispenseMessage", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "INPATIENT PHARMACY LOCATION", "inpatientPharmacyLocation", "STRING", "PSG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "AR/WS AMIS CATEGORY", "arWsAmisCategory", "SET_OF_CODES", "PSG", "2", "", List.of("0:Field 03 or 04 - Doses by Type", "1:Field 06 or 07 - Units of Issue", "2:Field 17 - Fluids and Admin Sets", "3:Field 22 - Blood Products"), false));
    list.add(new FileManDD.FieldSpec("302", "AR/WS AMIS CONVERSION NUMBER", "arWsAmisConversionNumber", "NUMBER", "PSG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SERVICE CODE", "serviceCode", "NUMBER", "PFS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "IFCAP ITEM NUMBER", "ifcapItemNumber", "MULTIPLE", "441", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "OLD NAMES", "oldNames", "MULTIPLE", "900", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "STRENGTH", "strength", "NUMBER", "DOS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "UNIT", "unit", "POINTER", "DOS", "2", "50.607", List.of(), false));
  }

  private static void addFields_50_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("903", "POSSIBLE DOSAGES", "possibleDosages", "MULTIPLE", "DOS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "LOCAL POSSIBLE DOSAGE", "localPossibleDosage", "MULTIPLE", "DOS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "CORRESPONDING INPATIENT DRUG", "correspondingInpatientDrug", "POINTER", "8", "6", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("906", "OPAI", "opai", "MULTIPLE", "OPAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "RESTRICT FOR ONEVA PHARMACY", "restrictForOnevaPharmacy", "SET_OF_CODES", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608009", "MAN FINAL NODE", "manFinalNode", "MULTIPLE", "608009", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623002", "*LAB TEST MONITOR", "labTestMonitor2", "POINTER", "623002", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("623003", "*MONITOR MAX DAYS", "monitorMaxDays2", "NUMBER", "623002", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623004", "*SPECIMEN TYPE", "specimenType2", "POINTER", "623002", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("623008", "*MONITOR ROUTINE", "monitorRoutine2", "STRING", "623008", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_50_0(list);
    addFields_50_1(list);
    return new FileManDD.FileSchema("50", "DRUG", "^PSDRUG(", List.copyOf(list));
  }

  private static void addFields_50_073_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE FOR PROFILES", "activeForProfiles", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE STUDY", "activeStudy", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "LOCKED", "locked", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "NARRATIVE", "narrative", "WORD_PROCESSING", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DIVISION/SITE", "divisionSite", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG", "drug", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "QUESTION", "question", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_073() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_50_073_0(list);
    return new FileManDD.FileSchema("50.073", "DUE QUESTIONNAIRE", "^PS(50.073,", List.copyOf(list));
  }

  private static void addFields_50_0731_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUESTIONNAIRE", "questionnaire", "POINTER", "0", "2", "50.073", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG", "drug", "POINTER", "0", "3", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RX #", "rx", "POINTER", "0", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CREATED BY", "createdBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PATIENT", "patient", "POINTER", "0", "8", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SECTION", "section", "POINTER", "0", "9", "50.0733", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SITE/DIVISION", "siteDivision", "POINTER", "0", "11", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "QUESTION", "question", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0731() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_50_0731_0(list);
    return new FileManDD.FileSchema("50.0731", "DUE ANSWER SHEET", "^PS(50.0731,", List.copyOf(list));
  }

  private static void addFields_50_0732_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF ANSWER REQUIRED", "typeOfAnswerRequired", "SET_OF_CODES", "0", "2", "", List.of("1:YES/NO/UNKNOWN", "2:FREE TEXT", "3:NUMERIC"), false));
    list.add(new FileManDD.FieldSpec("2", "LOWER LIMIT FOR NUMERICS", "lowerLimitForNumerics", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UPPER LIMIT FOR NUMERICS", "upperLimitForNumerics", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FRACTIONAL DIGITS", "fractionalDigits", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FREE TEXT LENGTH", "freeTextLength", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCKED", "locked", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0732() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_50_0732_0(list);
    return new FileManDD.FileSchema("50.0732", "DUE QUESTION", "^PS(50.0732,", List.copyOf(list));
  }

  private static void addFields_50_0733_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PROVIDER", "provider", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_0733() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_0733_0(list);
    return new FileManDD.FileSchema("50.0733", "DUE SECTION", "^PS(50.0733,", List.copyOf(list));
  }

  private static void addFields_50_416_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DRUG IDENTIFIER", "drugIdentifier", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY INGREDIENT", "primaryIngredient", "POINTER", "0", "2", "50.416", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CODING SYSTEM", "codingSystem", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PGX ELIGIBLE", "pgxEligible", "SET_OF_CODES", "PGX", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("6", "PGX SUPPRESSED", "pgxSuppressed", "SET_OF_CODES", "PGX", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_416() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_50_416_0(list);
    return new FileManDD.FileSchema("50.416", "DRUG INGREDIENTS", "^PS(50.416,", List.copyOf(list));
  }

  private static void addFields_50_605_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASSIFICATION", "classification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PARENT CLASS", "parentClass", "POINTER", "0", "3", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("0:MAJOR", "1:MINOR", "2:SUB-CLASS"), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODING SYSTEM", "codingSystem", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_605() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_50_605_0(list);
    return new FileManDD.FileSchema("50.605", "VA DRUG CLASS", "^PS(50.605,", List.copyOf(list));
  }

  private static void addFields_50_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILLED DATE", "filledDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "# ORG FILLS", "orgFills", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "# REFILLS", "refills", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".035", "TOTAL FILLS", "totalFills", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TOTAL COST", "totalCost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".045", "AVE COST/FILL", "aveCostFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TOTAL QTY DISPENSED", "totalQtyDispensed", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".055", "AVE QTY DISPENSED/FILL", "aveQtyDispensedFill", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAILS", "mails", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "WINDOWS", "windows", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "COMPILE DATE", "compileDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "REQUESTS", "requests", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "AVE COST/REQUEST", "aveCostRequest", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".126", "AVE FILLS/REQUEST", "aveFillsRequest", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PHYSICIAN DATA", "physicianData", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG DATA", "drugData", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS DATA", "patientStatusData", "MULTIPLE", "PS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CLINIC DATA", "clinicData", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CLASS DATA", "classData", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DIVISION DATA", "divisionData", "MULTIPLE", "V", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_50_9_0(list);
    return new FileManDD.FileSchema("50.9", "DRUG COST", "^PSCST(", List.copyOf(list));
  }

  private static void addFields_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPANSION", "expansion", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "OTHER LANGUAGE EXPANSION", "otherLanguageExpansion", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MED ROUTE", "medRoute", "POINTER", "0", "5", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SCHEDULE", "schedule", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTRUCTIONS", "instructions", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADDITIONAL INSTRUCTION", "additionalInstruction", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PLURAL", "plural", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ADMIN TIMES", "defaultAdminTimes", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "WARD", "ward", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INTENDED USE", "intendedUse", "SET_OF_CODES", "0", "4", "", List.of("0:OUTPATIENT ONLY", "1:IN & OUTPATIENT", "2:INPATIENT ONLY"), true));
    list.add(new FileManDD.FieldSpec("31", "FREQUENCY (IN MINUTES)", "frequencyInMinutes", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DOSING CHECK FREQUENCY", "dosingCheckFrequency", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "DRUG(S) FOR DOSING CHK FREQ", "drugSForDosingChkFreq", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OLD MED INSTRUCTION NAME(S)", "oldMedInstructionNameS", "MULTIPLE", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_51_0(list);
    return new FileManDD.FileSchema("51", "MEDICATION INSTRUCTION", "^PS(51,", List.copyOf(list));
  }

  private static void addFields_51_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXPANSION", "expansion", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_51_5_0(list);
    return new FileManDD.FileSchema("51.5", "ORDER UNIT", "^DIC(51.5,", List.copyOf(list));
  }

  private static void addFields_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ISSUE DATE", "issueDate", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "0", "3", "53", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLINIC", "clinic", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG", "drug", "POINTER", "0", "6", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "TRADE NAME", "tradeName", "STRING", "TN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "# OF REFILLS", "ofRefills", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SIG", "sig", "STRING", "SIG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.1", "OERR SIG", "oerrSig", "SET_OF_CODES", "SIG", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10.2", "SIG1", "sig1", "MULTIPLE", "SIG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "ORDER CONVERTED", "orderConverted", "SET_OF_CODES", "0", "19", "", List.of("1:ORDER CONVERTED", "2:EXPIRATION TO CPRS"), false));
    list.add(new FileManDD.FieldSpec("10.6", "COPIES", "copies", "NUMBER", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "MAIL/WINDOW/PARK", "mailWindowPark", "SET_OF_CODES", "0", "11", "", List.of("M:MAIL", "W:WINDOW", "P:PARK"), true));
    list.add(new FileManDD.FieldSpec("12", "REMARKS", "remarks", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADMINISTERED IN CLINIC", "administeredInClinic", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "ENTERED BY", "enteredBy", "POINTER", "0", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "UNIT PRICE OF DRUG", "unitPriceOfDrug", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DIVISION", "division", "POINTER", "2", "9", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "LOGIN DATE", "loginDate", "DATE_FM", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "FILL DATE", "fillDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PHARMACIST", "pharmacist", "POINTER", "2", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "LOT #", "lot", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DISPENSED DATE", "dispensedDate", "DATE_FM", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "EXPIRATION DATE", "expirationDate", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.1", "CANCEL DATE", "cancelDate", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "NDC", "ndc", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MANUFACTURER", "manufacturer", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DRUG EXPIRATION DATE", "drugExpirationDate", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "GENERIC PROVIDER", "genericProvider", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "RELEASED DATE/TIME", "releasedDateTime", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LABEL DATE/TIME", "labelDateTime", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "RETURNED TO STOCK", "returnedToStock", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "REPRINT", "reprint", "SET_OF_CODES", "2", "14", "", List.of("1:REPRINTED"), false));
    list.add(new FileManDD.FieldSpec("32.3", "BINGO WAIT TIME", "bingoWaitTime", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.4", "ACTIVE DUTY OVERRIDE", "activeDutyOverride", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "SEVERITY", "severity", "STRING", "DRI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AFFECTED MEDICATION", "affectedMedication", "STRING", "DRI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "DRUG ALLERGY INDICATION", "drugAllergyIndication", "SET_OF_CODES", "3", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("34.11", "DRUG ALLERGY INGREDIENTS", "drugAllergyIngredients", "MULTIPLE", "DAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "METHOD OF PICK-UP", "methodOfPickUp", "STRING", "MP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ARCHIVED", "archived", "SET_OF_CODES", "ARC", "1", "", List.of("1:ARCHIVED"), false));
    list.add(new FileManDD.FieldSpec("37", "MEDICATION ROUTES", "medicationRoutes", "MULTIPLE", "MEDR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "SCHEDULES", "schedules", "MULTIPLE", "SCH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "FINISHING PERSON", "finishingPerson", "POINTER", "OR1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.1", "FILLING PERSON", "fillingPerson", "POINTER", "OR1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.2", "CHECKING PHARMACIST", "checkingPharmacist", "POINTER", "OR1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.3", "FINISH DATE/TIME", "finishDateTime", "DATE_FM", "OR1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "PRC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.1", "PHARMACY INSTRUCTIONS", "pharmacyInstructions", "WORD_PROCESSING", "PI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.2", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "OR1", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.3", "PLACER ORDER #", "placerOrder", "NUMBER", "OR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.4", "PREVIOUS ORDER #", "previousOrder", "POINTER", "OR1", "3", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.5", "FORWARD ORDER #", "forwardOrder", "POINTER", "OR1", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTIVITY LOG", "activityLog", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "WAS THE PATIENT COUNSELED", "wasThePatientCounseled", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "WAS COUNSELING UNDERSTOOD", "wasCounselingUnderstood", "SET_OF_CODES", "PC", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45.1", "TITRATION DOSE RX", "titrationDoseRx", "POINTER", "TIT", "1", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.2", "MAINTENANCE DOSE RX", "maintenanceDoseRx", "POINTER", "TIT", "2", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.3", "TITRATION RX FLAG", "titrationRxFlag", "SET_OF_CODES", "TIT", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("52", "REFILL", "refill", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.25", "REJECT INFO", "rejectInfo", "MULTIPLE", "REJ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PARTIAL DATE", "partialDate", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RETURN TO STOCK LOG", "returnToStockLog", "MULTIPLE", "RTS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "STRING", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "RE-TRANSMIT FLAG", "reTransmitFlag", "SET_OF_CODES", "EPH", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "DATE NDC VALIDATED", "dateNdcValidated", "DATE_FM", "EPH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "NDC VALIDATED BY", "ndcValidatedBy", "POINTER", "EPH", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "BILLING ELIGIBILITY INDICATOR", "billingEligibilityIndicator", "SET_OF_CODES", "EPH", "5", "", List.of("T:TRICARE", "V:VETERAN", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY SUSPENSE HOLD DATE", "epharmacySuspenseHoldDate", "DATE_FM", "EPH", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "REMOTE FILL SITE", "remoteFillSite", "STRING", "OF", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "REMOTE PHARMACIST", "remotePharmacist", "STRING", "OF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "REMOTE PHARMACIST PHONE", "remotePharmacistPhone", "STRING", "OF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "BYPASS 3/4 DAY SUPPLY LOGIC", "bypass34DaySupplyLogic", "SET_OF_CODES", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "REMOTE FILLING PERSON", "remoteFillingPerson", "STRING", "OF", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "REMOTE CHECKING PHARMACIST", "remoteCheckingPharmacist", "STRING", "OF", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "HOLD REASON", "holdReason", "SET_OF_CODES", "H", "1", "", List.of("1:INSUFFICIENT QTY IN STOCK", "2:DRUG-DRUG INTERACTION", "4:PROVIDER TO BE CONTACTED", "6:ADVERSE DRUG REACTION", "7:BAD ADDRESS", "8:PER PATIENT REQUEST", "9:CONSULT/PRIOR APPROVAL NEEDED", "98:OTHER/TECH (NON-CLINICAL)", "99:OTHER/RPH (CLINICAL)"), true));
  }

  private static void addFields_52_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("99.1", "HOLD COMMENTS", "holdComments", "STRING", "H", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.2", "HOLD DATE", "holdDate", "DATE_FM", "H", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "STATUS", "status", "SET_OF_CODES", "STA", "1", "", List.of("0:ACTIVE", "1:NON-VERIFIED", "2:REFILL", "3:HOLD", "4:DRUG INTERACTIONS", "5:SUSPENDED", "10:DONE", "11:EXPIRED", "12:DISCONTINUED", "13:DELETED", "14:DISCONTINUED BY PROVIDER", "15:DISCONTINUED (EDIT)"), true));
    list.add(new FileManDD.FieldSpec("100.1", "DISCONTINUE TYPE", "discontinueType", "SET_OF_CODES", "7", "1", "", List.of("1:HOSPITAL ADMISSION", "2:EDITED BY PROVIDER"), false));
    list.add(new FileManDD.FieldSpec("100.2", "MAIL EXEMPTION", "mailExemption", "SET_OF_CODES", "7", "2", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR", "4:LOCAL - CERTIFIED"), false));
    list.add(new FileManDD.FieldSpec("101", "LAST DISPENSED DATE", "lastDispensedDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "NEXT POSSIBLE FILL", "nextPossibleFill", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "PRIOR FILL DATE", "priorFillDate", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.2", "PENDING NEXT POSSIBLE FILLDATE", "pendingNextPossibleFilldate", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "NEW DRUG", "newDrug", "STRING", "DRG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "VERIFYING PHARMACIST", "verifyingPharmacist", "POINTER", "2", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "COPAY TRANSACTION TYPE", "copayTransactionType", "POINTER", "IB", "1", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "IB NUMBER", "ibNumber", "POINTER", "IB", "2", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.5", "COPAY TYPE AUDIT", "copayTypeAudit", "STRING", "IB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.6", "COPAY EXCEEDING CAP", "copayExceedingCap", "POINTER", "IB", "4", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "COPAY ACTIVITY LOG", "copayActivityLog", "MULTIPLE", "COPAY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "DELETION COMMENTS", "deletionComments", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("109", "COSIGNING PHYSICIAN", "cosigningPhysician", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "TYPE OF RX", "typeOfRx", "NUMBER", "TYPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "POE RX", "poeRx", "SET_OF_CODES", "POE", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("112", "ORIGINAL QTY", "originalQty", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "MEDICATION INSTRUCTIONS", "medicationInstructions", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PATIENT INSTRUCTIONS", "patientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.1", "OTHER PATIENT INSTRUCTIONS", "otherPatientInstructions", "STRING", "INSS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "EXPANDED PATIENT INSTRUCTIONS", "expandedPatientInstructions", "WORD_PROCESSING", "INS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "IBQ", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("117", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "IBQ", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("118", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "IBQ", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "IBQ", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "IBQ", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120.01", "DDSTATUS", "ddstatus", "STRING", "DDSTA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.02", "DATE OF DEATH HISTORY", "dateOfDeathHistory", "STRING", "DDSTA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "IBQ", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "IBQ", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122.01", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "IBQ", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("123", "EXTERNAL PLACER ORDER NUMBER", "externalPlacerOrderNumber", "STRING", "EXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "EXTERNAL APPLICATION", "externalApplication", "STRING", "EXT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "PFS", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "PFSS CHARGE ID", "pfssChargeId", "NUMBER", "PFS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "LAST DISPENSED DATE HOLDER", "lastDispensedDateHolder", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "INDICATION FOR USE", "indicationForUse", "STRING", "IND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "INDICATION FOR USE FLAG", "indicationForUseFlag", "SET_OF_CODES", "IND", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("130", "OTHER INDICATION FOR USE", "otherIndicationForUse", "STRING", "IND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "TPB RX", "tpbRx", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("301", "CLOZAPINE DOSAGE (MG/DAY)", "clozapineDosageMgDay", "NUMBER", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "WBC RESULTS", "wbcResults", "NUMBER", "SAND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "DATE OF WBC TEST", "dateOfWbcTest", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "ANC RESULTS", "ancResults", "NUMBER", "SAND", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "SIGNATURE STATUS", "signatureStatus", "SET_OF_CODES", "PKI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("311", "BACKDOOR SIGNATURE STATUS", "backdoorSignatureStatus", "SET_OF_CODES", "PKI", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("312", "ERX SIGNATURE STATUS", "erxSignatureStatus", "SET_OF_CODES", "PKI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "CMOP EVENT", "cmopEvent", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "LOT/EXP", "lotExp", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("725", "NATIONAL DATA UTILITY CLEANUP", "nationalDataUtilityCleanup", "MULTIPLE", "NDUC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52311", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521011", "HOSPITAL COVERAGE", "hospitalCoverage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521012", "PARK", "park", "SET_OF_CODES", "PARK", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(137);
    addFields_52_0(list);
    addFields_52_1(list);
    return new FileManDD.FileSchema("52", "PRESCRIPTION", "^PSRX(", List.copyOf(list));
  }

  private static void addFields_52_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TICKET #", "ticket", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY GROUP", "displayGroup", "POINTER", "0", "3", "59.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DIVISION", "division", "POINTER", "0", "4", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "LOGIN DATE", "loginDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TIME IN", "timeIn", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME READY (HHMM)", "timeReadyHhmm", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PICKED UP", "pickedUp", "SET_OF_CODES", "0", "8", "", List.of("0:NOT PICKED UP", "1:PICKED UP"), false));
    list.add(new FileManDD.FieldSpec("8", "NAME", "name", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSAN", "ssan", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HIERARCY", "hierarcy", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIRX", "multirx", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PRESCRIPTION(S)", "prescriptionS", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUSPENSE DIVISION", "suspenseDivision", "SET_OF_CODES", "0", "9", "", List.of("0:Non-Suspense entry", "1:Suspense entry"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_52_11_0(list);
    return new FileManDD.FileSchema("52.11", "PATIENT NOTIFICATION (Rx READY)", "^PS(52.11,", List.copyOf(list));
  }

  private static void addFields_52_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX#", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLERK", "clerk", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RENEWED FROM RX#", "renewedFromRx", "POINTER", "0", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOGIN DATE", "loginDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PSORXD0", "psorxd0", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PSORXEXP", "psorxexp", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DRUG INTERACTION", "drugInteraction", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7.1", "SEVERITY", "severity", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "AFFECTED MEDICATION", "affectedMedication", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DOSE WARNING", "doseWarning", "SET_OF_CODES", "1", "1", "", List.of("0:UNKNOWN", "1:DAILY DOSE RANGE", "2:MAX SINGLE DOSE", "3:MAX SINGLE DOSE & DAILY DOSE RANGE", "4:DOSAGE EXCEEDS MAX SINGLE DOSE"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_52_4_0(list);
    return new FileManDD.FileSchema("52.4", "RX VERIFY", "^PS(52.4,", List.copyOf(list));
  }

  private static void addFields_52_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PLACER NUMBER", "placerNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "PATIENT LOCATION", "patientLocation", "POINTER", "0", "13", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDER TYPE", "orderType", "SET_OF_CODES", "0", "3", "", List.of("NW:NEW ORDER", "HD:HOLD", "RNW:RENEW", "DE:DISCONTINUED (EDIT)", "DC:DISCONTINUED", "RF:REFILL REQUEST"), true));
    list.add(new FileManDD.FieldSpec("3", "QUANTITY TIMING SUB-FILE", "quantityTimingSubFile", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ENTERED BY", "enteredBy", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NATURE OF ORDER", "natureOfOrder", "SET_OF_CODES", "0", "7", "", List.of("W:WRITTEN", "P:TELEPHONE", "V:VERBAL", "E:PROVIDER ENTERED"), false));
    list.add(new FileManDD.FieldSpec("8", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "0", "8", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PHARMACY INSTRUCTIONS", "pharmacyInstructions", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DRUG", "drug", "POINTER", "0", "9", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "QTY", "qty", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "# OF REFILLS", "ofRefills", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INDICATION FOR USE", "indicationForUse", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LOGIN DATE", "loginDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MED ROUTE", "medRoute", "POINTER", "0", "15", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SERVICE CONNECTED", "serviceConnected", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ORDERS CHECKS", "ordersChecks", "MULTIPLE", "OBX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PICKUP ROUTING", "pickupRouting", "SET_OF_CODES", "0", "17", "", List.of("M:MAIL", "W:WINDOW", "C:ADMINISTERED IN CLINIC", "P:PARKED"), false));
    list.add(new FileManDD.FieldSpec("20", "TITRATION RX FLAG", "titrationRxFlag", "SET_OF_CODES", "TIT", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "Rx REFILL REQUEST", "rxRefillRequest", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REASON ORDER CREATED", "reasonOrderCreated", "SET_OF_CODES", "0", "20", "", List.of("N:NEW", "R:RENEWAL", "E:EDIT", "F:REFILL"), false));
    list.add(new FileManDD.FieldSpec("22.1", "PREVIOUS ORDER #", "previousOrder", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "COMMENTS", "comments", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DISPENSING INSTRUCTIONS", "dispensingInstructions", "MULTIPLE", "SIG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PRIORITY", "priority", "SET_OF_CODES", "0", "14", "", List.of("S:STAT", "E:EMERGENCY", "R:ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("26", "POSSIBLE FILLDATE", "possibleFilldate", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DATE/TIME FLAGGED", "dateTimeFlagged", "DATE_FM", "FLG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FLAGGED BY", "flaggedBy", "POINTER", "FLG", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "REASON FOR FLAG", "reasonForFlag", "STRING", "FLG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DATE/TIME UNFLAGGED", "dateTimeUnflagged", "DATE_FM", "FLG", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "UNFLAGGED BY", "unflaggedBy", "POINTER", "FLG", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "REASON FOR UNFLAG", "reasonForUnflag", "STRING", "FLG", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "INI", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "FLAG", "flag", "SET_OF_CODES", "0", "23", "", List.of("1:Flagged"), false));
    list.add(new FileManDD.FieldSpec("103", "PRE-POE ORDER", "prePoeOrder", "SET_OF_CODES", "POE", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("104", "PATIENT INSTRUCTIONS", "patientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104.1", "PATIENT INSTRUCTIONS FLAG", "patientInstructionsFlag", "SET_OF_CODES", "INS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "EXPANDED PATIENT INSTRUCTIONS", "expandedPatientInstructions", "WORD_PROCESSING", "INS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "IBQ", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "IBQ", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("108", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "IBQ", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("109", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "IBQ", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("110", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "IBQ", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("110.1", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "IBQ", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("110.2", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "IBQ", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("111", "DDSTATUS", "ddstatus", "STRING", "DDSTA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "EXTERNAL PLACER ORDER NUMBER", "externalPlacerOrderNumber", "STRING", "EXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "EXTERNAL SYSTEM ORDER REPLACED", "externalSystemOrderReplaced", "SET_OF_CODES", "EXT", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("116", "EXTERNAL APPLICATION", "externalApplication", "STRING", "EXT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "SIGNATURE STATUS", "signatureStatus", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("118", "DRUG INCLUDED", "drugIncluded", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("120", "DIRECTIONS FOR USE", "directionsForUse", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "DIAGNOSIS", "diagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(57);
    addFields_52_41_0(list);
    return new FileManDD.FileSchema("52.41", "PENDING OUTPATIENT ORDERS", "^PS(52.41,", List.copyOf(list));
  }

  private static void addFields_52_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUSPENSE DATE", "suspenseDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("M:MAIL", "W:WINDOW", "I:INPATIENT"), true));
    list.add(new FileManDD.FieldSpec(".05", "PARTIAL", "partial", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DIVISION", "division", "POINTER", "0", "6", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DRUG", "drug", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINTED", "printed", "SET_OF_CODES", "P", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "CMOP INDICATOR", "cmopIndicator", "SET_OF_CODES", "0", "7", "", List.of("Q:QUEUED FOR TRANSMISSION", "X:TRANSMISSION COMPLETED", "L:LOADING FOR TRANSMISSION", "P:PRINTED LOCALLY"), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT DATE", "printDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRINTED BY", "printedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SEQUENCE", "sequence", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REPRINT", "reprint", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "FILL", "fill", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUSPENSE HOLD DATE", "suspenseHoldDate", "DATE_FM", "0", "14", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_52_5_0(list);
    return new FileManDD.FileSchema("52.5", "RX SUSPENSE", "^PS(52.5,", List.copyOf(list));
  }

  private static void addFields_52_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "0", "2", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER ENTERING", "userEntering", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "APPROVING TEAM MEMBER", "approvingTeamMember", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REASON FOR OVERRIDE", "reasonForOverride", "POINTER", "0", "5", "52.54", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SECOND APPROVING TEAM MEMBER", "secondApprovingTeamMember", "POINTER", "1", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "OVERRIDE TEAM MEMBER", "overrideTeamMember", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OVERRIDE PROVIDER", "overrideProvider", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORDER", "order", "POINTER", "0", "9", "100", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_52_52_0(list);
    return new FileManDD.FileSchema("52.52", "CLOZAPINE PRESCRIPTION OVERRIDES", "^PS(52.52,", List.copyOf(list));
  }

  private static void addFields_52_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT #", "patient", "POINTER", "0", "2", "2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_52_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_52_8_0(list);
    return new FileManDD.FileSchema("52.8", "PHARMACY ARCHIVE", "^PSOARC(", List.copyOf(list));
  }

  private static void addFields_52_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FAILED DEVICE", "failedDevice", "POINTER", "0", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LABEL/PROFILE", "labelProfile", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_52_9_0(list);
    return new FileManDD.FileSchema("52.9", "PHARMACY PRINTED QUEUE", "^PS(52.9,", List.copyOf(list));
  }

  private static void addFields_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBR", "abbr", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REFILLS", "refills", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RENEWABLE", "renewable", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "SC/A&A/OTHER/INPATIENT/NVA", "scAAOtherInpatientNva", "SET_OF_CODES", "0", "6", "", List.of("1:SERVICE CONNECTED", "2:A&A", "3:OTHER", "4:INPATIENT", "5:NON-VA"), true));
    list.add(new FileManDD.FieldSpec("15", "EXEMPT FROM COPAYMENT", "exemptFromCopayment", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "EXEMPT FROM CHAMPUS BILLING", "exemptFromChampusBilling", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_53_0(list);
    return new FileManDD.FileSchema("53", "RX PATIENT STATUS", "^PS(53,", List.copyOf(list));
  }

  private static void addFields_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WARNING MAPPING", "warningMapping", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPANISH TRANSLATION", "spanishTranslation", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_54_0(list);
    return new FileManDD.FileSchema("54", "RX CONSULT", "^PS(54,", List.copyOf(list));
  }

  private static void addFields_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CAP", "cap", "SET_OF_CODES", "0", "2", "", List.of("1:NON-SAFETY", "0:SAFETY"), false));
    list.add(new FileManDD.FieldSpec(".03", "MAIL", "mail", "SET_OF_CODES", "0", "3", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR MAIL", "4:LOCAL - CERTIFIED MAIL"), false));
    list.add(new FileManDD.FieldSpec(".04", "DIALYSIS PATIENT", "dialysisPatient", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL STATUS EXPIRATION DATE", "mailStatusExpirationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FIRST SERVICE DATE", "firstServiceDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACTUAL/HISTORICAL FLAG", "actualHistoricalFlag", "SET_OF_CODES", "0", "8", "", List.of("A:ACTUAL", "H:HISTORICAL"), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "PS", "1", "53", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMUNITY NURSING HOME", "communityNursingHome", "SET_OF_CODES", "40", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.1", "NURSING HOME CONTRACT", "nursingHomeContract", "SET_OF_CODES", "40", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.2", "LAST DATE OF CONTRACT", "lastDateOfContract", "DATE_FM", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "RESPITE PATIENT START DATE", "respitePatientStartDate", "DATE_FM", "40", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.1", "RESPITE PATIENT END DATE", "respitePatientEndDate", "DATE_FM", "40", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ACTIVE SCRIPTS", "activeScripts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PRESCRIPTION PROFILE", "prescriptionProfile", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "RX UPDATE", "rxUpdate", "SET_OF_CODES", "0", "6", "", List.of("0:Nothing updated", "1:Data movement complete", "2:Backfill complete"), false));
    list.add(new FileManDD.FieldSpec("52.2", "NON-VA MEDS", "nonVaMeds", "MULTIPLE", "NVA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CLOZAPINE REGISTRATION NUMBER", "clozapineRegistrationNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "CLOZAPINE STATUS", "clozapineStatus", "SET_OF_CODES", "SAND", "2", "", List.of("P:PRE-TREATMENT", "A:ACTIVE TREATMENT", "H:TREATMENT ON HOLD", "D:DISCONTINUED"), false));
    list.add(new FileManDD.FieldSpec("55", "DATE OF LAST CLOZAPINE RX", "dateOfLastClozapineRx", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "DEMOGRAPHICS SENT", "demographicsSent", "SET_OF_CODES", "SAND", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "RESPONSIBLE PROVIDER", "responsibleProvider", "POINTER", "SAND", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REGISTRATION DATE", "registrationDate", "DATE_FM", "SAND", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "UNIT DOSE", "unitDose", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "UD DEFAULT STOP DATE/TIME", "udDefaultStopDateTime", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UD PROVIDER", "udProvider", "POINTER", "5.1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UD LAST ADMISSION DATE", "udLastAdmissionDate", "DATE_FM", "5.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "UD LAST TRANSFER DATE", "udLastTransferDate", "DATE_FM", "5.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "UD LAST DISCHARGE DATE", "udLastDischargeDate", "DATE_FM", "5.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "UD EXP UP-DATE", "udExpUpDate", "DATE_FM", "5.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "UD HOLD FLAG", "udHoldFlag", "SET_OF_CODES", "5.1", "7", "", List.of("0:ORDERS NOT ON HOLD", "1:ORDERS ON HOLD", "2:ORDERS AUTOMATICALLY PLACED ON HOLD"), false));
    list.add(new FileManDD.FieldSpec("62.08", "UD DISCHARGE FLAG", "udDischargeFlag", "SET_OF_CODES", "5.1", "8", "", List.of("1:PATIENT HAS BEEN DISCHARGED"), false));
    list.add(new FileManDD.FieldSpec("62.1", "COMMENTS", "comments", "WORD_PROCESSING", "5.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.11", "HOLD REASON", "holdReason", "STRING", "5.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.16", "*LAST UD ORDER CONVERTED TO V4", "lastUdOrderConvertedToV4", "STRING", "5.1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.2", "INPATIENT NARRATIVE", "inpatientNarrative", "STRING", "5.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "*UD STOP DATE", "udStopDate", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PATIENT COMMENT", "patientComment", "MULTIPLE", "PC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "*NO. OF IV ORDERS", "noOfIvOrders", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "IV", "iv", "MULTIPLE", "IV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ARCHIVE DATE", "archiveDate", "MULTIPLE", "ARC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*LAST ADMISSION NUMBER", "lastAdmissionNumber", "STRING", "IVD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "*LAST SERVICE", "lastService", "SET_OF_CODES", "IVD", "2", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMIDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILLARY", "B:BLIND REHAB"), false));
    list.add(new FileManDD.FieldSpec("102.2", "*LAST INTERWARD TRANSFER", "lastInterwardTransfer", "NUMBER", "IVD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "*LAST IV ORDER CONVERTED (4.0)", "lastIvOrderConverted40", "NUMBER", "5.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", " CONVERSION COMPLETED?", "conversionCompleted", "SET_OF_CODES", "5.1", "11", "", List.of("1:VERSION 5", "2:POE", "3:IV VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("105", "BCMA ID", "bcmaId", "MULTIPLE", "IVBCMA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "OTHER LANGUAGE PREFERENCE", "otherLanguagePreference", "SET_OF_CODES", "LAN", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("106.1", "PMI LANGUAGE PREFERENCE", "pmiLanguagePreference", "SET_OF_CODES", "LAN", "2", "", List.of("1:ENGLISH", "2:SPANISH"), false));
    list.add(new FileManDD.FieldSpec("108", "SCRIPTALK ENROLLMENT ACTIVITY", "scriptalkEnrollmentActivity", "MULTIPLE", "SCTALK", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CLINICAL ALERT", "clinicalAlert", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_55_0(list);
    return new FileManDD.FileSchema("55", "PHARMACY PATIENT", "^PS(55,", List.copyOf(list));
  }

  private static void addFields_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INGREDIENT 1", "ingredient1", "POINTER", "0", "2", "50.416", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INGREDIENT 2", "ingredient2", "POINTER", "0", "3", "50.416", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SEVERITY", "severity", "SET_OF_CODES", "0", "4", "", List.of("1:CRITICAL", "2:SIGNIFICANT"), true));
    list.add(new FileManDD.FieldSpec("4", "NATIONALLY ENTERED", "nationallyEntered", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "TOTAL INDEXES", "totalIndexes", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCALLY EDITED", "locallyEdited", "SET_OF_CODES", "L", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_56_0(list);
    return new FileManDD.FileSchema("56", "DRUG INTERACTION", "^PS(56,", List.copyOf(list));
  }

  private static void addFields_58_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PHARMACY LOCATION", "pharmacyLocation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION TYPE", "locationType", "SET_OF_CODES", "0", "2", "", List.of("M:MASTER VAULT", "S:SATELLITE VAULT", "N:NARCOTIC LOCATION", "P:PRIMARY"), true));
    list.add(new FileManDD.FieldSpec("2", "INPATIENT SITE", "inpatientSite", "POINTER", "0", "3", "59.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PRIMARY DISPENSING SITE", "primaryDispensingSite", "POINTER", "0", "4", "58.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ASK MFG/LOT #/EXP.DATE?", "askMfgLotExpDate", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "IS THIS PHARM WORKING STOCK?", "isThisPharmWorkingStock", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG", "drug", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*PRIMARY INVENTORY POINT", "primaryInventoryPoint", "POINTER", "0", "6", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "*RECEIPT FAILURE NOTIFICATION?", "receiptFailureNotification", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PRIME VENDOR?", "primeVendor", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "CURRENT PRIME VENDOR PO#", "currentPrimeVendorPo", "POINTER", "0", "9", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AUTO GENERATE DISPENSING #'S?", "autoGenerateDispensingS", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "LOW DISPENSING #", "lowDispensing", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "HIGH DISPENSING #", "highDispensing", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LAST DISPENSING #", "lastDispensing", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "USING PERPETUAL INVENTORY?", "usingPerpetualInventory", "SET_OF_CODES", "2", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "PRINT GREEN SHEET", "printGreenSheet", "SET_OF_CODES", "2", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19.5", "GREEN SHEET STOCK", "greenSheetStock", "SET_OF_CODES", "2.5", "1", "", List.of("1:GPO 1992 PRINTING", "0:OTHER GPO PRINTING"), false));
    list.add(new FileManDD.FieldSpec("20", "OUTPATIENT SITE", "outpatientSite", "POINTER", "0", "10", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "WARD", "ward", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PRIMARY INVENTORY POINT(S)", "primaryInventoryPointS", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DISPENSING WORKSHEET SORT", "dispensingWorksheetSort", "SET_OF_CODES", "2", "7", "", List.of("D:DRUG/NAOU", "N:NAOU/DRUG", "S:SELECT AT PRINTING"), false));
    list.add(new FileManDD.FieldSpec("24", "DEFAULT GREEN SHEET PRINTER", "defaultGreenSheetPrinter", "POINTER", "2", "8", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT REPORT PRINTER", "defaultReportPrinter", "POINTER", "2", "9", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DEFAULT LABEL PRINTER", "defaultLabelPrinter", "POINTER", "2", "10", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "LAST UD UPDATE", "lastUdUpdate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ORDER ENTRY BANNER", "orderEntryBanner", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "EMERGENCY ORDER PRINTER", "emergencyOrderPrinter", "POINTER", "2", "11", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ALLOW ONE-TIME REQUESTS?", "allowOneTimeRequests", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "IV ROOM", "ivRoom", "MULTIPLE", "3.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "ADJUSTMENT MAIL GROUP", "adjustmentMailGroup", "POINTER", "6", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TIME LIMIT FOR DELAYED DOSES", "timeLimitForDelayedDoses", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MAINTAIN REORDER LEVELS?", "maintainReorderLevels", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "DAYS TO KEEP INVOICE DATA", "daysToKeepInvoiceData", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "OUTPATIENT SITE(S)", "outpatientSiteS", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "BALANCE DISCREPANCY CHECK", "balanceDiscrepancyCheck", "SET_OF_CODES", "8", "1", "", List.of("1:ON", "0:OFF"), false));
  }

  private static FileManDD.FileSchema buildSchema_58_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(37);
    addFields_58_8_0(list);
    return new FileManDD.FileSchema("58.8", "DRUG ACCOUNTABILITY STATS", "^PSD(58.8,", List.copyOf(list));
  }

  private static void addFields_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILING FRANK STREET ADDRESS", "mailingFrankStreetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA CODE", "areaCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PHONE NUMBER", "phoneNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAILING FRANK ZIP+4 CODE", "mailingFrankZip4Code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SITE NUMBER", "siteNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "MAILING FRANK CITY", "mailingFrankCity", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAILING FRANK STATE", "mailingFrankState", "POINTER", "0", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".081", "MAILING COMMENTS", "mailingComments", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HOLD FUNCTION?", "holdFunction", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".091", "SUSPENSE FUNCTION?", "suspenseFunction", "SET_OF_CODES", "1", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCEL DRUG IN SAME CLASS", "cancelDrugInSameClass", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".111", "REFILL INACTIVE DRUG RXS", "refillInactiveDrugRxs", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".112", "ASK METHOD OF PICKUP", "askMethodOfPickup", "SET_OF_CODES", "1", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".113", "PASS MEDS ON PROFILE", "passMedsOnProfile", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".114", "PROFILE `SORT BY' DEFAULT", "profileSortByDefault", "SET_OF_CODES", "1", "14", "", List.of("0:DATE", "1:CLASS", "2:MEDICATION"), false));
    list.add(new FileManDD.FieldSpec(".115", "COPIES ON NEW", "copiesOnNew", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".116", "DRUG CHECK FOR CLERK", "drugCheckForClerk", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".117", "FEE BASIS SUPPORT", "feeBasisSupport", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".118", "MULTI RX REQUEST FORM", "multiRxRequestForm", "SET_OF_CODES", "1", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".119", "BARCODES ON REQUEST FORMS", "barcodesOnRequestForms", "SET_OF_CODES", "1", "19", "", List.of("0:REFILL REQUEST ONLY", "1:MULTI RX REQUEST ONLY", "2:BOTH"), false));
    list.add(new FileManDD.FieldSpec(".1191", "BARCODES ON ACTION PROFILES", "barcodesOnActionProfiles", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "VERIFICATION", "verification", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".121", "DISPLAY GROUP", "displayGroup", "POINTER", "1", "20", "59.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "SCREEN PROFILES", "screenProfiles", "SET_OF_CODES", "1", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".123", "EDIT PATIENT DATA", "editPatientData", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "EDIT DRUG", "editDrug", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "RENEWING RX'S ALLOWED", "renewingRxSAllowed", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "PASS MEDS CANCEL", "passMedsCancel", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO SUSPEND", "autoSuspend", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "SHALL COMPUTER ASSIGN RX #S", "shallComputerAssignRxS", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "PROFILE WITH NEW PRESCRIPTIONS", "profileWithNewPrescriptions", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SLAVED LABEL PRINTING", "slavedLabelPrinting", "SET_OF_CODES", "1", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".51", "METHADONE PROGRAM", "methadoneProgram", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".52", "METHADONE DRUG", "methadoneDrug", "POINTER", "5", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "*SITE DEA NUMBER", "siteDeaNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*SITE (NATIONAL NAME)", "siteNationalName", "POINTER", "SAND", "2", "736", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS TO PULL SUSP LOCAL NON-CS", "daysToPullSuspLocalNonCs", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "DAYS TO PULL SUSP CMOP CS", "daysToPullSuspCmopCs", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "RECENTLY DC'D/EXPIRED DAYS", "recentlyDcDExpiredDays", "NUMBER", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "DAYS TO PULL SUSP LOCAL CS", "daysToPullSuspLocalCs", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "DAYS TO PULL SUSP CMOP NON-CS", "daysToPullSuspCmopNonCs", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NEW LABEL STOCK", "newLabelStock", "SET_OF_CODES", "1", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.2", "PROC TEL REFILLS ALL DIVISIONS", "procTelRefillsAllDivisions", "SET_OF_CODES", "RF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXTERNAL INTERFACE", "externalInterface", "SET_OF_CODES", "1", "30", "", List.of("0:INTERFACE TURNED OFF", "1:SEND ALL ORDERS AND PRINT LABEL", "2:SEND ALL ORDERS AND DON'T PRINT LABEL", "3:SEND MARKED ORDERS AND DON'T PRINT", "4:SEND MARKED ORDERS AND PRINT LABEL"), false));
    list.add(new FileManDD.FieldSpec("6", "BLANK LABEL BETWEEN PATIENTS", "blankLabelBetweenPatients", "SET_OF_CODES", "1", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "VERIFYING PHARMACIST ON LABELS", "verifyingPharmacistOnLabels", "SET_OF_CODES", "1", "32", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "CPRS ORDERING INSTITUTION", "cprsOrderingInstitution", "MULTIPLE", "INI1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ERX CLINIC", "defaultErxClinic", "POINTER", "10", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "ERX DEFAULT LOOKBACK DAYS", "erxDefaultLookbackDays", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "INI", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "NPI INSTITUTION", "npiInstitution", "POINTER", "INI", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "AUTOMATED DISPENSE", "automatedDispense", "SET_OF_CODES", "DISP", "1", "", List.of("0:Less than V2.4", "2.4:HL7 V.2.4"), false));
    list.add(new FileManDD.FieldSpec("105.1", "FILE RELEASE DATE/TIME", "fileReleaseDateTime", "SET_OF_CODES", "DISP", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("105.2", "ENABLE MASTER FILE UPDATE", "enableMasterFileUpdate", "SET_OF_CODES", "DISP", "3", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "SCRIPTALK DEVICE", "scriptalkDevice", "POINTER", "STALK", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.1", "SCRIPTALK AUTO-PRINT SETTINGS", "scriptalkAutoPrintSettings", "SET_OF_CODES", "STALK", "2", "", List.of("A:AUTO PRINT", "M:MANUAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("107.2", "SCRIPTALK PRINTER TYPE", "scriptalkPrinterType", "SET_OF_CODES", "STALK", "3", "", List.of("2:2K LABEL", "10:10K LABEL"), false));
    list.add(new FileManDD.FieldSpec("107.3", "VOID OTHER LABELS", "voidOtherLabels", "SET_OF_CODES", "STALK", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("109", "LABEL/PROFILE MONITOR MAX", "labelProfileMonitorMax", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "FDA MED GUIDE PRINT SERVER URL", "fdaMedGuidePrintServerUrl", "STRING", "FDAS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "FDA MED GUIDE PRINTER", "fdaMedGuidePrinter", "MULTIPLE", "FDA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "NARCOTICS NUMBERED DIFFERENTLY", "narcoticsNumberedDifferently", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1001", "NARCOTIC LOWER BOUND", "narcoticLowerBound", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002", "NARCOTIC UPPER BOUND", "narcoticUpperBound", "NUMBER", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002.1", "LAST NARCOTIC NUMBER ISSUED", "lastNarcoticNumberIssued", "NUMBER", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "IB SERVICE/SECTION", "ibServiceSection", "POINTER", "IB", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "NARRATIVE FOR COPAY DOCUMENT", "narrativeForCopayDocument", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1005", "NARRATIVE REFILLABLE RX", "narrativeRefillableRx", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1006", "NARRATIVE NON-REFILLABLE RX", "narrativeNonRefillableRx", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1007", "CHARGE LOCATION", "chargeLocation", "POINTER", "PFS", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1008", "NCPDP NUMBER", "ncpdpNumber", "STRING", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "PRESCRIPTION # LOWER BOUND", "prescriptionLowerBound", "NUMBER", "8", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "PRESCRIPTION # UPPER BOUND", "prescriptionUpperBound", "NUMBER", "8", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "LAST PRESCRIPTION # ISSUED", "lastPrescriptionIssued", "NUMBER", "8", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2004", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "LOGICAL LINK", "logicalLink", "POINTER", "8", "4", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "DISPENSE DNS NAME", "dispenseDnsName", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2007", "DISPENSE DNS PORT", "dispenseDnsPort", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "DISPENSING SYSTEM PRINTER", "dispensingSystemPrinter", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static void addFields_59_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2030", "PROCESS AUTO REFILLS FOR INPAT", "processAutoRefillsForInpat", "SET_OF_CODES", "RF", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2035", "PROCESS AUTO REFILLS FOR CNH", "processAutoRefillsForCnh", "SET_OF_CODES", "RF", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3001", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "9", "2", "", List.of("1:ON", "0:OFF"), false));
  }

  private static FileManDD.FileSchema buildSchema_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(83);
    addFields_59_0(list);
    addFields_59_1(list);
    return new FileManDD.FileSchema("59", "OUTPATIENT SITE", "^PS(59,", List.copyOf(list));
  }

  private static void addFields_59_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT QUEUED", "reportQueued", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_59_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_59_1_0(list);
    return new FileManDD.FileSchema("59.1", "OUTPATIENT AMIS DATA", "^PS(59.1,", List.copyOf(list));
  }

  private static void addFields_59_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILL COUNTS", "fillCounts", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF FILL", "typeOfFill", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COST", "cost", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_59_12_0(list);
    return new FileManDD.FileSchema("59.12", "OUTPATIENT PHARMACY MANAGEMENT DATA", "^PS(59.12,", List.copyOf(list));
  }

  private static void addFields_59_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_59_2_0(list);
    return new FileManDD.FileSchema("59.2", "WAITING TIME", "^PS(59.2,", List.copyOf(list));
  }

  private static void addFields_59_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME/TICKET", "nameTicket", "SET_OF_CODES", "0", "2", "", List.of("N:NAME", "T:TICKET"), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY DEVICE", "displayDevice", "POINTER", "0", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RUNNING", "running", "STRING", "RUN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STOP", "stop", "SET_OF_CODES", "STOP", "1", "", List.of("1:Y"), false));
    list.add(new FileManDD.FieldSpec("5", "MESSAGE", "message", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DURATION", "duration", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISPLAY SETUP HELP TEXT", "displaySetupHelpText", "SET_OF_CODES", "3", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "AUTO-START DISPLAY DEVICE", "autoStartDisplayDevice", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "START TIME", "startTime", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STOP TIME", "stopTime", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TWO COLUMN DISPLAY", "twoColumnDisplay", "SET_OF_CODES", "3", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "DISPLAY WAIT TIME", "displayWaitTime", "SET_OF_CODES", "3", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "NORMAL WAIT TIME", "normalWaitTime", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SITE #", "site", "POINTER", "3", "8", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "TASK #", "task", "NUMBER", "3", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_59_3_0(list);
    return new FileManDD.FileSchema("59.3", "GROUP DISPLAY", "^PS(59.3,", List.copyOf(list));
  }

  private static void addFields_59_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "NDF VERSION", "ndfVersion", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "LAST DRUG CONVERTED", "lastDrugConverted", "POINTER", "10", "4", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "V4 CONVERSION COMPLETED", "v4ConversionCompleted", "SET_OF_CODES", "10", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "RESTART NUMBER", "restartNumber", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CONVERSION REMATCH OPTION DONE", "conversionRematchOptionDone", "SET_OF_CODES", "10", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "PMIS PRINTER", "pmisPrinter", "POINTER", "10", "6", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PMIS LANGUAGE", "pmisLanguage", "SET_OF_CODES", "10", "7", "", List.of("1:English", "2:Spanish"), false));
    list.add(new FileManDD.FieldSpec("15", "PMIS SECTION DELETE", "pmisSectionDelete", "STRING", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "WARNING LABEL SOURCE", "warningLabelSource", "SET_OF_CODES", "10", "9", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("16.1", "CMOP WARNING LABEL SOURCE", "cmopWarningLabelSource", "SET_OF_CODES", "10", "10", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("16.2", "OPAI WARNING LABEL SOURCE", "opaiWarningLabelSource", "SET_OF_CODES", "10", "11", "", List.of("N:NEW"), false));
    list.add(new FileManDD.FieldSpec("17", "PPS-N ACCOUNT TYPE", "ppsNAccountType", "SET_OF_CODES", "10", "12", "", List.of("P:PRODUCTION", "Q:NATIONAL TEST SQA", "S:PRODUCT SUPPORT", "T:TEST ACCOUNT", "N:QA NDFMS"), true));
    list.add(new FileManDD.FieldSpec("20.01", "IV STATS/200 CONVERSION STATUS", "ivStats200ConversionStatus", "SET_OF_CODES", "20", "10", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 50.8", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("20.1", "VERSION NUMBER LAST INITS RUN", "versionNumberLastInitsRun", "NUMBER", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.11", "NEW PERSON CONVERSION DATE", "newPersonConversionDate", "DATE_FM", "20", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.12", "PRIMARY DRUG CONVERSION DATE", "primaryDrugConversionDate", "DATE_FM", "20", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.13", "DATE V4 PRE-PACKET INSTALLED", "dateV4PrePacketInstalled", "DATE_FM", "20", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.14", "LAST N-V ORDER CONVERTED TO V4", "lastNVOrderConvertedToV4", "POINTER", "20", "14", "53.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.15", "DATE NON-VERIFIED CONVERTED", "dateNonVerifiedConverted", "DATE_FM", "20", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.16", "ORDERABLE ITEM CONVERSION DATE", "orderableItemConversionDate", "DATE_FM", "20", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "DATE INITS LAST RUN", "dateInitsLastRun", "DATE_FM", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "USER TO LAST RUN INITS", "userToLastRunInits", "POINTER", "20", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "SITE FOR BACKGROUND JOB", "siteForBackgroundJob", "POINTER", "20", "4", "59.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.401", "UD STATS/200 CONVERSION MARKER", "udStats200ConversionMarker", "DATE_FM", "20.4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.402", "IV STATS/200 CONVERSION STATUS", "ivStats200ConversionStatus2", "SET_OF_CODES", "20.4", "2", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 50.8", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("20.403", "NEW PERSON CONVERSION DATE", "newPersonConversionDate2", "DATE_FM", "20.4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.404", "LAST N-V ORDER CONVERTED TO V4", "lastNVOrderConvertedToV42", "POINTER", "20.4", "4", "53.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.405", "DATE NON-VERIFIED CONVERTED", "dateNonVerifiedConverted2", "DATE_FM", "20.4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.406", "LAST PAT CONVERTED FOR VER 4", "lastPatConvertedForVer4", "NUMBER", "20.4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.407", "LAST PICK LIST TO PD MARKER", "lastPickListToPdMarker", "NUMBER", "20.4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.408", "DATE PICK LISTS CONVERT TO PD", "datePickListsConvertToPd", "DATE_FM", "20.4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.409", "ORDER SET CONVERSION MARKER", "orderSetConversionMarker", "STRING", "20.4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.41", "ORDER SET CONVERSION DATE", "orderSetConversionDate", "DATE_FM", "20.4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.411", "DATE UD STATS FILE CONVERTED", "dateUdStatsFileConverted", "DATE_FM", "20.4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "DATE ATC DATA CONVERTED", "dateAtcDataConverted", "DATE_FM", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.6", "DEFAULT WARD", "defaultWard", "POINTER", "20", "6", "59.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.8", "LAST PATIENT CONVERTED TO V4", "lastPatientConvertedToV4", "POINTER", "20", "8", "55", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.9", "UD STATS/200 CONVERSION STATUS", "udStats200ConversionStatus", "SET_OF_CODES", "20", "9", "", List.of("0:NOT YET STARTED", "1:MOVING CONVERTED DATA TO UTILITY", "2:MOVING CONVERTED DATA BACK TO 57.6", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("21", "NON-FORMULARY MESSAGE", "nonFormularyMessage", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "WARD ACTIONS", "wardActions", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "D/C ON SERVICE TRANSFER", "dCOnServiceTransfer", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "INPATIENT ORDER NUMBER", "inpatientOrderNumber", "NUMBER", "25", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "DATE 5.0 UD VER CONV FINISHED", "date50UdVerConvFinished", "DATE_FM", "20.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "DATE 5.0 CONVERSION COMPLETED", "date50ConversionCompleted", "DATE_FM", "20.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.3", "DATE 5.0 PICK LIST CONV FINISH", "date50PickListConvFinish", "DATE_FM", "20.5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "DATE 5.0 ORDER SET CONV FINISH", "date50OrderSetConvFinish", "DATE_FM", "20.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRINT 6 BLOCKS FOR THE PRN MAR", "print6BlocksForThePrnMar", "SET_OF_CODES", "26", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.2", "ATC SORT PARAMETER", "atcSortParameter", "SET_OF_CODES", "26", "2", "", List.of("0:ATC MNEMONIC", "1:ADMIN TIME"), false));
    list.add(new FileManDD.FieldSpec("26.3", "PRINT DIET ABBR LABEL ON MAR", "printDietAbbrLabelOnMar", "SET_OF_CODES", "26", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.4", "MAR SORT", "marSort", "SET_OF_CODES", "26", "4", "", List.of("0:Sort by order's Schedule Type and then Medication Names.", "1:Sort by order's Medication Names."), false));
    list.add(new FileManDD.FieldSpec("26.5", "CALC UNITS NEEDED PRN ORDERS", "calcUnitsNeededPrnOrders", "SET_OF_CODES", "26", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("26.6", "DAYS UNTIL STOP FOR ONE-TIME", "daysUntilStopForOneTime", "NUMBER", "26", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.7", "ROUND ATC PICK LIST UNITS", "roundAtcPickListUnits", "SET_OF_CODES", "26", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26.8", "HOURS OF RECENTLY DC/EXPIRED", "hoursOfRecentlyDcExpired", "NUMBER", "26", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PRIORITIES FOR PENDING NOTIFY", "prioritiesForPendingNotify", "SET_OF_CODES", "27", "1", "", List.of("S:STAT", "SA:STAT/ASAP", "SAN:STAT/ASAP/NOW", "A:ASAP", "AN:ASAP/NOW", "N:NOW", "SN:STAT/NOW"), false));
    list.add(new FileManDD.FieldSpec("27.1", "PRIORITIES FOR ACTIVE NOTIFY", "prioritiesForActiveNotify", "SET_OF_CODES", "27", "2", "", List.of("S:STAT", "SA:STAT/ASAP", "SAN:STAT/ASAP/NOW", "A:ASAP", "AN:ASAP/NOW", "N:NOW", "SN:STAT/NOW"), false));
    list.add(new FileManDD.FieldSpec("30.1", "DATE IV ORDERS CONVERTED", "dateIvOrdersConverted", "DATE_FM", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "LAST PATIENT CONVERTED (IV)", "lastPatientConvertedIv", "POINTER", "30", "2", "55", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DAYS TO RETAIN IV STATISTICS", "daysToRetainIvStatistics", "NUMBER", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "IV IDENTIFIER", "ivIdentifier", "STRING", "31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "EXPIRED IV TIME LIMIT", "expiredIvTimeLimit", "NUMBER", "31", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DEFAULT OUTPATIENT SITE", "defaultOutpatientSite", "POINTER", "40", "1", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.1", "ADMISSION CANCEL OF RXS", "admissionCancelOfRxs", "SET_OF_CODES", "40.1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.11", "INTERDIVISIONAL PROCESSING", "interdivisionalProcessing", "SET_OF_CODES", "40.1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.12", "DIVISION PROMPT ASKED", "divisionPromptAsked", "SET_OF_CODES", "40.1", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.13", "REFILL/RENEW DIVISION", "refillRenewDivision", "POINTER", "40.1", "4", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.14", "DAYS PRINTED RX STAYS IN 52.5", "daysPrintedRxStaysIn525", "NUMBER", "40.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.15", "POLYPHARMACY W/ACTION PROFILE", "polypharmacyWActionProfile", "SET_OF_CODES", "40.1", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.16", "AUTOMATE CPRS REFILL", "automateCprsRefill", "SET_OF_CODES", "40.1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.19", "EXEMPT WARD FROM AUTOCANCEL", "exemptWardFromAutocancel", "MULTIPLE", "40.19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.2", "USE OF ANOTHER LANGUAGE", "useOfAnotherLanguage", "SET_OF_CODES", "40.2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.21", "SECONDS", "seconds", "STRING", "40.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.22", "MINUTES", "minutes", "STRING", "40.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.23", "DAYS", "days", "STRING", "40.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.24", "WEEKS", "weeks", "STRING", "40.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.25", "HOURS", "hours", "STRING", "40.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.26", "MONTHS", "months", "STRING", "40.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.27", "AND", "and", "STRING", "40.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.28", "THEN", "then", "STRING", "40.2", "9", "", List.of(), false));
  }

  private static void addFields_59_7_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("40.29", "EXCEPT", "except", "STRING", "40.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.3", "ONE", "one", "STRING", "40.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.31", "TWO", "two", "STRING", "40.3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.32", "THREE", "three", "STRING", "40.3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.33", "FOUR", "four", "STRING", "40.3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.34", "FIVE", "five", "STRING", "40.3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.35", "SIX", "six", "STRING", "40.3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.36", "SEVEN", "seven", "STRING", "40.3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.37", "EIGHT", "eight", "STRING", "40.3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.38", "NINE", "nine", "STRING", "40.3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.39", "TEN", "ten", "STRING", "40.3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.4", "ONE-HALF", "oneHalf", "STRING", "40.3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.41", "ONE-FOURTH", "oneFourth", "STRING", "40.3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.42", "ONE-THIRD", "oneThird", "STRING", "40.3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.43", "TWO-THIRDS", "twoThirds", "STRING", "40.3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.44", "THREE-FOURTHS", "threeFourths", "STRING", "40.3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.45", "FOR", "forVal", "STRING", "40.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LAST RX PRE V6", "lastRxPreV6", "NUMBER", "49.99", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TOTAL RX'S PURGED TO DATE", "totalRxSPurgedToDate", "NUMBER", "40.01", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.1", "TRANSMISSION START DATE", "transmissionStartDate", "DATE_FM", "46", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.2", "TRANSMISSION END DATE", "transmissionEndDate", "DATE_FM", "46", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.3", "BATCH CONTROL ID", "batchControlId", "STRING", "46", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.4", "NUMBER OF MSH COUNT", "numberOfMshCount", "NUMBER", "46", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.5", "NUMBER OF LINES COUNT", "numberOfLinesCount", "NUMBER", "46", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "SCRIPTALK PRINT DEVICE MAPPING", "scriptalkPrintDeviceMapping", "MULTIPLE", "47", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "RX# UPPER BOUND WARNING LIMIT", "rxUpperBoundWarningLimit", "NUMBER", "48", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.95", "DATE AUTO-EXPIRE COMPLETED", "dateAutoExpireCompleted", "DATE_FM", "49.99", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.96", "DATE V7 INSTALLED", "dateV7Installed", "DATE_FM", "49.99", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.97", "LAST RX CONVERTED", "lastRxConverted", "NUMBER", "49.99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.98", "DATE OP 6 INSTALLED", "dateOp6Installed", "DATE_FM", "49.99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.981", "V7 POST BACKGROUND START", "v7PostBackgroundStart", "DATE_FM", "49.99", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("49.982", "V7 POST BACKGROUND STOP", "v7PostBackgroundStop", "DATE_FM", "49.99", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("49.99", "OUTPATIENT VERSION", "outpatientVersion", "NUMBER", "49.99", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "AR/WS AMIS UPDATE", "arWsAmisUpdate", "DATE_FM", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.01", "AR/WS VERSION", "arWsVersion", "NUMBER", "59.99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.02", "DATE INSTALLED", "dateInstalled", "DATE_FM", "59.99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.1", "BACKORDER CONVERSION", "backorderConversion", "DATE_FM", "59.99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.2", "MULTI-DIVISION CONVERSION", "multiDivisionConversion", "DATE_FM", "59.99", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.3", "WARD (for %) CONVERSION", "wardForConversion", "DATE_FM", "59.99", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59.4", "RETURN REASON CONVERSION", "returnReasonConversion", "DATE_FM", "59.99", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.02", "LAST PAT CONVERTED FOR VER 4", "lastPatConvertedForVer42", "NUMBER", "60", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "*BAXTER ATC 212 DEVICE", "baxterAtc212Device", "STRING", "60", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.2", "DAYS NEW LABELS LAST", "daysNewLabelsLast", "NUMBER", "61", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.51", "PICK LIST AUTO-PURGE", "pickListAutoPurge", "NUMBER", "63.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.52", "DATE/TIME AUTO-PURGE EDITED", "dateTimeAutoPurgeEdited", "DATE_FM", "63.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.53", "USER LAST EDITING AUTO-PURGE", "userLastEditingAutoPurge", "POINTER", "63.5", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.54", "DATE PICK LIST LAST FILED AWAY", "datePickListLastFiledAway", "DATE_FM", "63.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "PARAM FILE CONVERSION STATUS", "paramFileConversionStatus", "SET_OF_CODES", "20.4", "12", "", List.of("0:NOT YET STARTED", "1:MOVING DATA TO TMP", "2:MOVING DATA BACK TO 53.45.", "3:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("65", "PICK LIST CONVERSION DATE", "pickListConversionDate", "DATE_FM", "20.4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "V4.5 PICK LIST CONVERT MARKER", "v45PickListConvertMarker", "NUMBER", "20.4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "V4.5 PICK LIST CONVERT STATUS", "v45PickListConvertStatus", "SET_OF_CODES", "20.4", "15", "", List.of("1:MOVING DATA TO XTMP", "2:MOVING DATA FROM XTMP TO PS(53.5"), false));
    list.add(new FileManDD.FieldSpec("70", "LAST DRUG LINKED", "lastDrugLinked", "POINTER", "70", "1", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.1", "LAST DRUG LINKER", "lastDrugLinker", "POINTER", "70", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.2", "LAST DRUG LINK DATE", "lastDrugLinkDate", "DATE_FM", "70", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DATE V2 CS/DA CONVERSION", "dateV2CsDaConversion", "DATE_FM", "70", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "INPATIENT DISPENSING UPDATE?", "inpatientDispensingUpdate", "SET_OF_CODES", "70", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "PSS VERSION", "pssVersion", "NUMBER", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "ORDERABLE ITEM STATUS TRACKER", "orderableItemStatusTracker", "SET_OF_CODES", "80", "2", "", List.of("1:AUTO CREATE STARTED", "2:AUTO CREATE FINISHED", "3:MANUAL CREATE DONE", "0:AUTO CREATE NEVER STARTED", "4:SEND MASTER FILE UPDATE TO OERR"), false));
    list.add(new FileManDD.FieldSpec("82", "DOSING ACTIVITY DATE AND TIME", "dosingActivityDateAndTime", "MULTIPLE", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PSU PBM JOB", "psuPbmJob", "DATE_FM", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.01", "PBM AR/WS AOU MAPPINGS", "pbmArWsAouMappings", "MULTIPLE", "90.01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.02", "PBM CS NAOU MAPPINGS", "pbmCsNaouMappings", "MULTIPLE", "90.02", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.03", "PBM DA PHARM LOC MAPPINGS", "pbmDaPharmLocMappings", "MULTIPLE", "90.03", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "DOSE CONVERSION STATUS TRACKER", "doseConversionStatusTracker", "SET_OF_CODES", "80", "3", "", List.of("0:CONVERSION NEVER RUN", "1:CONVERSION QUEUED", "2:CONVERSION STARTED", "3:CONVERSION COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("92", "DOSE CONVERSION START", "doseConversionStart", "DATE_FM", "80", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "DOSE CONVERSION STOP", "doseConversionStop", "DATE_FM", "80", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "DOSE CONVERSION RUN BY", "doseConversionRunBy", "POINTER", "80", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "DOSING ON/OFF", "dosingOnOff", "SET_OF_CODES", "81", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("96", "COPY INDICATION TO SIG", "copyIndicationToSig", "SET_OF_CODES", "81", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "FDA MED GUIDE SERVER URL", "fdaMedGuideServerUrl", "STRING", "FDA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "101", "1", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec("102", "PHARMACY OPERATING MODE", "pharmacyOperatingMode", "SET_OF_CODES", "0", "2", "", List.of("MBM:MEDS BY MAIL", "VAMC:VA MEDICAL CENTER"), false));
    list.add(new FileManDD.FieldSpec("103", "VA PHARMACOGENOMICS URL", "vaPharmacogenomicsUrl", "STRING", "PGX", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(153);
    addFields_59_7_0(list);
    addFields_59_7_1(list);
    return new FileManDD.FileSchema("59.7", "PHARMACY SYSTEM", "^PS(59.7,", List.copyOf(list));
  }

  private static void addFields_59_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_59_9_0(list);
    return new FileManDD.FileSchema("59.9", "PBM PATIENT DEMOGRAPHICS", "^PSUDEM(", List.copyOf(list));
  }

  private static void addFields_9009032_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9009032_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9009032_3_0(list);
    return new FileManDD.FileSchema("9009032.3", "APSP INTERVENTION TYPE", "^APSPQA(32.3,", List.copyOf(list));
  }

  private static void addFields_9009032_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTERVENTION DATE", "interventionDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER", "provider", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PHARMACIST", "pharmacist", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DRUG", "drug", "POINTER", "0", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INSTITUTED BY", "institutedBy", "SET_OF_CODES", "0", "6", "", List.of("1:PHARMACY", "2:PROVIDER", "3:NURSING", "4:PATIENT OR FAMILY", "5:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".07", "INTERVENTION", "intervention", "POINTER", "0", "7", "9009032.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "RECOMMENDATION", "recommendation", "POINTER", "0", "8", "9009032.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "WAS PROVIDER CONTACTED", "wasProviderContacted", "SET_OF_CODES", "0", "9", "", List.of("0:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "PROVIDER CONTACTED", "providerContacted", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "RECOMMENDATION ACCEPTED", "recommendationAccepted", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "AGREE WITH PROVIDER", "agreeWithProvider", "SET_OF_CODES", "0", "13", "", List.of("0:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "ORIGINATING PACKAGE", "originatingPackage", "SET_OF_CODES", "0", "14", "", List.of("0:OUTPATIENT", "1:INPATIENT"), false));
    list.add(new FileManDD.FieldSpec(".15", "RX #", "rx", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DIVISION", "division", "POINTER", "0", "16", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "FINANCIAL COST", "financialCost", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100", "OTHER FOR INTERVENTION", "otherForIntervention", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "OTHER FOR RECOMMENDATION", "otherForRecommendation", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1300", "REASON FOR INTERVENTION", "reasonForIntervention", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400", "ACTION TAKEN", "actionTaken", "WORD_PROCESSING", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "CLINICAL IMPACT", "clinicalImpact", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1600", "FINANCIAL IMPACT", "financialImpact", "WORD_PROCESSING", "16", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9009032_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_9009032_4_0(list);
    return new FileManDD.FileSchema("9009032.4", "APSP INTERVENTION", "^APSPQA(32.4,", List.copyOf(list));
  }

  private static void addFields_9009032_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "RECOMMENDATION", "recommendation", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_9009032_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_9009032_5_0(list);
    return new FileManDD.FileSchema("9009032.5", "APSP INTERVENTION RECOMMENDATION", "^APSPQA(32.5,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String ingredient1,
      String ingredient2,
      String severity,
      String nationallyEntered,
      Double totalIndexes,
      String inactivationDate,
      String locallyEdited,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "56",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("L", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (ingredient1 != null && !ingredient1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, ingredient1);
      if (ingredient2 != null && !ingredient2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, ingredient2);
      if (severity != null && !severity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, severity);
      if (nationallyEntered != null && !nationallyEntered.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, nationallyEntered);
      if (totalIndexes != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(totalIndexes));
      if (inactivationDate != null && !inactivationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, inactivationDate);
      if (locallyEdited != null && !locallyEdited.isEmpty()) byNode.computeIfAbsent("L", k -> new LinkedHashMap<>()).put(1, locallyEdited);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

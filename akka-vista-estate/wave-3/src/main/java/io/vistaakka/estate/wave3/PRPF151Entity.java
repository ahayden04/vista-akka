package io.vistaakka.estate.wave3;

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
 *   Prefix: PRPF | Name: INTEGRATED PATIENT FUNDS | ^DIC(9.4) IEN: 151 | Wave: 3
 *   Owned FileMan Files: 8 (8 with live ^DD schemas, 127 total ^DD fields) | Primary File: #470.1 (^PRPF(470.1,)
 *   Mapped RPCs: 2 | MUMPS Routines: 44
 */
@Component(id = "vista-prpf-151")
public class PRPF151Entity extends EventSourcedEntity<PRPF151Entity.State, PRPF151Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("470:^PRPF(470,", "470.1:^PRPF(470.1,", "470.2:^PRPF(470.2,", "470.3:^PRPF(470.3,", "470.4:^PRPF(470.4,", "470.5:^PRPFT(470.5,", "470.6:^PRPF(470.6,", "470.9:^PRPF(470.9,");
  public static final List<String> MAPPED_RPCS = List.of("PRPF DATABASE DIAG", "PRPF DATABASE EXTR");
  public static final String PRIMARY_FILE_NUM = "470.1";
  public static final int DD_FILES_TYPED = 8;
  public static final int DD_FIELDS_TYPED = 127;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("470", buildSchema_470());
    map.put("470.1", buildSchema_470_1());
    map.put("470.2", buildSchema_470_2());
    map.put("470.3", buildSchema_470_3());
    map.put("470.4", buildSchema_470_4());
    map.put("470.5", buildSchema_470_5());
    map.put("470.6", buildSchema_470_6());
    map.put("470.9", buildSchema_470_9());
    return Map.copyOf(map);
  }

  private static void addFields_470_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACCOUNT STATUS", "accountStatus", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT TYPE", "patientType", "SET_OF_CODES", "0", "3", "", List.of("L:LIMITED UNRESTRICTED", "R:RESTRICTED", "U:UNRESTRICTED", "X:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "SET_OF_CODES", "0", "4", "", List.of("A:ADJUDGED INCOMPETENT", "R:RATED INCOMPETENT", "C:COMPETENT", "N:NOT RATED", "X:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("4", "INDIGENT", "indigent", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "APPORTIONEE $", "apportionee", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "GUARDIAN $", "guardian", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INSTITUTIONAL AWARD", "institutionalAward", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REGIONAL OFFICE", "regionalOffice", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "OTHER ASSETS", "otherAssets", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE OF LAST TRANSACTION", "dateOfLastTransaction", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "DATE OF CURRENT RESTRICTION", "dateOfCurrentRestriction", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.7", "PROVIDER AUTH RESTRICT", "providerAuthRestrict", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.9", "PROVIDER CONVERTED", "providerConverted", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "BALANCE CARRIED FORWARD", "balanceCarriedForward", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PVT SOURCE CARRIED FORWARD", "pvtSourceCarriedForward", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "GRATUITOUS CARRIED FORWARD", "gratuitousCarriedForward", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "STORED BALANCE", "storedBalance", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "COMPUTED BALANCE", "computedBalance", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STORED PRIVATE SOURCE", "storedPrivateSource", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "COMPUTED PRIVATE SOURCE", "computedPrivateSource", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STORED GRATUITOUS", "storedGratuitous", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "COMPUTED GRATUITOUS", "computedGratuitous", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "AMOUNT RESTRICTED PER MONTH", "amountRestrictedPerMonth", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "AMOUNT RESTRICTED PER WEEK", "amountRestrictedPerWeek", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "RESTRICTION MONTH", "restrictionMonth", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RESTRICTION WEEK #", "restrictionWeek", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MONTHLY RESTRICTION BALANCE", "monthlyRestrictionBalance", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "WEEKLY RESTRICTION BALANCE", "weeklyRestrictionBalance", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "MINIMUM BALANCE #1", "minimumBalance1", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "MAXIMUM BALANCE #1", "maximumBalance1", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MINIMUM BALANCE #2", "minimumBalance2", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "MAXIMUM BALANCE #2", "maximumBalance2", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PATIENT TRANSACTION", "patientTransaction", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.5", "DEFERRED BALANCE", "deferredBalance", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DEFERRED CREDIT REF #", "deferredCreditRef", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUSPENSE DATE", "suspenseDate", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "INCOME SOURCE", "incomeSource", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "GENERAL INFORMATION/REMARKS", "generalInformationRemarks", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SPECIAL REMARKS", "specialRemarks", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DOB", "dob", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "WARD", "ward", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CLAIM NUMBER", "claimNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "STREET ADDRESS", "streetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "STREET ADDRESS 2", "streetAddress2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "STREET ADDRESS 3", "streetAddress3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "CITY", "city", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "STATE", "state", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "ZIP CODE", "zipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CARD TO BE PRINTED?", "cardToBePrinted", "SET_OF_CODES", "1", "13", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("61", "ON DORMANT ACCOUNT LIST", "onDormantAccountList", "SET_OF_CODES", "1", "14", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("62", "ON MIN/MAX1 LIST", "onMinMax1List", "SET_OF_CODES", "1", "15", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("63", "ON MIN/MAX2 LIST", "onMinMax2List", "SET_OF_CODES", "1", "16", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("64", "ACCOUNT OUT OF BALANCE", "accountOutOfBalance", "SET_OF_CODES", "1", "17", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("65", "ON SUSPENSE DISPLAY LIST", "onSuspenseDisplayList", "SET_OF_CODES", "1", "18", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("66", "ON ACTIVE ACCOUNT LIST", "onActiveAccountList", "SET_OF_CODES", "1", "19", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("67", "PRINT ON OVERDUE LIST?", "printOnOverdueList", "SET_OF_CODES", "1", "20", "", List.of("Y:YES"), true));
    list.add(new FileManDD.FieldSpec("68", "RECORD LOCKED", "recordLocked", "SET_OF_CODES", "9", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("69", "RECORD LOCKED BY", "recordLockedBy", "POINTER", "9", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RECORD LOCKED TERMINAL", "recordLockedTerminal", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "FUTURE MONTH", "futureMonth", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "FUTURE WEEK", "futureWeek", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "STATION NAME", "stationName", "POINTER", "12", "1", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_470() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(64);
    addFields_470_0(list);
    return new FileManDD.FileSchema("470", "PATIENT FUNDS", "^PRPF(470,", List.copyOf(list));
  }

  private static void addFields_470_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "470", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT TRANSACTION #", "patientTransaction", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMOUNT", "amount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DATE TRANSACTION ENTERED", "dateTransactionEntered", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS BETWEEN DATES", "daysBetweenDates", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REFERENCE", "reference", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEPOSIT/WITHDRAWAL", "depositWithdrawal", "SET_OF_CODES", "0", "8", "", List.of("D:DEPOSIT", "W:WITHDRAWAL"), true));
    list.add(new FileManDD.FieldSpec("8", "CASH/CHECK/OTHER", "cashCheckOther", "SET_OF_CODES", "0", "9", "", List.of("1:CASH", "2:CHECK", "3:OTHER"), true));
    list.add(new FileManDD.FieldSpec("9", "SOURCE", "source", "SET_OF_CODES", "0", "10", "", List.of("P:PRIVATE SOURCE", "G:GRATUITOUS", "B:BOTH"), false));
    list.add(new FileManDD.FieldSpec("10", "FORM", "form", "POINTER", "0", "11", "470.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "PRIVATE SOURCE AMT", "privateSourceAmt", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "GRATUITOUS AMOUNT", "gratuitousAmount", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PATIENT FUNDS CLERK", "patientFundsClerk", "POINTER", "0", "14", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("13.5", "VALIDATION CODE", "validationCode", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "VALIDATION VERSION", "validationVersion", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ELECTRONIC SIGNATURE", "electronicSignature", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REMARKS", "remarks", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BALANCE CARRIED FORWARD AMT", "balanceCarriedForwardAmt", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PVT SOURCE BAL CARRIED FWD", "pvtSourceBalCarriedFwd", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "GRATUITOUS BAL CARRIED FWD", "gratuitousBalCarriedFwd", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DEFERRAL DATE", "deferralDate", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SIG CONVERSION COMPLETED", "sigConversionCompleted", "SET_OF_CODES", "0", "22", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "SIGNATURE CODE DATE/TIME", "signatureCodeDateTime", "DATE_FM", "0", "23", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_470_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_470_1_0(list);
    return new FileManDD.FileSchema("470.1", "PATIENT FUNDS MASTER TRANSACTION", "^PRPF(470.1,", List.copyOf(list));
  }

  private static void addFields_470_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FORM TITLE", "formTitle", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF ACTION", "typeOfAction", "SET_OF_CODES", "0", "3", "", List.of("D:DEPOSIT", "W:WITHDRAWAL", "B:BOTH"), false));
  }

  private static FileManDD.FileSchema buildSchema_470_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_470_2_0(list);
    return new FileManDD.FileSchema("470.2", "PATIENT FUNDS FORMS", "^PRPF(470.2,", List.copyOf(list));
  }

  private static void addFields_470_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COUNTER VALUE", "counterValue", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_470_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_470_3_0(list);
    return new FileManDD.FileSchema("470.3", "PATIENT FUNDS TRANSACTION COUNTER", "^PRPF(470.3,", List.copyOf(list));
  }

  private static void addFields_470_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISCREPANCY ID", "discrepancyId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELD #", "field", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RECORD NUMBER", "recordNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ERROR TYPE", "errorType", "SET_OF_CODES", "0", "7", "", List.of("1:Pointer to missing record in File 16.", "2:A3 cross-reference to file 200 missing."), false));
    list.add(new FileManDD.FieldSpec("7", "ENTRY POINT OF PROGRAM", "entryPointOfProgram", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CONVERSION PROGRAM NAME", "conversionProgramName", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_470_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_470_4_0(list);
    return new FileManDD.FileSchema("470.4", "PATIENT FUNDS CONVERSION DISCREPANCY", "^PRPF(470.4,", List.copyOf(list));
  }

  private static void addFields_470_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", " ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "470", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMOUNT", "amount", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "REFERENCE", "reference", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DEPOSIT/WITHDRAWAL", "depositWithdrawal", "SET_OF_CODES", "0", "8", "", List.of("D:DEPOSIT", "W:WITHDRAWAL"), true));
    list.add(new FileManDD.FieldSpec("8", "CASH/CHECK/OTHER", "cashCheckOther", "SET_OF_CODES", "0", "9", "", List.of("1:CASH", "2:CHECK", "3:OTHER"), true));
    list.add(new FileManDD.FieldSpec("9", "SOURCE", "source", "SET_OF_CODES", "0", "10", "", List.of("P:PRIVATE SOURCE", "G:GRATUITOUS", "B:BOTH"), true));
    list.add(new FileManDD.FieldSpec("10", "FORM", "form", "POINTER", "0", "11", "470.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "PRIVATE SOURCE AMT", "privateSourceAmt", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "GRATUITOUS AMOUNT", "gratuitousAmount", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PATIENT FUNDS CLERK NAME", "patientFundsClerkName", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "CODE", "code", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REMARKS", "remarks", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BALANCE CARRIED FORWARD AMT", "balanceCarriedForwardAmt", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PVT SOURCE BAL CARRIED FWD", "pvtSourceBalCarriedFwd", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "GRATUITOUS BAL CARRIED FWD", "gratuitousBalCarriedFwd", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DEFERRAL DATE", "deferralDate", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COUNT IN RESTRICTION BALANCE", "countInRestrictionBalance", "SET_OF_CODES", "0", "22", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_470_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_470_5_0(list);
    return new FileManDD.FileSchema("470.5", "PATIENT FUNDS TEMPORARY TRANSACTION", "^PRPFT(470.5,", List.copyOf(list));
  }

  private static void addFields_470_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FULL REMARK", "fullRemark", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_470_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_470_6_0(list);
    return new FileManDD.FileSchema("470.6", "PATIENT FUNDS REMARKS CODE", "^PRPF(470.6,", List.copyOf(list));
  }

  private static void addFields_470_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARCHIVE DATE", "archiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("0:ARCHIVE", "1:PURGE"), false));
    list.add(new FileManDD.FieldSpec("2", "THRU DATE OF PURGE", "thruDateOfPurge", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_470_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_470_9_0(list);
    return new FileManDD.FileSchema("470.9", "PATIENT FUNDS ARCHIVE HISTORY", "^PRPF(470.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(470.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String transactionId,
      String patientName,
      Double patientTransaction,
      Double amount,
      String transactionDate,
      String dateTransactionEntered,
      String reference,
      String depositWithdrawal,
      String cashCheckOther,
      String source,
      String form,
      Double privateSourceAmt,
      Double gratuitousAmount,
      String patientFundsClerk,
      String electronicSignature,
      String remarks,
      Double validationCode,
      Double balanceCarriedForwardAmt,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "470.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (transactionId != null && !transactionId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, transactionId);
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patientName);
      if (patientTransaction != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(patientTransaction));
      if (amount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(amount));
      if (transactionDate != null && !transactionDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, transactionDate);
      if (dateTransactionEntered != null && !dateTransactionEntered.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, dateTransactionEntered);
      if (reference != null && !reference.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, reference);
      if (depositWithdrawal != null && !depositWithdrawal.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, depositWithdrawal);
      if (cashCheckOther != null && !cashCheckOther.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, cashCheckOther);
      if (source != null && !source.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, source);
      if (form != null && !form.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, form);
      if (privateSourceAmt != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(privateSourceAmt));
      if (gratuitousAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(gratuitousAmount));
      if (patientFundsClerk != null && !patientFundsClerk.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, patientFundsClerk);
      if (electronicSignature != null && !electronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, electronicSignature);
      if (remarks != null && !remarks.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, remarks);
      if (validationCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(validationCode));
      if (balanceCarriedForwardAmt != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(balanceCarriedForwardAmt));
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
      return new State(id, "PRPF", 151, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prpf-151-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prpf-151-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prpf-151-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRPF151Entity(EventSourcedEntityContext context) {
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

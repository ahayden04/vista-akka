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
 *   Prefix: PSJ1 | Name: PSJ1 (PSJ*4.5*3) | ^DIC(9.4) IEN: 407 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 165 total ^DD fields) | Primary File: #57.1 (^PS(57.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psj1-407")
public class PSJ1407Entity extends EventSourcedEntity<PSJ1407Entity.State, PSJ1407Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("57.1:^PS(57.1,", "59.7:^PS(59.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "57.1";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 165;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("57.1", buildSchema_57_1());
    map.put("59.7", buildSchema_59_7());
    return Map.copyOf(map);
  }

  private static void addFields_57_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROTOCOL", "protocol", "POINTER", "0", "2", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:IV FLUID", "2:INPATIENT MEDICATION"), true));
    list.add(new FileManDD.FieldSpec("3", "PRIMARY DRUG", "primaryDrug", "POINTER", "1", "1", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MED ROUTE", "medRoute", "POINTER", "1", "2", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SCHEDULE", "schedule", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ADDITIVE", "additive", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOLUTION", "solution", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DOSAGE ORDERED", "dosageOrdered", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INFUSION RATE", "infusionRate", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROVIDER COMMENTS PROMPT", "providerCommentsPrompt", "SET_OF_CODES", "1", "6", "", List.of("1:DON'T PROMPT FOR PROVIDER COMMENTS"), false));
  }

  private static FileManDD.FileSchema buildSchema_57_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_57_1_0(list);
    return new FileManDD.FileSchema("57.1", "PHARMACY QUICK ORDER", "^PS(57.1,", List.copyOf(list));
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(57.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String protocol,
      String type,
      String primaryDrug,
      String medRoute,
      String schedule,
      String dosageOrdered,
      String infusionRate,
      String providerCommentsPrompt,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "57.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (protocol != null && !protocol.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, protocol);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, type);
      if (primaryDrug != null && !primaryDrug.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, primaryDrug);
      if (medRoute != null && !medRoute.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, medRoute);
      if (schedule != null && !schedule.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, schedule);
      if (dosageOrdered != null && !dosageOrdered.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, dosageOrdered);
      if (infusionRate != null && !infusionRate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, infusionRate);
      if (providerCommentsPrompt != null && !providerCommentsPrompt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, providerCommentsPrompt);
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
      return new State(id, "PSJ1", 407, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psj1-407-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psj1-407-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psj1-407-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSJ1407Entity(EventSourcedEntityContext context) {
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

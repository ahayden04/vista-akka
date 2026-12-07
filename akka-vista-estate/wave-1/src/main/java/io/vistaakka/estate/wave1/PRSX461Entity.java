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
 *   Prefix: PRSX | Name: PRS PATCH 6 | ^DIC(9.4) IEN: 461 | Wave: 1
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 146 total ^DD fields) | Primary File: #455.1 (^PRST(455.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-prsx-461")
public class PRSX461Entity extends EventSourcedEntity<PRSX461Entity.State, PRSX461Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("454.1:^PRSP(454.1,", "455.1:^PRST(455.1,", "455.5:^PRST(455.5,", "457.5:^PRST(457.5,", "458:^PRST(458,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "455.1";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 146;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("454.1", buildSchema_454_1());
    map.put("455.1", buildSchema_455_1());
    map.put("455.5", buildSchema_455_5());
    map.put("457.5", buildSchema_457_5());
    map.put("458", buildSchema_458());
    return Map.copyOf(map);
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(455.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double error,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "455.1",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (error != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(error));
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
      return new State(id, "PRSX", 461, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prsx-461-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prsx-461-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prsx-461-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRSX461Entity(EventSourcedEntityContext context) {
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

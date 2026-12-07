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
 *   Prefix: PRC | Name: IFCAP | ^DIC(9.4) IEN: 121 | Wave: 2
 *   Owned FileMan Files: 121 (121 with live ^DD schemas, 1999 total ^DD fields) | Primary File: #420.18 (^PRCD(420.18,)
 *   Mapped RPCs: 3 | MUMPS Routines: 1247
 */
@Component(id = "vista-prc-121")
public class PRC121Entity extends EventSourcedEntity<PRC121Entity.State, PRC121Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("401:^PRCM(401,", "410:^PRCS(410,", "410.1:^PRCS(410.1,", "410.2:^PRCS(410.2,", "410.3:^PRCS(410.3,", "410.4:^PRCS(410.4,", "410.5:^PRCS(410.5,", "410.6:^PRCS(410.6,", "410.7:^PRCS(410.7,", "410.8:^PRCS(410.8,", "410.9:^PRCS(410.9,", "411:^PRC(411,", "411.2:^PRC(411.2,", "411.3:^PRC(411.3,", "411.4:^PRC(411.4,", "411.5:^PRC(411.5,");
  public static final List<String> MAPPED_RPCS = List.of("PRCHL LIST", "PRCHL LIST X", "PRCHL ITEM DET");
  public static final String PRIMARY_FILE_NUM = "420.18";
  public static final int DD_FILES_TYPED = 121;
  public static final int DD_FIELDS_TYPED = 1999;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("401", buildSchema_401());
    map.put("410", buildSchema_410());
    map.put("410.1", buildSchema_410_1());
    map.put("410.2", buildSchema_410_2());
    map.put("410.3", buildSchema_410_3());
    map.put("410.4", buildSchema_410_4());
    map.put("410.5", buildSchema_410_5());
    map.put("410.6", buildSchema_410_6());
    map.put("410.7", buildSchema_410_7());
    map.put("410.8", buildSchema_410_8());
    map.put("410.9", buildSchema_410_9());
    map.put("411", buildSchema_411());
    map.put("411.2", buildSchema_411_2());
    map.put("411.3", buildSchema_411_3());
    map.put("411.4", buildSchema_411_4());
    map.put("411.5", buildSchema_411_5());
    map.put("414.02", buildSchema_414_02());
    map.put("414.03", buildSchema_414_03());
    map.put("414.04", buildSchema_414_04());
    map.put("414.06", buildSchema_414_06());
    map.put("414.07", buildSchema_414_07());
    map.put("417", buildSchema_417());
    map.put("417.1", buildSchema_417_1());
    map.put("420", buildSchema_420());
    map.put("420.1", buildSchema_420_1());
    map.put("420.13", buildSchema_420_13());
    map.put("420.131", buildSchema_420_131());
    map.put("420.132", buildSchema_420_132());
    map.put("420.133", buildSchema_420_133());
    map.put("420.134", buildSchema_420_134());
    map.put("420.135", buildSchema_420_135());
    map.put("420.136", buildSchema_420_136());
    map.put("420.137", buildSchema_420_137());
    map.put("420.138", buildSchema_420_138());
    map.put("420.14", buildSchema_420_14());
    map.put("420.141", buildSchema_420_141());
    map.put("420.15", buildSchema_420_15());
    map.put("420.16", buildSchema_420_16());
    map.put("420.17", buildSchema_420_17());
    map.put("420.18", buildSchema_420_18());
    map.put("420.19", buildSchema_420_19());
    map.put("420.1999", buildSchema_420_1999());
    map.put("420.2", buildSchema_420_2());
    map.put("420.3", buildSchema_420_3());
    map.put("420.4", buildSchema_420_4());
    map.put("420.5", buildSchema_420_5());
    map.put("420.51", buildSchema_420_51());
    map.put("420.52", buildSchema_420_52());
    map.put("420.53", buildSchema_420_53());
    map.put("420.54", buildSchema_420_54());
    map.put("420.55", buildSchema_420_55());
    map.put("420.6", buildSchema_420_6());
    map.put("420.7", buildSchema_420_7());
    map.put("420.8", buildSchema_420_8());
    map.put("420.9", buildSchema_420_9());
    map.put("420.92", buildSchema_420_92());
    map.put("420.96", buildSchema_420_96());
    map.put("420.97", buildSchema_420_97());
    map.put("420.98", buildSchema_420_98());
    map.put("420.99", buildSchema_420_99());
    map.put("420.9999", buildSchema_420_9999());
    map.put("421", buildSchema_421());
    map.put("421.1", buildSchema_421_1());
    map.put("421.2", buildSchema_421_2());
    map.put("421.3", buildSchema_421_3());
    map.put("421.4", buildSchema_421_4());
    map.put("421.5", buildSchema_421_5());
    map.put("421.6", buildSchema_421_6());
    map.put("421.7", buildSchema_421_7());
    map.put("421.8", buildSchema_421_8());
    map.put("421.9", buildSchema_421_9());
    map.put("422", buildSchema_422());
    map.put("422.2", buildSchema_422_2());
    map.put("423", buildSchema_423());
    map.put("423.4", buildSchema_423_4());
    map.put("423.5", buildSchema_423_5());
    map.put("423.6", buildSchema_423_6());
    map.put("423.9", buildSchema_423_9());
    map.put("424", buildSchema_424());
    map.put("424.1", buildSchema_424_1());
    map.put("440", buildSchema_440());
    map.put("440.2", buildSchema_440_2());
    map.put("440.3", buildSchema_440_3());
    map.put("440.4", buildSchema_440_4());
    map.put("440.45", buildSchema_440_45());
    map.put("440.5", buildSchema_440_5());
    map.put("440.6", buildSchema_440_6());
    map.put("440.7", buildSchema_440_7());
    map.put("440.8", buildSchema_440_8());
    map.put("441", buildSchema_441());
    map.put("441.2", buildSchema_441_2());
    map.put("441.3", buildSchema_441_3());
    map.put("441.4", buildSchema_441_4());
    map.put("441.6", buildSchema_441_6());
    map.put("441.7", buildSchema_441_7());
    map.put("442", buildSchema_442());
    map.put("442.2", buildSchema_442_2());
    map.put("442.3", buildSchema_442_3());
    map.put("442.4", buildSchema_442_4());
    map.put("442.5", buildSchema_442_5());
    map.put("442.6", buildSchema_442_6());
    map.put("442.7", buildSchema_442_7());
    map.put("442.8", buildSchema_442_8());
    map.put("442.9", buildSchema_442_9());
    map.put("443", buildSchema_443());
    map.put("443.1", buildSchema_443_1());
    map.put("443.2", buildSchema_443_2());
    map.put("443.3", buildSchema_443_3());
    map.put("443.4", buildSchema_443_4());
    map.put("443.5", buildSchema_443_5());
    map.put("443.6", buildSchema_443_6());
    map.put("443.75", buildSchema_443_75());
    map.put("443.76", buildSchema_443_76());
    map.put("443.8", buildSchema_443_8());
    map.put("443.9", buildSchema_443_9());
    map.put("444", buildSchema_444());
    map.put("444.1", buildSchema_444_1());
    map.put("444.2", buildSchema_444_2());
    map.put("444.21", buildSchema_444_21());
    map.put("444.3", buildSchema_444_3());
    map.put("444.4", buildSchema_444_4());
    return Map.copyOf(map);
  }

  private static void addFields_401_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SS#", "ss", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PP#", "pp", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "YEAR", "year", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "STATION #", "station", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ADJ. INDICATOR", "adjIndicator", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DUTY STATION", "dutyStation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "COST CTR", "costCtr", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SUB ACCT", "subAcct", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "T&L UNIT", "tLUnit", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "FUND CONTROL", "fundControl", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PAY PLAN", "payPlan", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "GRADE", "grade", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "STEP", "step", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "SAL. DATE", "salDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "RETIRE. FICA", "retireFica", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "PAY BASIS", "payBasis", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "DUTY BASIS", "dutyBasis", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "TYPE OF APPT.", "typeOfAppt", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "LEAVE GROUP", "leaveGroup", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "H.I. CODE", "hICode", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "NORMAL HRS", "normalHrs", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "NORMAL HOUR TRANSFORM", "normalHourTransform", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "TRAINEE HRS (1)", "traineeHrs1", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "UNSCHED. HRS", "unschedHrs", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "OT HRS", "otHrs", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "SCHED. OT HRS", "schedOtHrs", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "N/D HRS", "nDHrs", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "HOL. HRS", "holHrs", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "SAT/SUN HRS", "satSunHrs", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "ON-CALL HRS", "onCallHrs", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "BASE PAY", "basePay", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "OT PAY", "otPay", "NUMBER", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "N/D PAY", "nDPay", "NUMBER", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320", "HOL. PAY", "holPay", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("330", "SAT. PAY", "satPay", "NUMBER", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("340", "SUN. PAY", "sunPay", "NUMBER", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("350", "STANDBY PAY", "standbyPay", "NUMBER", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "ON-CALL PAY", "onCallPay", "NUMBER", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("369", "TOTAL COMPENSATION", "totalCompensation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("370", "MD/DD SP. PAY", "mdDdSpPay", "NUMBER", "0", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("380", "LIVING ALLOW.", "livingAllow", "NUMBER", "0", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("390", "UNIFORM ALLOW.", "uniformAllow", "NUMBER", "0", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "AWARDS", "awards", "NUMBER", "0", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "MOVING EXPENSES", "movingExpenses", "NUMBER", "0", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "LUMP SUM", "lumpSum", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("430", "SEVERANCE PAY", "severancePay", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("431", "VARIABLE COSTS", "variableCosts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439", "TOTAL BENEFITS", "totalBenefits", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("440", "GROSS PAY", "grossPay", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "GROSS PAY & BENEFITS", "grossPayBenefits", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("450", "ANNUAL SALARY", "annualSalary", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460", "MEDICARE TAX", "medicareTax", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("470", "NP TIME", "npTime", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("480", "C/T USED", "cTUsed", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("490", "C/T EARNED", "cTEarned", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "A/L USED", "aLUsed", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "A/L USED TRANSFORM", "aLUsedTransform", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "S/L USED", "sLUsed", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "S/L USED TRANSFORM", "sLUsedTransform", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "LWOP HRS", "lwopHrs", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("530", "LWOP HRS/SAL STEP", "lwopHrsSalStep", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("540", "VA L/I COST", "vaLICost", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("550", "VA H/B COST", "vaHBCost", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("560", "VA RETIRE COST", "vaRetireCost", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("570", "VA FICA", "vaFica", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("580", "MIL. HRS USED", "milHrsUsed", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("590", "MIL. LEAVE HRS BAL.", "milLeaveHrsBal", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "CHECK MAIL CODE", "checkMailCode", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("610", "FTE ADJ. FACTOR", "fteAdjFactor", "NUMBER", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("620", "SAL/HRS LIMIT CODE", "salHrsLimitCode", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("630", "SAL. LIMIT HRS/DOLLARS", "salLimitHrsDollars", "NUMBER", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("640", "SAL LIMIT HRS/$ ACCUM", "salLimitHrsAccum", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("650", "SAL. LIMIT ANNIV. DATE", "salLimitAnnivDate", "DATE_FM", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("660", "ANNUITY REDUCT. AMT.", "annuityReductAmt", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("670", "SES AWARDS", "sesAwards", "NUMBER", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("671", "MOD CC", "modCc", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("672", "CC", "cc", "NUMBER", "1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "THRIFT SAVING PLAN", "thriftSavingPlan", "NUMBER", "1", "29", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_401() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(79);
    addFields_401_0(list);
    return new FileManDD.FileSchema("401", "PAID EXTRACT", "^PRCM(401,", List.copyOf(list));
  }

  private static void addFields_410_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "STATION NUMBER", "stationNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "2", "", List.of("C:CEILING", "O:OBLIGATION", "A:ADJUSTMENT", "CA:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec("2", "TEMPORARY TRANS. NUMBER", "temporaryTransNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FORM TYPE", "formType", "POINTER", "0", "4", "410.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.1", "INTERVAL ISSUE?", "intervalIssue", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3.2", "MONTH OF 1358", "monthOf1358", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INVENTORY DISTRIBUTION POINT", "inventoryDistributionPoint", "POINTER", "0", "6", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE OF REQUEST", "dateOfRequest", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SERVICE START DATE", "serviceStartDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "REQUESTING SERVICE", "requestingService", "POINTER", "3", "5", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "SERVICE END DATE", "serviceEndDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE REQUIRED", "dateRequired", "DATE_FM", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.5", "PRIORITY OF REQUEST", "priorityOfRequest", "SET_OF_CODES", "1", "3", "", List.of("EM:EMERGENCY", "SP:SPECIAL", "ST:STANDARD"), false));
    list.add(new FileManDD.FieldSpec("8", "CLASSIFICATION OF REQUEST", "classificationOfRequest", "POINTER", "1", "5", "410.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SPECIAL REMARKS", "specialRemarks", "WORD_PROCESSING", "RM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEM", "item", "MULTIPLE", "IT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VENDOR", "vendor", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11.1", "VENDOR ADDRESS1", "vendorAddress1", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "VENDOR ADDRESS2", "vendorAddress2", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.3", "VENDOR ADDRESS3", "vendorAddress3", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.4", "VENDOR ADDRESS4", "vendorAddress4", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "VENDOR CITY", "vendorCity", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "VENDOR STATE", "vendorState", "POINTER", "2", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.7", "VENDOR ZIP CODE", "vendorZipCode", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.8", "VENDOR CONTACT", "vendorContact", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.9", "VENDOR PHONE NO.", "vendorPhoneNo", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "VENDOR(POINTER)", "vendorPointer", "POINTER", "3", "4", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VENDOR CONTRACT NUMBER", "vendorContractNumber", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CONTROL POINT", "controlPoint", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15.5", "COST CENTER", "costCenter", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "SUB-CONTROL POINT", "subControlPoint", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "BOC1", "boc1", "STRING", "3", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.5", "BOC1 $ AMOUNT", "boc1Amount", "NUMBER", "3", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "BOC2", "boc2", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "BOC2 $ AMOUNT", "boc2Amount", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "AUTHORITY", "authority", "POINTER", "11", "4", "410.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "SUB AUTHORITY", "subAuthority", "POINTER", "11", "5", "410.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COMMITTED (ESTIMATED) COST", "committedEstimatedCost", "NUMBER", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "DATE COMMITTED", "dateCommitted", "DATE_FM", "4", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "OBLIGATED (ACTUAL) COST", "obligatedActualCost", "NUMBER", "4", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "DATE OBLIGATED", "dateObligated", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PURCHASE ORDER/OBLIGATION NO", "purchaseOrderObligationNo", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ADJUSTMENT $ AMOUNT", "adjustmentAmount", "NUMBER", "4", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25.5", "ADJUST CP BALANCE ONLY", "adjustCpBalanceOnly", "SET_OF_CODES", "4", "14", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("26", "DATE OBL ADJUSTED", "dateOblAdjusted", "DATE_FM", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "TRANSACTION $ AMOUNT", "transactionAmount", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ACCOUNTING DATA", "accountingData", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.1", "FCP/PRJ", "fcpPrj", "STRING", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.5", "BBFY", "bbfy", "DATE_FM", "3", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "OBLIGATED BY", "obligatedBy", "POINTER", "4", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.5", "OBLIGATION VALIDATION CODE", "obligationValidationCode", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.6", "OBLIGATION VALIDATION VERSION", "obligationValidationVersion", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.7", "OBLIGATION SIGNATURE BLOCK", "obligationSignatureBlock", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.8", "OBLIGATION VAL CODE DATE/TIME", "obligationValCodeDateTime", "DATE_FM", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FMS $ AMOUNT", "fmsAmount", "NUMBER", "5", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("31", "FMS DATE", "fmsDate", "DATE_FM", "5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("32", "FMS TRANSACTION TYPE", "fmsTransactionType", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "CALM TRANS COMPUTED CODE", "calmTransComputedCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "END DATE FOR 1358", "endDateFor1358", "DATE_FM", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AUTO ACCRUE", "autoAccrue", "SET_OF_CODES", "5", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "CEILING $ AMOUNT", "ceilingAmount", "NUMBER", "6", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("36", "DATE ALLOCATED", "dateAllocated", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "FUND CONTROL POINT DIST. NO", "fundControlPointDistNo", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "TEMP CP REF#", "tempCpRef", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ACCOUNTABLE OFFICER", "accountableOfficer", "POINTER", "7", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REQUESTOR", "requestor", "POINTER", "7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "REQUESTOR'S TITLE", "requestorSTitle", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "APPROVING OFFICIAL", "approvingOfficial", "POINTER", "7", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "APPR. OFFICIAL'S TITLE", "apprOfficialSTitle", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DATE SIGNED (APPROVED)", "dateSignedApproved", "DATE_FM", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.5", "VALIDATION CODE", "validationCode", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.55", "VALIDATION VERSION", "validationVersion", "NUMBER", "7.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.57", "ESIG CODE", "esigCode", "STRING", "7.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.6", "ES CODE DATE/TIME", "esCodeDateTime", "DATE_FM", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.7", "GPF APPROVING FISCAL OFFICER", "gpfApprovingFiscalOfficer", "POINTER", "7", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.8", "GPF VALIDATION CODE", "gpfValidationCode", "STRING", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.85", "GPF VALIDATION VERSION", "gpfValidationVersion", "NUMBER", "7.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.87", "GPF ESIG CODE", "gpfEsigCode", "STRING", "7.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.9", "GPF ES CODE DATE/TIME", "gpfEsCodeDateTime", "DATE_FM", "7", "10", "", List.of(), false));
  }

  private static void addFields_410_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("45", "JUSTIFICATION", "justification", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DELIVER TO/LOCATION", "deliverToLocation", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "EST. DELIVERY DATE", "estDeliveryDate", "DATE_FM", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "DATE RECEIVED", "dateReceived", "DATE_FM", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48.1", "EST. SHIPPING AND/OR HANDLING", "estShippingAndOrHandling", "NUMBER", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SORT GROUP", "sortGroup", "POINTER", "11", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LINE ITEM COUNT", "lineItemCount", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PARENT TRANSACTION NUMBER", "parentTransactionNumber", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "STATION NO - P.O. NO", "stationNoPONo", "POINTER", "10", "3", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ORIGINATOR OF TEMP # REQ.", "originatorOfTempReq", "POINTER", "11", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "STATUS", "status", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "READY FOR APPROVAL/SIGNATURE?", "readyForApprovalSignature", "SET_OF_CODES", "11", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("56", "REQUEST STATUS", "requestStatus", "POINTER", "10", "4", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "LOG VOUCHER NUMBER (SUPPLY)", "logVoucherNumberSupply", "STRING", "100", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("58", "LOG DIETETIC PERIOD", "logDieteticPeriod", "SET_OF_CODES", "100", "2", "", List.of("1:FIRST REPORT (1ST-15TH)", "2:SECOND REPORT (16TH-31ST)", "N:NO REPORT"), true));
    list.add(new FileManDD.FieldSpec("59", "FISCAL PROCESSING MONTH", "fiscalProcessingMonth", "SET_OF_CODES", "100", "3", "", List.of("1:JANUARY", "2:FEBRUARY", "3:MARCH", "4:APRIL", "5:MAY", "6:JUNE", "7:JULY", "8:AUGUST", "9:SEPTEMBER", "0:OCTOBER", "J:NOVEMBER", "K:DECEMBER"), true));
    list.add(new FileManDD.FieldSpec("60", "COMMENTS", "comments", "WORD_PROCESSING", "CO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "REASON FOR RETURN", "reasonForReturn", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "LOG CODE SHEETS SENT BY", "logCodeSheetsSentBy", "POINTER", "100", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "LOG CODE SHEETS VALID. CODE", "logCodeSheetsValidCode", "STRING", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.5", "LOG CS VALIDATION VERSION", "logCsValidationVersion", "NUMBER", "100", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.7", "LOG CS ESIG CODE", "logCsEsigCode", "STRING", "100", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DATE SIGNED", "dateSigned", "DATE_FM", "100", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "LOG VOUCHER NUMBER (FISCAL)", "logVoucherNumberFiscal", "STRING", "100", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("66", "LOG DEPARTMENT", "logDepartment", "STRING", "100", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CONVERTED 1358", "converted1358", "SET_OF_CODES", "0", "9", "", List.of("1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("68", "ORIGINATOR OF REQUEST", "originatorOfRequest", "POINTER", "14", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "AO SIGNATURE DATE", "aoSignatureDate", "DATE_FM", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "ECMS ACTIONUID", "ecmsActionuid", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "CANCELLED BY", "cancelledBy", "POINTER", "1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "CANCEL DATE/TIME", "cancelDateTime", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445.01", "REFERENCE VOUCHER NUMBER", "referenceVoucherNumber", "STRING", "445", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445.02", "LAST FMSLINE USED", "lastFmslineUsed", "NUMBER", "445", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("446", "TOTAL DOLLARS POSTED", "totalDollarsPosted", "NUMBER", "445", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("447", "COUPLER", "coupler", "POINTER", "445", "4", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("448", "SUBSTATION", "substation", "POINTER", "0", "10", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("449", "RUNNING BALANCE QUARTER DATE", "runningBalanceQuarterDate", "DATE_FM", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("450", "RUNNING BALANCE STATUS", "runningBalanceStatus", "SET_OF_CODES", "0", "12", "", List.of("E:ENTERED", "A:APPROVED", "O:OBLIGATED", "C:CANCELED"), true));
    list.add(new FileManDD.FieldSpec("451", "PURCHASE CARD RECORD", "purchaseCardRecord", "POINTER", "1", "2", "440.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("455", "ISSUE BOOK BATCH ID", "issueBookBatchId", "STRING", "445", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(120);
    addFields_410_0(list);
    addFields_410_1(list);
    return new FileManDD.FileSchema("410", "CONTROL POINT ACTIVITY", "^PRCS(410,", List.copyOf(list));
  }

  private static void addFields_410_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STA-FY-FCP, STA-PAT# OR STA-FY-QTR-FCP-CC", "staFyFcpStaPatOrStaFyQtrFcpCc", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COUNTER", "counter", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LAST DATE ACCESSED", "lastDateAccessed", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FB", "fb", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_410_1_0(list);
    return new FileManDD.FileSchema("410.1", "TRANSACTION NUMBER", "^PRCS(410.1,", List.copyOf(list));
  }

  private static void addFields_410_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONTROL POINT NUMBER", "controlPointNumber", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_410_2_0(list);
    return new FileManDD.FileSchema("410.2", "CLASSIFICATION OF REQUEST", "^PRCS(410.2,", List.copyOf(list));
  }

  private static void addFields_410_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOTAL COST", "totalCost", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INVENTORY/DISTRIBUTION POINT", "inventoryDistributionPoint", "POINTER", "0", "3", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REQUEST BEING CREATED", "requestBeingCreated", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "REPETITIVE ITEM LIST TYPE", "repetitiveItemListType", "SET_OF_CODES", "0", "6", "", List.of("A:NARCOTIC", "L:CONTROLLED SUBSTANCE", "D:OTHER DRUGS"), false));
    list.add(new FileManDD.FieldSpec("7", "NEW SSO", "newSso", "POINTER", "2", "1", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DATE/TIME IN DM", "dateTimeInDm", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_410_3_0(list);
    return new FileManDD.FileSchema("410.3", "REPETITIVE ITEM LIST", "^PRCS(410.3,", List.copyOf(list));
  }

  private static void addFields_410_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONTROL POINT NUMBER", "controlPointNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMMITTED BALANCES", "committedBalances", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_410_4_0(list);
    return new FileManDD.FileSchema("410.4", "SUB-CONTROL POINT", "^PRCS(410.4,", List.copyOf(list));
  }

  private static void addFields_410_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_410_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_410_5_0(list);
    return new FileManDD.FileSchema("410.5", "CPA FORM TYPE", "^PRCS(410.5,", List.copyOf(list));
  }

  private static void addFields_410_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE", "reference", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCATION", "location", "POINTER", "0", "3", "410.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QTY TO BE DELIVERED", "qtyToBeDelivered", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SUB-CONTROL POINT", "subControlPoint", "POINTER", "0", "5", "410.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QTY RECEIVED", "qtyReceived", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_410_6_0(list);
    return new FileManDD.FileSchema("410.6", "DELIVERY SCHEDULE", "^PRCS(410.6,", List.copyOf(list));
  }

  private static void addFields_410_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONTROL POINT NUMBER", "controlPointNumber", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_410_7_0(list);
    return new FileManDD.FileSchema("410.7", "SORT GROUP", "^PRCS(410.7,", List.copyOf(list));
  }

  private static void addFields_410_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_410_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_410_8_0(list);
    return new FileManDD.FileSchema("410.8", "DELIVERY POINT", "^PRCS(410.8,", List.copyOf(list));
  }

  private static void addFields_410_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTHORITY CODE", "authorityCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTHORITY DESCRIPTION", "authorityDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRIMARY AUTHORITY", "primaryAuthority", "POINTER", "0", "3", "410.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE INACTIVE", "dateInactive", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VENDOR MANDATORY", "vendorMandatory", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "CONTRACT MANDATORY", "contractMandatory", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "FMS CODE", "fmsCode", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_410_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_410_9_0(list);
    return new FileManDD.FileSchema("410.9", "AUTHORITY OF REQUEST", "^PRCS(410.9,", List.copyOf(list));
  }

  private static void addFields_411_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION/SUBSTATION CODE", "stationSubstationCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "INSTITUTION NAME", "institutionName", "POINTER", "0", "10", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "FACILITY TYPE", "facilityType", "POINTER", "0", "7", "411.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RECEIVING LOCATION", "receivingLocation", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAIL INVOICE LOCATION", "mailInvoiceLocation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRINTER USE", "printerUse", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "HOSPITAL STREET ADDR.1", "hospitalStreetAddr1", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "HOSPITAL STREET ADDR.2", "hospitalStreetAddr2", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HOSPITAL CITY", "hospitalCity", "STRING", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "HOSPITAL STATE", "hospitalState", "POINTER", "3", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "HOSPITAL ZIP", "hospitalZip", "STRING", "3", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19.2", "HOSPITAL PHONE", "hospitalPhone", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SUPPLY P.O. FORM TYPE", "supplyPOFormType", "SET_OF_CODES", "0", "11", "", List.of("1:PRE-PRINTED", "2:FREE FORM"), true));
    list.add(new FileManDD.FieldSpec("21", "PRIMARY STATION", "primaryStation", "SET_OF_CODES", "0", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("22", "FISCAL ACCOUNTING AUTOMATED", "fiscalAccountingAutomated", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "FMS PAYMENTS BY STATION", "fmsPaymentsByStation", "SET_OF_CODES", "0", "5", "", List.of("A:ALL PAYMENTS", "C:CERTIFIED PAYMENTS ONLY", "N:NO PAYMENTS"), false));
    list.add(new FileManDD.FieldSpec("24", "SUPPLY RECEIVING LOCATION", "supplyReceivingLocation", "SET_OF_CODES", "0", "12", "", List.of("W:WAREHOUSE", "P:PPM", "N:NO AUTOMATED RECEIVING"), false));
    list.add(new FileManDD.FieldSpec("25", "RECEIVING REPORT TRANS METHOD", "receivingReportTransMethod", "SET_OF_CODES", "0", "6", "", List.of("0:US POSTAL SERVICE", "1:ELECTRONIC - IMMEDIATE RELEASE", "2:ELECTRONIC - BATCH RELEASE"), false));
    list.add(new FileManDD.FieldSpec("26", "CODE SHEET RETENTION PERIOD", "codeSheetRetentionPeriod", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DATE/TIME STAMP IN FISCAL", "dateTimeStampInFiscal", "SET_OF_CODES", "0", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "SUPPLY ENTER BOC", "supplyEnterBoc", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "STATUS OF FUNDS TRACKING", "statusOfFundsTracking", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "INTERMEDIATE PRODUCT CODE?", "intermediateProductCode", "SET_OF_CODES", "0", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "PRINT FMS VENDOR ID", "printFmsVendorId", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "ADDRESS CODE (GSA)", "addressCodeGsa", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PRINT REC RPT IN FISCAL", "printRecRptInFiscal", "SET_OF_CODES", "0", "8", "", List.of("Y:ASK TO PRINT RECEIVING REPORT IN FISCAL", "N:NOT ASK TO PRINT RECEIVING REPORT IN FISCAL"), false));
    list.add(new FileManDD.FieldSpec("34", "DISPLAY UNOBLIGATED BALANCE?", "displayUnobligatedBalance", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "RECEIPT BEFORE OBLIGATION OK?", "receiptBeforeObligationOk", "SET_OF_CODES", "0", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "ACTIVITY ADDRESS CODE (DLA)", "activityAddressCodeDla", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "CAN FISCAL ADD VENDORS?", "canFiscalAddVendors", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ISSUE BOOK SORT DEFAULT", "issueBookSortDefault", "SET_OF_CODES", "0", "21", "", List.of("A:ALPHA", "N:NSN"), false));
    list.add(new FileManDD.FieldSpec("39", "SCREEN FOR FISCAL USER", "screenForFiscalUser", "SET_OF_CODES", "0", "22", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("40", "AUTHORIZED FISCAL USER", "authorizedFiscalUser", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ISMS/LOG SWITCH", "ismsLogSwitch", "SET_OF_CODES", "0", "23", "", List.of("1:LOG ONLY", "2:ISMS ONLY"), false));
    list.add(new FileManDD.FieldSpec("42", "ISMS MAILGROUP", "ismsMailgroup", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "ISMS TRANSACTION TIMEOUT", "ismsTransactionTimeout", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "VALIDATION VERSION", "validationVersion", "NUMBER", "7", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("45", "IFCAP TERMINATED USER", "ifcapTerminatedUser", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "APPLICATION COORDINATOR", "applicationCoordinator", "POINTER", "9", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("47", "FMS SECURITY CODE", "fmsSecurityCode", "POINTER", "9", "2", "420.138", List.of(), true));
    list.add(new FileManDD.FieldSpec("48", "DAYS TO TRACK INVOICES", "daysToTrackInvoices", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "CARRY FORWARD 4TH QTR REQUESTS", "carryForward4thQtrRequests", "SET_OF_CODES", "0", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "FMS-ET VENDOR CODE", "fmsEtVendorCode", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "FMS-ET ALTERNATE ADDRESS IND.", "fmsEtAlternateAddressInd", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RANGE OF % FOR RECONCILING AMT", "rangeOfForReconcilingAmt", "NUMBER", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "FMS-ET RECORD COUNTER", "fmsEtRecordCounter", "NUMBER", "60", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PROMPT WHEN PRINTING?", "promptWhenPrinting", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "PARENT STATION", "parentStation", "POINTER", "50", "1", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "FACILITY NAME", "facilityName", "STRING", "50", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "FISCAL REVIEW OF VRQ", "fiscalReviewOfVrq", "SET_OF_CODES", "9", "3", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("105", "PRODUCTION/TRAINING", "productionTraining", "SET_OF_CODES", "9", "4", "", List.of("T:TRAINING", "P:PRODUCTION"), false));
    list.add(new FileManDD.FieldSpec("106", "FCP MONITOR STATUS", "fcpMonitorStatus", "SET_OF_CODES", "60", "2", "", List.of("0:NOT USED", "1:ENABLED", "2:NOT ENABLED"), false));
    list.add(new FileManDD.FieldSpec("107", "FCP MONITOR RUNNING?", "fcpMonitorRunning", "SET_OF_CODES", "60", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_411() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_411_0(list);
    return new FileManDD.FileSchema("411", "ADMIN. ACTIVITY SITE PARAMETER", "^PRC(411,", List.copyOf(list));
  }

  private static void addFields_411_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATED TYPE CODE", "abbreviatedTypeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LONG FACILITY NAME", "longFacilityName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_411_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_411_2_0(list);
    return new FileManDD.FileSchema("411.2", "FACILITY TYPE (TEMPORARY)", "^PRC(411.2,", List.copyOf(list));
  }

  private static void addFields_411_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISCREPANCY ID", "discrepancyId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE & TIME OF ERROR", "dateTimeOfError", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RECORD NUMBER (423.6)", "recordNumber4236", "POINTER", "0", "4", "423.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LINE NUMBER (423.6)", "lineNumber4236", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FMS FIELD", "fmsField", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ERROR", "error", "POINTER", "0", "7", "411.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ENTRY POINT OF PROGRAM", "entryPointOfProgram", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CONVERSION PROGRAM NAME", "conversionProgramName", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FMS CONVERSION TRANSACTION", "fmsConversionTransaction", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "442 RECORD", "f10_442Record", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RECORD COUNT", "recordCount", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RECORD NUMBER (442)", "recordNumber442", "POINTER", "0", "13", "442", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_411_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_411_3_0(list);
    return new FileManDD.FileSchema("411.3", "IFCAP CONVERSION DISCREPANCY", "^PRC(411.3,", List.copyOf(list));
  }

  private static void addFields_411_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE", "errorCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ERROR MESSAGE", "errorMessage", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TITLE", "title", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_411_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_411_4_0(list);
    return new FileManDD.FileSchema("411.4", "IFCAP CONVERSION ERROR", "^PRC(411.4,", List.copyOf(list));
  }

  private static void addFields_411_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DAYS TO RETAIN", "daysToRetain", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EDI PURGE QUEUED", "ediPurgeQueued", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_411_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_411_5_0(list);
    return new FileManDD.FileSchema("411.5", "IFCAP PARAMETERS", "^PRC(411.5,", List.copyOf(list));
  }

  private static void addFields_414_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DM DOC ID", "dmDocId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "POINTER", "0", "2", "441", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VENDOR", "vendor", "POINTER", "0", "3", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTERED BY", "enteredBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RIL#", "ril", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE/TIME CREATED IN IFCAP", "dateTimeCreatedInIfcap", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CREATED IN DYNAMED", "dateTimeCreatedInDynamed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "2237#", "f7_2237", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DATE/TIME REMOVED FROM IFCAP", "dateTimeRemovedFromIfcap", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "WHO DELETED", "whoDeleted", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PC ORDER#", "pcOrder", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RECEIVING", "receiving", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE NEEDED BY", "dateNeededBy", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ENTERED BY NAME", "enteredByName", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_414_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_414_02_0(list);
    return new FileManDD.FileSchema("414.02", "DYNAMED IFCAP INTERFACE AUDIT", "^PRCV(414.02,", List.copyOf(list));
  }

  private static void addFields_414_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION", "station", "POINTER", "0", "1", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "SUBSCRIPTION", "subscription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUBSCRIPTION TYPE", "subscriptionType", "SET_OF_CODES", "0", "3", "", List.of("1:FCP Running Balance"), false));
    list.add(new FileManDD.FieldSpec("1", "CREATED", "created", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE", "active", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "SUBSCRIPTION MID", "subscriptionMid", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ATTRIBUTE SET", "attributeSet", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_414_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_414_03_0(list);
    return new FileManDD.FileSchema("414.03", "COTS INVENTORY SUBSCRIPTION CONTROL", "^PRCV(414.03,", List.copyOf(list));
  }

  private static void addFields_414_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHECKSUM NAME", "checksumName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECORD NUMBER", "recordNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_414_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_414_04_0(list);
    return new FileManDD.FileSchema("414.04", "RECORD CHECKSUM", "^PRCV(414.04,", List.copyOf(list));
  }

  private static void addFields_414_06_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IFCAP REFERENCE NUMBER", "ifcapReferenceNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXTERNAL REFERENCE NUMBER", "externalReferenceNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSACTION STATUS", "transactionStatus", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REQUEST RECORD", "requestRecord", "POINTER", "0", "3", "410", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "EVENT", "event", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_414_06() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_414_06_0(list);
    return new FileManDD.FileSchema("414.06", "IFCAP/ECMS TRANSACTION", "^PRCV(414.06,", List.copyOf(list));
  }

  private static void addFields_414_07_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_414_07() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_414_07_0(list);
    return new FileManDD.FileSchema("414.07", "IFCAP/ECMS EVENT TYPE", "^PRCV(414.07,", List.copyOf(list));
  }

  private static void addFields_417_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FMS REFERENCE", "fmsReference", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BEGINNING BUDGET FY", "beginningBudgetFy", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ENDING BUDGET FY", "endingBudgetFy", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FISCAL YEAR", "fiscalYear", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FISCAL QUARTER", "fiscalQuarter", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FUND", "fund", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ADMINISTRATION/STAFF OFFICE", "administrationStaffOffice", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATION", "station", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROGRAM", "program", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FCP/PROJECT", "fcpProject", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SUB COST CENTER", "subCostCenter", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REPORTING CATEGORY", "reportingCategory", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "JOB NUMBER", "jobNumber", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "BUDGET OBJECT CODE", "budgetObjectCode", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BUDGET OBJECT CLASS", "budgetObjectClass", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TRANSACTION CODE", "transactionCode", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LINE NUMBER", "lineNumber", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "AMOUNT", "amount", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STATION-FY-QUARTER-CP", "stationFyQuarterCp", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "CONVERTED RECORD", "convertedRecord", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "STATUS", "status", "SET_OF_CODES", "0", "23", "", List.of("P:POSTED", "D:DUPLICATE", "N:NONE"), false));
  }

  private static FileManDD.FileSchema buildSchema_417() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_417_0(list);
    return new FileManDD.FileSchema("417", "FMS TRANSACTIONS", "^PRCS(417,", List.copyOf(list));
  }

  private static void addFields_417_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FMS REFERENCE", "fmsReference", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BEGINNING BUDGET FISCAL YEAR", "beginningBudgetFiscalYear", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ENDING BUDGET FISCAL YEAR", "endingBudgetFiscalYear", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FISCAL YEAR", "fiscalYear", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FISCAL QUARTER", "fiscalQuarter", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FUND", "fund", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ADMINISTRATIVE STAFF/OFFICE", "administrativeStaffOffice", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATION", "station", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROGRAM", "program", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FCP/PROJECT", "fcpProject", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SUB COST CENTER", "subCostCenter", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REPORTING CATEGORY", "reportingCategory", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "JOB NUMBER", "jobNumber", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "BUDGET OBJECT CODE", "budgetObjectCode", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BUDGET OBJECT CLASS", "budgetObjectClass", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TRANSACTION CODE", "transactionCode", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LINE NUMBER", "lineNumber", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TRANSACTION AMOUNT", "transactionAmount", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STA-FY-QTR-CP", "staFyQtrCp", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FY DATE", "fyDate", "DATE_FM", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_417_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_417_1_0(list);
    return new FileManDD.FileSchema("417.1", "FMS EXCEPTIONS", "^PRCS(417.1,", List.copyOf(list));
  }

  private static void addFields_420_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NAME", "stationName", "POINTER", "0", "1", "411", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONTROL POINT NAME", "controlPointName", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FUND RELEASING OFFICIAL", "fundReleasingOfficial", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATION OVERCOMMIT SWITCH", "stationOvercommitSwitch", "SET_OF_CODES", "0", "2", "", List.of("0:OVERCOMMIT NOT ALLOWED FOR ALL FCP'S", "1:CURRENT QUARTER OVERCOMMIT ALLOWED", "2:FUTURE QUARTERS OVERCOMMIT ALLOWED", "3:CURRENT AND FUTURE QUARTERS OVERCOMMIT ALLOWED", "4:INDIVIDUAL CP SWITCH USED", "5:OVERCOMMIT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("3.1", "STATION ROLLOVER OF EOQ BAL.", "stationRolloverOfEoqBal", "SET_OF_CODES", "0", "8", "", List.of("2:ALL FCPs CAN SPEND PRIOR FUNDS", "3:INDIVIDUAL FCP ROLLOVER EOQ BALANCE IN EFFECT"), false));
    list.add(new FileManDD.FieldSpec("4", "SUPPLY FUND CAP", "supplyFundCap", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INVENTORY VALUE", "inventoryValue", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DUE-IN VALUE", "dueInValue", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL CAP AVAILABLE", "totalCapAvailable", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT ON DEMAND", "printOnDemand", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "STATION OPEN QUARTER DATE", "stationOpenQuarterDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EDI ORDER RELEASE", "ediOrderRelease", "SET_OF_CODES", "3", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "SITE ALL/DELIVERY ORDER SWITCH", "siteAllDeliveryOrderSwitch", "SET_OF_CODES", "3", "2", "", List.of("A:ALL ORDERS", "D:DELIVERY ORDERS ONLY"), false));
  }

  private static FileManDD.FileSchema buildSchema_420() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_420_0(list);
    return new FileManDD.FileSchema("420", "FUND CONTROL POINT", "^PRC(420,", List.copyOf(list));
  }

  private static void addFields_420_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "DEACTIVATED COST CENTER", "deactivatedCostCenter", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".6", "DEACTIVATED BY", "deactivatedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "DATE/TIME DEACTIVATED", "dateTimeDeactivated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "BOC", "boc", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_420_1_0(list);
    return new FileManDD.FileSchema("420.1", "COST CENTER", "^PRCD(420.1,", List.copyOf(list));
  }

  private static void addFields_420_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_13_0(list);
    return new FileManDD.FileSchema("420.13", "PRCD SD PROGRAM", "^PRCD(420.13,", List.copyOf(list));
  }

  private static void addFields_420_131_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_131() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_131_0(list);
    return new FileManDD.FileSchema("420.131", "PRCD SD FCP/PRJ", "^PRCD(420.131,", List.copyOf(list));
  }

  private static void addFields_420_132_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_132() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_132_0(list);
    return new FileManDD.FileSchema("420.132", "PRCD SD OBJECT CLASS", "^PRCD(420.132,", List.copyOf(list));
  }

  private static void addFields_420_133_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_133() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_133_0(list);
    return new FileManDD.FileSchema("420.133", "PRCD SD JOB", "^PRCD(420.133,", List.copyOf(list));
  }

  private static void addFields_420_134_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_134() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_134_0(list);
    return new FileManDD.FileSchema("420.134", "PRCD SD REPORTING CATEGORY", "^PRCD(420.134,", List.copyOf(list));
  }

  private static void addFields_420_135_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_135() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_135_0(list);
    return new FileManDD.FileSchema("420.135", "PRCD SD REVENUE SOURCE", "^PRCD(420.135,", List.copyOf(list));
  }

  private static void addFields_420_136_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_136() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_136_0(list);
    return new FileManDD.FileSchema("420.136", "PRCD SD SUB-REV SOURCE", "^PRCD(420.136,", List.copyOf(list));
  }

  private static void addFields_420_137_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_137() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_137_0(list);
    return new FileManDD.FileSchema("420.137", "PRCD SD SUB-OBJ", "^PRCD(420.137,", List.copyOf(list));
  }

  private static void addFields_420_138_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_138() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_138_0(list);
    return new FileManDD.FileSchema("420.138", "PRCD SD FMS SECURITY", "^PRCD(420.138,", List.copyOf(list));
  }

  private static void addFields_420_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FUND", "fund", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BUDGET FISCAL YEAR BEGIN", "budgetFiscalYearBegin", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "BUDGET FISCAL YEAR END", "budgetFiscalYearEnd", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "FUND PROGRAM TRANSFER ALLOWED", "fundProgramTransferAllowed", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("4.7", "GROSS/NET", "grossNet", "SET_OF_CODES", "0", "5", "", List.of("G:GROSS", "N:NET"), true));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "POINTER", "0", "6", "420.1999", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_420_14_0(list);
    return new FileManDD.FileSchema("420.14", "PRCD FUND", "^PRCD(420.14,", List.copyOf(list));
  }

  private static void addFields_420_141_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FUND CONTROL POINT NUMBER", "fundControlPointNumber", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_141() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_420_141_0(list);
    return new FileManDD.FileSchema("420.141", "PRCD FMS SUB-ALLOWANCE ACCOUNT", "^PRCD(420.141,", List.copyOf(list));
  }

  private static void addFields_420_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_15_0(list);
    return new FileManDD.FileSchema("420.15", "PRCD SD ADMINISTRATIVE OFFICE", "^PRCD(420.15,", List.copyOf(list));
  }

  private static void addFields_420_16_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_16() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_16_0(list);
    return new FileManDD.FileSchema("420.16", "PRCD SD DOCUMENT TYPE", "^PRCD(420.16,", List.copyOf(list));
  }

  private static void addFields_420_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_17_0(list);
    return new FileManDD.FileSchema("420.17", "PRCD SD DOCUMENT DATA ELEMENT", "^PRCD(420.17,", List.copyOf(list));
  }

  private static void addFields_420_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FUND", "fund", "POINTER", "0", "1", "420.14", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOCUMENT TYPE", "documentType", "POINTER", "0", "2", "420.16", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATA ELEMENT", "dataElement", "POINTER", "0", "3", "420.17", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATA REQUIRED", "dataRequired", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO", "O:OPTIONAL"), false));
  }

  private static FileManDD.FileSchema buildSchema_420_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_18_0(list);
    return new FileManDD.FileSchema("420.18", "PRCD REQUIRED FIELDS", "^PRCD(420.18,", List.copyOf(list));
  }

  private static void addFields_420_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FILE NAME/NUMBER", "fileNameNumber", "POINTER", "0", "4", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SITE EDIT ALLOWED", "siteEditAllowed", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("5", "FIX VALUE USED IN PROGRAMING", "fixValueUsedInPrograming", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_420_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_420_19_0(list);
    return new FileManDD.FileSchema("420.19", "PRCD STANDARD DICTIONARY", "^PRCD(420.19,", List.copyOf(list));
  }

  private static void addFields_420_1999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_1999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_1999_0(list);
    return new FileManDD.FileSchema("420.1999", "PRCD SD STATUS", "^PRCD(420.1999,", List.copyOf(list));
  }

  private static void addFields_420_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "DEACTIVATED BOC", "deactivatedBoc", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".6", "DEACTIVATED BY", "deactivatedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "DATE/TIME DEACTIVATED", "dateTimeDeactivated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_420_2_0(list);
    return new FileManDD.FileSchema("420.2", "BUDGET OBJECT CODE", "^PRCD(420.2,", List.copyOf(list));
  }

  private static void addFields_420_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FUND", "fund", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROGRAM.LIM.ANALYSIS ACCOUNT", "programLimAnalysisAccount", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPROPRIATION", "appropriation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FY PATTERN", "fyPattern", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "APPROP. PATTERN FOR A/R SVC", "appropPatternForARSvc", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ALD CODE", "aldCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FUND CODE", "fundCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REVOLVING FUND", "revolvingFund", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_420_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_420_3_0(list);
    return new FileManDD.FileSchema("420.3", "PRCD FUND/APPROPRIATION CODE", "^PRCD(420.3,", List.copyOf(list));
  }

  private static void addFields_420_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TRANS.STATUS CODE", "transStatusCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "EDIT TEMPLATE", "editTemplate", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "BATCH PROMPT", "batchPrompt", "POINTER", "0", "4", "423.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE CODE SHEET", "activeCodeSheet", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2", "GENERAL PURPOSE", "generalPurpose", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYSTEM IDENTIFIER", "systemIdentifier", "SET_OF_CODES", "0", "6", "", List.of("CLM:CLM", "LOG:LOG", "FEE:FEE", "FEN:FEN", "DLA:DLA", "CAP:CAPPS", "IRS:IRS", "ISM:ISMS", "PHA:PHA", "CLI:CALM", "PRC:PRC", "PHM:PHM"), true));
    list.add(new FileManDD.FieldSpec("4", "A/R CODE SHEET", "aRCodeSheet", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "CODE SHEET LENGTH", "codeSheetLength", "NUMBER", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_420_4_0(list);
    return new FileManDD.FileSchema("420.4", "CALM/LOG TRANSACTIONS CODE LIST", "^PRCD(420.4,", List.copyOf(list));
  }

  private static void addFields_420_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FULL NAME", "fullName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DLA UNIT OF ISSUE CODE", "dlaUnitOfIssueCode", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_420_5_0(list);
    return new FileManDD.FileSchema("420.5", "UNIT OF ISSUE", "^PRCD(420.5,", List.copyOf(list));
  }

  private static void addFields_420_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_51_0(list);
    return new FileManDD.FileSchema("420.51", "REASON NOT COMPETED", "^PRCD(420.51,", List.copyOf(list));
  }

  private static void addFields_420_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_52_0(list);
    return new FileManDD.FileSchema("420.52", "SOLICITATION PROCEDURE", "^PRCD(420.52,", List.copyOf(list));
  }

  private static void addFields_420_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_53_0(list);
    return new FileManDD.FileSchema("420.53", "EXTENT COMPETED", "^PRCD(420.53,", List.copyOf(list));
  }

  private static void addFields_420_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_54_0(list);
    return new FileManDD.FileSchema("420.54", "EVALUATED PREFERENCE", "^PRCD(420.54,", List.copyOf(list));
  }

  private static void addFields_420_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_420_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_55_0(list);
    return new FileManDD.FileSchema("420.55", "EPA DESIGNATED PRODUCT", "^PRCD(420.55,", List.copyOf(list));
  }

  private static void addFields_420_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE INDEX", "codeIndex", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EFFECTIVE DATE", "effectiveDate", "SET_OF_CODES", "0", "3", "", List.of("0:88", "1:89"), true));
    list.add(new FileManDD.FieldSpec("3", "SHORT DESC.", "shortDesc", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DISPLAY", "display", "SET_OF_CODES", "0", "5", "", List.of("N:DO NOT DISPLAY"), false));
    list.add(new FileManDD.FieldSpec("5", "APPLICABLE BUS. TYPE", "applicableBusType", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_420_6_0(list);
    return new FileManDD.FileSchema("420.6", "CODE INDEX", "^PRCD(420.6,", List.copyOf(list));
  }

  private static void addFields_420_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SORT ORDER", "sortOrder", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_7_0(list);
    return new FileManDD.FileSchema("420.7", "BUDGET DISTRIBUTION CODES", "^PRCF(420.7,", List.copyOf(list));
  }

  private static void addFields_420_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FISCAL EQUIV.", "fiscalEquiv", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AGENCY CODE", "agencyCode", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_420_8_0(list);
    return new FileManDD.FileSchema("420.8", "SOURCE CODE", "^PRCD(420.8,", List.copyOf(list));
  }

  private static void addFields_420_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "INTERMEDIATE PRODUCT NUMBER", "intermediateProductNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CDR COST CENTER", "cdrCostCenter", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_420_9_0(list);
    return new FileManDD.FileSchema("420.9", "INTERMEDIATE PRODUCT", "^PRCD(420.9,", List.copyOf(list));
  }

  private static void addFields_420_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIX VALUE", "fixValue", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COPY MESSAGE START TIME", "copyMessageStartTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "COPY MESSAGE END TIME", "copyMessageEndTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "CONVERSION START TIME", "conversionStartTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "CONVERSION END TIME", "conversionEndTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONTENTS", "contents", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEXTS", "texts", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SEQUENCE", "sequence", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_420_92_0(list);
    return new FileManDD.FileSchema("420.92", "PRCU IFCAP/FMS CONVERSION", "^PRCU(420.92,", List.copyOf(list));
  }

  private static void addFields_420_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "STATION NUMBER", "stationNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CALM/FMS UDO AMT", "calmFmsUdoAmt", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FMS FUND CONTROL POINT", "fmsFundControlPoint", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "FMS LINE NUMBER", "fmsLineNumber", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IFCAP DOCUMENT NUMBER", "ifcapDocumentNumber", "POINTER", "0", "4", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IFCAP UDO AMT", "ifcapUdoAmt", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("1:IFCAP OPEN/NO FMS RECORD", "2:IFCAP CLOSED/ FMS OPEN", "3:UDO'S OUT OF BALANCE", "0:VALID DOCUMENT", "4:NO IFCAP RECORD/ FMS OPEN"), false));
  }

  private static FileManDD.FileSchema buildSchema_420_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_420_96_0(list);
    return new FileManDD.FileSchema("420.96", "IFCAP/FMS OBLIGATION RECONCILIATION REPORT", "^PRCU(420.96,", List.copyOf(list));
  }

  private static void addFields_420_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FMS ACCOUNTING STRIP", "fmsAccountingStrip", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "IFCAP CONTROL POINT NUMBER", "ifcapControlPointNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FMS BALANCE", "fmsBalance", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_420_97_0(list);
    return new FileManDD.FileSchema("420.97", "IFCAP/FMS FCP RECONCILIATION MESSAGE", "^PRCU(420.97,", List.copyOf(list));
  }

  private static void addFields_420_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR TYPE", "errorType", "SET_OF_CODES", "0", "3", "", List.of("1:FMS FCP NOT IN IFCAP", "2:FMS FCP NOT IN SNAPSHOT FILE", "3:SNAPSHOT FCP NOT IN FMS", "4:FCP ALREADY ADJUSTED"), false));
    list.add(new FileManDD.FieldSpec("3", "FCP", "fcp", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_420_98_0(list);
    return new FileManDD.FileSchema("420.98", "IFCAP/FMS FCP RECONCILIATION REPORT", "^PRCU(420.98,", List.copyOf(list));
  }

  private static void addFields_420_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SNAPSHOT DATE", "snapshotDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNAPSHOT AMOUNT", "snapshotAmount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SNAPSHOT QTR", "snapshotQtr", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "1QTR AMT", "f3_1qtrAmt", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "2QTR AMT", "f4_2qtrAmt", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "3QTR AMT", "f5_3qtrAmt", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FMS BALANCE", "fmsBalance", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FMS VARIANCE", "fmsVariance", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FMS ADJUSTMENT APPLIED", "fmsAdjustmentApplied", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "CP TYPE", "cpType", "SET_OF_CODES", "0", "11", "", List.of("0:STANDARD", "1:GENERAL POST FUND", "2:SUPPLY FUND", "3:CASCA", "4:CANTEEN"), false));
  }

  private static FileManDD.FileSchema buildSchema_420_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_420_99_0(list);
    return new FileManDD.FileSchema("420.99", "IFCAP TEMP FCP SNAPSHOT", "^PRCU(420.99,", List.copyOf(list));
  }

  private static void addFields_420_9999_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "POINTER", "0", "3", "420.1999", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIX VALUE", "fixValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS EDIT USER", "statusEditUser", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS EDIT DATE/TIME", "statusEditDateTime", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_9999() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_420_9999_0(list);
    return new FileManDD.FileSchema("420.9999", "PRCD SD STANDARD FOR COPYING", "^PRCD(420.9999,", List.copyOf(list));
  }

  private static void addFields_421_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SIFY", "sify", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "ON CODE SHEET LIST", "onCodeSheetList", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".7", "ON PRINT LIST #1", "onPrintList1", "SET_OF_CODES", "0", "21", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".8", "ON PRINT LIST #2", "onPrintList2", "SET_OF_CODES", "2", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".9", "ON SEARCH LIST", "onSearchList", "SET_OF_CODES", "2", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "CONTROL POINT", "controlPoint", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "CONTROL POINT NUMBER", "controlPointNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "BBFY", "bbfy", "DATE_FM", "0", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.7", "TRANSFER/ROLLUP COUPLER", "transferRollupCoupler", "POINTER", "0", "22", "421", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BUDGET SORT CATEGORY", "budgetSortCategory", "POINTER", "0", "3", "420.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "BUDGET SORT ORDER", "budgetSortOrder", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TDA NUMBER", "tdaNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TDA DATE", "tdaDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "1ST QTR", "f7_1stQtr", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "1ST QTR CPA NUMBER", "f7_2_1stQtrCpaNumber", "POINTER", "4", "7", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "1Q CODE SHEET RELEASED?", "f7_5_1qCodeSheetReleased", "SET_OF_CODES", "4", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "2ND QTR", "f8_2ndQtr", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "2ND QTR CPA NUMBER", "f8_2_2ndQtrCpaNumber", "POINTER", "4", "8", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "2Q CODE SHEET RELEASED", "f8_5_2qCodeSheetReleased", "SET_OF_CODES", "4", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "3RD QTR", "f9_3rdQtr", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "3RD QTR CPA NUMBER", "f9_2_3rdQtrCpaNumber", "POINTER", "4", "9", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "3Q CODE SHEET RELEASED?", "f9_5_3qCodeSheetReleased", "SET_OF_CODES", "4", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "4TH QTR", "f10_4thQtr", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "4TH QTR CPA NUMBER", "f10_2_4thQtrCpaNumber", "POINTER", "4", "10", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "4Q CODE SHEET RELEASED?", "f10_5_4qCodeSheetReleased", "SET_OF_CODES", "4", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "TOTAL", "total", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "RELEASE STATUS", "releaseStatus", "SET_OF_CODES", "0", "20", "", List.of("0:INCOMPLETE", "1:SCHEDULED FOR RELEASE", "2:RELEASED", "3:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("12", "RELEASED BY", "releasedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "VALIDATION CODE", "validationCode", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.51", "DATE RELEASED", "dateReleased", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.6", "VALIDATION VERSION", "validationVersion", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.7", "ESIG CODE", "esigCode", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.8", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "APPROPRIATION", "appropriation", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RECURRING FTEE", "recurringFtee", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NON RECUR FTEE", "nonRecurFtee", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TRNG FTEE", "trngFtee", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "TOTAL FTEE", "totalFtee", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "OCT - CUM", "octCum", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "NOV - CUM", "novCum", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DEC - CUM", "decCum", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "JAN - CUM", "janCum", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "FEB - CUM", "febCum", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MAR - CUM", "marCum", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "APR - CUM", "aprCum", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MAY - CUM", "mayCum", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "JUN - CUM", "junCum", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "JUL - CUM", "julCum", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUG - CUM", "augCum", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SEP - CUM", "sepCum", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "OCT - NON CUM", "octNonCum", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "NOV - NON CUM", "novNonCum", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DEC - NON CUM", "decNonCum", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "JAN - NON CUM", "janNonCum", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FEB - NON CUM", "febNonCum", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "MAR - NON CUM", "marNonCum", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "APR - NON CUM", "aprNonCum", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "MAY - NON CUM", "mayNonCum", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "JUN - NON CUM", "junNonCum", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "JUL - NON CUM", "julNonCum", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AUG - NON CUM", "augNonCum", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SEP - NON CUM", "sepNonCum", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECURRING/NON-RECURRING", "recurringNonRecurring", "SET_OF_CODES", "4", "6", "", List.of("NR:NON-RECURRING", "R:RECURRING"), true));
    list.add(new FileManDD.FieldSpec("53", "ANNUALIZATION AMOUNT", "annualizationAmount", "NUMBER", "4", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_421_0(list);
    return new FileManDD.FileSchema("421", "FUND DISTRIBUTION", "^PRCF(421,", List.copyOf(list));
  }

  private static void addFields_421_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CONTROL POINT", "controlPoint", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ENTERED BY", "enteredBy", "POINTER", "0", "5", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_421_1_0(list);
    return new FileManDD.FileSchema("421.1", "MULTIPLE DISTRIBUTION", "^PRCF(421.1,", List.copyOf(list));
  }

  private static void addFields_421_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATCH/TRANSMISSION NUMBER", "batchTransmissionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "SYSTEM IDENTIFIER", "systemIdentifier", "SET_OF_CODES", "0", "14", "", List.of("CLM:CALM", "LOG:LOG", "FEE:FEE"), false));
    list.add(new FileManDD.FieldSpec(".5", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("B:BATCH", "T:TRANSMISSION", "R:RECEIVING REPORT"), false));
    list.add(new FileManDD.FieldSpec(".7", "RELEASE VALIDATION DATE/TIME", "releaseValidationDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "CREATED BY", "createdBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSMISSION NUMBER", "transmissionNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "D/T LAST GIVEN TO MAILMAN", "dTLastGivenToMailman", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "MESSAGE NUMBER", "messageNumber", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "MSC CONFIRMATION", "mscConfirmation", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RELEASE BY", "releaseBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "VALIDATION CODE", "validationCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "VALIDATION VERSION", "validationVersion", "NUMBER", ".5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.9", "ESIG CODE", "esigCode", "STRING", ".5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BATCH NUMBER", "batchNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "RERELEASE VALIDATION DATE/TIME", "rereleaseValidationDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RE-RELEASED BY", "reReleasedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "RE-RELEASE VALIDATION VERSION", "reReleaseValidationVersion", "NUMBER", ".5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.9", "RE-RELEASE ESIG CODE", "reReleaseEsigCode", "STRING", ".5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RE-RELEASE VALIDATION CODE", "reReleaseValidationCode", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TRANSMISSION KEY", "transmissionKey", "STRING", "0", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_421_2_0(list);
    return new FileManDD.FileSchema("421.2", "CALM/LOG TRANSMISSION RECORD", "^PRCF(421.2,", List.copyOf(list));
  }

  private static void addFields_421_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE", "message", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_421_3_0(list);
    return new FileManDD.FileSchema("421.3", "CALM ERROR MESSAGES", "^PRCF(421.3,", List.copyOf(list));
  }

  private static void addFields_421_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCKED", "locked", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "LOCKED BY", "lockedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME LOCKED", "dateTimeLocked", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_421_4_0(list);
    return new FileManDD.FileSchema("421.4", "FISCAL LOCK", "^PRCF(421.4,", List.copyOf(list));
  }

  private static void addFields_421_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID NUMBER", "idNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".4", "STATION NUMBER", "stationNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "DOCUMENT LOCATOR NUMBER", "documentLocatorNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".6", "CERTIFICATION REQUIRED?", "certificationRequired", "SET_OF_CODES", "0", "27", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("1", "INVOICE/BILL NUMBER", "invoiceBillNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE OF INVOICE", "dateOfInvoice", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATE INVOICE RECEIVED", "dateInvoiceReceived", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROMPT PAY TYPE", "promptPayType", "SET_OF_CODES", "0", "6", "", List.of("A:NORMAL", "C:CONTRACT", "D:DAIRY", "E:EXEMPT", "I:FEE WITH INTEREST", "M:MEAT", "N:FEE WITH NO INTEREST", "O:OLDER PAYMENT", "P:PRODUCE", "R:RECURRING PAYMENTS", "V:PRIME VENDORS", "X:PAY IMMEDIATE IFCAP"), true));
    list.add(new FileManDD.FieldSpec("4.5", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PURCHASE ORDER POINTER", "purchaseOrderPointer", "POINTER", "0", "7", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VENDOR", "vendor", "POINTER", "0", "8", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VENDOR STUB NAME", "vendorStubName", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DISCOUNT PERCENT", "discountPercent", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DISCOUNT DAYS", "discountDays", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISCOUNT TERMS", "discountTerms", "SET_OF_CODES", "0", "13", "", List.of("E:EOM", "P:PROX", "X:STANDARD"), false));
    list.add(new FileManDD.FieldSpec("11.3", "DISCOUNT AMOUNT", "discountAmount", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "DATE GOODS/SERVICE RECEIVED", "dateGoodsServiceReceived", "DATE_FM", "0", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "APPROVED SHIPPING AMOUNT", "approvedShippingAmount", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AMOUNT CERTIFIED FOR PAYMENT", "amountCertifiedForPayment", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "LIQUIDATION CODE", "liquidationCode", "SET_OF_CODES", "0", "16", "", List.of("P:PARTIAL", "C:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("15", "SUBACCOUNT 1", "subaccount1", "POINTER", "0", "17", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SUBACCOUNT 2", "subaccount2", "POINTER", "0", "18", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LIQUIDATION AMOUNT 1", "liquidationAmount1", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LIQUIDATION AMOUNT 2", "liquidationAmount2", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MONEY MANAGEMENT INDICATOR", "moneyManagementIndicator", "SET_OF_CODES", "0", "22", "", List.of("X:EXEMPT - PAY IMMEDIATELY", "B:NOT EXEMPT - DELAY PAYMENT FOR MONEY MANAGEMENT"), true));
    list.add(new FileManDD.FieldSpec("20", "INTEREST INDICATOR", "interestIndicator", "SET_OF_CODES", "0", "23", "", List.of("X:INTEREST & PAYMENT", "I:INTEREST ONLY", "P:PAYMENT ONLY"), true));
    list.add(new FileManDD.FieldSpec("21", "PAYMENT TO BE SENT TO: ", "paymentToBeSentTo", "SET_OF_CODES", "0", "24", "", List.of("0:CAPPS", "1:CALM"), false));
    list.add(new FileManDD.FieldSpec("22", "DATE PAYMENT RELEASED", "datePaymentReleased", "DATE_FM", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "REASON FOR SUSPENSION", "reasonForSuspension", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DATE OF SUSPENSION LETTER", "dateOfSuspensionLetter", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SUSPENSION LETTER REQUIRED?", "suspensionLetterRequired", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("26", "PARTIAL NUMBER", "partialNumber", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "FMS PAYMENT VOUCHER #", "fmsPaymentVoucher", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ONE TIME PAYMENT?", "oneTimePayment", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31", "PROMPT PAYMENT TERMS", "promptPaymentTerms", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "GROSS AMOUNT OF INVOICE", "grossAmountOfInvoice", "NUMBER", "1", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("38", "GROSS SHIPPING", "grossShipping", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "NET DAYS", "netDays", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FMS LINE", "fmsLine", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "MEMO 1", "memo1", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "MEMO 2", "memo2", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "MEMO 3", "memo3", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "STATUS", "status", "SET_OF_CODES", "2", "1", "", List.of("0:Incomplete", "3:Invoice Returned to Vendor", "5:Pending Service Certification", "10:Awaiting Voucher Audit Review", "11:Vendor ID Incomplete", "15:In Accounting", "20:Transaction Complete"), false));
    list.add(new FileManDD.FieldSpec("51", "PO SUFFIX", "poSuffix", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "EXPANDED PO NUMBER", "expandedPoNumber", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CURRENT INVOICE LOCATION", "currentInvoiceLocation", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "D/T CHARGED TO CURRENT LOC", "dTChargedToCurrentLoc", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.5", "CHARGED TO CURRENT LOCATION BY", "chargedToCurrentLocationBy", "POINTER", "2", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "DISCOUNT PAYMENT DATE", "discountPaymentDate", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "NET PAYMENT DATE", "netPaymentDate", "DATE_FM", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "DATE DUE IN FISCAL", "dateDueInFiscal", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "DATE RETURNED TO FISCAL", "dateReturnedToFiscal", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "CERTIFIED FOR PAYMENT BY", "certifiedForPaymentBy", "POINTER", "2", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "COMPLETED IN ACCOUNTING BY", "completedInAccountingBy", "POINTER", "2", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CERTIFIED BY VALIDATION CODE", "certifiedByValidationCode", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.5", "CERTIFIED BY VALIDATION VER", "certifiedByValidationVer", "NUMBER", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.7", "CERTIFIED BY ESIG CODE", "certifiedByEsigCode", "STRING", "2.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.9", "CERTIFIED BY SIG DATE/TIME", "certifiedBySigDateTime", "DATE_FM", "2.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "COMPLETED BY VALIDATION CODE", "completedByValidationCode", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.5", "COMPLETED BY VALIDATION VER", "completedByValidationVer", "NUMBER", "2.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.7", "COMPLETED BY ESIG CODE", "completedByEsigCode", "STRING", "2.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.9", "COMPLETED BY SIG DATE/TIME", "completedBySigDateTime", "DATE_FM", "2.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "BULLETIN SENT TO SERVICE", "bulletinSentToService", "SET_OF_CODES", "2", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("64", "DATE BULLETIN SENT", "dateBulletinSent", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "MESSAGE NUMBER", "messageNumber", "POINTER", "2", "16", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "CONTROL POINT CERTIFIED BY", "controlPointCertifiedBy", "POINTER", "2", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CONTROL POINT VALIDATION CODE", "controlPointValidationCode", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67.5", "CONTROL POINT VALIDATION VER", "controlPointValidationVer", "NUMBER", "2.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67.7", "CONTROL POINT ESIG CODE", "controlPointEsigCode", "STRING", "2.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67.9", "CONTROL POINT SIG DATE/TIME", "controlPointSigDateTime", "DATE_FM", "2.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "CERTIFYING CONTROL POINT", "certifyingControlPoint", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "CERTIFYING SERVICE", "certifyingService", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "FMS TRANSACTION DATE", "fmsTransactionDate", "DATE_FM", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "ACCOUNTING PERIOD MONTH/YEAR", "accountingPeriodMonthYear", "DATE_FM", "1", "20", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(75);
    addFields_421_5_0(list);
    return new FileManDD.FileSchema("421.5", "INVOICE TRACKING", "^PRCF(421.5,", List.copyOf(list));
  }

  private static void addFields_421_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FROM CONTROL POINT", "fromControlPoint", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "BBFY", "bbfy", "DATE_FM", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TO CONTROL POINT", "toControlPoint", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMOUNT TO TRANSFER", "amountToTransfer", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "QUARTER", "quarter", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "APPROPRIATION FROM FCP", "appropriationFromFcp", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "APPROPRIATION TO FCP", "appropriationToFcp", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RECURRING/NON-RECURRING", "recurringNonRecurring", "SET_OF_CODES", "2", "1", "", List.of("NR:NON-RECURRING", "R:RECURRING"), true));
    list.add(new FileManDD.FieldSpec("9", "ANNUALIZATION AMOUNT", "annualizationAmount", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PAYMENT CONTACT PERSON", "paymentContactPerson", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PAYMENT PHONE NO.", "paymentPhoneNo", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PAYMENT ADDRESS1", "paymentAddress1", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PAYMENT ADDRESS2", "paymentAddress2", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PAYMENT ADDRESS3", "paymentAddress3", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PAYMENT ADDRESS4", "paymentAddress4", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PAYMENT CITY", "paymentCity", "STRING", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PAYMENT STATE", "paymentState", "POINTER", "7", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PAYMENT ZIP CODE", "paymentZipCode", "STRING", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CALM ID NUMBER", "calmIdNumber", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CALM STUB NAME", "calmStubName", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "VENDOR NAME", "vendorName", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FMS VENDOR CODE", "fmsVendorCode", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALT-ADDR-IND", "altAddrInd", "STRING", "7", "13", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_421_6_0(list);
    return new FileManDD.FileSchema("421.6", "FUND DISTRIBUTION (TEMP TRANS)", "^PRCF(421.6,", List.copyOf(list));
  }

  private static void addFields_421_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST NUMBER USED", "lastNumberUsed", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE OF LAST ENTRY", "dateOfLastEntry", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_421_7_0(list);
    return new FileManDD.FileSchema("421.7", "INVOICE DLN COUNTER", "^PRCF(421.7,", List.copyOf(list));
  }

  private static void addFields_421_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTERNAL RECORD NO.", "internalRecordNo", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:PO", "2:RR", "3:MO", "4:2237"), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VARIABLE", "variable", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EXTERNAL RECORD NO.", "externalRecordNo", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEVICE", "device", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRINTED", "printed", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SITE", "site", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_421_8_0(list);
    return new FileManDD.FileSchema("421.8", "FISCAL STACKED DOCUMENTS", "^PRC(421.8,", List.copyOf(list));
  }

  private static void addFields_421_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LAST PARTIAL # ASSIGNED", "lastPartialAssigned", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_421_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_421_9_0(list);
    return new FileManDD.FileSchema("421.9", "INVOICE PARTIAL COUNTER", "^PRCF(421.9,", List.copyOf(list));
  }

  private static void addFields_422_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAP", "map", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEMPLATE NAME", "templateName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_422() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_422_0(list);
    return new FileManDD.FileSchema("422", "CALM/LOG TEMPLATE MAPS", "^PRCD(422,", List.copyOf(list));
  }

  private static void addFields_422_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COUNTER", "counter", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_422_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_422_2_0(list);
    return new FileManDD.FileSchema("422.2", "COUNTER", "^PRCF(422.2,", List.copyOf(list));
  }

  private static void addFields_423_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE CREATED", "dateCreated", "DATE_FM", "TRANS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SYSTEM IDENTIFIER", "systemIdentifier", "SET_OF_CODES", "0", "10", "", List.of("LOG:LOG", "CLM:CALM", "FEE:FEE", "FEN:FEN", "CAP:CAPPS", "IRS:IRS", "ISM:ISMS", "PHA:PHA", "CLI:CALM", "PRC:PRC"), false));
    list.add(new FileManDD.FieldSpec(".2", "CODE", "code", "MULTIPLE", "CODE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "BATCH LIST KEY", "batchListKey", "STRING", "TRANS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "TRANSMIT LIST KEY", "transmitListKey", "STRING", "TRANS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ERROR IN BATCHING KEY", "errorInBatchingKey", "STRING", "TRANS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".231", "BATCHING ERROR", "batchingError", "SET_OF_CODES", "TRANS", "14", "", List.of("1:NO 'ZEROTH' NODE", "2:NO 'TRANS' NODE", "3:MISSING TRANSMISSION DATE", "4:MISSING TECHNICIAN", "5:INVALID OR MISSING STATION #", "6:INVALID OR MISSING BATCH TYPE"), false));
    list.add(new FileManDD.FieldSpec(".24", "REPRINT LIST KEY", "reprintListKey", "STRING", "TRANS", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "ON BUDGET LIST", "onBudgetList", "SET_OF_CODES", "TRANS", "16", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".3", "BATCHED?", "batched", "SET_OF_CODES", "TRANS", "1", "", List.of("N:NO", "I:BATCHFLAG", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".31", "BACKGROUND BATCH", "backgroundBatch", "SET_OF_CODES", "21", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".4", "DATE PRINTED", "datePrinted", "DATE_FM", "TRANS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "TRANS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "BATCH TYPE", "batchType", "POINTER", "TRANS", "4", "423.9", List.of(), true));
    list.add(new FileManDD.FieldSpec(".7", "BATCH NUMBER", "batchNumber", "STRING", "TRANS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "BATCH PRIORITY", "batchPriority", "NUMBER", "TRANS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "TRANSMISSION NUMBER", "transmissionNumber", "STRING", "TRANS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".95", "CODE SHEET LENGTH", "codeSheetLength", "NUMBER", "TRANS", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EDIT TEMPLATE", "editTemplate", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSACTION TYPE", "transactionType", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION DATE", "transactionDate", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "DOCUMENT DATE", "documentDate", "DATE_FM", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REFERENCE NUMBER", "referenceNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.1", "PAT NUMBER", "patNumber", "POINTER", "1", "29", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "VOUCHER/TICKET NUMBER", "voucherTicketNumber", "STRING", "1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "YALD CODE", "yaldCode", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELIVERY MONTH", "deliveryMonth", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE CODE", "sourceCode", "SET_OF_CODES", "1", "3", "", List.of("1:VA SUPPLY FUND - DEPOT", "2:VA SUPPLY FUND - STATION", "3:NON-FEDERAL SOURCES", "4:GSA", "5:OTHER FED AGENCIES, A/C, OTHER VA", "6:ACCRUED SVCS PAY - FEDERAL", "7:ACCRUED SVCS PAY - NON FEDERAL"), false));
    list.add(new FileManDD.FieldSpec("9", "DATE", "date", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CONTROL POINT ($ ALLOWED)", "controlPointAllowed", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COST CENTER", "costCenter", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ANALYSIS ACCOUNT", "analysisAccount", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SUBACCOUNT 1", "subaccount1", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AMOUNT", "amount", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SUBACCOUNT 2", "subaccount2", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "AMOUNT 2", "amount2", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LIQUIDATION CODE", "liquidationCode", "SET_OF_CODES", "1", "12", "", List.of("C:C", "P:P", "F:F", "$:$"), false));
    list.add(new FileManDD.FieldSpec("18", "LIQUIDATION AMOUNT 1", "liquidationAmount1", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "LIQUIDATION AMOUNT 2", "liquidationAmount2", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RECEIVABLE CODE", "receivableCode", "SET_OF_CODES", "1", "15", "", List.of("0:CONTING ASSET T/C 932", "1:FEDERAL G/L 3011", "2:NON FEDERAL G/L 3012", "3:REIMB - FED  G/L 1022", "4:REIMB - NON FED G/L 1022", "5:REIMB - Q&S G/L 1022"), false));
    list.add(new FileManDD.FieldSpec("21", "SUB ACCOUNT/PAYROLL ANALYSIS", "subAccountPayrollAnalysis", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SOC SEC NUMBER", "socSecNumber", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "STUB NAME", "stubName", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LINE NUMBER (1-38)", "lineNumber138", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PAT REFERENCE NUMBER", "patReferenceNumber", "STRING", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SECOND STATION NUMBER", "secondStationNumber", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "INVENTORY ACCOUNT CODE", "inventoryAccountCode", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "TRANSFER FROM STATION NUMBER", "transferFromStationNumber", "STRING", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TRANSFER TO STATION NUMBER", "transferToStationNumber", "STRING", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ACCRUAL COST CENTER LINE #", "accrualCostCenterLine", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SECTION A", "sectionA", "STRING", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SECTION B", "sectionB", "STRING", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SECTION C", "sectionC", "STRING", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SECTION D", "sectionD", "STRING", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SECTION B LINE NUMBER", "sectionBLineNumber", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "Q & S AMOUNT", "qSAmount", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "Q & S STATION NUMBER", "qSStationNumber", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "TERMINAL LEAVE PAYMENTS", "terminalLeavePayments", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ACCOUNTING MONTH", "accountingMonth", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REC STA OR FCP", "recStaOrFcp", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "LIQ CODE 1", "liqCode1", "SET_OF_CODES", "6", "5", "", List.of("C:C", "P:P", "F:F", "1:1", "2:2", "3:3"), true));
    list.add(new FileManDD.FieldSpec("42", "LIQ CODE 2", "liqCode2", "SET_OF_CODES", "6", "6", "", List.of("F:F", "C:C", "P:P"), true));
    list.add(new FileManDD.FieldSpec("43", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "6", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("44", "CHECK ENCLOSURE CODE", "checkEnclosureCode", "SET_OF_CODES", "6", "8", "", List.of("1:1", "2:2", "5:5", "F:F", "P:P", "X:X"), true));
    list.add(new FileManDD.FieldSpec("45", "VENDOR NAME", "vendorName", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "FIRST ADDRESS LINE", "firstAddressLine", "STRING", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "SECOND ADDRESS LINE", "secondAddressLine", "STRING", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "CITY", "city", "STRING", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "STATE", "state", "STRING", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ZIP CODE", "zipCode", "STRING", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "INVOICE/BILL NUMBER", "invoiceBillNumber", "STRING", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "COST CENTER 1", "costCenter1", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ANALYSIS ACCOUNT 2", "analysisAccount2", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COST CENTER 2", "costCenter2", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "VENDOR/AGENT CASHIER ID", "vendorAgentCashierId", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PAT ADVANCE REF #", "patAdvanceRef", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ADVANCE AMT/APPLIED", "advanceAmtApplied", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "AMOUNT CLAIMED 1", "amountClaimed1", "NUMBER", "8", "7", "", List.of(), false));
  }

  private static void addFields_423_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("59", "AMOUNT CLAIMED 2", "amountClaimed2", "NUMBER", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "NAME", "name", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DELIVERY MONTH - 921.60", "deliveryMonth92160", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "DELIVERY DATE - 920", "deliveryDate920", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "RECEIVING STATION", "receivingStation", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "CONTROL POINT ($ NOT ALLOWED)", "controlPointNotAllowed", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DOCUMENT NUMBER", "documentNumber", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "SF ACCT CODE LINE #", "sfAcctCodeLine", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "FROM SECTION", "fromSection", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "APPROPRIATION CODE 1", "appropriationCode1", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "ACCOUNT CODE", "accountCode", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COST CENTER 'A' LINE #", "costCenterALine", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "TO SECTION", "toSection", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "APPROPRIATION CODE 2", "appropriationCode2", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "FUND CONTROL POINT", "fundControlPoint", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "COST CENTER 'B' LINE #", "costCenterBLine", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TT974 LINE NUMBER", "tt974LineNumber", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "LINE #", "line", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ACTION CODE 1", "actionCode1", "SET_OF_CODES", "0", "21", "", List.of("1:ADDITIONS", "2:SUBTRACTIONS", "3:DATA OR POSITIVE AMT (OVERLAY)", "4:NEGATIVE AMOUNTS (OVERLAY)"), false));
    list.add(new FileManDD.FieldSpec("78", "ACTION CODE 2", "actionCode2", "SET_OF_CODES", "0", "22", "", List.of("1:ADDITIONS", "2:SUBTRACTIONS", "3:DATA OR POSITIVE AMT (OVERLAY)", "4:NEGATIVE AMOUNTS (OVERLAY)", "$:$"), false));
    list.add(new FileManDD.FieldSpec("79", "AMOUNT 1", "amount1", "NUMBER", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "AMOUNT 2 (9)", "amount29", "NUMBER", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LIQ. CODE", "liqCode", "SET_OF_CODES", "6", "18", "", List.of("C:C", "P:P", "F:F"), false));
    list.add(new FileManDD.FieldSpec("82", "SUB ACCT/GL ACCT", "subAcctGlAcct", "STRING", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "GROSS PAYMENT AMOUNT", "grossPaymentAmount", "NUMBER", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "AMOUNT TO BE LIQUIDATED", "amountToBeLiquidated", "NUMBER", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "GENERAL LEDGER ACCOUNT", "generalLedgerAccount", "STRING", "6", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OFFSET AMOUNT", "offsetAmount", "NUMBER", "6", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "OFFSET REFERENCE NUMBER", "offsetReferenceNumber", "STRING", "6", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "OFFSET STATION NUMBER", "offsetStationNumber", "STRING", "6", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "REF # (2ND LINE)", "ref2ndLine", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "941 LINE NUMBER", "f90_941LineNumber", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "CREDITOR SSN OR VENDOR ID", "creditorSsnOrVendorId", "STRING", "0", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "VENDOR TYPE", "vendorType", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "ORIGINAL TRANSACTION CODE", "originalTransactionCode", "STRING", "1", "28", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("94", "ORIGINAL STATUS CODE", "originalStatusCode", "STRING", "6", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "ORIGINAL TRANSACTION DATE", "originalTransactionDate", "DATE_FM", "6", "27", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("96", "PAT TYPE CODE", "patTypeCode", "SET_OF_CODES", "6", "28", "", List.of("B:B", "C:C", "J:J", "L:L", "S:S", "T:T", "W:W"), false));
    list.add(new FileManDD.FieldSpec("97", "945 LINE NUMBER", "f97_945LineNumber", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "946 LINE NUMBER", "f98_946LineNumber", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "SUB ACCOUNT", "subAccount", "POINTER", "8", "10", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "LINE NUMBER (1-5)", "lineNumber15", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ACCOMPLISHED DATE", "accomplishedDate", "DATE_FM", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PAT ACTION CODE", "patActionCode", "SET_OF_CODES", "8", "13", "", List.of("1:UPDATE EXISTING PAT RECORD", "2:REESTABLISH RECEIVABLE PAT RECORD"), false));
    list.add(new FileManDD.FieldSpec("103", "SERVICE CODE", "serviceCode", "SET_OF_CODES", "19", "1", "", List.of("01:01", "02:02", "03:03", "04:04", "05:05", "06:06", "07:07", "08:08", "09:09", "10:10", "11:11", "12:12"), false));
    list.add(new FileManDD.FieldSpec("104", "INVOICE OR BILL #", "invoiceOrBill", "STRING", "8", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("105", "DOCUMENT #", "document", "STRING", "8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "929 ANALYSIS ACCOUNT", "f106_929AnalysisAccount", "STRING", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "929 ANALYSIS ACCOUNT 2", "f107_929AnalysisAccount2", "STRING", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "BALANCE AMOUNT", "balanceAmount", "NUMBER", "8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "BALANCE AMOUNT 2", "balanceAmount2", "NUMBER", "8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "CP/ALD CODE", "cpAldCode", "STRING", "8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "P/S ANALYSIS ACCOUNT", "pSAnalysisAccount", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "KEYPUNCH CODE", "keypunchCode", "WORD_PROCESSING", "KEY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "BLANK FIELD", "blankField", "STRING", "19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "RECEIVING STATION - 920.04", "receivingStation92004", "STRING", "6", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "939 YALD CODE", "f115_939YaldCode", "STRING", "6", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "COST CENTER #1", "costCenter12", "POINTER", "21", "7", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.1", "PERCENT 1", "percent1", "NUMBER", "21", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.2", "YALD 1", "yald1", "STRING", "21", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.3", "CP 1", "cp1", "STRING", "21", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.4", "COST CENTER #2", "costCenter22", "POINTER", "21", "11", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.5", "PERCENT 2", "percent2", "NUMBER", "21", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.6", "YALD 2", "yald2", "STRING", "21", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.7", "CP 2", "cp2", "STRING", "21", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.8", "COST CENTER 3", "costCenter3", "POINTER", "21", "12", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.9", "PERCENT 3", "percent3", "NUMBER", "21", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "P&R CC (1-7)", "pRCc17", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.1", "YALD 3", "yald3", "STRING", "21", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.2", "CP 3", "cp3", "STRING", "21", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.3", "COST CENTER 4", "costCenter4", "POINTER", "21", "13", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.4", "PERCENT 4", "percent4", "NUMBER", "21", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.5", "YALD 4", "yald4", "STRING", "21", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.6", "CP 4", "cp4", "STRING", "21", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "TRANSPORTATION AMOUNT", "transportationAmount", "NUMBER", "24", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "MARK UP AMOUNT", "markUpAmount", "NUMBER", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "PAYABLE AMOUNT", "payableAmount", "NUMBER", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DOCUMENT TYPE", "documentType", "SET_OF_CODES", "100", "1", "", List.of("C:CERTIFIED INVOICE"), true));
    list.add(new FileManDD.FieldSpec("151", "DOCUMENT LOCATOR NUMBER", "documentLocatorNumber", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "DISCOUNT PERCENT", "discountPercent", "NUMBER", "100", "11", "", List.of(), false));
  }

  private static void addFields_423_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("153", "DISCOUNT DAYS", "discountDays", "NUMBER", "100", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "DISCOUNT TERMS", "discountTerms", "SET_OF_CODES", "100", "13", "", List.of("X:STANDARD", "P:PROX", "E:EOM"), true));
    list.add(new FileManDD.FieldSpec("155", "DISCOUNT AMOUNT", "discountAmount", "NUMBER", "100", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "INVOICE NUMBER", "invoiceNumber", "STRING", "100", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "INVOICE DATE", "invoiceDate", "DATE_FM", "100", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("158", "INVOICE AMOUNT", "invoiceAmount", "NUMBER", "100", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "SHIPPING AMOUNT", "shippingAmount", "NUMBER", "100", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "DATE INVOICE RECEIVED", "dateInvoiceReceived", "DATE_FM", "100", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("161", "MEMO 1", "memo1", "STRING", "100", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "MEMO 2", "memo2", "STRING", "100", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "MEMO 3", "memo3", "STRING", "100", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "INTEREST INDICATOR", "interestIndicator", "SET_OF_CODES", "100", "23", "", List.of("X:BLANK", "I:INTEREST ONLY", "P:PAYMENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("165", "INVOICE SUFFIX", "invoiceSuffix", "NUMBER", "100", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "CAPPS LIQUIDATION CODE", "cappsLiquidationCode", "SET_OF_CODES", "100", "16", "", List.of("C:COMPLETE", "P:PARTIAL"), false));
    list.add(new FileManDD.FieldSpec("167", "CAPPS LIQUIDATION AMT 1", "cappsLiquidationAmt1", "NUMBER", "100", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "CAPPS LIQUIDATION AMT 2", "cappsLiquidationAmt2", "NUMBER", "100", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "DATE SERVICE RECEIVED", "dateServiceReceived", "DATE_FM", "100", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "MONEY MANAGEMENT EXEMPT", "moneyManagementExempt", "SET_OF_CODES", "100", "22", "", List.of("B:BLANK", "X:EXEMPT"), false));
    list.add(new FileManDD.FieldSpec("171", "CAPPS PRODUCT TYPE", "cappsProductType", "SET_OF_CODES", "100", "6", "", List.of("X:NORMAL", "P:PRODUCE", "M:MEAT", "F:PROGRESS", "D:DAIRY", "C:CONTRACT", "V:PRIME VENDOR"), false));
    list.add(new FileManDD.FieldSpec("172", "CAPPS SUBACCOUNT 1", "cappsSubaccount1", "STRING", "100", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "CAPPS SUBACCOUNT 2", "cappsSubaccount2", "STRING", "100", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "LINE ITEM NUMBER", "lineItemNumber", "NUMBER", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.1", "LOG BATCH NO.", "logBatchNo", "STRING", "300", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "TOTAL VALUE", "totalValue", "NUMBER", "300", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "QUANTITY", "quantity", "STRING", "300", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("303", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "300", "4", "420.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("304", "FISCAL YEAR OF FUNDING", "fiscalYearOfFunding", "NUMBER", "300", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("305", "FISCAL MONTH", "fiscalMonth", "SET_OF_CODES", "300", "6", "", List.of("1:JANUARY", "2:FEBRUARY", "3:MARCH", "4:APRIL", "5:MAY", "6:JUNE", "7:JULY", "8:AUGUST", "9:SEPTEMBER", "0:OCTOBER", "J:NOVEMBER", "K:DECEMBER"), true));
    list.add(new FileManDD.FieldSpec("306", "DUE-IN DATE", "dueInDate", "DATE_FM", "300", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("306.1", "DATE OF RECEIPT", "dateOfReceipt", "DATE_FM", "300", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306.2", "DATE", "date2", "DATE_FM", "300", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("307", "STOCK NUMBER (NSN)", "stockNumberNsn", "STRING", "300", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "N.I.I.N. (STOCK NO.)", "nIINStockNo", "STRING", "300", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("309", "NOMENCLATURE (21)", "nomenclature21", "STRING", "300", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "NOMENCLATURE (15)", "nomenclature15", "STRING", "300", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310.5", "NOMENCLATURE (20)", "nomenclature20", "STRING", "301", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310.6", "SERIAL NO./NOMENCLATURE (GSA)", "serialNoNomenclatureGsa", "STRING", "301", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "ACTIVITY ADDRESS CODE", "activityAddressCode", "STRING", "300", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("312", "ROUTING IDENTIFIER CODE", "routingIdentifierCode", "POINTER", "300", "16", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("313", "DOCUMENT IDENTIFIER CODE", "documentIdentifierCode", "STRING", "300", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("314", "FUND CONTROL POINT", "fundControlPoint2", "STRING", "300", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("315", "COST CENTER NO.", "costCenterNo", "STRING", "300", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("325", "BLANK (1)", "blank1", "STRING", "300", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("326", "BLANK (3)", "blank3", "STRING", "300", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("327", "BLANK (5)", "blank5", "STRING", "300", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("330", "DEPARTMENT NUMBER", "departmentNumber", "STRING", "301", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("331", "DO NOT SUB", "doNotSub", "SET_OF_CODES", "301", "2", "", List.of("1:NO SUBSTITUTION"), false));
    list.add(new FileManDD.FieldSpec("332", "DO NOT B/O", "doNotBO", "SET_OF_CODES", "301", "3", "", List.of("1:NO BACKORDER"), false));
    list.add(new FileManDD.FieldSpec("333", "DIETETIC PERIOD", "dieteticPeriod", "SET_OF_CODES", "301", "4", "", List.of("1:FIRST REPORT (1ST-15TH)", "2:SECOND REPORT (16TH-31ST)", "N:NO REPORT-DIETETICS SUPPLIES"), false));
    list.add(new FileManDD.FieldSpec("334", "FOOD GROUP", "foodGroup", "SET_OF_CODES", "301", "5", "", List.of("1:Meat, Fish, Poultry, Eggs & Convenience Entrees", "2:Milk, Milk Products", "3:Fruits, Vegetables", "4:Bread, Flour, Cereal, etc.", "5:Commercial Nutritional Products, Tube feedings & supplements", "6:Miscellaneous, Foods"), false));
    list.add(new FileManDD.FieldSpec("335", "CONVERSION FACTOR", "conversionFactor", "STRING", "301", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("336", "COMMODITY CODE", "commodityCode", "SET_OF_CODES", "301", "7", "", List.of("1:DRUGS", "2:OTHER MEDICAL", "3:GENERAL", "6:FUEL", "8:SUBSISTENCE"), false));
    list.add(new FileManDD.FieldSpec("337", "GROUP SPLIT CIV", "groupSplitCiv", "STRING", "301", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("338", "CONSUMER LEVEL", "consumerLevel", "STRING", "301", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("339", "CONSUMER LEVEL OVERRIDE", "consumerLevelOverride", "SET_OF_CODES", "301", "10", "", List.of("1:IGNORE CONSUMER LEVEL", "A:IGNORE FIS ISSURE MULTIPLE AND CONSUMER LEVEL"), false));
    list.add(new FileManDD.FieldSpec("340", "REASON CODE", "reasonCode", "SET_OF_CODES", "301", "11", "", List.of("1:REGULAR", "2:RESUBMISSION OF REJECTS", "3:CALM BYPASS", "G:ACQUISITIONS DIRECT TO GSA"), true));
    list.add(new FileManDD.FieldSpec("341", "SOURCE CODE (LOG)", "sourceCodeLog", "STRING", "301", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("342", "SOURCE DEVIATION", "sourceDeviation", "POINTER", "302", "2", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("343", "COMPLETE INDICATOR", "completeIndicator", "SET_OF_CODES", "301", "14", "", List.of("P:PARTIAL"), false));
    list.add(new FileManDD.FieldSpec("344", "DOCUMENT IDENTIFIER", "documentIdentifier", "STRING", "301", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("345", "DEPOT (OR RELEASING FACILITY)", "depotOrReleasingFacility", "STRING", "301", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("346", "PAYABLE CODE", "payableCode", "SET_OF_CODES", "301", "17", "", List.of("A:REGULAR POSTED", "B:IMPREST FUND", "J:DONATED"), false));
    list.add(new FileManDD.FieldSpec("347", "BACKORDER CONTROL", "backorderControl", "SET_OF_CODES", "301", "18", "", List.of("-:ESTABLISH BACKORDER"), false));
    list.add(new FileManDD.FieldSpec("348", "SUBSTITUTE CONTROL", "substituteControl", "SET_OF_CODES", "301", "19", "", List.of("-:NO SUBSTITUTION"), false));
    list.add(new FileManDD.FieldSpec("349", "MAXIMUM OVERRIDE", "maximumOverride", "SET_OF_CODES", "301", "20", "", List.of("1:OVERRIDE THE MAXIMUM ORDER QUANTITY"), false));
    list.add(new FileManDD.FieldSpec("350", "MEDIA & STATUS CODE", "mediaStatusCode", "POINTER", "300", "20", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("351", "DEPT.DESIGNATION (DEMAND CODE)", "deptDesignationDemandCode", "POINTER", "301", "21", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("352", "SIGNAL CODE", "signalCode", "SET_OF_CODES", "301", "22", "", List.of("A:Ship to Requisitioner. Bill to Requisitioner (cc 30-35)"), true));
    list.add(new FileManDD.FieldSpec("353", "FUND CODE", "fundCode", "STRING", "301", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("354", "DISTRIBUTION CODE (OPTIONAL)", "distributionCodeOptional", "STRING", "301", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("355", "PROJECT CODE", "projectCode", "STRING", "301", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("356", "PRIORITY CODE", "priorityCode", "POINTER", "301", "26", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("357", "ADVICE CODE", "adviceCode", "POINTER", "301", "27", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("358", "DELIVERY DATE", "deliveryDate", "DATE_FM", "301", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "SOURCE DEVIATION/SERIAL NUMBER", "sourceDeviationSerialNumber", "STRING", "300", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "SPECIAL CODE", "specialCode", "SET_OF_CODES", "301", "29", "", List.of("Y:MUST ENTER 'Y'"), true));
    list.add(new FileManDD.FieldSpec("361", "CANCEL", "cancel", "SET_OF_CODES", "301", "30", "", List.of("C:CANCEL DUE-IN", "A:ADJUST DUE-IN", "*:GSA FOLLOW-UP", "X:GSA CANCELLATION"), false));
    list.add(new FileManDD.FieldSpec("362", "PUSH RELEASE", "pushRelease", "STRING", "301", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("364", "FEDERAL SUPPLY CLASSIFICATION", "federalSupplyClassification", "POINTER", "301", "35", "441.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("365", "SERIAL NO.(FOLLOW-UP/CANCEL)", "serialNoFollowUpCancel", "STRING", "301", "36", "", List.of(), false));
  }

  private static void addFields_423_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("366", "SERIAL NO.(DLA)", "serialNoDla", "NUMBER", "301", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("367", "DOCUMENT IDENTIFIER (DLA)", "documentIdentifierDla", "STRING", "301", "37", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("368", "DEPOT VOUCHER", "depotVoucher", "STRING", "301", "38", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("369", "REQUISITION NO.", "requisitionNo", "STRING", "301", "39", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("370", "CANCEL/ADJUST/RELEASE", "cancelAdjustRelease", "SET_OF_CODES", "301", "40", "", List.of("C:CANCEL ALL TRANSACTIONS", "R:RELEASE ALL/ADJUST SINGLE ITEM", "P:RELEASE SINGLE ITEM"), true));
    list.add(new FileManDD.FieldSpec("371", "VALUE (OLD)", "valueOld", "NUMBER", "301", "41", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("372", "VALUE (NEW)", "valueNew", "NUMBER", "301", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("373", "QUANTITY (OLD)", "quantityOld", "NUMBER", "301", "43", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("374", "QUANTITY (NEW)", "quantityNew", "NUMBER", "301", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("375", "NONISSUABLE", "nonissuable", "SET_OF_CODES", "301", "45", "", List.of("N:PICK UP INTO NONISSUABLE"), false));
    list.add(new FileManDD.FieldSpec("376", "ACCOUNT (NONISSUABLE)", "accountNonissuable", "STRING", "301", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("377", "DOCUMENT NUMBER (LOG)", "documentNumberLog", "STRING", "302", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("378", "DOCUMENT IDENTIFIER (DRUGS)", "documentIdentifierDrugs", "STRING", "302", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("379", "DOCUMENT ID (SUBSISTENCE)", "documentIdSubsistence", "STRING", "302", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("380", "COMMON NUMBER (DRUGS)", "commonNumberDrugs", "STRING", "302", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("381", "COMMON NUMBER (SUBSISTENCE)", "commonNumberSubsistence", "STRING", "302", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("382", "COMMON NUMBER (DEPOT REGULAR)", "commonNumberDepotRegular", "STRING", "302", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("383", "EMERGENCY SOURCE 2 PROCUREMENT", "emergencySource2Procurement", "SET_OF_CODES", "302", "8", "", List.of("*:YES"), false));
    list.add(new FileManDD.FieldSpec("384", "AMENDMENT NUMBER", "amendmentNumber", "NUMBER", "302", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("385", "PURCHASE ORDER DATE", "purchaseOrderDate", "DATE_FM", "302", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("386", "PURCHASE AUTHORIZATION NUMBER", "purchaseAuthorizationNumber", "NUMBER", "303", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("387", "DELIVERY POINT", "deliveryPoint", "SET_OF_CODES", "303", "2", "", List.of("793:HINES", "794:SOMMERVILLE", "79A:BELL"), true));
    list.add(new FileManDD.FieldSpec("388", "UNIT COST (LOG)", "unitCostLog", "NUMBER", "303", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("389", "REASON CODE (LOG)", "reasonCodeLog", "SET_OF_CODES", "303", "4", "", List.of("R:REGULAR", "T:TEST", "C:CORRECTION", ":BLANK"), true));
    list.add(new FileManDD.FieldSpec("390", "CORRECTED QUANTITY", "correctedQuantity", "NUMBER", "303", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391", "CORRECTED UNIT COST", "correctedUnitCost", "NUMBER", "303", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("392", "CORRECTED DELIVERY DATE", "correctedDeliveryDate", "DATE_FM", "303", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("393", "LOG DATE", "logDate", "DATE_FM", "304", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("394", "EXPIRATION/DATE OF PACK", "expirationDateOfPack", "DATE_FM", "304", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("395", "COMPLETION CODE (LOG)", "completionCodeLog", "SET_OF_CODES", "304", "3", "", List.of("1:COMPLETE", "2:COMP IN 2 LINES", "3:COMP IN 3 LINES", "4:COMP IN 4 LINES", "5:COMP IN 5 LINES", "6:COMP IN 6 LINES", "7:COMP IN 7 LINES", "8:COMP IN 8 LINES", "9:COMP IN 9 LINES", "0:PARTIAL", "-:NO DUE-IN EST.", "T:TEST"), true));
    list.add(new FileManDD.FieldSpec("396", "CONDITION CODE (LOG)", "conditionCodeLog", "SET_OF_CODES", "304", "4", "", List.of("1:ISSUABLE"), true));
    list.add(new FileManDD.FieldSpec("397", "PRIORITY CODE (LOG)", "priorityCodeLog", "SET_OF_CODES", "304", "5", "", List.of("N:NORMAL", "P:PRIORITY", "B:BROKEN", "L:LOOSE"), true));
    list.add(new FileManDD.FieldSpec("398", "WEIGHT", "weight", "NUMBER", "304", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("399", "CUBE", "cube", "NUMBER", "304", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "FCC SUFFIX", "fccSuffix", "SET_OF_CODES", "304", "8", "", List.of(":DEFAULT"), false));
    list.add(new FileManDD.FieldSpec("401", "LOCATION", "location", "STRING", "304", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "UNITS IN O/P", "unitsInOP", "NUMBER", "304", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("403", "TRANSPORTATION COSTS", "transportationCosts", "NUMBER", "304", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("404", "VALUE (LOG)", "valueLog", "NUMBER", "304", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("405", "QUANTITY (401)", "quantity401", "NUMBER", "304", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "DUE-IN (401)", "dueIn401", "DATE_FM", "304", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("407", "DEPOT (HINES)", "depotHines", "SET_OF_CODES", "304", "15", "", List.of("793:HINES", "794:SOMMERVILLE", "79A:BELL"), true));
    list.add(new FileManDD.FieldSpec("408", "DEPOT CODE", "depotCode", "SET_OF_CODES", "304", "16", "", List.of("7M1:MEDICAL SUPPLIES", "7M4:SUBSISTENCE", "7M5:DRUGS"), true));
    list.add(new FileManDD.FieldSpec("409", "CONTAINER TYPE", "containerType", "SET_OF_CODES", "304", "17", "", List.of("CT:CARTON", "SA:SACK", "XX:OTHER"), true));
    list.add(new FileManDD.FieldSpec("410", "SUFFIX (664)", "suffix664", "STRING", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("411", "TYPE TRANS (664)", "typeTrans664", "SET_OF_CODES", "200", "2", "", List.of("A:ESTABLISH NEW DEPARTMENT", "C:CHANGE", "D:DELETE", "A:ADD", "L:LABELS", "M:REPORT 039", "P:ISSUE BOOKS AND WORKDECKS", "X:EXPANDED NOMENCLATURE CATALOG"), true));
    list.add(new FileManDD.FieldSpec("412", "LEVEL (664)", "level664", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("413", "SEQUENCE (664)", "sequence664", "STRING", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("414", "FREQUENCY (664)", "frequency664", "SET_OF_CODES", "200", "5", "", List.of("M:MONTHLY", "Q:QUARTERLY", "0:DEFAULT"), false));
    list.add(new FileManDD.FieldSpec("415", "COPIES (664)", "copies664", "NUMBER", "200", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("416", "DECKS (664)", "decks664", "NUMBER", "200", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("417", "SUPPL ID (664)", "supplId664", "STRING", "200", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("418", "COST CENTER (664)", "costCenter664", "NUMBER", "200", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("419", "CONTROL POINT (664)", "controlPoint664", "STRING", "200", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "DEPT NO. (664)", "deptNo664", "STRING", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("421", "NON ADJ REASON CODE", "nonAdjReasonCode", "SET_OF_CODES", "201", "1", "", List.of("A:ISSUABLE TO NONISSUABLE", "B:NONISSUABLE TO ISSUABLE", "C:+ OR - NONISSUABLE", "D:RECALL ISSUABLE TO NON", "E:RELEASE NON TO ISSUABLE", "F:RECALL, RETURNS, CREDITS", "G:INVENTORY", "H:DAMAGE", "I:ERROR", "J:SURVEY"), true));
    list.add(new FileManDD.FieldSpec("422", "GL ACCOUNT CODE", "glAccountCode", "POINTER", "201", "2", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("423", "+ OR -", "or", "SET_OF_CODES", "201", "3", "", List.of("+:PLUS", "-:MINUS"), false));
    list.add(new FileManDD.FieldSpec("424", "QUANTITY (605)", "quantity605", "NUMBER", "201", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("425", "VALUE (605)", "value605", "NUMBER", "201", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("426", "QUAN/VAL ADJ REASON CODE", "quanValAdjReasonCode", "SET_OF_CODES", "201", "6", "", List.of("A:WAREHOUSE INVENTORY", "B:REPORT OF SURVEY", "C:DAMAGE", "E:ERRONEOUS INPUT", "F:RECALLS, RETURNS AND CREDITS"), true));
    list.add(new FileManDD.FieldSpec("427", "CHANGE ADJ REASON CODE", "changeAdjReasonCode", "SET_OF_CODES", "201", "7", "", List.of("A:CHANGE OF ISSUE", "C:CHANGE OF ISSUE TO NONISSUABLE", "D:CHANGE OF ISSUE-DROP", "E:CHANGE OF ISSUE-DIETETIC ONLY"), true));
    list.add(new FileManDD.FieldSpec("428", "COMMON NUMBER (607D)", "commonNumber607d", "STRING", "201", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("429", "SELLING COST", "sellingCost", "NUMBER", "201", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("430", "ORIGINAL TRANS CODE", "originalTransCode", "STRING", "201", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("500", "ISMS IDENTIFIER", "ismsIdentifier", "SET_OF_CODES", "50", "1", "", List.of("ISM:ISMS", "PSM:PRISM"), true));
    list.add(new FileManDD.FieldSpec("501", "ISMS TRANS DATE", "ismsTransDate", "DATE_FM", "50", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("502", "ISMS TRANS TIME", "ismsTransTime", "DATE_FM", "50", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503", "ISMS REFERENCE NO.", "ismsReferenceNo", "STRING", "50", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503.1", "ISMS SEQUENCE NUMBER", "ismsSequenceNumber", "NUMBER", "50", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("503.2", "ISMS TOTAL SEQUENCE", "ismsTotalSequence", "NUMBER", "50", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "ISMS TRANS INT VER", "ismsTransIntVer", "NUMBER", "50", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("505", "NATIONAL STOCK NUMBER", "nationalStockNumber", "STRING", "50", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("506", "ISMS SEGMENT TYPE", "ismsSegmentType", "STRING", "50", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("507", "ISMS TRANS TERMINATOR", "ismsTransTerminator", "STRING", "50", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("515.85", "ISMS VENDOR STATE", "ismsVendorState", "STRING", "56", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("516", "SEGMENT 6 TYPE", "segment6Type", "STRING", "50", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "LINE COUNT", "lineCount", "NUMBER", "50", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521", "L/C REFERENCE NO.", "lCReferenceNo", "STRING", "50", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("530", "ISMS LINE ITEM", "ismsLineItem", "MULTIPLE", "52", "0", "", List.of(), false));
  }

  private static void addFields_423_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("550", "NX ITEMS", "nxItems", "MULTIPLE", "57", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("581", "ISMS COST CENTER", "ismsCostCenter", "NUMBER", "56", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("582", "ISMS FCP #", "ismsFcp", "NUMBER", "56", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("997", "APPROVED BY", "approvedBy", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("998", "AUTOMATIC TERMINATOR", "automaticTerminator", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "COMPLETED BY", "completedBy", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("999.1", "COMPLETED BY INITIALS", "completedByInitials", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.2", "USER LOGGED IN", "userLoggedIn", "POINTER", "TRANS", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.3", "VALIDATION CODE", "validationCode", "STRING", "8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.5", "VALIDATION VERSION", "validationVersion", "NUMBER", "8.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.7", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "8.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.8", "ESIG CODE", "esigCode", "STRING", "8.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "PAYMENT TYPE", "paymentType", "SET_OF_CODES", "21", "1", "", List.of("0:CHECK REPLENISHMENT", "1:CTP DIRECT DEPOSIT REPLENISHMENT", "2:CCD+ DIRECT DEPOSIT REPLENISHMENT"), true));
    list.add(new FileManDD.FieldSpec("1001", "ACCOUNT TYPE", "accountType", "SET_OF_CODES", "21", "2", "", List.of("C:CHECKING", "S:SAVINGS"), true));
    list.add(new FileManDD.FieldSpec("1002", "DEPOSITOR ACCOUNT NO.", "depositorAccountNo", "STRING", "21", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "ROUTING NO.", "routingNo", "STRING", "21", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "CHECK DIGIT", "checkDigit", "STRING", "21", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.01", "AGENCY CODE", "agencyCode", "STRING", "1005", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.02", "SUBAGENCY CODE", "subagencyCode", "STRING", "1005", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.03", "NAME CONTROL", "nameControl", "STRING", "1005", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.04", "SSN", "ssn", "STRING", "1005", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.05", "TYPE INDICATOR", "typeIndicator", "SET_OF_CODES", "1005", "5", "", List.of("0:DECREASE OR DELETION IN AMOUNT"), true));
    list.add(new FileManDD.FieldSpec("1005.06", "FILLER-14", "filler14", "STRING", "1005", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.07", "FILLER-2", "filler2", "STRING", "1005", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.08", "YEAR OF ORIGINAL OFFSET", "yearOfOriginalOffset", "STRING", "1005", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.09", "DMF PROGRAM YEAR", "dmfProgramYear", "STRING", "1005", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.11", "SUBAGENCY PRIORITY CODE", "subagencyPriorityCode", "STRING", "1005", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.12", "LAST NAME", "lastName", "STRING", "1005", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.13", "FIRST NAME", "firstName", "STRING", "1005", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.14", "AMOUNT (IRS)", "amountIrs", "NUMBER", "1005", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.15", "AGENCY INFORMATION", "agencyInformation", "STRING", "1005", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.16", "LOCAL CODE", "localCode", "STRING", "1005", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.17", "VA IDENT NO.", "vaIdentNo", "POINTER", "1005", "17", "412", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.18", "DELINQUENT DATE", "delinquentDate", "DATE_FM", "1005", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.19", "JUDGEMENT DEBT INDICATOR", "judgementDebtIndicator", "STRING", "1005", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.2", "MASTER FILE CODE", "masterFileCode", "NUMBER", "1005", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.21", "FILLER-54", "filler54", "STRING", "1005", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1005.22", "FILLER-12", "filler12", "STRING", "1005", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1006.01", "FILLER-52", "filler52", "STRING", "1006", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1006.02", "FILLER-15", "filler15", "STRING", "1006", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_423() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(360);
    addFields_423_0(list);
    addFields_423_1(list);
    addFields_423_2(list);
    addFields_423_3(list);
    addFields_423_4(list);
    return new FileManDD.FileSchema("423", "CALM/LOG CODE SHEET", "^PRCF(423,", List.copyOf(list));
  }

  private static void addFields_423_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STAT", "stat", "SET_OF_CODES", "0", "3", "", List.of("A:AVAILABLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_423_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_423_4_0(list);
    return new FileManDD.FileSchema("423.4", "ISMS REASON CODES", "^PRCF(423.4,", List.copyOf(list));
  }

  private static void addFields_423_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION CODE", "transactionCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAILGROUP", "mailgroup", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TAG", "tag", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ROUTINE", "routine", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_423_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_423_5_0(list);
    return new FileManDD.FileSchema("423.5", "PRC IFCAP MESSAGE ROUTER", "^PRCF(423.5,", List.copyOf(list));
  }

  private static void addFields_423_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION ID", "transactionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION", "transaction", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TASK", "task", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NSN STATUS", "nsnStatus", "POINTER", "2", "1", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WAREHOUSE STATUS", "warehouseStatus", "POINTER", "2", "2", "442.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_423_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_423_6_0(list);
    return new FileManDD.FileSchema("423.6", "ISMS/FMS TRANS", "^PRCF(423.6,", List.copyOf(list));
  }

  private static void addFields_423_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE SHEETS PER MESSAGE", "codeSheetsPerMessage", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACTIVATED", "activated", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM IDENTIFIER", "systemIdentifier", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRANSMISSION ORDER", "transmissionOrder", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "LOCAL ADDRESSEE", "localAddressee", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AUSTIN ADDRESSEE", "austinAddressee", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_423_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_423_9_0(list);
    return new FileManDD.FileSchema("423.9", "CALM/LOG BATCH TYPE", "^PRCF(423.9,", List.copyOf(list));
  }

  private static void addFields_424_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTHORIZATION #", "authorization", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OBLIGATION #", "obligation", "POINTER", "0", "2", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "3", "", List.of("O:OBLIGATION", "L:LIQUIDATION", "A:ADJUSTMENT", "AU:AUTHORIZATION"), false));
    list.add(new FileManDD.FieldSpec(".04", "LIQUIDATION AMOUNT", "liquidationAmount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AUTHORIZATION BALANCE", "authorizationBalance", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OBLIGATION AMOUNT", "obligationAmount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME", "dateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "USER", "user", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "COMPLETED FLAG", "completedFlag", "SET_OF_CODES", "0", "9", "", List.of("1:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".1", "REFERENCE", "reference", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LAST SEQUENCE USED", "lastSequenceUsed", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AUTHORIZATION AMOUNT", "authorizationAmount", "NUMBER", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ORIGINAL AUTHORIZATION AMOUNT", "originalAuthorizationAmount", "NUMBER", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "CPA POINTER", "cpaPointer", "POINTER", "0", "15", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "COMMENTS", "comments", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONVERTED", "converted", "SET_OF_CODES", "2", "1", "", List.of("1:CONVERTED"), false));
    list.add(new FileManDD.FieldSpec("3", "STOP", "stop", "SET_OF_CODES", "STOP", "1", "", List.of("1:STOP CONVERSION"), false));
    list.add(new FileManDD.FieldSpec("4", "INTERFACE ID", "interfaceId", "STRING", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_424() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_424_0(list);
    return new FileManDD.FileSchema("424", "1358 DAILY RECORD", "^PRC(424,", List.copyOf(list));
  }

  private static void addFields_424_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NUMBER", "billNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "RECORD TYPE", "recordType", "SET_OF_CODES", "0", "11", "", List.of("AU:AUTHORIZATION", "A:ADJUSTMENT", "P:PAYMENT TO AUTHORIZATION"), true));
    list.add(new FileManDD.FieldSpec(".02", "AUTHORIZATION POINTER", "authorizationPointer", "POINTER", "0", "2", "424", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "AUTHORIZATION AMOUNT", "authorizationAmount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME", "dateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER", "user", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "VENDOR INVOICE NUMBER", "vendorInvoiceNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FINAL BILL", "finalBill", "SET_OF_CODES", "0", "7", "", List.of("1:FINAL"), false));
    list.add(new FileManDD.FieldSpec(".08", "REFERENCE", "reference", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CERTIFY FOR LIQUIDATION", "certifyForLiquidation", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_424_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_424_1_0(list);
    return new FileManDD.FileSchema("424.1", "1358 AUTHORIZATION DETAIL", "^PRC(424.1,", List.copyOf(list));
  }

  private static void addFields_440_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SUPPLY WHSE. INDICATOR", "supplyWhseIndicator", "SET_OF_CODES", "0", "11", "", List.of("S:SUPPLY WAREHOUSE"), false));
    list.add(new FileManDD.FieldSpec(".06", "FEDERAL SOURCE", "federalSource", "POINTER", "2", "2", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "EDI VENDOR?", "ediVendor", "SET_OF_CODES", "3", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".4", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDERING ADDRESS1", "orderingAddress1", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ORDERING ADDRESS2", "orderingAddress2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDERING ADDRESS3", "orderingAddress3", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDERING ADDRESS4", "orderingAddress4", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "ORDERING CITY", "orderingCity", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "ORDERING STATE", "orderingState", "POINTER", "0", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "ORDERING ZIP CODE", "orderingZipCode", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "COUNTY", "county", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "PROCUREMENT CONTACT PERSON", "procurementContactPerson", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR PHONE NUMBER", "vendorPhoneNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ACCOUNT NO.", "accountNo", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "GUARANTEED DELIVERY VENDOR?", "guaranteedDeliveryVendor", "SET_OF_CODES", "2", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "CONTRACT/BOA NUMBER", "contractBoaNumber", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LABOR SURPLUS AREA?", "laborSurplusArea", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.2", "BUSINESS TYPE (FPDS-88)", "businessTypeFpds88", "SET_OF_CODES", "2", "6", "", List.of("1:SMALL", "2:LARGE", "3:OTHER ENTITIES", "4:OUTSIDE U.S.", "5:FEDERAL GOVT. SOURCE"), true));
    list.add(new FileManDD.FieldSpec("8.3", "BUSINESS TYPE (FPDS)", "businessTypeFpds", "SET_OF_CODES", "2", "3", "", List.of("1:SMALL", "2:LARGE", "3:OUTSIDE U.S.", "4:OTHER ENTITIES"), true));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF OWNERSHIP (FY88)", "typeOfOwnershipFy88", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SOCIOECONOMIC GROUP (FPDS)", "socioeconomicGroupFpds", "MULTIPLE", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SPECIAL FACTORS", "specialFactors", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "AUSTIN DELETED?", "austinDeleted", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.5", "FEE VENDOR", "feeVendor", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "IS A SF129 ON FILE?", "isASf129OnFile", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14", "DATE OF SF129", "dateOfSf129", "DATE_FM", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "REPLACEMENT VENDOR", "replacementVendor", "POINTER", "9", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SERVICE/RETURN ADDRESS1", "serviceReturnAddress1", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "SERVICE/RETURN ADDRESS2", "serviceReturnAddress2", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.2", "SERVICE/RETURN ADDRESS3", "serviceReturnAddress3", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "SERVICE/RETURN ADDRESS4", "serviceReturnAddress4", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.4", "SERVICE/RETURN CITY", "serviceReturnCity", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "SERVICE/RETURN STATE", "serviceReturnState", "POINTER", "6", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.6", "SERVICE/RETURN ZIP CODE", "serviceReturnZipCode", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "SERVICE CONTACT PERSON", "serviceContactPerson", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "SERVICE PHONE NO.", "servicePhoneNo", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PAYMENT CONTACT PERSON", "paymentContactPerson", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "PAYMENT PHONE NO.", "paymentPhoneNo", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "PAYMENT ADDRESS1", "paymentAddress1", "STRING", "7", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.4", "PAYMENT ADDRESS2", "paymentAddress2", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "PAYMENT ADDRESS3", "paymentAddress3", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "PAYMENT ADDRESS4", "paymentAddress4", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.7", "PAYMENT CITY", "paymentCity", "STRING", "7", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.8", "PAYMENT STATE", "paymentState", "POINTER", "7", "8", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.9", "PAYMENT ZIP CODE", "paymentZipCode", "STRING", "7", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "CALM ID NUMBER", "calmIdNumber", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.2", "CALM STUB NAME", "calmStubName", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "DUN & BRADSTREET #", "dunBradstreet", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SYNONYM", "synonym", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMARKS", "remarks", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "BILLING ADDRESS1", "billingAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "BILLING ADDRESS2", "billingAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.3", "BILLING ADDRESS3", "billingAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.4", "BILLING CITY", "billingCity", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "BILLING STATE", "billingState", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.6", "BILLING ZIP CODE", "billingZipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.7", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DATE VENDOR CREATED", "dateVendorCreated", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATED BY", "createdBy", "POINTER", "10", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "INACTIVATED VENDOR", "inactivatedVendor", "SET_OF_CODES", "10", "5", "", List.of("1:INACTIVATED"), false));
    list.add(new FileManDD.FieldSpec("32", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "INACTIVATED BY", "inactivatedBy", "POINTER", "10", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FMS VENDOR CODE", "fmsVendorCode", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.5", "FMS VENDOR NAME", "fmsVendorName", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALT-ADDR-IND", "altAddrInd", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NON-RECURRING/RECURRING VENDOR", "nonRecurringRecurringVendor", "SET_OF_CODES", "3", "6", "", List.of("N:NON-RECURRING VENDOR", "R:RECURRING"), false));
    list.add(new FileManDD.FieldSpec("38", "TAX ID/SSN", "taxIdSsn", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SSN/TAX ID INDICATOR", "ssnTaxIdIndicator", "SET_OF_CODES", "3", "9", "", List.of("S:SOCIAL SECURITY NUMBER", "T:TAX IDENTIFICATION NUMBER"), false));
    list.add(new FileManDD.FieldSpec("40", "PAYMENT HOLD INDICATOR", "paymentHoldIndicator", "SET_OF_CODES", "3", "10", "", List.of("N:NO", "Y:YES", "C:CORRESPONDENCE"), false));
    list.add(new FileManDD.FieldSpec("41", "1099 VENDOR INDICATOR", "f41_1099VendorIndicator", "SET_OF_CODES", "3", "11", "", List.of("N:NO", "Y:YES"), true));
    list.add(new FileManDD.FieldSpec("42", "PENDING FLAG", "pendingFlag", "SET_OF_CODES", "3", "12", "", List.of("P:PENDING APPROVAL", "C:CONFIRMATION OF APPROVAL"), false));
    list.add(new FileManDD.FieldSpec("43", "CENTRAL REMIT", "centralRemit", "SET_OF_CODES", "3", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "VENDOR TYPE", "vendorType", "SET_OF_CODES", "3", "14", "", List.of("A:AGENT CASHIER", "C:COMMERCIAL", "E:EMPLOYEE", "F:FEDERAL GOVERNMENT", "G:GSA", "I:INDIVIDUALS-OTHER", "O:OTHER COUNTRIES", "R:COMMERCIAL-RECURRING PMTS", "U:UTILITY COMPANIES", "V:VETERANS", "K:CANTEEN"), true));
    list.add(new FileManDD.FieldSpec("45", "MTI ACTION", "mtiAction", "SET_OF_CODES", "3", "15", "", List.of("A:ADD", "F:ADD IFCAP ONLY", "C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("46", "FAX #", "fax", "STRING", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "UEI", "uei", "STRING", "3", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(79);
    addFields_440_0(list);
    return new FileManDD.FileSchema("440", "VENDOR", "^PRC(440,", List.copyOf(list));
  }

  private static void addFields_440_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STREET ADDR.1", "streetAddr1", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STREET ADDR.2", "streetAddr2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STREET ADDR.3", "streetAddr3", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CITY", "city", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "STATE", "state", "POINTER", "0", "6", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "ZIP CODE", "zipCode", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "DFN#", "dfn", "NUMBER", "99", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_440_2_0(list);
    return new FileManDD.FileSchema("440.2", "DIRECT DELIVERY PATIENTS", "^PRC(440.2,", List.copyOf(list));
  }

  private static void addFields_440_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SUPPLY WHSE. INDICATOR", "supplyWhseIndicator", "SET_OF_CODES", "0", "11", "", List.of("S:SUPPLY WAREHOUSE"), false));
    list.add(new FileManDD.FieldSpec(".06", "FEDERAL SOURCE", "federalSource", "POINTER", "2", "2", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "EDI VENDOR?", "ediVendor", "SET_OF_CODES", "3", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".4", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDERING ADDRESS1", "orderingAddress1", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ORDERING ADDRESS2", "orderingAddress2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDERING ADDRESS3", "orderingAddress3", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDERING ADDRESS4", "orderingAddress4", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "ORDERING CITY", "orderingCity", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "ORDERING STATE", "orderingState", "POINTER", "0", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "ORDERING ZIP CODE", "orderingZipCode", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "COUNTY", "county", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "PROCUREMENT CONTACT PERSON", "procurementContactPerson", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA P&C contact phone number", "vaPCContactPhoneNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ACCOUNT NO.", "accountNo", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "GUARANTEED DELIVERY VENDOR?", "guaranteedDeliveryVendor", "SET_OF_CODES", "2", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "CONTRACT NUMBER", "contractNumber", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LABOR SURPLUS AREA?", "laborSurplusArea", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.2", "BUSINESS TYPE (FPDS-88)", "businessTypeFpds88", "SET_OF_CODES", "2", "6", "", List.of("1:SMALL", "2:LARGE", "3:STATE/LOCAL/ED./NON-PROFIT", "4:OUTSIDE U.S.", "5:FEDERAL GOVT. SOURCE"), true));
    list.add(new FileManDD.FieldSpec("8.3", "BUSINESS TYPE (FPDS)", "businessTypeFpds", "SET_OF_CODES", "2", "3", "", List.of("1:SMALL", "2:LARGE", "3:OUTSIDE U.S.", "4:STATE/LOC/ED/NPF"), true));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF OWNERSHIP (FY88)", "typeOfOwnershipFy88", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SOCIOECONOMIC GROUP (FPDS)", "socioeconomicGroupFpds", "MULTIPLE", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SPECIAL FACTORS", "specialFactors", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "AUSTIN DELETED?", "austinDeleted", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.5", "FEE VENDOR", "feeVendor", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "IS A SF129 ON FILE?", "isASf129OnFile", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14", "DATE OF SF129", "dateOfSf129", "DATE_FM", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "REPLACEMENT VENDOR", "replacementVendor", "POINTER", "9", "1", "440.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SERVICE/RETURN ADDRESS1", "serviceReturnAddress1", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "SERVICE/RETURN ADDRESS2", "serviceReturnAddress2", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.2", "SERVICE/RETURN ADDRESS3", "serviceReturnAddress3", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "SERVICE/RETURN ADDRESS4", "serviceReturnAddress4", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.4", "SERVICE/RETURN CITY", "serviceReturnCity", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "SERVICE/RETURN STATE", "serviceReturnState", "POINTER", "6", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.6", "SERVICE/RETURN ZIP CODE", "serviceReturnZipCode", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "SERVICE CONTACT PERSON", "serviceContactPerson", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "SERVICE PHONE NO.", "servicePhoneNo", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PAYMENT CONTACT PERSON", "paymentContactPerson", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "PAYMENT PHONE NO.", "paymentPhoneNo", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "PAYMENT ADDRESS1", "paymentAddress1", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "PAYMENT ADDRESS2", "paymentAddress2", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "PAYMENT ADDRESS3", "paymentAddress3", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "PAYMENT ADDRESS4", "paymentAddress4", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.7", "PAYMENT CITY", "paymentCity", "STRING", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.8", "PAYMENT STATE", "paymentState", "POINTER", "7", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.9", "PAYMENT ZIP CODE", "paymentZipCode", "STRING", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CALM ID NUMBER", "calmIdNumber", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.2", "CALM STUB NAME", "calmStubName", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "DUN & BRADSTREET #", "dunBradstreet", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SYNONYM", "synonym", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMARKS", "remarks", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "BILLING ADDRESS1", "billingAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "BILLING ADDRESS2", "billingAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.3", "BILLING ADDRESS3", "billingAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.4", "BILLING CITY", "billingCity", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "BILLING STATE", "billingState", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.6", "BILLING ZIP CODE", "billingZipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.7", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DATE VENDOR CREATED", "dateVendorCreated", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATED BY", "createdBy", "POINTER", "10", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "INACTIVATED VENDOR", "inactivatedVendor", "SET_OF_CODES", "10", "5", "", List.of("1:INACTIVATED"), false));
    list.add(new FileManDD.FieldSpec("32", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "INACTIVATED BY", "inactivatedBy", "POINTER", "10", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FMS VENDOR CODE", "fmsVendorCode", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALT-ADDR-IND", "altAddrInd", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NON-RECURRING VENDOR", "nonRecurringVendor", "SET_OF_CODES", "3", "6", "", List.of("N:NON-RECURRING VENDOR"), false));
    list.add(new FileManDD.FieldSpec("38", "TAX ID/SSN", "taxIdSsn", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SSN/TAX ID INDICATOR", "ssnTaxIdIndicator", "SET_OF_CODES", "3", "9", "", List.of("S:SOCIAL SECURITY NUMBER", "T:TAX IDENTIFICATION NUMBER"), false));
    list.add(new FileManDD.FieldSpec("40", "PAYMENT HOLD INDICATOR", "paymentHoldIndicator", "SET_OF_CODES", "3", "10", "", List.of("N:NO", "Y:YES", "C:CORRESPONDENCE"), false));
    list.add(new FileManDD.FieldSpec("41", "1099 VENDOR INDICATOR", "f41_1099VendorIndicator", "SET_OF_CODES", "3", "11", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "PENDING FLAG", "pendingFlag", "SET_OF_CODES", "3", "12", "", List.of("P:PENDING APPROVAL", "C:CONFIRMATION OF APPROVAL"), false));
    list.add(new FileManDD.FieldSpec("43", "CENTRAL REMIT", "centralRemit", "SET_OF_CODES", "3", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "VENDOR TYPE", "vendorType", "SET_OF_CODES", "3", "14", "", List.of("A:AGENT CASHIER", "C:COMMERCIAL", "E:EMPLOYEE", "F:FEDERAL GOVERNMENT", "G:GSA", "I:INDIVIDUALS-OTHER", "O:OTHER COUNTRIES", "R:COMMERCIAL-RECURRING PMTS", "U:UTILITY COMPANIES"), false));
    list.add(new FileManDD.FieldSpec("45", "MTI ACTION", "mtiAction", "SET_OF_CODES", "3", "15", "", List.of("A:ADD", "F:ADD IFCAP ONLY", "C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("46", "FAX #", "fax", "STRING", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "FLAG", "flag", "SET_OF_CODES", "VRQ", "1", "", List.of("1:ADD", "2:CHANGE"), false));
    list.add(new FileManDD.FieldSpec("48", "VENDOR RECORD", "vendorRecord", "POINTER", "VRQ", "2", "440.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SITE", "site", "STRING", "VRQ", "3", "", List.of(), false));
  }

  private static void addFields_440_3_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("50", "FLAG AR", "flagAr", "SET_OF_CODES", "AR", "1", "", List.of("1:ADD", "2:CHANGE"), false));
    list.add(new FileManDD.FieldSpec("51", "VENDOR RECORD - AR", "vendorRecordAr", "POINTER", "AR", "2", "440.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "SITE AR", "siteAr", "STRING", "AR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "OK", "ok", "SET_OF_CODES", "AR", "4", "", List.of("OK:OK", "GOOD:GOOD"), false));
    list.add(new FileManDD.FieldSpec("54", "SENT", "sent", "SET_OF_CODES", "AR", "5", "", List.of("SENT:SENT"), false));
    list.add(new FileManDD.FieldSpec("55", "UEI", "uei", "STRING", "3", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(86);
    addFields_440_3_0(list);
    addFields_440_3_1(list);
    return new FileManDD.FileSchema("440.3", "VENDOR EDIT", "^PRC(440.3,", List.copyOf(list));
  }

  private static void addFields_440_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ID NUMBER", "idNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "DUNS NO.", "dunsNo", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_440_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_440_4_0(list);
    return new FileManDD.FileSchema("440.4", "MANUFACTURER", "^PRC(440.4,", List.copyOf(list));
  }

  private static void addFields_440_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXPANDED NAME", "expandedName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_440_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_440_45_0(list);
    return new FileManDD.FileSchema("440.45", "SOURCE MFG/STOCK NUMBER", "^PRC(440.45,", List.copyOf(list));
  }

  private static void addFields_440_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PURCHASE CARD NUMBER", "purchaseCardNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FUND CONTROL POINT", "fundControlPoint", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COST CENTER", "costCenter", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "BUDGET OBJECT CODE", "budgetObjectCode", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PC USER SINGLE PURCHASE LIMIT", "pcUserSinglePurchaseLimit", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MONTHLY PURCHASE LIMIT", "monthlyPurchaseLimit", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DELIVERY LOCATION", "deliveryLocation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CARD HOLDER", "cardHolder", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "APPROVING OFFICIAL", "approvingOfficial", "POINTER", "0", "9", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "ALTERNATE APPROVING OFFICIAL", "alternateApprovingOfficial", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PURCHASE CARD NAME", "purchaseCardName", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "SURROGATE USER", "surrogateUser", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MONTHLY PURCHASES", "monthlyPurchases", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INACTIVATE CARD?", "inactivateCard", "SET_OF_CODES", "2", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "STATION NUMBER", "stationNumber", "POINTER", "2", "3", "411", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "EXPIRATION DATE", "expirationDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "E REPLACED CARD NUMBER", "eReplacedCardNumber", "STRING", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "E CARD HOLDER NAME", "eCardHolderName", "STRING", "50", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "E STATION NUMBER", "eStationNumber", "STRING", "50", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "E VALID DATE", "eValidDate", "STRING", "50", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "E FUND CODE", "eFundCode", "STRING", "50", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "E ACC CODE", "eAccCode", "STRING", "50", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "E COST CENTER", "eCostCenter", "STRING", "50", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "E BOC", "eBoc", "STRING", "50", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "E EXPIRATION DATE", "eExpirationDate", "STRING", "50", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "E CHARGE CARD NUMBER", "eChargeCardNumber", "STRING", "50", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "E SINGLE PURCHASE LIMIT", "eSinglePurchaseLimit", "STRING", "50", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "E MONTHLY PURCHASE LIMIT", "eMonthlyPurchaseLimit", "STRING", "50", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "R FUND CONTROL POINT", "rFundControlPoint", "STRING", "50", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "STATUS", "status", "SET_OF_CODES", "70", "1", "", List.of("E:EXCEPTION", "P:POSTED"), false));
    list.add(new FileManDD.FieldSpec("71", "STATUS DATE", "statusDate", "DATE_FM", "70", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_440_5_0(list);
    return new FileManDD.FileSchema("440.5", "PURCHASE CARD INFORMATION", "^PRC(440.5,", List.copyOf(list));
  }

  private static void addFields_440_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORACLE DOCUMENT ID", "oracleDocumentId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BATCH NUMBER", "batchNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LINE NUMBER", "lineNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CREDIT CARD NUMBER", "creditCardNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BANK'S VENDOR ID", "bankSVendorId", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATEMENT DATE", "statementDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATION NUMBER", "stationNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PURCHASE DATE", "purchaseDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TXN REFERENCE #", "txnReference", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "BBFY", "bbfy", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EBFY", "ebfy", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACCOUNTING PERIOD", "accountingPeriod", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AMOUNT", "amount", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FISCAL YEAR", "fiscalYear", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATUS", "status", "SET_OF_CODES", "0", "16", "", List.of("R:RECONCILED", "N:NONE", "D:DISPUTED"), false));
    list.add(new FileManDD.FieldSpec("16", "CARD HOLDER", "cardHolder", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ET CODE SHEET RI", "etCodeSheetRi", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "COMMITTED AMOUNT", "committedAmount", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "OLD PO STATUS CODE", "oldPoStatusCode", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "VENDOR PURCHASE ORDER", "vendorPurchaseOrder", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FUND CODE", "fundCode", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ACC CODE", "accCode", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "COST CENTER", "costCenter", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BOC", "boc", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "APPROVING OFFICE", "approvingOffice", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "APPROVAL DATE", "approvalDate", "DATE_FM", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "APPROVING OFFICIAL", "approvingOfficial", "POINTER", "5", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "MERCHANT NAME", "merchantName", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "MERCHANT ADDRESS 1", "merchantAddress1", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "MERCHANT ADDRESS 2", "merchantAddress2", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MERCHANT CITY", "merchantCity", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MERCHANT STATE", "merchantState", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "MERCHANT ZIP", "merchantZip", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PURCHASE ORDER", "purchaseOrder", "POINTER", "1", "1", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "RECEIVING REQUIRED", "receivingRequired", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("43", "COMPLETE ORDER RECEIVED", "completeOrderReceived", "SET_OF_CODES", "1", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("44", "FINAL CHARGE", "finalCharge", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("45", "RECONCILE USER", "reconcileUser", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "RECONCILE DATE", "reconcileDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "CHARGE RECEIVING DATE", "chargeReceivingDate", "DATE_FM", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(41);
    addFields_440_6_0(list);
    return new FileManDD.FileSchema("440.6", "PURCHASE CARD ORDER RECONCILE", "^PRCH(440.6,", List.copyOf(list));
  }

  private static void addFields_440_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMPILING DATE", "compilingDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FMS DOCUMENT COMPILE DATE", "fmsDocumentCompileDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DOCUMENT AMOUNT", "documentAmount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DOCUMENT COUNTER", "documentCounter", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EDIT DATE", "editDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FMS DOCUMENT ID", "fmsDocumentId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DOCUMENT LINE", "documentLine", "MULTIPLE", "50", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_440_7_0(list);
    return new FileManDD.FileSchema("440.7", "MONTHLY ACCRUAL", "^PRCH(440.7,", List.copyOf(list));
  }

  private static void addFields_440_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AFC TRANSMISSION FILE ID", "afcTransmissionFileId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECEIVED TIME", "receivedTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "POSTING START TIME", "postingStartTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POSTING END TIME", "postingEndTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AFC CHARGE COUNT", "afcChargeCount", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "IFCAP CHARGE COUNT", "ifcapChargeCount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOG DATE", "logDate", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_440_8_0(list);
    return new FileManDD.FileSchema("440.8", "PRCH AFC CHARGE TRANSMISSION LOG", "^PRCH(440.8,", List.copyOf(list));
  }

  private static void addFields_441_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "CASE CART/TRAY/INSTRUMENT KIT", "caseCartTrayInstrumentKit", "SET_OF_CODES", "0", "6", "", List.of("P:PURCHASEABLE", "S:CASE CART/TRAY/INSTRUMENT KIT"), false));
    list.add(new FileManDD.FieldSpec(".08", "SYNONYM", "synonym", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FCP", "fcp", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FSC", "fsc", "POINTER", "0", "3", "441.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INC", "inc", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NSN", "nsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "NSN VERIFIED", "nsnVerified", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VENDOR", "vendor", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HAZARDOUS MATERIAL", "hazardousMaterial", "SET_OF_CODES", "0", "14", "", List.of("HM:HAZARDOUS MATERIAL"), false));
    list.add(new FileManDD.FieldSpec("9", "LAST VENDOR ORDERED", "lastVendorOrdered", "POINTER", "0", "4", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MANDATORY SOURCE", "mandatorySource", "POINTER", "0", "8", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "BOC", "boc", "POINTER", "0", "10", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SET/PACK ASSEMBLED BY", "setPackAssembledBy", "POINTER", "0", "7", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE ITEM CREATED", "dateItemCreated", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CREATED BY", "createdBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "INACTIVATED ITEM?", "inactivatedItem", "SET_OF_CODES", "3", "1", "", List.of("1:INACTIVATED"), false));
    list.add(new FileManDD.FieldSpec("16.5", "REPLACEMENT ITEM", "replacementItem", "POINTER", "3", "4", "441", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INACTIVATED BY", "inactivatedBy", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MFG PART NO.", "mfgPartNo", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "SOURCE MFG PART NO.", "sourceMfgPartNo", "POINTER", "3", "13", "440.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FOOD GROUP", "foodGroup", "SET_OF_CODES", "3", "7", "", List.of("1:Meat, Fish, Poultry, Eggs & Convenience Entrees", "2:Milk, Milk Products", "3:Fruits, Vegetables", "4:Bread, Flour, Cereal, etc.", "5:Commercial Nutritional Products, Tube feedings & supplements", "6:Miscellaneous, Foods"), true));
    list.add(new FileManDD.FieldSpec("21", "SKU", "sku", "POINTER", "3", "8", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DRUG TYPE CODE", "drugTypeCode", "SET_OF_CODES", "3", "9", "", List.of("A:NARCOTIC", "L:CONTROLLED SUBSTANCE", "D:OTHER DRUGS"), true));
    list.add(new FileManDD.FieldSpec("23", "REUSABLE ITEM", "reusableItem", "SET_OF_CODES", "0", "13", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("24", "SIC CODE", "sicCode", "POINTER", "3", "10", "444.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MANUFACTURER", "manufacturer", "POINTER", "3", "12", "440.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PRE_NIF LONG DESCRIPTION", "preNifLongDescription", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "NIF ITEM NUMBER", "nifItemNumber", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PRE_NIF SHORT DESCRIPTION", "preNifShortDescription", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "DATE UPDATED BY NIF", "dateUpdatedByNif", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "NIF UPDATE DATE", "nifUpdateDate", "DATE_FM", "3", "14", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_441() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_441_0(list);
    return new FileManDD.FileSchema("441", "ITEM MASTER", "^PRC(441,", List.copyOf(list));
  }

  private static void addFields_441_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATED DESCRIPTION", "abbreviatedDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GROUP", "group", "POINTER", "0", "3", "441.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMMODITY CODE", "commodityCode", "SET_OF_CODES", "0", "4", "", List.of("1:Drugs", "2:Other Medical", "3:General", "6:Fuel", "8:Subsistence", "9:Unposted Building Supplies", "D:Deleted Code"), false));
    list.add(new FileManDD.FieldSpec("5", "DLA ADDRESS", "dlaAddress", "POINTER", "0", "5", "423.9", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_441_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_441_2_0(list);
    return new FileManDD.FileSchema("441.2", "FEDERAL SUPPLY CLASSIFICATION", "^PRC(441.2,", List.copyOf(list));
  }

  private static void addFields_441_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_441_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_441_3_0(list);
    return new FileManDD.FileSchema("441.3", "FSC GROUP TITLES", "^PRC(441.3,", List.copyOf(list));
  }

  private static void addFields_441_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCREENING CODE", "screeningCode", "SET_OF_CODES", "0", "2", "", List.of("M:MEDIA & STATUS CODE", "D:DEMAND CODE", "P:PRIORITY CODE", "A:ADVICE CODE", "R:ROUTING IDENTIFIER CODE", "S:SOURCE DEVIATION CODE"), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_441_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_441_4_0(list);
    return new FileManDD.FileSchema("441.4", "DLA/LOG CODES", "^PRCD(441.4,", List.copyOf(list));
  }

  private static void addFields_441_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE LINE", "routineLine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMEND. LINE1", "amendLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AMEND. LINE2", "amendLine2", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_441_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_441_6_0(list);
    return new FileManDD.FileSchema("441.6", "TYPE OF REQUISITION AMENDMENT", "^PRCD(441.6,", List.copyOf(list));
  }

  private static void addFields_441_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER NUMBER (PAT)", "orderNumberPat", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LOCATION FOR DELIVERY", "locationForDelivery", "POINTER", "0", "4", "410.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "QTY TO BE DELIVERED", "qtyToBeDelivered", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DELETE FLAG", "deleteFlag", "SET_OF_CODES", "0", "6", "", List.of("D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("6", "PERMANENT ENTRY", "permanentEntry", "POINTER", "0", "7", "442.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_441_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_441_7_0(list);
    return new FileManDD.FileSchema("441.7", "AMENDMENTS TO DELIVERY SCHEDULES", "^PRC(441.7,", List.copyOf(list));
  }

  private static void addFields_442_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "METHOD OF PROCESSING", "methodOfProcessing", "POINTER", "0", "2", "442.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SPECIAL FUND CONTROL POINT", "specialFundControlPoint", "SET_OF_CODES", "0", "19", "", List.of("1:GENERAL POST FUNDS", "2:SUPPLY FUND", "3:CASCA", "4:CANTEEN"), false));
    list.add(new FileManDD.FieldSpec(".04", "INVOICE ADDRESS", "invoiceAddress", "STRING", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "2237 REFERENCE NUMBER", "f_05_2237ReferenceNumber", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PRIORITY OF 2237", "priorityOf2237", "SET_OF_CODES", "1", "9", "", List.of("EM:EMERGENCY", "SP:SPECIAL", "ST:STANDARD"), false));
    list.add(new FileManDD.FieldSpec(".07", "PRIMARY 2237", "primary2237", "POINTER", "0", "12", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ESTIMATED ORDER?", "estimatedOrder", "SET_OF_CODES", "7", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "DEPOT VOUCHER NO.", "depotVoucherNo", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "P.O. DATE", "pODate", "DATE_FM", "1", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "EMERGENCY ORDER?", "emergencyOrder", "SET_OF_CODES", "1", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "LOCAL PROCUREMENT REASON CODE", "localProcurementReasonCode", "POINTER", "1", "19", "443.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "EXPENDABLE/NONEXPENDABLE", "expendableNonexpendable", "SET_OF_CODES", "1", "18", "", List.of("E:EXPENDABLE", "N:NON-EXPENDABLE"), true));
    list.add(new FileManDD.FieldSpec(".5", "SUPPLY STATUS", "supplyStatus", "POINTER", "7", "1", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "PARTIAL", "partial", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "SUPPLY STATUS ORDER", "supplyStatusOrder", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "FISCAL STATUS ORDER", "fiscalStatusOrder", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FCP", "fcp", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.4", "APPROPRIATION", "appropriation", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COST CENTER", "costCenter", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.4", "OBLIGATION DATA", "obligationData", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBACCOUNT1", "subaccount1", "POINTER", "0", "6", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "SUBAMOUNT1", "subamount1", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUBACCOUNT2", "subaccount2", "POINTER", "0", "8", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "SUBAMOUNT2", "subamount2", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR", "vendor", "POINTER", "1", "1", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.1", "DEBTOR", "debtor", "POINTER", "1", "16", "412", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "REQUESTING SERVICE", "requestingService", "POINTER", "1", "2", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.3", "DIRECT DELIVERY PATIENT", "directDeliveryPatient", "POINTER", "1", "12", "440.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "SHIP TO", "shipTo", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "DELIVERY LOCATION", "deliveryLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "DELIVERY LOCATIONS/DATES", "deliveryLocationsDates", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VERBAL PURCHASE ORDER (Y/N)", "verbalPurchaseOrderYN", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("6.2", "CONFIRMATION COPY (Y/N)", "confirmationCopyYN", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("6.4", "F.O.B. POINT", "fOBPoint", "SET_OF_CODES", "1", "6", "", List.of("D:DESTINATION", "O:ORIGIN"), false));
    list.add(new FileManDD.FieldSpec("6.9", "ORIGINAL DELIVERY DATE", "originalDeliveryDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.2", "ESTIMATED COST", "estimatedCost", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE CODE", "sourceCode", "POINTER", "1", "7", "420.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "ASTR. FOR SOURCE CODE", "astrForSourceCode", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "PROPOSAL", "proposal", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "PURCHASE METHOD", "purchaseMethod", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "PROMPT PAYMENT TERMS", "promptPaymentTerms", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EST. SHIPPING AND/OR HANDLING", "estShippingAndOrHandling", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "EST. SHIPPING BOC", "estShippingBoc", "STRING", "23", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13.1", "EST. SHIPPING LINE ITEM NO.", "estShippingLineItemNo", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "GOV'T B/L NO.", "govTBLNo", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "SHIP VIA", "shipVia", "STRING", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "GBL P.O.NUMBER", "gblPONumber", "STRING", "12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DISCOUNT", "discount", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LINE ITEM COUNT", "lineItemCount", "NUMBER", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "PA/PPM/AUTHORIZED BUYER", "paPpmAuthorizedBuyer", "POINTER", "1", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("16.5", "VALIDATION CODE", "validationCode", "STRING", "12", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16.7", "VALIDATION VERSION", "validationVersion", "NUMBER", "12", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ESIG CODE", "esigCode", "STRING", "12", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PO PRINTED TIME", "poPrintedTime", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "EDI MESSAGE NO.", "ediMessageNo", "NUMBER", "12", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.6", "NEED SPECIAL HANDLING?", "needSpecialHandling", "SET_OF_CODES", "12", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("18.7", "TYPE OF SPECIAL HANDLING", "typeOfSpecialHandling", "POINTER", "12", "14", "443.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "AGENT ASSIGNED P.O.", "agentAssignedPO", "POINTER", "12", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DATE P.O. ASSIGNED", "datePOAssigned", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COMMENTS", "comments", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MONTH", "month", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "QUARTER", "quarter", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LAST DIGIT OF FISCAL YEAR", "lastDigitOfFiscalYear", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ADMINISTRATIVE CERTIFICATIONS", "administrativeCertifications", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REMARKS", "remarks", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BBFY", "bbfy", "DATE_FM", "23", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "OLD PO RECORD", "oldPoRecord", "POINTER", "23", "3", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NEW PO RECORD", "newPoRecord", "POINTER", "23", "4", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "END DATE FOR SERVICE ORDER", "endDateForServiceOrder", "DATE_FM", "23", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUTO ACCRUE", "autoAccrue", "SET_OF_CODES", "23", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "SUBSTATION", "substation", "POINTER", "23", "7", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AMOUNT", "amount", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ITEM", "item", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BOC", "boc", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "RFQ NBR", "rfqNbr", "STRING", "21", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DISPUTED", "disputed", "SET_OF_CODES", "23", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "PURCHASE CARD NUMBER", "purchaseCardNumber", "POINTER", "23", "8", "440.5", List.of(), true));
  }

  private static void addFields_442_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("47", "DELIVERY ORDER", "deliveryOrder", "SET_OF_CODES", "23", "10", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "TYPE OF ORDER", "typeOfOrder", "SET_OF_CODES", "23", "11", "", List.of("D:DELIVERY ORDER", "P:DETAILED PURCHASE CARD ORDER", "S:SIMPLIFED PURCHASE CARD ORDER"), false));
    list.add(new FileManDD.FieldSpec("50", "AMENDMENT", "amendment", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SORT GROUP", "sortGroup", "POINTER", "23", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CLASSIFICATION OF REQUEST", "classificationOfRequest", "POINTER", "23", "12", "410.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PCDO VENDOR", "pcdoVendor", "POINTER", "23", "14", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "RECEIVING REQUIRED?", "receivingRequired", "SET_OF_CODES", "23", "15", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("55", "PURCHASE CARD EXT. NO.", "purchaseCardExtNo", "STRING", "23", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PURCHASE CARD USER", "purchaseCardUser", "POINTER", "23", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "APPROVE RECONCILIATION USER", "approveReconciliationUser", "POINTER", "23", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "DATE RECONCILED", "dateReconciled", "DATE_FM", "23", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PURCHASE COST", "purchaseCost", "NUMBER", "23", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("61", "PURCHASE CARD HOLDER", "purchaseCardHolder", "POINTER", "23", "22", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PCDO 2237", "pcdo2237", "POINTER", "23", "23", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PROCESSING REQUIRED IN FISCAL", "processingRequiredInFiscal", "SET_OF_CODES", "24", "1", "", List.of("1:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "FREE TEXT VENDOR", "freeTextVendor", "STRING", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "INTERFACE PACKAGE PREFIX", "interfacePackagePrefix", "STRING", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DEPARTMENT NUMBER", "departmentNumber", "STRING", "17", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("71", "DOCUMENT IDENTIFIER CODE", "documentIdentifierCode", "STRING", "17", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("72", "ROUTING INDENTIFIER CODE", "routingIndentifierCode", "POINTER", "17", "3", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("72.4", "ACTIVITY ADDRESS CODE", "activityAddressCode", "STRING", "17", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DEPT.DESIGNATION (DEMAND CODE)", "deptDesignationDemandCode", "POINTER", "17", "4", "441.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("73.4", "SPECIAL CODE", "specialCode", "STRING", "17", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "SIGNAL CODE", "signalCode", "STRING", "17", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "FUND CODE", "fundCode", "STRING", "17", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("76", "DISTRIBUTION CODE (OPTIONAL)", "distributionCodeOptional", "STRING", "17", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "PROJECT CODE", "projectCode", "STRING", "17", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "PRIORITY CODE", "priorityCode", "POINTER", "17", "9", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("79", "ADVICE CODE", "adviceCode", "POINTER", "17", "10", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("80", "MEDIA & STATUS CODE", "mediaStatusCode", "POINTER", "17", "11", "441.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("81", "*SUPPLEMENTARY ADDRESS", "supplementaryAddress", "STRING", "17", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("82", "*SOURCE DEVIATION CODE", "sourceDeviationCode", "SET_OF_CODES", "17", "13", "", List.of("1:NOT AVAILABLE FROM MANDATORY SOURCE", "2:OUT OF STOCK-GSA/DEPOT", "3:EMERGENCY ORDER", "4:CANNOT MEET MINIMUM QTY", "5:QIR PENDING", "6:SHARED PROCUREMENT", "7:NONCONTRACT SOURCE,LOWER PRICE"), false));
    list.add(new FileManDD.FieldSpec("83", "REASON CODE", "reasonCode", "SET_OF_CODES", "17", "14", "", List.of("1:REGULAR", "2:RESUBMISSION OF REJECTS", "3:CALM BYPASS"), true));
    list.add(new FileManDD.FieldSpec("84", "*PAYABLE CODE", "payableCode", "SET_OF_CODES", "17", "15", "", List.of("A:REGULAR POSTED", "B:IMPREST FUND", "J:DONATED"), true));
    list.add(new FileManDD.FieldSpec("91", "TOTAL AMOUNT", "totalAmount", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "NET AMOUNT", "netAmount", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "LIQUIDATED AMOUNT", "liquidatedAmount", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "ACTUAL 1358 BALANCE", "actual1358Balance", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "FISCAL 1358 BALANCE", "fiscal1358Balance", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "ESTIMATED 1358 BALANCE", "estimated1358Balance", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96.5", "CONVERTED 1358", "converted1358", "SET_OF_CODES", "8", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("96.6", "AUTH. AMOUNT REMAINING", "authAmountRemaining", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96.7", "BULLETIN SENT", "bulletinSent", "SET_OF_CODES", "8", "6", "", List.of("1:SENT", "0:CLEAR SENT"), false));
    list.add(new FileManDD.FieldSpec("97", "PROMPT PAY TYPE", "promptPayType", "SET_OF_CODES", "12", "15", "", List.of("A:NORMAL", "C:CONTRACT", "D:DAIRY", "E:EXEMPT", "F:PROGRESS", "M:MEAT", "P:PRODUCE", "V:PRIME VENDOR", "X:MONEY MANAGEMENT EXEMPT - NORMAL"), true));
    list.add(new FileManDD.FieldSpec("101", "PAYABLE CODE", "payableCode2", "SET_OF_CODES", "18", "2", "", List.of("A:REGULAR POSTED", "B:IMPREST FUNDS", "J:DONATED"), false));
    list.add(new FileManDD.FieldSpec("102", "DOCUMENT IDENTIFIER/COMMON NO.", "documentIdentifierCommonNo", "STRING", "18", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.4", "REQUISITION NO.(SUPPLY)", "requisitionNoSupply", "STRING", "18", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102.5", "ISSUE VOUCHER NO.(SUPPLY)", "issueVoucherNoSupply", "STRING", "18", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.6", "ISSUE VOUCHER NO.(FISCAL)", "issueVoucherNoFiscal", "STRING", "18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "LOG BATCH NO.(ACQUISITIONS)", "logBatchNoAcquisitions", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.5", "LOG ACQ.CODE SHEETS DONE?", "logAcqCodeSheetsDone", "SET_OF_CODES", "18", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("104", "LOG CODE SHEETS SENT BY", "logCodeSheetsSentBy", "POINTER", "18", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "LOG CODE SH. VALIDATION CODE", "logCodeShValidationCode", "STRING", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.5", "LOG CS VALIDATION VERSION", "logCsValidationVersion", "NUMBER", "18", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.7", "LOG CS ESIG CODE", "logCsEsigCode", "STRING", "18", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "DATE SIGNED", "dateSigned", "DATE_FM", "18", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.4", "SUPPLY FUND ORDER OBLIGATED?", "supplyFundOrderObligated", "SET_OF_CODES", "18", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "RELEASING FACILITY NUMBER", "releasingFacilityNumber", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "CASCA PROJECT NO.", "cascaProjectNo", "STRING", "18", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CASCA TRANS TYPE", "cascaTransType", "STRING", "18", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "ISMS ORDER NO.", "ismsOrderNo", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ISMS BATCH NO.", "ismsBatchNo", "STRING", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "ISMS CODE SHEETS DONE?", "ismsCodeSheetsDone", "SET_OF_CODES", "21", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("113", "ISMS CODE SHEETS SENT BY", "ismsCodeSheetsSentBy", "POINTER", "21", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ISMS CODE SH. VALIDATION CODE", "ismsCodeShValidationCode", "STRING", "21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.5", "ISMS VALIDATION VERSION", "ismsValidationVersion", "NUMBER", "21", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.7", "ISMS ESIG CODE", "ismsEsigCode", "STRING", "21", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "ISMS DATE SIGNED", "ismsDateSigned", "DATE_FM", "21", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "DO YOU WANT TO SEND THIS EDI?", "doYouWantToSendThisEdi", "SET_OF_CODES", "12", "16", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("117", "REASON NOT COMPETED", "reasonNotCompeted", "POINTER", "25", "1", "420.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "NUMBER OF OFFERS", "numberOfOffers", "NUMBER", "25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "PRE AWARD SYNOPSIS", "preAwardSynopsis", "SET_OF_CODES", "25", "3", "", List.of("Y:ORDER SUBMITTED TO FED. BUS. OPS.", "N:ORDER NOT SUBMITTED TO FED. BUS. OPS."), false));
    list.add(new FileManDD.FieldSpec("120", "ALTERNATIVE ADVERTISING", "alternativeAdvertising", "SET_OF_CODES", "25", "4", "", List.of("Y:ALTERNATIVE ADVERTISING USED", "N:NO ATERNATIVE ADVERTISING USED"), false));
    list.add(new FileManDD.FieldSpec("121", "SOLICITATION PROCEDURE", "solicitationProcedure", "POINTER", "25", "5", "420.52", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "EVALUATED PREFERENCE", "evaluatedPreference", "POINTER", "25", "6", "420.54", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "FUNDING AGENCY CODE", "fundingAgencyCode", "STRING", "25", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "FUNDING AGENCY OFFICE CODE", "fundingAgencyOfficeCode", "STRING", "25", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "MULTIYEAR", "multiyear", "SET_OF_CODES", "25", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("126", "EPA DESIGNATED PRODUCT", "epaDesignatedProduct", "POINTER", "25", "10", "420.55", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "CONTRACT BUNDLING", "contractBundling", "SET_OF_CODES", "25", "11", "", List.of("A:BUNDLING WAS MISSION CRITICAL", "B:BUNDLING BASED ON A-76", "C:REQS. BUNDLED BY OTHER REASONS", "D:NOT BUNDLED"), false));
  }

  private static void addFields_442_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("128", "EXTENT COMPETED", "extentCompeted", "POINTER", "25", "12", "420.53", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "PERF. BASED SERVICE CONTRACT", "perfBasedServiceContract", "SET_OF_CODES", "25", "13", "", List.of("NA:THIS IS NOT A SERVICE CONTRACT", "Y:FOR THIS CONTRACT 50% OR MORE IS PERF. BASED", "N:FOR THIS CONTRACT 50% OR LESS IS PERF. BASED"), false));
    list.add(new FileManDD.FieldSpec("130", "CLINGER COHEN", "clingerCohen", "SET_OF_CODES", "25", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("131", "PLACE OF PERF. THIS STATION?", "placeOfPerfThisStation", "SET_OF_CODES", "25", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("132", "PLACE OF PERFORMANCE", "placeOfPerformance", "STRING", "25", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "SEND TO FPDS?", "sendToFpds", "SET_OF_CODES", "25", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("500.01", "BILL #", "bill", "STRING", "AR", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("501", "CERTIFIED P.O.", "certifiedPO", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_442() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(168);
    addFields_442_0(list);
    addFields_442_1(list);
    addFields_442_2(list);
    return new FileManDD.FileSchema("442", "PROCUREMENT & ACCOUNTING TRANSACTIONS", "^PRC(442,", List.copyOf(list));
  }

  private static void addFields_442_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE LINE", "routineLine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMEND. LINE1", "amendLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AMEND. LINE2", "amendLine2", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_442_2_0(list);
    return new FileManDD.FileSchema("442.2", "TYPE OF AMENDMENT", "^PRCD(442.2,", List.copyOf(list));
  }

  private static void addFields_442_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUPPLY STATUS ORDER", "supplyStatusOrder", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FISCAL STATUS ORDER", "fiscalStatusOrder", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_442_3_0(list);
    return new FileManDD.FileSchema("442.3", "PURCHASE ORDER STATUS", "^PRCD(442.3,", List.copyOf(list));
  }

  private static void addFields_442_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_442_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_442_4_0(list);
    return new FileManDD.FileSchema("442.4", "PURCHASE AUTHORITY", "^PRC(442.4,", List.copyOf(list));
  }

  private static void addFields_442_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PROCESSING CONTROL", "processingControl", "SET_OF_CODES", "0", "5", "", List.of("1:PAYMENT PROCESSING", "2:DOCUMENT PROCESSING"), false));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ORDER", "order", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "REC RPT REQUIRED", "recRptRequired", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_442_5_0(list);
    return new FileManDD.FileSchema("442.5", "PAT TYPE", "^PRCD(442.5,", List.copyOf(list));
  }

  private static void addFields_442_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMMON NUMBERING SERIES", "commonNumberingSeries", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOWER BOUND", "lowerBound", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UPPER BOUND", "upperBound", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "NEXT NUMBER", "nextNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USING SECTION", "usingSection", "SET_OF_CODES", "0", "5", "", List.of("1:PERSONAL PROPERTY", "2:PURCHASING & CONTRACTING", "3:IMPREST FUNDS CLERK", "4:ACCOUNTING TECHNICIAN", "5:ACCOUNTS RECEIVABLE", "6:PC AUTHORIZED BUYER", "7:DO AUTHORIZED BUYER"), false));
    list.add(new FileManDD.FieldSpec("5", "FISCAL YEAR", "fiscalYear", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_442_6_0(list);
    return new FileManDD.FileSchema("442.6", "PAT NUMBER", "^PRC(442.6,", List.copyOf(list));
  }

  private static void addFields_442_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_442_7_0(list);
    return new FileManDD.FileSchema("442.7", "ADMINISTRATIVE CERTIFICATIONS", "^PRC(442.7,", List.copyOf(list));
  }

  private static void addFields_442_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER NUMBER (PAT)", "orderNumberPat", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LOCATION FOR DELIVERY", "locationForDelivery", "POINTER", "0", "4", "410.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "QUANTITY TO BE DELIVERED", "quantityToBeDelivered", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DELETE FLAG", "deleteFlag", "SET_OF_CODES", "0", "6", "", List.of("D:DELETE"), false));
  }

  private static FileManDD.FileSchema buildSchema_442_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_442_8_0(list);
    return new FileManDD.FileSchema("442.8", "DELIVERY SCHEDULE (ORDER)", "^PRC(442.8,", List.copyOf(list));
  }

  private static void addFields_442_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "POINTER", "0", "2", "442", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PLACED ON LIST BY", "placedOnListBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IS THIS A RETRANSMISSION", "isThisARetransmission", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "LOCAL MAILMAN MESSAGE #", "localMailmanMessage", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE CREATED", "messageCreated", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "VALIDATION VERSION", "validationVersion", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACCOUNTING PERIOD", "accountingPeriod", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_442_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_442_9_0(list);
    return new FileManDD.FileSchema("442.9", "ELEC RECEIVING REPORT BATCH", "^PRC(442.9,", List.copyOf(list));
  }

  private static void addFields_443_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "2237 TRANSACTION NUMBER", "f_01_2237TransactionNumber", "POINTER", "0", "1", "410", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "CURRENT STATUS", "currentStatus", "POINTER", "0", "7", "442.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCOUNTABLE OFFICER", "accountableOfficer", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VALIDATION CODE", "validationCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "VALIDATION VERSION", "validationVersion", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "ESIG CODE", "esigCode", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ESIG DATE/TIME", "esigDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE SIGNED BY SERVICE", "dateSignedByService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "DATE REQUIRED BY SVC", "dateRequiredBySvc", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PURCHASING AGENT", "purchasingAgent", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DATE ASSIGNED TO PA", "dateAssignedToPa", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CP FUND STATUS", "cpFundStatus", "SET_OF_CODES", "0", "8", "", List.of("1:INSUFFICIENT FUNDS"), false));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF REQUEST", "typeOfRequest", "SET_OF_CODES", "0", "9", "", List.of("1:UNPOSTED", "2:POSTED", "3:SERVICE", "4:BULK SALE", "5:NX POSTED"), true));
    list.add(new FileManDD.FieldSpec("10", "SOURCE OF REQUEST", "sourceOfRequest", "SET_OF_CODES", "0", "10", "", List.of("1:VA STOCK", "2:GSA/DLA STOCK", "3:EXCESS", "4:NOT AVAILABLE FROM ANY OF THESE SOURCES"), true));
    list.add(new FileManDD.FieldSpec("11", "INVENTORY/DISTRIBUTION POINT", "inventoryDistributionPoint", "POINTER", "0", "11", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REMARK", "remark", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EXPENDABLE/NONEXPENDABLE", "expendableNonexpendable", "SET_OF_CODES", "0", "12", "", List.of("E:EXPENDABLE", "N:NON-EXPENDABLE"), true));
  }

  private static FileManDD.FileSchema buildSchema_443() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_443_0(list);
    return new FileManDD.FileSchema("443", "REQUEST WORKSHEET", "^PRC(443,", List.copyOf(list));
  }

  private static void addFields_443_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD NUMBER", "recordNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ROUTINE ENTRY POINT", "routineEntryPoint", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE NAME", "routineName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VARIABLE STRING", "variableString", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_443_1_0(list);
    return new FileManDD.FileSchema("443.1", "IFCAP PURGEMASTER WORKLIST", "^PRC(443.1,", List.copyOf(list));
  }

  private static void addFields_443_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID NUMBER", "idNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DAILY STOP TIME", "dailyStopTime", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "RUN ALL DAY SATURDAY?", "runAllDaySaturday", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "RUN ALL DAY SUNDAY?", "runAllDaySunday", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "RUN ALL DAY ON HOLIDAYS?", "runAllDayOnHolidays", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "VOLUME SET:CPU", "volumeSetCpu", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_443_2_0(list);
    return new FileManDD.FileSchema("443.2", "IFCAP PURGE PARAMETERS", "^PRC(443.2,", List.copyOf(list));
  }

  private static void addFields_443_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD NUMBER", "recordNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ROUTINE ENTRY POINT", "routineEntryPoint", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE NAME", "routineName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VARIABLE STRING", "variableString", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROCESS START TIME ($H)", "processStartTimeH", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_443_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_443_3_0(list);
    return new FileManDD.FileSchema("443.3", "IFCAP PURGE INPROCESS", "^PRC(443.3,", List.copyOf(list));
  }

  private static void addFields_443_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CO TEXT", "coText", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_443_4_0(list);
    return new FileManDD.FileSchema("443.4", "TYPE OF SPECIAL HANDLING", "^PRC(443.4,", List.copyOf(list));
  }

  private static void addFields_443_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF PRINTOUT", "typeOfPrintout", "SET_OF_CODES", "0", "2", "", List.of("R1:REQUESTS TO A&MM", "R2:REQUESTS TO FISCAL (1358)", "P1:P.O.'S TO FISCAL", "P2:P.O.'S TO A&MM"), true));
    list.add(new FileManDD.FieldSpec("2", "PRINT START DATE/TIME", "printStartDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PRINT END DATE/TIME", "printEndDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "P.O. OR REQUEST NO.", "pOOrRequestNo", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_443_5_0(list);
    return new FileManDD.FileSchema("443.5", "P.O./REQUEST/R.R. PRINT LOG", "^PRC(443.5,", List.copyOf(list));
  }

  private static void addFields_443_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "METHOD OF PAYMENT", "methodOfPayment", "POINTER", "0", "2", "442.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVOICE ADDRESS", "invoiceAddress", "STRING", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PRIORITY OF 2237", "priorityOf2237", "SET_OF_CODES", "1", "9", "", List.of("EM:EMERGENCY", "SP:SPECIAL", "ST:STANDARD"), false));
    list.add(new FileManDD.FieldSpec(".07", "PRIMARY 2237", "primary2237", "POINTER", "0", "12", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ESTIMATED ORDER?", "estimatedOrder", "SET_OF_CODES", "7", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "DEPOT VOUCHER NO.", "depotVoucherNo", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "P.O. DATE", "pODate", "DATE_FM", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "EMERGENCY ORDER?", "emergencyOrder", "SET_OF_CODES", "1", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "LOCAL PROCUREMENT REASON CODE", "localProcurementReasonCode", "POINTER", "1", "19", "443.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "EXPENDABLE/NONEXPENDABLE", "expendableNonexpendable", "SET_OF_CODES", "1", "18", "", List.of("E:EXPENDABLE", "N:NON-EXPENDABLE"), true));
    list.add(new FileManDD.FieldSpec(".5", "SUPPLY STATUS", "supplyStatus", "POINTER", "7", "1", "442.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "SUPPLY STATUS ORDER", "supplyStatusOrder", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "FISCAL STATUS ORDER", "fiscalStatusOrder", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FCP", "fcp", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.4", "APPROPRIATION", "appropriation", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COST CENTER", "costCenter", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBACCOUNT1", "subaccount1", "POINTER", "0", "6", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "SUBAMOUNT1", "subamount1", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUBACCOUNT2", "subaccount2", "POINTER", "0", "8", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "SUBAMOUNT2", "subamount2", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR", "vendor", "POINTER", "1", "1", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.2", "REQUESTING SERVICE", "requestingService", "POINTER", "1", "2", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.3", "DIRECT DELIVERY PATIENT", "directDeliveryPatient", "POINTER", "1", "12", "440.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "SHIP TO", "shipTo", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "DELIVERY LOCATION", "deliveryLocation", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VERBAL PURCHASE ORDER (Y/N)", "verbalPurchaseOrderYN", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6.2", "CONFIRMATION COPY (Y/N)", "confirmationCopyYN", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6.4", "F.O.B. POINT", "fOBPoint", "SET_OF_CODES", "1", "6", "", List.of("D:DESTINATION", "O:ORIGIN"), false));
    list.add(new FileManDD.FieldSpec("6.9", "ORIGINAL DELIVERY DATE", "originalDeliveryDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.2", "ESTIMATED COST", "estimatedCost", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SOURCE CODE", "sourceCode", "POINTER", "1", "7", "420.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "ASTR. FOR SOURCE CODE", "astrForSourceCode", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "PROPOSAL", "proposal", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "PROMPT PAYMENT TERMS", "promptPaymentTerms", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "EST. SHIPPING AND/OR HANDLING", "estShippingAndOrHandling", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "EST. SHIPPING BOC", "estShippingBoc", "STRING", "23", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13.1", "EST. SHIPPING LINE ITEM NO.", "estShippingLineItemNo", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "GOV'T B/L NO.", "govTBLNo", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "SHIP VIA", "shipVia", "STRING", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.4", "GBL P.O.NUMBER", "gblPONumber", "STRING", "12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DISCOUNT", "discount", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LINE ITEM COUNT", "lineItemCount", "NUMBER", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "PA/PPM/AUTHORIZED BUYER", "paPpmAuthorizedBuyer", "POINTER", "1", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("16.5", "VALIDATION CODE", "validationCode", "STRING", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "VALIDATION VERSION", "validationVersion", "NUMBER", "12", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ESIG CODE", "esigCode", "STRING", "12", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VALIDATION DATE/TIME", "validationDateTime", "DATE_FM", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PO PRINTED TIME", "poPrintedTime", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "EDI MESSAGE NO.", "ediMessageNo", "NUMBER", "12", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.6", "NEED SPECIAL HANDLING?", "needSpecialHandling", "SET_OF_CODES", "12", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("18.7", "TYPE OF SPECIAL HANDLING", "typeOfSpecialHandling", "POINTER", "12", "14", "443.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "AGENT ASSIGNED P.O.", "agentAssignedPO", "POINTER", "12", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.2", "DATE P.O. ASSIGNED", "datePOAssigned", "DATE_FM", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ADMINISTRATIVE CERTIFICATIONS", "administrativeCertifications", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BBFY", "bbfy", "DATE_FM", "23", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "OLD PO RECORD", "oldPoRecord", "POINTER", "23", "3", "443.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NEW PO RECORD", "newPoRecord", "POINTER", "23", "4", "443.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "END DATE FOR SERVICE ORDER", "endDateForServiceOrder", "DATE_FM", "23", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUTO ACCRUE", "autoAccrue", "SET_OF_CODES", "23", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "SATELLITE STATION", "satelliteStation", "POINTER", "23", "7", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AMOUNT", "amount", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ITEM", "item", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DISPUTED", "disputed", "SET_OF_CODES", "23", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "PURCHASE CARD NUMBER", "purchaseCardNumber", "POINTER", "23", "8", "440.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("47", "DELIVERY ORDER", "deliveryOrder", "SET_OF_CODES", "23", "10", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "TYPE OF ORDER", "typeOfOrder", "SET_OF_CODES", "23", "11", "", List.of("D:DELIVERY ORDER", "P:DETAILED PURCHASE CARD ORDER", "S:SIMPLIFED PURCHASE CARD ORDER"), false));
    list.add(new FileManDD.FieldSpec("50", "AMENDMENT", "amendment", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SORT GROUP", "sortGroup", "POINTER", "23", "13", "410.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CLASSIFICATION OF REQUEST", "classificationOfRequest", "POINTER", "23", "12", "410.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "PCDO VENDOR", "pcdoVendor", "POINTER", "23", "14", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "RECEIVING REQUIRED?", "receivingRequired", "SET_OF_CODES", "23", "15", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("55", "PURCHASE CARD EXT. NO.", "purchaseCardExtNo", "STRING", "23", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PURCHASE CARD USER", "purchaseCardUser", "POINTER", "23", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "APPROVE RECONCILIATION USER", "approveReconciliationUser", "POINTER", "23", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "DATE RECONCILED", "dateReconciled", "DATE_FM", "23", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PURCHASE COST", "purchaseCost", "NUMBER", "23", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("61", "PURCHASE CARD HOLDER", "purchaseCardHolder", "POINTER", "23", "22", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PCDO 2237", "pcdo2237", "POINTER", "23", "23", "410", List.of(), false));
  }

  private static void addFields_443_6_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("63", "PROCESSING REQUIRED IN FISCAL", "processingRequiredInFiscal", "SET_OF_CODES", "24", "1", "", List.of("N:NO"), false));
    list.add(new FileManDD.FieldSpec("64", "FREE TEXT VENDOR", "freeTextVendor", "STRING", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "TOTAL AMOUNT", "totalAmount", "NUMBER", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "NET AMOUNT", "netAmount", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "LIQUIDATED AMOUNT", "liquidatedAmount", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "PROMPT PAY TYPE", "promptPayType", "SET_OF_CODES", "12", "15", "", List.of("A:NORMAL", "C:CONTRACT", "D:DAIRY", "E:EXEMPT", "F:PROGRESS", "M:MEAT", "P:PRODUCE", "V:PRIME VENDOR", "X:MONEY MANAGEMENT EXEMPT - NORMAL"), true));
    list.add(new FileManDD.FieldSpec("101", "PAYABLE CODE", "payableCode", "SET_OF_CODES", "18", "2", "", List.of("A:REGULAR POSTED", "B:IMPREST FUNDS", "J:DONATED"), false));
    list.add(new FileManDD.FieldSpec("102", "DOCUMENT IDENTIFIER/COMMON NO.", "documentIdentifierCommonNo", "STRING", "18", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("107", "RELEASING FACILITY NUMBER", "releasingFacilityNumber", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "CERTIFIED P.O.", "certifiedPO", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_443_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_443_6_0(list);
    addFields_443_6_1(list);
    return new FileManDD.FileSchema("443.6", "AMENDMENTS", "^PRC(443.6,", List.copyOf(list));
  }

  private static void addFields_443_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEQUENTIAL ENTRY NUMBER", "sequentialEntryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PO/RFQ NUMBER", "poRfqNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TXT MESSAGE NUMBER", "txtMessageNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "4", "", List.of("PHA:PHA", "RFQ:RFQ", "TXT:TXT"), false));
    list.add(new FileManDD.FieldSpec("4", "MAIL MESSAGE NUMBER", "mailMessageNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "SENDER", "sender", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "RFQ", "rfq", "SET_OF_CODES", "0", "10", "", List.of("00:NEW RFQ", "01:CANCELLED RFQ"), false));
    list.add(new FileManDD.FieldSpec("7", "PO POINTER", "poPointer", "POINTER", "0", "8", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RFQ/TXT POINTER", "rfqTxtPointer", "POINTER", "0", "9", "444", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "INCOMMING TYPE OF TRANSACTION", "incommingTypeOfTransaction", "SET_OF_CODES", "1", "1", "", List.of("ACT:ACT", "PRJ:PRJ"), false));
    list.add(new FileManDD.FieldSpec("10", "DATE/TIME PROCESSED", "dateTimeProcessed", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INCORRECT SEGMENT", "incorrectSegment", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "INCORRECT FIELD NAME", "incorrectFieldName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FIELD CONTAINES", "fieldContaines", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ITEM LINE NUMBER", "itemLineNumber", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REJECT REASON CODE", "rejectReasonCode", "POINTER", "1", "7", "443.76", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DESCRIPTION LINE NUMBER", "descriptionLineNumber", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DE SEQUENCE NUMBER", "deSequenceNumber", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CO SEQUENCE NUMBER", "coSequenceNumber", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TRANSACTION ERROR", "transactionError", "SET_OF_CODES", "1", "11", "", List.of("E:ERROR IN TRANSACTION", "R:REPAIRED TRANSACTION"), false));
    list.add(new FileManDD.FieldSpec("20", "ERROR REASON", "errorReason", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TOTAL NUMBER", "totalNumber", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "POA TRANSACTION", "poaTransaction", "SET_OF_CODES", "1", "15", "", List.of("POA:POA"), false));
    list.add(new FileManDD.FieldSpec("24", "DATE/TIME SENT", "dateTimeSent", "DATE_FM", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PROGRESS LEVEL", "progressLevel", "SET_OF_CODES", "1", "17", "", List.of("1:SENT FROM IFCAP", "2:RECEIVED FROM IFCAP (ACCEPTED OR REJECTED)", "3:STATUS FROM VENDOR"), false));
    list.add(new FileManDD.FieldSpec("26", "POA ERROR", "poaError", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_443_75_0(list);
    return new FileManDD.FileSchema("443.75", "EDI SENDER", "^PRC(443.75,", List.copyOf(list));
  }

  private static void addFields_443_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERROR CODE", "errorCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REJECT REASON", "rejectReason", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PERSON ENTERING CODE", "personEnteringCode", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE AND TIME ENTERED", "dateAndTimeEntered", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_443_76_0(list);
    return new FileManDD.FileSchema("443.76", "EDI ERROR CODES", "^PRC(443.76,", List.copyOf(list));
  }

  private static void addFields_443_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE EXPANSION", "codeExpansion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_443_8_0(list);
    return new FileManDD.FileSchema("443.8", "LOCAL PROCUREMENT REASON CODES", "^PRC(443.8,", List.copyOf(list));
  }

  private static void addFields_443_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PO NUMBER", "poNumber", "POINTER", "0", "1", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "PO NAME", "poName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PURGE STATUS", "purgeStatus", "SET_OF_CODES", "0", "2", "", List.of("1:ARCHIVE ONLY", "2:PURGE ONLY", "3:ARCHIVE & PURGE"), false));
    list.add(new FileManDD.FieldSpec("2", "MOP ABBREVIATION", "mopAbbreviation", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_443_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_443_9_0(list);
    return new FileManDD.FileSchema("443.9", "IFCAP PENDING ARCHIVE", "^PRC(443.9,", List.copyOf(list));
  }

  private static void addFields_444_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RFQ NBR", "rfqNbr", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REFERENCE DATE", "referenceDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUOTE DUE DATE/TIME", "quoteDueDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CONTRACTING OFFICER", "contractingOfficer", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.1", "INITIALS OF ADMIN CONTACT", "initialsOfAdminContact", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADMINISTRATIVE CONTACT FAX", "administrativeContactFax", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRIORITY OF REQUEST", "priorityOfRequest", "SET_OF_CODES", "0", "6", "", List.of("EM:EMERGENCY", "SP:SPECIAL", "ST:STANDARD"), false));
    list.add(new FileManDD.FieldSpec("7", "STATUS", "status", "SET_OF_CODES", "0", "8", "", List.of("0:CANCELLED", "1:INCOMPLETE", "2:PENDING QUOTES", "3:CLOSED", "4:EVALUATION COMPLETE", "5:AWARDED"), true));
    list.add(new FileManDD.FieldSpec("7.5", "CLOSED DATE/TIME", "closedDateTime", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.6", "EVALUATION COMPLETE DATE/TIME", "evaluationCompleteDateTime", "DATE_FM", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "AWARDED DATE/TIME", "awardedDateTime", "DATE_FM", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.8", "PENDING QUOTES DATE/TIME", "pendingQuotesDateTime", "DATE_FM", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.9", "CANCEL DATE/TIME", "cancelDateTime", "DATE_FM", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRIMARY 2237", "primary2237", "POINTER", "0", "9", "410", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "SUBSTATION", "substation", "POINTER", "0", "10", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "FCP", "fcp", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "REQUESTING SERVICE", "requestingService", "POINTER", "0", "11", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "POINT OF CONTACT", "pointOfContact", "POINTER", "0", "12", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "POINT OF CONTACT PHONE", "pointOfContactPhone", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FOB", "fob", "SET_OF_CODES", "1", "1", "", List.of("D:DESTINATION", "O:ORIGIN"), true));
    list.add(new FileManDD.FieldSpec("13", "REQD DELIVERY DATE", "reqdDeliveryDate", "DATE_FM", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "SHIP TO", "shipTo", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DELIVER TO", "deliverTo", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SPECIAL REMARKS", "specialRemarks", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ADMINISTRATIVE CERTIFICATIONS", "administrativeCertifications", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "SET ASIDE?", "setAside", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "JUSTIFICATION", "justification", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ITEM", "item", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SOLICITED VENDOR", "solicitedVendor", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "TRANSMIT TO 'PUBLIC'", "transmitToPublic", "SET_OF_CODES", "1", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("20.7", "REQUEST'S LAST EDITOR", "requestSLastEditor", "POINTER", "1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.8", "LAST EDIT DATE/TIME", "lastEditDateTime", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.9", "RFQ'S MAILMAN MSG #", "rfqSMailmanMsg", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "864 MESSAGES", "f21_864Messages", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MSG COUNTER", "msgCounter", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "OUTBOUND MSG COUNTER", "outboundMsgCounter", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "QUOTES", "quotes", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "EVALUATOR OF QUOTES", "evaluatorOfQuotes", "POINTER", "1", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TRANSMIT DATE/TIME", "transmitDateTime", "DATE_FM", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MANUAL RFQ PRINT DATE/TIME", "manualRfqPrintDateTime", "DATE_FM", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_444() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_444_0(list);
    return new FileManDD.FileSchema("444", "REQUEST FOR QUOTATION", "^PRC(444,", List.copyOf(list));
  }

  private static void addFields_444_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VENDOR NAME", "vendorName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORDER ADDR LINE 1", "orderAddrLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDER ADDR LINE 2", "orderAddrLine2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDER ADDR LINE 3", "orderAddrLine3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDER ADDR LINE 4", "orderAddrLine4", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "ORDER ADDR CITY", "orderAddrCity", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "ORDER ADDR STATE", "orderAddrState", "POINTER", "1", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "ORDER ADDR ZIP CODE", "orderAddrZipCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "CONTACT", "contact", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VOICE PHONE", "voicePhone", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "BUSINESS TYPE", "businessType", "SET_OF_CODES", "0", "5", "", List.of("1:SMALL", "2:LARGE", "3:OUTSIDE U.S.", "4:STATE/LOC/ED/NPF"), false));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF OWNERSHIP", "typeOfOwnership", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SOCIOECONOMIC GROUP", "socioeconomicGroup", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "PAYMENT ADDR NAME", "paymentAddrName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.15", "PAYMENT ADDR NAME 2", "paymentAddrName2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "PAYMENT ADDR LINE 1", "paymentAddrLine1", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "PAYMENT ADDR LINE 2", "paymentAddrLine2", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "PAYMENT ADDR LINE 3", "paymentAddrLine3", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.7", "PAYMENT CITY", "paymentCity", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.8", "PAYMENT STATE", "paymentState", "POINTER", "2", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.9", "PAYMENT ZIP CODE", "paymentZipCode", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "DUN & BRADSTREET #", "dunBradstreet", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "TAX ID", "taxId", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "FAX #", "fax", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SECTION 8(a) PARTICIPANT", "section8AParticipant", "SET_OF_CODES", "0", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "LINK TO FILE 440 VENDOR", "linkToFile440Vendor", "POINTER", "0", "9", "440", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_444_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_444_1_0(list);
    return new FileManDD.FileSchema("444.1", "RFQ VENDOR", "^PRC(444.1,", List.copyOf(list));
  }

  private static void addFields_444_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GROUP", "group", "POINTER", "0", "2", "444.21", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_444_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_444_2_0(list);
    return new FileManDD.FileSchema("444.2", "SIC CODE", "^PRC(444.2,", List.copyOf(list));
  }

  private static void addFields_444_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "GROUP NUMBER", "groupNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_444_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_444_21_0(list);
    return new FileManDD.FileSchema("444.21", "SIC CODE GROUPS", "^PRC(444.21,", List.copyOf(list));
  }

  private static void addFields_444_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION PLUS FISCAL YEAR", "stationPlusFiscalYear", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VALUE", "value", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_444_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_444_3_0(list);
    return new FileManDD.FileSchema("444.3", "RFQ COUNTER", "^PRC(444.3,", List.copyOf(list));
  }

  private static void addFields_444_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EDITOR", "editor", "SET_OF_CODES", "0", "2", "", List.of("a:ASK ALWAYS", "i:INPUT TEMPLATE ALWAYS", "s:SCREENMAN ALWAYS"), true));
  }

  private static FileManDD.FileSchema buildSchema_444_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_444_4_0(list);
    return new FileManDD.FileSchema("444.4", "RFQ EDITING PREFERENCE", "^PRC(444.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(420.18) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String fund,
      String documentType,
      String dataElement,
      String dataRequired,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "420.18",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fund != null && !fund.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, fund);
      if (documentType != null && !documentType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, documentType);
      if (dataElement != null && !dataElement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, dataElement);
      if (dataRequired != null && !dataRequired.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dataRequired);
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
      return new State(id, "PRC", 121, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prc-121-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prc-121-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prc-121-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRC121Entity(EventSourcedEntityContext context) {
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

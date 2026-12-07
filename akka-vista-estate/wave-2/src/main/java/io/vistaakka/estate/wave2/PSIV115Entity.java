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
 *   Prefix: PSIV | Name: IV MEDICATIONS | ^DIC(9.4) IEN: 115 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 142 total ^DD fields) | Primary File: #52.6 (^PS(52.6,)
 *   Mapped RPCs: 0 | MUMPS Routines: 100
 */
@Component(id = "vista-psiv-115")
public class PSIV115Entity extends EventSourcedEntity<PSIV115Entity.State, PSIV115Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("50.4:^PS(50.4,", "50.8:^PS(50.8,", "51.1:^PS(51.1,", "52.6:^PS(52.6,", "52.7:^PS(52.7,", "55:^PS(55,", "59.5:^PS(59.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "52.6";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 142;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50.4", buildSchema_50_4());
    map.put("50.8", buildSchema_50_8());
    map.put("51.1", buildSchema_51_1());
    map.put("52.6", buildSchema_52_6());
    map.put("52.7", buildSchema_52_7());
    map.put("55", buildSchema_55());
    map.put("59.5", buildSchema_59_5());
    return Map.copyOf(map);
  }

  private static void addFields_50_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONCENTRATION UNITS", "concentrationUnits", "SET_OF_CODES", "0", "2", "", List.of("1:MEQ/ML", "2:MCG/ML", "3:MG/ML", "4:MM/ML", "5:UNITS/ML", "6:IU/ML", "7:MMOL/ML"), true));
  }

  private static FileManDD.FileSchema buildSchema_50_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_4_0(list);
    return new FileManDD.FileSchema("50.4", "DRUG ELECTROLYTES", "^PS(50.4,", List.copyOf(list));
  }

  private static void addFields_50_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IV ROOM", "ivRoom", "POINTER", "0", "1", "59.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "LAST COMPILATION", "lastCompilation", "DATE_FM", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE", "date", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_50_8_0(list);
    return new FileManDD.FileSchema("50.8", "IV STATS", "^PS(50.8,", List.copyOf(list));
  }

  private static void addFields_51_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STANDARD ADMINISTRATION TIMES", "standardAdministrationTimes", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FREQUENCY (IN MINUTES)", "frequencyInMinutes", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "MAX DAYS FOR ORDERS", "maxDaysForOrders", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WARD", "ward", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PACKAGE PREFIX", "packagePrefix", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF SCHEDULE", "typeOfSchedule", "SET_OF_CODES", "0", "5", "", List.of("C:CONTINUOUS", "D:DAY OF THE WEEK", "DR:DAY OF THE WEEK-RANGE", "O:ONE-TIME", "R:RANGE", "S:SHIFT", "OC:ON CALL", "P:PRN"), false));
    list.add(new FileManDD.FieldSpec("6", "STANDARD SHIFTS", "standardShifts", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HOSPITAL LOCATION", "hospitalLocation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OUTPATIENT EXPANSION", "outpatientExpansion", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "OTHER LANGUAGE EXPANSION", "otherLanguageExpansion", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EXCLUDE FROM ALL DOSING CHECKS", "excludeFromAllDosingChecks", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EXCLUDE FROM DAILY DOSE CHECK", "excludeFromDailyDoseCheck", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "DOSING CHECK FREQUENCY", "dosingCheckFrequency", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "DRUG(S) FOR DOSING CHK FREQ", "drugSForDosingChkFreq", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "INACTIVE", "inactive", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "OLD SCHEDULE NAME(S)", "oldScheduleNameS", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_51_1_0(list);
    return new FileManDD.FileSchema("51.1", "ADMINISTRATION SCHEDULE", "^PS(51.1,", List.copyOf(list));
  }

  private static void addFields_52_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT NAME", "printName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GENERIC DRUG", "genericDrug", "POINTER", "0", "2", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DRUG UNIT", "drugUnit", "SET_OF_CODES", "0", "3", "", List.of("1:ML", "2:LITER", "3:MCG", "4:MG", "5:GM", "6:UNITS", "7:IU", "8:MEQ", "9:MM", "10:MU", "11:THOUU", "12:MG-PE"), true));
    list.add(new FileManDD.FieldSpec("3", "NUMBER OF DAYS FOR IV ORDER", "numberOfDaysForIvOrder", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USUAL IV SCHEDULE", "usualIvSchedule", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADMINISTRATION TIMES", "administrationTimes", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUICK CODE", "quickCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AVERAGE DRUG COST PER UNIT", "averageDrugCostPerUnit", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ELECTROLYTES", "electrolytes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG INFORMATION", "drugInformation", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*STATUS", "status", "SET_OF_CODES", "0", "8", "", List.of("1:ACTIVE", "0:NOT ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("12", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CONCENTRATION", "concentration", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MESSAGE", "message", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "0", "11", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*PRIMARY DRUG", "primaryDrug", "POINTER", "0", "12", "50.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "USED IN IV FLUID ORDER ENTRY", "usedInIvFluidOrderEntry", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "ADDITIVE FREQUENCY", "additiveFrequency", "SET_OF_CODES", "0", "14", "", List.of("1:1 BAG/DAY", "A:ALL BAGS"), false));
    list.add(new FileManDD.FieldSpec("19", "STRENGTH", "strength", "NUMBER", "0", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_52_6_0(list);
    return new FileManDD.FileSchema("52.6", "IV ADDITIVES", "^PS(52.6,", List.copyOf(list));
  }

  private static void addFields_52_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT NAME", "printName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME {2}", "printName2", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "GENERIC DRUG", "genericDrug", "POINTER", "0", "2", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VOLUME", "volume", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ELECTROLYTES", "electrolytes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG INFORMATION", "drugInformation", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AVERAGE DRUG COST", "averageDrugCost", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "0", "11", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*PRIMARY DRUG", "primaryDrug", "POINTER", "0", "12", "50.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "USED IN IV FLUID ORDER ENTRY", "usedInIvFluidOrderEntry", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "PREMIX", "premix", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_52_7_0(list);
    return new FileManDD.FileSchema("52.7", "IV SOLUTIONS", "^PS(52.7,", List.copyOf(list));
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

  private static void addFields_59_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIVISION", "division", "POINTER", "0", "4", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".101", "LENGTH OF LABEL", "lengthOfLabel", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".102", "USE SUSPENSE FUNCTIONS", "useSuspenseFunctions", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".103", "DOSE DUE LINE", "doseDueLine", "SET_OF_CODES", "1", "3", "", List.of("0:NO DOSE DUE LINE", "1:IVPB'S ONLY", "2:LVP'S ONLY", "3:BOTH IVPB'S AND LVP'S"), false));
    list.add(new FileManDD.FieldSpec(".104", "LVP'S GOOD FOR HOW MANY DAYS", "lvpSGoodForHowManyDays", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".105", "EXPIRE ALL ORDERS ON SAME DAY", "expireAllOrdersOnSameDay", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".106", "*DC ORDERS ON WARD TRANSFER", "dcOrdersOnWardTransfer", "SET_OF_CODES", "1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".107", "HEADER LABEL", "headerLabel", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".108", "ACTIVITY RULER", "activityRuler", "SET_OF_CODES", "1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".109", "SHOW BED LOCATION ON LABEL", "showBedLocationOnLabel", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "*SHOW UNIT NEEDS", "showUnitNeeds", "SET_OF_CODES", "1", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".111", "HYPERAL GOOD FOR HOW MANY DAYS", "hyperalGoodForHowManyDays", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "PB'S GOOD FOR HOW MANY DAYS", "pbSGoodForHowManyDays", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "START OF COVERAGE", "startOfCoverage", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DELIVERY TIME", "deliveryTime", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PIGGYBACK WARD LIST RUN FLAG", "piggybackWardListRunFlag", "STRING", "P", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADMIXTURES WARD LIST RUN FLAG", "admixturesWardListRunFlag", "STRING", "A", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HYPERAL WARD LIST RUN FLAG", "hyperalWardListRunFlag", "STRING", "H", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "*FILLED/CHECKED BY LABEL LINE", "filledCheckedByLabelLine", "SET_OF_CODES", "1", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "TOTAL VOL. ON HYPERAL LABELS", "totalVolOnHyperalLabels", "SET_OF_CODES", "1", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "WIDTH OF LABEL", "widthOfLabel", "NUMBER", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "STOP TIME FOR ORDER", "stopTimeForOrder", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*DC ORDERS ON SERVICE TRANSFER", "dcOrdersOnServiceTransfer", "SET_OF_CODES", "1", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "LINE FEEDS BETWEEN LABELS", "lineFeedsBetweenLabels", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LABEL DEVICE", "labelDevice", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REPORT DEVICE", "reportDevice", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "END OF LABEL TEXT", "endOfLabelText", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SYRN'S GOOD FOR HOW MANY DAYS", "syrnSGoodForHowManyDays", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CHEMO'S GOOD FOR HOW MANY DAYS", "chemoSGoodForHowManyDays", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DAYS TO RETAIN IV STATS", "daysToRetainIvStats", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DC'D IV ORDERS HOURS FILTER", "dcDIvOrdersHoursFilter", "NUMBER", "6", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_59_5_0(list);
    return new FileManDD.FileSchema("59.5", "IV ROOM", "^PS(59.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(52.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String printName,
      String genericDrug,
      String drugUnit,
      Double numberOfDaysForIvOrder,
      String usualIvSchedule,
      String administrationTimes,
      Double averageDrugCostPerUnit,
      String status,
      String message,
      String concentration,
      String pharmacyOrderableItem,
      String primaryDrug,
      String usedInIvFluidOrderEntry,
      String additiveFrequency,
      Double strength,
      String inactivationDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "52.6",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (printName != null && !printName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, printName);
      if (genericDrug != null && !genericDrug.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, genericDrug);
      if (drugUnit != null && !drugUnit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, drugUnit);
      if (numberOfDaysForIvOrder != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(numberOfDaysForIvOrder));
      if (usualIvSchedule != null && !usualIvSchedule.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, usualIvSchedule);
      if (administrationTimes != null && !administrationTimes.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, administrationTimes);
      if (averageDrugCostPerUnit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(averageDrugCostPerUnit));
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, status);
      if (message != null && !message.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, message);
      if (concentration != null && !concentration.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, concentration);
      if (pharmacyOrderableItem != null && !pharmacyOrderableItem.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, pharmacyOrderableItem);
      if (primaryDrug != null && !primaryDrug.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, primaryDrug);
      if (usedInIvFluidOrderEntry != null && !usedInIvFluidOrderEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, usedInIvFluidOrderEntry);
      if (additiveFrequency != null && !additiveFrequency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, additiveFrequency);
      if (strength != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(strength));
      if (inactivationDate != null && !inactivationDate.isEmpty()) byNode.computeIfAbsent("I", k -> new LinkedHashMap<>()).put(1, inactivationDate);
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
      return new State(id, "PSIV", 115, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psiv-115-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psiv-115-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psiv-115-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSIV115Entity(EventSourcedEntityContext context) {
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

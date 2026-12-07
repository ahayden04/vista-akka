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
 *   Prefix: ONC | Name: ONCOLOGY | ^DIC(9.4) IEN: 150 | Wave: 2
 *   Owned FileMan Files: 68 (68 with live ^DD schemas, 2482 total ^DD fields) | Primary File: #5.11 (^VIC(5.11,)
 *   Mapped RPCs: 1 | MUMPS Routines: 471
 */
@Component(id = "vista-onc-150")
public class ONC150Entity extends EventSourcedEntity<ONC150Entity.State, ONC150Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("160:^ONCO(160,", "160.1:^ONCO(160.1,", "160.12:^ONCO(160.12,", "160.14:^ONCO(160.14,", "160.15:^ONCO(160.15,", "160.16:^ONCO(160.16,", "160.17:^ONCO(160.17,", "160.19:^ONCO(160.19,", "160.2:^ONCO(160.2,", "160.3:^ONCO(160.3,", "160.4:^ONCO(160.4,", "160.6:^ONCO(160.6,", "160.9:^ONCO(160.9,", "164:^ONCO(164,", "164.08:^ONCO(164.08,", "164.1:^ONCO(164.1,");
  public static final List<String> MAPPED_RPCS = List.of("ONC VACCR RPC");
  public static final String PRIMARY_FILE_NUM = "5.11";
  public static final int DD_FILES_TYPED = 68;
  public static final int DD_FIELDS_TYPED = 2482;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("160", buildSchema_160());
    map.put("160.1", buildSchema_160_1());
    map.put("160.12", buildSchema_160_12());
    map.put("160.14", buildSchema_160_14());
    map.put("160.15", buildSchema_160_15());
    map.put("160.16", buildSchema_160_16());
    map.put("160.17", buildSchema_160_17());
    map.put("160.19", buildSchema_160_19());
    map.put("160.2", buildSchema_160_2());
    map.put("160.3", buildSchema_160_3());
    map.put("160.4", buildSchema_160_4());
    map.put("160.6", buildSchema_160_6());
    map.put("160.9", buildSchema_160_9());
    map.put("164", buildSchema_164());
    map.put("164.08", buildSchema_164_08());
    map.put("164.1", buildSchema_164_1());
    map.put("164.14", buildSchema_164_14());
    map.put("164.15", buildSchema_164_15());
    map.put("164.17", buildSchema_164_17());
    map.put("164.18", buildSchema_164_18());
    map.put("164.2", buildSchema_164_2());
    map.put("164.3", buildSchema_164_3());
    map.put("164.33", buildSchema_164_33());
    map.put("164.4", buildSchema_164_4());
    map.put("164.42", buildSchema_164_42());
    map.put("164.43", buildSchema_164_43());
    map.put("164.44", buildSchema_164_44());
    map.put("164.45", buildSchema_164_45());
    map.put("164.46", buildSchema_164_46());
    map.put("164.47", buildSchema_164_47());
    map.put("164.5", buildSchema_164_5());
    map.put("164.52", buildSchema_164_52());
    map.put("164.6", buildSchema_164_6());
    map.put("164.7", buildSchema_164_7());
    map.put("164.8", buildSchema_164_8());
    map.put("164.81", buildSchema_164_81());
    map.put("164.82", buildSchema_164_82());
    map.put("164.83", buildSchema_164_83());
    map.put("164.84", buildSchema_164_84());
    map.put("164.9", buildSchema_164_9());
    map.put("165", buildSchema_165());
    map.put("165.1", buildSchema_165_1());
    map.put("165.2", buildSchema_165_2());
    map.put("165.3", buildSchema_165_3());
    map.put("165.5", buildSchema_165_5());
    map.put("165.55", buildSchema_165_55());
    map.put("165.59", buildSchema_165_59());
    map.put("165.7", buildSchema_165_7());
    map.put("165.8", buildSchema_165_8());
    map.put("165.9", buildSchema_165_9());
    map.put("166", buildSchema_166());
    map.put("166.12", buildSchema_166_12());
    map.put("166.13", buildSchema_166_13());
    map.put("166.3", buildSchema_166_3());
    map.put("167", buildSchema_167());
    map.put("167.1", buildSchema_167_1());
    map.put("167.2", buildSchema_167_2());
    map.put("167.3", buildSchema_167_3());
    map.put("167.4", buildSchema_167_4());
    map.put("167.5", buildSchema_167_5());
    map.put("167.6", buildSchema_167_6());
    map.put("167.7", buildSchema_167_7());
    map.put("168", buildSchema_168());
    map.put("169", buildSchema_169());
    map.put("169.3", buildSchema_169_3());
    map.put("169.99", buildSchema_169_99());
    map.put("5.1", buildSchema_5_1());
    map.put("5.11", buildSchema_5_11());
    return Map.copyOf(map);
  }

  private static void addFields_160_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "LAST NAME", "lastName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".012", "FIRST-LAST", "firstLast", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".013", "C'LASTNAME", "cLastname", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".014", "SALUTATION", "salutation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".015", "MIDDLE NAME", "middleName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS 1", "streetAddress1", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "COUNTY", "county", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".118", "ZIP-COUNTY", "zipCounty", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".119", "PATIENT ADDRESS - CURRENT", "patientAddressCurrent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1191", "PATIENT ADDRESS - CURRENT SUPP", "patientAddressCurrentSupp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CTY", "cty", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "TELEPHONE", "telephone", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CONTACTS", "contacts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "NOK-INFO", "nokInfo", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".211", "NOK2-INFO", "nok2Info", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".212", "RELATIVE", "relative", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".213", "RELATIVE-2", "relative2", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".214", "NOK", "nok", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ALIAS", "alias", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "CSSN", "cssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DOB", "dob", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "DATE OF BIRTH (FILEMAN FORMAT)", "dateOfBirthFilemanFormat", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MEDICAL RECORD NUMBER", "medicalRecordNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "TERMINAL DIGIT", "terminalDigit", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REGIONAL NO.", "regionalNo", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CENTRAL NO.", "centralNo", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PLACE OF BIRTH", "placeOfBirth", "POINTER", "0", "5", "165.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "RACE 1", "race1", "POINTER", "0", "6", "164.46", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "RACE 2", "race2", "POINTER", "0", "15", "164.46", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "RACE 3", "race3", "POINTER", "0", "16", "164.46", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "RACE 4", "race4", "POINTER", "0", "17", "164.46", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.4", "RACE 5", "race5", "POINTER", "0", "18", "164.46", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SPANISH ORIGIN", "spanishOrigin", "SET_OF_CODES", "0", "7", "", List.of("0:Non-Spanish, non-Hispanic", "1:Mexican", "2:Puerto Rican", "3:Cuban", "4:South/Central American", "5:Other specified Spanish/Hispanic", "6:Spanish, Hispanic, Latino, NOS", "7:Spanish surname only", "8:Dominican Republic", "9:Unknown/not stated"), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "SET_OF_CODES", "0", "8", "", List.of("1:Male", "2:Female", "3:Other (intersex, disorders of sexual development/DSD)", "4:Transsexual, NOS", "5:Transsexual, natal male", "6:Transsexual, natal female", "9:Not stated"), true));
    list.add(new FileManDD.FieldSpec("11", "LRDFN", "lrdfn", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CURRENT OCCUPATION", "currentOccupation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RELIGION", "religion", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MARITAL STATUS", "maritalStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATUS", "status", "SET_OF_CODES", "1", "1", "", List.of("0:Dead", "1:Alive"), false));
    list.add(new FileManDD.FieldSpec("15.1", "LAST FOLLOW-UP CONTACT", "lastFollowUpContact", "POINTER", "1", "6", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.2", "FOLLOW-UP STATUS", "followUpStatus", "SET_OF_CODES", "1", "7", "", List.of("0:Inactive", "1:Active", "8:LTF"), false));
    list.add(new FileManDD.FieldSpec("16", "DATE LAST CONTACT", "dateLastContact", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TOTAL PRIMARIES FOR PATIENT", "totalPrimariesForPatient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.9", "CAUSE OF DEATH/CANCER", "causeOfDeathCancer", "SET_OF_CODES", "1", "12", "", List.of("D:Directly related", "I:Indirectly related", "N:Not related", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("19", "CAUSE OF DEATH", "causeOfDeath", "POINTER", "1", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "STATE DEATH CERT", "stateDeathCert", "SET_OF_CODES", "1", "14", "", List.of("7777:State death certificate or listing not available", "7797:State death cert available, cause of death not coded"), false));
    list.add(new FileManDD.FieldSpec("20", "ICD REVISION", "icdRevision", "SET_OF_CODES", "1", "4", "", List.of("0:Patient alive at last follow-up", "8:ICDA-8", "9:ICD-9"), false));
    list.add(new FileManDD.FieldSpec("21", "PLACE OF DEATH", "placeOfDeath", "POINTER", "1", "5", "165.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.9", "AUTOPSY", "autopsy", "SET_OF_CODES", "1", "13", "", List.of("0:Patient alive", "1:Autopsy performed", "2:No autopsy performed", "9:Patient expired, unknown if autopsy performed"), false));
    list.add(new FileManDD.FieldSpec("23", "AUTOPSY DATE/TIME", "autopsyDateTime", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "AUTOPSY #", "autopsy2", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "CARE CENTER AT DEATH", "careCenterAtDeath", "POINTER", "1", "11", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COMORBIDITY/COMPLICATION #1", "comorbidityComplication1", "POINTER", "0", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "COMORBIDITY/COMPLICATION #2", "comorbidityComplication2", "POINTER", "0", "20", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "COMORBIDITY/COMPLICATION #3", "comorbidityComplication3", "POINTER", "0", "21", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.3", "COMORBIDITY/COMPLICATION #4", "comorbidityComplication4", "POINTER", "0", "22", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "COMORBIDITY/COMPLICATION #5", "comorbidityComplication5", "POINTER", "0", "23", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.5", "COMORBIDITY/COMPLICATION #6", "comorbidityComplication6", "POINTER", "0", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.6", "COMORBIDITY/COMPLICATION #7", "comorbidityComplication7", "POINTER", "0", "28", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.7", "COMORBIDITY/COMPLICATION #8", "comorbidityComplication8", "POINTER", "0", "29", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.8", "COMORBIDITY/COMPLICATION #9", "comorbidityComplication9", "POINTER", "0", "30", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.9", "COMORBIDITY/COMPLICATION #10", "comorbidityComplication10", "POINTER", "0", "31", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.91", "SECONDARY DIAGNOSIS #1", "secondaryDiagnosis1", "POINTER", "3", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.92", "SECONDARY DIAGNOSIS #2", "secondaryDiagnosis2", "POINTER", "3", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.93", "SECONDARY DIAGNOSIS #3", "secondaryDiagnosis3", "POINTER", "3", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.94", "SECONDARY DIAGNOSIS #4", "secondaryDiagnosis4", "POINTER", "3", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.95", "SECONDARY DIAGNOSIS #5", "secondaryDiagnosis5", "POINTER", "3", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.96", "SECONDARY DIAGNOSIS #6", "secondaryDiagnosis6", "POINTER", "3", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.97", "SECONDARY DIAGNOSIS #7", "secondaryDiagnosis7", "POINTER", "3", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.98", "SECONDARY DIAGNOSIS #8", "secondaryDiagnosis8", "POINTER", "3", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.99", "SECONDARY DIAGNOSIS #9", "secondaryDiagnosis9", "POINTER", "3", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.9901", "SECONDARY DIAGNOSIS #10", "secondaryDiagnosis10", "POINTER", "3", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DUE FOLLOW-UP", "dueFollowUp", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DATE@TIME OF DEATH", "dateTimeOfDeath", "DATE_FM", "1", "8", "", List.of(), false));
  }

  private static void addFields_160_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("29.1", "DOD", "dod", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PATH/AUTOPSY (GROSS & MICRO)", "pathAutopsyGrossMicro", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DESC", "desc", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.1", "SUSPENSE ADMIT DATE", "suspenseAdmitDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.2", "SUSPENSE DISCHARGE DATE", "suspenseDischargeDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.3", "SUSPENSE EPISODE OF CARE", "suspenseEpisodeOfCare", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.6", "PRIORITY", "priority", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "LAST EPISODE of CARE", "lastEpisodeOfCare", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "LAST ADMIT DATE", "lastAdmitDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.2", "LAST DISCHARGE DATE", "lastDischargeDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "LOST TO FOLLOWUP", "lostToFollowup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "MONTHS DELINQUENT", "monthsDelinquent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "TOBACCO HISTORY", "tobaccoHistory", "SET_OF_CODES", "8", "2", "", List.of("Y:Yes", "N:No", "U:Unknown", "0:Never used", "1:Cigarette smoker, current", "2:Cigar/Pipe smoker, current", "3:Snuff/Chew/Smokeless, current", "4:Combination use, current", "5:Previous use", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("39", "ALCOHOL HISTORY", "alcoholHistory", "SET_OF_CODES", "8", "3", "", List.of("Y:Yes", "N:No", "U:Unknown", "0:No history of alcohol use", "1:Current use of alcohol", "2:Past history of alcohol use", "9:Alcohol usage unknown"), false));
    list.add(new FileManDD.FieldSpec("40", "TOBACCO USAGE", "tobaccoUsage", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ALCOHOL USAGE", "alcoholUsage", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "OCCUPATION", "occupation", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FAMILY HISTORY OF CANCER", "familyHistoryOfCancer", "SET_OF_CODES", "8", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("44", "FAMILY MEMBER WITH CANCER", "familyMemberWithCancer", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "TODAY'S DATE", "todaySDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "HISTORY-FOLLOWUP", "historyFollowup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "EMPLOYMENT STATUS", "employmentStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "EXPOSURE AGENT ORANGE", "exposureAgentOrange", "SET_OF_CODES", "0", "10", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("49", "ICD-O TOPOGRAPHY LIST", "icdOTopographyList", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "EXPOSURE IONIZING RADIATION", "exposureIonizingRadiation", "SET_OF_CODES", "0", "11", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("51", "PERSIAN GULF SERVICE", "persianGulfService", "SET_OF_CODES", "0", "12", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("52", "EXPOSURE CHEMICAL", "exposureChemical", "SET_OF_CODES", "0", "13", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("53", "LAB CASEFINDING REPORT", "labCasefindingReport", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "PTF CASEFINDING REPORT", "ptfCasefindingReport", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "LEBANON SERVICE", "lebanonService", "SET_OF_CODES", "0", "25", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("56", "SOMALIA SERVICE", "somaliaService", "SET_OF_CODES", "0", "26", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("58", "RADIOLOGY CASEFINDING REPORT", "radiologyCasefindingReport", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "NO PRIMARY", "noPrimary", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PID#", "pid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "EXPOSURE ASBESTOS", "exposureAsbestos", "SET_OF_CODES", "0", "14", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("62", "VIETNAM SERVICE", "vietnamService", "SET_OF_CODES", "0", "32", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("63", "GRENADA SERVICE", "grenadaService", "SET_OF_CODES", "0", "33", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("64", "PANAMA SERVICE", "panamaService", "SET_OF_CODES", "0", "34", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("65", "YUGOSLAVIA SERVICE", "yugoslaviaService", "SET_OF_CODES", "0", "35", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("66", "IRAQ (OIF) SERVICE", "iraqOifService", "SET_OF_CODES", "0", "36", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("67", "AFGHANISTAN (OEF) SERVICE", "afghanistanOefService", "SET_OF_CODES", "0", "37", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("68", "BRANCH OF SERVICE", "branchOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "CLASS CATEGORY", "classCategory", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.1", "ANALYTIC REQUIRING FOLLOWUP", "analyticRequiringFollowup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "MULTIPLE TUMOR STATUS (DEATH)", "multipleTumorStatusDeath", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "BIRTH SURNAME", "birthSurname", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "EXPOSURE BURN PIT", "exposureBurnPit", "SET_OF_CODES", "1", "16", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("73", "EXPOSURE OTHER TOXIC", "exposureOtherToxic", "SET_OF_CODES", "1", "17", "", List.of("Y:Yes-during military service", "N:No exposure documented in medical record", "U:Unk if exposure OR unk if exposure was military or non-military", "O:Exposure during non-military activities, including occupation"), false));
    list.add(new FileManDD.FieldSpec("75", "SUSPENSE", "suspense", "MULTIPLE", "SUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SITE & DATE DX", "siteDateDx", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "DOCUMENT", "document", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "FOLLOW-UP", "followUp", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("410", "FOLLOW-UP ATTEMPTS", "followUpAttempts", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "FOLLOW-UP CONTACT", "followUpContact", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "HOSPITAL NAME", "hospitalName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.1", "C. HOSPITAL NAME", "cHospitalName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "HOSPITAL STREET ADDRESS", "hospitalStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001.1", "C. HOSPITAL STREET ADDRESS", "cHospitalStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1002", "HOSPITAL CITY,ST ZIP", "hospitalCityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1002.1", "C. HOSPITAL CITY,ST ZIP", "cHospitalCityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1003", "STATE HOSPITAL NUMBER", "stateHospitalNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1004", "Tumor Registrar", "tumorRegistrar", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1004.5", "TR PHONE NUMBER", "trPhoneNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1005", "CONVERTED", "converted", "SET_OF_CODES", "10", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1006", "SOURCE COMORBIDITY", "sourceComorbidity", "SET_OF_CODES", "10", "2", "", List.of("0:NA", "1:Facility face sheet", "2:Linkage to facility/hosp discharge data set", "3:Linkage to Medicare/Medicaid data set", "4:Linkage with another claims data set", "5:Combination of two or more sources above", "9:Other source"), false));
    list.add(new FileManDD.FieldSpec("1007", "TOBACCO USE CIGARETTE", "tobaccoUseCigarette", "SET_OF_CODES", "8", "9", "", List.of("0:Never used", "1:Current user", "2:Former user, quit within 1 year of DATE DX", "3:Former user, quit > 1 year prior to DATE DX", "4:Former user, unknown when quit", "9:Unknown/not stated/no smoking specifics"), false));
    list.add(new FileManDD.FieldSpec("1008", "TOBACCO USE OTHER SMOKE", "tobaccoUseOtherSmoke", "SET_OF_CODES", "8", "10", "", List.of("0:Never used", "1:Current user", "2:Former user, quit within 1 year of DATE DX", "3:Former user, quit > 1 year prior to DATE DX", "4:Former user, unknown when quit", "9:Unknown/not stated/no smoking specifics"), false));
    list.add(new FileManDD.FieldSpec("1009", "TOBACCO USE SMOKELESS", "tobaccoUseSmokeless", "SET_OF_CODES", "8", "11", "", List.of("0:Never used", "1:Current user", "2:Former user, quit within 1 year of DATE DX", "3:Former user, quit > 1 year prior to DATE DX", "4:Former user, unknown when quit", "9:Unknown/not stated/no smoking specifics"), false));
    list.add(new FileManDD.FieldSpec("1010", "TOBACCO USE, NOS", "tobaccoUseNos", "SET_OF_CODES", "8", "12", "", List.of("0:Never used", "1:Current user", "2:Former user, quit within 1 year of DATE DX", "3:Former user, quit > 1 year prior to DATE DX", "4:Former user, unknown when quit", "9:Unknown/not stated/no smoking specifics"), false));
    list.add(new FileManDD.FieldSpec("1011", "HEIGHT", "height", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1012", "WEIGHT", "weight", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(151);
    addFields_160_0(list);
    addFields_160_1(list);
    return new FileManDD.FileSchema("160", "ONCOLOGY PATIENT", "^ONCO(160,", List.copyOf(list));
  }

  private static void addFields_160_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSPITAL NAME", "hospitalName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "C. HOSPITAL NAME", "cHospitalName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "STREET ADDRESS", "streetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".021", "C. STREET ADDRESS", "cStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ZIPCODE", "zipcode", "POINTER", "0", "3", "5.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".031", "CITY,ST ZIP", "cityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".032", "C. CITY,ST ZIP", "cCityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TR REFERENCE DATE", "trReferenceDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".041", "YEARS OF REGISTRY", "yearsOfRegistry", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TUMOR REGISTRAR", "tumorRegistrar", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "C. TUMOR REGISTRAR", "cTumorRegistrar", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.011", "TITLE-TR", "titleTr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.0111", "C. TITLE TR", "cTitleTr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PHONE NUMBER", "phoneNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "STATE HOSPITAL NUMBER", "stateHospitalNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BASAL CELL INDICATOR", "basalCellIndicator", "SET_OF_CODES", "2", "1", "", List.of("Y:Yes - Eliminate Basal Cells", "N:No - DO NOT Eliminate Basal Cells"), false));
    list.add(new FileManDD.FieldSpec("3", "GOVERNMENT AGENCY", "governmentAgency", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LABORATORY CASEFINDING DATE", "laboratoryCasefindingDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AUTHORIZED QA USER", "authorizedQaUser", "MULTIPLE", "QAU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DIVISION", "division", "POINTER", "1", "8", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "VISN", "visn", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "AFFILIATED DIVISION", "affiliatedDivision", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STATION NUMBER", "stationNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RADIOLOGY CASEFINDING DATE", "radiologyCasefindingDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "START DATE", "startDate", "DATE_FM", "QA", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "END DATE", "endDate", "DATE_FM", "QA", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "TOTAL CASES", "totalCases", "NUMBER", "QA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ID1", "id1", "STRING", "QA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ID2", "id2", "STRING", "QA", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ID3", "id3", "STRING", "QA", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ID4", "id4", "STRING", "QA", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PTF CASEFINDING DATE", "ptfCasefindingDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "COLLABORATIVE STAGING URL", "collaborativeStagingUrl", "STRING", "CS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NEG-REPORT", "negReport", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ID5", "id5", "STRING", "QA", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ID6", "id6", "STRING", "QA", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ID7", "id7", "STRING", "QA", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ID8", "id8", "STRING", "QA", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ID9", "id9", "STRING", "QA", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ID10", "id10", "STRING", "QA", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "FACILITY ID #", "facilityId", "POINTER", "1", "4", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CENTRAL REGISTRY #", "centralRegistry", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CLINICAL INDICATOR", "clinicalIndicator", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "YEAR START AJCC 4TH EDITION", "yearStartAjcc4thEdition", "SET_OF_CODES", "5", "1", "", List.of("92:1992", "93:1993"), true));
    list.add(new FileManDD.FieldSpec("40", "TOTAL#", "total", "NUMBER", "FR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BENIGN", "benign", "NUMBER", "FR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CERVIX", "cervix", "NUMBER", "FR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "LOCAL BASAL", "localBasal", "NUMBER", "FR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FOREIGN", "foreign", "NUMBER", "FR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "NONANALYTIC", "nonanalytic", "NUMBER", "FR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ANALYTIC", "analytic", "NUMBER", "FR", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DEAD", "dead", "NUMBER", "FR", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "LIVING", "living", "NUMBER", "FR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "%LIVING", "living2", "NUMBER", "FR", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "%DEAD", "dead2", "NUMBER", "FR", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CURRENT", "current", "NUMBER", "FR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "%CURRENT-TOTAL", "currentTotal", "NUMBER", "FR", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LTF", "ltf", "NUMBER", "FR", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "%LTF-TOTAL", "ltfTotal", "NUMBER", "FR", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "%CURRENT-ALIVE", "currentAlive", "NUMBER", "FR", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "%LTF-ALIVE", "ltfAlive", "NUMBER", "FR", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "SFC", "sfc", "NUMBER", "FR", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "%SFC", "sfc2", "NUMBER", "FR", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "EXTENDED VA DATASET", "extendedVaDataset", "SET_OF_CODES", "2", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("60", "CC", "cc", "NUMBER", "FR", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "VACCR CASE COMPL END DATE", "vaccrCaseComplEndDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "STATE CASE COMPL END DATE", "stateCaseComplEndDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "VACCR LAST CHANGED END DATE", "vaccrLastChangedEndDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "STATE LAST CHANGED END DATE", "stateLastChangedEndDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "POSTAL CODE CONVERSION FLAG", "postalCodeConversionFlag", "SET_OF_CODES", "7", "1", "", List.of("1:Converted"), false));
    list.add(new FileManDD.FieldSpec("66", "CITY", "city", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "STATE", "state", "POINTER", "0", "13", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "COC ACCREDITATION", "cocAccreditation", "SET_OF_CODES", "7", "2", "", List.of("00:Not accredited", "01:CoC accredited"), false));
    list.add(new FileManDD.FieldSpec("69", "P100", "p100", "NUMBER", "FR", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COC ACCREDITATION TEXT", "cocAccreditationText", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "COC ACCREDITATION DATE", "cocAccreditationDate", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MAIL SERVER USER", "mailServerUser", "MULTIPLE", "SEU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "ABSTRACTOR/REGISTRAR", "abstractorRegistrar", "MULTIPLE", "REG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "MIGRATION ACCESS KEY", "migrationAccessKey", "STRING", "ACCESSKEY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "MIGRATION SERVER PATH", "migrationServerPath", "STRING", "SVPATH", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(80);
    addFields_160_1_0(list);
    return new FileManDD.FileSchema("160.1", "ONCOLOGY SITE PARAMETERS", "^ONCO(160.1,", List.copyOf(list));
  }

  private static void addFields_160_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_12_0(list);
    return new FileManDD.FileSchema("160.12", "TYPE OF RECURRENCE", "^ONCO(160.12,", List.copyOf(list));
  }

  private static void addFields_160_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_14_0(list);
    return new FileManDD.FileSchema("160.14", "NON CANCER-DIRECTED SURGERY", "^ONCO(160.14,", List.copyOf(list));
  }

  private static void addFields_160_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ABBREVIATION", "abbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATE/PROVINCE", "stateProvince", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_160_15_0(list);
    return new FileManDD.FileSchema("160.15", "ACOS STATE AT DIAGNOSIS", "^ONCO(160.15,", List.copyOf(list));
  }

  private static void addFields_160_16_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELD", "field", "MULTIPLE", "FIELD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RULES", "rules", "WORD_PROCESSING", "RULES", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_16() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_160_16_0(list);
    return new FileManDD.FileSchema("160.16", "ONCOLOGY DATA EXTRACT FORMAT", "^ONCO(160.16,", List.copyOf(list));
  }

  private static void addFields_160_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELD", "field", "MULTIPLE", "FIELD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RULES", "rules", "WORD_PROCESSING", "RULES", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_160_17_0(list);
    return new FileManDD.FileSchema("160.17", "ONCOLOGY PCE EXTRACT FORMAT", "^ONCO(160.17,", List.copyOf(list));
  }

  private static void addFields_160_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIN", "fin", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CITY", "city", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATE", "state", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "STATUS", "status", "SET_OF_CODES", "99", "1", "", List.of("0:NOT ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("101", "NPI", "npi", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_160_19_0(list);
    return new FileManDD.FileSchema("160.19", "FACILITY", "^ONCO(160.19,", List.copyOf(list));
  }

  private static void addFields_160_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROTECTION", "protection", "SET_OF_CODES", "0", "3", "", List.of("Y:PROTECT ENTRY FROM DELETION", "N:DO NOT PROTECT ENTRY"), true));
    list.add(new FileManDD.FieldSpec("1", "MAIN FORM BODY", "mainFormBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_160_2_0(list);
    return new FileManDD.FileSchema("160.2", "FORMS/INSTRUCTIONS", "^ONCO(160.2,", List.copyOf(list));
  }

  private static void addFields_160_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_3_0(list);
    return new FileManDD.FileSchema("160.3", "PRIMARY PAYER AT DIAGNOSIS", "^ONCO(160.3,", List.copyOf(list));
  }

  private static void addFields_160_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_4_0(list);
    return new FileManDD.FileSchema("160.4", "RECONSTRUCTIVE SURGERY", "^ONCO(160.4,", List.copyOf(list));
  }

  private static void addFields_160_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_6_0(list);
    return new FileManDD.FileSchema("160.6", "SURGICAL APPROACH", "^ONCO(160.6,", List.copyOf(list));
  }

  private static void addFields_160_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NUMBER", "fileNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELDS", "fields", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_160_9_0(list);
    return new FileManDD.FileSchema("160.9", "ONCO MIGRATION MAP", "^ONCO(160.9,", List.copyOf(list));
  }

  private static void addFields_164_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SURGERY CODING", "surgeryCoding", "POINTER", "0", "5", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".065", "REPORTING SITE GROUP", "reportingSiteGroup", "POINTER", "4", "1", "164.14", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PAIRED ORGAN", "pairedOrgan", "SET_OF_CODES", "0", "7", "", List.of("1:LATERALITY CODE REQUIRED"), false));
    list.add(new FileManDD.FieldSpec(".08", "SEX", "sex", "SET_OF_CODES", "0", "8", "", List.of("1:MALE ONLY", "2:FEMALE ONLY"), false));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TNM CODING APPLICABLE", "tnmCodingApplicable", "SET_OF_CODES", "0", "14", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("22", "MM SKIN", "mmSkin", "SET_OF_CODES", "0", "15", "", List.of("1:Applicable"), false));
    list.add(new FileManDD.FieldSpec("29", "T & N CODES", "tNCodes", "POINTER", "0", "11", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AJCC STAGING GROUP", "ajccStagingGroup", "POINTER", "0", "12", "164.33", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "T-CLASS ENCODING", "tClassEncoding", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "N-CLASS ENCODING", "nClassEncoding", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "4TH EDITION N-CLASS ENCODING", "f32_1_4thEditionNClassEncoding", "MULTIPLE", "N4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "STAGE GROUP", "stageGroup", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "EXTENSION CODING", "extensionCoding", "POINTER", "0", "3", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EXTENSION CODE SET-1ST ED", "extensionCodeSet1stEd", "POINTER", "E", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.01", "EXTENSION CODE SET-2ND ED", "extensionCodeSet2ndEd", "POINTER", "E", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.02", "EXTENSION CODE SET-3RD ED", "extensionCodeSet3rdEd", "POINTER", "E", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LYMPH NODE ENCODING", "lymphNodeEncoding", "POINTER", "0", "4", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LYMPH NODE CODE SET-1ST ED", "lymphNodeCodeSet1stEd", "POINTER", "L", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "LYMPH NODE CODE SET-2ND ED", "lymphNodeCodeSet2ndEd", "POINTER", "L", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.02", "LYMPH NODE CODE SET-3RD ED", "lymphNodeCodeSet3rdEd", "POINTER", "L", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "SNOMED ENCODING", "snomedEncoding", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SNOMED DECODING", "snomedDecoding", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "SURGERY CODE SET-1ST ED", "surgeryCodeSet1stEd", "POINTER", "SR", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.01", "SURGERY CODE SET-2ND ED", "surgeryCodeSet2ndEd", "POINTER", "SR", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "AJCC CHAP#-NAME", "ajccChapName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "ajcc cp#", "ajccCp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "4TH EDITION T-CLASS ENCODING", "f101_4thEditionTClassEncoding", "MULTIPLE", "T4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DEFAULT PRIMARY SITE GROUP", "defaultPrimarySiteGroup", "POINTER", "0", "13", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "5TH EDITION T-CODES", "f103_5thEditionTCodes", "MULTIPLE", "T5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "5TH EDITION N-CODES", "f104_5thEditionNCodes", "MULTIPLE", "N5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "5TH EDITION M-CODES", "f105_5thEditionMCodes", "MULTIPLE", "M5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "5TH EDITION T-CODE HELP", "f106_5thEditionTCodeHelp", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SURGERY CODE GROUP-5TH ED", "surgeryCodeGroup5thEd", "POINTER", "0", "16", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "5TH ED-SURGICAL APPROACH CODES", "f108_5thEdSurgicalApproachCodes", "MULTIPLE", "SUA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "5TH EDITION N-CODE HELP", "f109_5thEditionNCodeHelp", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "5TH EDITION M-CODE HELP", "f110_5thEditionMCodeHelp", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "5TH ED-SURGERY PRIMARY SITE", "f111_5thEdSurgeryPrimarySite", "MULTIPLE", "SPS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "5TH ED-SURGICAL MARGINS", "f112_5thEdSurgicalMargins", "MULTIPLE", "SM5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "5TH ED-SCOPE LYMPH NODE SURG", "f113_5thEdScopeLymphNodeSurg", "MULTIPLE", "SC5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "5TH ED-NUMBER LYMPH ND REMOVED", "f114_5thEdNumberLymphNdRemoved", "MULTIPLE", "NL5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "5TH ED-SURGERY OTHER REG SITES", "f115_5thEdSurgeryOtherRegSites", "MULTIPLE", "SO5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "5TH ED-RECONSTRUCTION", "f116_5thEdReconstruction", "MULTIPLE", "RR5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "5TH ED-BIOPSY PROCEDURE CODES", "f117_5thEdBiopsyProcedureCodes", "MULTIPLE", "BP5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "5TH ED-GUIDANCE CODES", "f118_5thEdGuidanceCodes", "MULTIPLE", "GU5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "6TH EDITION (T) CODES", "f119_6thEditionTCodes", "MULTIPLE", "T6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "6TH EDITION (T) CODE HELP", "f120_6thEditionTCodeHelp", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "6TH EDITION (N) CODES", "f121_6thEditionNCodes", "MULTIPLE", "N6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "6TH EDITION (N) CODE HELP", "f122_6thEditionNCodeHelp", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "6TH EDITION (M) CODES", "f123_6thEditionMCodes", "MULTIPLE", "M6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "6TH EDITION (M) CODE HELP", "f124_6thEditionMCodeHelp", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "7TH EDITION (T) CODES", "f125_7thEditionTCodes", "MULTIPLE", "T7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "7TH EDITION (T) CODE HELP", "f126_7thEditionTCodeHelp", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "7TH EDITION (N) CODES", "f127_7thEditionNCodes", "MULTIPLE", "N7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "7TH EDITION (N) CODE HELP", "f128_7thEditionNCodeHelp", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "7TH EDITION (M) CODES", "f129_7thEditionMCodes", "MULTIPLE", "M7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "7TH EDITION (M) CODE HELP", "f130_7thEditionMCodeHelp", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "SCHEMA DISCRIMINATOR CODE", "schemaDiscriminatorCode", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "SCHEMA DISCRIMINATOR HELP", "schemaDiscriminatorHelp", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "RX HOSP AND SUMM SURG BREAST", "rxHospAndSummSurgBreast", "MULTIPLE", "RXSB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "RX HOSP AND SUMM RECON BREAST", "rxHospAndSummReconBreast", "MULTIPLE", "RXREC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(64);
    addFields_164_0(list);
    return new FileManDD.FileSchema("164", "ICDO TOPOGRAPHY", "^ONCO(164,", List.copyOf(list));
  }

  private static void addFields_164_08_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ICDO-2 SITE", "icdo2Site", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "*SYSTEM", "system", "SET_OF_CODES", "0", "5", "", List.of("00-14:HEAD & NECK", "15-26:DIGESTIVE", "30-39:RESPIRATORY", "40-49:MUSCULOSKELETAL", "50-:BREAST", "51-58:GYNECOLOGIC", "60-68:GENITOURINARY", "69-:OPTHALMIC", "70-72:NERVOUS", "73-75:ENDOCRINE", "76-:OTHER ILL/DEFINED", "77-:LYMPH"), false));
    list.add(new FileManDD.FieldSpec("5", "REPORTING GROUP", "reportingGroup", "POINTER", "0", "4", "164.14", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TOT#", "tot", "NUMBER", "CC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ANAL", "anal", "NUMBER", "CC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "NON-ANALYTIC", "nonAnalytic", "NUMBER", "CC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "WHITE-MALE", "whiteMale", "NUMBER", "RS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "WHITE-FEMALE", "whiteFemale", "NUMBER", "RS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BLACK-MALE", "blackMale", "NUMBER", "RS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BLACK-FEMALE", "blackFemale", "NUMBER", "RS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "OTHER-MALE", "otherMale", "NUMBER", "RS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "OTHER-FEMALE", "otherFemale", "NUMBER", "RS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "STAGE 0", "stage0", "NUMBER", "SG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "STAGE I", "stageI", "NUMBER", "SG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "STAGE II", "stageIi", "NUMBER", "SG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "STAGE III", "stageIii", "NUMBER", "SG", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "STAGE IV", "stageIv", "NUMBER", "SG", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "UNSTAGED", "unstaged", "NUMBER", "SG", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "YEAR", "year", "NUMBER", "YR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "N/A", "nA", "NUMBER", "SG", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ICDO-1 SITE", "icdo1Site", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_08() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_164_08_0(list);
    return new FileManDD.FileSchema("164.08", "ICDO-SITES", "^ONCO(164.08,", List.copyOf(list));
  }

  private static void addFields_164_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ICDO-SITE", "icdoSite", "POINTER", "0", "5", "164.08", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TOPOGRAPHY", "topography", "POINTER", "0", "6", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "TN-CODES", "tnCodes", "POINTER", "0", "4", "164.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "T-CLASS ENCODING", "tClassEncoding", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EXTENSION CODE SET-1ST ED", "extensionCodeSet1stEd", "POINTER", "E", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.01", "EXTENSION CODE SET-2ND ED", "extensionCodeSet2ndEd", "POINTER", "E", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.02", "EXTENSION CODE SET-3RD ED", "extensionCodeSet3rdEd", "POINTER", "E", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LYMPH NODE CODE SET-1ST ED", "lymphNodeCodeSet1stEd", "POINTER", "L", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "LYMPH NODE CODE SET-2ND ED", "lymphNodeCodeSet2ndEd", "POINTER", "L", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.02", "LYMPH NODE CODE SET-3RD ED", "lymphNodeCodeSet3rdEd", "POINTER", "L", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "CELL TYPE", "cellType", "SET_OF_CODES", "0", "8", "", List.of("1:Non-Hodgkin's lymphoma", "2:Hodgkin's disease", "3:Carcinoma", "4:Adenocarcinoma"), false));
  }

  private static FileManDD.FileSchema buildSchema_164_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_164_1_0(list);
    return new FileManDD.FileSchema("164.1", "ICD-O-2 MORPHOLOGY", "^ONCO(164.1,", List.copyOf(list));
  }

  private static void addFields_164_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TOPOGRAPHY CODE GROUP", "topographyCodeGroup", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_14_0(list);
    return new FileManDD.FileSchema("164.14", "ICDO SITE GROUPS FOR REPORTING", "^ONCO(164.14,", List.copyOf(list));
  }

  private static void addFields_164_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_15_0(list);
    return new FileManDD.FileSchema("164.15", "TUMOR MARKERS", "^ONCO(164.15,", List.copyOf(list));
  }

  private static void addFields_164_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_17_0(list);
    return new FileManDD.FileSchema("164.17", "KARNOFSKY'S RATING", "^ONCO(164.17,", List.copyOf(list));
  }

  private static void addFields_164_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GENERIC NAME", "genericName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NSC NUMBER", "nscNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_164_18_0(list);
    return new FileManDD.FileSchema("164.18", "CHEMOTHERAPEUTIC DRUGS", "^ONCO(164.18,", List.copyOf(list));
  }

  private static void addFields_164_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AJCC STAGING", "ajccStaging", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "KEY WORD", "keyWord", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TOPOGRAPHY", "topography", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MORPHOLOGY", "morphology", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EXTENSION CODE SET-1ST ED", "extensionCodeSet1stEd", "POINTER", "E", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.01", "EXTENSION CODE SET-2ND ED", "extensionCodeSet2ndEd", "POINTER", "E", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.02", "EXTENSION CODE SET-3RD ED", "extensionCodeSet3rdEd", "POINTER", "E", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LYMPH NODE CODE SET-1ST ED", "lymphNodeCodeSet1stEd", "POINTER", "L", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "LYMPH NODE CODE SET-2ND ED", "lymphNodeCodeSet2ndEd", "POINTER", "L", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.02", "LYMPH NODE CODE SET-3RD ED", "lymphNodeCodeSet3rdEd", "POINTER", "L", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "GRADE", "grade", "MULTIPLE", "G", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "HISTOLOGIC", "histologic", "SET_OF_CODES", "0", "3", "", List.of("1:Yes", "0:No"), false));
  }

  private static FileManDD.FileSchema buildSchema_164_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_164_2_0(list);
    return new FileManDD.FileSchema("164.2", "SITE-GROUP FOR ONCOLOGY", "^ONCO(164.2,", List.copyOf(list));
  }

  private static void addFields_164_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SITE", "site", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_164_3_0(list);
    return new FileManDD.FileSchema("164.3", "OTHER STAGING FOR ONCOLOGY", "^ONCO(164.3,", List.copyOf(list));
  }

  private static void addFields_164_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "T-CLASS ENCODING", "tClassEncoding", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "N-CLASS ENCODING", "nClassEncoding", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STAGE GROUPING", "stageGrouping", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "M-CLASS ENCODING", "mClassEncoding", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "4TH EDITION M-CLASS ENCODING", "f5_4thEditionMClassEncoding", "MULTIPLE", "M4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "5TH EDITION T-CODE HELP", "f6_5thEditionTCodeHelp", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "5TH EDITION N-CODE HELP", "f7_5thEditionNCodeHelp", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "5TH EDITION M-CODE HELP", "f8_5thEditionMCodeHelp", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "6TH EDITION (T) CODES", "f10_6thEditionTCodes", "MULTIPLE", "T6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "6TH EDITION (T) CODE HELP", "f11_6thEditionTCodeHelp", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "6TH EDITION (N) CODES", "f12_6thEditionNCodes", "MULTIPLE", "N6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "6TH EDITION (N) CODE HELP", "f13_6thEditionNCodeHelp", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "6TH EDITION (M) CODES", "f14_6thEditionMCodes", "MULTIPLE", "M6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "6TH EDITION (M) CODE HELP", "f15_6thEditionMCodeHelp", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "7TH EDITION (T) CODES", "f16_7thEditionTCodes", "MULTIPLE", "T7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "7TH EDITION (T) CODE HELP", "f17_7thEditionTCodeHelp", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "7TH EDITION (N) CODES", "f18_7thEditionNCodes", "MULTIPLE", "N7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "7TH EDITION (N) CODE HELP", "f19_7thEditionNCodeHelp", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "7TH EDITION (M) CODES", "f20_7thEditionMCodes", "MULTIPLE", "M7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "7TH EDITION (M) CODE HELP", "f21_7thEditionMCodeHelp", "WORD_PROCESSING", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_164_33_0(list);
    return new FileManDD.FileSchema("164.33", "AJCC STAGING GROUPS", "^ONCO(164.33,", List.copyOf(list));
  }

  private static void addFields_164_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "X-REF", "xRef", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_4_0(list);
    return new FileManDD.FileSchema("164.4", "COMMON CANCERS", "^ONCO(164.4,", List.copyOf(list));
  }

  private static void addFields_164_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DAM EQUIVALENT", "damEquivalent", "POINTER", "0", "2", "164.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_164_42_0(list);
    return new FileManDD.FileSchema("164.42", "PRIMARY CANCER STATUS CODE", "^ONCO(164.42,", List.copyOf(list));
  }

  private static void addFields_164_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CODE", "code", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXPLANATION", "explanation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_164_43_0(list);
    return new FileManDD.FileSchema("164.43", "GRADE", "^ONCO(164.43,", List.copyOf(list));
  }

  private static void addFields_164_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCHEMA", "schema", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODES", "codes", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_164_44_0(list);
    return new FileManDD.FileSchema("164.44", "ONCOLOGY GRADE TABLES", "^ONCO(164.44,", List.copyOf(list));
  }

  private static void addFields_164_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EQUIVALENT MANUAL CODE", "equivalentManualCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STAGE TYPE", "stageType", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_164_45_0(list);
    return new FileManDD.FileSchema("164.45", "AJCC STAGE GROUP", "^ONCO(164.45,", List.copyOf(list));
  }

  private static void addFields_164_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_46_0(list);
    return new FileManDD.FileSchema("164.46", "RACE CODE FOR ONCOLOGY", "^ONCO(164.46,", List.copyOf(list));
  }

  private static void addFields_164_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCHEMA ID", "schemaId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCHEMA NAME", "schemaName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SCHEMA DISCRIMINATOR 1 CODE", "schemaDiscriminator1Code", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SCHEMA DISCRIMINATOR 2 CODE", "schemaDiscriminator2Code", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_164_47_0(list);
    return new FileManDD.FileSchema("164.47", "ONCOLOGY SCHEMA DISCRIMINATOR CODES", "^ONCO(164.47,", List.copyOf(list));
  }

  private static void addFields_164_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "CODE SET TYPE", "codeSetType", "SET_OF_CODES", "0", "5", "", List.of("E:EXTENSION", "L:LYMPH NODES", "S:SURGERY"), false));
    list.add(new FileManDD.FieldSpec("1", "EDITION", "edition", "SET_OF_CODES", "0", "2", "", List.of("1:FIRST EDITION", "2:SECOND EDITION", "3:THIRD EDITION"), false));
    list.add(new FileManDD.FieldSpec("3", "NEXT EDITION CODE SET", "nextEditionCodeSet", "POINTER", "0", "4", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CODE/DESCRIPTION", "codeDescription", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_164_5_0(list);
    return new FileManDD.FileSchema("164.5", "SEER CODE SET", "^ONCO(164.5,", List.copyOf(list));
  }

  private static void addFields_164_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY SITE", "primarySite", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACTOR", "factor", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_164_52_0(list);
    return new FileManDD.FileSchema("164.52", "ONC CS SITE-SPECIFIC FACTORS", "^ONCO(164.52,", List.copyOf(list));
  }

  private static void addFields_164_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_6_0(list);
    return new FileManDD.FileSchema("164.6", "TYPE OF STAGING SYSTEM (PEDIATRIC)", "^ONCO(164.6,", List.copyOf(list));
  }

  private static void addFields_164_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_7_0(list);
    return new FileManDD.FileSchema("164.7", "RADIATION TREATMENT VOLUME", "^ONCO(164.7,", List.copyOf(list));
  }

  private static void addFields_164_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_8_0(list);
    return new FileManDD.FileSchema("164.8", "RADIATION COMPLETION STATUS", "^ONCO(164.8,", List.copyOf(list));
  }

  private static void addFields_164_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_81_0(list);
    return new FileManDD.FileSchema("164.81", "ONCO RADIATION EXTERNAL BEAM", "^ONCO(164.81,", List.copyOf(list));
  }

  private static void addFields_164_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_82_0(list);
    return new FileManDD.FileSchema("164.82", "ONCO RADIATION TREATMENT VOLUME", "^ONCO(164.82,", List.copyOf(list));
  }

  private static void addFields_164_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_83_0(list);
    return new FileManDD.FileSchema("164.83", "ONCO RADIATION TO DRAINING LN", "^ONCO(164.83,", List.copyOf(list));
  }

  private static void addFields_164_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_164_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_84_0(list);
    return new FileManDD.FileSchema("164.84", "ONCO RADIATION TREATMENT MODALITY", "^ONCO(164.84,", List.copyOf(list));
  }

  private static void addFields_164_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_164_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_164_9_0(list);
    return new FileManDD.FileSchema("164.9", "WHO HISTOLOGICAL CLASSIFICATION", "^ONCO(164.9,", List.copyOf(list));
  }

  private static void addFields_165_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONTACT", "contact", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "FIRST-LAST", "firstLast", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS 1", "streetAddress1", "STRING", ".11", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS 2", "streetAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS 3", "streetAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".119", "ZIP CODE", "zipCode", "POINTER", ".11", "9", "5.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1211", "TEMPORARY ADDRESS 1", "temporaryAddress1", "STRING", ".121", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1212", "TEMPORARY ADDRESS 2", "temporaryAddress2", "STRING", ".121", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1213", "TEMPORARY ADDRESS 3", "temporaryAddress3", "STRING", ".121", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "START DATE OF TEMP ADDRESS", "startDateOfTempAddress", "DATE_FM", ".121", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1218", "END DATE OF TEMP ADDRESS", "endDateOfTempAddress", "DATE_FM", ".121", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1219", "TEMPORARY ZIP CODE", "temporaryZipCode", "POINTER", ".121", "9", "5.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE", "phone", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "OFFICE PHONE", "officePhone", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PHONE #3", "phone3", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE #4", "phone4", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:PATIENT", "2:PHYSICIAN", "3:CONTACT PERSON", "4:INSTITUTION", "5:OTHER", "6:GOVERNMENT AGENCY"), true));
    list.add(new FileManDD.FieldSpec("2", "TITLE", "title", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMENTS", "comments", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "VA HOSPITAL #", "vaHospital", "POINTER", "VA", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "VA PROVIDER #", "vaProvider", "POINTER", "VA", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NPI", "npi", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "POSTAL CODE CONVERSION FLAG", "postalCodeConversionFlag", "SET_OF_CODES", "0", "6", "", List.of("1:Converted", "2:Unconverted"), false));
  }

  private static FileManDD.FileSchema buildSchema_165() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_165_0(list);
    return new FileManDD.FileSchema("165", "ONCOLOGY CONTACT", "^ONCO(165,", List.copyOf(list));
  }

  private static void addFields_165_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAIN FORM BODY", "mainFormBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FORM TYPE", "formType", "SET_OF_CODES", "0", "2", "", List.of("1:PATIENT", "2:PHYSICIAN", "3:NEXT OF KIN", "4:INSTITUTION", "5:TUMOR REGISTRAR", "6:DEATH INQUIRY"), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_165_1_0(list);
    return new FileManDD.FileSchema("165.1", "FOLLOW-UP FORM LETTER", "^ONCO(165.1,", List.copyOf(list));
  }

  private static void addFields_165_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "GEOCODE", "geocode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ISO COUNTRY CODE", "isoCountryCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "USPS STATE CODE", "uspsStateCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "XREF", "xref", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_165_2_0(list);
    return new FileManDD.FileSchema("165.2", "GEOCODES", "^ONCO(165.2,", List.copyOf(list));
  }

  private static void addFields_165_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_165_3_0(list);
    return new FileManDD.FileSchema("165.3", "CLASS OF CASE", "^ONCO(165.3,", List.copyOf(list));
  }

  private static void addFields_165_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE/GP", "siteGp", "POINTER", "0", "1", "164.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".0101", "PRIMARY SITE/GP", "primarySiteGp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".015", "SELECTED SITES", "selectedSites", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".017", "SYSTEMS", "systems", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "160", List.of(), true));
    list.add(new FileManDD.FieldSpec(".022", "ICDO-SITE", "icdoSite", "POINTER", "0", "22", "164.08", List.of(), true));
    list.add(new FileManDD.FieldSpec(".023", "PRIMARY SITE CODE PREFIX", "primarySiteCodePrefix", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".025", "PATIENT ID", "patientId", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORTING FACILITY", "reportingFacility", "POINTER", "0", "3", "160.19", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CLASS OF CASE", "classOfCase", "POINTER", "0", "4", "165.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".041", "CLASS NO.", "classNo", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".042", "CLASS CATEGORY", "classCategory", "SET_OF_CODES", "0", "20", "", List.of("0:NONANALYTIC", "1:ANALYTIC"), true));
    list.add(new FileManDD.FieldSpec(".043", "ANALYTIC PRIMARY REQ FOLLOWUP", "analyticPrimaryReqFollowup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "SEQUENCE NUMBER", "sequenceNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".061", "ACC/SEQ NUMBER", "accSeqNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ACCESSION YEAR", "accessionYear", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "MEDICAL RECORD NUMBER", "medicalRecordNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".091", "STATUS", "status", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".093", "PLACE OF BIRTH (STATE)", "placeOfBirthState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SEX", "sex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1157", "ST-COUNTY", "stCounty", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "COUNTY", "county", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "RACE", "race", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "RACE-SEX", "raceSex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SEX-RACE", "sexRace", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATE OF INPATIENT ADMISSION", "dateOfInpatientAdmission", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DATE OF INPATIENT DISCHARGE", "dateOfInpatientDischarge", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "TYPE OF REPORTING SOURCE", "typeOfReportingSource", "POINTER", "0", "10", "168", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY SURGEON", "primarySurgeon", "POINTER", "0", "11", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "FOLLOWING PHYSICIAN", "followingPhysician", "POINTER", "0", "12", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "MANAGING PHYSICIAN", "managingPhysician", "POINTER", "0", "13", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "PHYSICIAN #3", "physician3", "POINTER", "0", "14", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "PHYSICIAN #4", "physician4", "POINTER", "0", "15", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE DX", "dateDx", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.1", "DIAGNOSIS EPISODE CARE", "diagnosisEpisodeCare", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "YEAR DX", "yearDx", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AGE AT DX", "ageAtDx", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "DX AGE-GP", "dxAgeGp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DX FACILITY", "dxFacility", "POINTER", "0", "17", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FACILITY REFERRED FROM", "facilityReferredFrom", "POINTER", "0", "18", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FACILITY REFERRED TO", "facilityReferredTo", "POINTER", "0", "19", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PATIENT ADDRESS AT DX", "patientAddressAtDx", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "CITY/TOWN AT DX", "cityTownAtDx", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "PATIENT ADDRESS AT DX - SUPP", "patientAddressAtDxSupp", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "POSTAL CODE AT DX", "postalCodeAtDx", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COUNTY AT DX", "countyAtDx", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MARITAL STATUS AT DX", "maritalStatusAtDx", "SET_OF_CODES", "1", "5", "", List.of("1:Single (never married)", "2:Married (including common law)", "3:Separated", "4:Divorced", "5:Widowed", "6:Unmarried or Domestic Partner", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("12", "PALLIATIVE CARE", "palliativeCare", "SET_OF_CODES", "3.1", "26", "", List.of("0:No palliative care", "1:Surgery", "2:Radiation", "3:Systemic tx", "4:Pain management", "5:Surg, rad, and/or systemic tx w/o pain mgt", "6:Surg, rad, and/or systemic tx w pain mgt", "7:Palliative care, type unknown", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("13", "PALLIATIVE CARE @FAC", "palliativeCareFac", "SET_OF_CODES", "3.1", "27", "", List.of("0:No palliative care", "1:Surgery", "2:Radiation", "3:Systemic tx", "4:Pain management", "5:Surg, rad, and/or systemic tx w/o pain mgt", "6:Surg, rad, and/or systemic tx w pain mgt", "7:Palliative care, type unknown", "9:Unk, not stated"), false));
    list.add(new FileManDD.FieldSpec("14", "READMISSION W/I 30 DAYS/SURG", "readmissionWI30DaysSurg", "SET_OF_CODES", "3.1", "28", "", List.of("0:No surgery/not readmitted", "1:Unplanned readmission", "2:Planned readmission", "3:Planned and unplanned readmission", "9:Unknown if surgery or readmission"), false));
    list.add(new FileManDD.FieldSpec("15", "SYSTEMIC/SURGERY SEQUENCE", "systemicSurgerySequence", "SET_OF_CODES", "3.1", "39", "", List.of("0:No systemic and/or surgery", "2:Systemic before surgery", "3:Systemic after surgery", "4:Systemic before and after surgery", "5:Intraoperative systemic", "6:Intraoperative/other before or after surgery", "9:Sequence unknown"), false));
    list.add(new FileManDD.FieldSpec("16", "STATE AT DX", "stateAtDx", "POINTER", "1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SUSPENSE DATE", "suspenseDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PRIMARY PAYER AT DX", "primaryPayerAtDx", "POINTER", "1", "11", "160.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "STAGED BY (CLINICAL STAGE)", "stagedByClinicalStage", "POINTER", "3", "32", "165.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PRIMARY SITE", "primarySite", "POINTER", "2", "1", "164", List.of(), true));
    list.add(new FileManDD.FieldSpec("20.1", "PRIMARY SITE CODE", "primarySiteCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CASEFINDING SOURCE", "casefindingSource", "POINTER", "1", "6", "166", List.of(), true));
    list.add(new FileManDD.FieldSpec("21.5", "INFRA/SUPRA", "infraSupra", "SET_OF_CODES", "2", "7", "", List.of("I:INFRATENTORIAL", "S:SUPRATENTORIAL"), true));
    list.add(new FileManDD.FieldSpec("21.51", "IRIS/CILIARY BODY", "irisCiliaryBody", "SET_OF_CODES", "2", "22", "", List.of("I:Iris", "C:Ciliary body"), false));
    list.add(new FileManDD.FieldSpec("21.52", "UPPER/LOWER", "upperLower", "SET_OF_CODES", "24", "4", "", List.of("U:Upper 2/3", "L:Lower 1/3"), false));
    list.add(new FileManDD.FieldSpec("22", "HISTOLOGY (ICD-O-2)", "histologyIcdO2", "POINTER", "2", "3", "164.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "ICDO HISTOLOGY-CODE", "icdoHistologyCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "PAPILLARY/FOLLICULAR", "papillaryFollicular", "SET_OF_CODES", "2", "4", "", List.of("P:PAPILLARY", "F:FOLLICULAR"), false));
    list.add(new FileManDD.FieldSpec("22.3", "HISTOLOGY (ICD-O-3)", "histologyIcdO3", "POINTER", "2.2", "3", "169.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.4", "BEHAVIOR CODE", "behaviorCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "RECONSTRUCTION/RESTORATION", "reconstructionRestoration", "STRING", "3", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "GRADE/DIFFERENTIATION", "gradeDifferentiation", "POINTER", "2", "5", "164.43", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.1", "GRADE PATH SYSTEM", "gradePathSystem", "SET_OF_CODES", "2.3", "1", "", List.of("2:Two-Grade System", "3:Three-Grade System", "4:Four-Grade System"), false));
    list.add(new FileManDD.FieldSpec("24.2", "GRADE PATH VALUE", "gradePathValue", "SET_OF_CODES", "2.3", "2", "", List.of("1:Recorded as Grade I or 1", "2:Recorded as Grade II or 2", "3:Recorded as Grade III or 3", "4:Recorded as Grade IV or 4"), false));
    list.add(new FileManDD.FieldSpec("24.3", "GRADE CLINICAL", "gradeClinical", "STRING", "2.3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.4", "GRADE PATHOLOGICAL", "gradePathological", "STRING", "2.3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "GRADE POST THERAPY PATH (YP)", "gradePostTherapyPathYp", "STRING", "2.3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.6", "GRADE POST THERAPY CLIN (YC)", "gradePostTherapyClinYc", "STRING", "2.3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TNM FORM ASSIGNED", "tnmFormAssigned", "STRING", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "TUMOR MARKER 1", "tumorMarker1", "POINTER", "24", "2", "164.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "TUMOR MARKER 2", "tumorMarker2", "POINTER", "24", "3", "164.15", List.of(), false));
  }

  private static void addFields_165_5_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("25.3", "TUMOR MARKER 3", "tumorMarker3", "POINTER", "24", "7", "164.15", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DIAGNOSTIC CONFIRMATION", "diagnosticConfirmation", "SET_OF_CODES", "2", "6", "", List.of("1:Positive histology", "2:Positive cytology", "3:Pos hist + pos immunophenotyping + pos genetic", "4:Positive microscopic", "5:Positive lab test", "6:Direct visual", "7:Rad/other imaging", "8:Clinical dx only", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("27", "HISTO-MORPHOLOGY", "histoMorphology", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "LATERALITY", "laterality", "SET_OF_CODES", "2", "8", "", List.of("0:Not a paired site", "1:Right", "2:Left", "3:One side involved, right/left not specified", "4:Bilateral involvement, side of origin unknown", "5:Paired site, midline tumor", "9:Paired site, no laterality information"), false));
    list.add(new FileManDD.FieldSpec("29", "TUMOR SIZE", "tumorSize", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.1", "TUMOR SIZE/EXT EVAL (CS)", "tumorSizeExtEvalCs", "STRING", "CS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.2", "TUMOR SIZE (CS)", "tumorSizeCs", "STRING", "CS1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.3", "TUMOR SIZE SUMMARY", "tumorSizeSummary", "NUMBER", "2.1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.4", "TUMOR SIZE CLINICAL", "tumorSizeClinical", "NUMBER", "2.1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.5", "TUMOR SIZE PATHOLOGIC", "tumorSizePathologic", "NUMBER", "2.1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.9", "EXTENSION LIST USED", "extensionListUsed", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "EXTENSION", "extension", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "PATHOLOGIC EXTENSION", "pathologicExtension", "NUMBER", "2.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "EXTENSION (CS)", "extensionCs", "STRING", "CS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.5", "PERIPHERAL BLOOD INVOLVEMENT", "peripheralBloodInvolvement", "SET_OF_CODES", "24", "5", "", List.of("B0:Absence of significant involvement, 5% or less atypical", "B0a:Clone negative", "B0b:Clone positive", "B1:Low blood tumor burden, > 5% atypical", "B1a:Clone negative", "B1b:Clone positive", "B2:High blood tumor burden"), false));
    list.add(new FileManDD.FieldSpec("30.9", "LYMPH NODE LIST USED", "lymphNodeListUsed", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LYMPH NODES", "lymphNodes", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "LYMPH NODES (CS)", "lymphNodesCs", "STRING", "CS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "REGIONAL LYMPH NODES POSITIVE", "regionalLymphNodesPositive", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "LYMPH NODES EVAL (CS)", "lymphNodesEvalCs", "STRING", "CS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REGIONAL LYMPH NODES EXAMINED", "regionalLymphNodesExamined", "NUMBER", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.1", "#NODES EXAMINED", "nodesExamined", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SITE OF DISTANT METASTASIS #1", "siteOfDistantMetastasis1", "SET_OF_CODES", "2", "14", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central nervous system", "7:Skin", "8:Lymph nodes (distant)", "9:Other/Gen/Carcinomatosis/Unkn"), false));
    list.add(new FileManDD.FieldSpec("34.1", "SITE OF DISTANT METASTASIS #2", "siteOfDistantMetastasis2", "SET_OF_CODES", "2", "15", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central nervous system", "7:Skin", "8:Lymph nodes (distant)", "9:Other/Gen/Carcinomatosis/Unkn"), false));
    list.add(new FileManDD.FieldSpec("34.2", "SITE OF DISTANT METASTASIS #3", "siteOfDistantMetastasis3", "SET_OF_CODES", "2", "16", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central nervous system", "7:Skin", "8:Lymph nodes (distant)", "9:Other/Gen/Carcinomatosis/Unkn"), false));
    list.add(new FileManDD.FieldSpec("34.3", "METS AT DX (CS)", "metsAtDxCs", "STRING", "CS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.31", "METS AT DX-BONE", "metsAtDxBone", "SET_OF_CODES", "CS1", "20", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.32", "METS AT DX-BRAIN", "metsAtDxBrain", "SET_OF_CODES", "CS1", "21", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.33", "METS AT DX-LIVER", "metsAtDxLiver", "SET_OF_CODES", "CS1", "22", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.34", "METS AT DX-LUNG", "metsAtDxLung", "SET_OF_CODES", "CS1", "23", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.35", "METS AT DX-DISTANT LN", "metsAtDxDistantLn", "SET_OF_CODES", "CS1", "24", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.36", "METS AT DX-OTHER", "metsAtDxOther", "SET_OF_CODES", "CS1", "25", "", List.of("0:None", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("34.4", "METS EVAL (CS)", "metsEvalCs", "STRING", "CS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "SEER SUMMARY STAGE 2000", "seerSummaryStage2000", "SET_OF_CODES", "2", "17", "", List.of("0:In situ", "1:Localized", "2:Regional by direct extension", "3:Regional to lymph nodes", "4:Regional by extension & to nodes", "5:Regional, NOS", "7:Distant metastasis/systemic disease", "8:NA/Benign", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("35.1", "SEER SUMMARY STAGE ABBREVIATED", "seerSummaryStageAbbreviated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "AJCC STAGING BASIS", "ajccStagingBasis", "SET_OF_CODES", "2", "18", "", List.of("C:Clinical-diagnostic", "P:Pathological (Post-surgical)", "R:Retreatment Staging", "A:Autopsy", "S:Surgical Evaluative"), false));
    list.add(new FileManDD.FieldSpec("37", "TNM CLINICAL", "tnmClinical", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "CLINICAL T", "clinicalT", "STRING", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.2", "CLINICAL N", "clinicalN", "STRING", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.3", "CLINICAL M", "clinicalM", "STRING", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.9", "AUTOMATIC STAGING OVERRIDDEN", "automaticStagingOverridden", "SET_OF_CODES", "24", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("38", "STAGE GROUP CLINICAL", "stageGroupClinical", "STRING", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.1", "GP-I AJCC SUMMARY STAGE", "gpIAjccSummaryStage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.2", "GP-II AJCC SUMMARY STAGE", "gpIiAjccSummaryStage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.3", "GP-III AJCC SUMMARY STAGE", "gpIiiAjccSummaryStage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.4", "GP-IV AJCC SUMMARY STAGE", "gpIvAjccSummaryStage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.5", "STAGE GROUPING-AJCC", "stageGroupingAjcc", "SET_OF_CODES", "2", "28", "", List.of("0:0", "I:I", "II:II", "III:III", "IV:IV", "U:Unk/Uns", "NA:NA"), false));
    list.add(new FileManDD.FieldSpec("39", "OTHER STAGING SYSTEM", "otherStagingSystem", "POINTER", "2", "21", "164.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "STAGE GROUP BEST", "stageGroupBest", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.1", "TNM BEST", "tnmBest", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.2", "STAGED BY", "stagedBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ASSOCIATED WITH HIV", "associatedWithHiv", "SET_OF_CODES", "2", "23", "", List.of("1:Yes", "2:No", "999:Unknown"), false));
    list.add(new FileManDD.FieldSpec("42", "TREATMENT ABBREVIATED", "treatmentAbbreviated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "TREATMENT", "treatment", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "TNM FORM COMPLETED", "tnmFormCompleted", "STRING", "7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.1", "SSF1", "ssf1", "STRING", "CS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.101", "SSF10", "ssf10", "STRING", "CS2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.11", "SSF11", "ssf11", "STRING", "CS2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.12", "SSF12", "ssf12", "STRING", "CS2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.13", "SSF13", "ssf13", "STRING", "CS2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.14", "SSF14", "ssf14", "STRING", "CS2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.15", "SSF15", "ssf15", "STRING", "CS2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.16", "SSF16", "ssf16", "STRING", "CS2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.17", "SSF17", "ssf17", "STRING", "CS2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.18", "SSF18", "ssf18", "STRING", "CS2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.19", "SSF19", "ssf19", "STRING", "CS2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.2", "SSF2", "ssf2", "STRING", "CS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.201", "SSF20", "ssf20", "STRING", "CS2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.21", "SSF21", "ssf21", "STRING", "CS2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.22", "SSF22", "ssf22", "STRING", "CS2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.23", "SSF23", "ssf23", "STRING", "CS2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.24", "SSF24", "ssf24", "STRING", "CS2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.25", "SSF25", "ssf25", "STRING", "CS2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.3", "SSF3", "ssf3", "STRING", "CS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.4", "SSF4", "ssf4", "STRING", "CS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.5", "SSF5", "ssf5", "STRING", "CS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.6", "SSF6", "ssf6", "STRING", "CS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.7", "SSF7", "ssf7", "STRING", "CS2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.8", "SSF8", "ssf8", "STRING", "CS2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.9", "SSF9", "ssf9", "STRING", "CS2", "3", "", List.of(), false));
  }

  private static void addFields_165_5_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("45", "PERFORMANCE STATUS", "performanceStatus", "SET_OF_CODES", "2", "24", "", List.of("100:NORMAL", "90:MINOR SYMTOMS", "80:ACTIVITY W EFFORT", "70:NO WORK/SELF CARE", "60:OCCASIONAL ASSIST", "50:CONSIDERABLE ASSIST", "40:DISABLED/SPECIAL CARE", "30:SEVERLY DISABLED/HOSP", "20:VERY SICK/HOSP", "10:MORIBUND", "0:DEAD"), false));
    list.add(new FileManDD.FieldSpec("46", "CAP PROTOCOL REVIEW", "capProtocolReview", "SET_OF_CODES", "7", "19", "", List.of("0:Failed", "1:Complied", "9:NA or exempt"), false));
    list.add(new FileManDD.FieldSpec("47", "CAP TEXT", "capText", "STRING", "7", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "OTHER PRIMARY SITES", "otherPrimarySites", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "DATE 1ST CRS RX COC", "date1stCrsRxCoc", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.1", "FIRST TREATMENT DT-DATE DX", "firstTreatmentDtDateDx", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.9", "DATE INITIAL RX SEER", "dateInitialRxSeer", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "MOST DEFINITIVE SURG DATE", "mostDefinitiveSurgDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "SURGERY HOSPITAL", "surgeryHospital", "POINTER", "3", "2", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.2", "SURGERY OF PRIMARY @FAC (R)", "surgeryOfPrimaryFacR", "STRING", "3.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.3", "MOST DEFINITIVE SURG @FAC DATE", "mostDefinitiveSurgFacDate", "DATE_FM", "3.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DATE RADIATION STARTED", "dateRadiationStarted", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.1", "RADIATION HOSPITAL", "radiationHospital", "POINTER", "3", "5", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.2", "RADIATION", "radiation", "SET_OF_CODES", "3", "6", "", List.of("0:None", "1:Beam radiation", "2:Radioactive implants", "3:Radioisotopes", "4:Beam + implants or radioisotopes", "5:Radiation, NOS", "7:Refused radiation", "8:Recommended, unknown if given", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("51.3", "RADIATION/SURGERY SEQUENCE", "radiationSurgerySequence", "SET_OF_CODES", "3", "7", "", List.of("0:No rad and/or surgery", "2:Rad before surgery", "3:Rad after surgery", "4:Rad both before/after surgery", "5:Intraoperative rad", "6:Intraoperative rad w rad before/after surgery", "9:Sequence unknown"), false));
    list.add(new FileManDD.FieldSpec("51.4", "RADIATION @FACILITY", "radiationFacility", "SET_OF_CODES", "3.1", "12", "", List.of("0:None", "1:Beam radiation", "2:Radioactive implants", "3:Radioisotopes", "4:Beam + implants or radioisotopes", "5:Radiation, NOS", "7:Refused radiation", "8:Recommended, unknown if given", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("51.5", "RADIATION @FACILITY DATE", "radiationFacilityDate", "DATE_FM", "3.1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RADIATION THERAPY TO CNS DATE", "radiationTherapyToCnsDate", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "RADIATION THERAPY TO CNS HOSP", "radiationTherapyToCnsHosp", "POINTER", "3", "9", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.2", "RADIATION THERAPY TO CNS", "radiationTherapyToCns", "SET_OF_CODES", "3", "10", "", List.of("0:No radiation to CNS", "1:Radiation", "7:Patient refused radiation", "8:Radiation recommended, unk if admin", "9:Unknown/NA"), false));
    list.add(new FileManDD.FieldSpec("53", "CHEMOTHERAPY DATE", "chemotherapyDate", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.1", "CHEMOTHERAPY HOSPITAL", "chemotherapyHospital", "POINTER", "3", "12", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.2", "CHEMOTHERAPY", "chemotherapy", "SET_OF_CODES", "3", "13", "", List.of("00:None", "01:Chemotherapy, NOS", "02:Single-agent", "03:Multiagent", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("53.3", "CHEMOTHERAPY @FAC", "chemotherapyFac", "SET_OF_CODES", "3.1", "14", "", List.of("00:None", "01:Chemotherapy, NOS", "02:Single-agent", "03:Multiagent", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("53.4", "CHEMOTHERAPY @FAC DATE", "chemotherapyFacDate", "DATE_FM", "3.1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "HORMONE THERAPY DATE", "hormoneTherapyDate", "DATE_FM", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.1", "HORMONE THERAPY HOSPITAL", "hormoneTherapyHospital", "POINTER", "3", "15", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.2", "HORMONE THERAPY", "hormoneTherapy", "SET_OF_CODES", "3", "16", "", List.of("00:None", "01:Hormone therapy", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("54.3", "HORMONE THERAPY @FAC", "hormoneTherapyFac", "SET_OF_CODES", "3.1", "16", "", List.of("00:None", "01:Hormone therapy", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("54.4", "HORMONE THERAPY @FAC DATE", "hormoneTherapyFacDate", "DATE_FM", "3.1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "IMMUNOTHERAPY DATE", "immunotherapyDate", "DATE_FM", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.1", "IMMUNOTHERAPY HOSPITAL", "immunotherapyHospital", "POINTER", "3", "18", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.2", "IMMUNOTHERAPY", "immunotherapy", "SET_OF_CODES", "3", "19", "", List.of("00:None", "01:Immunotherapy", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("55.3", "IMMUNOTHERAPY @FAC", "immunotherapyFac", "SET_OF_CODES", "3.1", "18", "", List.of("00:None", "01:Immunotherapy", "82:Not administered/contraindicated", "85:Pt died prior to tx", "86:Recommended, not admin, no reason given", "87:Refusal", "88:Recommended, unknown if admin", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("55.4", "IMMUNOTHERAPY @FAC DATE", "immunotherapyFacDate", "DATE_FM", "3.1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "NUMBER OF TXS TO THIS VOLUME", "numberOfTxsToThisVolume", "NUMBER", "3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "OTHER TREATMENT START DATE", "otherTreatmentStartDate", "DATE_FM", "3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.1", "OTHER TREATMENT HOSPITAL", "otherTreatmentHospital", "POINTER", "3", "24", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.2", "OTHER TREATMENT", "otherTreatment", "SET_OF_CODES", "3", "25", "", List.of("0:None", "1:Other", "2:Other - Experimental", "3:Other - Double Blind", "6:Other - Unproven", "7:Refusal", "8:Recommended, unknown if administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("57.3", "OTHER TREATMENT @FAC", "otherTreatmentFac", "SET_OF_CODES", "3.1", "20", "", List.of("0:None", "1:Other", "2:Other - Experimental", "3:Other - Double Blind", "6:Other - Unproven", "7:Refusal", "8:Recommended, unknown if administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("57.4", "OTHER TREATMENT @FACILITY DATE", "otherTreatmentFacilityDate", "DATE_FM", "3.1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REASON NO SURGERY OF PRIMARY", "reasonNoSurgeryOfPrimary", "SET_OF_CODES", "3", "26", "", List.of("0:Surgery performed", "1:Not part of 1st course", "2:Contraindicated", "5:Pt died prior to surgery", "6:Recommended, not performed, no reason given", "7:Refusal", "8:Recommended, unknown if performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("58.1", "SURGICAL DX/STAGING PROC", "surgicalDxStagingProc", "STRING", "3", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.2", "SURGERY OF PRIMARY (R)", "surgeryOfPrimaryR", "NUMBER", "3", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.3", "SURGICAL DX/STAGING PROC DATE", "surgicalDxStagingProcDate", "DATE_FM", "3", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.4", "SURG DX/STAGING PROC @FAC", "surgDxStagingProcFac", "STRING", "3.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.5", "SURG DX/STAGING PROC @FAC DATE", "surgDxStagingProcFacDate", "DATE_FM", "3.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.6", "RX SUMM--SURG PRIMSITE 03-2022", "rxSummSurgPrimsite032022", "STRING", "3.1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.7", "RX HOSP--SURG PRIMSITE 03-2022", "rxHospSurgPrimsite032022", "STRING", "3.1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.8", "RX HOSP--SURG PRIM SITE 2023", "rxHospSurgPrimSite2023", "STRING", "3.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.9", "RX SUMM--SURG PRIM SITE 2023", "rxSummSurgPrimSite2023", "STRING", "3.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "SURGICAL MARGINS", "surgicalMargins", "SET_OF_CODES", "3", "28", "", List.of("0:No residual tumor", "1:Residual tumor, NOS", "2:Microscopic residual tumor", "3:Macroscopic residual tumor", "7:Margins not evaluable", "8:No primary site surgery", "9:Unknown or NA"), false));
    list.add(new FileManDD.FieldSpec("60", "SUBSEQUENT COURSE OF TREATMENT", "subsequentCourseOfTreatment", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PID#", "pid", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "QA SELECTED", "qaSelected", "SET_OF_CODES", "7", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("63", "QA REVIEW", "qaReview", "SET_OF_CODES", "7", "8", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("64", "QA DATE", "qaDate", "DATE_FM", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.1", "QA REVIEWER", "qaReviewer", "POINTER", "7", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.2", "QA FINDINGS", "qaFindings", "WORD_PROCESSING", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PHYSICIAN'S STAGE", "physicianSStage", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PHYSICIAN STAGING", "physicianStaging", "POINTER", "7", "11", "165", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "ACOS #", "acos", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "STATE HOSPITAL #", "stateHospital", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "MULTIPLE TUMORS", "multipleTumors", "NUMBER", "2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.1", "FAMILY HISTORY", "familyHistory", "SET_OF_CODES", "2", "32", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("69.2", "DIFFUSE RETINAL INVOLVEMENT", "diffuseRetinalInvolvement", "SET_OF_CODES", "3", "30", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("69.3", "MULTIMODALITY THERAPY (CLIN)", "multimodalityTherapyClin", "SET_OF_CODES", "7", "16", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("69.4", "MULTIMODALITY THERAPY", "multimodalityTherapy", "SET_OF_CODES", "7", "17", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("70", "DATE OF FIRST RECURRENCE", "dateOfFirstRecurrence", "DATE_FM", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "TYPE OF FIRST RECURRENCE", "typeOfFirstRecurrence", "POINTER", "5", "2", "160.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.1", "DISTANT SITE 1", "distantSite1", "SET_OF_CODES", "5", "3", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central Nervous System", "7:Skin", "8:Lymph Nodes (Distant)", "9:Other/Generalized/NOS"), false));
    list.add(new FileManDD.FieldSpec("71.2", "DISTANT SITE 2", "distantSite2", "SET_OF_CODES", "5", "4", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central Nervous System", "7:Skin", "8:Lymph Nodes (Distant)", "9:Other/Generalized/NOS"), false));
    list.add(new FileManDD.FieldSpec("71.3", "DISTANT SITE 3", "distantSite3", "SET_OF_CODES", "5", "5", "", List.of("0:None", "1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Central Nervous System", "7:Skin", "8:Lymph Nodes (Distant)", "9:Other/Generalized/NOS"), false));
    list.add(new FileManDD.FieldSpec("71.4", "OTHER TYPE OF FIRST RECURRENCE", "otherTypeOfFirstRecurrence", "POINTER", "5", "6", "160.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "SUBSEQUENT RECURRENCES", "subsequentRecurrences", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "TUMOR STATUS", "tumorStatus", "MULTIPLE", "TS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "SURGICAL APPROACH (R)", "surgicalApproachR", "NUMBER", "3", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "REASON FOR NO RADIATION", "reasonForNoRadiation", "SET_OF_CODES", "3", "35", "", List.of("0:Radiation administered", "1:Not part of 1st course", "2:Contraindicated", "5:Pt died prior to tx", "6:Recommended, not admin, no reason given", "7:Refusal", "8:Recommended, unknown if admin", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("76", "REASON FOR NO CHEMOTHERAPY", "reasonForNoChemotherapy", "SET_OF_CODES", "3", "36", "", List.of("0:Chemo administered", "1:Chemo not recommended", "2:Contraindicated, autopsy-only cases", "6:Reason unk", "7:Pt refused chemo", "8:Chemo recommended, unk if administered", "9:Unk if administered, death cert-only cases"), false));
    list.add(new FileManDD.FieldSpec("77", "REASON FOR NO HORMONE THERAPY", "reasonForNoHormoneTherapy", "SET_OF_CODES", "3", "37", "", List.of("0:HT administered", "1:HT not recommended", "2:Contraindicated, autopsy-only cases", "6:Reason unk", "7:Pt refused HT", "8:HT recommended, unk if administered", "9:Unk if administered, death cert-only cases"), false));
  }

  private static void addFields_165_5_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("78", "CONVERTED", "converted", "SET_OF_CODES", "24", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("78.1", "CONVERTED STAGED BY FIELDS", "convertedStagedByFields", "SET_OF_CODES", "25", "19", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("78.2", "CONVERTED TNM FIELDS", "convertedTnmFields", "SET_OF_CODES", "25", "20", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("79", "SCREENING DATE", "screeningDate", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "RADIATION TREATMENT", "radiationTreatment", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "COMPLETED BY", "completedBy", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "REVIEWED BY CANCER COMMITTEE", "reviewedByCancerCommittee", "STRING", "7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "AFIP/JPC SUBMISSION", "afipJpcSubmission", "SET_OF_CODES", "0", "21", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("84", "PCE INDICATOR", "pceIndicator", "SET_OF_CODES", "7", "15", "", List.of("BLA:Bladder", "THY:Thyroid", "STS:Soft Tissue Sarcoma", "PRO:Prostate (1992)", "COL:Colorectal", "NHL:Non-Hodgkins Lymphoma", "BRE:Breast", "PRO2:Prostate (1998)", "MEL:Melanoma", "HEP:Hepatocellular", "CNS:Intracranial/CNS", "GAS:Gastric"), false));
    list.add(new FileManDD.FieldSpec("85", "PATHOLOGIC T", "pathologicT", "STRING", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "PATHOLOGIC N", "pathologicN", "STRING", "2.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "PATHOLOGIC M", "pathologicM", "STRING", "2.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "STAGE GROUP PATHOLOGIC", "stageGroupPathologic", "STRING", "2.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "STAGED BY (PATHOLOGIC STAGE)", "stagedByPathologicStage", "POINTER", "2.1", "5", "165.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.1", "TNM PATHOLOGIC", "tnmPathologic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "DATE CASE COMPLETED", "dateCaseCompleted", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "ABSTRACT STATUS", "abstractStatus", "SET_OF_CODES", "7", "2", "", List.of("0:Incomplete", "1:Minimal data", "2:Partial", "3:Complete", "A:Accession only", "D:Pending delete"), false));
    list.add(new FileManDD.FieldSpec("92", "ABSTRACTED BY", "abstractedBy", "POINTER", "7", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("93", "OTHER T", "otherT", "STRING", "2.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "REPORTING DATE", "reportingDate", "DATE_FM", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "LAST TUMOR STATUS", "lastTumorStatus", "POINTER", "7", "6", "164.42", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.1", "V STATUS/LAST TUMOR STATUS", "vStatusLastTumorStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "PSA DATE", "psaDate", "STRING", "PRO2", "50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "ABSTRACT INCOMPLETE", "abstractIncomplete", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "OTHER N", "otherN", "STRING", "2.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "OTHER M", "otherM", "STRING", "2.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "TEXT-PRIMARY SITE TITLE", "textPrimarySiteTitle", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "TEXT-HISTOLOGY TITLE", "textHistologyTitle", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DRE +/-", "dre", "SET_OF_CODES", "24", "10", "", List.of("0:Clinically normal", "1:Clinically abnormal", "9:Not done/not documented"), false));
    list.add(new FileManDD.FieldSpec("103", "TEXT-DX PROC-OP", "textDxProcOp", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "TEXT-DX PROC-PE", "textDxProcPe", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "TEXT-DX PROC-X-RAY/SCAN", "textDxProcXRayScan", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "TEXT-DX PROC-SCOPES", "textDxProcScopes", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "TEXT-DX PROC-PATH", "textDxProcPath", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "RX TEXT-SURGERY", "rxTextSurgery", "WORD_PROCESSING", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "RX TEXT-RADIATION", "rxTextRadiation", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "RX TEXT-RADIATION OTHER", "rxTextRadiationOther", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "RX TEXT-CHEMO", "rxTextChemo", "WORD_PROCESSING", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "RX TEXT-HORMONE", "rxTextHormone", "WORD_PROCESSING", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "TEXT-REMARKS", "textRemarks", "WORD_PROCESSING", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "RX TEXT-BRM", "rxTextBrm", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "RX TEXT-OTHER", "rxTextOther", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "TEXT-DX PROC-LAB TESTS", "textDxProcLabTests", "WORD_PROCESSING", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "OTHER STAGE GROUP", "otherStageGroup", "STRING", "2.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "STAGED BY (OTHER STAGE)", "stagedByOtherStage", "SET_OF_CODES", "2.1", "10", "", List.of("0:Not staged", "1:Managing physician", "2:Pathologist", "3:Other physician", "4:Any combination of 1, 2, or 3", "5:Registrar", "6:Any combination of 5 with 1, 2, or 3", "7:Other", "8:Staged, individual not specified", "9:Unk if staged"), false));
    list.add(new FileManDD.FieldSpec("119", "SCREENING RESULT", "screeningResult", "SET_OF_CODES", "0", "25", "", List.of("0:Within normal limits", "1:Abnormal/not suggestive of cancer", "2:Abnormal/suggestive of cancer", "3:Equivocal/no followup necessary", "4:Equivocal/evaluation recommended", "8:NA", "9:Unknown result, not specified"), false));
    list.add(new FileManDD.FieldSpec("120", "PRESENTATION AT CANCER CONF", "presentationAtCancerConf", "SET_OF_CODES", "0", "26", "", List.of("0:Not presented", "1:Prospective (diagnostic)", "2:Prospective (treatment)", "3:Prospective (follow-up)", "4:Prospective (combinations)", "5:Prospective, NOS", "6:Retrospective", "7:Follow-up", "8:Presentation, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("121", "DATE OF CANCER CONF", "dateOfCancerConf", "DATE_FM", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "REFERRAL TO SUPPORT SERVICES", "referralToSupportServices", "SET_OF_CODES", "0", "28", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("123", "INPATIENT/OUTPATIENT STATUS", "inpatientOutpatientStatus", "SET_OF_CODES", "0", "23", "", List.of("1:Inpatient only", "2:Outpatient only", "3:In and outpatient", "8:Other, including physician's office", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("124", "DATE OF NO TREATMENT", "dateOfNoTreatment", "DATE_FM", "2.1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "RADIATION TREATMENT VOLUME", "radiationTreatmentVolume", "POINTER", "3", "21", "164.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "LOCATION OF RADIATION TX", "locationOfRadiationTx", "SET_OF_CODES", "3", "22", "", List.of("0:No radiation tx", "1:All radiation tx at this fac", "2:Regional tx at this fac, boost elsewhere", "3:Boost at this fac, regional elsewhere", "4:All radiation tx elsewhere", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("127", "INTENT OF RADIATION", "intentOfRadiation", "SET_OF_CODES", "3", "29", "", List.of("0:No radiation", "1:Curative (primary)", "2:Curative (adjuvant)", "4:Palliative (pain control)", "5:Palliative (other, cosmetic)", "6:Prophylactic (no symptoms, preventive)", "8:Other, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("128", "RADIATION COMPLETION STATUS", "radiationCompletionStatus", "POINTER", "3", "39", "164.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "RADIATION AUXILIARY VOLUME", "radiationAuxiliaryVolume", "POINTER", "3.1", "1", "164.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "RADIATION AUXILIARY DATE", "radiationAuxiliaryDate", "DATE_FM", "3.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "RADIATION AUXILIARY TEXT", "radiationAuxiliaryText", "WORD_PROCESSING", "15.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "RADIATION LOCAL CONTROL STATUS", "radiationLocalControlStatus", "SET_OF_CODES", "3.1", "3", "", List.of("0:No radiation", "1:Tumor control status not evaluable", "2:Tumor/symptoms controlled", "3:Tumor/symptoms returned", "4:Tumor/symptoms never controlled", "8:Other, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("133", "YEAR PUT ON PROTOCOL", "yearPutOnProtocol", "STRING", "3.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "CLINICAL RISK FACTORS", "clinicalRiskFactors", "SET_OF_CODES", "2.1", "12", "", List.of("0:None", "1:hCG > 100,000 IU/24-hour urine", "2:Detection > 6 mo from term of pregnancy", "3:Both", "U:Unknown", "L:Low risk", "H:High risk"), false));
    list.add(new FileManDD.FieldSpec("135", "PATHOLOGIC RISK FACTORS", "pathologicRiskFactors", "SET_OF_CODES", "2.1", "13", "", List.of("0:None", "1:hCG > 100,000 IU/24-hour urine", "2:Detection > 6 mo from term of pregnancy", "3:Both", "U:Unknown", "L:Low risk", "H:High risk"), false));
    list.add(new FileManDD.FieldSpec("136", "SERUM TUMOR MARKERS", "serumTumorMarkers", "SET_OF_CODES", "24", "8", "", List.of("SX:Not available", "S0:Normal", "S1:LDH < 1.5XN, hCG < 5000 mIU/ml, AFP < 1000 ng/ml", "S2:LDH 1.5-10XN or hCG 5000-50,000 mIu/ml or AFP 1000-10,000 ng/ml", "S3:LDH > 10XN or hCG > 50,000 mIu/ml or AFP > 10,000 ng/ml"), false));
    list.add(new FileManDD.FieldSpec("137", "DATE OF 1ST POSITIVE BIOPSY", "dateOf1stPositiveBiopsy", "DATE_FM", "2.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "SCOPE OF LN SURGERY (R)", "scopeOfLnSurgeryR", "NUMBER", "3", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.1", "SCOPE OF LN SURGERY @FAC (R)", "scopeOfLnSurgeryFacR", "STRING", "3.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.2", "SCOPE OF LN SURGERY DATE", "scopeOfLnSurgeryDate", "DATE_FM", "3.1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.3", "SCOPE OF LN SURGERY @FAC DATE", "scopeOfLnSurgeryFacDate", "DATE_FM", "3.1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.4", "SCOPE OF LN SURGERY (F)", "scopeOfLnSurgeryF", "SET_OF_CODES", "3.1", "31", "", List.of("0:None", "1:Bx/aspiration, NOS", "2:Sentinel Bx", "3:Nodes removed, num unk", "4:1-3 nodes removed", "5:4 or more nodes removed", "6:Sentinel + 3, 4 or 5, timing not stated", "7:Sentinel + 3, 4, or 5, diff times", "9:Unknown/NA"), false));
    list.add(new FileManDD.FieldSpec("138.5", "SCOPE OF LN SURGERY @FAC (F)", "scopeOfLnSurgeryFacF", "SET_OF_CODES", "3.1", "32", "", List.of("0:None", "1:Bx/aspiration, NOS", "2:Sentinel Bx", "3:Nodes removed, num unk", "4:1-3 nodes removed", "5:4 or more nodes removed", "6:Sentinel + 3, 4 or 5, timing not stated", "7:Sentinel + 3, 4, or 5, diff times", "9:Unknown/NA"), false));
    list.add(new FileManDD.FieldSpec("139", "SURG PROC/OTHER SITE (R)", "surgProcOtherSiteR", "NUMBER", "3", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139.1", "SURG PROC/OTHER SITE @FAC (R)", "surgProcOtherSiteFacR", "STRING", "3.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139.2", "SURG PROC/OTHER SITE DATE", "surgProcOtherSiteDate", "DATE_FM", "3.1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139.3", "SURG PROC/OTHER SITE @FAC DATE", "surgProcOtherSiteFacDate", "DATE_FM", "3.1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139.4", "SURG PROC/OTHER SITE (F)", "surgProcOtherSiteF", "SET_OF_CODES", "3.1", "33", "", List.of("0:None", "1:Nonprimary surg proc performed", "2:Nonprimary surg proc/other regional sites", "3:Nonprimary surg proc/distant lymph node(s)", "4:Nonprimary surg proc/distant site", "5:Combination of codes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("139.5", "SURG PROC/OTHER SITE @FAC (F)", "surgProcOtherSiteFacF", "SET_OF_CODES", "3.1", "34", "", List.of("0:None", "1:Nonprimary surg proc performed", "2:Nonprimary surg proc/other regional sites", "3:Nonprimary surg proc/distant lymph node(s)", "4:Nonprimary surg proc/distant site", "5:Combination of codes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("139.6", "METS SITE RESECTED", "metsSiteResected", "SET_OF_CODES", "3.1", "41", "", List.of("1:Peritoneum", "2:Lung", "3:Pleura", "4:Liver", "5:Bone", "6:Brain", "7:Skin", "8:Distant LNS", "9:Other"), false));
    list.add(new FileManDD.FieldSpec("139.7", "METS SITE RESECTED DATE", "metsSiteResectedDate", "DATE_FM", "3.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "NUMBER OF LN REMOVED (R)", "numberOfLnRemovedR", "NUMBER", "3", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140.1", "NUMBER OF LN REMOVED @FAC (R)", "numberOfLnRemovedFacR", "STRING", "3.1", "11", "", List.of(), false));
  }

  private static void addFields_165_5_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("141", "BIOPSY PROCEDURE", "biopsyProcedure", "NUMBER", "2.1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "GUIDANCE", "guidance", "NUMBER", "2.1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "PALPABILITY OF PRIMARY", "palpabilityOfPrimary", "SET_OF_CODES", "2.1", "16", "", List.of("0:Not palpable", "1:Palpable", "9:Not stated/death cert only"), false));
    list.add(new FileManDD.FieldSpec("144", "FIRST DETECTED BY", "firstDetectedBy", "SET_OF_CODES", "2.1", "17", "", List.of("0:Not a breast primary", "1:Patient felt lump/nipple discharge", "2:Physician felt lump", "3:Mammography - routine", "4:Occult, incidental finding", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("145", "APPROACH FOR BIOPSY OF PRIMARY", "approachForBiopsyOfPrimary", "SET_OF_CODES", "2.1", "18", "", List.of("0:No biopsy", "1:Transrectal", "2:Transperineal", "3:Transurethral", "4:Laparoscopic", "5:Open (laparotomy)", "9:Unknown/death cert only"), false));
    list.add(new FileManDD.FieldSpec("146", "BIOPSY OF OTHER THAN PRIMARY", "biopsyOfOtherThanPrimary", "SET_OF_CODES", "2.1", "19", "", List.of("0:None", "1:Seminal vesicle(s), NOS", "2:Unilateral", "3:Bilateral", "4:Other than seminal vesicle", "5:4 + 1", "6:4 + 2", "7:4 + 3", "9:Unknown/death cert only"), false));
    list.add(new FileManDD.FieldSpec("147", "CENSUS TRACT", "censusTract", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "OTHER CANCER", "otherCancer", "SET_OF_CODES", "0", "30", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("148.1", "CANCER #1", "cancer1", "POINTER", "0", "31", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("148.2", "CANCER #2", "cancer2", "POINTER", "0", "32", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("148.3", "CANCER #3", "cancer3", "POINTER", "0", "33", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("148.4", "CANCER #4", "cancer4", "POINTER", "0", "34", "164.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("149", "LYMPH-VASCULAR INVASION (L)", "lymphVascularInvasionL", "SET_OF_CODES", "2", "19", "", List.of("0:Not present", "1:LVI present-NOT for C73-C74", "2:Lym&sm vessel inv only OR lym only (C73-C74 ONLY)", "3:Ven OR Angio (C73-C74 ONLY)", "4:Lym&sm & ven/lg vessel inv OR lymph & angioinv (C73-C74 ONLY)", "8:N/A", "9:UNK"), false));
    list.add(new FileManDD.FieldSpec("150", "FOLLOW-UP HISTORY", "followUpHistory", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "VENOUS INVASION (V)", "venousInvasionV", "SET_OF_CODES", "2", "29", "", List.of("X:Venous invasion cannot be assessed", "0:No venous invasion", "1:Microscopic venous invasion", "2:Macroscopic venous invasion"), false));
    list.add(new FileManDD.FieldSpec("152", "DATE SYSTEMIC THERAPY STARTED", "dateSystemicTherapyStarted", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "HEMA TRANS/ENDOCRINE PROC", "hemaTransEndocrineProc", "POINTER", "3.1", "36", "167", List.of(), false));
    list.add(new FileManDD.FieldSpec("153.1", "HEMA TRANS/ENDOCRINE PROC DATE", "hemaTransEndocrineProcDate", "DATE_FM", "3.1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153.2", "HEMA TRANS/ENDOCRINE PROC @FAC", "hemaTransEndocrineProcFac", "POINTER", "3.2", "2", "167", List.of(), false));
    list.add(new FileManDD.FieldSpec("153.3", "HEMA TRANS/ENDOCRINE PR@FAC DT", "hemaTransEndocrinePrFacDt", "DATE_FM", "3.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "PAIN ASSESSMENT", "painAssessment", "SET_OF_CODES", "3.1", "37", "", List.of("0:No pain assessment", "1:No need for palliative care", "2:Need for palliative care, no referral", "3:Need for palliative care, referral", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("155", "DATE OF FIRST CONTACT", "dateOfFirstContact", "DATE_FM", "0", "35", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("156", "DRE DATE", "dreDate", "STRING", "24", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "ELAPSED DAYS TO COMPLETION", "elapsedDaysToCompletion", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157.1", "ELAPSED MONTHS TO COMPLETION", "elapsedMonthsToCompletion", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "AMBIGUOUS TERMINOLOGY DX", "ambiguousTerminologyDx", "SET_OF_CODES", "24", "12", "", List.of("0:Conclusive term", "1:Ambiguous term only", "2:Ambiguous term followed by conclusive term", "9:Unknown term"), false));
    list.add(new FileManDD.FieldSpec("160", "DERIVED AJCC-6 T", "derivedAjcc6T", "STRING", "CS1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160.7", "DERIVED AJCC-7 T", "derivedAjcc7T", "STRING", "CS1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "DERIVED AJCC-6 T DESCRIPTOR", "derivedAjcc6TDescriptor", "SET_OF_CODES", "CS1", "2", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:y prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("161.7", "DERIVED AJCC-7 T DESCRIPTOR", "derivedAjcc7TDescriptor", "SET_OF_CODES", "CS1", "14", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:yp prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("162", "DERIVED AJCC-6 N", "derivedAjcc6N", "STRING", "CS1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162.7", "DERIVED AJCC-7 N", "derivedAjcc7N", "STRING", "CS1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "DERIVED AJCC-6 N DESCRIPTOR", "derivedAjcc6NDescriptor", "SET_OF_CODES", "CS1", "4", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:y prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("163.7", "DERIVED AJCC-7 N DESCRIPTOR", "derivedAjcc7NDescriptor", "SET_OF_CODES", "CS1", "16", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:yp prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("164", "DERIVED AJCC-6 M", "derivedAjcc6M", "STRING", "CS1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164.7", "DERIVED AJCC-7 M", "derivedAjcc7M", "STRING", "CS1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "DERIVED AJCC-6 M DESCRIPTOR", "derivedAjcc6MDescriptor", "SET_OF_CODES", "CS1", "6", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:y prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("165.7", "DERIVED AJCC-7 M DESCRIPTOR", "derivedAjcc7MDescriptor", "SET_OF_CODES", "CS1", "18", "", List.of("c:clinical", "p:pathological", "a:autopsy only", "y:yp prefix", "N:Not applicable", "0:Not derived"), false));
    list.add(new FileManDD.FieldSpec("166", "DERIVED AJCC-6 STAGE GROUP", "derivedAjcc6StageGroup", "STRING", "CS1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166.7", "DERIVED AJCC-7 STAGE GROUP", "derivedAjcc7StageGroup", "STRING", "CS1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "DERIVED SS1977", "derivedSs1977", "SET_OF_CODES", "CS1", "8", "", List.of("0:In situ", "1:Localized", "2:Regional, direct extension", "3:Regional, lymph nodes only", "4:Regional, extension and nodes", "5:Regional, NOS", "7:Distant", "8:NA", "9:Unknown/Unstaged"), false));
    list.add(new FileManDD.FieldSpec("168", "DERIVED SS2000", "derivedSs2000", "SET_OF_CODES", "CS1", "9", "", List.of("0:In situ", "1:Localized", "2:Regional, direct extension", "3:Regional, lymph nodes only", "4:Regional, extension and nodes", "5:Regional, NOS", "7:Distant", "8:NA", "9:Unknown/Unstaged"), false));
    list.add(new FileManDD.FieldSpec("169", "CS VERSION DERIVED", "csVersionDerived", "STRING", "CS1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.1", "CS VERSION INPUT ORIGINAL", "csVersionInputOriginal", "STRING", "CS1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "DATE FIRST SURGICAL PROCEDURE", "dateFirstSurgicalProcedure", "DATE_FM", "3.1", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "DATE OF FIRST SYMPTOMS", "dateOfFirstSymptoms", "STRING", "2.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172", "DATE START OF WORKUP ORDERED", "dateStartOfWorkupOrdered", "STRING", "2.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "DATE WORKUP STARTED", "dateWorkupStarted", "STRING", "2.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174", "BLOOD IN SPUTUM PER PT", "bloodInSputumPerPt", "SET_OF_CODES", "2.2", "7", "", List.of("0:No", "1:Yes", "9:Unknown/Not documented"), false));
    list.add(new FileManDD.FieldSpec("174.1", "DATE OF BLOOD IN SPUTUM PER PT", "dateOfBloodInSputumPerPt", "STRING", "2.2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "CHEST X-RAY", "chestXRay", "SET_OF_CODES", "2.2", "8", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("175.1", "DATE OF CHEST X-RAY", "dateOfChestXRay", "STRING", "2.2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176", "CT SCAN", "ctScan", "SET_OF_CODES", "2.2", "9", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("176.1", "DATE OF CT SCAN", "dateOfCtScan", "STRING", "2.2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177", "BRONCHOSCOPY", "bronchoscopy", "SET_OF_CODES", "2.2", "10", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("177.1", "DATE OF BRONCHOSCOPY", "dateOfBronchoscopy", "STRING", "2.2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "MEDIASTINOSCOPY", "mediastinoscopy", "SET_OF_CODES", "2.2", "11", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("178.1", "DATE OF MEDIASTINOSCOPY", "dateOfMediastinoscopy", "STRING", "2.2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179", "PET SCAN", "petScan", "SET_OF_CODES", "2.2", "12", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("179.1", "DATE OF PET SCAN", "dateOfPetScan", "STRING", "2.2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "CHANGE IN BOWEL HABITS PER PT", "changeInBowelHabitsPerPt", "SET_OF_CODES", "2.2", "13", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("180.1", "DATE OF CHANGE IN BOWEL HABITS", "dateOfChangeInBowelHabits", "STRING", "2.2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "FECAL OCCULT BLOOD TEST (FOBT)", "fecalOccultBloodTestFobt", "SET_OF_CODES", "2.2", "14", "", List.of("0:Not done", "1:Positive (3-card sample)", "2:Negative (3-card sample)", "3:Positive (6-card sample)", "4:Negative (6-card sample)", "5:FIT Test", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("181.1", "DATE OF FOBT", "dateOfFobt", "STRING", "2.2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182", "BARIUM ENEMA", "bariumEnema", "SET_OF_CODES", "2.2", "15", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("182.1", "DATE OF BARIUM ENEMA", "dateOfBariumEnema", "STRING", "2.2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183", "SIGMOIDOSCOPY", "sigmoidoscopy", "SET_OF_CODES", "2.2", "16", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("183.1", "DATE OF SIGMOIDOSCOPY", "dateOfSigmoidoscopy", "STRING", "2.2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184", "CT OF ABDOMEN/PELVIS", "ctOfAbdomenPelvis", "SET_OF_CODES", "2.2", "17", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("184.1", "DATE OF CT OF ABDOMEN/PELVIS", "dateOfCtOfAbdomenPelvis", "STRING", "2.2", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185", "COLONOSCOPY", "colonoscopy", "SET_OF_CODES", "2.2", "29", "", List.of("0:Not done", "1:Abnormal", "2:Within normal limits", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("185.1", "DATE OF COLONOSCOPY", "dateOfColonoscopy", "STRING", "2.2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186", "DYSPNEA", "dyspnea", "SET_OF_CODES", "2.2", "32", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("186.1", "DATE OF DYSPNEA", "dateOfDyspnea", "STRING", "2.2", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "INCREASED COUGH", "increasedCough", "SET_OF_CODES", "2.2", "34", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("187.1", "DATE OF INCREASED COUGH", "dateOfIncreasedCough", "STRING", "2.2", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188", "FEVER", "fever", "SET_OF_CODES", "2.2", "36", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("188.1", "DATE OF FEVER", "dateOfFever", "STRING", "2.2", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189", "NIGHT SWEATS", "nightSweats", "SET_OF_CODES", "2.2", "38", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("189.1", "DATE OF NIGHT SWEATS", "dateOfNightSweats", "STRING", "2.2", "39", "", List.of(), false));
  }

  private static void addFields_165_5_5(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("190", "WEIGHT LOSS PER PT", "weightLossPerPt", "SET_OF_CODES", "2.2", "40", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("191", "ULCERATIVE COLITIS (UC)", "ulcerativeColitisUc", "SET_OF_CODES", "2.2", "41", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("192", "SPORADIC POLYPS", "sporadicPolyps", "SET_OF_CODES", "2.2", "42", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("193", "DATE OF CONCLUSIVE DX", "dateOfConclusiveDx", "STRING", "24", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194", "MULT TUM RPT AS ONE PRIM", "multTumRptAsOnePrim", "POINTER", "24", "14", "169", List.of(), false));
    list.add(new FileManDD.FieldSpec("195", "DATE OF MULTIPLE TUMORS", "dateOfMultipleTumors", "STRING", "24", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196", "MULTIPLICITY COUNTER", "multiplicityCounter", "STRING", "24", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197", "EDITS CHECKSUM", "editsChecksum", "STRING", "EDITS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197.1", "CHECKSUM VERSION", "checksumVersion", "STRING", "EDITS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198", "DATE CASE LAST CHANGED", "dateCaseLastChanged", "DATE_FM", "7", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("199", "CASE LAST CHANGED BY", "caseLastChangedBy", "POINTER", "7", "22", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DATE LAST CONTACT", "dateLastContact", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "SURVIVAL DAYS", "survivalDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "SURVIVAL MONTHS", "survivalMonths", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "SURVIVAL (YEARS)", "survivalYears", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "WEEKS of FOLLOW-UP", "weeksOfFollowUp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "OVER-RIDE AGE/SITE/MORPH", "overRideAgeSiteMorph", "SET_OF_CODES", "OVRD", "1", "", List.of("1:Reviewed", "2:Reviewed, Dx in utero", "3:Reviewed, Codes 1 and 2 both apply"), false));
    list.add(new FileManDD.FieldSpec("206", "OVER-RIDE SEQNO/DXCONF", "overRideSeqnoDxconf", "SET_OF_CODES", "OVRD", "2", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("207", "OVER-RIDE SITE/LAT/SEQNO", "overRideSiteLatSeqno", "SET_OF_CODES", "OVRD", "3", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("208", "OVER-RIDE SURG/DXCONF", "overRideSurgDxconf", "SET_OF_CODES", "OVRD", "4", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("209", "OVER-RIDE SITE/TYPE", "overRideSiteType", "SET_OF_CODES", "OVRD", "5", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("210", "OVER-RIDE HISTOLOGY", "overRideHistology", "SET_OF_CODES", "OVRD", "6", "", List.of("1:Reviewed - allow flags Morphology-Type & Behavior", "2:Reviewed - allow flags Dx Conf, Behavior Code", "3:Reviewed - conditions 1 & 2 both apply"), false));
    list.add(new FileManDD.FieldSpec("211", "OVER-RIDE REPORT SOURCE", "overRideReportSource", "SET_OF_CODES", "OVRD", "7", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("212", "OVER-RIDE ILL-DEFINE SITE", "overRideIllDefineSite", "SET_OF_CODES", "OVRD", "8", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("213", "OVER-RIDE LEUK,LYMPHOMA", "overRideLeukLymphoma", "SET_OF_CODES", "OVRD", "9", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("214", "OVER-RIDE SITE/BEHAVIOR", "overRideSiteBehavior", "SET_OF_CODES", "OVRD", "10", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("215", "OVER-RIDE SITE/EOD/DX DT", "overRideSiteEodDxDt", "SET_OF_CODES", "OVRD", "11", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("216", "OVER-RIDE SITE/LAT/EOD", "overRideSiteLatEod", "SET_OF_CODES", "OVRD", "12", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("217", "OVER-RIDE SITE/LAT/MORPH", "overRideSiteLatMorph", "SET_OF_CODES", "OVRD", "13", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("218", "OVER-RIDE SS/NODESPOS", "overRideSsNodespos", "SET_OF_CODES", "OVRD", "14", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("219", "OVER-RIDE SS/TNM-N", "overRideSsTnmN", "SET_OF_CODES", "OVRD", "15", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("220", "OVER-RIDE SS/TNM-M", "overRideSsTnmM", "SET_OF_CODES", "OVRD", "16", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("221", "OVER-RIDE SS/DISMET1", "overRideSsDismet1", "SET_OF_CODES", "OVRD", "17", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("222", "OVER-RIDE ACSN/CLASS/SEQ", "overRideAcsnClassSeq", "SET_OF_CODES", "OVRD", "18", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("223", "OVER-RIDE HOSPSEQ/DXCONF", "overRideHospseqDxconf", "SET_OF_CODES", "OVRD", "19", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("224", "OVER-RIDE COC-SITE/TYPE", "overRideCocSiteType", "SET_OF_CODES", "OVRD", "20", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("225", "OVER-RIDE HOSPSEQ/SITE", "overRideHospseqSite", "SET_OF_CODES", "OVRD", "21", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("226", "OVER-RIDE SITE/TNM-STGGRP", "overRideSiteTnmStggrp", "SET_OF_CODES", "OVRD", "22", "", List.of("1:Reviewed"), false));
    list.add(new FileManDD.FieldSpec("227", "PERFORMANCE STATUS AT DX", "performanceStatusAtDx", "SET_OF_CODES", "1", "7", "", List.of("0:ECOG 0", "1:ECOG 1", "2:ECOG 2", "3:ECOG 3", "4:ECOG 4", "5:ECOG 5", "9:UNKNOWN", "10:KPS 10", "20:KPS 20", "30:KPS 30", "40:KPS 40", "50:KPS 50"), false));
    list.add(new FileManDD.FieldSpec("228", "TREATMENT GUIDELINE #1", "treatmentGuideline1", "SET_OF_CODES", "24", "17", "", List.of("0:None", "1:NCCN", "2:ASCO", "3:ASH", "4:AUA", "5:PDQ", "6:SSO", "7:Other", "8:NA", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("229", "TREATMENT GUIDELINE #2", "treatmentGuideline2", "SET_OF_CODES", "24", "18", "", List.of("0:None", "1:NCCN", "2:ASCO", "3:ASH", "4:AUA", "5:PDQ", "6:SSO", "7:Other", "8:NA", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("230", "TREATMENT GUIDELINE #3", "treatmentGuideline3", "SET_OF_CODES", "24", "19", "", List.of("0:None", "1:NCCN", "2:ASCO", "3:ASH", "4:AUA", "5:PDQ", "6:SSO", "7:Other", "8:NA", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("231", "TREATMENT GUIDELINE LOCATION", "treatmentGuidelineLocation", "STRING", "24", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "TREATMENT GUIDELINE DOC DATE", "treatmentGuidelineDocDate", "DATE_FM", "24", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "INPATIENT STATUS", "inpatientStatus", "SET_OF_CODES", "2.3", "3", "", List.of("0:Patient was never an inpatient", "1:Patient was inpatient", "9:Unknown if patient was an inpatient"), false));
    list.add(new FileManDD.FieldSpec("234", "RX HOSP--SURG APP 2010", "rxHospSurgApp2010", "SET_OF_CODES", "2.3", "4", "", List.of("0:No surgery/Dx at autopsy", "1:Robotic assisted", "2:Robotic converted to open", "3:Endoscopic/Laparoscopic", "4:Endoscopic/Laparoscopic converted to open", "5:Open/Approach, NOS", "9:Not stated/Death cert only"), false));
    list.add(new FileManDD.FieldSpec("235", "TREATMENT STATUS", "treatmentStatus", "SET_OF_CODES", "2.3", "5", "", List.of("0:No treatment given", "1:Treatment given", "2:Active surveillance (watchful waiting)", "9:Unknown if treatment was given"), false));
    list.add(new FileManDD.FieldSpec("236", "DATE CASE INITIATED", "dateCaseInitiated", "DATE_FM", "2.3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("237", "FEE BASIS", "feeBasis", "SET_OF_CODES", "2.3", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("237.1", "FEE BASIS LOCATION", "feeBasisLocation", "STRING", "2.3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "OUTSIDE SLIDES REVIEWED", "outsideSlidesReviewed", "SET_OF_CODES", "2.3", "8", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("239", "MITOTIC RATE", "mitoticRate", "SET_OF_CODES", "2.3", "9", "", List.of("L:Low <5/50 HPF", "H:High >5/50 HPF", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("240", "CS SCHEMA DISCRIMINATOR", "csSchemaDiscriminator", "STRING", "CS3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "TNM CLIN DESCRIPTOR", "tnmClinDescriptor", "SET_OF_CODES", "24", "22", "", List.of("0:None", "1:E (Extranodal)", "2:S (Spleen)", "3:M (Multiple primary tumors in a single site)", "5:E&S (Extranodal and spleen)", "9:Unknown, not stated in patient record"), false));
    list.add(new FileManDD.FieldSpec("242", "TNM PATH DESCRIPTOR", "tnmPathDescriptor", "SET_OF_CODES", "24", "23", "", List.of("0:None", "1:E (Extranodal)", "2:S (Spleen)", "3:M (Multiple primary tumors)", "4:Y (Initial multimodality therapy)", "5:E&S (Extranodal and spleen)", "6:M&Y (Multiple and multimodality)", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("244", "INITIATED BY", "initiatedBy", "POINTER", "2.3", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "NEOADJUVANT THERAPY (PRE-2021)", "neoadjuvantTherapyPre2021", "SET_OF_CODES", "3.1", "40", "", List.of("0:Not recommended/NA", "1:Radiation", "2:Chemotherapy", "3:Hormone therapy", "4:Immunotherapy", "5:Combination of neoadjuvant tx", "7:Refusal", "8:Recommended but not done", "9:Unknown if recommended or done"), false));
    list.add(new FileManDD.FieldSpec("245.1", "NEOADJUVANT THERAPY", "neoadjuvantTherapy", "SET_OF_CODES", "EOD", "5", "", List.of("0:No neoadjuvant therapy", "1:Neoadjuvant therapy completed", "2:Neoadjuvant therapy started, but not completed/unk if completed", "3:Limited systemic exposure", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("245.2", "NEOADJUVANT THERAPY-CLIN RESP", "neoadjuvantTherapyClinResp", "SET_OF_CODES", "EOD", "6", "", List.of("0:Not given", "1:Complete CR", "2:Partial CR", "3:Progressive Disease", "4:Stable disease", "5:No response", "6:Done, interpretation not available", "7:Path Report", "8:Not documented", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("245.3", "NEOADJUVANT THERAPY-TX EFFECT", "neoadjuvantTherapyTxEffect", "NUMBER", "EOD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "CS REVIEW REQUIRED", "csReviewRequired", "SET_OF_CODES", "CS3", "2", "", List.of("0:Reviewed", "1:Needs review"), false));
    list.add(new FileManDD.FieldSpec("248", "NOTE TITLE", "noteTitle", "STRING", "25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("249", "NOTE DATE", "noteDate", "DATE_FM", "25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "GLEASON SCORE PATH - OBSOLETE", "gleasonScorePathObsolete", "STRING", "25", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "NSLC STAGE 1-3 PATH LN STAGING", "nslcStage13PathLnStaging", "SET_OF_CODES", "PM", "1", "", List.of("0:No", "1:Yes", "8:NA (Stage 0 and 4)", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("252", "REASON FOR NO LN BIOPSY", "reasonForNoLnBiopsy", "SET_OF_CODES", "PM", "2", "", List.of("1:Contraindicated", "2:Patient declined", "3:Patient transferred", "4:Patient expired", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("253", "DATE OF SURGERY CONSULT", "dateOfSurgeryConsult", "DATE_FM", "PM", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "INTENT OF SURGERY", "intentOfSurgery", "SET_OF_CODES", "PM", "4", "", List.of("0:No surgery", "1:Curative (primary)", "2:Curative (adjuvant)", "4:Palliative (pain control)", "5:Palliative (other)", "6:Prophylactic (no symptoms, preventive)", "8:Other, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("255", "DATE ONCOLOGY CONSULT ORDERED", "dateOncologyConsultOrdered", "DATE_FM", "PM", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "DATE ONCOLOGY CONSULT DONE", "dateOncologyConsultDone", "DATE_FM", "PM", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("257", "CHEMOTHERAPY RECOMMENDED", "chemotherapyRecommended", "SET_OF_CODES", "PM", "7", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("258", "INTENT OF CHEMOTHERAPY", "intentOfChemotherapy", "SET_OF_CODES", "PM", "8", "", List.of("0:No chemotherapy", "1:Curative (primary)", "2:Curative (adjuvant)", "4:Palliative (pain control)", "5:Palliative (other)", "6:Prophylactic (no symptoms, preventive)", "8:Other, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("259", "TYPE OF CHEMOTHERAPY", "typeOfChemotherapy", "SET_OF_CODES", "PM", "9", "", List.of("0:No chemotherapy", "1:Adjuvant", "2:Neoadjuvant", "3:Concomitant or concurrent", "4:Palliative", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("260", "REASON RADIATION STOPPED", "reasonRadiationStopped", "SET_OF_CODES", "PM", "10", "", List.of("0:Treatment completed, NA", "1:Complications", "2:Disease progression", "3:Recommended but medically contraindicated", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("261", "DOC FOR NO PLAT-BASED CHEMO", "docForNoPlatBasedChemo", "SET_OF_CODES", "PM", "11", "", List.of("0:No documentation", "1:Documentation", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("262", "MULTIMODALITY RADIATION TYPE", "multimodalityRadiationType", "SET_OF_CODES", "PM", "12", "", List.of("0:No multimodality radiation therapy", "1:Adjuvant", "2:Neoadjuvant", "3:Concomitant or concurrent", "4:Palliative", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("263", "REASON HORMONE THERAPY STOPPED", "reasonHormoneTherapyStopped", "SET_OF_CODES", "PM", "28", "", List.of("0:Treatment completed, NA", "1:Complications", "2:Disease progression", "3:Recommended but medically contraindicated", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("264", "DATE HOSPICE CONSULT INITIATED", "dateHospiceConsultInitiated", "DATE_FM", "PM", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "DATE HOSPICE CONSULT COMPLETED", "dateHospiceConsultCompleted", "DATE_FM", "PM", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "DATE HOSPICE CARE INITIATED", "dateHospiceCareInitiated", "DATE_FM", "PM", "16", "", List.of(), false));
  }

  private static void addFields_165_5_6(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("267", "EGFR MUTATION TESTING", "egfrMutationTesting", "SET_OF_CODES", "PM", "17", "", List.of("0:No testing", "1:EGFR mutation positive, NOS", "2:EGFR mutation negative", "8:NA", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("268", "EGFR MUTATION 1", "egfrMutation1", "SET_OF_CODES", "PM", "18", "", List.of("1:Wild type", "2:G719 (exon 18)", "3:Exon 19 deletion", "4:Exon 20 insertion", "5:T790M (exon 20)", "6:L858R (exon 21)", "7:L861Q (exon 21)", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("269", "EGFR MUTATION 2", "egfrMutation2", "SET_OF_CODES", "PM", "19", "", List.of("1:Wild type", "2:G719 (exon 18)", "3:Exon 19 deletion", "4:Exon 20 insertion", "5:T790M (exon 20)", "6:L858R (exon 21)", "7:L861Q (exon 21)", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("270", "PREOP OBSTRUCTING LESION", "preopObstructingLesion", "SET_OF_CODES", "PM", "13", "", List.of("0:No", "1:Yes", "8:NA (in situ lesion/non-invasive polyp)", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("271", "ONCOLOGY REFERRAL", "oncologyReferral", "SET_OF_CODES", "PM", "20", "", List.of("1:Referred", "2:Not referred, no reason stated", "3:Not referred, reason documented in notes", "8:NA (in situ lesion/non-invasive polyp)", "9:Unknown if referred"), false));
    list.add(new FileManDD.FieldSpec("272", "DATE CHEMOTHERAPY RECOMMENDED", "dateChemotherapyRecommended", "DATE_FM", "PM", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "ANTI-EGFR MoAB THERAPY", "antiEgfrMoabTherapy", "SET_OF_CODES", "PM", "22", "", List.of("0:No", "1:Yes", "8:NA (Stage < 4)", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("274", "PERIRECTAL LN INVOLVEMENT", "perirectalLnInvolvement", "SET_OF_CODES", "PM", "23", "", List.of("0:No", "1:Yes", "8:NA (no surgery)", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("275", "RISK OF RECURRENCE", "riskOfRecurrence", "SET_OF_CODES", "PM", "24", "", List.of("1:Low", "2:Medium", "3:High", "8:NA", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("276", "ANDROGEN DEPRIVATION THERAPY", "androgenDeprivationTherapy", "SET_OF_CODES", "PM", "25", "", List.of("0:ADT not administered", "1:GnRH/LHRH agonist", "2:Antiandrogen", "3:CYP17 inhibitor", "4:Combination", "5:Orchiectomy", "8:NA", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("277", "DATE ADT INITIATED", "dateAdtInitiated", "DATE_FM", "PM", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "NON-ADT CHEMOTHERAPY", "nonAdtChemotherapy", "SET_OF_CODES", "PM", "27", "", List.of("0:No non-ADT chemotherapy administered", "1:Docetaxel", "2:Cabazitaxel", "3:Sipuleucel-T", "4:Other", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("279", "CLINICAL TRIALS DISCUSSION", "clinicalTrialsDiscussion", "SET_OF_CODES", "25", "4", "", List.of("0:NA (Not discussed)", "1:With patient", "2:With Tumor Board", "3:With both patient and Tumor Board", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("280", "CLIN TNM DOCUMENTATION PRE-TX ", "clinTnmDocumentationPreTx", "SET_OF_CODES", "25", "5", "", List.of("1:Yes", "2:No", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("280.1", "CL TNM DOCUMENTATION LOCATION", "clTnmDocumentationLocation", "STRING", "25", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280.2", "CL TNM DOCUMENTATION DATE", "clTnmDocumentationDate", "DATE_FM", "25", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "TX GUIDELINES DISCUSSION", "txGuidelinesDiscussion", "SET_OF_CODES", "25", "6", "", List.of("0:NA (Not eligible)", "1:Eligible", "2:Eligible but not discussed", "3:Discussed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("282", "VACCR EXTRACT INDICATOR", "vaccrExtractIndicator", "SET_OF_CODES", "EDITS", "3", "", List.of("N:New", "U:Update"), false));
    list.add(new FileManDD.FieldSpec("283", "CS FIELD NEEDING REVIEW", "csFieldNeedingReview", "STRING", "CS3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284", "UDF1", "udf1", "STRING", "25", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.1", "UDF2", "udf2", "STRING", "25", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.2", "UDF3", "udf3", "STRING", "25", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.3", "UDF4", "udf4", "STRING", "25", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.4", "UDF5", "udf5", "STRING", "25", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.5", "UDF6", "udf6", "STRING", "25", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.6", "UDF7", "udf7", "STRING", "25", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.7", "UDF8", "udf8", "STRING", "25", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.8", "UDF9", "udf9", "STRING", "25", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284.9", "UDF10", "udf10", "STRING", "25", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("285", "TEXT-STAGING", "textStaging", "WORD_PROCESSING", "22.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("286", "TEXT-SITE SPECIFIC DATA ITEMS", "textSiteSpecificDataItems", "WORD_PROCESSING", "22.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("287", "TEXT-COVID-19", "textCovid19", "WORD_PROCESSING", "22.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("288", "TOBACCO USE SMOKING STATUS", "tobaccoUseSmokingStatus", "SET_OF_CODES", "25", "21", "", List.of("0:Never smoker", "1:Current smoker (or if quit within 30 days prior to dx)", "2:Former smoker (must have quit 31 days or more prior to dx)", "3:Smoker, current status unknown", "9:Unknown if ever smoked"), false));
    list.add(new FileManDD.FieldSpec("289", "TEXT-HIV, SCA, DRUG & ETOH", "textHivScaDrugEtoh", "WORD_PROCESSING", "22.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "PATIENT REFERRED FOR TREATMENT", "patientReferredForTreatment", "SET_OF_CODES", "BLA1", "1", "", List.of("1:Another hospital", "2:Staff physician office", "3:Non-staff physician office", "4:Free standing facility", "5:Other", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("301", "LENGTH OF STAY", "lengthOfStay", "NUMBER", "BLA1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "HISTORY OF CERVIX CA (PT)", "historyOfCervixCaPt", "SET_OF_CODES", "BLA1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("303", "HISTORY OF COLON CA (PT)", "historyOfColonCaPt", "SET_OF_CODES", "BLA1", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("304", "HISTORY OF BLADDER CA (PT)", "historyOfBladderCaPt", "SET_OF_CODES", "BLA1", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("305", "HISTORY OF HEAD & NECK CA (PT)", "historyOfHeadNeckCaPt", "SET_OF_CODES", "BLA1", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("306", "HISTORY OF KIDNEY CA (PT)", "historyOfKidneyCaPt", "SET_OF_CODES", "BLA1", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("307", "HISTORY OF PROSTATE CA (PT)", "historyOfProstateCaPt", "SET_OF_CODES", "BLA1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("308", "HISTORY OF OTHER CA (PT)", "historyOfOtherCaPt", "SET_OF_CODES", "BLA1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("309", "HISTORY OF BLADDER CA (FAM)", "historyOfBladderCaFam", "SET_OF_CODES", "BLA1", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("310", "HISTORY OF COLON CA (FAM)", "historyOfColonCaFam", "SET_OF_CODES", "BLA1", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("311", "HISTORY OF LUNG CA (FAM)", "historyOfLungCaFam", "SET_OF_CODES", "BLA1", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("312", "HISTORY OF PROSTATE CA (FAM)", "historyOfProstateCaFam", "SET_OF_CODES", "BLA1", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("313", "HISTORY OF OTHER CA (FAM)", "historyOfOtherCaFam", "SET_OF_CODES", "BLA1", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("314", "SMOKING HISTORY", "smokingHistory", "NUMBER", "BLA1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("315", "DURATION OF SMOKING HISTORY", "durationOfSmokingHistory", "NUMBER", "BLA1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("316", "DURATION OF SMOKE FREE HISTORY", "durationOfSmokeFreeHistory", "NUMBER", "BLA1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("317", "GROSS HEMATURIA", "grossHematuria", "SET_OF_CODES", "BLA1", "18", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("318", "MICROSCOPIC HEMATURIA", "microscopicHematuria", "SET_OF_CODES", "BLA1", "19", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("319", "URINARY FREQUENCY", "urinaryFrequency", "SET_OF_CODES", "BLA1", "20", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("320", "BLADDER IRRITABILITY", "bladderIrritability", "SET_OF_CODES", "BLA1", "21", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("321", "DYSURIA", "dysuria", "SET_OF_CODES", "BLA1", "22", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("322", "OTHER CLINICAL DETECTIONS", "otherClinicalDetections", "SET_OF_CODES", "BLA1", "23", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("323", "ONSET OF SYMPTOMS", "onsetOfSymptoms", "DATE_FM", "BLA1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("324", "DURATION OF GROSS HEMATURIA", "durationOfGrossHematuria", "NUMBER", "BLA1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("325", "DURATION OF DYSURIA", "durationOfDysuria", "NUMBER", "BLA1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("326", "BIMANAUL EXAM OF BLADDER", "bimanaulExamOfBladder", "SET_OF_CODES", "BLA1", "27", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("327", "CYSTOSCOPY WITH BIOPSY", "cystoscopyWithBiopsy", "SET_OF_CODES", "BLA1", "28", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("328", "CYSTOSCOPY WITHOUT BIOPSY", "cystoscopyWithoutBiopsy", "SET_OF_CODES", "BLA1", "29", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("329", "FLOW CYTOMETRY", "flowCytometry", "SET_OF_CODES", "BLA1", "30", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("330", "INTRAVENOUS PYELOGRAM (BLA)", "intravenousPyelogramBla", "SET_OF_CODES", "BLA1", "31", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("331", "URINE CYTOLOGY", "urineCytology", "SET_OF_CODES", "BLA1", "32", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("332", "URINALYSIS", "urinalysis", "SET_OF_CODES", "BLA1", "33", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("333", "OTHER DIAGNOSTIC PROCEDURES", "otherDiagnosticProcedures", "SET_OF_CODES", "BLA1", "34", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("334", "SPECIALTY MAKING DIAGNOSIS", "specialtyMakingDiagnosis", "SET_OF_CODES", "BLA1", "35", "", List.of("0:Internal Medicine", "1:Family Practice", "2:General Surgeon", "3:Surgical Oncologist", "4:Urologist", "5:Urologic Oncologist", "6:Medical Oncologist", "7:Radiation Oncologist", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("335", "ABDOMINAL ULTRASOUND", "abdominalUltrasound", "SET_OF_CODES", "BLA1", "36", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("336", "BONE IMAGING", "boneImaging", "SET_OF_CODES", "BLA1", "37", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("337", "CHEST X-RAY (BLADDER)", "chestXRayBladder", "SET_OF_CODES", "BLA1", "38", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("338", "CT CHEST/LUNG", "ctChestLung", "SET_OF_CODES", "BLA1", "39", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("339", "CT ABDOMEN/PELVIS", "ctAbdomenPelvis", "SET_OF_CODES", "BLA1", "40", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("340", "CT OTHER", "ctOther", "SET_OF_CODES", "BLA1", "41", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("341", "MRI PELVIS/ABDOMEN", "mriPelvisAbdomen", "SET_OF_CODES", "BLA1", "42", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("342", "MRI OTHER", "mriOther", "SET_OF_CODES", "BLA1", "43", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("343", "OTHER STAGING PROCEDURES", "otherStagingProcedures", "SET_OF_CODES", "BLA1", "44", "", List.of("0:Not done", "1:Done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("344", "PRESENCE OF HYDRONEPHROSIS", "presenceOfHydronephrosis", "SET_OF_CODES", "BLA1", "45", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("345", "PRESENCE OF MULTIPLE TUMORS", "presenceOfMultipleTumors", "SET_OF_CODES", "BLA1", "46", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
  }

  private static void addFields_165_5_7(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("346", "PROTOCOL ELIGIBILITY STATUS", "protocolEligibilityStatus", "SET_OF_CODES", "BLA2", "1", "", List.of("0:Not available", "1:On protocol", "2:Ineligible (age,stage,etc.)", "3:Ineligible (comorbidity, preexist cond)", "4:Entered but withdrawn", "6:Eligible, not entered", "7:Eligible, refused", "8:Not recommended", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("347", "MANAGING PHYSICIAN (PRIMARY)", "managingPhysicianPrimary", "POINTER", "BLA2", "2", "166.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("348", "MANAGING PHYSICIAN (SECONDARY)", "managingPhysicianSecondary", "POINTER", "BLA2", "3", "166.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("349", "TUMOR RESECTION DURING TURB", "tumorResectionDuringTurb", "SET_OF_CODES", "BLA2", "4", "", List.of("1:Visibly complete resection", "2:Visibly incomplete resection", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("350", "TYPE OF URINARY DIVERSION", "typeOfUrinaryDiversion", "SET_OF_CODES", "BLA2", "5", "", List.of("1:Ileoconduit", "2:Continent cutaneous", "3:Neobladder", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("351", "PELVIC LYMPH NODE DISSECT (BL)", "pelvicLymphNodeDissectBl", "SET_OF_CODES", "BLA2", "6", "", List.of("0:Not done", "1:Done", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("352", "BLEEDING REQUIRING TRANSFUSION", "bleedingRequiringTransfusion", "SET_OF_CODES", "BLA2", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("353", "DEEP VENOUS THROMBOSIS", "deepVenousThrombosis", "SET_OF_CODES", "BLA2", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("354", "MYOCARDIAL INFARCTION (MI)", "myocardialInfarctionMi", "SET_OF_CODES", "BLA2", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("355", "PELVIC ABSCESS", "pelvicAbscess", "SET_OF_CODES", "BLA2", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("356", "PNEUMONIA REQ ANTIBIOTICS", "pneumoniaReqAntibiotics", "SET_OF_CODES", "BLA2", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("357", "POST-OPERATIVE DEATH", "postOperativeDeath", "SET_OF_CODES", "BLA2", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("358", "PULMONARY EMBOLISM/THROMBOSIS", "pulmonaryEmbolismThrombosis", "SET_OF_CODES", "BLA2", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("359", "REOPERATION", "reoperation", "SET_OF_CODES", "BLA2", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("360", "OTHER SURGICAL COMPLICATIONS", "otherSurgicalComplications", "SET_OF_CODES", "BLA2", "15", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("361", "DATE RADIATION ENDED", "dateRadiationEnded", "DATE_FM", "BLA2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362", "TOTAL RAD (cGy/rad) DOSE", "totalRadCgyRadDose", "NUMBER", "BLA2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("363", "REGIONAL TREATMENT MODALITY", "regionalTreatmentModality", "POINTER", "BLA2", "18", "166.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("363.1", "BOOST TREATMENT MODALITY", "boostTreatmentModality", "POINTER", "24", "9", "166.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("364", "URINARY INCONTINENCE", "urinaryIncontinence", "SET_OF_CODES", "BLA2", "19", "", List.of("0:None", "1:Yes", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("365", "HEMATURIA", "hematuria", "SET_OF_CODES", "BLA2", "20", "", List.of("0:None", "1:Yes", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("366", "RADIATION BOWEL INJURY", "radiationBowelInjury", "SET_OF_CODES", "BLA2", "21", "", List.of("0:None", "1:Yes", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("367", "DATE CHEMOTHERAPY ENDED", "dateChemotherapyEnded", "DATE_FM", "BLA2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("368", "ROUTE CHEMOTHERAPY ADMIN", "routeChemotherapyAdmin", "SET_OF_CODES", "BLA2", "23", "", List.of("0:No chemotherapy", "1:Systemic", "2:Intravesicle", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("369", "ADRIAMYCIN", "adriamycin", "SET_OF_CODES", "BLA2", "24", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("370", "CARBOPLATINUM", "carboplatinum", "SET_OF_CODES", "BLA2", "25", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("371", "CISPLATIN", "cisplatin", "SET_OF_CODES", "BLA2", "26", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("372", "CYCLOPHOSPHAMIDE", "cyclophosphamide", "SET_OF_CODES", "BLA2", "27", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("373", "5-FLUOROURACIL", "f373_5Fluorouracil", "SET_OF_CODES", "BLA2", "28", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("374", "GALLIUM NITRATE", "galliumNitrate", "SET_OF_CODES", "BLA2", "29", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("375", "IFOSFAMIDE", "ifosfamide", "SET_OF_CODES", "BLA2", "30", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("376", "METHOTREXATE", "methotrexate", "SET_OF_CODES", "BLA2", "31", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("377", "TAXOL", "taxol", "SET_OF_CODES", "BLA2", "32", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("378", "THIOTEPA", "thiotepa", "SET_OF_CODES", "BLA2", "33", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("379", "VINBLASTINE", "vinblastine", "SET_OF_CODES", "BLA2", "34", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("380", "OTHER CHEMOTHERAPEUTIC AGENTS", "otherChemotherapeuticAgents", "SET_OF_CODES", "BLA2", "35", "", List.of("0:No", "1:Yes", "8:NA, no chemotherapy administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("381", "INDICATION FOR ADMIN OF AGENTS", "indicationForAdminOfAgents", "SET_OF_CODES", "BLA2", "36", "", List.of("0:No agents administered, NA", "1:Metastatic disease", "2:Adjuvant therapy", "3:Neoadjuvant therapy", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("382", "REASON CHEMOTHERAPY STOPPED", "reasonChemotherapyStopped", "SET_OF_CODES", "BLA2", "41", "", List.of("0:Treatment completed, NA", "1:Complications", "2:Disease progression", "3:Recommended but medically contraindicated", "8:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("383", "BCG", "bcg", "SET_OF_CODES", "BLA2", "37", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("384", "INTERFERON", "interferon", "SET_OF_CODES", "BLA2", "38", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("385", "INTERLEUKIN-2", "interleukin2", "SET_OF_CODES", "BLA2", "39", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("386", "OTHER TYPE OF IMMUNOTHERAPY", "otherTypeOfImmunotherapy", "SET_OF_CODES", "BLA2", "40", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("387", "TYPE OF 1ST RECURRENCE/BLADDER", "typeOf1stRecurrenceBladder", "SET_OF_CODES", "BLA2", "42", "", List.of("0:No recurrence", "1:Bladder, superficial", "2:Bladder, muscle invasion", "3:Bladder, NOS", "4:Pelvis", "5:Distant", "8:Never disease-free", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("400", "HISTORY OF THYROID CA (FAM)", "historyOfThyroidCaFam", "SET_OF_CODES", "THY1", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("401", "HISTORY OF LYMPHOMA (PT)", "historyOfLymphomaPt", "SET_OF_CODES", "THY1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("402", "HISTORY OF CHILDHOOD MALIG", "historyOfChildhoodMalig", "SET_OF_CODES", "THY1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("403", "PRIOR EXPOSURE TO RADIATION", "priorExposureToRadiation", "SET_OF_CODES", "THY1", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("404", "HISTORY OF GOITER (PT)", "historyOfGoiterPt", "SET_OF_CODES", "THY1", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("405", "HISTORY OF GOITER (FAM)", "historyOfGoiterFam", "SET_OF_CODES", "THY1", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("406", "HISTORY OF GRAVES DISEASE (PT)", "historyOfGravesDiseasePt", "SET_OF_CODES", "THY1", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("407", "HISTORY OF THYROIDITIS (PT)", "historyOfThyroiditisPt", "SET_OF_CODES", "THY1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("408", "DYSPHAGIA", "dysphagia", "SET_OF_CODES", "THY1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("409", "HOARSENESS OR VOICE CHANGE", "hoarsenessOrVoiceChange", "SET_OF_CODES", "THY1", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("410", "NECK NODAL MASS", "neckNodalMass", "SET_OF_CODES", "THY1", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("411", "PAIN, BONE", "painBone", "SET_OF_CODES", "THY1", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("412", "PAIN, NECK", "painNeck", "SET_OF_CODES", "THY1", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("413", "PATHOLOGIC FRACTURE", "pathologicFracture", "SET_OF_CODES", "THY1", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("414", "STRIDOR/DIFFICULTY BREATHING", "stridorDifficultyBreathing", "SET_OF_CODES", "THY1", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("415", "THYROID MASS", "thyroidMass", "SET_OF_CODES", "THY1", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("416", "WEIGHT LOSS", "weightLoss", "SET_OF_CODES", "THY1", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("417", "OTHER SIGNS/SYMPTOMS", "otherSignsSymptoms", "SET_OF_CODES", "THY1", "18", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("418", "BONE SCAN (THYROID)", "boneScanThyroid", "SET_OF_CODES", "THY1", "19", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("419", "CHEST X-RAY (THYROID)", "chestXRayThyroid", "SET_OF_CODES", "THY1", "20", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("420", "CT SCAN OF NECK (THYROID)", "ctScanOfNeckThyroid", "SET_OF_CODES", "THY1", "21", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("421", "CT SCAN OF CHEST", "ctScanOfChest", "SET_OF_CODES", "THY1", "22", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("422", "INCISIONAL BIOPSY OF THYROID", "incisionalBiopsyOfThyroid", "SET_OF_CODES", "THY1", "23", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("423", "LARYNGOSCOPY", "laryngoscopy", "SET_OF_CODES", "THY1", "24", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("424", "NECK X-RAY (AP & LATERAL)", "neckXRayApLateral", "SET_OF_CODES", "THY1", "25", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("425", "NEEDLE ASPIRATION OF NECK NODE", "needleAspirationOfNeckNode", "SET_OF_CODES", "THY1", "26", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("426", "NEEDLE ASPIRATION OF THYROID", "needleAspirationOfThyroid", "SET_OF_CODES", "THY1", "27", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("427", "MRI OF NECK", "mriOfNeck", "SET_OF_CODES", "THY1", "28", "", List.of("0:Test not donw", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("428", "THYROID SCAN", "thyroidScan", "SET_OF_CODES", "THY1", "29", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("429", "ULTRASOUND OF THYROID", "ultrasoundOfThyroid", "SET_OF_CODES", "THY1", "30", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("430", "OTHER DIAGNOSTIC/SURGICAL TEST", "otherDiagnosticSurgicalTest", "SET_OF_CODES", "THY1", "31", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if other test done"), false));
    list.add(new FileManDD.FieldSpec("431", "BLOOD VESSEL INVASION", "bloodVesselInvasion", "SET_OF_CODES", "THY1", "32", "", List.of("0:No invasion", "1:Yes", "8:No surgery, not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("432", "EXTRA-THYROIDAL EXTENSION", "extraThyroidalExtension", "SET_OF_CODES", "THY1", "33", "", List.of("0:No extension", "1:Esophagus", "2:Trachea", "3:Larynx", "4:Strap muscles", "5:Soft tissue", "6:Multiple sites", "7:Extension, NOS", "8:Not applicable, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("433", "MULTIFOCAL", "multifocal", "SET_OF_CODES", "THY1", "34", "", List.of("0:No", "1:Microscopic", "2:Gross", "3:Multifocal, NOS", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("434", "LOCATION OF POSITIVE NODES", "locationOfPositiveNodes", "SET_OF_CODES", "THY1", "35", "", List.of("0:No positive nodes", "1:Perithyroid only", "2:Lateral neck only", "3:Mediastinum only", "4:Multiple regions", "5:Other", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("435", "DATE MOST DEFINITIVE SURG DIS", "dateMostDefinitiveSurgDis", "DATE_FM", "THY1", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("436", "AIRWAY PROBLEM", "airwayProblem", "SET_OF_CODES", "THY1", "37", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
  }

  private static void addFields_165_5_8(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("437", "BLEEDING/HEMATOMA", "bleedingHematoma", "SET_OF_CODES", "THY1", "38", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("438", "HYPOCALCEMIA", "hypocalcemia", "SET_OF_CODES", "THY1", "39", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("439", "RECURRENT NERVE INJURY", "recurrentNerveInjury", "SET_OF_CODES", "THY1", "40", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("440", "WOUND INFECTION", "woundInfection", "SET_OF_CODES", "THY1", "41", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("441", "POSTOPERATIVE DEATH", "postoperativeDeath", "SET_OF_CODES", "THY1", "42", "", List.of("0:No", "1:Yes", "8:Not applicable, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("442", "REGIONAL DOSE: cGy", "regionalDoseCgy", "NUMBER", "THY1", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("443", "BOOST DOSE: cGy", "boostDoseCgy", "NUMBER", "THY1", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("444", "INITIAL DOSE OF RADIOIODINE", "initialDoseOfRadioiodine", "NUMBER", "THY1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445", "SECOND DOSE OF RADIOIODINE", "secondDoseOfRadioiodine", "NUMBER", "THY1", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("446", "ADJUVANT CHEMOTHERAPY (THY)", "adjuvantChemotherapyThy", "SET_OF_CODES", "THY1", "47", "", List.of("0:No concomitant treatment", "1:Radiation treatment and concomitant adjuvant chemotherapy", "9:Unknown if therapy concomitant"), false));
    list.add(new FileManDD.FieldSpec("500", "HISTORY OF SOFT TIS SARC (FAM)", "historyOfSoftTisSarcFam", "SET_OF_CODES", "STS1", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("501", "HISTORY OF ANY CANCER (PT)", "historyOfAnyCancerPt", "SET_OF_CODES", "STS1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("502", "ANGIOGRAM OF PRIMARY", "angiogramOfPrimary", "SET_OF_CODES", "STS1", "3", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("503", "BONE MARROW ASPIRATE OR BIOPSY", "boneMarrowAspirateOrBiopsy", "SET_OF_CODES", "STS1", "4", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("504", "BONE SCAN (SOFT TIS SARCOMA)", "boneScanSoftTisSarcoma", "SET_OF_CODES", "STS1", "5", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("505", "CHEST X-RAY (STS/NHL)", "chestXRayStsNhl", "SET_OF_CODES", "STS1", "6", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("506", "CT SCAN OF CHEST (STS)", "ctScanOfChestSts", "SET_OF_CODES", "STS1", "7", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("507", "CT SCAN OF PRIMARY", "ctScanOfPrimary", "SET_OF_CODES", "STS1", "8", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("508", "LIVER FUNCTION STUDIES (STS)", "liverFunctionStudiesSts", "SET_OF_CODES", "STS1", "9", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("509", "LYMPHANGIOGRAM", "lymphangiogram", "SET_OF_CODES", "STS1", "10", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("510", "MRI OF PRIMARY", "mriOfPrimary", "SET_OF_CODES", "STS1", "11", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("511", "MRI OF OTHER", "mriOfOther", "SET_OF_CODES", "STS1", "12", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("512", "SKELETAL X-RAY", "skeletalXRay", "SET_OF_CODES", "STS1", "13", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("513", "SONOGRAM", "sonogram", "SET_OF_CODES", "STS1", "14", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("514", "CYTOGENETICS", "cytogenetics", "SET_OF_CODES", "STS1", "15", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("515", "ELECTRON MICROSCOPY", "electronMicroscopy", "SET_OF_CODES", "STS1", "16", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("516", "IMMUNOHISTOCHEMISTRY", "immunohistochemistry", "SET_OF_CODES", "STS1", "17", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("517", "IN SITU HYBRIDIZATION", "inSituHybridization", "SET_OF_CODES", "STS1", "18", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("518", "OUTSIDE CONFIRMATION REQUESTED", "outsideConfirmationRequested", "SET_OF_CODES", "STS1", "19", "", List.of("0:No", "1:Yes", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("519", "SUBSITE", "subsite", "POINTER", "STS1", "20", "166.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "TYPE OF ADDITIONAL CODING SYS", "typeOfAdditionalCodingSys", "SET_OF_CODES", "STS1", "21", "", List.of("1:1 to 3 system", "2:1 to 2 or high/low system", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("521", "VALUE OF ADDITIONAL CODING SYS", "valueOfAdditionalCodingSys", "SET_OF_CODES", "STS1", "22", "", List.of("1:1", "2:2", "3:3", "5:Low", "6:High", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("522", "PATHOLOGIC SIZE OF TUMOR", "pathologicSizeOfTumor", "NUMBER", "STS1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("523", "DEPTH OF TUMOR", "depthOfTumor", "SET_OF_CODES", "STS1", "24", "", List.of("1:Superficial (above muscle fascia)", "2:Deep (all else)", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("524", "CONSULTATIONS (MED ONCOLOGIST)", "consultationsMedOncologist", "SET_OF_CODES", "STS1", "25", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("525", "CONSULTATIONS (RAD ONCOLOGIST)", "consultationsRadOncologist", "SET_OF_CODES", "STS1", "26", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("526", "TREATING SURGEON", "treatingSurgeon", "SET_OF_CODES", "STS2", "1", "", List.of("1:General surgeon", "2:Orthopedic surgeon", "3:Urologist", "4:Gynecologist", "5:ENT (ear, nose and throat)", "6:Other", "8:Not applicable, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("527", "ASA CLASS", "asaClass", "SET_OF_CODES", "STS2", "2", "", List.of("1:No systemic disturbance", "2:Mild to moderate systemic disturbance", "3:Severe systemic disturbance", "4:Life-threatening disturbance", "5:Moribund with little chance of survival", "9:Class unknown or not applicable"), false));
    list.add(new FileManDD.FieldSpec("528", "FINE NEEDLE ASPIRATION", "fineNeedleAspiration", "NUMBER", "STS1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("529", "CORE NEEDLE BIOPSY", "coreNeedleBiopsy", "NUMBER", "STS1", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("530", "INCISIONAL BIOPSY (STS PCE)", "incisionalBiopsyStsPce", "NUMBER", "STS1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("531", "EXCISIONAL BIOPSY", "excisionalBiopsy", "NUMBER", "STS1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("532", "EXTERNAL BEAM RADIATION", "externalBeamRadiation", "SET_OF_CODES", "STS2", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("533", "EXTERNAL BEAM RAD FRACTIONS", "externalBeamRadFractions", "NUMBER", "STS2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("534", "EXTERNAL BEAM RADIATION ENERGY", "externalBeamRadiationEnergy", "NUMBER", "STS2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("535", "INTRAOPERATIVE RADIATION", "intraoperativeRadiation", "SET_OF_CODES", "STS2", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("536", "INTRAOPERATIVE RADIATION DOSE", "intraoperativeRadiationDose", "NUMBER", "STS2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537", "INTRAOPERATIVE RADIATION ENER", "intraoperativeRadiationEner", "NUMBER", "STS2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("538", "BRACHYTHERAPY", "brachytherapy", "SET_OF_CODES", "STS2", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("539", "BRACHYTHERAPY DAYS", "brachytherapyDays", "NUMBER", "STS2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("540", "BRACHYTHERAPY RADIATION DOSE", "brachytherapyRadiationDose", "NUMBER", "STS2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("541", "DATE BRACHYTHERAPY STARTED", "dateBrachytherapyStarted", "DATE_FM", "STS2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("542", "DATE BRACHYTHERAPY ENDED", "dateBrachytherapyEnded", "DATE_FM", "STS2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("543", "CYTOXAN", "cytoxan", "SET_OF_CODES", "STS2", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("544", "DTIC", "dtic", "SET_OF_CODES", "STS2", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("545", "DOXORUBICIN (STS)", "doxorubicinSts", "SET_OF_CODES", "STS2", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("546", "ETOPOSIDE", "etoposide", "SET_OF_CODES", "STS2", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("547", "CISPLATIN METHOD OF DELIVERY", "cisplatinMethodOfDelivery", "SET_OF_CODES", "STS2", "18", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("548", "CYTOXAN METHOD OF DELIVERY", "cytoxanMethodOfDelivery", "SET_OF_CODES", "STS2", "19", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("549", "DTIC METHOD OF DELIVERY", "dticMethodOfDelivery", "SET_OF_CODES", "STS2", "20", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("550", "DOXORUBICIN METHOD OF DELIVERY", "doxorubicinMethodOfDelivery", "SET_OF_CODES", "STS2", "21", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("551", "ETOPOSIDE METHOD OF DELIVERY", "etoposideMethodOfDelivery", "SET_OF_CODES", "STS2", "22", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("552", "IFOSFAMIDE METHOD OF DELIVERY", "ifosfamideMethodOfDelivery", "SET_OF_CODES", "STS2", "23", "", List.of("1:Bolus", "2:Infusion", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("553", "CISPLATIN LOCATION", "cisplatinLocation", "SET_OF_CODES", "STS2", "24", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("554", "CYTOXAN LOCATION", "cytoxanLocation", "SET_OF_CODES", "STS2", "25", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("555", "DTIC LOCATION", "dticLocation", "SET_OF_CODES", "STS2", "26", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("556", "DOXORUBICIN LOCATION", "doxorubicinLocation", "SET_OF_CODES", "STS2", "27", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("557", "ETOPOSIDE LOCATION", "etoposideLocation", "SET_OF_CODES", "STS2", "28", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("558", "IFOSFAMIDE LOCATION", "ifosfamideLocation", "SET_OF_CODES", "STS2", "29", "", List.of("1:Intra-arterial", "2:Intravenous", "3:Oral", "8:Not applicable", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("559", "COLONY STIMULATING FACTORS", "colonyStimulatingFactors", "SET_OF_CODES", "STS2", "30", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("560", "PROTOCOL PARTICIPATION", "protocolParticipation", "SET_OF_CODES", "STS2", "31", "", List.of("00:Not on/NA", "01:NSABP", "02:GOG", "03:RTOG", "04:SWOG", "05:ECOG", "06:POG", "07:CCG", "08:CALGB", "09:NCI", "10:ACS", "11:National protocol, NOS"), false));
    list.add(new FileManDD.FieldSpec("561", "OTHER PROTOCOL", "otherProtocol", "SET_OF_CODES", "STS2", "32", "", List.of("0:Not on protocol/not applicable", "1:In house protocol", "2:Non-cooperative, multi-institutional protocol", "3:On protocol, type unknown", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("562", "REFERRED TO REHAB SERVICES", "referredToRehabServices", "SET_OF_CODES", "STS2", "33", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("563", "PHYSICAL THERAPY/REHABILTATION", "physicalTherapyRehabiltation", "SET_OF_CODES", "STS2", "34", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("564", "TRANSFERRED TO REHABILITATION", "transferredToRehabilitation", "SET_OF_CODES", "STS2", "35", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("565", "NUMBER OF HOSPITALIZATIONS", "numberOfHospitalizations", "NUMBER", "STS2", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("566", "TOTAL LENGTH OF STAYS", "totalLengthOfStays", "NUMBER", "STS2", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("567", "DATE EXT BEAM RAD STARTED", "dateExtBeamRadStarted", "DATE_FM", "STS2", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "CLINICAL DX WITH BONE LESION", "clinicalDxWithBoneLesion", "SET_OF_CODES", "PRO1", "1", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("601", "CLINICAL DX BY RECTAL EXAM", "clinicalDxByRectalExam", "SET_OF_CODES", "PRO1", "2", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
  }

  private static void addFields_165_5_9(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("602", "CYTOLOGY", "cytology", "SET_OF_CODES", "PRO1", "3", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("603", "INCIDENTAL FINDING IN TURP", "incidentalFindingInTurp", "SET_OF_CODES", "PRO1", "4", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("604", "NEEDLE ASPIRATION BIOPSY", "needleAspirationBiopsy", "SET_OF_CODES", "PRO1", "5", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("605", "NEEDLE BIOPSY, NOS", "needleBiopsyNos", "SET_OF_CODES", "PRO1", "6", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("606", "PERINEAL BIOPSY", "perinealBiopsy", "SET_OF_CODES", "PRO1", "7", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("607", "TRANSRECTAL BIOPSY", "transrectalBiopsy", "SET_OF_CODES", "PRO1", "8", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("608", "TRUS", "trus", "SET_OF_CODES", "PRO1", "9", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("609", "TRANSURETHRAL RESECTION", "transurethralResection", "SET_OF_CODES", "PRO1", "10", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("610", "OTHER METHOD OF DX (PROSTATE)", "otherMethodOfDxProstate", "SET_OF_CODES", "PRO1", "11", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("611", "BONE MARROW ASPIRATION", "boneMarrowAspiration", "SET_OF_CODES", "PRO1", "12", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("612", "BONE SCAN (PROSTATE)", "boneScanProstate", "SET_OF_CODES", "PRO1", "13", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("613", "BONE X-RAY", "boneXRay", "SET_OF_CODES", "PRO1", "14", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("614", "CHEST X-RAY (PROSTATE)", "chestXRayProstate", "SET_OF_CODES", "PRO1", "15", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("615", "CT SCAN OF PRIMARY SITE", "ctScanOfPrimarySite", "SET_OF_CODES", "PRO1", "16", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("616", "INTRAVENOUS PYELOGRAM (PRO)", "intravenousPyelogramPro", "SET_OF_CODES", "PRO1", "17", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("617", "LIVER SCAN", "liverScan", "SET_OF_CODES", "PRO1", "18", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("618", "MRI (PRO)", "mriPro", "SET_OF_CODES", "PRO1", "19", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("619", "PELVIC LYMPH NODE DISSECT (PR)", "pelvicLymphNodeDissectPr", "SET_OF_CODES", "PRO1", "20", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("620", "PROSTATIC ACID PHOSPHATASE", "prostaticAcidPhosphatase", "SET_OF_CODES", "PRO1", "21", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("621", "PROSTATE SPECIFIC ANTIGEN", "prostateSpecificAntigen", "SET_OF_CODES", "PRO1", "22", "", List.of("1:Normal", "2:Abnormal/elevated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("622", "OTHER DIAGNOSTIC INFORMATION", "otherDiagnosticInformation", "SET_OF_CODES", "PRO1", "23", "", List.of("1:Normal", "2:Abnormal/elelvated", "8:Test not done/unknown if done", "9:Test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("623", "GLEASON SCORE CLIN - OBSOLETE", "gleasonScoreClinObsolete", "STRING", "PRO1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623.1", "PREDOMINANT PATTERN (02-40)", "predominantPattern0240", "NUMBER", "PRO2", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623.2", "LESSER PATTERN (02-40)", "lesserPattern0240", "NUMBER", "PRO2", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623.3", "GLEASON'S SCORE (50-70)", "gleasonSScore5070", "STRING", "PRO2", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623.4", "PREDOMINANT PATTERN (50-70)", "predominantPattern5070", "NUMBER", "PRO2", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623.5", "LESSER PATTERN (50-70)", "lesserPattern5070", "NUMBER", "PRO2", "47", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("624", "RESEARCH PROTOCOL", "researchProtocol", "SET_OF_CODES", "PRO1", "25", "", List.of("1:In-house", "2:Cooperative group", "3:Not in a protocol", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("625", "RAD THERAPY PLANNED/GIVEN", "radTherapyPlannedGiven", "SET_OF_CODES", "PRO1", "26", "", List.of("1:Yes", "2:No, not recommended", "3:Patient refused radiation therapy", "4:Radiation was planned, but not given", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("626", "INTERSTITIAL RAD PLANNED/GIVEN", "interstitialRadPlannedGiven", "SET_OF_CODES", "PRO1", "27", "", List.of("1:Yes", "2:No, not recommended", "3:Patient refused radiation therapy", "4:Radiation was planned, but not given", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("627", "IODINE 125", "iodine125", "SET_OF_CODES", "PRO1", "28", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("628", "GOLD 198", "gold198", "SET_OF_CODES", "PRO1", "29", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("629", "PALLADIUM 103", "palladium103", "SET_OF_CODES", "PRO1", "30", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("630", "IRIDIUM 192", "iridium192", "SET_OF_CODES", "PRO1", "31", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("631", "OTHER INTERSTITIAL, NOS", "otherInterstitialNos", "SET_OF_CODES", "PRO1", "32", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("632", "EXTERNAL RAD PLANNED/GIVEN", "externalRadPlannedGiven", "SET_OF_CODES", "PRO1", "33", "", List.of("1:Yes", "2:No, not recommended", "3:Patient refused external radiation", "4:Radiation was planned, but not given", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("633", "PROSTATE REGION ONLY", "prostateRegionOnly", "SET_OF_CODES", "PRO1", "34", "", List.of("0:No, region/site not targeted", "1:Yes", "8:NA, external radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("634", "PROSTATE AND PELVIC NODES", "prostateAndPelvicNodes", "SET_OF_CODES", "PRO1", "35", "", List.of("0:No, region/site not targeted", "1:Yes", "8:NA, external radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("635", "PROSTATE & PELVIC PARA-AORTIC", "prostatePelvicParaAortic", "SET_OF_CODES", "PRO1", "36", "", List.of("0:No, region/site not targeted", "1:Yes", "8:NA, external radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("636", "DISTANT METASTATIC SITES", "distantMetastaticSites", "SET_OF_CODES", "PRO1", "37", "", List.of("0:No, region/site not targeted", "1:Yes", "8:NA, external radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("637", "OTHER EXTERNAL SITES, NOS", "otherExternalSitesNos", "SET_OF_CODES", "PRO1", "38", "", List.of("0:No, region/site not targeted", "1:Yes", "8:NA, external radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("638", "TOTAL RAD DOSE (PROSTATE)", "totalRadDoseProstate", "SET_OF_CODES", "PRO1", "39", "", List.of("1:Less than 1999 rad", "2:2000-3000 rad", "3:3001-4000 rad", "4:4001-5000 rad", "5:5001-6000 rad", "6:6001-7000 rad", "7:More than 7001 rad", "8:Not given", "9:Rad does unknown"), false));
    list.add(new FileManDD.FieldSpec("639", "TOTAL RAD DOSE (PELVIC NODES)", "totalRadDosePelvicNodes", "SET_OF_CODES", "PRO1", "40", "", List.of("1:Less than 1999 rad", "2:2000-3000 rad", "3:3001-4000 rad", "4:4001-5000 rad", "5:More than 5001 rad", "8:Not given", "9:Rad dose unknown"), false));
    list.add(new FileManDD.FieldSpec("640", "TOTAL RAD DOSE (PARA-AORTIC)", "totalRadDoseParaAortic", "SET_OF_CODES", "PRO1", "41", "", List.of("1:Less than 1999 rad", "2:2000-3000 rad", "3:3001-4000 rad", "5:More than 5001 rad", "8:Not given", "9:Rad dose unknown"), false));
    list.add(new FileManDD.FieldSpec("641", "RESEARCH PROTOCOL (RADIATION)", "researchProtocolRadiation", "SET_OF_CODES", "PRO1", "42", "", List.of("1:In-house", "2:Cooperative group", "3:Not in a protocol", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("642", "HORMONE THERAPY PLANNED/GIVEN", "hormoneTherapyPlannedGiven", "SET_OF_CODES", "PRO1", "43", "", List.of("1:Yes", "2:No, not recommended", "3:Patient refused hormonal therapy", "4:Hormonal therapy was planned, but not given", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("643", "ESTROGENS", "estrogens", "SET_OF_CODES", "PRO1", "44", "", List.of("0:No", "1:Yes", "9:Unknown", "2:No"), false));
    list.add(new FileManDD.FieldSpec("644", "ANTIANDROGENS", "antiandrogens", "SET_OF_CODES", "PRO1", "45", "", List.of("0:No", "1:Yes", "9:Unknown", "2:No"), false));
    list.add(new FileManDD.FieldSpec("645", "PROGESTATIONAL AGENTS", "progestationalAgents", "SET_OF_CODES", "PRO1", "46", "", List.of("0:No", "1:Yes", "9:Unknown", "2:No"), false));
    list.add(new FileManDD.FieldSpec("646", "LUTEINIZING HORMONES", "luteinizingHormones", "SET_OF_CODES", "PRO1", "47", "", List.of("0:No", "1:Yes", "9:Unknown", "2:No"), false));
    list.add(new FileManDD.FieldSpec("647", "ORCHIECTOMY", "orchiectomy", "SET_OF_CODES", "PRO1", "48", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("648", "OTHER EXOGENOUS HORMONE AGENTS", "otherExogenousHormoneAgents", "SET_OF_CODES", "PRO1", "49", "", List.of("0:No", "1:Yes", "9:Unknown", "2:No"), false));
    list.add(new FileManDD.FieldSpec("649", "BACKACHE (1ST RECURRENCE)", "backache1stRecurrence", "SET_OF_CODES", "PRO1", "50", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("650", "BONE SCAN (1ST RECURRENCE)", "boneScan1stRecurrence", "SET_OF_CODES", "PRO1", "51", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("651", "LETHARGY", "lethargy", "SET_OF_CODES", "PRO1", "52", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("652", "RECTAL EXAM (1ST RECURRENCE)", "rectalExam1stRecurrence", "SET_OF_CODES", "PRO1", "53", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("653", "TUMOR MARKER (1ST RECURRENCE)", "tumorMarker1stRecurrence", "SET_OF_CODES", "PRO1", "54", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("654", "WEIGHT LOSS (1ST RECURRENCE)", "weightLoss1stRecurrence", "SET_OF_CODES", "PRO1", "55", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("655", "OTHER METHODS (1ST RECURRENCE)", "otherMethods1stRecurrence", "SET_OF_CODES", "PRO1", "56", "", List.of("1:Yes", "2:No", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("656", "REASON FOR 2ND COURSE", "reasonFor2ndCourse", "SET_OF_CODES", "PRO1", "57", "", List.of("1:Recurrence", "2:Progression of disease", "8:No therapy", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("657", "FAM HIST OF PROSTATE CA (PR98)", "famHistOfProstateCaPr98", "SET_OF_CODES", "PRO2", "1", "", List.of("0:No", "1:Yes, 1st degree relative", "2:Yes, relative other than 1st degree", "3:Yes, degree of relative unknown", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("658", "HEMATURIA (PR98)", "hematuriaPr98", "SET_OF_CODES", "PRO2", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("659", "LOWER BACK PAIN (PR98)", "lowerBackPainPr98", "SET_OF_CODES", "PRO2", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("660", "TROUBLE URINATING (PR98)", "troubleUrinatingPr98", "SET_OF_CODES", "PRO2", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("661", "CLIN DX W/ BONE LESION (PR98)", "clinDxWBoneLesionPr98", "SET_OF_CODES", "PRO2", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("662", "CLIN DX BY RECTAL EXAM (PR98)", "clinDxByRectalExamPr98", "SET_OF_CODES", "PRO2", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("663", "CYTOLOGY (PR98)", "cytologyPr98", "SET_OF_CODES", "PRO2", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("664", "DIGITAL TRANSRECTAL BIO (PR98)", "digitalTransrectalBioPr98", "SET_OF_CODES", "PRO2", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("665", "INCIDENTAL FIND IN TURP (PR98)", "incidentalFindInTurpPr98", "SET_OF_CODES", "PRO2", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("666", "NEEDLE BIOPSY, NOS (PR98)", "needleBiopsyNosPr98", "SET_OF_CODES", "PRO2", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("667", "PERINEAL BIOPSY (PR98)", "perinealBiopsyPr98", "SET_OF_CODES", "PRO2", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("668", "PSA METHOD OF DIAGNOSIS (PR98)", "psaMethodOfDiagnosisPr98", "SET_OF_CODES", "PRO2", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("669", "TRANSRECTAL BIOPSY (PR98)", "transrectalBiopsyPr98", "SET_OF_CODES", "PRO2", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("670", "TRANSURETHRAL RESECTION (PR98)", "transurethralResectionPr98", "SET_OF_CODES", "PRO2", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("671", "BONE MARROW ASPIRATION (PR98)", "boneMarrowAspirationPr98", "SET_OF_CODES", "PRO2", "15", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("672", "BONE SCAN (PR98)", "boneScanPr98", "SET_OF_CODES", "PRO2", "16", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("673", "BONE X-RAY (PR98)", "boneXRayPr98", "SET_OF_CODES", "PRO2", "17", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("674", "CHEST X-RAY (PR98)", "chestXRayPr98", "SET_OF_CODES", "PRO2", "18", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("675", "CT SCAN OF ABDOMEN (PR98)", "ctScanOfAbdomenPr98", "SET_OF_CODES", "PRO2", "19", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("676", "CT SCAN OF PELVIS (PR98)", "ctScanOfPelvisPr98", "SET_OF_CODES", "PRO2", "20", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
  }

  private static void addFields_165_5_10(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("677", "INTRAVENOUS PYELOGRAM (PR98)", "intravenousPyelogramPr98", "SET_OF_CODES", "PRO2", "21", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("678", "MRI (PR98)", "mriPr98", "SET_OF_CODES", "PRO2", "22", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("679", "PELVIC LYMPH ND DISSECT (PR98)", "pelvicLymphNdDissectPr98", "SET_OF_CODES", "PRO2", "23", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("680", "POLYMERASE CHAIN REACT (PR98)", "polymeraseChainReactPr98", "SET_OF_CODES", "PRO2", "24", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("681", "PROSTATIC ACID PHOSPH (PR98)", "prostaticAcidPhosphPr98", "SET_OF_CODES", "PRO2", "25", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("682", "PSA DIAGNOSTIC EVAL (PR98)", "psaDiagnosticEvalPr98", "SET_OF_CODES", "PRO2", "26", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("683", "ULTRASOUND OF ABDOMEN (PR98)", "ultrasoundOfAbdomenPr98", "SET_OF_CODES", "PRO2", "27", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("684", "PSA", "psa", "STRING", "PRO2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("685", "WATCHFUL WAITING (PR98)", "watchfulWaitingPr98", "SET_OF_CODES", "PRO2", "29", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("686", "LENGTH OF STAY (PR98)", "lengthOfStayPr98", "NUMBER", "PRO2", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("687", "LAPAROSCOPIC (PR98)", "laparoscopicPr98", "SET_OF_CODES", "PRO2", "31", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("688", "OPEN (PR98)", "openPr98", "SET_OF_CODES", "PRO2", "32", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("689", "PERMANENT RECTAL INJURY (PR98)", "permanentRectalInjuryPr98", "SET_OF_CODES", "PRO2", "33", "", List.of("0:No", "1:Yes", "8:NA, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("690", "THROMBOEMBOLISM (PR98)", "thromboembolismPr98", "SET_OF_CODES", "PRO2", "34", "", List.of("0:No", "1:Yes", "8:NA, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("691", "URETHRAL STRICTURE (PR98)", "urethralStricturePr98", "SET_OF_CODES", "PRO2", "35", "", List.of("0:No", "1:Yes", "8:NA, no surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("692", "RADIATION FACILITY", "radiationFacility2", "SET_OF_CODES", "PRO2", "36", "", List.of("1:Reporting hospital", "2:Other hospital", "3:Freestanding facility", "4:NOS", "8:NA, radiation not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("693", "ROUTE OF INTERSTITIAL RAD", "routeOfInterstitialRad", "SET_OF_CODES", "PRO2", "37", "", List.of("1:Perineal", "2:Open", "8:NA, not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("694", "TYPE OF RADIATION ADMIN", "typeOfRadiationAdmin", "SET_OF_CODES", "PRO2", "38", "", List.of("1:Conformal therapy", "2:Standard", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("695", "GASTROINTESTINAL COMPLICATIONS", "gastrointestinalComplications", "SET_OF_CODES", "PRO2", "39", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("696", "GASTROURINARY COMPLICATIONS", "gastrourinaryComplications", "SET_OF_CODES", "PRO2", "40", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("697", "ANORECTAL COMPLICATIONS", "anorectalComplications", "SET_OF_CODES", "PRO2", "41", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("698", "CHRONIC COMPLICATIONS", "chronicComplications", "SET_OF_CODES", "PRO2", "42", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("699", "URETHRAL/BLADDER COMPLICATIONS", "urethralBladderComplications", "SET_OF_CODES", "PRO2", "48", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("699.1", "DATE OF ORCHIECTOMY", "dateOfOrchiectomy", "DATE_FM", "PRO2", "49", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "HISTORY OF COLORECTAL CA (FAM)", "historyOfColorectalCaFam", "SET_OF_CODES", "COL1", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("701", "HISTORY OF COLORECTAL CA (PT)", "historyOfColorectalCaPt", "SET_OF_CODES", "COL1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("702", "MULTIPLE COLORECTAL PRIMARIES", "multipleColorectalPrimaries", "SET_OF_CODES", "COL1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("703", "HISTORY OF BREAST CA (PT)", "historyOfBreastCaPt", "SET_OF_CODES", "COL1", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("704", "HISTORY OF LUNG CA (PT)", "historyOfLungCaPt", "SET_OF_CODES", "COL1", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("705", "HISTORY OF OVARIAN CA (PT)", "historyOfOvarianCaPt", "SET_OF_CODES", "COL1", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("706", "HISTORY OF OVARIAN CARCINOMA", "historyOfOvarianCarcinoma", "SET_OF_CODES", "COL1", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("707", "HISTORY OF STOMACH CA (PT)", "historyOfStomachCaPt", "SET_OF_CODES", "COL1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("708", "HISTORY OF THYROID CA (PT)", "historyOfThyroidCaPt", "SET_OF_CODES", "COL1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("709", "HISTORY OF UTERUS CA (PT)", "historyOfUterusCaPt", "SET_OF_CODES", "COL1", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("710", "PREVIOUS TAH/BSO", "previousTahBso", "SET_OF_CODES", "COL1", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("711", "FAMILIAL ADENOMATOUS POLYPS", "familialAdenomatousPolyps", "SET_OF_CODES", "COL1", "12", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("712", "HNPCC", "hnpcc", "SET_OF_CODES", "COL1", "13", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("713", "INFLAMMATORY BOWEL DISEASE", "inflammatoryBowelDisease", "SET_OF_CODES", "COL1", "14", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("714", "PRIOR POLYPS", "priorPolyps", "SET_OF_CODES", "COL1", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("715", "POLYPS", "polyps", "NUMBER", "COL1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("716", "DURATION OF ANEMIA", "durationOfAnemia", "NUMBER", "COL1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("717", "DURATION OF BOWEL OBSTRUCTION", "durationOfBowelObstruction", "NUMBER", "COL1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("718", "DURATION OF BOWEL HABIT CHANGE", "durationOfBowelHabitChange", "NUMBER", "COL1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("719", "DURATION OF EMERGENCY PRES-OBS", "durationOfEmergencyPresObs", "NUMBER", "COL1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "DURATION OF JAUNDICE", "durationOfJaundice", "NUMBER", "COL1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "DURATION OF MALAISE", "durationOfMalaise", "NUMBER", "COL1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("722", "DURATION OF BLOOD IN STOOL", "durationOfBloodInStool", "NUMBER", "COL1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("723", "DURATION OF PAIN (ABDOMINAL)", "durationOfPainAbdominal", "NUMBER", "COL1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("724", "DURATION OF PAIN (PELVIC)", "durationOfPainPelvic", "NUMBER", "COL1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("725", "DURATION OF RECTAL BLEEDING", "durationOfRectalBleeding", "NUMBER", "COL1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("726", "DURATION OF OTHER", "durationOfOther", "NUMBER", "COL1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("727", "ENDOSCOPIC METHOD", "endoscopicMethod", "SET_OF_CODES", "COL1", "28", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("728", "RADIOGRAPHIC METHOD", "radiographicMethod", "SET_OF_CODES", "COL1", "29", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("729", "SCREENING DIGITAL RECTAL EXAM", "screeningDigitalRectalExam", "SET_OF_CODES", "COL1", "30", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("730", "SCREENING PHYSICAL EXAM METHOD", "screeningPhysicalExamMethod", "SET_OF_CODES", "COL1", "31", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("731", "OTHER INITIAL METHOD", "otherInitialMethod", "SET_OF_CODES", "COL1", "32", "", List.of("0:Not done", "1:Done", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("732", "REASON LEADING TO EVENTUAL DX", "reasonLeadingToEventualDx", "SET_OF_CODES", "COL1", "33", "", List.of("0:General screening (endoscopy, hemocult)", "1:Symptoms", "2:Familial history", "3:Genetic test", "4:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("733", "BARIUM ENEMA, DOUBLE CONTRAST", "bariumEnemaDoubleContrast", "SET_OF_CODES", "COL1", "34", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("734", "BARIUM ENEMA, SINGLE CONTRAST", "bariumEnemaSingleContrast", "SET_OF_CODES", "COL1", "35", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("735", "BARIUM ENEMA, NOS", "bariumEnemaNos", "SET_OF_CODES", "COL1", "36", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("736", "BIOPSY OF PRIMARY SITE", "biopsyOfPrimarySite", "SET_OF_CODES", "COL1", "37", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("737", "BIOPSY OF METASTATIC SITE", "biopsyOfMetastaticSite", "SET_OF_CODES", "COL1", "38", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("738", "CT SCAN OF LIVER", "ctScanOfLiver", "SET_OF_CODES", "COL1", "39", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("739", "CT SCAN OF PRIMARY SITE (COL)", "ctScanOfPrimarySiteCol", "SET_OF_CODES", "COL1", "40", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("740", "CARCINOEMBRYONIC ANTIGEN (CEA)", "carcinoembryonicAntigenCea", "SET_OF_CODES", "COL1", "41", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("741", "CHEST ROENTGENOGRAM", "chestRoentgenogram", "SET_OF_CODES", "COL1", "42", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("742", "COLONOSCOPY", "colonoscopy2", "SET_OF_CODES", "COL1", "43", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("743", "DIGITAL RECTAL EXAM", "digitalRectalExam", "SET_OF_CODES", "COL1", "44", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("744", "FLEXIBLE SIGMOIDOSCOPY", "flexibleSigmoidoscopy", "SET_OF_CODES", "COL1", "45", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("745", "INTRAVENOUS PYELOGRAM (COL)", "intravenousPyelogramCol", "SET_OF_CODES", "COL1", "46", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("746", "SERUM-LIVER FUNCTION TEST", "serumLiverFunctionTest", "SET_OF_CODES", "COL1", "47", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("747", "MRI (COL)", "mriCol", "SET_OF_CODES", "COL1", "48", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("748", "PROCTOSCOPY (RIGID)", "proctoscopyRigid", "SET_OF_CODES", "COL1", "49", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("749", "STOOL GUAIAC (OCCULT BLOOD)", "stoolGuaiacOccultBlood", "SET_OF_CODES", "COL1", "50", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("750", "ULTRASOUND, LIVER, ABDOMEN", "ultrasoundLiverAbdomen", "SET_OF_CODES", "COL1", "51", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("751", "ULTRASOUND, ENDORECTAL", "ultrasoundEndorectal", "SET_OF_CODES", "COL1", "52", "", List.of("0:Test not done", "1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Procedure attempted and incomplete", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("752", "TUMOR LEVEL-ENDOSCOPIC EXAM", "tumorLevelEndoscopicExam", "NUMBER", "COL2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("753", "LEVEL OF RECTAL TUMOR", "levelOfRectalTumor", "SET_OF_CODES", "COL2", "2", "", List.of("0:Not measured", "1:Low (0-5 cm)", "2:Medium (6-10 cm)", "3:High (11-15 cm)", "7:Measured but results unknown", "8:NA, not a rectal tumor", "9:Unknown if measured"), false));
    list.add(new FileManDD.FieldSpec("754", "PROXIMAL MARGIN OF RESECTION", "proximalMarginOfResection", "SET_OF_CODES", "COL2", "3", "", List.of("0:Negative", "1:Microscopically positive", "2:Grossly positive", "8:NA", "9:Unknown, not described"), false));
    list.add(new FileManDD.FieldSpec("755", "DISTAL MARGIN OF RESECTION", "distalMarginOfResection", "SET_OF_CODES", "COL2", "4", "", List.of("0:Negative", "1:Microscopically positive", "2:Grossly positive", "8:NA", "9:Unknown, not described"), false));
  }

  private static void addFields_165_5_11(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("756", "RADIAL MARGIN OF RESECTION", "radialMarginOfResection", "SET_OF_CODES", "COL2", "5", "", List.of("0:Negative", "1:Microscopically positive", "2:Grossly positive", "8:NA", "9:Unknown, not described"), false));
    list.add(new FileManDD.FieldSpec("757", "DIST TO CLOSEST MUCOSAL MARGIN", "distToClosestMucosalMargin", "NUMBER", "COL2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("758", "DIST TO CLOSEST RADIAL MARGIN", "distToClosestRadialMargin", "NUMBER", "COL2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("759", "BLOOD VESSEL OR LYMPHATIC INV", "bloodVesselOrLymphaticInv", "SET_OF_CODES", "COL2", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("760", "EXTRAMURAL VENOUS INVASION", "extramuralVenousInvasion", "SET_OF_CODES", "COL2", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("761", "PROMINENT LYMPHOID INFILTRATE", "prominentLymphoidInfiltrate", "SET_OF_CODES", "COL2", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("762", "PHYS PROVIDING DEF TREATMENT", "physProvidingDefTreatment", "SET_OF_CODES", "COL2", "11", "", List.of("1:Colorectal board certified surgeon", "2:Gastroenterologist", "3:General surgeon", "4:Radiation therapist", "5:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("763", "ADDITIONAL SURGICAL PROCEDURES", "additionalSurgicalProcedures", "NUMBER", "COL2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("764", "LAPAROSCOPY USED DURING CDS", "laparoscopyUsedDuringCds", "SET_OF_CODES", "COL2", "13", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("765", "METHOD OF ANASTOMOSIS", "methodOfAnastomosis", "SET_OF_CODES", "COL2", "14", "", List.of("0:Not done", "1:Staple", "2:Created by hand", "8:Method not recorded", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("766", "CM FROM ANASTOMOSIS TO DENTATE", "cmFromAnastomosisToDentate", "NUMBER", "COL2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("767", "COLOSTOMY", "colostomy", "SET_OF_CODES", "COL2", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("768", "OOPHORECTOMY", "oophorectomy", "SET_OF_CODES", "COL2", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("769", "PATHOLOGICAL STATUS", "pathologicalStatus", "SET_OF_CODES", "COL2", "18", "", List.of("0:Not involved", "1:Involved", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("770", "ABDOMINAL INFECTION", "abdominalInfection", "SET_OF_CODES", "COL2", "19", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("771", "ABSCESS", "abscess", "SET_OF_CODES", "COL2", "20", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("772", "ADMISSION FOR NEUTROPENIA", "admissionForNeutropenia", "SET_OF_CODES", "COL2", "21", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("773", "ANASTOMOTIC DEHISCENCE", "anastomoticDehiscence", "SET_OF_CODES", "COL2", "22", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("774", "DEHYDRATION", "dehydration", "SET_OF_CODES", "COL2", "23", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("775", "DIARRHEA", "diarrhea", "SET_OF_CODES", "COL2", "24", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("776", "EARLY BOWEL OBSTRUCTION", "earlyBowelObstruction", "SET_OF_CODES", "COL2", "25", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("777", "PERINEAL INFECTION", "perinealInfection", "SET_OF_CODES", "COL2", "26", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("778", "PNEUMONIA (COL)", "pneumoniaCol", "SET_OF_CODES", "COL2", "27", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("779", "PROCTITIS", "proctitis", "SET_OF_CODES", "COL2", "28", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("780", "PULMONARY EMBOLISM (COL)", "pulmonaryEmbolismCol", "SET_OF_CODES", "COL2", "29", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("781", "RADIATION ENTERITIS", "radiationEnteritis", "SET_OF_CODES", "COL2", "30", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("782", "STOMA COMPLICATION", "stomaComplication", "SET_OF_CODES", "COL2", "31", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("783", "URINARY TRACT INFECTION", "urinaryTractInfection", "SET_OF_CODES", "COL2", "32", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("784", "ENDOCAVITARY RADIATION (ECRT)", "endocavitaryRadiationEcrt", "SET_OF_CODES", "COL2", "33", "", List.of("0:None", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("785", "INTRA-OPERATIVE RAD THERAPY", "intraOperativeRadTherapy", "SET_OF_CODES", "COL2", "34", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("786", "PRIMARY TUMOR RAD DOSE (cGy)", "primaryTumorRadDoseCgy", "NUMBER", "COL2", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("787", "NUMBER OF RADIATION TREATMENTS", "numberOfRadiationTreatments", "NUMBER", "COL2", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("788", "ADJUVANT CHEMOTHERAPY (COL)", "adjuvantChemotherapyCol", "SET_OF_CODES", "COL2", "37", "", List.of("0:No concomitant treatment", "1:Radiation and concomitant bolus chemo", "2:Radiation and concomitant infusion chemo", "9:Unknown if therapy concomitant"), false));
    list.add(new FileManDD.FieldSpec("789", "5 FU (FLUOROURACIL)", "f789_5FuFluorouracil", "SET_OF_CODES", "COL2", "38", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("790", "LEUCOVORIN", "leucovorin", "SET_OF_CODES", "COL2", "39", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("791", "LEVAMISOLE", "levamisole", "SET_OF_CODES", "COL2", "40", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("792", "CPT 11", "cpt11", "SET_OF_CODES", "COL2", "41", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("793", "OTHER ADJUVANT THERAPY", "otherAdjuvantTherapy", "SET_OF_CODES", "COL2", "42", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("794", "DURATION OF ADJUVANT THERAPY", "durationOfAdjuvantTherapy", "SET_OF_CODES", "COL2", "43", "", List.of("0:No adjuvant therapy", "1:1 to 6 months", "2:7 to 12 months", "8:Therapy given but duration unknown", "9:Unknown if therapy given"), false));
    list.add(new FileManDD.FieldSpec("795", "COMPLETED DURATION OF THERAPY", "completedDurationOfTherapy", "SET_OF_CODES", "COL2", "44", "", List.of("0:No (0-1 cycle)", "1:Yes (2 or more cycles)", "7:No therapy planned, not applicable", "8:Unknown if therapy completed", "9:Unknown if therapy given"), false));
    list.add(new FileManDD.FieldSpec("796", "NUTRITIONAL CONSULTATION", "nutritionalConsultation", "SET_OF_CODES", "COL2", "45", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("797", "OCCUPATIONAL THERAPY", "occupationalTherapy", "SET_OF_CODES", "COL2", "46", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("798", "OSTOMY CONSULTATION", "ostomyConsultation", "SET_OF_CODES", "COL2", "47", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("799", "PSYCHOSOCIAL", "psychosocial", "SET_OF_CODES", "COL2", "48", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("800", "HISTORY OF LEUKEMIA (FAM)", "historyOfLeukemiaFam", "SET_OF_CODES", "NHL1", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("801", "HISTORY OF NON-HODGKIN'S LYMPH", "historyOfNonHodgkinSLymph", "SET_OF_CODES", "NHL1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("802", "HISTORY OF HODGKIN'S LYMPHOMA", "historyOfHodgkinSLymphoma", "SET_OF_CODES", "NHL1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("803", "1ST PRIMARY SITE", "f803_1stPrimarySite", "POINTER", "NHL1", "4", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("804", "1ST PRIMARY HISTOLOGY", "f804_1stPrimaryHistology", "POINTER", "NHL1", "5", "164.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("805", "2ND PRIMARY SITE", "f805_2ndPrimarySite", "POINTER", "NHL1", "6", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("806", "2ND PRIMARY HISTOLOGY", "f806_2ndPrimaryHistology", "POINTER", "NHL1", "7", "164.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("807", "ORGAN TRANSPLANT", "organTransplant", "SET_OF_CODES", "NHL1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("808", "HIV POSITIVE", "hivPositive", "SET_OF_CODES", "NHL1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("809", "CROHN'S DISEASE", "crohnSDisease", "SET_OF_CODES", "NHL1", "10", "", List.of("0:No", "1:Yes", "9:Unknown/not documented"), false));
    list.add(new FileManDD.FieldSpec("810", "HASHIMOTO'S THYROIDITIS", "hashimotoSThyroiditis", "SET_OF_CODES", "NHL1", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("811", "SYSTEMIC LUPUS ERYTHEMATOSUS", "systemicLupusErythematosus", "SET_OF_CODES", "NHL1", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("812", "RHEUMATOID ARTHRITIS", "rheumatoidArthritis", "SET_OF_CODES", "NHL1", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("813", "PNEUMOCYSTIS CARINII", "pneumocystisCarinii", "SET_OF_CODES", "NHL1", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("814", "CMV INFECTION", "cmvInfection", "SET_OF_CODES", "NHL1", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("815", "TUBERCULOSIS", "tuberculosis", "SET_OF_CODES", "NHL1", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("816", "MYCOBACTERIUM AVIUM", "mycobacteriumAvium", "SET_OF_CODES", "NHL1", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("817", "OTHER PARASITIC INFECTIONS", "otherParasiticInfections", "SET_OF_CODES", "NHL1", "18", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("818", "OTHER CONGENITAL DISEASES", "otherCongenitalDiseases", "SET_OF_CODES", "NHL1", "19", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("819", "OPPORTUNISTIC DISEASE", "opportunisticDisease", "SET_OF_CODES", "NHL1", "20", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("820", "PREVIOUS CHEMOTHERAPY", "previousChemotherapy", "SET_OF_CODES", "NHL1", "21", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("821", "PREVIOUS RADIATION THERAPY", "previousRadiationTherapy", "SET_OF_CODES", "NHL1", "22", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("822", "AIDS RISK CATEGORY", "aidsRiskCategory", "NUMBER", "NHL1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("823", "CT SCAN OF BRAIN", "ctScanOfBrain", "SET_OF_CODES", "NHL1", "24", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("824", "CT SCAN OF ABDOMEN/PELVIS", "ctScanOfAbdomenPelvis", "SET_OF_CODES", "NHL1", "25", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("825", "MRI OF BRAIN", "mriOfBrain", "SET_OF_CODES", "NHL1", "26", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("826", "MRI OF CHEST", "mriOfChest", "SET_OF_CODES", "NHL1", "27", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("827", "MRI OF ABDOMEN/PELVIS", "mriOfAbdomenPelvis", "SET_OF_CODES", "NHL1", "28", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("828", "GALLIUM SCAN", "galliumScan", "SET_OF_CODES", "NHL1", "29", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("829", "PET SCAN", "petScan2", "SET_OF_CODES", "NHL1", "30", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("830", "LUMBAR PUNCTURE", "lumbarPuncture", "SET_OF_CODES", "NHL1", "31", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("831", "HEMOGLOBIN/HEMATOCRIT", "hemoglobinHematocrit", "SET_OF_CODES", "NHL1", "32", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("832", "WHITE COUNT", "whiteCount", "SET_OF_CODES", "NHL1", "33", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("833", "PLATELET COUNT", "plateletCount", "SET_OF_CODES", "NHL1", "34", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("834", "LACTIC DEHYDROGENASE (LDH)", "lacticDehydrogenaseLdh", "SET_OF_CODES", "NHL1", "35", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("835", "LIVER FUNCTION STUDIES (NHL)", "liverFunctionStudiesNhl", "SET_OF_CODES", "NHL1", "36", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
  }

  private static void addFields_165_5_12(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("836", "TOTAL PROTEIN/ALBUMIN", "totalProteinAlbumin", "SET_OF_CODES", "NHL1", "37", "", List.of("0:Test not done", "1:Normal", "2:Higher than normal", "3:Lower than normal", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("837", "GENE REARRANGEMENTS", "geneRearrangements", "SET_OF_CODES", "NHL1", "38", "", List.of("0:Not done", "1:Done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("838", "REVIEW OF PATHOLOGY/OTHER INST", "reviewOfPathologyOtherInst", "SET_OF_CODES", "NHL1", "39", "", List.of("0:No", "1:Yes", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("839", "LYMPH NODE BIOPSY", "lymphNodeBiopsy", "SET_OF_CODES", "NHL1", "40", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("840", "BONE MARROW BIOPSY", "boneMarrowBiopsy", "SET_OF_CODES", "NHL1", "41", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("841", "CSF CYTOLOGY", "csfCytology", "SET_OF_CODES", "NHL1", "42", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("842", "OTHER SITE BIOPSY", "otherSiteBiopsy", "SET_OF_CODES", "NHL1", "43", "", List.of("0:Test not done", "1:Positive for cancer", "2:Negative for cancer", "3:Equivocal, suggestive of cancer", "7:Test attempted but not completed", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("843", "SYSTEMIC SYMPTOMS", "systemicSymptoms", "SET_OF_CODES", "NHL1", "44", "", List.of("1:A (no symptoms)", "2:B (defined systemic symptoms)", "9:Unknown whether A or B"), false));
    list.add(new FileManDD.FieldSpec("844", "CD4 COUNT", "cd4Count", "SET_OF_CODES", "NHL1", "45", "", List.of("0:Test not done", "1:< 1,000 copies/ml", "2:1,000 to 9,999 copies/ml", "3:> or = to 10,000 copies/ml", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("845", "HIV VIRAL LOADS", "hivViralLoads", "SET_OF_CODES", "NHL1", "46", "", List.of("0:Test not done", "1:< 10,000 copies/ml", "2:> or = to 10,000 copies/ml", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("846", "SPECIFIC HISTOLOGIC INFO", "specificHistologicInfo", "SET_OF_CODES", "NHL2", "1", "", List.of("1:Mantle cell lymphoma", "2:MALT lymphoma", "3:Peripheral T-cell lymphoma", "4:Anaplastic, large cell (Ki-1) lymphoma", "8:NA, no additional histologies noted", "9:Unknown if any histologies noted"), false));
    list.add(new FileManDD.FieldSpec("847", "CELL TYPE OF LYMPHOMA", "cellTypeOfLymphoma", "SET_OF_CODES", "NHL2", "2", "", List.of("1:T cell", "2:B cell", "3:Null cell", "4:N X cell (natural killer cell)", "9:Cell type unknown"), false));
    list.add(new FileManDD.FieldSpec("848", "PATIENT STATUS AT DIAGNOSIS", "patientStatusAtDiagnosis", "SET_OF_CODES", "NHL2", "3", "", List.of("0:Bedridden < or = to 50%", "1:Bedridden > 50%", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("849", "TYPE OF STAGING SYSTEM (PED)", "typeOfStagingSystemPed", "POINTER", "NHL2", "4", "164.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("850", "PEDIATRIC STAGE", "pediatricStage", "STRING", "NHL2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("851", "STAGED BY (PEDIATRIC STAGE)", "stagedByPediatricStage", "SET_OF_CODES", "NHL2", "6", "", List.of("0:Not staged", "1:Managing physician", "2:Pathologist", "3:Other physician", "4:Any combination of 1,2 or 3", "5:Registrar", "6:Any combination of 5 w/ 1,2 or 3", "7:Other", "8:Staged, individual not specified", "9:Unknown if staged"), false));
    list.add(new FileManDD.FieldSpec("852", "EXTRANODAL SITE 1", "extranodalSite1", "STRING", "NHL2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("853", "EXTRANODAL SITE 2", "extranodalSite2", "STRING", "NHL2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("854", "EXTRANODAL SITE 3", "extranodalSite3", "STRING", "NHL2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("855", "EXTRANODAL SITE W/C-D SURGERY", "extranodalSiteWCDSurgery", "STRING", "NHL2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("856", "EXTRANODAL SITE SURGICAL PROC", "extranodalSiteSurgicalProc", "NUMBER", "NHL2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("857", "LYMPH NODES ABOVE DIAPHRAGM", "lymphNodesAboveDiaphragm", "SET_OF_CODES", "NHL2", "12", "", List.of("1:Irradiated", "2:Not irradiated", "8:NA, unknown if radiation therapy given", "9:Radiation given, unknown if irradiated"), false));
    list.add(new FileManDD.FieldSpec("858", "LYMPH NODES BELOW DIAPHRAGM", "lymphNodesBelowDiaphragm", "SET_OF_CODES", "NHL2", "13", "", List.of("1:Irradiated", "2:Not irradiated", "8:NA, unknown if radiation therapy given", "9:Radiation therapy administered, unknown if this field irradiated"), false));
    list.add(new FileManDD.FieldSpec("859", "BRAIN", "brain", "SET_OF_CODES", "NHL2", "14", "", List.of("1:Irradiated", "2:Not irradiated", "8:NA, unknown if radiation therapy given", "9:Radiation therapy administered, unknown if this field irradiated"), false));
    list.add(new FileManDD.FieldSpec("860", "OTHER EXTRANODAL SITE(S)", "otherExtranodalSiteS", "SET_OF_CODES", "NHL2", "15", "", List.of("1:Irradiated", "2:Not irradiated", "8:NA, unknown if radiation therapy given", "9:Radiation therapy administered, unknown if this field irradiated"), false));
    list.add(new FileManDD.FieldSpec("861", "TOTAL BODY", "totalBody", "SET_OF_CODES", "NHL2", "16", "", List.of("1:Irradiated", "2:Not irradiated", "8:NA, unknown if radiation therapy given", "9:Radiation therapy administered, unknown if this field irradiated"), false));
    list.add(new FileManDD.FieldSpec("862", "RADIATION/CHEMO SEQUENCE", "radiationChemoSequence", "NUMBER", "NHL2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("863", "PROTOCOL", "protocol", "SET_OF_CODES", "NHL2", "18", "", List.of("0:Not on protocol", "1:Cancer cooperative group trial", "2:Other investigative, IRB-approved protocol", "9:Unknown if on protocol"), false));
    list.add(new FileManDD.FieldSpec("864", "SYSTEMIC CHEMOTHERAPY", "systemicChemotherapy", "SET_OF_CODES", "NHL2", "19", "", List.of("0:None", "1:Systemic chemotherapy, NOS", "2:Systemic chemotherapy, single agent", "3:Systemic chemotherapy, multiple agents", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("865", "SYSTEMIC CHEMOTHERAPY DATE", "systemicChemotherapyDate", "DATE_FM", "NHL2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("866", "SYSTEMIC CHEMOTHERAPY CYCLES", "systemicChemotherapyCycles", "NUMBER", "NHL2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("867", "CHLORAMBUCIL", "chlorambucil", "SET_OF_CODES", "NHL2", "22", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("868", "CYCLOPHOSPHAMIDE (NHL)", "cyclophosphamideNhl", "SET_OF_CODES", "NHL2", "23", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("869", "DOXORUBICIN (NHL)", "doxorubicinNhl", "SET_OF_CODES", "NHL2", "24", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("870", "FLUDARABINE", "fludarabine", "SET_OF_CODES", "NHL2", "25", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("871", "CHOP", "chop", "SET_OF_CODES", "NHL2", "26", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("872", "CVP", "cvp", "SET_OF_CODES", "NHL2", "27", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("873", "COMLA", "comla", "SET_OF_CODES", "NHL2", "28", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("874", "MACOP-B", "macopB", "SET_OF_CODES", "NHL2", "29", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("875", "M-BACOD", "mBacod", "SET_OF_CODES", "NHL2", "30", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("876", "PRO-MACE-Cyta BOM", "proMaceCytaBom", "SET_OF_CODES", "NHL2", "31", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("877", "OTHER SYSTEMIC CHEMO AGENTS", "otherSystemicChemoAgents", "SET_OF_CODES", "NHL2", "32", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("878", "HIGH DOSE SYSTEMIC CHEMO", "highDoseSystemicChemo", "SET_OF_CODES", "NHL2", "33", "", List.of("0:No", "1:Yes", "9:Unknown if given"), false));
    list.add(new FileManDD.FieldSpec("879", "INTRATHECAL CHEMOTHERAPY", "intrathecalChemotherapy", "SET_OF_CODES", "NHL2", "34", "", List.of("0:None", "1:Administered", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("880", "PURPOSE OF INTRATHECAL CHEMO", "purposeOfIntrathecalChemo", "SET_OF_CODES", "NHL2", "35", "", List.of("1:Treatment", "2:Prophylaxis", "7:NA, not administered", "8:Administered, purpose unknown", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("881", "INTERFERON (NHL)", "interferonNhl", "SET_OF_CODES", "NHL2", "36", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("882", "INTERLEUKIN-2 (IL-2) (NHL)", "interleukin2Il2Nhl", "SET_OF_CODES", "NHL2", "37", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("883", "MONOCLONAL ANTIBODIES", "monoclonalAntibodies", "SET_OF_CODES", "NHL2", "38", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("884", "VACCINE THERAPY", "vaccineTherapy", "SET_OF_CODES", "NHL2", "39", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("900", "DAUGHTER (BR98)", "daughterBr98", "SET_OF_CODES", "BRE1", "1", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("901", "MATERNAL AUNT (BR98)", "maternalAuntBr98", "SET_OF_CODES", "BRE1", "2", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("902", "MATERNAL GRANDMOTHER (BR98)", "maternalGrandmotherBr98", "SET_OF_CODES", "BRE1", "3", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("903", "MOTHER (BR98)", "motherBr98", "SET_OF_CODES", "BRE1", "4", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("904", "ONE SISTER (BR98)", "oneSisterBr98", "SET_OF_CODES", "BRE1", "5", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("905", "MORE THAN ONE SISTER (BR98)", "moreThanOneSisterBr98", "SET_OF_CODES", "BRE1", "6", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("906", "FATHER (BR98)", "fatherBr98", "SET_OF_CODES", "BRE1", "7", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("907", "BROTHER (BR98)", "brotherBr98", "SET_OF_CODES", "BRE1", "8", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("908", "FAM HISTORY BREAST CA (BR98)", "famHistoryBreastCaBr98", "SET_OF_CODES", "BRE1", "9", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("909", "HISTORY OF BREAST CA (BR98)", "historyOfBreastCaBr98", "SET_OF_CODES", "BRE1", "10", "", List.of("0:None", "1:Invasive", "2:Ductal carcinoma in situ", "3:Lobular carcinoma in situ", "4:Other histology", "8:History of breast ca, type unknown", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("910", "SYNCHRONOUS BREAST CA (BR98)", "synchronousBreastCaBr98", "SET_OF_CODES", "BRE1", "11", "", List.of("0:No", "1:Ipsilateral", "2:Contralateral", "3:Both", "8:Yes, but laterality unknown", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("911", "COLON (BR98)", "colonBr98", "SET_OF_CODES", "BRE1", "12", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("912", "OVARY (BR98)", "ovaryBr98", "SET_OF_CODES", "BRE1", "13", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("913", "UTERUS (BR98)", "uterusBr98", "SET_OF_CODES", "BRE1", "14", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("914", "PROSTATE (BR98)", "prostateBr98", "SET_OF_CODES", "BRE1", "15", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("915", "OTHER (BR98)", "otherBr98", "SET_OF_CODES", "BRE1", "16", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("916", "HORMONE REPLACEMENT TPY (BR98)", "hormoneReplacementTpyBr98", "SET_OF_CODES", "BRE1", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("917", "HORMONE REPLACEMENT YRS (BR98)", "hormoneReplacementYrsBr98", "SET_OF_CODES", "BRE1", "18", "", List.of("1:Less than 5 years", "2:5 to 9 years", "3:10 years or more", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("918", "UNKNOWN MAMMOGRAM (BR98)", "unknownMammogramBr98", "SET_OF_CODES", "BRE1", "19", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("919", "UNKNOWN MAMMOGRAM DT (BR98)", "unknownMammogramDtBr98", "DATE_FM", "BRE1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("920", "SCREENING MAMMOGRAM (BR98)", "screeningMammogramBr98", "SET_OF_CODES", "BRE1", "21", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("921", "SCREENING MAMMOGRAM DT (BR98)", "screeningMammogramDtBr98", "DATE_FM", "BRE1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("922", "DIAGNOSTIC MAMMOGRAM (BR98)", "diagnosticMammogramBr98", "SET_OF_CODES", "BRE1", "23", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("923", "DIAGNOSTIC MAMMOGRAM DT (BR98)", "diagnosticMammogramDtBr98", "DATE_FM", "BRE1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("924", "MAGNIFICATION MAMMOGRAM (BR98)", "magnificationMammogramBr98", "SET_OF_CODES", "BRE1", "25", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("925", "MAGNIFICATION MAMM DT (BR98)", "magnificationMammDtBr98", "DATE_FM", "BRE1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("926", "MAMMOGRAM (BR98)", "mammogramBr98", "SET_OF_CODES", "BRE1", "27", "", List.of("0:Test not done", "1:Results positive for cancer", "2:Results negative for cancer", "8:Test done, results equivocal/unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("927", "ULTRASOUND (BR98)", "ultrasoundBr98", "SET_OF_CODES", "BRE1", "28", "", List.of("0:Test not done", "1:Results positive for cancer", "2:Results negative for cancer", "8:Test done, results equivocal/unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("928", "MOST DEFINITIVE MAMM (BR98)", "mostDefinitiveMammBr98", "SET_OF_CODES", "BRE1", "29", "", List.of("0:Negative/no abnormality", "1:Localized calcifications", "2:Diffuse calcifications", "3:Mass, no calcifications", "4:Mass plus one quad calcification", "5:Mass plus multiple quad calcifications", "6:NOS", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("929", "DATE OF PATHOLOGIC DX (BR98)", "dateOfPathologicDxBr98", "DATE_FM", "BRE1", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("930", "DCSI ALSO PRESENT (BR98)", "dcsiAlsoPresentBr98", "STRING", "BRE1", "31", "", List.of(), false));
  }

  private static void addFields_165_5_13(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("931", "ARCHITECTURE PATTERN (BR98)", "architecturePatternBr98", "SET_OF_CODES", "BRE1", "32", "", List.of("1:Cribriform", "2:Micro papillary", "3:Comedo", "4:Solid", "5:Other", "6:NOS", "7:Mixed (any combination)", "8:NA, not DCIS", "9:Pattern unknown"), false));
    list.add(new FileManDD.FieldSpec("932", "NUCLEAR GRADE (BR98)", "nuclearGradeBr98", "SET_OF_CODES", "BRE1", "33", "", List.of("1:Low", "2:Intermediate", "3:High", "4:NOS", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("933", "SKIN INVOLVEMENT (BR98)", "skinInvolvementBr98", "SET_OF_CODES", "BRE1", "34", "", List.of("0:No involvement", "1:Involvement", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("934", "CHEST WALL INVOLVEMENT (BR98)", "chestWallInvolvementBr98", "SET_OF_CODES", "BRE1", "35", "", List.of("0:No involvement", "1:Involvement", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("935", "PECTORAL INVOLVEMENT (BR98)", "pectoralInvolvementBr98", "SET_OF_CODES", "BRE1", "36", "", List.of("0:No involvement", "1:Involvement", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("936", "DERMAL/LYMPHATIC INV (BR98)", "dermalLymphaticInvBr98", "SET_OF_CODES", "BRE1", "37", "", List.of("0:No involvement", "1:Involvement", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("937", "DNA INDEX/PLOIDY (BR98)", "dnaIndexPloidyBr98", "SET_OF_CODES", "BRE1", "38", "", List.of("0:Test not done", "1:Diploid", "2:Non-diploid", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("940", "ANDROGEN RECEPTOR (BR98)", "androgenReceptorBr98", "SET_OF_CODES", "BRE1", "41", "", List.of("0:Not done", "1:Positive", "2:Negative", "3:Low borderline", "7:NA", "8:Test done, results unknown", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("941", "TYPE OF TEST (BR98)", "typeOfTestBr98", "SET_OF_CODES", "BRE1", "42", "", List.of("0:Neither ERA nor PRA was done", "1:Immunohistochemical test", "2:Biochemical test", "8:ERA or PSA was done, type of test unknown", "9:Unknown if ERA/PRA was done"), false));
    list.add(new FileManDD.FieldSpec("942", "SIZE OF DCIS TUMOR (MM) (BR98)", "sizeOfDcisTumorMmBr98", "NUMBER", "BRE1", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("943", "SENTINEL NODE BIOPSY", "sentinelNodeBiopsy", "SET_OF_CODES", "BRE1", "44", "", List.of("0:No", "1:Yes, positive", "2:Yes, negative", "3:Yes, results unknown", "4:Attempted, unsuccessful", "8:NA, not done, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("944", "SENTINEL NODES EXAMINED (BR98)", "sentinelNodesExaminedBr98", "SET_OF_CODES", "BRE1", "45", "", List.of("0:None", "1:1 node examined", "2:2 nodes examined", "3:3 nodes examined", "4:4 nodes examined", "5:5 nodes examined", "6:6 nodes examined", "7:7 or more nodes examined", "8:Examined, number unknown", "9:Unknown if examined"), false));
    list.add(new FileManDD.FieldSpec("945", "SENTINEL NODES POSITIVE (BR98)", "sentinelNodesPositiveBr98", "SET_OF_CODES", "BRE1", "46", "", List.of("0:None positive", "1:1 positive node", "2:2 positive nodes", "3:3 positive nodes", "4:4 positive nodes", "5:5 positive nodes", "6:6 or more positive nodes", "7:None examined", "8:Positive, number unknown", "9:Unknown if positive"), false));
    list.add(new FileManDD.FieldSpec("946", "SENTINEL NODES DETECTED (BR98)", "sentinelNodesDetectedBr98", "SET_OF_CODES", "BRE1", "47", "", List.of("1:Vital blue dye", "2:Radionuclide", "3:Combination", "8:NA, not done", "9:Method unknown"), false));
    list.add(new FileManDD.FieldSpec("947", "SPECIMEN RADIOGRAPH (BR98)", "specimenRadiographBr98", "SET_OF_CODES", "BRE1", "48", "", List.of("0:Not done", "1:Calcification", "2:Mass", "3:Both calcification and mass", "4:Radiograph done, results NOS", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("948", "SUBMITTED TO PATHOLOGY (BR98)", "submittedToPathologyBr98", "SET_OF_CODES", "BRE1", "49", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("949", "MARGIN DISTANCE (BR98)", "marginDistanceBr98", "SET_OF_CODES", "BRE1", "50", "", List.of("0:Margins not free, involved", "1:Less than 1 mm", "2:1 to 2 mm", "3:3 to 5 mm", "4:Greater than 5 mm", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("950", "RE-EXCISION (BR98)", "reExcisionBr98", "SET_OF_CODES", "BRE1", "51", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("951", "MICROSCOPIC STATUS (BR98)", "microscopicStatusBr98", "SET_OF_CODES", "BRE1", "52", "", List.of("0:Uninvolved", "1:Involved", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("952", "PRE-RADIATION MAMMOGRAM (BR98)", "preRadiationMammogramBr98", "SET_OF_CODES", "BRE1", "53", "", List.of("0:Not done", "1:Done, and entire lesion removed", "2:Done, and entire lesion not removed", "8:Done, but status of lesion unknown", "9:Unknown if done"), false));
    list.add(new FileManDD.FieldSpec("953", "SITES IRRADIATED (BR98)", "sitesIrradiatedBr98", "SET_OF_CODES", "BRE1", "54", "", List.of("0:No radiation", "1:Breast only", "2:Breast and regional lymphatics", "3:Other", "8:Radiation, sites unknown", "9:Unknown if radiation"), false));
    list.add(new FileManDD.FieldSpec("954", "cGy DOSE TO BREAST (BR98)", "cgyDoseToBreastBr98", "NUMBER", "BRE1", "55", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("955", "SPECIFIC HORMONE THPY (BR98)", "specificHormoneThpyBr98", "SET_OF_CODES", "BRE1", "56", "", List.of("0:None", "1:Tamoxifen", "2:Orchiectomy", "3:Estrogen", "4:Other", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("956", "CHEMOTHERAPY REGIME (BR98)", "chemotherapyRegimeBr98", "SET_OF_CODES", "BRE1", "57", "", List.of("0:No", "1:Yes", "8:NA, no chemotherapy", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("993", "REGIONAL TX MODALITY CONV FLAG", "regionalTxModalityConvFlag", "SET_OF_CODES", "27", "7", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("994", "TYPE OF FIRST RECUR CONV FLAG", "typeOfFirstRecurConvFlag", "SET_OF_CODES", "27", "6", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("995", "STAGED BY CONV FLAG", "stagedByConvFlag", "SET_OF_CODES", "27", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("996", "SURGICAL MARGINS CONV FLAG", "surgicalMarginsConvFlag", "SET_OF_CODES", "27", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("997", "STAGE FLAG", "stageFlag", "SET_OF_CODES", "27", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("998", "SCOPE OF LN SURGERY CONV FLAG", "scopeOfLnSurgeryConvFlag", "SET_OF_CODES", "27", "3", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("999", "SURGICAL PROC/OTHER CONV FLAG", "surgicalProcOtherConvFlag", "SET_OF_CODES", "27", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("999.1", "DATE OF DIAGNOSIS FLAG", "dateOfDiagnosisFlag", "NUMBER", "27", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.11", "RX DATE SURG DISCH FLAG", "rxDateSurgDischFlag", "NUMBER", "27", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.12", "RX DATE-RADIATION FLAG", "rxDateRadiationFlag", "NUMBER", "27", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.13", "RX DATE RAD ENDED FLAG", "rxDateRadEndedFlag", "NUMBER", "27", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.14", "RX DATE SYSTEMIC FLAG", "rxDateSystemicFlag", "NUMBER", "27", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.15", "RX DATE-CHEMO FLAG", "rxDateChemoFlag", "NUMBER", "27", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.16", "RX DATE-HORMONE FLAG", "rxDateHormoneFlag", "NUMBER", "27", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.17", "RX DATE-BRM FLAG", "rxDateBrmFlag", "NUMBER", "27", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.18", "RX DATE-OTHER FLAG", "rxDateOtherFlag", "NUMBER", "27", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.19", "RX DATE-DX/STG PROC FLAG", "rxDateDxStgProcFlag", "NUMBER", "27", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.2", "DATE CONCLUSIVE DX FLAG", "dateConclusiveDxFlag", "NUMBER", "27", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.21", "RECURRENCE DATE-1ST FLAG", "recurrenceDate1stFlag", "NUMBER", "27", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.22", "DATE OF LAST CONTACT FLAG", "dateOfLastContactFlag", "NUMBER", "27", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.23", "SUBSQ RX 2ND CRS DATE FLAG", "subsqRx2ndCrsDateFlag", "NUMBER", "27", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.24", "SUBSQ RX 3RD CRS DATE FLAG", "subsqRx3rdCrsDateFlag", "NUMBER", "27", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.25", "SUBSQ RX 4TH CRS DATE FLAG", "subsqRx4thCrsDateFlag", "NUMBER", "27", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.26", "ADDRESS AT DX--STATE", "addressAtDxState", "STRING", "27", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.27", "ADDRESS AT DX--COUNTRY", "addressAtDxCountry", "STRING", "27", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.28", "ADDRESS CURRENT--STATE", "addressCurrentState", "STRING", "27", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.289", "ADDRESS CURRENT--POSTAL CODE", "addressCurrentPostalCode", "STRING", "27", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.29", "ADDRESS CURRENT--COUNTRY", "addressCurrentCountry", "STRING", "27", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.3", "DATE OF MULT TUMORS FLAG", "dateOfMultTumorsFlag", "NUMBER", "27", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.4", "DATE OF FIRST CONTACT FLAG", "dateOfFirstContactFlag", "NUMBER", "27", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.5", "DATE OF INPT ADM FLAG", "dateOfInptAdmFlag", "NUMBER", "27", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.6", "DATE OF INPT DISCH FLAG", "dateOfInptDischFlag", "NUMBER", "27", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.7", "DATE 1ST CRS RX FLAG", "date1stCrsRxFlag", "NUMBER", "27", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.8", "RX DATE-SURGERY FLAG", "rxDateSurgeryFlag", "NUMBER", "27", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.9", "RX DATE MST DEFN SRG FLAG", "rxDateMstDefnSrgFlag", "NUMBER", "27", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORAL CONTRACEPTIVES", "oralContraceptives", "SET_OF_CODES", "HEP1", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1001", "ESTROGEN REPLACEMENT", "estrogenReplacement", "SET_OF_CODES", "HEP1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1002", "TAMOXIFEN", "tamoxifen", "SET_OF_CODES", "HEP1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1003", "OTHER HORMONES", "otherHormones", "SET_OF_CODES", "HEP1", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1004", "ASCITES", "ascites", "SET_OF_CODES", "HEP1", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1005", "CIRRHOSIS", "cirrhosis", "SET_OF_CODES", "HEP1", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1006", "CHILD'S CLASS A", "childSClassA", "SET_OF_CODES", "HEP1", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1007", "CHILD'S CLASS B", "childSClassB", "SET_OF_CODES", "HEP1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1008", "CHILD'S CLASS C", "childSClassC", "SET_OF_CODES", "HEP1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1009", "HEPATITIS B", "hepatitisB", "SET_OF_CODES", "HEP1", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1010", "HEPATITIS C", "hepatitisC", "SET_OF_CODES", "HEP1", "11", "", List.of("0:Patient screened, negative results", "1:Patient screened, positive results for Hep C", "8:Patient refused", "9:Unknown if patient screened"), false));
    list.add(new FileManDD.FieldSpec("1011", "HEMOCHROMATOSIS", "hemochromatosis", "SET_OF_CODES", "HEP1", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1012", "ALCOHOL CONSUMPTION", "alcoholConsumption", "STRING", "HEP1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1013", "AFP (IU/ml)", "afpIuMl", "STRING", "HEP1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1014", "CEA (mg/ml)", "ceaMgMl", "STRING", "HEP1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1015", "CA19.9 (U/ml)", "ca199UMl", "STRING", "HEP1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1016", "PROTIME (sec)", "protimeSec", "STRING", "HEP1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1017", "BILIRUBIN (mg/ml)", "bilirubinMgMl", "STRING", "HEP1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1018", "ALBUMIN (g/dl)", "albuminGDl", "STRING", "HEP1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1019", "LDH (U/I)", "ldhUI", "STRING", "HEP1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1020", "CT ARTERIAL PORT-PERFORMED", "ctArterialPortPerformed", "SET_OF_CODES", "HEP1", "21", "", List.of("0:Not performed", "1:Performed", "9:Unknown"), false));
  }

  private static void addFields_165_5_14(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1021", "CT ARTERIAL PORT-CIRRHOSIS", "ctArterialPortCirrhosis", "SET_OF_CODES", "HEP1", "22", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1022", "CT ARTERIAL PORT-VASCULAR INV", "ctArterialPortVascularInv", "SET_OF_CODES", "HEP1", "23", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1023", "CT ARTERIAL PORT-BILOBAR DIS", "ctArterialPortBilobarDis", "SET_OF_CODES", "HEP1", "24", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1024", "CT ARTERIAL PORT-LYMPH NODES", "ctArterialPortLymphNodes", "SET_OF_CODES", "HEP1", "25", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1025", "CT ARTERIAL PORT-SIZE OF TUMOR", "ctArterialPortSizeOfTumor", "STRING", "HEP1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1026", "CT ARTERIAL PORT-NUM 0F TUMORS", "ctArterialPortNum0fTumors", "STRING", "HEP1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1027", "SPIRAL CT-PERFORMED", "spiralCtPerformed", "SET_OF_CODES", "HEP1", "28", "", List.of("0:Not performed", "1:Performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1028", "SPIRAL CT-CIRRHOSIS", "spiralCtCirrhosis", "SET_OF_CODES", "HEP1", "29", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1029", "SPIRAL CT-VASCULAR INV", "spiralCtVascularInv", "SET_OF_CODES", "HEP1", "30", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1030", "SPIRAL CT-BILOBAR DIS", "spiralCtBilobarDis", "SET_OF_CODES", "HEP1", "31", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1031", "SPIRAL CT-LYMPH NODES", "spiralCtLymphNodes", "SET_OF_CODES", "HEP1", "32", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1032", "SPIRAL CT-SIZE OF TUMOR", "spiralCtSizeOfTumor", "STRING", "HEP1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1033", "SPIRAL CT-NUM OF TUMORS", "spiralCtNumOfTumors", "STRING", "HEP1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1034", "INCREMENTAL CT-PERFORMED", "incrementalCtPerformed", "SET_OF_CODES", "HEP1", "35", "", List.of("0:Not performed", "1:Performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1035", "INCREMENTAL CT-CIRRHOSIS", "incrementalCtCirrhosis", "SET_OF_CODES", "HEP1", "36", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1036", "INCREMENTAL CT-VASCULAR INV", "incrementalCtVascularInv", "SET_OF_CODES", "HEP1", "37", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1037", "INCREMENTAL CT-BILOBAR DIS", "incrementalCtBilobarDis", "SET_OF_CODES", "HEP1", "38", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1038", "INCREMENTAL CT-LYMPH NODES", "incrementalCtLymphNodes", "SET_OF_CODES", "HEP1", "39", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1039", "INCREMENTAL CT-SIZE OF TUMOR", "incrementalCtSizeOfTumor", "STRING", "HEP1", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1040", "INCREMENTAL CT-NUM 0F TUMORS", "incrementalCtNum0fTumors", "STRING", "HEP1", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1041", "ULTRASOUND-PERFORMED", "ultrasoundPerformed", "SET_OF_CODES", "HEP1", "42", "", List.of("0:Not performed", "1:Performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1042", "ULTRASOUND-CIRRHOSIS", "ultrasoundCirrhosis", "SET_OF_CODES", "HEP1", "43", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1043", "ULTRASOUND-VASCULAR INV", "ultrasoundVascularInv", "SET_OF_CODES", "HEP1", "44", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1044", "ULTRASOUND-BILOBAR DIS", "ultrasoundBilobarDis", "SET_OF_CODES", "HEP1", "45", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1045", "ULTRASOUND-LYMPH NODES", "ultrasoundLymphNodes", "SET_OF_CODES", "HEP1", "46", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1046", "ULTRASOUND-SIZE OF TUMOR", "ultrasoundSizeOfTumor", "STRING", "HEP1", "47", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1047", "ULTRASOUND-NUM 0F TUMORS", "ultrasoundNum0fTumors", "STRING", "HEP1", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1048", "MRI-PERFORMED", "mriPerformed", "SET_OF_CODES", "HEP1", "49", "", List.of("0:Not performed", "1:Performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1049", "MRI-CIRRHOSIS", "mriCirrhosis", "SET_OF_CODES", "HEP1", "50", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1050", "MRI-VASCULAR INV", "mriVascularInv", "SET_OF_CODES", "HEP1", "51", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1051", "MRI-BILOBAR DIS", "mriBilobarDis", "SET_OF_CODES", "HEP1", "52", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1052", "MRI-LYMPH NODES", "mriLymphNodes", "SET_OF_CODES", "HEP1", "53", "", List.of("0:NO", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1053", "MRI-SIZE OF TUMOR", "mriSizeOfTumor", "STRING", "HEP1", "54", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1054", "MRI-NUM 0F TUMORS", "mriNum0fTumors", "STRING", "HEP1", "55", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1055", "DEFINITIVE DIAGNOSIS", "definitiveDiagnosis", "SET_OF_CODES", "HEP1", "56", "", List.of("1:Percutaneous biopsy", "2:At definitive cancer-directed surgery", "3:Incidental at liver transplantation", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1056", "RADIO-FREQUENCY DESTRUCTION", "radioFrequencyDestruction", "SET_OF_CODES", "HEP1", "57", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1057", "ABLATION & RESECTION", "ablationResection", "SET_OF_CODES", "HEP1", "58", "", List.of("00:Ablation & resection not administered", "11:Photodynamic therapy", "12:Electrocautery, fulguration", "13:Cryosurgery", "14:Laser", "15:Alcohol", "16:Heat", "17:Radio-frequency", "18:Other", "88:NA", "99:Ablation administered, type unknown"), false));
    list.add(new FileManDD.FieldSpec("1058", "DISTANCE TO CLOSEST MARGIN", "distanceToClosestMargin", "SET_OF_CODES", "HEP1", "59", "", List.of("0:Margins involved", "1:Negative margins, < 1cm", "2:Negative margins, 1cm - 2cm", "3:Negative margins, > 2cm", "8:NA", "9:Unknown, not described"), false));
    list.add(new FileManDD.FieldSpec("1059", "ABLATION", "ablation", "SET_OF_CODES", "HEP1", "60", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1060", "RESECTION", "resection", "SET_OF_CODES", "HEP1", "61", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1061", "CISPLATIN", "cisplatin2", "SET_OF_CODES", "HEP1", "62", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1062", "FUDR", "fudr", "SET_OF_CODES", "HEP1", "63", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1063", "5-FU", "f1063_5Fu", "SET_OF_CODES", "HEP1", "64", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1064", "FU & LEUCOVORIN", "fuLeucovorin", "SET_OF_CODES", "HEP1", "65", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1065", "IRINOTECAN (CPT-11)", "irinotecanCpt11", "SET_OF_CODES", "HEP1", "66", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1066", "MITOMYCIN C", "mitomycinC", "SET_OF_CODES", "HEP1", "67", "", List.of("0:No", "1:Yes", "8:Recommended, now known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1067", "OXALIPLATIN", "oxaliplatin", "SET_OF_CODES", "HEP1", "68", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1068", "GEMCITABINE", "gemcitabine", "SET_OF_CODES", "HEP1", "69", "", List.of("0:No", "1:Yes", "8:Recommended, not known if administered", "9:Unknown if recommended or administered"), false));
    list.add(new FileManDD.FieldSpec("1069", "ROUTE CHEMO ADMIN", "routeChemoAdmin", "SET_OF_CODES", "HEP1", "70", "", List.of("01:Intrathecal", "02:Intra-arterial, bolus", "03:Intravenous inf", "04:Hepatic inf", "05:Intra-arterial chemoembolization", "06:Intratumoral inj of alcohol", "07:Portal inf", "08:Orally", "09:Intramuscular", "88:NA", "99:Chemo admin, route unk"), false));
    list.add(new FileManDD.FieldSpec("1070", "CHEMOTHERAPY/SURGERY SEQUENCE", "chemotherapySurgerySequence", "SET_OF_CODES", "HEP1", "71", "", List.of("0:No chemotherapy and/or no surgery", "1:Chemotherapy before surgery", "2:Chemotherapy after surgery", "3:Chemotherapy before and after surgery", "9:Chemotherapy and surgery, sequence unknown"), false));
    list.add(new FileManDD.FieldSpec("1071", "ARTERIAL EMBOLIZATION", "arterialEmbolization", "SET_OF_CODES", "HEP1", "72", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1072", "DEATH W/I 30 DAYS START TX", "deathWI30DaysStartTx", "SET_OF_CODES", "HEP1", "73", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1100", "HISTORY OF MELANOMA (PT)", "historyOfMelanomaPt", "SET_OF_CODES", "MEL1", "1", "", List.of("0:None", "1:Yes, synchronous or <2 months", "2:Yes, 2 months to <4 years", "3:Yes, 4 years to <7 years", "4:Yes, 7 years to <15 years", "5:Yes, 15 years or more", "6:Yes, time period unknown", "9:Unk if history of melanoma exists"), false));
    list.add(new FileManDD.FieldSpec("1101", "HISTORY OF OTHER CANCER (PT)", "historyOfOtherCancerPt", "SET_OF_CODES", "MEL1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1102", "FIRST SITE CODE", "firstSiteCode", "POINTER", "MEL1", "3", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("1103", "FIRST SITE DIAGNOSIS DATE", "firstSiteDiagnosisDate", "DATE_FM", "MEL1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1104", "SECOND SITE CODE", "secondSiteCode", "POINTER", "MEL1", "5", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("1105", "SECOND SITE DIAGNOSIS DATE", "secondSiteDiagnosisDate", "DATE_FM", "MEL1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1106", "PREGNANCY AT INITIAL DIAGNOSIS", "pregnancyAtInitialDiagnosis", "SET_OF_CODES", "MEL1", "7", "", List.of("0:No", "1:Yes", "8:NA, male", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1107", "EXOGENOUS HORMONES", "exogenousHormones", "SET_OF_CODES", "MEL1", "8", "", List.of("0:None", "1:Yes, HRT (hormone replacement therapy)", "2:Yes, OC (oral contraceptives)", "3:Yes, both HRT and OC", "4:Yes, type unknown", "8:NA, male", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1108", "DISEASE PRESENTATION LOCATION", "diseasePresentationLocation", "SET_OF_CODES", "MEL1", "9", "", List.of("1:Solitary cutaneous/subcutaneous", "2:Multiple cutaneous/subcutaneous", "3:Nodal", "4:Visceral", "5:Other", "8:NA, primary site known", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1109", "TYPE OF BIOPSY", "typeOfBiopsy", "SET_OF_CODES", "MEL1", "10", "", List.of("0:No biopsy performed", "1:Excisional", "2:Punch", "3:Incisional", "4:Shave", "5:Saucerization", "6:Fine needle aspiration", "8:NA, non-cutaneous melanoma", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1110", "EXTRANODAL EXTENSION", "extranodalExtension", "SET_OF_CODES", "MEL1", "11", "", List.of("0:None", "1:Microscopic, 2mm or less", "2:Gross, greater than 2mm", "3:Present, size unknown", "8:NA, no nodes examined", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1111", "MICROSATELLITOSIS", "microsatellitosis", "SET_OF_CODES", "MEL1", "12", "", List.of("0:No", "1:Yes", "8:NA, non-cutaneous melanoma", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1112", "NUMBER OF SATELLITE NODULES", "numberOfSatelliteNodules", "STRING", "MEL1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1113", "LOCATION OF IN-TRANSIT NODULES", "locationOfInTransitNodules", "SET_OF_CODES", "MEL1", "14", "", List.of("0:None", "1:Regional", "2:Distant", "3:Other", "4:Present, location unknown", "8:NA, non-cutaneous melanoma", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1114", "BRESLOW'S THICKNESS", "breslowSThickness", "STRING", "MEL1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1115", "CLARK'S LEVEL OF INVASION", "clarkSLevelOfInvasion", "SET_OF_CODES", "MEL1", "16", "", List.of("1:I", "2:II", "3:III", "4:IV", "5:V", "8:NA, primary site unknown", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1116", "ANGIOLYMPHATIC INVASION", "angiolymphaticInvasion", "SET_OF_CODES", "MEL1", "17", "", List.of("0:No", "1:Yes", "8:NA, site unknown or ocular", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1117", "PERINEURAL INVASION", "perineuralInvasion", "SET_OF_CODES", "MEL1", "18", "", List.of("0:No", "1:Yes", "8:NA, site unknown or ocular", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1118", "ULCERATION", "ulceration", "SET_OF_CODES", "MEL1", "19", "", List.of("0:No", "1:Yes", "8:NA, site unknown or ocular", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1119", "CLINICALLY AMELANOTIC", "clinicallyAmelanotic", "SET_OF_CODES", "MEL1", "20", "", List.of("0:No", "1:Yes", "8:NA, site unknown or ocular", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1120", "MARGIN DISTANCE (MEL)", "marginDistanceMel", "STRING", "MEL1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1121", "SURGICAL CLOSURE", "surgicalClosure", "SET_OF_CODES", "MEL1", "22", "", List.of("1:Primary or suture closure", "2:Split-thickness skin graft", "3:Flap", "4:Full-thickness skin graft", "5:Other, NOS", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1122", "PRE-OP LYMPHOSCINTIGRAPHY", "preOpLymphoscintigraphy", "SET_OF_CODES", "MEL1", "23", "", List.of("0:No", "1:Yes, unidirectional flow", "2:Yes, multidirectional flow", "3:Yes, flow unknown", "8:NA, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1123", "SENTINEL NODES DETECTED BY", "sentinelNodesDetectedBy", "SET_OF_CODES", "MEL1", "24", "", List.of("0:Not done", "1:Vital blue die", "2:Radiolabeled colloid", "3:Combination of 1 and 2", "4:Done, method unknown", "8:NA, not done, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1124", "SENTINEL NODES EXAMINED (MEL)", "sentinelNodesExaminedMel", "SET_OF_CODES", "MEL1", "25", "", List.of("0:No nodes", "1:1 node", "2:2 nodes", "3:3 nodes", "4:4 nodes", "5:5 nodes", "6:6 or more nodes", "7:Nodes examined, number unknown", "8:NA, not done, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1125", "SENTINEL NODES POSITIVE (MEL)", "sentinelNodesPositiveMel", "SET_OF_CODES", "MEL1", "26", "", List.of("0:No nodes", "1:1 node", "2:2 nodes", "3:3 nodes", "4:4 nodes", "5:5 nodes", "6:6 or more nodes", "7:Nodes positive, number unknown", "8:NA, not done, no exam, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1126", "METHOD OF PATHOLOGIC EXAM", "methodOfPathologicExam", "SET_OF_CODES", "MEL1", "27", "", List.of("0:Not examined", "1:Routine staining", "2:Immunochemistry", "3:Serial sectioning", "4:PCR", "5:Other", "6:Any comb of 1,2,3,4", "7:Examined, method unknown", "8:NA, not done, ocular site", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1127", "LYMPH NODE DISSECTION", "lymphNodeDissection", "SET_OF_CODES", "MEL1", "28", "", List.of("0:No", "1:Yes", "8:NA, not done, no + nodes, ocular site", "9:Unknown"), false));
  }

  private static void addFields_165_5_15(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1128", "NUMBER OF BASINS DISSECTED", "numberOfBasinsDissected", "SET_OF_CODES", "MEL1", "29", "", List.of("0:No basins", "1:1 basin", "2:2 basins", "3:3 basins", "4:4 basins", "5:5 basins", "6:6 or more basins", "7:Basins dissected, number unknown", "8:NA, not done, no + nodes, ocular site", "Unknown:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1129", "NUMBER OF BASINS POSITIVE", "numberOfBasinsPositive", "SET_OF_CODES", "MEL1", "30", "", List.of("0:No basins", "1:1 basin", "2:2 basins", "3:3 basins", "4:4 basins", "5:5 basins", "6:6 or more basins", "7:Basins positive, number unknown", "8:NA, not done, no basins dissected, ocular", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1130", "INTRAVENOUS THERAPY", "intravenousTherapy", "SET_OF_CODES", "MEL1", "31", "", List.of("1:Yes, systemic", "2:Yes, regional", "3:Yes, combination of 1 and 2", "7:Yes, type unknown", "8:NA, chemotherapy not administered", "9:Unknown if chemotherapy administered"), false));
    list.add(new FileManDD.FieldSpec("1131", "GENE THERAPY", "geneTherapy", "SET_OF_CODES", "MEL1", "32", "", List.of("0:No", "1:Yes", "8:NA", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1132", "SIZE OF TUMOR (MELANOMA)", "sizeOfTumorMelanoma", "NUMBER", "MEL1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "HANDEDNESS", "handedness", "SET_OF_CODES", "CNS1", "1", "", List.of("1:Left handed", "2:Right handed", "3:Ambidextrous", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1201", "HYPERTENSION", "hypertension", "SET_OF_CODES", "CNS1", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1202", "MULTIPLE SCLEROSIS (MS)", "multipleSclerosisMs", "SET_OF_CODES", "CNS1", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1203", "DIABETES", "diabetes", "SET_OF_CODES", "CNS1", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1204", "CEREBROVASCULAR DISEASE", "cerebrovascularDisease", "SET_OF_CODES", "CNS1", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1205", "BRAIN", "brain2", "SET_OF_CODES", "CNS1", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1206", "BREAST", "breast", "SET_OF_CODES", "CNS1", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1207", "PROSTATE", "prostate", "SET_OF_CODES", "CNS1", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1208", "MALIGNANT MELANOMA", "malignantMelanoma", "SET_OF_CODES", "CNS1", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1209", "OTHER SKIN CANCER", "otherSkinCancer", "SET_OF_CODES", "CNS1", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1210", "LEUKEMIA", "leukemia", "SET_OF_CODES", "CNS1", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1211", "COLON OR OTHER GI CANCERS", "colonOrOtherGiCancers", "SET_OF_CODES", "CNS1", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1212", "OTHER PERSONAL HISTORY OF CA", "otherPersonalHistoryOfCa", "SET_OF_CODES", "CNS1", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1213", "NEUROFIBROMATOSIS", "neurofibromatosis", "SET_OF_CODES", "CNS1", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1214", "VON HIPPEL-LINDAU DISEASE", "vonHippelLindauDisease", "SET_OF_CODES", "CNS1", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1215", "TUBEROUS SCLEROSIS", "tuberousSclerosis", "SET_OF_CODES", "CNS1", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1216", "TURCOT SYNDROME", "turcotSyndrome", "SET_OF_CODES", "CNS1", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1217", "LI-FRAUMENI SYNDROME", "liFraumeniSyndrome", "SET_OF_CODES", "CNS1", "18", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1218", "KOWDEN DISEASE", "kowdenDisease", "SET_OF_CODES", "CNS1", "19", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1219", "NEVOID BASAL CELL CARCINOMA", "nevoidBasalCellCarcinoma", "SET_OF_CODES", "CNS1", "20", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1220", "HEADACHE", "headache", "SET_OF_CODES", "CNS1", "21", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1221", "NAUSEA/VOMITING", "nauseaVomiting", "SET_OF_CODES", "CNS1", "22", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1222", "CHANGE IN SENSE OF SMELL/TASTE", "changeInSenseOfSmellTaste", "SET_OF_CODES", "CNS1", "23", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1223", "ALTERED ALERTNESS", "alteredAlertness", "SET_OF_CODES", "CNS1", "24", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1224", "FATIGUE", "fatigue", "SET_OF_CODES", "CNS1", "25", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1225", "SPEECH DISTURBANCE", "speechDisturbance", "SET_OF_CODES", "CNS1", "26", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1226", "PERSONALITY CHANGES", "personalityChanges", "SET_OF_CODES", "CNS1", "27", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1227", "DEPRESSION", "depression", "SET_OF_CODES", "CNS1", "28", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1228", "MEMORY LOSS", "memoryLoss", "SET_OF_CODES", "CNS1", "29", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1229", "LACK OF CONCENTRATION", "lackOfConcentration", "SET_OF_CODES", "CNS1", "30", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1230", "DOUBLE VISION", "doubleVision", "SET_OF_CODES", "CNS1", "31", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1231", "OTHER VISUAL DISTURBANCE", "otherVisualDisturbance", "SET_OF_CODES", "CNS1", "32", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1232", "DECREASED HEARING", "decreasedHearing", "SET_OF_CODES", "CNS1", "33", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1233", "VERTIGO", "vertigo", "SET_OF_CODES", "CNS1", "34", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1234", "TINNITUS", "tinnitus", "SET_OF_CODES", "CNS1", "35", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1235", "NUMBNESS/TINGLING", "numbnessTingling", "SET_OF_CODES", "CNS1", "36", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1236", "WEAKNESS OR PARALYSIS", "weaknessOrParalysis", "SET_OF_CODES", "CNS1", "37", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1237", "DIFFICULTY IN COORD/BALANCE", "difficultyInCoordBalance", "SET_OF_CODES", "CNS1", "38", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1238", "GENERALIZED SEIZURE", "generalizedSeizure", "SET_OF_CODES", "CNS1", "39", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1239", "FOCAL SEIZURE", "focalSeizure", "SET_OF_CODES", "CNS1", "40", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1240", "BLADDER INCONTINENCE", "bladderIncontinence", "SET_OF_CODES", "CNS1", "41", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1241", "BOWEL INCONTINENCE", "bowelIncontinence", "SET_OF_CODES", "CNS1", "42", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1242", "PAIN (OTHER THAN HEADACHE)", "painOtherThanHeadache", "SET_OF_CODES", "CNS1", "43", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1243", "WEIGHT CHANGE", "weightChange", "SET_OF_CODES", "CNS1", "44", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1244", "OTHER SYMPTOMS", "otherSymptoms", "SET_OF_CODES", "CNS1", "45", "", List.of("0:No", "1:Yes", "9:Unknown, not stated"), false));
    list.add(new FileManDD.FieldSpec("1245", "ALERTNESS", "alertness", "SET_OF_CODES", "CNS1", "46", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1246", "SPEECH", "speech", "SET_OF_CODES", "CNS1", "47", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1247", "PERSONALITY", "personality", "SET_OF_CODES", "CNS1", "48", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1248", "MEMORY OR JUDGEMENT", "memoryOrJudgement", "SET_OF_CODES", "CNS1", "49", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1249", "VISUAL ACUITY", "visualAcuity", "SET_OF_CODES", "CNS1", "50", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1250", "VISUAL FIELDS", "visualFields", "SET_OF_CODES", "CNS1", "51", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1251", "EYE MOVEMENTS (EOM)", "eyeMovementsEom", "SET_OF_CODES", "CNS1", "52", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1252", "FACIAL SENSATION", "facialSensation", "SET_OF_CODES", "CNS1", "53", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1253", "FACIAL MOVEMENT", "facialMovement", "SET_OF_CODES", "CNS1", "54", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1254", "HEARING", "hearing", "SET_OF_CODES", "CNS1", "55", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1255", "GAG REFLEX", "gagReflex", "SET_OF_CODES", "CNS1", "56", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1256", "STERNOCLEIDOMASTOID/SHLD STR", "sternocleidomastoidShldStr", "SET_OF_CODES", "CNS1", "57", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1257", "ARTICULATION OR ENUNCIATION", "articulationOrEnunciation", "SET_OF_CODES", "CNS1", "58", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1258", "PAPILLEDEMA", "papilledema", "SET_OF_CODES", "CNS1", "59", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1259", "TONGUE FASCICULATIONS/ATROPHY", "tongueFasciculationsAtrophy", "SET_OF_CODES", "CNS1", "60", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1260", "DECREASE IN SENSATION/ANY SITE", "decreaseInSensationAnySite", "SET_OF_CODES", "CNS1", "61", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1261", "CORTICAL SENSORY DEFICIT", "corticalSensoryDeficit", "SET_OF_CODES", "CNS1", "62", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1262", "WEAKNESS/ATROPHY/FASCICULATION", "weaknessAtrophyFasciculation", "SET_OF_CODES", "CNS1", "63", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1263", "ATAXIA OF GAIT", "ataxiaOfGait", "SET_OF_CODES", "CNS1", "64", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1264", "TRUNCAL ATAXIA", "truncalAtaxia", "SET_OF_CODES", "CNS1", "65", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1265", "DYSMETRIA", "dysmetria", "SET_OF_CODES", "CNS1", "66", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1266", "RAPID ALTERNATING MOVEMENTS", "rapidAlternatingMovements", "SET_OF_CODES", "CNS1", "67", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1267", "FINGER TO FINGER NOSE TESTING", "fingerToFingerNoseTesting", "SET_OF_CODES", "CNS1", "68", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1268", "HEEL TO KNEE TO SHIN TESTING", "heelToKneeToShinTesting", "SET_OF_CODES", "CNS1", "69", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1269", "DEEP TENDON REFLEXES/UPPER EXT", "deepTendonReflexesUpperExt", "SET_OF_CODES", "CNS1", "70", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1270", "DEEP TENDON REFLEXES/LOWER EXT", "deepTendonReflexesLowerExt", "SET_OF_CODES", "CNS1", "71", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1271", "BABINSKI SIGN", "babinskiSign", "SET_OF_CODES", "CNS1", "72", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1272", "HOFFMAN REFLEX", "hoffmanReflex", "SET_OF_CODES", "CNS1", "73", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1273", "OTHER ABNORMAL REFLEXES", "otherAbnormalReflexes", "SET_OF_CODES", "CNS1", "74", "", List.of("0:No", "1:Yes", "8:NA, examination not done", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1274", "ANGIOGRAPHY", "angiography", "SET_OF_CODES", "CNS1", "75", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
  }

  private static void addFields_165_5_16(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1275", "COMPUTED TOMOGRAPHY (CT) SCAN", "computedTomographyCtScan", "SET_OF_CODES", "CNS1", "76", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1276", "CT SCAN OF SPINE", "ctScanOfSpine", "SET_OF_CODES", "CNS1", "77", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1277", "ELECTROENCEPHALOGRAPHY (EEG)", "electroencephalographyEeg", "SET_OF_CODES", "CNS1", "78", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1278", "ISOTOPE BRAIN SCAN", "isotopeBrainScan", "SET_OF_CODES", "CNS1", "79", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1279", "POSITRON EMISSION TOMOGRAPHY", "positronEmissionTomography", "SET_OF_CODES", "CNS1", "80", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1280", "SPECT SCAN", "spectScan", "SET_OF_CODES", "CNS1", "81", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1281", "MRI OF BRAIN", "mriOfBrain2", "SET_OF_CODES", "CNS1", "82", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1282", "MRI OF SPINE", "mriOfSpine", "SET_OF_CODES", "CNS1", "83", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1283", "FUNCTIONAL MRI", "functionalMri", "SET_OF_CODES", "CNS1", "84", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1284", "MYELOGRAPHY", "myelography", "SET_OF_CODES", "CNS1", "85", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1285", "MAGNETIC RES SPECTROSCOPY", "magneticResSpectroscopy", "SET_OF_CODES", "CNS1", "86", "", List.of("0:Results -, no evidence of brain tumor", "1:Results +, some indication of disease", "2:Results unknown, equivocal/inconclusive", "8:NA, test not done", "9:Unknown if test done"), false));
    list.add(new FileManDD.FieldSpec("1286", "FRONTAL LOBE", "frontalLobe", "SET_OF_CODES", "CNS2", "1", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1287", "TEMPORAL LOBE", "temporalLobe", "SET_OF_CODES", "CNS2", "2", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1288", "PARIETAL LOBE", "parietalLobe", "SET_OF_CODES", "CNS2", "3", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1289", "OCCIPITAL LOBE", "occipitalLobe", "SET_OF_CODES", "CNS2", "4", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1290", "OPTIC NERVES", "opticNerves", "SET_OF_CODES", "CNS2", "5", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1291", "PITUITARY GLAND", "pituitaryGland", "SET_OF_CODES", "CNS2", "6", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1292", "PINEAL GLAND", "pinealGland", "SET_OF_CODES", "CNS2", "7", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1293", "CEREBELLUM", "cerebellum", "SET_OF_CODES", "CNS2", "8", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1294", "BRAIN STEM", "brainStem", "SET_OF_CODES", "CNS2", "9", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1295", "SKULL BASE", "skullBase", "SET_OF_CODES", "CNS2", "10", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1296", "OTHER SKULL", "otherSkull", "SET_OF_CODES", "CNS2", "11", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1297", "SPINAL CORD", "spinalCord", "SET_OF_CODES", "CNS2", "12", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1298", "CEREBRAL SPINAL FLUID (CSF)", "cerebralSpinalFluidCsf", "SET_OF_CODES", "CNS2", "13", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1299", "CRANIAL MENINGES", "cranialMeninges", "SET_OF_CODES", "CNS2", "14", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1300", "SPINAL MENINGES", "spinalMeninges", "SET_OF_CODES", "CNS2", "15", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1301", "OTHER TUMOR LOC/INVOLVEMENT", "otherTumorLocInvolvement", "SET_OF_CODES", "CNS2", "16", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1302", "LEFT", "left", "SET_OF_CODES", "CNS2", "17", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1303", "RIGHT", "right", "SET_OF_CODES", "CNS2", "18", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1304", "MIDLINE", "midline", "SET_OF_CODES", "CNS2", "19", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1305", "NUMBER OF TUMORS", "numberOfTumors", "SET_OF_CODES", "CNS2", "20", "", List.of("1:One tumor only", "2:Multiple tumors", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1306", "DATE OF FIRST SYMPTOMS", "dateOfFirstSymptoms2", "DATE_FM", "CNS2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1307", "DATE OF PATHOLOGIC DIAGNOSIS", "dateOfPathologicDiagnosis", "DATE_FM", "CNS2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1308", "WHO HISTOLOGICAL CL", "whoHistologicalCl", "POINTER", "CNS2", "23", "164.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("1309", "MOLECULAR MARKERS", "molecularMarkers", "SET_OF_CODES", "CNS2", "24", "", List.of("0:No", "1:Yes", "8:NA, no pathologic diagnosis", "9:Unknown if molecular markers used"), false));
    list.add(new FileManDD.FieldSpec("1310", "TUMOR SIZE (SOURCE)", "tumorSizeSource", "SET_OF_CODES", "CNS2", "25", "", List.of("0:Size not recorded", "1:CT scan w or w/o contrast", "2:MRI w/o contrast", "3:MRI w contrast", "4:PET scan", "5:SPECT scan", "6:Operative report", "7:Other", "9:Size recorded, source unknown"), false));
    list.add(new FileManDD.FieldSpec("1311", "KARNOFSKY'S RATING PRIOR TO TX", "karnofskySRatingPriorToTx", "POINTER", "CNS2", "26", "164.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("1312", "PROTOCOL PARTICIPATION (CNS)", "protocolParticipationCns", "SET_OF_CODES", "CNS2", "27", "", List.of("00:Not on", "01:RTOG", "02:SWOG", "03:ECOG", "04:POG", "05:CCG", "06:NCI", "07:NABTT", "08:NABTC", "09:National protcol, NOS", "10:Other institutional protocols"), false));
    list.add(new FileManDD.FieldSpec("1313", "PROTOCOL PHASE", "protocolPhase", "SET_OF_CODES", "CNS2", "28", "", List.of("0:Not on", "1:Phase I", "2:Phase I/II", "3:Phase II", "4:Phase III", "9:On protocol, phase unknown"), false));
    list.add(new FileManDD.FieldSpec("1314", "NONE, NO NON-CA DIR SURGERY", "noneNoNonCaDirSurgery", "SET_OF_CODES", "CNS2", "29", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1315", "VENTRICULOSTOMY/EXT VENT DRAIN", "ventriculostomyExtVentDrain", "SET_OF_CODES", "CNS2", "30", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1316", "CSF SHUNT/VENTRICULOPERITONEAL", "csfShuntVentriculoperitoneal", "SET_OF_CODES", "CNS2", "31", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1317", "CSF SHUNT/3RD VENTRICULOSTOMY", "csfShunt3rdVentriculostomy", "SET_OF_CODES", "CNS2", "32", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1318", "CSF SHUNT/OTHER", "csfShuntOther", "SET_OF_CODES", "CNS2", "33", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1319", "STEREOTACTIC BIOPSY", "stereotacticBiopsy", "SET_OF_CODES", "CNS2", "34", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1320", "OPEN BRAIN BIOPSY", "openBrainBiopsy", "SET_OF_CODES", "CNS2", "35", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1321", "OPEN BX OF SPINCAL CORD TUMOR", "openBxOfSpincalCordTumor", "SET_OF_CODES", "CNS2", "36", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1322", "LAMINECTOMY W/O RESECT/DURA", "laminectomyWOResectDura", "SET_OF_CODES", "CNS2", "37", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1323", "LAMINECTOMY W/O RESECT W DURA", "laminectomyWOResectWDura", "SET_OF_CODES", "CNS2", "38", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1324", "SURGERY, NOS", "surgeryNos", "SET_OF_CODES", "CNS2", "39", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1325", "UNKNOWN IF SURGERY DONE", "unknownIfSurgeryDone", "SET_OF_CODES", "CNS2", "40", "", List.of("0:No", "1:Yes", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1326", "SURGICAL APPROACH (CNS)", "surgicalApproachCns", "SET_OF_CODES", "CNS2", "41", "", List.of("0:None, no ca-directed surgery", "1:Craniotomy/craniectomy, w/o stereotactic/image guidance", "2:Craniotomy/craniectomy, w sterotactic/image guidance", "3:Endoscopy", "4:Laminectomy", "5:Other", "9:Surgical approach unknown"), false));
    list.add(new FileManDD.FieldSpec("1327", "EXTENT OF SURGICAL RESECTION", "extentOfSurgicalResection", "SET_OF_CODES", "CNS2", "42", "", List.of("0:None, no surgery performed", "1:Subtotal resection", "2:Total or gross resection", "3:Lobectomy", "4:Surgery, NOS", "9:Unknown if surgery performed"), false));
    list.add(new FileManDD.FieldSpec("1328", "SIZE OF RESIDUAL TUMOR", "sizeOfResidualTumor", "NUMBER", "CNS2", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1329", "SIZE OF RES TUMOR (SOURCE)", "sizeOfResTumorSource", "SET_OF_CODES", "CNS2", "44", "", List.of("0:Size not recorded", "1:CT scan w or w/o contrast", "2:MRI w/o contrast", "3:MRI w contrast", "4:PET scan", "5:SPECT scan", "6:Operative report", "7:Other", "9:Size recorded, source unknown"), false));
    list.add(new FileManDD.FieldSpec("1330", "ANESTHETIC PROBLEM", "anestheticProblem", "SET_OF_CODES", "CNS2", "45", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1331", "HEMORRHAGE AT OPERATIVE SITE", "hemorrhageAtOperativeSite", "SET_OF_CODES", "CNS2", "46", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1332", "SEIZURE", "seizure", "SET_OF_CODES", "CNS2", "47", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1333", "INFECTION(S)", "infectionS", "SET_OF_CODES", "CNS2", "48", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1334", "DVT (DEEP VENOUS THROMBOSIS)", "dvtDeepVenousThrombosis", "SET_OF_CODES", "CNS2", "49", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1335", "PERSISTENT NEUROL WORSENING", "persistentNeurolWorsening", "SET_OF_CODES", "CNS2", "50", "", List.of("0:No", "1:Yes", "8:NA, surgery not performed", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1336", "TOTAL RADIATION DOSE (cGy)", "totalRadiationDoseCgy", "SET_OF_CODES", "CNS2", "51", "", List.of("0:No radiation administered", "1:Less than 3000 cGy", "2:3000-3999 cGy", "3:4000-4999 cGy", "4:5000-5999 cGy", "5:6000-6999 cGy", "6:7000-7999 cGy", "7:8000-8999 cGy", "8:10000 or more cGy", "9:Dose unknown"), false));
    list.add(new FileManDD.FieldSpec("1337", "TYPE OF EXT BEAM RADIATION", "typeOfExtBeamRadiation", "SET_OF_CODES", "CNS2", "52", "", List.of("0:No radiation therapy", "1:Cobalt", "2:>=2 and <4 MV X-rays", "3:>=4 and <6 MV X-rays", "4:>=6 and <10 MV X-rays", "5:>=10 MV X-rays", "6:Protons", "7:Neutrons", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1338", "INTERSTITIAL RAD/BRACHYTHERAPY", "interstitialRadBrachytherapy", "SET_OF_CODES", "CNS2", "53", "", List.of("0:None, brachytherapy not given", "1:Iodine-125", "2:Iridium-192", "3:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1339", "STEREOTACTIC RADIOSURGERY", "stereotacticRadiosurgery", "SET_OF_CODES", "CNS2", "54", "", List.of("0:None, not administered", "1:Gamma knife", "2:Linear accelerator (linac)", "3:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1340", "SKIN REACTIONS", "skinReactions", "SET_OF_CODES", "CNS2", "55", "", List.of("0:No, not present", "1:Present, no tx delay, not req medication", "2:Present, no tx delay, req medication", "3:Present, tx delay or cessation", "8:NA, radiation tx not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1341", "ANOREXIA", "anorexia", "SET_OF_CODES", "CNS2", "56", "", List.of("0:No, not present", "1:Present, no tx delay, not req medication", "2:Present, no tx delay, req medication", "3:Present, tx delay or cessation", "8:NA, radiation tx not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1342", "NAUSEA OR VOMITING", "nauseaOrVomiting", "SET_OF_CODES", "CNS2", "57", "", List.of("0:No, not present", "1:Present, no tx delay, not req medication", "2:Present, no tx delay, req medication", "3:Present, tx delay or cessation", "8:NA, radiation tx not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1343", "FATIGUE", "fatigue2", "SET_OF_CODES", "CNS2", "58", "", List.of("0:No, not present", "1:Present, no tx delay, not req medication", "2:Present, no tx delay, req medication", "3:Present, tx delay or cessation", "8:NA, radiation tx not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1344", "NEUROLOGIC WORSENING", "neurologicWorsening", "SET_OF_CODES", "CNS2", "59", "", List.of("0:No, not present", "1:Present, no tx delay, not req medication", "2:Present, no tx delay, req medication", "3:Present, tx delay or cessation", "8:NA, radiation tx not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1345", "RADIATION THERAPY", "radiationTherapy", "SET_OF_CODES", "CNS2", "60", "", List.of("0:None", "1:Ext beam", "2:RA implants (brachytherapy)", "3:Radioisotopes", "4:Stereotactic radiosurgery", "5:Ext beam/RA implants or radioisotopes", "6:Ext beam/stereotactic radiosurgery", "7:Radiation, NOS", "9:Unk, death cert cases only"), false));
    list.add(new FileManDD.FieldSpec("1346", "PROCARBAZINE", "procarbazine", "SET_OF_CODES", "CNS2", "61", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1347", "CCNU", "ccnu", "SET_OF_CODES", "CNS2", "62", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1348", "VINCRISTINE", "vincristine", "SET_OF_CODES", "CNS2", "63", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1349", "HYDROXYUREA", "hydroxyurea", "SET_OF_CODES", "CNS2", "64", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1350", "BCNU", "bcnu", "SET_OF_CODES", "CNS2", "65", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1351", "BCNU WAFER IMPLANT", "bcnuWaferImplant", "SET_OF_CODES", "CNS2", "66", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1352", "VP-16", "vp16", "SET_OF_CODES", "CNS2", "67", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1353", "CARBOPLATIN", "carboplatin", "SET_OF_CODES", "CNS2", "68", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1354", "TEMOZOLOMIDE", "temozolomide", "SET_OF_CODES", "CNS2", "69", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
  }

  private static void addFields_165_5_17(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1355", "CPT-11", "cpt112", "SET_OF_CODES", "CNS2", "70", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1356", "TAMOXIFEN", "tamoxifen2", "SET_OF_CODES", "CNS2", "71", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1357", "CYTARABINE (ARA-C)", "cytarabineAraC", "SET_OF_CODES", "CNS2", "72", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1358", "CHEMOTHERAPEUTIC ROUTE", "chemotherapeuticRoute", "SET_OF_CODES", "CNS2", "73", "", List.of("1:Intrathecal", "2:Intra-arterial", "3:Intravenous", "4:Orally", "5:Intramuscular", "6:BCNU wafer implant", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1359", "HEARING LOSS", "hearingLoss", "SET_OF_CODES", "CNS2", "74", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1360", "INFECTION", "infection", "SET_OF_CODES", "CNS2", "75", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1361", "NAUSEA AND VOMITING", "nauseaAndVomiting", "SET_OF_CODES", "CNS2", "76", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1362", "BLOOD COUNT DROP/BLEEDING", "bloodCountDropBleeding", "SET_OF_CODES", "CNS2", "77", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1363", "PERIPHERAL NEUROPATHY", "peripheralNeuropathy", "SET_OF_CODES", "CNS2", "78", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1364", "RENAL FAILURE", "renalFailure", "SET_OF_CODES", "CNS2", "79", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1365", "PULMONARY TOXICITY", "pulmonaryToxicity", "SET_OF_CODES", "CNS2", "80", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1366", "OTHER CHEMO COMPLICATIONS", "otherChemoComplications", "SET_OF_CODES", "CNS2", "81", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1367", "KARNOFSKY'S RATING @ DIS/TRANS", "karnofskySRatingDisTrans", "POINTER", "CNS2", "82", "164.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("1368", "DATE OF PROGRESSION", "dateOfProgression", "DATE_FM", "CNS2", "83", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1369", "TYPE OF PROGRESSION", "typeOfProgression", "SET_OF_CODES", "CNS2", "84", "", List.of("0:None, disease-free", "1:Local", "2:Regional, same hemisphere", "3:Regional, opposite hemisphere", "4:Distant, spine/spinal cord", "5:Distant, abdomen", "6:Distant, other", "8:NA, no progression, or no 1st course", "9:Unknown if progressed"), false));
    list.add(new FileManDD.FieldSpec("1370", "RECURRENCE/PROGRESSION DOC", "recurrenceProgressionDoc", "SET_OF_CODES", "CNS2", "85", "", List.of("0:No recurrence/progression", "1:Neurological or Karnofsky's deterioration", "2:CT scan", "3:MRI scan", "4:Comb of 1 + 2, or 1 + 3", "5:Other", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1371", "KARNOFSKY'S RATING RECURRENCE", "karnofskySRatingRecurrence", "POINTER", "CNS2", "86", "164.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("1372", "TYPE OF 1ST RECURRENCE/CNS", "typeOf1stRecurrenceCns", "SET_OF_CODES", "CNS2", "87", "", List.of("0:None, disease free", "1:Local", "2:Regional, same hemisphere", "3:Regional, opposite hemisphere", "4:Distant, spine/spincal cord", "5:Distant, abdomen", "6:Distant, other", "8:NA, never disease free", "9:Unknown if recurred"), false));
    list.add(new FileManDD.FieldSpec("1373", "PROTOCOL PARTICIPATION (SUBTX)", "protocolParticipationSubtx", "SET_OF_CODES", "CNS2", "88", "", List.of("00:Not on", "01:RTOG", "02:SWOG", "03:ECOG", "04:POG", "05:CCG", "06:NCI", "07:NABTT", "08:NABTC", "09:National protcol, NOS", "10:Other institutional protocols"), false));
    list.add(new FileManDD.FieldSpec("1374", "TYPE OF SUBSEQUENT SURGICAL TX", "typeOfSubsequentSurgicalTx", "SET_OF_CODES", "CNS2", "89", "", List.of("0:None, no subsequent surgery", "1:Subtotal resection", "2:Total or gross resection", "3:Lobectomy", "4:Surgery, NOS", "9:Unknown if subsequent surgery performed"), false));
    list.add(new FileManDD.FieldSpec("1375", "TYPE OF SUBSEQUENT RADIATION", "typeOfSubsequentRadiation", "SET_OF_CODES", "CNS2", "90", "", List.of("0:None", "1:Beam radiation", "2:RA implants", "3:Radioisotopes", "4:Stereotactic radiosurgery", "5:Beam rad/RA implants or radioisotopes", "6:Beam rad/stereotactic radiosurgery", "7:Radiation, NOS", "9:Unknown if administered"), false));
    list.add(new FileManDD.FieldSpec("1376", "PROCARBAZINE (SUB TX)", "procarbazineSubTx", "SET_OF_CODES", "CNS3", "1", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1377", "CCNU (SUB TX)", "ccnuSubTx", "SET_OF_CODES", "CNS3", "2", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1378", "VINCRISTINE (SUB TX)", "vincristineSubTx", "SET_OF_CODES", "CNS3", "3", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1379", "HYDROXYUREA (SUB TX)", "hydroxyureaSubTx", "SET_OF_CODES", "CNS3", "4", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1380", "METHOTREXATE (SUB TX)", "methotrexateSubTx", "SET_OF_CODES", "CNS3", "5", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1381", "CISPLATIN (SUB TX)", "cisplatinSubTx", "SET_OF_CODES", "CNS3", "6", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1382", "BCNU (SUB TX)", "bcnuSubTx", "SET_OF_CODES", "CNS3", "7", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1383", "BCNU WAFER IMPLANT (SUB TX)", "bcnuWaferImplantSubTx", "SET_OF_CODES", "CNS3", "8", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1384", "VP-16 (SUB TX)", "vp16SubTx", "SET_OF_CODES", "CNS3", "9", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1385", "CARBOPLATIN (SUB TX)", "carboplatinSubTx", "SET_OF_CODES", "CNS3", "10", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1386", "TEMOZOLOMIDE (SUB TX)", "temozolomideSubTx", "SET_OF_CODES", "CNS3", "11", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1387", "CYCLOPHOSPHAMIDE (SUB TX)", "cyclophosphamideSubTx", "SET_OF_CODES", "CNS3", "12", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1388", "CPT-11 (SUB TX)", "cpt11SubTx", "SET_OF_CODES", "CNS3", "13", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1389", "TAMOXIFEN (SUB TX)", "tamoxifenSubTx", "SET_OF_CODES", "CNS3", "14", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1390", "INTERFERON (SUB TX)", "interferonSubTx", "SET_OF_CODES", "CNS3", "15", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1391", "CYTARABINE (ARA-C) (SUB TX)", "cytarabineAraCSubTx", "SET_OF_CODES", "CNS3", "16", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1392", "OTHER CHEMOTHERAPY (SUB TX)", "otherChemotherapySubTx", "SET_OF_CODES", "CNS3", "17", "", List.of("0:No", "1:Yes", "8:NA, chemotherapy not administered", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1393", "OTHER SUBSEQUENT TREATMENT", "otherSubsequentTreatment", "SET_OF_CODES", "CNS3", "18", "", List.of("0:No other tx", "1:Ca-directed tx, NOS", "2:Monoclonal antibodies", "3:Other experimental ca-dir tx", "4:Double-blind clin trial", "6:Unproven tx", "7:Patient refused tx", "8:Other tx rec, unk if admin", "9:Unk if administered"), false));
    list.add(new FileManDD.FieldSpec("1394", "TUMOR SIZE", "tumorSize2", "NUMBER", "CNS3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400", "LNG CO-MORBID CONDITION 1", "lngCoMorbidCondition1", "POINTER", "LUN1", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.1", "LNG CO-MORBID CONDITION 2", "lngCoMorbidCondition2", "POINTER", "LUN1", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.2", "LNG CO-MORBID CONDITION 3", "lngCoMorbidCondition3", "POINTER", "LUN1", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.3", "LNG CO-MORBID CONDITION 4", "lngCoMorbidCondition4", "POINTER", "LUN1", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.4", "LNG CO-MORBID CONDITION 5", "lngCoMorbidCondition5", "POINTER", "LUN1", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.5", "LNG CO-MORBID CONDITION 6", "lngCoMorbidCondition6", "POINTER", "LUN1", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1400.6", "LNG CO-MORBID CONDITION Y/N", "lngCoMorbidConditionYN", "SET_OF_CODES", "LUN1", "76", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("1401", "LNG DURATION OF TOBACCO USE", "lngDurationOfTobaccoUse", "STRING", "LUN1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1402", "LNG DATE OF FIRST TISSUE DX", "lngDateOfFirstTissueDx", "DATE_FM", "LUN1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "LNG PERSONAL HIST OTH MALIG", "lngPersonalHistOthMalig", "POINTER", "LUN1", "9", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("1404", "LNG COUGH", "lngCough", "SET_OF_CODES", "LUN1", "10", "", List.of("1:Present", "2:Not present", "9:Not documented if present"), false));
    list.add(new FileManDD.FieldSpec("1404.1", "LNG SHORTNESS OF BREATH", "lngShortnessOfBreath", "SET_OF_CODES", "LUN1", "11", "", List.of("1:Present", "2:Not present", "9:Not documented if present"), false));
    list.add(new FileManDD.FieldSpec("1404.2", "LNG WEIGHT LOSS", "lngWeightLoss", "SET_OF_CODES", "LUN1", "12", "", List.of("1:Present", "2:Not present", "9:Not documented if present"), false));
    list.add(new FileManDD.FieldSpec("1404.3", "LNG HEMOPTYSIS", "lngHemoptysis", "SET_OF_CODES", "LUN1", "13", "", List.of("1:Present", "2:Not present", "9:Not documented if present"), false));
    list.add(new FileManDD.FieldSpec("1404.4", "LNG PALPABLE LYMPH NODES", "lngPalpableLymphNodes", "SET_OF_CODES", "LUN1", "14", "", List.of("1:Present", "2:Not present", "9:Not documented if present"), false));
    list.add(new FileManDD.FieldSpec("1405", "LNG CHEST X-RAY", "lngChestXRay", "SET_OF_CODES", "LUN1", "15", "", List.of("1:Used", "2:Not used", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1405.1", "LNG CT SCAN", "lngCtScan", "SET_OF_CODES", "LUN1", "16", "", List.of("1:Used", "2:Not used", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1405.2", "LNG BRONCHOSCOPY", "lngBronchoscopy", "SET_OF_CODES", "LUN1", "17", "", List.of("1:Used", "2:Not used", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1406", "LNG HISTORY AND PHYSICAL", "lngHistoryAndPhysical", "SET_OF_CODES", "LUN1", "18", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1406.1", "LNG BRONCHOSCOPY PRE-THERAPY", "lngBronchoscopyPreTherapy", "SET_OF_CODES", "LUN1", "19", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1406.2", "LNG FNAB", "lngFnab", "SET_OF_CODES", "LUN1", "20", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1406.3", "LNG MEDIASTINOSCOPY", "lngMediastinoscopy", "SET_OF_CODES", "LUN1", "21", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1406.4", "LNG THOROCOTOMY/OPEN BIOPSY", "lngThorocotomyOpenBiopsy", "SET_OF_CODES", "LUN1", "22", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1406.5", "LNG VATS", "lngVats", "SET_OF_CODES", "LUN1", "23", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal results", "8:Not performed, not mentioned in record", "9:Done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1407", "LNG FVC", "lngFvc", "NUMBER", "LUN1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1407.1", "LNG FEV", "lngFev", "NUMBER", "LUN1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1408", "LNG LIVER FUNCTION TESTS", "lngLiverFunctionTests", "SET_OF_CODES", "LUN1", "26", "", List.of("1:Abnormal results, for at least one test", "2:Normal results on all tests", "8:Test(s) not performed, not mentioned", "9:Test(s) done, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1409", "LNG BONE SCAN", "lngBoneScan", "SET_OF_CODES", "LUN1", "27", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1409.1", "LNG EMPHYSEMA (BONE SCAN)", "lngEmphysemaBoneScan", "SET_OF_CODES", "LUN1", "28", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1409.2", "LNG VASCULAR INV (BONE SCAN)", "lngVascularInvBoneScan", "SET_OF_CODES", "LUN1", "29", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1409.3", "LNG MEDIASTINAL LN (BONE SCAN)", "lngMediastinalLnBoneScan", "SET_OF_CODES", "LUN1", "30", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1409.4", "LNG TUMOR SIZE (BONE SCAN)", "lngTumorSizeBoneScan", "STRING", "LUN1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1409.5", "LNG NUM OF TUMORS (BONE SCAN)", "lngNumOfTumorsBoneScan", "STRING", "LUN1", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1409.6", "LNG METASTASIS (BONE SCAN)", "lngMetastasisBoneScan", "SET_OF_CODES", "LUN1", "33", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1410", "LNG CT SCAN OF CHEST", "lngCtScanOfChest", "SET_OF_CODES", "LUN1", "34", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1410.1", "LNG EMPHYSEMA (CHEST CT)", "lngEmphysemaChestCt", "SET_OF_CODES", "LUN1", "35", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1410.2", "LNG VASCULAR INV (CHEST CT)", "lngVascularInvChestCt", "SET_OF_CODES", "LUN1", "36", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1410.3", "LNG MEDIASTINAL LN (CHEST CT)", "lngMediastinalLnChestCt", "SET_OF_CODES", "LUN1", "37", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1410.4", "LNG TUMOR SIZE (CHEST CT)", "lngTumorSizeChestCt", "STRING", "LUN1", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1410.5", "LNG NUM OF TUMORS (CHEST CT)", "lngNumOfTumorsChestCt", "STRING", "LUN1", "39", "", List.of(), false));
  }

  private static void addFields_165_5_18(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1410.6", "LNG METASTASIS (CHEST CT)", "lngMetastasisChestCt", "SET_OF_CODES", "LUN1", "40", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1411", "LNG CT SCAN OF BRAIN", "lngCtScanOfBrain", "SET_OF_CODES", "LUN1", "41", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1411.1", "LNG EMPHYSEMA (BRAIN CT)", "lngEmphysemaBrainCt", "SET_OF_CODES", "LUN1", "42", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1411.2", "LNG VASCULAR INV (BRAIN CT)", "lngVascularInvBrainCt", "SET_OF_CODES", "LUN1", "43", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1411.3", "LNG MEDIASTINAL LN (BRAIN CT)", "lngMediastinalLnBrainCt", "SET_OF_CODES", "LUN1", "44", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1411.4", "LNG TUMOR SIZE (BRAIN CT)", "lngTumorSizeBrainCt", "STRING", "LUN1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1411.5", "LNG NUM OF TUMORS (BRAIN CT)", "lngNumOfTumorsBrainCt", "STRING", "LUN1", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1411.6", "LNG METASTASIS (BRAIN CT)", "lngMetastasisBrainCt", "SET_OF_CODES", "LUN1", "47", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1412", "LNG MRI SCAN OF CHEST", "lngMriScanOfChest", "SET_OF_CODES", "LUN1", "48", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1412.1", "LNG EMPHYSEMA (CHEST MRI)", "lngEmphysemaChestMri", "SET_OF_CODES", "LUN1", "49", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1412.2", "LNG VASCULAR INV (CHEST MRI)", "lngVascularInvChestMri", "SET_OF_CODES", "LUN1", "50", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1412.3", "LNG MEDIASTINAL LN (CHEST MRI)", "lngMediastinalLnChestMri", "SET_OF_CODES", "LUN1", "51", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1412.4", "LNG TUMOR SIZE (CHEST MRI)", "lngTumorSizeChestMri", "STRING", "LUN1", "52", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1412.5", "LNG NUM OF TUMORS (CHEST MRI)", "lngNumOfTumorsChestMri", "STRING", "LUN1", "53", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1412.6", "LNG METASTASIS (CHEST MRI)", "lngMetastasisChestMri", "SET_OF_CODES", "LUN1", "54", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1413", "LNG MRI SCAN OF BRAIN", "lngMriScanOfBrain", "SET_OF_CODES", "LUN1", "55", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1413.1", "LNG EMPHYSEMA (BRAIN MRI)", "lngEmphysemaBrainMri", "SET_OF_CODES", "LUN1", "56", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1413.2", "LNG VASCULAR INV (BRAIN MRI)", "lngVascularInvBrainMri", "SET_OF_CODES", "LUN1", "57", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1413.3", "LNG MEDIASTINAL LN (BRAIN MRI)", "lngMediastinalLnBrainMri", "SET_OF_CODES", "LUN1", "58", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1413.4", "LNG TUMOR SIZE (BRAIN MRI)", "lngTumorSizeBrainMri", "STRING", "LUN1", "59", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1413.5", "LNG NUM OF TUMORS (BRAIN MRI)", "lngNumOfTumorsBrainMri", "STRING", "LUN1", "60", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1413.6", "LNG METASTASIS (BRAIN MRI)", "lngMetastasisBrainMri", "SET_OF_CODES", "LUN1", "61", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1414", "LNG PET SCAN", "lngPetScan", "SET_OF_CODES", "LUN1", "62", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1414.1", "LNG EMPHYSEMA (PET SCAN)", "lngEmphysemaPetScan", "SET_OF_CODES", "LUN1", "63", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1414.2", "LNG VASCULAR INV (PET SCAN)", "lngVascularInvPetScan", "SET_OF_CODES", "LUN1", "64", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1414.3", "LNG MEDIASTINAL LN (PET SCAN)", "lngMediastinalLnPetScan", "SET_OF_CODES", "LUN1", "65", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1414.4", "LNG TUMOR SIZE (PET SCAN)", "lngTumorSizePetScan", "STRING", "LUN1", "66", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1414.5", "LNG NUM OF TUMORS (PET SCAN)", "lngNumOfTumorsPetScan", "STRING", "LUN1", "67", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1414.6", "LNG METASTASIS (PET SCAN)", "lngMetastasisPetScan", "SET_OF_CODES", "LUN1", "68", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1415", "LNG X-RAY OF CHEST", "lngXRayOfChest", "SET_OF_CODES", "LUN1", "69", "", List.of("1:Performed", "2:Not performed", "9:Requested, not documented if performed"), false));
    list.add(new FileManDD.FieldSpec("1415.1", "LNG EMPHYSEMA (CHEST XRAY)", "lngEmphysemaChestXray", "SET_OF_CODES", "LUN1", "70", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1415.2", "LNG VASCULAR INV (CHEST XRAY)", "lngVascularInvChestXray", "SET_OF_CODES", "LUN1", "71", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1415.3", "LNG MEDIASTINAL (CHEST XRAY)", "lngMediastinalChestXray", "SET_OF_CODES", "LUN1", "72", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1415.4", "LNG TUMOR SIZE (CHEST XRAY)", "lngTumorSizeChestXray", "STRING", "LUN1", "73", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1415.5", "LNG NUM OF TUMORS (CHEST XRAY)", "lngNumOfTumorsChestXray", "STRING", "LUN1", "74", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1415.6", "LNG METASTASIS (CHEST XRAY)", "lngMetastasisChestXray", "SET_OF_CODES", "LUN1", "75", "", List.of("1:Present", "2:Absent", "8:NA, test not performed", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1416", "LNG HIGH MEDIASTINAL (PRE-OP)", "lngHighMediastinalPreOp", "SET_OF_CODES", "LUN2", "1", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.1", "LNG UPPER PARATRACH (PRE-OP)", "lngUpperParatrachPreOp", "SET_OF_CODES", "LUN2", "2", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.2", "LNG PREVASC/RETRO (PRE-OP)", "lngPrevascRetroPreOp", "SET_OF_CODES", "LUN2", "3", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.3", "LNG LOWER PARATRACH (PRE-OP)", "lngLowerParatrachPreOp", "SET_OF_CODES", "LUN2", "4", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.4", "LNG SUBAORTIC (PRE-OP)", "lngSubaorticPreOp", "SET_OF_CODES", "LUN2", "5", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.5", "LNG PARAORTIC (PRE-OP)", "lngParaorticPreOp", "SET_OF_CODES", "LUN2", "6", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.6", "LNG SUBCARINAL (PRE-OP)", "lngSubcarinalPreOp", "SET_OF_CODES", "LUN2", "7", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.7", "LNG PARAESOPHAGEAL (PRE-OP)", "lngParaesophagealPreOp", "SET_OF_CODES", "LUN2", "8", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1416.8", "LNG PULMONARY LIG (PRE-OP)", "lngPulmonaryLigPreOp", "SET_OF_CODES", "LUN2", "9", "", List.of("1:No nodes sampled", "2:Sampled, no evidence of positive nodes", "3:Sampled, evidence of positive nodes", "4:Node sampling not mentioned", "5:Sampled, results not documented"), false));
    list.add(new FileManDD.FieldSpec("1417", "LNG FROZEN SECTION", "lngFrozenSection", "SET_OF_CODES", "LUN2", "10", "", List.of("1:Surgery performed, no frozen section taken", "2:Surgery performed, frozen section taken", "8:NA, no surgery", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1418", "LNG VASCULAR INVASION", "lngVascularInvasion", "SET_OF_CODES", "LUN2", "11", "", List.of("1:Structure not involved", "2:Yes, structure involved", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1418.1", "LNG LYMPHATICS INVASION", "lngLymphaticsInvasion", "SET_OF_CODES", "LUN2", "12", "", List.of("1:Structure not involved", "2:Yes, structure involved", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1418.2", "LNG PLEURA INVASION", "lngPleuraInvasion", "SET_OF_CODES", "LUN2", "13", "", List.of("1:Structure not involved", "2:Yes, structure involved", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1418.3", "LNG CHEST WALL INVASION", "lngChestWallInvasion", "SET_OF_CODES", "LUN2", "14", "", List.of("1:Structure not involved", "2:Yes, structure involved", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1418.4", "LNG OTHER INVASION", "lngOtherInvasion", "SET_OF_CODES", "LUN2", "15", "", List.of("1:Structure not involved", "2:Yes, structure involved", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1419", "LNG HIGH MEDIASTINAL (SCOPE)", "lngHighMediastinalScope", "SET_OF_CODES", "LUN2", "16", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.1", "LNG UPPER PARATRACHEAL (SCOPE)", "lngUpperParatrachealScope", "SET_OF_CODES", "LUN2", "17", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.2", "LNG PREVASC/RETROTRACH (SCOPE)", "lngPrevascRetrotrachScope", "SET_OF_CODES", "LUN2", "18", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.3", "LNG LOWER PARATRACHEAL (SCOPE)", "lngLowerParatrachealScope", "SET_OF_CODES", "LUN2", "19", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.4", "LNG SUBAORTIC (SCOPE)", "lngSubaorticScope", "SET_OF_CODES", "LUN2", "20", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.5", "LNG PARAORTIC (SCOPE)", "lngParaorticScope", "SET_OF_CODES", "LUN2", "21", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.6", "LNG SUBCARINAL (SCOPE)", "lngSubcarinalScope", "SET_OF_CODES", "LUN2", "22", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.7", "LNG PARAESOPHAGEAL (SCOPE)", "lngParaesophagealScope", "SET_OF_CODES", "LUN2", "23", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1419.8", "LNG PULMONARY LIGAMENT (SCOPE)", "lngPulmonaryLigamentScope", "SET_OF_CODES", "LUN2", "24", "", List.of("1:Nodes not sampled", "2:Nodes sampled, but not removed en bloc", "3:Nodes removed en bloc", "9:Lymph node assessment not documented"), false));
    list.add(new FileManDD.FieldSpec("1420", "LNG PERI-OPERATIVE BLOOD REP", "lngPeriOperativeBloodRep", "STRING", "LUN2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1421", "LNG PERI-OPERATIVE DEATH", "lngPeriOperativeDeath", "SET_OF_CODES", "LUN2", "26", "", List.of("1:Died within same hospitalization", "2:Died within 30 days of surgery", "3:Both 1 & 2", "4:Discharged/alive 30 days after surgery", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1422", "LNG BOOST DOSE (cGy)", "lngBoostDoseCgy", "STRING", "LUN2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1423", "CHEMOTHERAPEUTIC AGENT #1", "chemotherapeuticAgent1", "POINTER", "LUN2", "28", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1423.1", "CHEMOTHERAPEUTIC AGENT #2", "chemotherapeuticAgent2", "POINTER", "LUN2", "29", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1423.2", "CHEMOTHERAPEUTIC AGENT #3", "chemotherapeuticAgent3", "POINTER", "LUN2", "30", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1423.3", "CHEMOTHERAPEUTIC AGENT #4", "chemotherapeuticAgent4", "POINTER", "LUN2", "44", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1423.4", "CHEMOTHERAPEUTIC AGENT #5", "chemotherapeuticAgent5", "POINTER", "LUN2", "45", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1424", "LNG CHEMOTHERAPEUTIC TOXICITY", "lngChemotherapeuticToxicity", "SET_OF_CODES", "LUN2", "31", "", List.of("1:Chemo discontinued due to toxicity", "2:No chemo toxicity", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1425", "LNG CHEMOTHERAPY/SURG SEQUENCE", "lngChemotherapySurgSequence", "SET_OF_CODES", "LUN2", "32", "", List.of("1:Chemo before surgery", "2:Chemo after surgery", "3:Chemo before and after surgery", "8:Chemo administered, no surgery", "9:Chemo and surgery, sequence unknown"), false));
    list.add(new FileManDD.FieldSpec("1426", "LNG COMPLICATION #1", "lngComplication1", "POINTER", "LUN2", "33", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1426.1", "LNG COMPLICATION #2", "lngComplication2", "POINTER", "LUN2", "34", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1426.2", "LNG COMPLICATION #3", "lngComplication3", "POINTER", "LUN2", "35", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1426.3", "LNG COMPLICATION #4", "lngComplication4", "POINTER", "LUN2", "36", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1426.4", "LNG COMPLICATION #5", "lngComplication5", "POINTER", "LUN2", "37", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1426.5", "LNG TREATMENT COMPLICATION Y/N", "lngTreatmentComplicationYN", "SET_OF_CODES", "LUN2", "40", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("1427", "LNG CASE ABSTRACTOR INITIALS", "lngCaseAbstractorInitials", "STRING", "LUN2", "38", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1428", "LNG DATE CASE WAS ABSTRACTED", "lngDateCaseWasAbstracted", "DATE_FM", "LUN2", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1429", "LNG PROXIMAL MARGIN", "lngProximalMargin", "STRING", "LUN2", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1429.1", "LNG DISTAL MARGIN", "lngDistalMargin", "STRING", "LUN2", "42", "", List.of(), false));
  }

  private static void addFields_165_5_19(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1430", "LNG HCT VAL BEFORE TRANSFUSION", "lngHctValBeforeTransfusion", "NUMBER", "LUN2", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "GAS PRIOR EXPOSURE TO RAD", "gasPriorExposureToRad", "SET_OF_CODES", "GAS1", "1", "", List.of("1:Documented exposure", "2:Documented no exposure", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1501", "GAS ALCOHOL COMSUMPTION", "gasAlcoholComsumption", "STRING", "GAS1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "GAS MENOPAUSAL STATUS/HOR TX", "gasMenopausalStatusHorTx", "SET_OF_CODES", "GAS1", "3", "", List.of("1:Menopause, no hormome tx", "2:Menopause, hormone tx stopped before dx", "3:Menopause, hormone tx at dx", "8:NA, male patient", "9:Menopause not documented"), false));
    list.add(new FileManDD.FieldSpec("1503", "GAS H2 BLOCKER/PROTON PUMP", "gasH2BlockerProtonPump", "SET_OF_CODES", "GAS1", "4", "", List.of("1:H2 blocker", "2:Proton pump inhibitor", "3:Both", "8:Neither", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1504", "GAS FAMILY HIST OF GASTRIC CA", "gasFamilyHistOfGastricCa", "SET_OF_CODES", "GAS1", "5", "", List.of("1:No 1st or 2nd deg relatives", "2:1 1st deg relative", "3:2 1st deg relatives", "4:3 or more 1st deg relatives", "5:1 or more 2nd deg relatives", "6:Both 1st and 2nd deg relatives", "9:Familial history, relation not indicated"), false));
    list.add(new FileManDD.FieldSpec("1505", "GAS H-PYLORI INFECTION", "gasHPyloriInfection", "SET_OF_CODES", "GAS1", "6", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1506", "GAS DUODENAL ULCER", "gasDuodenalUlcer", "SET_OF_CODES", "GAS1", "7", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1507", "GAS GASTRIC ULCER", "gasGastricUlcer", "SET_OF_CODES", "GAS1", "8", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1508", "GAS HEARTBURN (BENIGN COND)", "gasHeartburnBenignCond", "SET_OF_CODES", "GAS1", "9", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1509", "GAS PERNICIOUS ANEMIA", "gasPerniciousAnemia", "SET_OF_CODES", "GAS1", "10", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1510", "GAS POLYPS OF STOMACH", "gasPolypsOfStomach", "SET_OF_CODES", "GAS1", "11", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1511", "GAS POLYPOSIS OF BOWEL", "gasPolyposisOfBowel", "SET_OF_CODES", "GAS1", "12", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1512", "GAS BARRET'S ESOPHAGUS", "gasBarretSEsophagus", "SET_OF_CODES", "GAS1", "13", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1513", "GAS ATROPHIC GASTRITIS", "gasAtrophicGastritis", "SET_OF_CODES", "GAS1", "14", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1514", "GAS GASTRIC METAPLASIA", "gasGastricMetaplasia", "SET_OF_CODES", "GAS1", "15", "", List.of("1:Past history, present at dx", "2:No past history, present at dx", "3:Past history, not present at dx", "4:Documented never present", "9:Unknown, not documented"), false));
    list.add(new FileManDD.FieldSpec("1515", "GAS ANTIBIOTICS", "gasAntibiotics", "SET_OF_CODES", "GAS1", "16", "", List.of("1:Regimen given", "2:H-pylori present, regimen not given", "8:H-pylori not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1516", "GAS PROTON PUMP INHIBITORS", "gasProtonPumpInhibitors", "SET_OF_CODES", "GAS1", "17", "", List.of("1:Regimen given", "2:H-pylori present, regimen not given", "8:H-pylori not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1517", "GAS H2 BLOCKERS", "gasH2Blockers", "SET_OF_CODES", "GAS1", "18", "", List.of("1:Regimen given", "2:H-pylori present, regimen not given", "8:H-pylori not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1518", "GAS BISMUTH COMPOUNDS", "gasBismuthCompounds", "SET_OF_CODES", "GAS1", "19", "", List.of("1:Regimen given", "2:H-pylori present, regimen not given", "8:H-pylori not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1519", "GAS PRIOR INTRA-ABDOMINAL SURG", "gasPriorIntraAbdominalSurg", "SET_OF_CODES", "GAS1", "20", "", List.of("1:Documented", "2:Documented No", "9:Not mentioned"), false));
    list.add(new FileManDD.FieldSpec("1520", "GAS YEAR OF GASTRIC RESECTION", "gasYearOfGastricResection", "STRING", "GAS1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1521", "GAS PERFORMANCE STATUS AT DX", "gasPerformanceStatusAtDx", "SET_OF_CODES", "GAS1", "22", "", List.of("1:Normal, no symptoms", "2:Symptoms/ambulatory/min limits", "3:Out of bed > 50% of day/mod limits", "4:In bed > 50% of day/severe limits", "5:Bedridden/moribund", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1522", "GAS HEARTBURN (SYMPTOMS)", "gasHeartburnSymptoms", "SET_OF_CODES", "GAS1", "23", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1523", "GAS FEVER/NIGHT SWEATS", "gasFeverNightSweats", "SET_OF_CODES", "GAS1", "24", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1524", "GAS ACUTE HEMATEMESIS", "gasAcuteHematemesis", "SET_OF_CODES", "GAS1", "25", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1525", "GAS TRANSFUSIONS FOR BLD LOSS", "gasTransfusionsForBldLoss", "SET_OF_CODES", "GAS1", "26", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1526", "GAS MELENA", "gasMelena", "SET_OF_CODES", "GAS1", "27", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1527", "GAS PAIN", "gasPain", "SET_OF_CODES", "GAS1", "28", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1528", "GAS EARLY SATIETY", "gasEarlySatiety", "SET_OF_CODES", "GAS1", "29", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1529", "GAS CT SCAN OF ABDOMEN", "gasCtScanOfAbdomen", "SET_OF_CODES", "GAS1", "30", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1530", "GAS CT SCAN OF CHEST", "gasCtScanOfChest", "SET_OF_CODES", "GAS1", "31", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1531", "GAS CT PELVIS", "gasCtPelvis", "SET_OF_CODES", "GAS1", "32", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1532", "GAS CHEST X-RAY", "gasChestXRay", "SET_OF_CODES", "GAS1", "33", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1533", "GAS GALLIUM SCAN", "gasGalliumScan", "SET_OF_CODES", "GAS1", "34", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1534", "GAS BIPEDAL LYMPHANGIOGRAM", "gasBipedalLymphangiogram", "SET_OF_CODES", "GAS1", "35", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1535", "GAS MRI", "gasMri", "SET_OF_CODES", "GAS1", "36", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1536", "GAS PET SCAN", "gasPetScan", "SET_OF_CODES", "GAS1", "37", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1537", "GAS LAPAROSCOPY", "gasLaparoscopy", "SET_OF_CODES", "GAS1", "38", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1538", "GAS EUS", "gasEus", "SET_OF_CODES", "GAS1", "39", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1539", "GAS PERITONEAL LAVAGE", "gasPeritonealLavage", "SET_OF_CODES", "GAS1", "40", "", List.of("1:Abnormal, suggestive of cancer", "2:Abnormal, not suggestive of cancer", "3:Normal", "4:Not performed", "8:Performed, results not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1540", "GAS LDH (IU/L)", "gasLdhIuL", "NUMBER", "GAS1", "41", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1541", "GAS CEA (ng/ml)", "gasCeaNgMl", "NUMBER", "GAS1", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1542", "GAS CA125 (U/ml)", "gasCa125UMl", "NUMBER", "GAS1", "43", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1543", "GAS BETA2 MICROGLOBULIN", "gasBeta2Microglobulin", "NUMBER", "GAS1", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1544", "GAS URINARY 5-HIAA (mg/24hr)", "gasUrinary5HiaaMg24hr", "NUMBER", "GAS1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1545", "GAS CLINICAL/VISUAL EXAM", "gasClinicalVisualExam", "SET_OF_CODES", "GAS1", "46", "", List.of("1:Results positive for cancer", "2:Results negative for caner", "8:Not performed", "9:Not documented, exam type not mentioned"), false));
    list.add(new FileManDD.FieldSpec("1545.1", "GAS BIOPSY", "gasBiopsy", "SET_OF_CODES", "GAS1", "47", "", List.of("1:Results positive for cancer", "2:Results negative for cancer", "8:Not performed", "9:Not documented, exam type not mentioned"), false));
    list.add(new FileManDD.FieldSpec("1546", "GAS GASTRO-ESOPHAGEAL JUNCTION", "gasGastroEsophagealJunction", "SET_OF_CODES", "GAS1", "48", "", List.of("1:Siewart II <= 2cm from squamocolunmar junc", "2:Siewart III > 2cm from squamocolumnar junc", "9:No documented Siewart type or distance"), false));
    list.add(new FileManDD.FieldSpec("1547", "GAS STOMACH", "gasStomach", "SET_OF_CODES", "GAS1", "49", "", List.of("1:Site of initial histologic dx", "2:Not site of initial histologic dx", "9:Site not documented"), false));
    list.add(new FileManDD.FieldSpec("1547.1", "GAS LIVER", "gasLiver", "SET_OF_CODES", "GAS1", "50", "", List.of("1:Site of initial histologic dx", "2:Not site of initial histologic dx", "9:Site not documented"), false));
    list.add(new FileManDD.FieldSpec("1547.2", "GAS EXTRA-ABDOMINAL", "gasExtraAbdominal", "SET_OF_CODES", "GAS1", "51", "", List.of("1:Site of initial histologic dx", "2:Not site of initial histologic dx", "9:Site not documented"), false));
    list.add(new FileManDD.FieldSpec("1547.3", "GAS LYMPH NODES", "gasLymphNodes", "SET_OF_CODES", "GAS1", "52", "", List.of("1:Site of initial histologic dx", "2:Not site of initial histologic dx", "9:Site not documented"), false));
    list.add(new FileManDD.FieldSpec("1547.4", "GAS PERITONEUM", "gasPeritoneum", "SET_OF_CODES", "GAS1", "53", "", List.of("1:Site of initial histologic dx", "2:Not site of initial histologic dx", "9:Site not documented"), false));
    list.add(new FileManDD.FieldSpec("1548", "GAS DATE OF FIRST TISSUE DX", "gasDateOfFirstTissueDx", "DATE_FM", "GAS1", "54", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1549", "GAS LAUREN'S CLASSIFICATION", "gasLaurenSClassification", "SET_OF_CODES", "GAS1", "55", "", List.of("1:Diffuse", "2:Intestinal", "3:Mixed", "4:Other", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1550", "GAS GOSEKI'S CLASSIFICATION", "gasGosekiSClassification", "SET_OF_CODES", "GAS1", "56", "", List.of("1:Type I   tubular diff well/mucin poor", "2:Type II  tubular diff well/mucin rich", "3:Type III tubular diff poor/mucin poor", "3:Type IV  tubular diff poor/mucin rich", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1551", "GAS GASTRIN", "gasGastrin", "SET_OF_CODES", "GAS1", "57", "", List.of("1:Used in pathologic evaluation", "2:Not used", "8:NA, pathologic dx not made", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1551.1", "GAS 5-HIAA", "gas5Hiaa", "SET_OF_CODES", "GAS1", "58", "", List.of("1:Used in pathologic evaluation", "2:Not used", "8:NA, pathologic dx not made", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1551.2", "GAS CEA", "gasCea", "SET_OF_CODES", "GAS1", "59", "", List.of("1:Used in pathologic evaluation", "2:Not used", "8:NA, pathologic dx not made", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1551.3", "GAS CA125", "gasCa125", "SET_OF_CODES", "GAS1", "60", "", List.of("1:Used in pathologic evaluation", "2:Not used", "8:NA, pathologic dx not made", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1551.4", "GAS OTHER MOLECULAR MARKER", "gasOtherMolecularMarker", "SET_OF_CODES", "GAS1", "61", "", List.of("1:Used in pathologic evaluation", "2:Not used", "8:NA, pathologic dx not made", "9:Not documented if used"), false));
    list.add(new FileManDD.FieldSpec("1552", "GAS MITOTIC RATE", "gasMitoticRate", "SET_OF_CODES", "GAS1", "62", "", List.of("1:< or equal to 2/10 HPF", "2:> 2 and < 5/10 HPF", "3:Equal to or > 5/10 HPF", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1553", "GAS TUMOR NECROSIS", "gasTumorNecrosis", "SET_OF_CODES", "GAS1", "63", "", List.of("1:Frequent, larger areas", "2:Few small areas (rare/scattered)", "3:No tumor cell necrosis", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554", "GAS FLOW CYTOMETRY/FRESH TISS", "gasFlowCytometryFreshTiss", "SET_OF_CODES", "GAS1", "64", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554.1", "GAS IMMUNOHISTOCHEM/FROZEN TIS", "gasImmunohistochemFrozenTis", "SET_OF_CODES", "GAS1", "65", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554.2", "GAS IMMUNOHISTOCHEM/PARAFFIN", "gasImmunohistochemParaffin", "SET_OF_CODES", "GAS1", "66", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554.3", "GAS MOLECULAR GENETICS", "gasMolecularGenetics", "SET_OF_CODES", "GAS1", "67", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554.4", "GAS POLYMERASE CHAIN REACTION", "gasPolymeraseChainReaction", "SET_OF_CODES", "GAS1", "68", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1554.5", "GAS SOUTHERN BLOT TECHNIQUE", "gasSouthernBlotTechnique", "SET_OF_CODES", "GAS1", "69", "", List.of("1:Used", "2:Not used", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1555", "GAS ANN ARBOR STAGING", "gasAnnArborStaging", "SET_OF_CODES", "GAS1", "70", "", List.of("1:Stage IE (stomach)", "2:Stage IIEi (stomach/perigastric ln)", "3:Stage IIEii (stomach/periaortic ln)", "4:Stage III (spleen tumor)", "5:Stage IV (distant/liver/bone marrow)", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1556", "GAS ADHERENCE OF RESECTED PRIM", "gasAdherenceOfResectedPrim", "SET_OF_CODES", "GAS1", "71", "", List.of("1:No tumor adherence", "2:Tumor adherence lysed w/o resection", "3:Tumor adherence, adj organ resected en bloc", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1557", "GAS MARGIN STAT OF RESECT PRIM", "gasMarginStatOfResectPrim", "SET_OF_CODES", "GAS1", "72", "", List.of("1:Negative proximal and distal", "2:Positive proximal, negative distal", "3:Negative proximal, positive distal", "4:Positive proximal and distal", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1558", "GAS PROXIMAL MARGIN", "gasProximalMargin", "STRING", "GAS1", "73", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1558.1", "GAS DISTAL MARGIN", "gasDistalMargin", "STRING", "GAS1", "74", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1559", "GAS SPLEEN", "gasSpleen", "SET_OF_CODES", "GAS2", "1", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.1", "GAS TRANSVERSE COLON", "gasTransverseColon", "SET_OF_CODES", "GAS2", "2", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.2", "GAS LIVER", "gasLiver2", "SET_OF_CODES", "GAS2", "3", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.3", "GAS DIAPHRAGM", "gasDiaphragm", "SET_OF_CODES", "GAS2", "4", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.4", "GAS PANCREAS", "gasPancreas", "SET_OF_CODES", "GAS2", "5", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
  }

  private static void addFields_165_5_20(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1559.5", "GAS ABDOMINAL WALL", "gasAbdominalWall", "SET_OF_CODES", "GAS2", "6", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.6", "GAS ADRENAL GLAND", "gasAdrenalGland", "SET_OF_CODES", "GAS2", "7", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.7", "GAS KIDNEY", "gasKidney", "SET_OF_CODES", "GAS2", "8", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.8", "GAS SMALL INTESTINE", "gasSmallIntestine", "SET_OF_CODES", "GAS2", "9", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1559.9", "GAS RETROPERITONEUM", "gasRetroperitoneum", "SET_OF_CODES", "GAS2", "10", "", List.of("1:Resected, tumor adherence", "2:Resected, no tumor adherence", "3:Not resected, tumor adherence", "4:Not resected, no tumor adherence", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1560", "GAS PERIGASTRIC LYMPH NODES", "gasPerigastricLymphNodes", "SET_OF_CODES", "GAS2", "11", "", List.of("2:Resected", "4:Not resected", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1560.1", "GAS COMMON HEPATIC LYMPH NODES", "gasCommonHepaticLymphNodes", "SET_OF_CODES", "GAS2", "12", "", List.of("2:Resected", "4:Not resected", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1560.2", "GAS CELIAC LYMPH NODES", "gasCeliacLymphNodes", "SET_OF_CODES", "GAS2", "13", "", List.of("2:Resected", "4:Not resected", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1560.3", "GAS SPLENIC LYMPH NODES", "gasSplenicLymphNodes", "SET_OF_CODES", "GAS2", "14", "", List.of("2:Resected", "4:Not resected", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1560.4", "GAS OTHER INTRA-ABDOMINAL NDES", "gasOtherIntraAbdominalNdes", "SET_OF_CODES", "GAS2", "15", "", List.of("2:Resected", "4:Not resected", "9:Extent of resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1561", "GAS GROSSLY INVOLVED REG LN", "gasGrosslyInvolvedRegLn", "SET_OF_CODES", "GAS2", "16", "", List.of("1:Resected", "2:Not resected", "9:Resection not documented"), false));
    list.add(new FileManDD.FieldSpec("1562", "GAS HCT VAL BEFORE TRANSFUSION", "gasHctValBeforeTransfusion", "NUMBER", "GAS2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1563", "GAS TOTAL OPERATIVE BLOOD REPL", "gasTotalOperativeBloodRepl", "STRING", "GAS2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1564", "GAS INTRA/PERI-OPERATIVE DEATH", "gasIntraPeriOperativeDeath", "SET_OF_CODES", "GAS2", "19", "", List.of("1:Pt died intra-operatively", "2:Pt died w/i 30 days while hospitalized", "3:Pt died > 30 days while hospitalized", "4:Pt died w/i 30 days/discharged", "5:Pt alive and discharged 30 days following", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565", "GAS ANASTOMATIC LEAK", "gasAnastomaticLeak", "SET_OF_CODES", "GAS2", "20", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.1", "GAS STUMP LEAK", "gasStumpLeak", "SET_OF_CODES", "GAS2", "21", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.2", "GAS BLEEDING", "gasBleeding", "SET_OF_CODES", "GAS2", "22", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.3", "GAS WOUND INFECTION", "gasWoundInfection", "SET_OF_CODES", "GAS2", "23", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.4", "GAS SEPSIS", "gasSepsis", "SET_OF_CODES", "GAS2", "24", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.5", "GAS PANCREATITIS", "gasPancreatitis", "SET_OF_CODES", "GAS2", "25", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.6", "GAS DEAD BOWEL", "gasDeadBowel", "SET_OF_CODES", "GAS2", "26", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1565.7", "GAS OTHER COMPLICATIONS", "gasOtherComplications", "SET_OF_CODES", "GAS2", "27", "", List.of("1:Caused re-operation", "2:Did not cause re-operation", "3:Did not occur", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1566", "GAS DATE OF SURGICAL DISCHARGE", "gasDateOfSurgicalDischarge", "DATE_FM", "GAS2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1567", "GAS INTRA-OPERATIVE RADIATION", "gasIntraOperativeRadiation", "STRING", "GAS2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1568", "GAS CONCURRENT CHEMOTHERAPY", "gasConcurrentChemotherapy", "SET_OF_CODES", "GAS2", "30", "", List.of("1:Chemo concurrent with radiation", "2:Chemo not concurrent with radiation", "8:No chemo/unknown if chemo administered", "9:Timing of chemo not documented"), false));
    list.add(new FileManDD.FieldSpec("1569", "GAS INTRAPERITONEAL CMX", "gasIntraperitonealCmx", "SET_OF_CODES", "GAS2", "31", "", List.of("1:Catheter, mitoycin", "2:Catheter, 5-fluorouracil", "3:Catheter, other", "4:Portal vein, mitomycin", "5:Portal vein, 5-fluorouracil", "6:Portal vein, other", "8:Administered, method not documented", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1570", "GAS ADMIN OF INTERFERON", "gasAdminOfInterferon", "SET_OF_CODES", "GAS2", "32", "", List.of("1:Administered", "2:Not administered", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1571", "GAS CO-MORBID CONDITION 1", "gasCoMorbidCondition1", "POINTER", "GAS2", "33", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1571.1", "GAS CO-MORBID CONDITION 2", "gasCoMorbidCondition2", "POINTER", "GAS2", "34", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1571.2", "GAS CO-MORBID CONDITION 3", "gasCoMorbidCondition3", "POINTER", "GAS2", "35", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1571.3", "GAS CO-MORBID CONDITION 4", "gasCoMorbidCondition4", "POINTER", "GAS2", "36", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1571.4", "GAS CO-MORBID CONDITION 5", "gasCoMorbidCondition5", "POINTER", "GAS2", "37", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1571.5", "GAS CO-MORBID CONDITION 6", "gasCoMorbidCondition6", "POINTER", "GAS2", "38", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1572", "GAS DURATION OF TOBACCO USE", "gasDurationOfTobaccoUse", "STRING", "GAS2", "39", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1573", "GAS PERSONAL HIST OTH MALIG", "gasPersonalHistOthMalig", "POINTER", "GAS2", "40", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("1574", "GAS WEIGHT LOSS", "gasWeightLoss", "SET_OF_CODES", "GAS2", "41", "", List.of("1:Present", "2:Not present", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1575", "GAS BOOST DOSE (cGy)", "gasBoostDoseCgy", "STRING", "GAS2", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1576", "GAS CHEMOTHERAPEUTIC AGENT #1", "gasChemotherapeuticAgent1", "POINTER", "GAS2", "43", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1576.1", "GAS CHEMOTHERAPEUTIC AGENT #2", "gasChemotherapeuticAgent2", "POINTER", "GAS2", "44", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1576.2", "GAS CHEMOTHERAPEUTIC AGENT #3", "gasChemotherapeuticAgent3", "POINTER", "GAS2", "45", "164.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("1577", "GAS CHEMOTHERAPEUTIC TOXICITY", "gasChemotherapeuticToxicity", "SET_OF_CODES", "GAS2", "46", "", List.of("1:Chemo discontinued due to toxicity", "2:No chemo toxicity", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("1578", "GAS CHEMOTHERAPY/SURG SEQUENCE", "gasChemotherapySurgSequence", "SET_OF_CODES", "GAS2", "47", "", List.of("1:Chemo administered, no surgery", "2:Chemo administered before surgery", "3:Chemo administered after surgery", "4:Chemo administered before and after surgery", "9:Chemo and surgery administered, seq unk"), false));
    list.add(new FileManDD.FieldSpec("1579", "GAS COMPLICATION #1", "gasComplication1", "POINTER", "GAS2", "48", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1579.1", "GAS COMPLICATION #2", "gasComplication2", "POINTER", "GAS2", "49", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1579.2", "GAS COMPLICATION #3", "gasComplication3", "POINTER", "GAS2", "50", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1579.3", "GAS COMPLICATION #4", "gasComplication4", "POINTER", "GAS2", "51", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1579.4", "GAS COMPLICATION #5", "gasComplication5", "POINTER", "GAS2", "52", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1764", "SUMMARY STAGE 2018", "summaryStage2018", "SET_OF_CODES", "EOD", "4", "", List.of("0:In situ", "1:Localized only", "2:Regional by direct extension only", "3:Regional lymph nodes only", "4:Regional BOTH direct ext and LN", "7:Distant site(s)/node(s) involved", "8:Benign/Borderline", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("1772", "EOD PRIMARY TUMOR", "eodPrimaryTumor", "NUMBER", "EOD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1774", "EOD REGIONAL NODES", "eodRegionalNodes", "NUMBER", "EOD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1776", "EOD METS", "eodMets", "NUMBER", "EOD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2000", "DIVISION", "division", "POINTER", "DIV", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3000", "CLASS OF CASE CONVERSION FLAG", "classOfCaseConversionFlag", "SET_OF_CODES", "CONV", "1", "", List.of("1:Converted"), false));
    list.add(new FileManDD.FieldSpec("3001", "STATE AT DX CONVERSION FLAG", "stateAtDxConversionFlag", "SET_OF_CODES", "CONV", "2", "", List.of("1:Converted"), false));
    list.add(new FileManDD.FieldSpec("3700", "SEER SSF1-HPV STATUS", "seerSsf1HpvStatus", "POINTER", "SSD4", "33", "167.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("3800", "SCHEMA ID", "schemaId", "STRING", "SSD1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3800.1", "SCHEMA ID DESCRIPTION", "schemaIdDescription", "STRING", "SSD5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3801", "CHROMOSOME 1P: (LOH)", "chromosome1pLoh", "SET_OF_CODES", "SSD1", "2", "", List.of("0:LOH not identified/not present", "1:LOH identified/present", "6:Benign or borderline tumor", "7:Test ordered, results not in chart", "8:Not applicable", "9:Not documented in patient record"), false));
    list.add(new FileManDD.FieldSpec("3802", "CHROMOSOME 19Q: (LOH)", "chromosome19qLoh", "SET_OF_CODES", "SSD1", "3", "", List.of("0:LOH not identified/not present", "1:LOH present", "6:Benign or borderline tumor", "7:Test ordered, results not in chart", "8:Not applicable", "9:Not documented in patient record"), false));
    list.add(new FileManDD.FieldSpec("3803", "ADENOID CYSTIC BASALOID PTTRN", "adenoidCysticBasaloidPttrn", "STRING", "SSD1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3804", "ADENOPATHY", "adenopathy", "SET_OF_CODES", "SSD1", "5", "", List.of("0:Adenopathy not identified/not present", "1:Adenopathy present", "5:NA, site not C421", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3805", "AFP POST-ORCHIECTOMY LAB VAL", "afpPostOrchiectomyLabVal", "STRING", "SSD1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3806", "AFP POST-ORCHIECTOMY RANGE", "afpPostOrchiectomyRange", "SET_OF_CODES", "SSD1", "7", "", List.of("0:Within normal limits", "1:Above normal & <1000ng/mL", "2:1000-10000ng/mL", "3:>10000ng/mL", "4:AFP stated to be elevated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3807", "AFP PRE-ORCHIECTOMY LAB VALUE", "afpPreOrchiectomyLabValue", "STRING", "SSD1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3808", "AFP PRE-ORCHIECTOMY RANGE", "afpPreOrchiectomyRange", "SET_OF_CODES", "SSD1", "9", "", List.of("0:Within normal limits", "1:Above normal & <1000ng/mL", "2:1000-10000ng/mL", "3:>10000ng/mL", "4:AFP stated to be elevated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3809", "AFP PRETREATMENT INTERPRET", "afpPretreatmentInterpret", "SET_OF_CODES", "SSD1", "10", "", List.of("0:Within normal limits", "1:Positive/elevated", "2:Borderline", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3810", "AFP PRETREATMENT LAB VALUE", "afpPretreatmentLabValue", "STRING", "SSD1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3811", "ANEMIA", "anemia", "SET_OF_CODES", "SSD1", "12", "", List.of("0:Anemia not present, Hgb GT or equal 11.0 g/dL", "1:Anemia present, Hgb<11.0 g/dL", "5:NA, site not C421", "6:Lab value unk, physician states pt is anemic", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3812", "B SYMPTOMS", "bSymptoms", "SET_OF_CODES", "SSD1", "13", "", List.of("0:No B symptoms (asymptomatic)", "1:Any B symptom(s)", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3813", "BILIRUBIN PRE TOTAL LAB VALUE", "bilirubinPreTotalLabValue", "STRING", "SSD1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3814", "BILIRUBIN PRETREATMENT UNIT", "bilirubinPretreatmentUnit", "SET_OF_CODES", "SSD1", "15", "", List.of("1:Milligrams per deciliter (mg/dL)", "2:Micromoles/liter (umol/L)", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3815", "BONE INVASION", "boneInvasion", "SET_OF_CODES", "SSD1", "16", "", List.of("0:Bone invasion not present/not identified on imaging", "1:Bone invasion present/identified on imaging", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3816", "BRAIN MOLECULAR MARKERS", "brainMolecularMarkers", "POINTER", "SSD1", "17", "167.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3817", "BRESLOW TUMOR THICKNESS", "breslowTumorThickness", "STRING", "SSD1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3818", "CA-125 PRETREATMENT INTER", "ca125PretreatmentInter", "SET_OF_CODES", "SSD1", "19", "", List.of("0:Negative/normal", "1:Positive/elevated", "2:Stated as borderline", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3819", "CEA PRETREATMENT INTER", "ceaPretreatmentInter", "SET_OF_CODES", "SSD1", "20", "", List.of("0:CEA negative/normal", "1:CEA positive/elevated", "2:Borderline", "3:Undetermined if positive or negative", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3820", "CEA PRETREATMENT LAB VALUE", "ceaPretreatmentLabValue", "STRING", "SSD1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3821", "CHROMOSOME 3 STATUS", "chromosome3Status", "SET_OF_CODES", "SSD1", "22", "", List.of("0:No loss of chromosome 3", "1:Partial loss of chromosome 3", "2:Complete loss of chromosome 3", "3:Loss of chromosome 3, NOS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3822", "CHROMOSOME 8Q STATUS", "chromosome8qStatus", "SET_OF_CODES", "SSD1", "23", "", List.of("0:No gain in chromosome 8q", "1:Gain in chromosome 8q", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3823", "CIRCUMFERENTIAL RESECT MARGIN", "circumferentialResectMargin", "STRING", "SSD1", "24", "", List.of(), false));
  }

  private static void addFields_165_5_21(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("3824", "CREATININE PRETREAT LAB VALUE", "creatininePretreatLabValue", "STRING", "SSD1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3825", "CREATININE PRETREAT UNIT", "creatininePretreatUnit", "SET_OF_CODES", "SSD1", "26", "", List.of("1:Milligrams/deciliter", "2:Micromoles/liter", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3826", "ER PERCENT POSITIVE", "erPercentPositive", "STRING", "SSD1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3827", "ER SUMMARY", "erSummary", "SET_OF_CODES", "SSD1", "28", "", List.of("0:ER negative", "1:ER positive", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3828", "ER ALLRED SCORE", "erAllredScore", "STRING", "SSD1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3829", "ESOPHAGUS EGJ TUMOR EPICENTER", "esophagusEgjTumorEpicenter", "SET_OF_CODES", "SSD1", "30", "", List.of("0:U - Upper", "1:M - Middle", "2:L - Lower", "9:X - Esophagus, NOS"), false));
    list.add(new FileManDD.FieldSpec("3830", "ENE CLIN (NON-HEAD AND NECK)", "eneClinNonHeadAndNeck", "SET_OF_CODES", "SSD1", "31", "", List.of("0:ENE not present/not identified", "1:ENE present based on exam or imaging", "2:ENE present based on microscopic confirmation", "7:No LN involvement", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3831", "ENE HEAD AND NECK CLINICAL", "eneHeadAndNeckClinical", "SET_OF_CODES", "SSD1", "32", "", List.of("0:ENE not present/not identified", "1:ENE present based on physical exam", "2:ENE present based on microscopic confirmation", "4:ENE present, UNK", "7:No LN inv", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3832", "ENE HEAD AND NECK PATHOLOGICAL", "eneHeadAndNeckPathological", "STRING", "SSD1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3833", "ENE PATH (NON-HEAD AND NECK)", "enePathNonHeadAndNeck", "SET_OF_CODES", "SSD1", "34", "", List.of("0:ENE not present/not identified", "1:ENE present from surgical resection", "7:No LN involvement from surgical resection", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3834", "EXTRAVASCULAR MATRIX PATTERNS", "extravascularMatrixPatterns", "SET_OF_CODES", "SSD1", "35", "", List.of("0:Extravascular matrix pattern not present/not identified", "1:Extravascular matrix pattern present/identified", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3835", "FIBROSIS SCORE", "fibrosisScore", "SET_OF_CODES", "SSD2", "1", "", List.of("0:Ishak fibrosis score 0-4", "1:Ishak fibrosis score 5-6", "7:Clinical statement of advanced/severe fibrosis or cirrhosis", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3836", "FIGO STAGE", "figoStage", "STRING", "SSD2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3837", "GESTATIONAL TROPHOBLASTIC", "gestationalTrophoblastic", "STRING", "SSD2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3838", "GLEASON PATTERNS CLINICAL", "gleasonPatternsClinical", "POINTER", "SSD2", "4", "167.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3839", "GLEASON PATTERNS PATHOLOGICAL", "gleasonPatternsPathological", "POINTER", "SSD2", "5", "167.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3840", "GLEASON SCORE CLINICAL", "gleasonScoreClinical", "SET_OF_CODES", "SSD2", "6", "", List.of("02:Gleason 2", "03:Gleason 3", "04:Gleason 4", "05:Gleason 5", "06:Gleason 6", "07:Gleason 7", "08:Gleason 8", "09:Gleason 9", "10:Gleason 10", "X7:No needle core biopsy/TURP performed", "X8:N/A", "X9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3841", "GLEASON SCORE PATHOLOGICAL", "gleasonScorePathological", "SET_OF_CODES", "SSD2", "7", "", List.of("02:Gleason 2", "03:Gleason 3", "04:Gleason 4", "05:Gleason 5", "06:Gleason 6", "07:Gleason 7", "08:Gleason 8", "09:Gleason 9", "10:Gleason 10", "X7:No prostatectomy done", "X8:N/A", "X9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3842", "GLEASON TERTIARY PATTERN", "gleasonTertiaryPattern", "SET_OF_CODES", "SSD2", "8", "", List.of("10:Tertiary pattern 1", "20:Tertiary pattern 2", "30:Tertiary pattern 3", "40:Tertiary pattern 4", "50:Tertiary pattern 5", "X7:No prostatectomy/autopsy performed", "X8:N/A", "X9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3846", "HCG POST-ORCHIECTOMY LAB VALUE", "hcgPostOrchiectomyLabValue", "STRING", "SSD2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3847", "HCG POST-ORCHIECTOMY RANGE", "hcgPostOrchiectomyRange", "SET_OF_CODES", "SSD2", "13", "", List.of("0:Within normal limits", "1:Above normal and <5000mlU", "2:5000-50000mlU", "3:>50000mlU", "4:Stated to be elevated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3848", "HCG PRE-ORCHIECTOMY LAB VALUE", "hcgPreOrchiectomyLabValue", "STRING", "SSD2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3849", "HCG PRE-ORCHIECTOMY RANGE", "hcgPreOrchiectomyRange", "SET_OF_CODES", "SSD2", "15", "", List.of("0:Within normal limits", "1:Above normal and <5000mlU", "2:5000-50000mlU", "3:>50000mlU", "4:Stated to be elevated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3850", "HER2 IHC SUMMARY", "her2IhcSummary", "SET_OF_CODES", "SSD2", "16", "", List.of("0:Negative (Score 0)", "1:Negative (Score 1+)", "2:Equivocal (Score 2+)", "3:Positive (Score 3+)", "4:Stated as negative, but score not stated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3851", "HER2 ISH DUAL PROBE COPY NUM", "her2IshDualProbeCopyNum", "STRING", "SSD2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3852", "HER2 ISH DUAL PROBE RATIO", "her2IshDualProbeRatio", "STRING", "SSD2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3853", "HER2 ISH SINGLE PROBE COPY NUM", "her2IshSingleProbeCopyNum", "STRING", "SSD2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3854", "HER2 ISH SUMMARY", "her2IshSummary", "SET_OF_CODES", "SSD2", "20", "", List.of("0:Negative [not amplified]", "2:Equivocal", "3:Positive [amplified]", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3855", "HER2 OVERALL SUMMARY", "her2OverallSummary", "SET_OF_CODES", "SSD2", "21", "", List.of("0:HER2 negative, equivocal", "1:HER2 positive", "7:Test ordered, results not in chart", "8:NA", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3856", "HERITABLE TRAIT", "heritableTrait", "SET_OF_CODES", "SSD2", "22", "", List.of("0:H0-Normal RB1 alleles", "1:H1-RB1 gene mutation", "7:Test ordered, results not in chart", "9:HX-Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3857", "HIGH RISK CYTOGENETICS", "highRiskCytogenetics", "SET_OF_CODES", "SSD2", "23", "", List.of("0:High-risk cytogenetics not identified/not present", "1:High-risk cytogenetics present", "5:Schema Discriminator 1 coded to 1 or 9", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3858", "HIGH RISK HISTOLOGIC FEATURES", "highRiskHistologicFeatures", "SET_OF_CODES", "SSD2", "24", "", List.of("0:No high risk features", "1:Desmoplasia", "2:Poor differentiation (grade 3)", "3:Sarcomatoid differentiation", "4:Undifferentiated (grade 4)", "5:Multiple features", "6:Histologic features NOS", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3859", "HIV STATUS", "hivStatus", "SET_OF_CODES", "SSD2", "25", "", List.of("0:Not associated with HIV/AIDS", "1:Associated with HIV/AIDS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3860", "INR PROTHROMBIN TIME", "inrProthrombinTime", "STRING", "SSD2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3861", "IPSILATERANL ADRENAL GLAND INV", "ipsilateranlAdrenalGlandInv", "SET_OF_CODES", "SSD2", "27", "", List.of("0:Not present/not identified", "1:Direct involvement (contiguous involvement)", "2:Separate nodule (noncontiguous involvement)", "3:Combo of 1-2", "4:Involvement, unk if direct or separate", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3862", "JAK2", "jak2", "SET_OF_CODES", "SSD2", "28", "", List.of("0:Stated as negative", "1:Positive for mutation V617F w or w/o other", "2:Positive for exon 12", "3:Positive for oth spec mutation", "4:Positive for more than 1 other than V617F", "5:Positive NOS", "7:Results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3863", "KI-67", "ki67", "STRING", "SSD2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3864", "INVASION BEYOND CAPSULE", "invasionBeyondCapsule", "SET_OF_CODES", "SSD2", "30", "", List.of("0:Invasion beyond capsule not identified", "1:Perinephric (beyond renal capsule) fat or tissue", "2:Renal sinus", "3:Gerota's fascia", "4:Any combo of codes 1-3", "5:Invasion beyond capsule, NOS", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3865", "KIT GENE IMMUNOHISTOCHEMISTRY", "kitGeneImmunohistochemistry", "SET_OF_CODES", "SSD2", "31", "", List.of("0:KIT negative,normal-within normal limits", "1:KIT positive", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3866", "KRAS", "kras", "SET_OF_CODES", "SSD2", "32", "", List.of("0:Normal (wild type)", "1:Abnormal in codons 12,13 and or 61", "2:Abnormal in codon 146 only", "3:Abnormal but not in codons 12,13,61 or 146", "4:Abnormal NOS, codon not specified", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3867", "LDH POST-ORCHIECTOMY RANGE", "ldhPostOrchiectomyRange", "SET_OF_CODES", "SSD2", "33", "", List.of("0:Within normal limits", "1:Less than 1.5xN", "2:1.5 to 10xN", "3:Greater than 10xN", "4:LDH range stated to be elevated", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3868", "LDH PRE-ORCHIECTOMY RANGE", "ldhPreOrchiectomyRange", "SET_OF_CODES", "SSD2", "34", "", List.of("0:Within normal limits", "1:Less than 1.5xN", "2:1.5 to 10xN", "3:Greater than 10xN", "4:LDH range stated to be elevated", "7:Test ordered", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3869", "LDH LEVEL", "ldhLevel", "SET_OF_CODES", "SSD2", "35", "", List.of("0:Normal LDH level", "1:Above normal LDH level - High", "5:Schema Discriminator 1 coded to 1 or 9", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3870", "LDH UPPER LIMITS OF NORMAL", "ldhUpperLimitsOfNormal", "STRING", "SSD2", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3871", "LN ASSESS METH FEMORAL-INGUIN", "lnAssessMethFemoralInguin", "SET_OF_CODES", "SSD3", "1", "", List.of("0:Radiography, imaging", "1:Incisional biopsy, fine needle aspiration (FNA)", "2:Lymphadenectomy", "7:Regional LN(s) assessed, unknown assessment method", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3872", "LN ASSESS METHOD PARA-AORTIC", "lnAssessMethodParaAortic", "SET_OF_CODES", "SSD3", "2", "", List.of("0:Radiography, imaging", "1:Incisional biopsy, fine needle aspiration (FNA)", "2:Lymphadenectomy", "7:Regional LN(s) assessed, unknown assessment method", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3873", "LN ASSESSMENT METHOD PELVIC", "lnAssessmentMethodPelvic", "SET_OF_CODES", "SSD3", "3", "", List.of("0:Radiography, imaging", "1:Incisional biopsy, fine needle aspiration (FNA)", "2:Lymphadenectomy", "7:Regional LN(s) assessed, unknown assessment method", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3874", "LN DISTANT ASSESSMENT METHOD", "lnDistantAssessmentMethod", "SET_OF_CODES", "SSD3", "4", "", List.of("0:Radiography, imaging", "1:Incisional biopsy, fine needle aspiration (FNA)", "2:Lymphadenectomy", "7:Distant LN(s) assessed, unknown assessment method", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3875", "LN DISTANT MEDIASTINAL,SCALENE", "lnDistantMediastinalScalene", "SET_OF_CODES", "SSD3", "5", "", List.of("0:Negative mediastinal and scalene lymph nodes", "1:Positive mediastinal lymph nodes", "2:Positive scalene lymph nodes", "3:Positive mediastinal and scalene lymph nodes", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3876", "LN HEAD & NECK LEVELS I-III", "lnHeadNeckLevelsIIii", "SET_OF_CODES", "SSD3", "6", "", List.of("0:No inv of Levels I,II or III", "1:Level I", "2:Level II", "3:Level III", "4:Level I & II", "5:Level I & III", "6:Level II & III", "7:Levels I,II and III", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3877", "LN HEAD & NECK LEVELS IV-V", "lnHeadNeckLevelsIvV", "SET_OF_CODES", "SSD3", "7", "", List.of("0:No inv of Levels IV or V", "1:Level IV", "2:Level V", "3:Levels IV & V", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3878", "LN HEAD & NECK LEVELS VI-VII", "lnHeadNeckLevelsViVii", "SET_OF_CODES", "SSD3", "8", "", List.of("0:No inv in Levels VI or VII", "1:Level VI", "2:Level VII", "3:Levels VI and VII", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3879", "LN HEAD AND NECK OTHER", "lnHeadAndNeckOther", "SET_OF_CODES", "SSD3", "9", "", List.of("0:No inv other head & neck LN regions", "1:Buccinator LN(s)", "2:Parapharyngeal LN(s)", "3:Periparotid & intraparotid LN(s)", "4:Preauricular LN(s)", "5:Retropharyngeal LN(s)", "6:Suboccipital", "7:Any combo 1-6", "8:N/A", "9:Not"), false));
    list.add(new FileManDD.FieldSpec("3880", "LN ISOLATED TUMOR CELLS (ITC)", "lnIsolatedTumorCellsItc", "SET_OF_CODES", "SSD3", "10", "", List.of("0:Regional lymph nodes negative for ITCs", "1:Regional lymph nodes positive", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3881", "LN LATERALITY", "lnLaterality", "SET_OF_CODES", "SSD3", "11", "", List.of("0:No regional lymph node involvement", "1:Unilateral", "2:Bilateral", "3:Laterality unknown", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3882", "LN POSITIVE AXILLARY LVL I-II", "lnPositiveAxillaryLvlIIi", "STRING", "SSD3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3883", "LN SIZE", "lnSize", "STRING", "SSD3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3884", "LN STATUS FEM-ING,PAR-AOR,PLV", "lnStatusFemIngParAorPlv", "POINTER", "SSD3", "14", "167.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("3885", "LYMPHOCYTOSIS", "lymphocytosis", "SET_OF_CODES", "SSD3", "15", "", List.of("0:Not present, count LT or EQ 5000", "1:Present, count > 5000", "5:NA, not C421", "6:Lab value unk, physician states lymphocytosis present", "7:Test ordered, results not in chart", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3886", "MAJOR VEIN INVOLVEMENT", "majorVeinInvolvement", "SET_OF_CODES", "SSD3", "16", "", List.of("0:Not present or not identified", "1:Renal vein or its segmental branches", "2:Inferior vena cava (IVC)", "3:Major vein invasion, NOS", "4:Any combination of codes 1-3", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3887", "MEASURED BASAL DIAMETER", "measuredBasalDiameter", "STRING", "SSD3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3888", "MEASURED THICKNESS", "measuredThickness", "STRING", "SSD3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3889", "METHYLATION OF MGMT", "methylationOfMgmt", "SET_OF_CODES", "SSD3", "19", "", List.of("0:Absent or not present, unmethylated MGMT", "1:Present, low level", "2:Present, high level", "3:Present, level unspecified", "6:Benign or borderline tumor", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3890", "MICROSATELLITE INSTABILITY", "microsatelliteInstability", "SET_OF_CODES", "SSD3", "20", "", List.of("0:Microsatellite instability (MSI) stable, microsatellite stable (MSS), negative NOS", "1:MSI unstable low (MSI-L)", "2:MSI unstable high (MSI-H)", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3891", "MICROVASCULAR DENSITY", "microvascularDensity", "STRING", "SSD3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3892", "MITOTIC COUNT UVEAL MELANOMA", "mitoticCountUvealMelanoma", "STRING", "SSD3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3893", "MITOTIC RATE MELANOMA", "mitoticRateMelanoma", "STRING", "SSD3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3894", "MULTIGENE SIGNATURE METHOD", "multigeneSignatureMethod", "SET_OF_CODES", "SSD3", "24", "", List.of("1:Mammaprint", "2:PAM50 (Prosigna)", "3:Breast Cancer Index", "4:EndoPredict", "5:Test performed, type of test unknown", "6:Multiple tests, any test in codes 1-4", "7:Test ordered", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3895", "MULTIGENE SIGNATURE RESULTS", "multigeneSignatureResults", "STRING", "SSD3", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3896", "NCCN IPI", "nccnIpi", "STRING", "SSD3", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3897", "NUMBER OF CORES EXAMINED", "numberOfCoresExamined", "STRING", "SSD3", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3898", "NUMBER OF CORES POSITIVE", "numberOfCoresPositive", "STRING", "SSD3", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3899", "NUM OF EXAMINED PARA-AORTIC", "numOfExaminedParaAortic", "STRING", "SSD3", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3900", "NUM OF EXAMINED PELVIC NODES", "numOfExaminedPelvicNodes", "STRING", "SSD3", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3901", "NUM OF POS PARA-AORTIC NODES", "numOfPosParaAorticNodes", "STRING", "SSD3", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3902", "NUM OF POSITIVE PELVIC NODES", "numOfPositivePelvicNodes", "STRING", "SSD3", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3903", "ONCOTYPE DX RECUR SCORE-DCIS", "oncotypeDxRecurScoreDcis", "STRING", "SSD3", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3904", "ONCOTYPE DX REC SCORE-INVASIVE", "oncotypeDxRecScoreInvasive", "STRING", "SSD3", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3905", "ONCOTYPE DX RISK LEVEL-DCIS", "oncotypeDxRiskLevelDcis", "SET_OF_CODES", "SSD4", "1", "", List.of("0:Low risk", "1:Intermediate risk", "2:High risk", "6:Not applicable, invasive case", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3906", "ONCOTYPE DX RISK LEVEL-INVAS", "oncotypeDxRiskLevelInvas", "SET_OF_CODES", "SSD4", "2", "", List.of("0:Low risk", "1:Intermediate risk", "2:High risk", "6:Not applicable, DCIS case", "7:Test done, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
  }

  private static void addFields_165_5_22(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("3907", "ORGANOMEGALY", "organomegaly", "SET_OF_CODES", "SSD4", "3", "", List.of("0:Organomegaly of liver and/or spleen not present", "1:Organomegaly of liver and/or spleen present", "5:NA, site not C421", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3908", "PERCENT NECROSIS PST NEOADJVNT", "percentNecrosisPstNeoadjvnt", "STRING", "SSD4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3909", "PERINEURAL INVASION 2018", "perineuralInvasion2018", "SET_OF_CODES", "SSD4", "5", "", List.of("0:Perineural invasion not identified/not present", "1:Perineural invasion identified/present", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3910", "PERIPHERAL BLOOD INVOLV 2018", "peripheralBloodInvolv2018", "POINTER", "SSD4", "6", "167.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3911", "PERITONEAL CYTOLOGY", "peritonealCytology", "SET_OF_CODES", "SSD4", "7", "", List.of("0:Negative for malignancy", "1:Atypical and/or suspicious", "2:Malignant (positive for malignancy)", "3:Unsatisfactory/nondiagnostic", "7:Test order, results not in chart", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3913", "PLEURAL EFFUSION", "pleuralEffusion", "SET_OF_CODES", "SSD4", "8", "", List.of("0:Not identified/not present", "1:Present, non-malignant (negative)", "2:Present, malignant (positive)", "3:Atypical mesothelial cells", "4:Pleural effusion, NOS", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3914", "PR PERCENT POSITIVE", "prPercentPositive", "STRING", "SSD4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3915", "PR SUMMARY", "prSummary", "SET_OF_CODES", "SSD4", "10", "", List.of("0:PR negative", "1:PR positive", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3916", "PR ALLRED SCORE", "prAllredScore", "STRING", "SSD4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3917", "PRIMARY SCLEROSING CHOLANGITIS", "primarySclerosingCholangitis", "SET_OF_CODES", "SSD4", "12", "", List.of("0:PSC not identified/not present", "1:PSC present", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3918", "PROFOUND IMMUNE SUPPRESSION", "profoundImmuneSuppression", "SET_OF_CODES", "SSD4", "13", "", List.of("0:No immune suppression identified", "1:HIV/AIDS", "2:Solid organ transplant recipient", "3:Chronic lymphocytic leukemia", "4:Non-Hodgkin lymphoma", "5:Multiple", "6:Profound", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3919", "PROSTATE PATHOLOGICAL EXT", "prostatePathologicalExt", "STRING", "SSD4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3920", "PSA LAB VALUE", "psaLabValue", "STRING", "SSD4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3921", "RESIDUAL TUM VOL PST CYTO", "residualTumVolPstCyto", "POINTER", "SSD4", "16", "167.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3922", "RESPONSE TO NEOADJUVANT THERA", "responseToNeoadjuvantThera", "SET_OF_CODES", "SSD4", "17", "", List.of("0:Neoadjuvant therapy not given", "1:Complete response (CR)", "2:Partial response (PR)", "3:Response to treatment, but not noted if complete or partial", "4:No response (NR)", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3923", "S CATEGORY CLINICAL", "sCategoryClinical", "SET_OF_CODES", "SSD4", "18", "", List.of("0:S0", "1:S1", "2:S2", "3:S3", "9:SX"), false));
    list.add(new FileManDD.FieldSpec("3924", "S CATEGORY PATHOLOGICAL", "sCategoryPathological", "SET_OF_CODES", "SSD4", "19", "", List.of("0:S0", "1:S1", "2:S2", "3:S3", "9:SX"), false));
    list.add(new FileManDD.FieldSpec("3925", "SARCOMATOID FEATURES", "sarcomatoidFeatures", "STRING", "SSD4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3926", "SCHEMA DISCRIMINATOR 1", "schemaDiscriminator1", "NUMBER", "SSD4", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3927", "SCHEMA DISCRIMINATOR 2", "schemaDiscriminator2", "NUMBER", "SSD4", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3928", "SCHEMA DISCRIMINATOR 3", "schemaDiscriminator3", "NUMBER", "SSD4", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3929", "SEPARATE TUMOR NODULES", "separateTumorNodules", "SET_OF_CODES", "SSD4", "24", "", List.of("0:Single tumor only", "1:Ipsilateral lung same lobe", "2:Ipsilateral lung different lobe", "3:Ipsilateral lung same AND diff lobes", "4:Ipsilateral lung unk if same or diff", "7:Multiple nodules", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3930", "SERUM ALBUMIN PRETREAT VALUE", "serumAlbuminPretreatValue", "SET_OF_CODES", "SSD4", "25", "", List.of("0:Serum albumin <3.5g/dL", "1:Serum albumin greater or equal 3.5g/dL", "5:Schema Discriminator 1 coded to 1 or 9", "7:Test ordered, results not in chart", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3931", "SERUM BETA-2 MICROGLOBULIN", "serumBeta2Microglobulin", "SET_OF_CODES", "SSD4", "26", "", List.of("0:Less than 3.5mg/L", "1:Greater than or equal 3.5mg/L AND Less than 5.5mg/L", "2:Greater than or equal 5.5mg/L", "5:Schema Discriminator 1 coded to 1 or 9", "7:Test ordered, results not in chart", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3932", "LDH LAB VALUE", "ldhLabValue", "STRING", "SSD4", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3933", "THROMBOCYTOPENIA", "thrombocytopenia", "SET_OF_CODES", "SSD4", "28", "", List.of("0:Thromb not present, Plt GT or equal 100000", "1:Thromb present, Plt < 100000", "5:NA, not C421", "6:Lab value unk, physician states Thromb present or RAI stage IV", "7:Test ordered, results not in chart", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3934", "TUMOR DEPOSITS", "tumorDeposits", "STRING", "SSD4", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3935", "TUMOR GROWTH PATTERN", "tumorGrowthPattern", "SET_OF_CODES", "SSD4", "30", "", List.of("1:Mass-forming", "2:Periductal infiltrating", "3:Mixed mass-forming and periductal infiltrating", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3936", "ULCERATION 2018", "ulceration2018", "SET_OF_CODES", "SSD4", "31", "", List.of("0:Ulceration not identified/not present", "1:Ulceration present", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3937", "VISCERAL PARIETAL PLEURAL INV", "visceralParietalPleuralInv", "SET_OF_CODES", "SSD4", "32", "", List.of("0:No evidence/PL0", "4:Inv of visceral pleura, NOS/PL1 or PL2", "5:Invades into or through parietal pleura OR chest wall/PL3", "6:Extends to pleura, NOS", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3938", "ALK REARRANGEMENT", "alkRearrangement", "SET_OF_CODES", "SSD5", "1", "", List.of("0:Normal/ALK negative", "1:EML4-ALK,KIF5B-ALK,TFG-ALK,KLC1-ALK", "2:Other ALK not listed in code 1", "4:Rearrangement, NOS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3939", "EGFR MUTATIONAL ANALYSIS", "egfrMutationalAnalysis", "SET_OF_CODES", "SSD5", "2", "", List.of("0:Normal, EGFR negative,EGFR wild type", "1:Abnormal-detected in exon(s) 18,19,20,21", "2:Abnormal-detected BUT NOT in exon(s) 18,19,20,21", "4:Detected, NOS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3940", "BRAF MUTATIONAL ANALYSIS", "brafMutationalAnalysis", "SET_OF_CODES", "SSD5", "3", "", List.of("0:Normal", "1:Detected, BRAF V600E", "2:Detected, but not BRAF V600E", "3:Detected,  KIAA1549 BRAF gene fusion", "4:Abnormal, NOS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3941", "NRAS MUTATIONAL ANALYSIS", "nrasMutationalAnalysis", "SET_OF_CODES", "SSD5", "4", "", List.of("0:Normal", "1:Detected in codon(s) 12,13, and/or 61", "2:Detected, codon(s) specified but not in codon(s) 12,13, or 61", "4:Abnormal, NOS", "7:Test ordered, results not in chart", "8:N/A", "9:Not documented"), false));
    list.add(new FileManDD.FieldSpec("3942", "CA 19-9 PRETX LAB VALUE", "ca199PretxLabValue", "STRING", "SSD5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3943", "NCDB-SARSCOV2-TEST", "ncdbSarscov2Test", "SET_OF_CODES", "NCR21", "1", "", List.of("0:Patient not tested for SARS-CoV2", "1:Patient tested for Active SARS-CoV2", "9:Unknown if patient tested for SARS-CoV2"), false));
    list.add(new FileManDD.FieldSpec("3944", "NCDB-SARSCOV2-POSITIVE", "ncdbSarscov2Positive", "SET_OF_CODES", "NCR21", "2", "", List.of("0:Patient did not test positive for active SARS-CoV-2", "1:Patient tested positive for active SARS-CoV-2", "9:Unknown if tested or test done, results unknown"), false));
    list.add(new FileManDD.FieldSpec("3945", "NCDB-SARSCOV2-POSITIVE DATE", "ncdbSarscov2PositiveDate", "DATE_FM", "NCR21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3946", "NCDB-COVID19-TX IMPACT", "ncdbCovid19TxImpact", "SET_OF_CODES", "NCR21", "4", "", List.of("1:Treatment not affected", "2:First course timeline delayed", "3:First course plan altered", "4:Cancelled first course", "5:Patient refused treatment due to COVID-19", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("3950", "MACROSCOPIC EVAL OF MESORECTUM", "macroscopicEvalOfMesorectum", "SET_OF_CODES", "SSD5", "7", "", List.of("00:Did not receive TME", "10:Incomplete", "20:Nearly complete", "30:Complete", "40:TME performed, not specified", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("3955", "DERIVED RAI STAGE", "derivedRaiStage", "SET_OF_CODES", "SSD5", "8", "", List.of("0:Lymphocytosis", "1:Lymphocytosis & Adenopathy", "2:Lymphocytosis & Organomegaly", "3:Lymphocytosis & Anemia", "4:Lymphocytosis & Thrombocytopenia", "8:N/A", "9:Unk"), false));
    list.add(new FileManDD.FieldSpec("3956", "P16", "p16", "SET_OF_CODES", "SSD5", "9", "", List.of("0:p16 Negative, Nonreactive", "1:p16 Positive - Diffuse, Strong reactivity", "8:N/A", "9:Not tested for p16 - Unknown"), false));
    list.add(new FileManDD.FieldSpec("3957", "LN STATUS PELVIC", "lnStatusPelvic", "SET_OF_CODES", "SSD5", "10", "", List.of("0:Negative pelvic lymph nodes", "1:Positive pelvic lymph nodes", "8:N/A", "9:Not documented on medical record"), false));
    list.add(new FileManDD.FieldSpec("3958", "LN STATUS PARA-AORTIC", "lnStatusParaAortic", "SET_OF_CODES", "SSD5", "11", "", List.of("0:Negative para-aortic lymph nodes", "1:Positive para-aortic lymph nodes", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3959", "LN STATUS FEMORAL-INGUINAL", "lnStatusFemoralInguinal", "SET_OF_CODES", "SSD5", "12", "", List.of("0:Negative femoral-inguinal lymph nodes", "1:Positive femoral-inguinal lymph nodes", "8:N/A", "9:Not documented in medical record"), false));
    list.add(new FileManDD.FieldSpec("3960", "HISTOLOGIC SUBTYPE", "histologicSubtype", "SET_OF_CODES", "SSD5", "13", "", List.of("0:Histology is not 8480", "1:Low-grade appendiceal mucinous neoplasm (LAMN)", "2:High-grade appendiceal mucinous neoplasm (HAMN)", "3:Mucinous/Mucus/Mucoid/Colloid adenocarcinoma/carcinoma", "4:Other terminology coded to 8480"), false));
    list.add(new FileManDD.FieldSpec("3961", "CLINICAL MARGIN WIDTH", "clinicalMarginWidth", "STRING", "SSD5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3964", "BRAIN PRIMARY TUMOR LOCATION", "brainPrimaryTumorLocation", "SET_OF_CODES", "SSD5", "17", "", List.of("1:Pons", "2:Subsite other than Pons", "8:Not applicable", "9:Brain stem, NOS"), false));
    list.add(new FileManDD.FieldSpec("5000", "AJCC ID", "ajccId", "STRING", "AJCC8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5001", "AJCC TNM CLIN T", "ajccTnmClinT", "STRING", "AJCC8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5002", "AJCC TNM CLIN N", "ajccTnmClinN", "STRING", "AJCC8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5003", "AJCC TNM CLIN M", "ajccTnmClinM", "STRING", "AJCC8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5004", "AJCC TNM CLIN STAGE GROUP", "ajccTnmClinStageGroup", "STRING", "AJCC8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5011", "AJCC TNM PATH T", "ajccTnmPathT", "STRING", "AJCC8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5012", "AJCC TNM PATH N", "ajccTnmPathN", "STRING", "AJCC8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5013", "AJCC TNM PATH M", "ajccTnmPathM", "STRING", "AJCC8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5014", "AJCC TNM PATH STAGE GROUP", "ajccTnmPathStageGroup", "STRING", "AJCC8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5021", "AJCC TNM POST THER (yp) T", "ajccTnmPostTherYpT", "STRING", "AJCC8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5022", "AJCC TNM POST THER (yp) N", "ajccTnmPostTherYpN", "STRING", "AJCC8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5023", "AJCC TNM POST THER (yp) M", "ajccTnmPostTherYpM", "STRING", "AJCC8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5024", "AJCC TNM POST THER (yp) SG", "ajccTnmPostTherYpSg", "STRING", "AJCC8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5025", "AJCC TNM POST THER (yc) T", "ajccTnmPostTherYcT", "STRING", "AJCC8", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5026", "AJCC TNM POST THER (yc) N", "ajccTnmPostTherYcN", "STRING", "AJCC8", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5027", "AJCC TNM POST THER (yc) M", "ajccTnmPostTherYcM", "STRING", "AJCC8", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5028", "AJCC TNM POST THER (yc) SG", "ajccTnmPostTherYcSg", "STRING", "AJCC8", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5031", "AJCC TNM CLIN T SUFFIX", "ajccTnmClinTSuffix", "STRING", "AJCC8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5032", "AJCC TNM PATH T SUFFIX", "ajccTnmPathTSuffix", "STRING", "AJCC8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5033", "AJCC TNM POST THER (yp) T SFX", "ajccTnmPostTherYpTSfx", "STRING", "AJCC8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5033.5", "AJCC TNM POST THER (yc) T SFX", "ajccTnmPostTherYcTSfx", "STRING", "AJCC8", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5034", "AJCC TNM CLIN N SUFFIX", "ajccTnmClinNSuffix", "STRING", "AJCC8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5035", "AJCC TNM PATH N SUFFIX", "ajccTnmPathNSuffix", "STRING", "AJCC8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5036", "AJCC TNM POST THER (yp) N SFX", "ajccTnmPostTherYpNSfx", "STRING", "AJCC8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5036.5", "AJCC TNM POST THER (yc) N SFX", "ajccTnmPostTherYcNSfx", "STRING", "AJCC8", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5501", "PHASE 1 DOSE PER FRACTION", "phase1DosePerFraction", "STRING", "RAD18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5502", "PHASE 1 RAD EXT BEAM PLAN TECH", "phase1RadExtBeamPlanTech", "POINTER", "RAD18", "2", "164.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5503", "PHASE 1 NUMBER OF FRACTIONS", "phase1NumberOfFractions", "STRING", "RAD18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5504", "PHASE 1 RAD TREATMENT VOLUME", "phase1RadTreatmentVolume", "POINTER", "RAD18", "4", "164.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("5505", "PHASE 1 RAD TO DRAINING LN", "phase1RadToDrainingLn", "POINTER", "RAD18", "5", "164.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("5506", "PHASE 1 RAD TREATMENT MODALITY", "phase1RadTreatmentModality", "POINTER", "RAD18", "6", "164.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("5507", "PHASE 1 TOTAL DOSE", "phase1TotalDose", "STRING", "RAD18", "7", "", List.of(), false));
  }

  private static void addFields_165_5_23(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("5511", "PHASE 2 DOSE PER FRACTION", "phase2DosePerFraction", "STRING", "RAD18", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5512", "PHASE 2 RAD EXT BEAM PLAN TECH", "phase2RadExtBeamPlanTech", "POINTER", "RAD18", "9", "164.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5513", "PHASE 2 NUMBER OF FRACTIONS", "phase2NumberOfFractions", "STRING", "RAD18", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5514", "PHASE 2 RAD TREATMENT VOLUME", "phase2RadTreatmentVolume", "POINTER", "RAD18", "11", "164.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("5515", "PHASE 2 RAD TO DRAINING LN", "phase2RadToDrainingLn", "POINTER", "RAD18", "12", "164.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("5516", "PHASE 2 RAD TREATMENT MODALITY", "phase2RadTreatmentModality", "POINTER", "RAD18", "13", "164.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("5517", "PHASE 2 TOTAL DOSE", "phase2TotalDose", "STRING", "RAD18", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5521", "PHASE 3 DOSE PER FRACTION", "phase3DosePerFraction", "STRING", "RAD18", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5522", "PHASE 3 RAD EXT BEAM PLAN TECH", "phase3RadExtBeamPlanTech", "POINTER", "RAD18", "16", "164.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5523", "PHASE 3 NUMBER OF FRACTIONS", "phase3NumberOfFractions", "STRING", "RAD18", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5524", "PHASE 3 RAD TREATMENT VOLUME", "phase3RadTreatmentVolume", "POINTER", "RAD18", "18", "164.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("5525", "PHASE 3 RAD TO DRAINING LN", "phase3RadToDrainingLn", "POINTER", "RAD18", "19", "164.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("5526", "PHASE 3 RAD TREATMENT MODALITY", "phase3RadTreatmentModality", "POINTER", "RAD18", "20", "164.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("5527", "PHASE 3 TOTAL DOSE", "phase3TotalDose", "STRING", "RAD18", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7000", "STATE AT DX GEOCODE 1970/80/90", "stateAtDxGeocode19708090", "POINTER", "NCR18", "1", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7001", "STATE AT DX GEOCODE 2010", "stateAtDxGeocode2010", "POINTER", "NCR18", "2", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7002", "BEHAVIOR (73-91) ICD-O-1", "behavior7391IcdO1", "NUMBER", "NCR18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7003", "GRADE (73-91) ICD-O-1", "grade7391IcdO1", "NUMBER", "NCR18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7004", "RUCA 2000", "ruca2000", "SET_OF_CODES", "NCR18", "5", "", List.of("1:Urban commuting area RUCA 1.0,1.1,2.0,2.1,3.0,4.1,5.1,7.1,8.1,10.1", "2:Not an urban commuting area", "9:Unknown or census tract N/A RUCA 99"), false));
    list.add(new FileManDD.FieldSpec("7005", "RUCA 2010", "ruca2010", "SET_OF_CODES", "NCR18", "6", "", List.of("1:Urban commuting area RUCA 1.0,1.1,2.0,2.1,3.0,4.1,5.1,7.1,8.1,10.1", "2:Not an urban commuting area", "9:Unknown or census tract N/A RUCA 99"), false));
    list.add(new FileManDD.FieldSpec("7006", "URIC 2000", "uric2000", "SET_OF_CODES", "NCR18", "7", "", List.of("1:All Urban", "2:Mostly Urban", "3:Mostly Rural", "4:All Rural", "9:Unknown or N/A"), false));
    list.add(new FileManDD.FieldSpec("7007", "URIC 2010", "uric2010", "SET_OF_CODES", "NCR18", "8", "", List.of("1:All Urban", "2:Mostly Urban", "3:Mostly Rural", "4:All Rural", "9:Unknown or N/A"), false));
    list.add(new FileManDD.FieldSpec("7008", "DERIVED EOD 2018 T", "derivedEod2018T", "STRING", "NCR18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7009", "DERIVED EOD 2018 N", "derivedEod2018N", "STRING", "NCR18", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7010", "DERIVED EOD 2018 M", "derivedEod2018M", "STRING", "NCR18", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7011", "DERIVED EOD 2018 STAGE GROUP", "derivedEod2018StageGroup", "STRING", "NCR18", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7012", "DERIVED SUMMARY STAGE 2018", "derivedSummaryStage2018", "SET_OF_CODES", "NCR18", "13", "", List.of("0:In situ", "1:Localized", "2:Regional, direct ext only", "3:Regional, reg LN only", "4:Regional, direct ext and reg LN", "7:Distant", "8:Benign, borderline", "9:Unknown"), false));
    list.add(new FileManDD.FieldSpec("7013", "DATE REGIONAL LN DISSECTION", "dateRegionalLnDissection", "DATE_FM", "NCR18", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7014", "DATE REG LN DISSECTION FLAG", "dateRegLnDissectionFlag", "SET_OF_CODES", "NCR18", "15", "", List.of("10:No information whatsoever can be inferred from this exceptional value", "11:No proper value is applicable in this context", "12:A proper value is applicable but not known"), false));
    list.add(new FileManDD.FieldSpec("7015", "SENTINEL LYMPH NODES POSITIVE", "sentinelLymphNodesPositive", "STRING", "NCR18", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7016", "SENTINEL LYMPH NODES EXAMINED", "sentinelLymphNodesExamined", "STRING", "NCR18", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7017", "DATE OF SENTINEL LN BIOPSY", "dateOfSentinelLnBiopsy", "DATE_FM", "NCR18", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7018", "DATE OF SENTINEL LN BIOPSY FLG", "dateOfSentinelLnBiopsyFlg", "SET_OF_CODES", "NCR18", "19", "", List.of("10:No information whatsoever can be inferred from this exceptional value", "11:No proper value is applicable in this context", "12:A proper value is applicable but unknown"), false));
    list.add(new FileManDD.FieldSpec("7019", "NPCR DERIVED AJCC8 CLN STG GRP", "npcrDerivedAjcc8ClnStgGrp", "STRING", "NCR18", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7020", "NPCR DERIVED AJCC8 PTH STG GRP", "npcrDerivedAjcc8PthStgGrp", "STRING", "NCR18", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7021", "NPCR DERIVED AJCC8 PT STG GRP", "npcrDerivedAjcc8PtStgGrp", "STRING", "NCR18", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7022", "NPCR SPECIFIC FIELD", "npcrSpecificField", "STRING", "NCR18", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7023", "STATE AT DX GEOCODE 2000", "stateAtDxGeocode2000", "POINTER", "NCR18", "24", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7024", "NUMBER OF PHASES RAD TX", "numberOfPhasesRadTx", "SET_OF_CODES", "NCR18B", "1", "", List.of("00:No Radiation Treatment", "01:1 phase", "02:2 phases", "03:3 phases", "04:4 or more phases", "99:Unknown number of phases"), false));
    list.add(new FileManDD.FieldSpec("7025", "RADIATION TREATMENT DISC EARLY", "radiationTreatmentDiscEarly", "SET_OF_CODES", "NCR18B", "2", "", List.of("00:No rad TX", "01:Completed as prescribed", "02:Toxicity", "03:Contraindicated", "04:Patient decision", "05:Family decision", "06:Patient expired", "07:Not documented", "99:Unknown"), false));
    list.add(new FileManDD.FieldSpec("7026", "TOTAL DOSE", "totalDose", "STRING", "NCR18B", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7027", "OVER-RIDE TNM STAGE", "overRideTnmStage", "SET_OF_CODES", "NCR18B", "4", "", List.of("1:Reviewed and confirmed as reported"), false));
    list.add(new FileManDD.FieldSpec("7028", "OVER-RIDE TNM TIS", "overRideTnmTis", "SET_OF_CODES", "NCR18B", "5", "", List.of("1:Reviewed and confirmed as reported"), false));
    list.add(new FileManDD.FieldSpec("7029", "OVER-RIDE TNM 3", "overRideTnm3", "SET_OF_CODES", "NCR18B", "6", "", List.of("1:Reviewed and confirmed as reported"), false));
    list.add(new FileManDD.FieldSpec("7030", "OVER-RIDE NAME/SEX", "overRideNameSex", "SET_OF_CODES", "NCR18B", "7", "", List.of("1:Reviewed and confirmed as reported"), false));
    list.add(new FileManDD.FieldSpec("7031", "HISTOLOGY (73-91) ICD-O-1", "histology7391IcdO1", "NUMBER", "NCR18B", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7032", "RQRS NCDB SUBMISSION FLAG", "rqrsNcdbSubmissionFlag", "SET_OF_CODES", "NCR18B", "9", "", List.of("1:Data Submission for RQRS", "2:Data Submission for NCDB Annual Call for Data"), false));
    list.add(new FileManDD.FieldSpec("7033", "COC ACCREDITED FLAG", "cocAccreditedFlag", "SET_OF_CODES", "NCR18B", "10", "", List.of("0:Abstract prepared at a facility WITHOUT CoC", "1:ANALYTIC abstract prepared at facility WITH CoC", "2:NON-ANALYTIC abstract prepared at facility WITH CoC"), false));
    list.add(new FileManDD.FieldSpec("7034", "VITAL STATUS RECODE", "vitalStatusRecode", "SET_OF_CODES", "NCR18B", "11", "", List.of("0:Dead as of study cutoff date", "1:Alive as of study cutoff date"), false));
    list.add(new FileManDD.FieldSpec("7037", "RECORD NUMBER RECODE", "recordNumberRecode", "NUMBER", "NCR18B", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7038", "SEER CAUSE SPECIFIC COD", "seerCauseSpecificCod", "SET_OF_CODES", "NCR18B", "15", "", List.of("0:Alive or dead of other cause", "1:Dead (attributable to this cancer dx)", "8:Missing/Unknown cause of death", "9:Not applicable/Not first tumor"), false));
    list.add(new FileManDD.FieldSpec("7039", "SEER OTHER COD", "seerOtherCod", "SET_OF_CODES", "NCR18B", "16", "", List.of("0:Alive or dead due to cancer", "1:Dead (attributable to causes other than this cancer diagnosis)", "8:Missing/Unknown cause of death", "9:Not applicable/not first tumor"), false));
    list.add(new FileManDD.FieldSpec("7040", "MEDICARE BENEFICIARY ID", "medicareBeneficiaryId", "STRING", "NCR18B", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10104", "RX HOSP--SURG BREAST", "rxHospSurgBreast", "STRING", "3.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10105", "RX SUMM--SURG BREAST", "rxSummSurgBreast", "STRING", "3.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10106", "RX HOSP--RECON BREAST 22-23", "rxHospReconBreast2223", "STRING", "3.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10107", "RX SUMM--RECON BREAST 22-23", "rxSummReconBreast2223", "STRING", "3.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10108", "RX HOSP--RECON BREAST", "rxHospReconBreast", "STRING", "3.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10109", "RX SUMM--RECON BREAST", "rxSummReconBreast", "STRING", "3.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11132", "PEDIATRIC ID", "pediatricId", "STRING", "SSD5", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11172", "PTLD", "ptld", "NUMBER", "SSD5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11174", "PD-L1", "pdL1", "STRING", "SSD5", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1902);
    addFields_165_5_0(list);
    addFields_165_5_1(list);
    addFields_165_5_2(list);
    addFields_165_5_3(list);
    addFields_165_5_4(list);
    addFields_165_5_5(list);
    addFields_165_5_6(list);
    addFields_165_5_7(list);
    addFields_165_5_8(list);
    addFields_165_5_9(list);
    addFields_165_5_10(list);
    addFields_165_5_11(list);
    addFields_165_5_12(list);
    addFields_165_5_13(list);
    addFields_165_5_14(list);
    addFields_165_5_15(list);
    addFields_165_5_16(list);
    addFields_165_5_17(list);
    addFields_165_5_18(list);
    addFields_165_5_19(list);
    addFields_165_5_20(list);
    addFields_165_5_21(list);
    addFields_165_5_22(list);
    addFields_165_5_23(list);
    return new FileManDD.FileSchema("165.5", "ONCOLOGY PRIMARY", "^ONCO(165.5,", List.copyOf(list));
  }

  private static void addFields_165_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONVERSION", "conversion", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONVERSION COMPLETED", "conversionCompleted", "SET_OF_CODES", "0", "2", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_165_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_165_55_0(list);
    return new FileManDD.FileSchema("165.55", "CONVERSION FLAGS", "^ONCO(165.55,", List.copyOf(list));
  }

  private static void addFields_165_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE/GP*", "siteGp", "POINTER", "0", "1", "165.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "SYSTEMS", "systems", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "LAST FOLLOWUP STATUS", "lastFollowupStatus", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_165_59_0(list);
    return new FileManDD.FileSchema("165.59", "COMPUTED PRIMARY", "^ONCO(165.59,", List.copyOf(list));
  }

  private static void addFields_165_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LABEL", "label", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_165_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_165_7_0(list);
    return new FileManDD.FileSchema("165.7", "ONCOLOGY STAGED BY CODES", "^ONCO(165.7,", List.copyOf(list));
  }

  private static void addFields_165_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHAPTER NUMBER", "chapterNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CHAPTER NAME", "chapterName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PARENT T CHAPTER", "parentTChapter", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "PARENT N CHAPTER", "parentNChapter", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "PARENT M CHAPTER", "parentMChapter", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "T-CODES", "tCodes", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "V9 T-CODES", "v9TCodes", "MULTIPLE", "V9T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "N-CODES", "nCodes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "V9 N-CODES", "v9NCodes", "MULTIPLE", "V9N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "M-CODES", "mCodes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "V9 M-CODES", "v9MCodes", "MULTIPLE", "V9M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "T SUFFIXES", "tSuffixes", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "N SUFFIXES", "nSuffixes", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PATH-T-CODES", "pathTCodes", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PATH-N-CODES", "pathNCodes", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_165_8_0(list);
    return new FileManDD.FileSchema("165.8", "ONCO AJCC STAGING CHAPTERS", "^ONCO(165.8,", List.copyOf(list));
  }

  private static void addFields_165_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SCHEMA ID", "schemaId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SCHEMA NAME", "schemaName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EOD PRIMARY TUMOR CODE", "eodPrimaryTumorCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EOD REGIONAL NODES CODE", "eodRegionalNodesCode", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EOD METS CODE", "eodMetsCode", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NEOADJUVANT THERAPY TX EFFECT", "neoadjuvantTherapyTxEffect", "POINTER", "0", "3", "167.6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_165_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_165_9_0(list);
    return new FileManDD.FileSchema("165.9", "ONCOLOGY EOD SCHEMAS", "^ONCO(165.9,", List.copyOf(list));
  }

  private static void addFields_166_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_166() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_166_0(list);
    return new FileManDD.FileSchema("166", "CASEFINDING SOURCE", "^ONCO(166,", List.copyOf(list));
  }

  private static void addFields_166_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_166_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_166_12_0(list);
    return new FileManDD.FileSchema("166.12", "BLADDER PHYSICIAN SPECIALTY", "^ONCO(166.12,", List.copyOf(list));
  }

  private static void addFields_166_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_166_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_166_13_0(list);
    return new FileManDD.FileSchema("166.13", "REGIONAL TREATMENT MODALITY", "^ONCO(166.13,", List.copyOf(list));
  }

  private static void addFields_166_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_166_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_166_3_0(list);
    return new FileManDD.FileSchema("166.3", "ONCOLOGY SUBSITE", "^ONCO(166.3,", List.copyOf(list));
  }

  private static void addFields_167_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_167() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_167_0(list);
    return new FileManDD.FileSchema("167", "HEMATOLOGIC TRANSPLANT/ENDOCRINE PROCEDURES", "^ONCO(167,", List.copyOf(list));
  }

  private static void addFields_167_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SORT NUMBER", "sortNumber", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_167_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_167_1_0(list);
    return new FileManDD.FileSchema("167.1", "ONCO BRAIN MOLECULAR MARKERS", "^ONCO(167.1,", List.copyOf(list));
  }

  private static void addFields_167_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SECONDARY DESCRIPTION", "secondaryDescription", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_167_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_167_2_0(list);
    return new FileManDD.FileSchema("167.2", "GLEASON PATTERNS", "^ONCO(167.2,", List.copyOf(list));
  }

  private static void addFields_167_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_167_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_167_3_0(list);
    return new FileManDD.FileSchema("167.3", "ONCO LN STATUS", "^ONCO(167.3,", List.copyOf(list));
  }

  private static void addFields_167_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_167_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_167_4_0(list);
    return new FileManDD.FileSchema("167.4", "ONCO PERIPHERAL BLOOD INVOLVEMENT", "^ONCO(167.4,", List.copyOf(list));
  }

  private static void addFields_167_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_167_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_167_5_0(list);
    return new FileManDD.FileSchema("167.5", "ONCO RESIDUAL TUMOR VOLUME", "^ONCO(167.5,", List.copyOf(list));
  }

  private static void addFields_167_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SITE SPECIFIC CODES", "siteSpecificCodes", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCHEMAS", "schemas", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_167_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_167_6_0(list);
    return new FileManDD.FileSchema("167.6", "ONCO NEOADJUVANT THERAPY TREATMENT EFFECT", "^ONCO(167.6,", List.copyOf(list));
  }

  private static void addFields_167_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_167_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_167_7_0(list);
    return new FileManDD.FileSchema("167.7", "ONCO HPV STATUS", "^ONCO(167.7,", List.copyOf(list));
  }

  private static void addFields_168_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFINITION", "definition", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_168() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_168_0(list);
    return new FileManDD.FileSchema("168", "TYPE OF REPORTING SOURCE", "^ONCO(168,", List.copyOf(list));
  }

  private static void addFields_169_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE TEXT", "codeText", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_169() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_169_0(list);
    return new FileManDD.FileSchema("169", "TYPE OF MULTIPLE TUMORS", "^ONCO(169,", List.copyOf(list));
  }

  private static void addFields_169_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM/EQUIVALENT TERM", "synonymEquivalentTerm", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ICDO-SITE", "icdoSite", "POINTER", "0", "5", "164.08", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TOPOGRAPHY 1", "topography1", "POINTER", "0", "6", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "TOPOGRAPHY 2", "topography2", "POINTER", "0", "3", "164", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EXTENSION CODE SET-1ST ED", "extensionCodeSet1stEd", "POINTER", "E", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.01", "EXTENSION CODE SET-2ND ED", "extensionCodeSet2ndEd", "POINTER", "E", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.02", "EXTENSION CODE SET-3RD ED", "extensionCodeSet3rdEd", "POINTER", "E", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LYMPH NODE CODE SET-1ST ED", "lymphNodeCodeSet1stEd", "POINTER", "L", "1", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "LYMPH NODE CODE SET-2ND ED", "lymphNodeCodeSet2ndEd", "POINTER", "L", "2", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.02", "LYMPH NODE CODE SET-3RD ED", "lymphNodeCodeSet3rdEd", "POINTER", "L", "3", "164.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "HISTOPATHOLOGIC TYPE", "histopathologicType", "SET_OF_CODES", "0", "8", "", List.of("1:Lymphoid", "2:Embryonal", "3:Epithelial", "4:Reticuloendothelial", "5:Sarcoma", "6:Hematogenous", "7:Melanoma", "8:Nerve", "9:Other"), false));
  }

  private static FileManDD.FileSchema buildSchema_169_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_169_3_0(list);
    return new FileManDD.FileSchema("169.3", "ICD-O-3 MORPHOLOGY", "^ONCO(169.3,", List.copyOf(list));
  }

  private static void addFields_169_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CURRENT VERSION", "currentVersion", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "BEGIN INSTALL", "beginInstall", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "END INSTALL", "endInstall", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREVIOUS VERSION", "previousVersion", "STRING", "OVR", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_169_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_169_99_0(list);
    return new FileManDD.FileSchema("169.99", "ONCOLOGY PACKAGE STATUS", "^ONCO(169.99,", List.copyOf(list));
  }

  private static void addFields_5_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATE", "state", "POINTER", "0", "2", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SEER COUNTY CODE", "seerCountyCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VA COUNTY CODE", "vaCountyCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CATCHMENT CODE", "catchmentCode", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_5_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_5_1_0(list);
    return new FileManDD.FileSchema("5.1", "COUNTY", "^VIC(5.1,", List.copyOf(list));
  }

  private static void addFields_5_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CITY", "city", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COUNTY", "county", "POINTER", "0", "3", "5.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATE", "state", "POINTER", "0", "4", "5", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_5_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_5_11_0(list);
    return new FileManDD.FileSchema("5.11", "ZIP CODE", "^VIC(5.11,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(5.11) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String number,
      String city,
      String county,
      String state,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "5.11",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (number != null && !number.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, number);
      if (city != null && !city.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, city);
      if (county != null && !county.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, county);
      if (state != null && !state.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, state);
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
      return new State(id, "ONC", 150, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("onc-150-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("onc-150-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("onc-150-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ONC150Entity(EventSourcedEntityContext context) {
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

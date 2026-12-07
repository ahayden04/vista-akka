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
 *   Prefix: ONC2 | Name: ONC2 | ^DIC(9.4) IEN: 272 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 151 total ^DD fields) | Primary File: #160 (^ONCO(160,)
 *   Mapped RPCs: 0 | MUMPS Routines: 31
 */
@Component(id = "vista-onc2-272")
public class ONC2272Entity extends EventSourcedEntity<ONC2272Entity.State, ONC2272Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("160:^ONCO(160,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "160";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 151;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("160", buildSchema_160());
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(160) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double lrdfn,
      String regionalNo,
      String centralNo,
      String placeOfBirth,
      String race1,
      String spanishOrigin,
      String sex,
      Double priority,
      String exposureAgentOrange,
      String exposureIonizingRadiation,
      String persianGulfService,
      String exposureChemical,
      String exposureAsbestos,
      String race2,
      String race3,
      String race4,
      String race5,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "160",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (lrdfn != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(lrdfn));
      if (regionalNo != null && !regionalNo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, regionalNo);
      if (centralNo != null && !centralNo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, centralNo);
      if (placeOfBirth != null && !placeOfBirth.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, placeOfBirth);
      if (race1 != null && !race1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, race1);
      if (spanishOrigin != null && !spanishOrigin.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, spanishOrigin);
      if (sex != null && !sex.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, sex);
      if (priority != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(priority));
      if (exposureAgentOrange != null && !exposureAgentOrange.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, exposureAgentOrange);
      if (exposureIonizingRadiation != null && !exposureIonizingRadiation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, exposureIonizingRadiation);
      if (persianGulfService != null && !persianGulfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, persianGulfService);
      if (exposureChemical != null && !exposureChemical.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, exposureChemical);
      if (exposureAsbestos != null && !exposureAsbestos.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, exposureAsbestos);
      if (race2 != null && !race2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, race2);
      if (race3 != null && !race3.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, race3);
      if (race4 != null && !race4.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, race4);
      if (race5 != null && !race5.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, race5);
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
      return new State(id, "ONC2", 272, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("onc2-272-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("onc2-272-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("onc2-272-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ONC2272Entity(EventSourcedEntityContext context) {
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
